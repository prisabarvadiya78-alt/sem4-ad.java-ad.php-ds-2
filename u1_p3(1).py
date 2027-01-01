import numpy as np
import matplotlib.pyplot as plt
from sklearn.linear_model import LinearRegression
from sklearn.preprocessing import PolynomialFeatures
from sklearn.pipeline import make_pipeline
from sklearn.metrics import mean_squared_error

# Data: fertiliser used (x) and crop yield (y)
x_train = np.array([1, 2, 3, 4, 5, 6, 7, 8, 9, 10]).reshape(-1, 1)
y_train = np.array([22, 30, 38, 41, 48, 47, 49, 44, 41, 32])

x_test = np.array([1.5, 3.5, 5.5, 7.5, 9.5]).reshape(-1, 1)
y_test = np.array([27, 40, 48, 47, 37])

line = np.linspace(1, 10, 200).reshape(-1, 1)

fig, axes = plt.subplots(1, 3, figsize=(12, 3.8), sharey=True)

for ax, degree in zip(axes, [1, 2, 9]):
    model = make_pipeline(
        PolynomialFeatures(degree),
        LinearRegression()
    )

    model.fit(x_train, y_train)

    train_rmse = np.sqrt(
        mean_squared_error(y_train, model.predict(x_train))
    )

    test_rmse = np.sqrt(
        mean_squared_error(y_test, model.predict(x_test))
    )

    print(f"Degree {degree}: train RMSE = {train_rmse:.2f}, "
          f"test RMSE = {test_rmse:.2f}")

    ax.scatter(x_train, y_train, label="Train")
    ax.scatter(x_test, y_test, marker="x", label="Test")
    ax.plot(line, model.predict(line), color="red")
    ax.set_title(f"Degree {degree}")
    ax.set_xlabel("Fertiliser")
    ax.set_ylim(15, 60)

axes[0].set_ylabel("Yield")
axes[0].legend()

plt.tight_layout()
plt.savefig("p1.png", dpi=150)
plt.show()
import numpy as np
import matplotlib.pyplot as plt

from sklearn.linear_model import LinearRegression
from sklearn.metrics import mean_absolute_error, mean_squared_error, r2_score

# Data
x = np.array([1, 2, 3, 4, 5]).reshape(-1, 1)
y = np.array([35, 45, 50, 65, 70])

# Fit the model
model = LinearRegression()
model.fit(x, y)

# Predictions
pred = model.predict(x)

# Results
print("Slope:", round(model.coef_[0], 2))
print("Intercept:", round(model.intercept_, 2))

print("Marks for 6 hours:", round(model.predict([[6]])[0], 2))

print("MAE:", round(mean_absolute_error(y, pred), 2))

print("RMSE:", round(np.sqrt(mean_squared_error(y, pred)), 2))

print("R2:", round(r2_score(y, pred), 4))

# Plot
plt.scatter(x, y, label="Actual")
plt.plot(x, pred, color="red", label="Fitted line")

plt.xlabel("Hours studied")
plt.ylabel("Marks")

plt.legend()
plt.show()
import pandas as pd
import matplotlib.pyplot as plt
from sklearn.preprocessing import StandardScaler
from sklearn.linear_model import LinearRegression, Ridge, Lasso

# Data: house details and price (Rs lakh)
data = pd.DataFrame({
    "Area": [600, 750, 850, 950, 1050, 1150, 1250, 1350, 1500, 1650, 1800, 2000],
    "Carpet": [480, 610, 680, 770, 830, 930, 990, 1090, 1190, 1330, 1430, 1610],
    "Age": [10, 4, 12, 6, 15, 3, 9, 2, 11, 5, 8, 1],
    "HouseNo": [42, 17, 88, 5, 63, 29, 91, 54, 12, 77, 36, 68],
    "Price": [31, 42, 43, 52, 51, 66, 66, 76, 77, 91, 95, 113]
})

features = ["Area", "Carpet", "Age", "HouseNo"]

X = StandardScaler().fit_transform(data[features])
y = data["Price"]

models = {
    "Linear": LinearRegression(),
    "Ridge": Ridge(alpha=1),
    "Lasso": Lasso(alpha=1)
}

coefs, r2 = {}, {}

for name, model in models.items():
    model.fit(X, y)
    coefs[name] = model.coef_
    r2[name] = model.score(X, y)

table = pd.DataFrame(coefs, index=features)

print(table.round(2))

print("\nR-squared:", {k: round(float(v), 4) for k, v in r2.items()})

print("Area-Carpet correlation:", round(data.Area.corr(data.Carpet), 4))

table.plot(kind="bar", figsize=(8, 4), rot=0)

plt.axhline(0, color="black", linewidth=0.8)
plt.ylabel("Coefficient")
plt.title("Linear vs Ridge vs Lasso")
plt.tight_layout()
plt.savefig("p2.png", dpi=150)
plt.show()
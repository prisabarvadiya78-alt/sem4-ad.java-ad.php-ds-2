import matplotlib.pyplot as plt
import pandas as pd
import seaborn as sns
import statsmodels.api as sm
from statsmodels.stats.outliers_influence import variance_inflation_factor

data = {
    'Area_sqft': [1200, 1500, 1800, 2000, 1100, 2400, 1600, 2200, 1400, 1900],
    'Bedrooms': [2, 3, 3, 4, 2, 4, 3, 4, 2, 3],
    'Age_Years': [10, 5, 2, 8, 15, 3, 12, 6, 4, 7],
    'Price_Lakhs': [45.0, 62.5, 76.0, 81.0, 38.5, 99.0, 58.0, 88.5, 54.0, 74.0],
}
df = pd.DataFrame(data)

# 2. Define Independent (X) and Dependent (y) variables
X = df[['Area_sqft', 'Bedrooms', 'Age_Years']]
y = df['Price_Lakhs']

# 3. Fit Model using Statsmodels (for detailed statistical summary)
X_with_const = sm.add_constant(X)
model = sm.OLS(y, X_with_const).fit()


# 1. Calculate Predictions and Residuals
df['Predicted_Price'] = model.predict(X_with_const)
df['Residuals'] = df['Price_Lakhs'] - df['Predicted_Price']

print('\n--- Actual vs Predicted & Residuals ---')
print(df[['Price_Lakhs', 'Predicted_Price', 'Residuals']].round(2))


# 2. Check Multicollinearity (VIF)
vif_data = pd.DataFrame()
vif_data['Feature'] = X.columns
vif_data['VIF'] = [variance_inflation_factor(X.values, i) for i in range(len(X.columns))]
print('\n--- Variance Inflation Factor (VIF) ---')
print(vif_data.round(2))

# 3. Plotting Diagnostic Graphs
fig, axes = plt.subplots(1, 3, figsize=(18, 5))

# Plot A: Residuals vs Fitted Values (Linearity & Homoscedasticity)
sns.scatterplot(
    x=df['Predicted_Price'], y=df['Residuals'], ax=axes[0], color='blue', s=80)
axes[0].axhline(0, color='red', linestyle='--')
axes[0].set_title('Residuals vs. Fitted Values')
axes[0].set_xlabel('Predicted Price (Lakhs)')
axes[0].set_ylabel('Residuals')

# Plot B: Histogram of Residuals (Normality)
sns.histplot(df['Residuals'], kde=True, ax=axes[1], color='green')
axes[1].set_title('Distribution of Residuals')
axes[1].set_xlabel('Residuals')

# Plot C: Q-Q Plot (Normality)
sm.qqplot(df['Residuals'], line='45', fit=True, ax=axes[2])
axes[2].set_title('Q-Q Plot of Residuals')

plt.tight_layout()
plt.show()
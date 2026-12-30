import numpy as np
import pandas as pd
import statsmodels.api as sm
from sklearn.linear_model import LinearRegression
from sklearn.metrics import mean_squared_error, r2_score

# 1. Create the Dataset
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

# Print Summary
print(model.summary())
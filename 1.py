def Stats(nums):
    total = 0

    for n in nums:
        total += n

    mean = total / len(nums)

    sq_sum = 0

    for n in nums:
        sq_sum += (n - mean) ** 2

    variance = sq_sum / len(nums)
    std_dev = variance ** 0.5

    return mean, variance, std_dev


nums = [10, 12, 23, 23, 16]

m, v, sd = Stats(nums)

print("Mean:", m)
print("Variance:", round(v, 2))
print("Standard deviation:", round(sd, 2))
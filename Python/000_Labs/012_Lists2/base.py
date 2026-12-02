import random
count = int(input("How many random numbers would you like?"))
number = [random.randint(1,10)for _ in range(count)]
print("Your numbers are:",",".join(map(str, number)))
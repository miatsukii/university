import random

n = int(input("Enter the number of random numbers to generate: "))
while n <= 2 or n >= 100:
    n = int(input("Enter the number of random numbers to generate between 2 and 100: "))
    list = []

for i in range(n):
    num = random.randint(1, 500)
    list.append(num)

print("Random numbers generated:", list)

if len(list) == len(set(list)):
    print("All numbers are unique.")
else:
    print("There are duplicate numbers in the list.")
def divisible_by_2(n):
    counter = 0
    while n != 0 and n % 2 == 0:
        counter += 1
        n //= 2
    return counter


n = int(input("Enter a number: "))
print(divisible_by_2(n))
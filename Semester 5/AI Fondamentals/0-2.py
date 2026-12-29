def inverse(n):
    i = 0
    l = None

    while n > 0:
        num = n % 10
        print(num, end=" ")
        n = n // 10
    
n = int(input("Enter a number to find its inverse: "))
inverse(n)
def palindrom(n):
    o = n
    i = 0

    while n > 0:
        num = n % 10
        i = i * 10 + num
        n = n // 10
        
    if o == i:
        print("palindrom")
    else:
        print("it's not")

n = int(input("Enter a number to check if it's a palindrome: "))
palindrom(n)
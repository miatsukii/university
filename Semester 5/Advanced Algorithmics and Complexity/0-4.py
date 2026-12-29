def fibonacci(n):
    if n <= 1:
        return n
    else:
        return fibonacci(n - 1) + fibonacci(n - 2)

print(fibonacci(5))

def reverse_string(s):
    if len(s) == 0:
        return s
    else:
        return reverse_string(s[1:]) + s[0]

print(reverse_string("hello"))

def sum_of_list(lst):
    if len(lst) == 0:
        return 0
    else:
        return lst[0] + sum_of_list(lst[1:])

print(sum_of_list([1, 2, 3, 4, 5]))

def is_palindrome(s):
    if len(s) <= 1:
        return True
    else:
        return s[0] == s[-1] and is_palindrome(s[1:-1])

print(is_palindrome("racecar"))
# squares = []
# for n in range(10):
#     squares += [n * n]
# print (squares)
# print (n)
# squares = [n * n for n in range(10)]
# some_squares = [x for x in squares if x % 3 == 0]
# print (some_squares)


# my_set = {'a', 'b', 'c', 'd', 'e'}
# while True:
#     elem = my_set.pop()
#     if elem == 'c':
#         break
#     print(elem)
# print(my_set)


# my_set = {'a', 'b', 'c', 'd', 'e'}
# it = iter(my_set)
# while True:
#     try:
#         print(next(it))
#     except StopIteration:
#         break


# def count_vowels(s, vowels=('a', 'e', 'i', 'o', 'u')):
#     counts = {}
#     for vowel in vowels:
#         counts[vowel] = s.count(vowel)
#     return counts
# print(count_vowels('linguistics'))


# def my_function(arg1, arg2='default value', *args, **kwargs):
#     print('obligatory:', arg1)
#     print('optional:', arg2)
#     print('optional (positional):', args)
#     print('optional (with keyword):', kwargs)
# my_list = [3, 4, 5]
# my_function(0, *my_list)


# def add(x, l=[]):
#     l.append(x)
#     return l
# print(add(1))
# print(add(2))
# def add(x, l=None):
#     if l is None:
#         l = []
#     l.append(x)
#     return l
# print(add(1), add(2))


# def square_and_cube(x):
#     return x**2, x**3
# n=3
# s,c =square_and_cube(n)
# print('n: {}, s: {}, c: {}'.format(n, s, c))


# f = open('file.txt', 'w', encoding='utf8')
# f.write("Hi!")
# f.close
# with open("file.txt", 'w', encoding='utf8') as f:
#     f.write('Hi!')

# with open("file2.txt", 'r', encoding='utf8') as f:
#     for line in f:
#         print(line + '!')

# with open('file2') as f:
#     list_of_lines = f.readlines()
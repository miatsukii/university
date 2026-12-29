import random
import time

def bubble(arr):
    arr = arr.copy()
    n = len(arr)
    for i in range(n):
        for j in range(0, n - i - 1):
            if arr[j] > arr[j + 1]:
                arr[j], arr[j + 1] = arr[j + 1], arr[j]
    return arr

def merge(arr):
    if len(arr) <= 1:
        return arr
    mid = len(arr) // 2
    left = merge(arr[:mid])
    right = merge(arr[mid:])
    result=[]
    i = 0
    j = 0
    while i < len(left) and j < len(right):
        if left[i] <= right[j]:
            result.append(left[i])
            i += 1
        else:
            result.append(right[j])
            j += 1
    result.extend(left[i:])
    result.extend(right[j:])
    return result

def quick(arr):
    if len(arr) <= 1:
        return arr
    pivot = arr[len(arr) // 2]
    left = [x for x in arr if x < pivot]
    middle = [x for x in arr if x == pivot]
    right = [x for x in arr if x > pivot]
    return quick(left) + middle + quick(right)

def inseriton(arr):
    arr = arr.copy()
    for i in range(1, len(arr)):
        key = arr[i]
        j = i - 1
        while j >= 0 and arr[j] > key:
            arr[j + 1] = arr[j]
            j -= 1
        arr[j + 1] = key
    return arr

def heap(arr):
    arr = arr.copy()
    n = len(arr)
    def heapify(n, i):
        largest = i
        left = 2 * i + 1
        right = 2 * i + 2
        if left < n and arr[left] > arr[largest]:
            largest = left
        if right < n and arr[right] > arr[largest]:
            largest = right
        if largest != i:
            arr[i], arr[largest] = arr[largest], arr[i]
            heapify(n, i)
    for i in range(n // 2 - 1, -1, -1):
        heapify(n, i)
    for i in range(n - 1, 0, -1):
        arr[0], arr[i] = arr[i], arr[0]
        heapify(i, 0)
    return arr

def shell(arr):
    arr = arr.copy()
    n = len(arr)
    gap = n // 2
    while gap > 0:
        for i in range(gap, n):
            temp = arr[i]
            j = i
            while j >= gap and arr[j - gap] > temp:
                arr[j] = arr[j - gap]
                j -= gap
            arr[j] = temp
        gap //= 2
    return arr

class Node:
    def __init__(self, value):
        self.value = value
        self.left = None
        self.right = None
        self.count = 1

def tree(arr):
    root = None
    def insert(node, value):
        if node is None:
            return Node(value)
        if value < node.value:
            node.left = insert(node.left, value)
        elif value > node.value:
            node.right = insert(node.right, value)
        else:
            node.count += 1
        return node
    def inorder(node, result):
        if node is not None:
            inorder(node.left, result)
            for _ in range(node.count):
                result.append(node.value)
            inorder(node.right, result)
    for x in arr:
        root = insert(root, x)
    result = []
    inorder(root, result)
    return result

def intro(arr):
    arr = arr.copy()
    n = len(arr)
    def insertion(lo, hi):
        for i in range(lo + 1, hi + 1):
            key = arr[i]
            j = i - 1
            while j >= lo and arr[j] > key:
                arr[j + 1] = arr[j]
                j -= 1
            arr[j + 1] = key
    def heap(lo, hi):
        size = hi - lo + 1
        def sift(i, end):
            largest = i
            left = 2 * i + 1
            right = 2 * i + 2
            if left < end and arr[lo + left] > arr[lo + largest]:
                largest = left
            if right < end and arr[lo + right] > arr[lo + largest]:
                largest = right
            if largest != i:
                arr[lo + i], arr[lo + largest] = (
                    arr[lo + largest], arr[lo + i]
                )
                sift(largest, end)
        for i in range(size // 2 - 1, -1, -1):
            sift(i, size)
        for i in range(size - 1, 0, -1):
            arr[lo], arr[lo + i] = arr[lo + i], arr[lo]
            sift(0, i)
    def sort(lo, hi, depth):
        if hi - lo < 16:
            insertion(lo, hi)
            return
        if depth == 0:
            heap(lo, hi)
            return
        pivot = arr[(lo + hi) // 2]
        i, j = lo, hi
        while i <= j:
            while arr[i] < pivot:
                i += 1
            while arr[j] > pivot:
                j -= 1
            if i <= j:
                arr[i], arr[j] = arr[j], arr[i]
                i += 1
                j -= 1
        if lo < j:
            sort(lo, j, depth - 1)
        if i < hi:
            sort(i, hi, depth - 1)
    if n > 1:
        depth = 2 * (n.bit_length() - 1)
        sort(0, n - 1, depth)
    return arr

def radix(arr):
    arr = arr.copy()
    if not arr:
        return arr
    max_num = max(arr)
    exp = 1
    while max_num // exp > 0:
        output = [0] * len(arr)
        count = [0] * 10
        for num in arr:
            digit = (num // exp) % 10
            count[digit] += 1
        for i in range(1, 10):
            count[i] += count[i - 1]
        for i in range(len(arr) - 1, -1, -1):
            digit = (arr[i] // exp) % 10
            output[count[digit] - 1] = arr[i]
            count[digit] -= 1
        arr = output
        exp *= 10
    return arr

def gen_arr(n):
    arr = []
    for i in range(n):
        arr.append(random.randint(0, 1000))
    return arr
n = int(input("Enter the number of random numbers to generate: "))
print(gen_arr(n))

algorithms = {"Bubble sort": bubble,
              "Merge sort": merge,
              "Quick sort": quick,
              "Inseriton sort": inseriton,
              "Heap sort": heap,
              "Shell sort": shell,
              "Tree sort": tree,
              "Intro sort": intro,
              "Radix sort": radix}
sizes = [100, 200, 300, 400, 500, 1000, 2000, 3000, 4000, 5000]
for n in sizes:
    arr = gen_arr(n)
    print("\nArray size:", n)
    for name, algorithm in algorithms.items():
        start = time.perf_counter()
        result = algorithm(arr)
        end = time.perf_counter()
        elpased = end - start
        print(name, ":", round(elpased, 6),"seconds")
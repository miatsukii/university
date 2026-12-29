list1 = [11, 5, 8, 6]
list2 = [15, 65, 11, 84]

def smallest_common(list1, list2):
    common = []
    for x in list1:
        if x in list2:
            common.append(x)
    return min(common)

print(smallest_common(list1, list2))

def product_list(list):
    nlist = []
    for i in list:
        p = 1
        for j in list:
            if i != j:
                p = p * j
        nlist.append(p)
    return nlist

print(product_list(list1))
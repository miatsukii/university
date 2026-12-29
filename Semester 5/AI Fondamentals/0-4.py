import math
def volum(r):
    V = 4 / 3 * math.pi * r*r*r
    print("Volume is:", V)
    
n = int(input("Enter the radius of the sphere: "))
volum(n)
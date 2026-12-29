count = 0

for A in range(123, 987):
    for B in range(123, 987):
        C = A + B

        digits = str(A) + str(B) + str(C)

        if sorted(digits) == list("123456789"):
            print(A, "+", B, "=", C)
            count += 1

print("Total numbers of solution is: ", count)
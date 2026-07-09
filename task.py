a=int(input("Enter the number:"))
b=int(input("Enter the number:"))
add=a+b
print(add)
sub=a-b
print(sub)
mult=a*b
print(mult)
div=a/b
print(div)



a=int(input("Enter the number:"))
b=int(input("Enter the number:"))
c=int(input("Enter the number:"))
if a>b & a>c :
 print(a)
elif b>a & b>c :
 print(b)
else:
 print(c)



a=int(input("Enter the number:"))
b=int(input("Enter the number:"))
print(a/b)
print(a//b)
print(a%b)


num=input("Enter the value:")
print("res num:",num[::-1])

import math
n=int(input("Enter the number:"))
if n<0:
 print("Cannot factorial 0")
else:
 z=math.factorial(n)
 print(z)


n=int(input("Enter a number:"))
if n%5==0 and n%3==0:
 print("yes")
else:
 print("No")
.class public sqrt
.super java/lang/Object

.method public static sqrt()I
.limit stack 10
.limit locals 10

invokestatic io/read()V
istore 7

ldc "vsqn: "
iload 7
invokestatic io/println(Ljava/lang/String;I)V

iload 7
istore 9


iconst_0
istore 13


iconst_0
istore_0


iconst_0
istore 10


iconst_0
istore_2

while_11_begin:
iload_3
bipush 6
if_icmpge while_11_out

iload 13
iload_0
iadd
istore 12


iload 12
iconst_2
ishl
istore 11


iload 11
iconst_1
ior
istore_1


iload_0
iconst_1
ishl
istore 8


iload 10
iconst_2
ishl
istore 6


iload 9
bipush 10
ishr
istore 5


iload 5
iconst_3
iand
istore 4


iload 6
iload 4
ior
istore 10


iload 9
iconst_2
ishl
istore 9

iload_1
iload 10
if_icmpgt if_10_else

iload 8
iconst_1
ior
istore_0


iload_1
istore 13

goto if_10_out
if_10_else:


iload 8
istore_0


iload 13
iconst_2
ishl
istore 13

if_10_out:

iload_2
iconst_1
iadd
istore_2

goto while_11_begin
while_11_out:
ldc "sqrt: "
iload_0
invokestatic io/println(Ljava/lang/String;I)V
iload_0
ireturn
.end method
.method public static main([Ljava/lang/String;)V
.limit stack 10
.limit locals 10

invokestatic sqrt/sqrt()I
istore_0

return
.end method
.method public static <clinit>()V
.limit stack 10
.limit locals 10
return
.end method

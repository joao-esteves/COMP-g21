.class public sqrt
.super java/lang/Object

.method public static sqrt()I
.limit stack 1024
.limit locals 1024

invokestatic io/read()V
istore 6

ldc "vsqn: "
iload 6
invokestatic io/println(Ljava/lang/String;I)V

iload 6
istore 8


iconst_0
istore 12


iconst_0
istore_0


iconst_0
istore 9


iconst_0
istore_2

while_14_begin:
iload_2
bipush 6
if_icmpge while_14_out

iload 12
iload_0
iadd
istore 11


iload 11
iconst_2
ishl
istore 10


iload 10
iconst_1
ior
istore_1


iload_0
iconst_1
ishl
istore 7


iload 9
iconst_2
ishl
istore 5


iload 8
bipush 10
ishr
istore 4


iload 4
iconst_3
iand
istore_3


iload 5
iload_3
ior
istore 9


iload 8
iconst_2
ishl
istore 8

iload_1
iload 9
if_icmpgt if_10_else

iload 7
iconst_1
ior
istore_0


iload_1
istore 12

goto if_10_out
if_10_else:


iload 7
istore_0


iload 12
iconst_2
ishl
istore 12

if_10_out:

iload_2
iconst_1
iadd
istore_2

goto while_14_begin
while_14_out:
ldc "sqrt: "
iload_0
invokestatic io/println(Ljava/lang/String;I)V
iload_0
ireturn
.end method
.method public static main([Ljava/lang/String;)V
.limit stack 1024
.limit locals 1024

invokestatic sqrt/sqrt()I
istore_0

return
.end method
.method public static <clinit>()V
.limit stack 10
.limit locals 10
return
.end method

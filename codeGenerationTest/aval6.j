.class public aval6
.super java/lang/Object

.method public static sqrt(I)I
.limit stack 1024
.limit locals 1024

iload_0
istore 8


iconst_0
istore 12


iconst_0
istore_1


iconst_0
istore 9


iconst_0
istore_3

while_17_begin:
iload_3
bipush 6
if_icmpge while_17_out

iload 12
iload_1
iadd
istore 11


iload 11
iconst_2
ishl
istore 10


iload 10
iconst_1
ior
istore_2


iload_1
iconst_1
ishl
istore 7


iload 9
iconst_2
ishl
istore 6


iload 8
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
istore 9


iload 8
iconst_2
ishl
istore 8

iload_2
iload 9
if_icmpgt if_13_else

iload 7
iconst_1
ior
istore_1


iload_2
istore 12

goto if_13_out
if_13_else:


iload 7
istore_1


iload 12
iconst_2
ishl
istore 12

if_13_out:

iload_3
iconst_1
iadd
istore_3

goto while_17_begin
while_17_out:
iload_1
ireturn
.end method
.method public static main([Ljava/lang/String;)V
.limit stack 1024
.limit locals 1024

bipush 17
invokestatic aval6/sqrt(I)I
istore_0

iload_0
invokestatic io/println(I)V
return
.end method
.method public static <clinit>()V
.limit stack 10
.limit locals 10
return
.end method

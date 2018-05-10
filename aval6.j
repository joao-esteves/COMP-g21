.class public aval6
.super java/lang/Object

.method public static sqrt(I)I
.limit stack 10
.limit locals 10

iload_0
istore 9


iconst_0
istore 13


iconst_0
istore_1


iconst_0
istore 10


iconst_0
istore_3

while_14_begin:
iload 4
bipush 6
if_icmpge while_14_out

iload 13
iload_1
iadd
istore 12


iload 12
iconst_2
ishl
istore 11


iload 11
iconst_1
ior
istore_2


iload_1
iconst_1
ishl
istore 8


iload 10
iconst_2
ishl
istore 7


iload 9
bipush 10
ishr
istore 6


iload 6
iconst_3
iand
istore 5


iload 7
iload 5
ior
istore 10


iload 9
iconst_2
ishl
istore 9

iload_2
iload 10
if_icmpgt if_14_else

iload 8
iconst_1
ior
istore_1


iload_2
istore 13

goto if_14_out
if_14_else:


iload 8
istore_1


iload 13
iconst_2
ishl
istore 13

if_14_out:

iload_3
iconst_1
iadd
istore_3

goto while_14_begin
while_14_out:
iload_1
ireturn
.end method
.method public static main([Ljava/lang/String;)V
.limit stack 10
.limit locals 10

bipush 17
invokestatic aval6/sqrt(I)I
astore_0

iload_0
invokestatic io/println(I)V
return
.end method
.method public static <clinit>()V
.limit stack 10
.limit locals 10
return
.end method

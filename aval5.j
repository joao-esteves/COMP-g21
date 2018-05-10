.class public aval5
.super java/lang/Object

.method public static f(II)I
.limit stack 10
.limit locals 10

bipush 10
istore_2

iload_0
iload_1
if_icmpne if_13_else
while_13_begin:
iload_0
iload_2
if_icmpge while_13_out

iload_0
iconst_1
iadd
istore_0

goto while_13_begin
while_13_out:

iload_0
iconst_2
ishl
istore_1

goto if_13_out
if_13_else:


iload_1
iload_0
iadd
istore_1

if_13_out:
iload_1
ireturn
.end method
.method public static main([Ljava/lang/String;)V
.limit stack 10
.limit locals 10

iconst_4
iconst_5
invokestatic aval5/f(II)I
istore_0

iload_0
invokestatic io/println(I)V

iconst_2
iconst_2
invokestatic aval5/f(II)I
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

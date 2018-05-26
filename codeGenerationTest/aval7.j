.class public aval7
.super java/lang/Object

.method public static count(I)I
.limit stack 10
.limit locals 20

iconst_0
istore_2


iconst_1
ineg
istore_3

while_18_begin:
iload_3
bipush 32
if_icmpge while_18_out

iload_0
iconst_1
iand
istore_1

iload_1
iconst_1
if_icmpne if_15_else

iload_2
iconst_1
iadd
istore_2

goto if_15_out
if_15_else:

if_15_out:

iload_0
iconst_1
ishr
istore_0


iload_3
iconst_1
iadd
istore_3

goto while_18_begin
while_18_out:
iload_2
ireturn
.end method
.method public static main([Ljava/lang/String;)V
.limit stack 10
.limit locals 20

iconst_3
invokestatic aval7/count(I)I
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

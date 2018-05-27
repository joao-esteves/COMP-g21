.class public aval8
.super java/lang/Object

.method public static max1()I
.limit stack 1024
.limit locals 1024

invokestatic io/read()V
istore_0


invokestatic io/read()V
istore_1


iload_1
istore_3

iload_0
iload_1
if_icmple if_15_else

iload_0
istore_3

goto if_15_out
if_15_else:

if_15_out:

iconst_2
iconst_4
imul
istore_2

ldc "a"
iload_0
invokestatic io/print(Ljava/lang/String;I)V
iload_0
bipush 23
ineg
if_icmpge if_16_else

iconst_0
istore 4

goto if_16_out
if_16_else:


iconst_2
ineg
iconst_4
imul
istore 4

if_16_out:

iload 4
istore_3

iload_3
ireturn
.end method
.method public static main([Ljava/lang/String;)V
.limit stack 1024
.limit locals 1024

invokestatic aval8/max1()I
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

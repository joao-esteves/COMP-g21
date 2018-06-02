.class public aval3
.super java/lang/Object

.method public static f(II)I
.limit stack 1024
.limit locals 1024
iload_0
iload_1
if_icmplt if_11_else

iconst_2
istore_2

goto if_11_out
if_11_else:


iconst_4
istore_2

if_11_out:
iload_2
ireturn
.end method
.method public static main([Ljava/lang/String;)V
.limit stack 1024
.limit locals 1024

iconst_2
istore_0


iconst_3
istore_1


iload_0
iload_1
invokestatic aval3/f(II)I
istore_0

iload_0
invokestatic io/println(I)V

bipush 6
istore_0


iload_0
iload_1
invokestatic aval3/f(II)I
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

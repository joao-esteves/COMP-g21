.class public aval2
.super java/lang/Object

.method public static f(II)I
.limit stack 10
.limit locals 10
iload_0
iload_1
if_icmpne if_11_else

iconst_2
istore_2

goto if_11_out
if_11_else:

if_11_out:
iload_2
ireturn
.end method
.method public static main([Ljava/lang/String;)V
.limit stack 10
.limit locals 10

iconst_2
bipush 12
invokestatic aval2/f(II)I
astore_0

iload_0
invokestatic io/println(I)V

iconst_4
iconst_2
invokestatic aval2/f(II)I
astore_0

iload_0
invokestatic io/println(I)V

iconst_3
astore_0


iconst_4
iconst_2
invokestatic aval2/f(II)I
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

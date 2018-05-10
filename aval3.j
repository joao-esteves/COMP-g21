.class public aval3
.super java/lang/Object

.method public static f(II)I
.limit stack 10
.limit locals 10
iload_0
iload_1
if_icmplt if_12_else

iconst_2
istore_2

goto if_12_out
if_12_else:


iconst_4
istore_2

if_12_out:
iload_2
ireturn
.end method
.method public static main([Ljava/lang/String;)V
.limit stack 10
.limit locals 10

iconst_2
istore_0


iconst_3
istore_1


iload_0
iload_1
invokestatic aval3/f(II)I
astore_0

iload_0
invokestatic io/println(I)V

bipush 6
astore_0


iload_0
iload_1
invokestatic aval3/f(II)I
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

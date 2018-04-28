.class public all
.super java/lang/Object

.field static a I
.field static b I = 1
.method public static main([Ljava/lang/String;)V
.limit stack 10
.limit locals 10

getstatic all/a I
getstatic all/b I
iadd
istore_3


getstatic all/a I
getstatic all/b I
isub
istore_0


getstatic all/a I
getstatic all/b I
imul
istore_2


getstatic all/a I
getstatic all/b I
idiv
istore_1

ldc "sum = "
iload_3
invokestatic io/println(Ljava/lang/String;I)V
ldc "dif = "
iload_0
invokestatic io/println(Ljava/lang/String;I)V
ldc "mul = "
iload_2
invokestatic io/println(Ljava/lang/String;I)V
ldc "div = "
iload_1
invokestatic io/println(Ljava/lang/String;I)V
return
.end method

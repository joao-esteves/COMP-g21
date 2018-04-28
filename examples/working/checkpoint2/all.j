.class public all
.super java/lang/Object

.field static a I
.field static b I
.method public static funcAbove(II)I
.limit stack 10
.limit locals 10
ldc "arg1 = "
iload_0
invokestatic io/println(Ljava/lang/String;I)V
ldc "arg2 = "
iload_1
invokestatic io/println(Ljava/lang/String;I)V

iload_1
iload_0
iadd
istore_2

invokestatic io/println()V
iload_2
ireturn
.end method
.method public static main([Ljava/lang/String;)V
.limit stack 10
.limit locals 10
ldc "a = "
iload_-1
invokestatic io/println(Ljava/lang/String;I)V
ldc "b = "
iload_-1
invokestatic io/println(Ljava/lang/String;I)V
ldc "1 = "
iconst_1
invokestatic io/println(Ljava/lang/String;I)V
invokestatic io/println()V
invokestatic io/println()V
invokestatic io/println()V
invokestatic io/println()V

getstatic all/b I
getstatic all/a I
iadd
istore_0

ldc "c = "
iload_0
invokestatic io/println(Ljava/lang/String;I)V
invokestatic io/println()V
invokestatic io/println()V
return
.end method
.method public static funcBelow(II)I
.limit stack 10
.limit locals 10
ldc "arg1 = "
iload_0
invokestatic io/println(Ljava/lang/String;I)V
ldc "arg2 = "
iload_1
invokestatic io/println(Ljava/lang/String;I)V

iload_1
iload_0
iadd
istore_2

invokestatic io/println()V
iload_2
ireturn
.end method

.class public program1
.super java/lang/Object

.field static data [I
.field static mx I
.field static mn I
.method public static det(I)V
.limit stack 10
.limit locals 10

iconst_0
istore_3


iconst_1
isub
istore_4

return
.end method
.method public static main([Ljava/lang/String;)V
.limit stack 10
.limit locals 10
getstatic program1/data [I
invokestatic program1/det(I)I
ldc "max: "
getstatic program1/mx I
invokestatic io/println(Ljava/lang/String;I)V
ldc "min: "
getstatic program1/mn I
invokestatic io/println(Ljava/lang/String;I)V
return
.end method

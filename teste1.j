.class public program1
.super java/lang/Object

.method public static det(I)V
.limit stack 10
.limit locals 10

iconst_0
istore_4


iconst_1
isub
istore_6

return
.end method
.method public static main([Ljava/lang/String;)V
.limit stack 10
.limit locals 10
iload_null
invokestatic program1/det(I)I
ldc "max: "
iload_null
invokestatic io/println(Ljava/lang/String;I)V
ldc "min: "
iload_null
invokestatic io/println(Ljava/lang/String;I)V
return
.end method

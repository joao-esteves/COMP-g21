.class public arrayFill1
.super java/lang/Object

.method public static main([Ljava/lang/String;)V
.limit stack 10
.limit locals 20

iconst_3
newarray int
astore_0


iconst_1
astore_0


aload_0
bipush 1
iaload
istore_1

iload_1
invokestatic io/println(I)V
return
.end method
.method public static <clinit>()V
.limit stack 10
.limit locals 10
return
.end method

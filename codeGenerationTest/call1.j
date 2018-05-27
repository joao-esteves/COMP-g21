.class public call1
.super java/lang/Object

.method public static arrayreturn()[I
.limit stack 1024
.limit locals 1024

iconst_5
newarray int
astore_0

aload_0
areturn
.end method
.method public static main([Ljava/lang/String;)V
.limit stack 1024
.limit locals 1024

iconst_0
istore_0


invokestatic call1/arrayreturn()[I
istore_0

return
.end method
.method public static <clinit>()V
.limit stack 10
.limit locals 10
return
.end method

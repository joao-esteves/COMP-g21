.class public call1
.super java/lang/Object

.method public static arrayReturn()[I
.limit stack 10
.limit locals 10

iconst_5
newarray int
astore_0

aload_0
areturn
.end method
.method public static main([Ljava/lang/String;)V
.limit stack 10
.limit locals 10

iconst_1
newarray int
astore_0


invokestatic call1/arrayReturn()[I
astore_0

return
.end method
.method public static <clinit>()V
.limit stack 10
.limit locals 10
return
.end method

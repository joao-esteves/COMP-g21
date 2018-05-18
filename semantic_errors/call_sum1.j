.class public call_sum1
.super java/lang/Object

.method public static arrRet()[I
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

invokestatic call_sum1/arrRet()[I
istore_2


iload_2
iconst_1
iadd
istore_3


invokestatic call_sum1/arrRet()[I
iconst_1
iadd
istore_0


invokestatic call_sum1/arrRet()[I
invokestatic call_sum1/arrRet()[I
iadd
istore_1

return
.end method
.method public static <clinit>()V
.limit stack 10
.limit locals 10
return
.end method

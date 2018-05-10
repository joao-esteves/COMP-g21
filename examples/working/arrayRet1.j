.class public arrayRet1
.super java/lang/Object

.method public static func()[I
.limit stack 10
.limit locals 10

iconst_5
newarray int
astore_0


aload_0
bipush 1
iconst_1
iastore

aload_0
areturn
.end method
.method public static main([Ljava/lang/String;)V
.limit stack 10
.limit locals 10

invokestatic arrayRet1/func()[I
astore_1


aload_1
bipush 1
iaload
istore_0

iload_0
invokestatic io/println(I)V
return
.end method
.method public static <clinit>()V
.limit stack 10
.limit locals 10
return
.end method

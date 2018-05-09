.class public array5
.super java/lang/Object

.field static e I = 1
.method public static main([Ljava/lang/String;)V
.limit stack 10
.limit locals 10

aload_0
bipush 5
newarray int
astore_0


iconst_1
istore_1


aload_0
iload_1
iconst_1
iastore


aload_0
iload_1
iaload
istore_2

ldc "c="
iload_2
invokestatic io/println(Ljava/lang/String;I)V
return
.end method
.method public static <clinit>()V
.limit stack 10
.limit locals 10
return
.end method

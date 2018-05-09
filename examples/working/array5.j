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


iconst_2
istore_1


aload_0
bipush 1
iconst_3
iastore


aload_0
iload_1
iconst_4
iastore


aload_0
bipush 1
iaload
aload_0
iload_1
iaload
iadd
istore_2

ldc "a ="
iload_0
invokestatic io/println(Ljava/lang/String;I)V
return
.end method
.method public static <clinit>()V
.limit stack 10
.limit locals 10
return
.end method

.class public static1
.super java/lang/Object

.field static a I = 1
.method public static main([Ljava/lang/String;)V
.limit stack 1024
.limit locals 1024

iconst_2
putstatic static1/a I

ldc "a="
getstatic static1/a I
invokestatic io/println(Ljava/lang/String;I)V
return
.end method
.method public static <clinit>()V
.limit stack 10
.limit locals 10
return
.end method

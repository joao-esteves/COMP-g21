.class public anabela
.super java/lang/Object

.field static b [I
.method public static main([Ljava/lang/String;)V
.limit stack 10
.limit locals 10

aload_-1
bipush 1
bipush 10
iastore

invokestatic io/println()V
return
.end method
.method public static <clinit>()V
.limit stack 10
.limit locals 10
bipush 10
newarray int
putstatic anabela/b [I
return
.end method

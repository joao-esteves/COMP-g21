.class public f
.super java/lang/Object

.method public static f3()V
.limit stack 10
.limit locals 10
ldc "aqui"
invokestatic io/println(Ljava/lang/String;)V
return
.end method
.method public static f1()V
.limit stack 10
.limit locals 10
invokestatic f/f2()V
invokestatic f/f3()V
return
.end method
.method public static f2()V
.limit stack 10
.limit locals 10
ldc "aqui"
invokestatic io/println(Ljava/lang/String;)V
return
.end method
.method public static <clinit>()V
.limit stack 10
.limit locals 10
return
.end method

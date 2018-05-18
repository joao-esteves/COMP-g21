.class public anabela
.super java/lang/Object

.field static a I
.field static b I = 0
.field static c I = 2
.method public static main([Ljava/lang/String;)V
.limit stack 10
.limit locals 10

iconst_1
istore_0

while_0_begin:
getstatic anabela/b I
getstatic anabela/c I
iload_0
iadd
if_icmpge while_0_out

getstatic anabela/b I
getstatic anabela/c I
imul
putstatic anabela/a I

goto while_0_begin
while_0_out:
return
.end method
.method public static <clinit>()V
.limit stack 10
.limit locals 10
return
.end method

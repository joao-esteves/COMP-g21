.class public program1
.super java/lang/Object

.field static data [I
.field static mx I
.field static mn I
.method public static det([I)V
.limit stack 10
.limit locals 20

iconst_0
istore_3


aload_0
arraylength
iconst_1
isub
istore 4

while_0_begin:
iload_3
iload 4
if_icmpge while_0_out

aload_0
iload_3
iaload
istore_1


iload_3
iconst_1
iadd
istore_3


aload_0
iload_3
iaload
istore_2


iload_1
iload_2
invokestatic library1/max(II)V
putstatic program1/mx I


iload_1
iload_2
invokestatic library1/min(II)V
putstatic program1/mn I

goto while_0_begin
while_0_out:
return
.end method
.method public static main([Ljava/lang/String;)V
.limit stack 10
.limit locals 20
getstatic program1/data [I
invokestatic program1/det([I)V
ldc "max: "
getstatic program1/mx I
invokestatic io/println(Ljava/lang/String;I)V
ldc "min: "
getstatic program1/mn I
invokestatic io/println(Ljava/lang/String;I)V
return
.end method
.method public static <clinit>()V
.limit stack 10
.limit locals 10
bipush 100
newarray int
putstatic program1/data [I
return
.end method

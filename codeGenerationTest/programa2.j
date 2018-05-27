.class public programa2
.super java/lang/Object

.method public static f1([I)[I
.limit stack 1024
.limit locals 1024

iconst_0
istore_2


aload_0
arraylength
istore_3


iload_3
newarray int
astore_1

while_8_begin:
iload_2
aload_0
arraylength
if_icmpge while_8_out

aload_1
iload_2
aload_0
iload_2
iaload
iastore


iload_2
iconst_1
iadd
istore_2

goto while_8_begin
while_8_out:
aload_1
areturn
.end method
.method public static f2(I)[I
.limit stack 1024
.limit locals 1024

iload_0
newarray int
astore_1


iconst_1
istore_2
iconst_0
istore_3
while_9_begin:
iload_3
aload_1
arraylength
if_icmpge while_9_out
aload_1
iload_3
iload_2
iastore
iload_3
iconst_1
iadd
istore_3
goto while_9_begin
while_9_out:

aload_1
areturn
.end method
.method public static main([Ljava/lang/String;)V
.limit stack 1024
.limit locals 1024

bipush 100
newarray int
astore_1


aload_1
bipush 0
iconst_1
iastore


aload_1
bipush 99
iconst_2
iastore


aload_1
invokestatic programa2/f1([I)[I
astore_0


aload_0
bipush 0
iaload
istore_3


aload_0
bipush 99
iaload
istore_2

ldc "first: "
iload_3
invokestatic io/println(Ljava/lang/String;I)V
ldc "last: "
iload_2
invokestatic io/println(Ljava/lang/String;I)V

bipush 100
invokestatic programa2/f2(I)[I
astore_0


aload_0
bipush 0
iaload
istore_3


aload_0
bipush 99
iaload
istore_2

ldc "first: "
iload_3
invokestatic io/println(Ljava/lang/String;I)V
ldc "last: "
iload_2
invokestatic io/println(Ljava/lang/String;I)V
return
.end method
.method public static <clinit>()V
.limit stack 10
.limit locals 10
return
.end method

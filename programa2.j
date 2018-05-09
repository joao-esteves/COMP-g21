.class public programa2
.super java/lang/Object

.method public static f1(I)[I
.limit stack 10
.limit locals 10

iconst_0
istore_2


istore_3


aload_1
iload_3
newarray int
astore_1

while_7_begin:
if_icmpge while_7_out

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

goto while_7_begin
while_7_out:
iload_1
ireturn
.end method
.method public static f2(I)[I
.limit stack 10
.limit locals 10

aload_1
iload_0
newarray int
astore_1


iconst_1
astore_1

iload_1
ireturn
.end method
.method public static main([Ljava/lang/String;)V
.limit stack 10
.limit locals 10

aload_1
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


iload_1
invokestatic programa2/f1(I)I
istore_0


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
invokestatic programa2/f2(I)I
istore_0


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

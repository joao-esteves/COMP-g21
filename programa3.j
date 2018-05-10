.class public programa3
.super java/lang/Object

.method public static f1(I)[I
.limit stack 10
.limit locals 10

iconst_0
istore_2


iload_0
newarray int
astore_1

while_8_begin:
iload_2
if_icmpge while_8_out

aload_0
iload_2
iaload
putstatic programa3/a I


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
.limit stack 10
.limit locals 10

iload_0
newarray int
astore_1


iconst_1
astore_1

aload_1
areturn
.end method
.method public static main([Ljava/lang/String;)V
.limit stack 10
.limit locals 10

bipush 100
newarray int
astore_1


iconst_1
putstatic programa3/b I


iconst_2
putstatic programa3/b I


iload_1
invokestatic programa3/f1(I)[I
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
invokestatic programa3/f2(I)[I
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

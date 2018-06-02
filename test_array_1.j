.class public test_array
.super java/lang/Object

.field static a I = 1
.field static b [I
.field static c [I
.field static N I = 100
.field static d [I
.method public static <clinit>()V
.limit stack 10
.limit locals 10
iconst_1
newarray int
putstatic test_array/b [I
bipush 20
newarray int
putstatic test_array/c [I
bipush 100
newarray int
putstatic test_array/d [I
return
.end method

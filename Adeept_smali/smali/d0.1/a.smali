.class public final Ld0/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LQ/b;


# instance fields
.field public b:LE/h;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final e(LQ/a;)V
    .locals 1

    .line 1
    const-string v0, "p0"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lp0/h;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Ld0/a;->b:LE/h;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1, v0}, LE/h;->k(LU/k;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    iput-object v0, p0, Ld0/a;->b:LE/h;

    .line 15
    .line 16
    return-void
.end method

.method public final g(LQ/a;)V
    .locals 4

    .line 1
    const-string v0, "binding"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lp0/h;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p1, LQ/a;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, LU/f;

    .line 9
    .line 10
    const-string v1, "getBinaryMessenger(...)"

    .line 11
    .line 12
    invoke-static {v0, v1}, Lp0/h;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p1, LQ/a;->a:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast p1, Landroid/content/Context;

    .line 18
    .line 19
    const-string v1, "getApplicationContext(...)"

    .line 20
    .line 21
    invoke-static {p1, v1}, Lp0/h;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    new-instance v1, LE/h;

    .line 25
    .line 26
    const-string v2, "PonnamKarthik/fluttertoast"

    .line 27
    .line 28
    invoke-direct {v1, v0, v2}, LE/h;-><init>(LU/f;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iput-object v1, p0, Ld0/a;->b:LE/h;

    .line 32
    .line 33
    new-instance v0, LA/a;

    .line 34
    .line 35
    const/16 v2, 0x10

    .line 36
    .line 37
    const/4 v3, 0x0

    .line 38
    invoke-direct {v0, v2, v3}, LA/a;-><init>(IZ)V

    .line 39
    .line 40
    .line 41
    iput-object p1, v0, LA/a;->c:Ljava/lang/Object;

    .line 42
    .line 43
    invoke-virtual {v1, v0}, LE/h;->k(LU/k;)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

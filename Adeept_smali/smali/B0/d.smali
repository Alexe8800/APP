.class public final LB0/d;
.super Li0/f;
.source "SourceFile"

# interfaces
.implements Lo0/p;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:LA0/b;


# direct methods
.method public constructor <init>(LA0/b;Lg0/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LB0/d;->h:LA0/b;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Li0/f;-><init>(Lg0/d;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Lg0/d;)Lg0/d;
    .locals 2

    .line 1
    new-instance v0, LB0/d;

    .line 2
    .line 3
    iget-object v1, p0, LB0/d;->h:LA0/b;

    .line 4
    .line 5
    invoke-direct {v0, v1, p2}, LB0/d;-><init>(LA0/b;Lg0/d;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, LB0/d;->g:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
.end method

.method public final d(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lz0/q;

    .line 2
    .line 3
    check-cast p2, Lg0/d;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LB0/d;->b(Ljava/lang/Object;Lg0/d;)Lg0/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, LB0/d;

    .line 10
    .line 11
    sget-object p2, Le0/g;->a:Le0/g;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, LB0/d;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public final e(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    sget-object v0, Lh0/a;->b:Lh0/a;

    .line 2
    .line 3
    iget v1, p0, LB0/d;->f:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    invoke-static {p1}, LE0/a;->x(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 17
    .line 18
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p1

    .line 22
    :cond_1
    invoke-static {p1}, LE0/a;->x(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, LB0/d;->g:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast p1, Lz0/q;

    .line 28
    .line 29
    iput v2, p0, LB0/d;->f:I

    .line 30
    .line 31
    iget-object v1, p0, LB0/d;->h:LA0/b;

    .line 32
    .line 33
    invoke-virtual {v1, p1, p0}, LA0/b;->b(Lz0/q;Lg0/d;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    if-ne p1, v0, :cond_2

    .line 38
    .line 39
    return-object v0

    .line 40
    :cond_2
    :goto_0
    sget-object p1, Le0/g;->a:Le0/g;

    .line 41
    .line 42
    return-object p1
.end method

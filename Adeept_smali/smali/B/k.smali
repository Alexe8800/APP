.class public final LB/k;
.super Li0/f;
.source "SourceFile"

# interfaces
.implements Lo0/p;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:LB/b;

.field public final synthetic i:Landroid/app/Activity;


# direct methods
.method public constructor <init>(LB/b;Landroid/app/Activity;Lg0/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LB/k;->h:LB/b;

    .line 2
    .line 3
    iput-object p2, p0, LB/k;->i:Landroid/app/Activity;

    .line 4
    .line 5
    invoke-direct {p0, p3}, Li0/f;-><init>(Lg0/d;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Lg0/d;)Lg0/d;
    .locals 3

    .line 1
    new-instance v0, LB/k;

    .line 2
    .line 3
    iget-object v1, p0, LB/k;->i:Landroid/app/Activity;

    .line 4
    .line 5
    iget-object v2, p0, LB/k;->h:LB/b;

    .line 6
    .line 7
    invoke-direct {v0, v2, v1, p2}, LB/k;-><init>(LB/b;Landroid/app/Activity;Lg0/d;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, LB/k;->g:Ljava/lang/Object;

    .line 11
    .line 12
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
    invoke-virtual {p0, p1, p2}, LB/k;->b(Ljava/lang/Object;Lg0/d;)Lg0/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, LB/k;

    .line 10
    .line 11
    sget-object p2, Le0/g;->a:Le0/g;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, LB/k;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public final e(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    sget-object v0, Lh0/a;->b:Lh0/a;

    .line 2
    .line 3
    iget v1, p0, LB/k;->f:I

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
    iget-object p1, p0, LB/k;->g:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast p1, Lz0/q;

    .line 28
    .line 29
    new-instance v1, LB/i;

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    invoke-direct {v1, v3, p1}, LB/i;-><init>(ILjava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    iget-object v3, p0, LB/k;->h:LB/b;

    .line 36
    .line 37
    iget-object v4, v3, LB/b;->c:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast v4, LC/a;

    .line 40
    .line 41
    new-instance v5, Lr/e;

    .line 42
    .line 43
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 44
    .line 45
    .line 46
    iget-object v6, p0, LB/k;->i:Landroid/app/Activity;

    .line 47
    .line 48
    invoke-interface {v4, v6, v5, v1}, LC/a;->b(Landroid/content/Context;Lr/e;LB/i;)V

    .line 49
    .line 50
    .line 51
    new-instance v4, LB/j;

    .line 52
    .line 53
    invoke-direct {v4, v3, v1}, LB/j;-><init>(LB/b;LB/i;)V

    .line 54
    .line 55
    .line 56
    iput v2, p0, LB/k;->f:I

    .line 57
    .line 58
    invoke-static {p1, v4, p0}, Lz0/j;->a(Lz0/q;LB/j;Li0/b;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    if-ne p1, v0, :cond_2

    .line 63
    .line 64
    return-object v0

    .line 65
    :cond_2
    :goto_0
    sget-object p1, Le0/g;->a:Le0/g;

    .line 66
    .line 67
    return-object p1
.end method

.class public LC0/u;
.super Lx0/a;
.source "SourceFile"

# interfaces
.implements Li0/c;


# instance fields
.field public final e:Li0/f;


# direct methods
.method public constructor <init>(Lg0/i;Li0/f;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, v0}, Lx0/a;-><init>(Lg0/i;Z)V

    .line 3
    .line 4
    .line 5
    iput-object p2, p0, LC0/u;->e:Li0/f;

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final g()Li0/c;
    .locals 2

    .line 1
    iget-object v0, p0, LC0/u;->e:Li0/f;

    .line 2
    .line 3
    instance-of v1, v0, Li0/c;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    return-object v0
.end method

.method public final m(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, LC0/u;->e:Li0/f;

    .line 2
    .line 3
    invoke-static {v0}, La/a;->m(Lg0/d;)Lg0/d;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    instance-of v1, p1, Lx0/k;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    check-cast p1, Lx0/k;

    .line 12
    .line 13
    iget-object p1, p1, Lx0/k;->a:Ljava/lang/Throwable;

    .line 14
    .line 15
    invoke-static {p1}, LE0/a;->j(Ljava/lang/Throwable;)Le0/c;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    :cond_0
    const/4 v1, 0x0

    .line 20
    invoke-static {v0, p1, v1}, LC0/a;->h(Lg0/d;Ljava/lang/Object;Lo0/l;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final n(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, LC0/u;->e:Li0/f;

    .line 2
    .line 3
    instance-of v1, p1, Lx0/k;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast p1, Lx0/k;

    .line 8
    .line 9
    iget-object p1, p1, Lx0/k;->a:Ljava/lang/Throwable;

    .line 10
    .line 11
    invoke-static {p1}, LE0/a;->j(Ljava/lang/Throwable;)Le0/c;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    :cond_0
    invoke-virtual {v0, p1}, Li0/b;->c(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

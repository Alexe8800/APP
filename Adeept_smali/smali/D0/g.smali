.class public abstract LD0/g;
.super Lx0/E;
.source "SourceFile"


# instance fields
.field public d:LD0/b;


# virtual methods
.method public final c(Lg0/i;Ljava/lang/Runnable;)V
    .locals 2

    .line 1
    iget-object p1, p0, LD0/g;->d:LD0/b;

    .line 2
    .line 3
    sget-object v0, LD0/b;->i:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    .line 4
    .line 5
    sget-object v0, LD0/k;->g:LD0/i;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {p1, p2, v0, v1}, LD0/b;->b(Ljava/lang/Runnable;LD0/i;Z)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

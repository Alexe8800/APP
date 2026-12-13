.class public final LC0/h;
.super Lx0/x;
.source "SourceFile"

# interfaces
.implements Li0/c;
.implements Lg0/d;


# static fields
.field public static final i:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;


# instance fields
.field private volatile _reusableCancellableContinuation:Ljava/lang/Object;

.field public final e:Lx0/p;

.field public final f:Li0/b;

.field public g:Ljava/lang/Object;

.field public final h:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const-class v0, Ljava/lang/Object;

    .line 2
    .line 3
    const-string v1, "_reusableCancellableContinuation"

    .line 4
    .line 5
    const-class v2, LC0/h;

    .line 6
    .line 7
    invoke-static {v2, v0, v1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, LC0/h;->i:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Lx0/p;Li0/b;)V
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    invoke-direct {p0, v0}, Lx0/x;-><init>(I)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, LC0/h;->e:Lx0/p;

    .line 6
    .line 7
    iput-object p2, p0, LC0/h;->f:Li0/b;

    .line 8
    .line 9
    sget-object p1, LC0/a;->c:LC0/x;

    .line 10
    .line 11
    iput-object p1, p0, LC0/h;->g:Ljava/lang/Object;

    .line 12
    .line 13
    iget-object p1, p2, Li0/b;->c:Lg0/i;

    .line 14
    .line 15
    invoke-static {p1}, Lp0/h;->b(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    invoke-static {p1}, LC0/a;->k(Lg0/i;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, LC0/h;->h:Ljava/lang/Object;

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/util/concurrent/CancellationException;)V
    .locals 1

    .line 1
    instance-of v0, p1, Lx0/l;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lx0/l;

    .line 6
    .line 7
    iget-object p1, p1, Lx0/l;->b:Lo0/l;

    .line 8
    .line 9
    invoke-interface {p1, p2}, Lo0/l;->h(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final c(Ljava/lang/Object;)V
    .locals 9

    .line 1
    iget-object v0, p0, LC0/h;->f:Li0/b;

    .line 2
    .line 3
    iget-object v1, v0, Li0/b;->c:Lg0/i;

    .line 4
    .line 5
    invoke-static {v1}, Lp0/h;->b(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-static {p1}, Le0/d;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    const/4 v3, 0x0

    .line 13
    if-nez v2, :cond_0

    .line 14
    .line 15
    move-object v4, p1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    new-instance v4, Lx0/k;

    .line 18
    .line 19
    invoke-direct {v4, v2, v3}, Lx0/k;-><init>(Ljava/lang/Throwable;Z)V

    .line 20
    .line 21
    .line 22
    :goto_0
    iget-object v2, p0, LC0/h;->e:Lx0/p;

    .line 23
    .line 24
    invoke-virtual {v2}, Lx0/p;->g()Z

    .line 25
    .line 26
    .line 27
    move-result v5

    .line 28
    if-eqz v5, :cond_1

    .line 29
    .line 30
    iput-object v4, p0, LC0/h;->g:Ljava/lang/Object;

    .line 31
    .line 32
    iput v3, p0, Lx0/x;->d:I

    .line 33
    .line 34
    invoke-virtual {v2, v1, p0}, Lx0/p;->c(Lg0/i;Ljava/lang/Runnable;)V

    .line 35
    .line 36
    .line 37
    goto :goto_3

    .line 38
    :cond_1
    invoke-static {}, Lx0/a0;->a()Lx0/D;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    iget-wide v5, v1, Lx0/D;->d:J

    .line 43
    .line 44
    const-wide v7, 0x100000000L

    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    cmp-long v2, v5, v7

    .line 50
    .line 51
    if-ltz v2, :cond_3

    .line 52
    .line 53
    iput-object v4, p0, LC0/h;->g:Ljava/lang/Object;

    .line 54
    .line 55
    iput v3, p0, Lx0/x;->d:I

    .line 56
    .line 57
    iget-object p1, v1, Lx0/D;->f:Lf0/c;

    .line 58
    .line 59
    if-nez p1, :cond_2

    .line 60
    .line 61
    new-instance p1, Lf0/c;

    .line 62
    .line 63
    invoke-direct {p1}, Lf0/c;-><init>()V

    .line 64
    .line 65
    .line 66
    iput-object p1, v1, Lx0/D;->f:Lf0/c;

    .line 67
    .line 68
    :cond_2
    invoke-virtual {p1, p0}, Lf0/c;->addLast(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    goto :goto_3

    .line 72
    :cond_3
    const/4 v2, 0x1

    .line 73
    invoke-virtual {v1, v2}, Lx0/D;->k(Z)V

    .line 74
    .line 75
    .line 76
    :try_start_0
    iget-object v2, v0, Li0/b;->c:Lg0/i;

    .line 77
    .line 78
    invoke-static {v2}, Lp0/h;->b(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    iget-object v3, p0, LC0/h;->h:Ljava/lang/Object;

    .line 82
    .line 83
    invoke-static {v2, v3}, LC0/a;->l(Lg0/i;Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 87
    :try_start_1
    invoke-virtual {v0, p1}, Li0/b;->c(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 88
    .line 89
    .line 90
    :try_start_2
    invoke-static {v2, v3}, LC0/a;->g(Lg0/i;Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    :cond_4
    invoke-virtual {v1}, Lx0/D;->l()Z

    .line 94
    .line 95
    .line 96
    move-result p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 97
    if-nez p1, :cond_4

    .line 98
    .line 99
    :goto_1
    invoke-virtual {v1}, Lx0/D;->i()V

    .line 100
    .line 101
    .line 102
    goto :goto_3

    .line 103
    :catchall_0
    move-exception p1

    .line 104
    goto :goto_2

    .line 105
    :catchall_1
    move-exception p1

    .line 106
    :try_start_3
    invoke-static {v2, v3}, LC0/a;->g(Lg0/i;Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 110
    :goto_2
    const/4 v0, 0x0

    .line 111
    :try_start_4
    invoke-virtual {p0, p1, v0}, Lx0/x;->h(Ljava/lang/Throwable;Ljava/lang/Throwable;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 112
    .line 113
    .line 114
    goto :goto_1

    .line 115
    :goto_3
    return-void

    .line 116
    :catchall_2
    move-exception p1

    .line 117
    invoke-virtual {v1}, Lx0/D;->i()V

    .line 118
    .line 119
    .line 120
    throw p1
.end method

.method public final d()Lg0/d;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final g()Li0/c;
    .locals 2

    .line 1
    iget-object v0, p0, LC0/h;->f:Li0/b;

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

.method public final i()Lg0/i;
    .locals 1

    .line 1
    iget-object v0, p0, LC0/h;->f:Li0/b;

    .line 2
    .line 3
    iget-object v0, v0, Li0/b;->c:Lg0/i;

    .line 4
    .line 5
    invoke-static {v0}, Lp0/h;->b(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public final j()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, LC0/h;->g:Ljava/lang/Object;

    .line 2
    .line 3
    sget-object v1, LC0/a;->c:LC0/x;

    .line 4
    .line 5
    iput-object v1, p0, LC0/h;->g:Ljava/lang/Object;

    .line 6
    .line 7
    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "DispatchedContinuation["

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, LC0/h;->e:Lx0/p;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", "

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, LC0/h;->f:Li0/b;

    .line 19
    .line 20
    invoke-static {v1}, Lx0/t;->h(Lg0/d;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const/16 v1, 0x5d

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    return-object v0
.end method

.class public final synthetic Lb0/o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lb0/q;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:J


# direct methods
.method public synthetic constructor <init>(Lb0/q;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb0/o;->b:Lb0/q;

    iput-object p2, p0, Lb0/o;->c:Ljava/lang/String;

    iput-object p3, p0, Lb0/o;->d:Ljava/lang/String;

    iput-object p4, p0, Lb0/o;->e:Ljava/lang/String;

    iput-object p5, p0, Lb0/o;->f:Ljava/lang/String;

    iput-wide p6, p0, Lb0/o;->g:J

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 13

    .line 1
    const/4 v0, 0x4

    .line 2
    const/4 v1, 0x0

    .line 3
    new-instance v2, Lb0/p;

    .line 4
    .line 5
    invoke-direct {v2, v1}, Lb0/p;-><init>(I)V

    .line 6
    .line 7
    .line 8
    iget-object v3, p0, Lb0/o;->b:Lb0/q;

    .line 9
    .line 10
    iget-object v4, v3, Lb0/q;->a:Lb0/m;

    .line 11
    .line 12
    iget-object v5, p0, Lb0/o;->c:Ljava/lang/String;

    .line 13
    .line 14
    const-string v6, "urlArg"

    .line 15
    .line 16
    invoke-static {v5, v6}, Lp0/h;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iget-object v6, p0, Lb0/o;->d:Ljava/lang/String;

    .line 20
    .line 21
    const-string v7, "userAgentArg"

    .line 22
    .line 23
    invoke-static {v6, v7}, Lp0/h;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget-object v7, p0, Lb0/o;->e:Ljava/lang/String;

    .line 27
    .line 28
    const-string v8, "contentDispositionArg"

    .line 29
    .line 30
    invoke-static {v7, v8}, Lp0/h;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    iget-object v8, p0, Lb0/o;->f:Ljava/lang/String;

    .line 34
    .line 35
    const-string v9, "mimetypeArg"

    .line 36
    .line 37
    invoke-static {v8, v9}, Lp0/h;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    iget-object v4, v4, Lb0/m;->a:Lb0/K;

    .line 41
    .line 42
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v4}, Lb0/K;->a()LU/j;

    .line 46
    .line 47
    .line 48
    move-result-object v9

    .line 49
    new-instance v10, LQ/a;

    .line 50
    .line 51
    const-string v11, "dev.flutter.pigeon.webview_flutter_android.DownloadListener.onDownloadStart"

    .line 52
    .line 53
    const/4 v12, 0x0

    .line 54
    iget-object v4, v4, Lb0/K;->a:LU/f;

    .line 55
    .line 56
    invoke-direct {v10, v4, v11, v9, v12}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 57
    .line 58
    .line 59
    iget-wide v11, p0, Lb0/o;->g:J

    .line 60
    .line 61
    invoke-static {v11, v12}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    const/4 v9, 0x6

    .line 66
    new-array v9, v9, [Ljava/lang/Object;

    .line 67
    .line 68
    aput-object v3, v9, v1

    .line 69
    .line 70
    const/4 v1, 0x1

    .line 71
    aput-object v5, v9, v1

    .line 72
    .line 73
    const/4 v1, 0x2

    .line 74
    aput-object v6, v9, v1

    .line 75
    .line 76
    const/4 v1, 0x3

    .line 77
    aput-object v7, v9, v1

    .line 78
    .line 79
    aput-object v8, v9, v0

    .line 80
    .line 81
    const/4 v1, 0x5

    .line 82
    aput-object v4, v9, v1

    .line 83
    .line 84
    invoke-static {v9}, Lf0/f;->C([Ljava/lang/Object;)Ljava/util/List;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    new-instance v3, Lb0/x;

    .line 89
    .line 90
    invoke-direct {v3, v0, v2}, Lb0/x;-><init>(ILjava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v10, v1, v3}, LQ/a;->d(Ljava/lang/Object;LU/c;)V

    .line 94
    .line 95
    .line 96
    return-void
.end method

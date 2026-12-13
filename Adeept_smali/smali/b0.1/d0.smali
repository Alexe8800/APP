.class public final synthetic Lb0/d0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lb0/e0;

.field public final synthetic c:I

.field public final synthetic d:I

.field public final synthetic e:I

.field public final synthetic f:I


# direct methods
.method public synthetic constructor <init>(Lb0/e0;IIII)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb0/d0;->b:Lb0/e0;

    iput p2, p0, Lb0/d0;->c:I

    iput p3, p0, Lb0/d0;->d:I

    iput p4, p0, Lb0/d0;->e:I

    iput p5, p0, Lb0/d0;->f:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v2, 0x4

    .line 4
    iget v3, v0, Lb0/d0;->c:I

    .line 5
    .line 6
    int-to-long v3, v3

    .line 7
    iget v5, v0, Lb0/d0;->d:I

    .line 8
    .line 9
    int-to-long v5, v5

    .line 10
    iget v7, v0, Lb0/d0;->e:I

    .line 11
    .line 12
    int-to-long v7, v7

    .line 13
    iget v9, v0, Lb0/d0;->f:I

    .line 14
    .line 15
    int-to-long v9, v9

    .line 16
    new-instance v11, Lb0/p;

    .line 17
    .line 18
    invoke-direct {v11, v2}, Lb0/p;-><init>(I)V

    .line 19
    .line 20
    .line 21
    iget-object v12, v0, Lb0/d0;->b:Lb0/e0;

    .line 22
    .line 23
    iget-object v13, v12, Lb0/e0;->a:Lb0/m;

    .line 24
    .line 25
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    iget-object v13, v13, Lb0/m;->a:Lb0/K;

    .line 29
    .line 30
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v13}, Lb0/K;->a()LU/j;

    .line 34
    .line 35
    .line 36
    move-result-object v14

    .line 37
    new-instance v15, LQ/a;

    .line 38
    .line 39
    const-string v2, "dev.flutter.pigeon.webview_flutter_android.WebView.onScrollChanged"

    .line 40
    .line 41
    const/4 v1, 0x0

    .line 42
    iget-object v13, v13, Lb0/K;->a:LU/f;

    .line 43
    .line 44
    invoke-direct {v15, v13, v2, v14, v1}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 45
    .line 46
    .line 47
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    const/4 v5, 0x5

    .line 64
    new-array v5, v5, [Ljava/lang/Object;

    .line 65
    .line 66
    const/4 v6, 0x0

    .line 67
    aput-object v12, v5, v6

    .line 68
    .line 69
    const/4 v6, 0x1

    .line 70
    aput-object v1, v5, v6

    .line 71
    .line 72
    const/4 v1, 0x2

    .line 73
    aput-object v2, v5, v1

    .line 74
    .line 75
    const/4 v1, 0x3

    .line 76
    aput-object v3, v5, v1

    .line 77
    .line 78
    const/4 v1, 0x4

    .line 79
    aput-object v4, v5, v1

    .line 80
    .line 81
    invoke-static {v5}, Lf0/f;->C([Ljava/lang/Object;)Ljava/util/List;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    new-instance v2, Lb0/G;

    .line 86
    .line 87
    invoke-direct {v2, v6, v11}, Lb0/G;-><init>(ILo0/l;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v15, v1, v2}, LQ/a;->d(Ljava/lang/Object;LU/c;)V

    .line 91
    .line 92
    .line 93
    return-void
.end method

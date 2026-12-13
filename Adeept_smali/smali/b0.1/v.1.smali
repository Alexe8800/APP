.class public final synthetic Lb0/v;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lb0/v;->b:I

    iput-object p2, p0, Lb0/v;->c:Ljava/lang/Object;

    iput-object p3, p0, Lb0/v;->d:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 10

    .line 1
    iget-object v0, p0, Lb0/v;->d:Ljava/lang/Object;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    iget-object v2, p0, Lb0/v;->c:Ljava/lang/Object;

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    iget v4, p0, Lb0/v;->b:I

    .line 8
    .line 9
    packed-switch v4, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    check-cast v2, Landroidx/profileinstaller/ProfileInstallerInitializer;

    .line 13
    .line 14
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 18
    .line 19
    const/16 v4, 0x1c

    .line 20
    .line 21
    if-lt v2, v4, :cond_0

    .line 22
    .line 23
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-static {v2}, Lr/m;->a(Landroid/os/Looper;)Landroid/os/Handler;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    new-instance v2, Landroid/os/Handler;

    .line 33
    .line 34
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    invoke-direct {v2, v4}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 39
    .line 40
    .line 41
    :goto_0
    new-instance v4, Ljava/util/Random;

    .line 42
    .line 43
    invoke-direct {v4}, Ljava/util/Random;-><init>()V

    .line 44
    .line 45
    .line 46
    const/16 v5, 0x3e8

    .line 47
    .line 48
    invoke-static {v5, v1}, Ljava/lang/Math;->max(II)I

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    invoke-virtual {v4, v1}, Ljava/util/Random;->nextInt(I)I

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    new-instance v4, Lr/i;

    .line 57
    .line 58
    check-cast v0, Landroid/content/Context;

    .line 59
    .line 60
    invoke-direct {v4, v0, v3}, Lr/i;-><init>(Landroid/content/Context;I)V

    .line 61
    .line 62
    .line 63
    add-int/lit16 v1, v1, 0x1388

    .line 64
    .line 65
    int-to-long v0, v1

    .line 66
    invoke-virtual {v2, v4, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    :pswitch_0
    new-instance v4, Lb0/p;

    .line 71
    .line 72
    invoke-direct {v4, v3}, Lb0/p;-><init>(I)V

    .line 73
    .line 74
    .line 75
    check-cast v2, Lb0/w;

    .line 76
    .line 77
    iget-object v5, v2, Lb0/w;->b:Lb0/m;

    .line 78
    .line 79
    check-cast v0, Ljava/lang/String;

    .line 80
    .line 81
    const-string v6, "messageArg"

    .line 82
    .line 83
    invoke-static {v0, v6}, Lp0/h;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    iget-object v5, v5, Lb0/m;->a:Lb0/K;

    .line 87
    .line 88
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v5}, Lb0/K;->a()LU/j;

    .line 92
    .line 93
    .line 94
    move-result-object v6

    .line 95
    new-instance v7, LQ/a;

    .line 96
    .line 97
    const-string v8, "dev.flutter.pigeon.webview_flutter_android.JavaScriptChannel.postMessage"

    .line 98
    .line 99
    const/4 v9, 0x0

    .line 100
    iget-object v5, v5, Lb0/K;->a:LU/f;

    .line 101
    .line 102
    invoke-direct {v7, v5, v8, v6, v9}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 103
    .line 104
    .line 105
    const/4 v5, 0x2

    .line 106
    new-array v5, v5, [Ljava/lang/Object;

    .line 107
    .line 108
    aput-object v2, v5, v3

    .line 109
    .line 110
    aput-object v0, v5, v1

    .line 111
    .line 112
    invoke-static {v5}, Lf0/f;->C([Ljava/lang/Object;)Ljava/util/List;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    new-instance v1, Lb0/x;

    .line 117
    .line 118
    const/16 v2, 0xa

    .line 119
    .line 120
    invoke-direct {v1, v2, v4}, Lb0/x;-><init>(ILjava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {v7, v0, v1}, LQ/a;->d(Ljava/lang/Object;LU/c;)V

    .line 124
    .line 125
    .line 126
    return-void

    .line 127
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

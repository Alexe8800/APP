.class public final synthetic LO/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LO/b;->b:I

    iput-object p2, p0, LO/b;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget v0, p0, LO/b;->b:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iget-object v1, p0, LO/b;->c:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v1, Lio/flutter/plugin/platform/n;

    .line 10
    .line 11
    invoke-virtual {v1, v0}, Lio/flutter/plugin/platform/n;->e(Z)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :pswitch_0
    const-string v0, "this$0"

    .line 16
    .line 17
    iget-object v1, p0, LO/b;->c:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v1, LA/a;

    .line 20
    .line 21
    invoke-static {v1, v0}, Lp0/h;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    iget-object v0, v1, LA/a;->d:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v0, Landroid/widget/Toast;

    .line 27
    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    .line 31
    .line 32
    .line 33
    :cond_0
    return-void

    .line 34
    :pswitch_1
    iget-object v0, p0, LO/b;->c:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v0, Landroidx/lifecycle/r;

    .line 37
    .line 38
    const-string v1, "this$0"

    .line 39
    .line 40
    invoke-static {v0, v1}, Lp0/h;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    iget v1, v0, Landroidx/lifecycle/r;->b:I

    .line 44
    .line 45
    const/4 v2, 0x1

    .line 46
    iget-object v3, v0, Landroidx/lifecycle/r;->f:Landroidx/lifecycle/n;

    .line 47
    .line 48
    if-nez v1, :cond_1

    .line 49
    .line 50
    iput-boolean v2, v0, Landroidx/lifecycle/r;->c:Z

    .line 51
    .line 52
    sget-object v1, Landroidx/lifecycle/f;->ON_PAUSE:Landroidx/lifecycle/f;

    .line 53
    .line 54
    invoke-virtual {v3, v1}, Landroidx/lifecycle/n;->d(Landroidx/lifecycle/f;)V

    .line 55
    .line 56
    .line 57
    :cond_1
    iget v1, v0, Landroidx/lifecycle/r;->a:I

    .line 58
    .line 59
    if-nez v1, :cond_2

    .line 60
    .line 61
    iget-boolean v1, v0, Landroidx/lifecycle/r;->c:Z

    .line 62
    .line 63
    if-eqz v1, :cond_2

    .line 64
    .line 65
    sget-object v1, Landroidx/lifecycle/f;->ON_STOP:Landroidx/lifecycle/f;

    .line 66
    .line 67
    invoke-virtual {v3, v1}, Landroidx/lifecycle/n;->d(Landroidx/lifecycle/f;)V

    .line 68
    .line 69
    .line 70
    iput-boolean v2, v0, Landroidx/lifecycle/r;->d:Z

    .line 71
    .line 72
    :cond_2
    return-void

    .line 73
    :pswitch_2
    iget-object v0, p0, LO/b;->c:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast v0, LO/c;

    .line 76
    .line 77
    iget-object v0, v0, LO/c;->b:LO/e;

    .line 78
    .line 79
    iget-object v0, v0, LO/e;->e:Lio/flutter/embedding/engine/FlutterJNI;

    .line 80
    .line 81
    invoke-virtual {v0}, Lio/flutter/embedding/engine/FlutterJNI;->prefetchDefaultFontManager()V

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

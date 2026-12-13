.class public final synthetic LK/A;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, LK/A;->b:I

    iput-object p1, p0, LK/A;->c:Ljava/lang/Object;

    iput-object p2, p0, LK/A;->d:Ljava/lang/Object;

    iput-object p3, p0, LK/A;->e:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget v0, p0, LK/A;->b:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance v0, Lb0/p;

    .line 7
    .line 8
    const/4 v1, 0x3

    .line 9
    invoke-direct {v0, v1}, Lb0/p;-><init>(I)V

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, LK/A;->c:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v1, Lb0/a0;

    .line 15
    .line 16
    iget-object v2, v1, Lb0/a0;->a:Lb0/m;

    .line 17
    .line 18
    iget-object v3, p0, LK/A;->d:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v3, Landroid/webkit/WebView;

    .line 21
    .line 22
    iget-object v4, p0, LK/A;->e:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v4, Landroid/webkit/WebResourceRequest;

    .line 25
    .line 26
    invoke-virtual {v2, v1, v3, v4, v0}, Lb0/m;->h(Landroid/webkit/WebViewClient;Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Lo0/l;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :pswitch_0
    new-instance v0, Lb0/p;

    .line 31
    .line 32
    const/4 v1, 0x2

    .line 33
    invoke-direct {v0, v1}, Lb0/p;-><init>(I)V

    .line 34
    .line 35
    .line 36
    iget-object v1, p0, LK/A;->c:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v1, Lb0/Y;

    .line 39
    .line 40
    iget-object v2, v1, Lb0/Y;->b:Lb0/m;

    .line 41
    .line 42
    iget-object v3, p0, LK/A;->d:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v3, Landroid/webkit/WebView;

    .line 45
    .line 46
    iget-object v4, p0, LK/A;->e:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v4, Landroid/webkit/WebResourceRequest;

    .line 49
    .line 50
    invoke-virtual {v2, v1, v3, v4, v0}, Lb0/m;->h(Landroid/webkit/WebViewClient;Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Lo0/l;)V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :pswitch_1
    iget-object v0, p0, LK/A;->c:Ljava/lang/Object;

    .line 55
    .line 56
    move-object v1, v0

    .line 57
    check-cast v1, LK/B;

    .line 58
    .line 59
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    .line 61
    .line 62
    iget-object v0, p0, LK/A;->d:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast v0, LK/H;

    .line 65
    .line 66
    iget-wide v2, v0, LK/H;->b:J

    .line 67
    .line 68
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    iget-wide v4, v0, LK/H;->a:J

    .line 73
    .line 74
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 75
    .line 76
    .line 77
    move-result-object v4

    .line 78
    iget-object v0, p0, LK/A;->e:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast v0, Landroid/view/KeyEvent;

    .line 81
    .line 82
    invoke-virtual {v0}, Landroid/view/KeyEvent;->getEventTime()J

    .line 83
    .line 84
    .line 85
    move-result-wide v5

    .line 86
    const/4 v2, 0x0

    .line 87
    invoke-virtual/range {v1 .. v6}, LK/B;->c(ZLjava/lang/Long;Ljava/lang/Long;J)V

    .line 88
    .line 89
    .line 90
    return-void

    .line 91
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

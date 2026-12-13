.class public final LP/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnGlobalFocusChangeListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Landroid/view/View$OnFocusChangeListener;

.field public final synthetic c:Landroid/widget/FrameLayout;


# direct methods
.method public constructor <init>(Landroid/view/View$OnFocusChangeListener;LP/b;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LP/a;->a:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LP/a;->b:Landroid/view/View$OnFocusChangeListener;

    iput-object p2, p0, LP/a;->c:Landroid/widget/FrameLayout;

    return-void
.end method

.method public constructor <init>(Lio/flutter/plugin/platform/i;Landroid/view/View$OnFocusChangeListener;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LP/a;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LP/a;->c:Landroid/widget/FrameLayout;

    iput-object p2, p0, LP/a;->b:Landroid/view/View$OnFocusChangeListener;

    return-void
.end method


# virtual methods
.method public final onGlobalFocusChanged(Landroid/view/View;Landroid/view/View;)V
    .locals 1

    .line 1
    iget p1, p0, LP/a;->a:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance p1, Lb0/G;

    .line 7
    .line 8
    const/4 p2, 0x6

    .line 9
    invoke-direct {p1, p2}, Lb0/G;-><init>(I)V

    .line 10
    .line 11
    .line 12
    iget-object p2, p0, LP/a;->c:Landroid/widget/FrameLayout;

    .line 13
    .line 14
    check-cast p2, Lio/flutter/plugin/platform/i;

    .line 15
    .line 16
    invoke-static {p2, p1}, La/a;->x(Landroid/view/View;Lc0/b;)Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    iget-object v0, p0, LP/a;->b:Landroid/view/View$OnFocusChangeListener;

    .line 21
    .line 22
    invoke-interface {v0, p2, p1}, Landroid/view/View$OnFocusChangeListener;->onFocusChange(Landroid/view/View;Z)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :pswitch_0
    iget-object p1, p0, LP/a;->c:Landroid/widget/FrameLayout;

    .line 27
    .line 28
    check-cast p1, LP/b;

    .line 29
    .line 30
    new-instance p2, Lb0/G;

    .line 31
    .line 32
    const/4 v0, 0x6

    .line 33
    invoke-direct {p2, v0}, Lb0/G;-><init>(I)V

    .line 34
    .line 35
    .line 36
    invoke-static {p1, p2}, La/a;->x(Landroid/view/View;Lc0/b;)Z

    .line 37
    .line 38
    .line 39
    move-result p2

    .line 40
    iget-object v0, p0, LP/a;->b:Landroid/view/View$OnFocusChangeListener;

    .line 41
    .line 42
    invoke-interface {v0, p1, p2}, Landroid/view/View$OnFocusChangeListener;->onFocusChange(Landroid/view/View;Z)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    nop

    .line 47
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

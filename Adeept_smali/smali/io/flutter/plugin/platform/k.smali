.class public final synthetic Lio/flutter/plugin/platform/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnFocusChangeListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lio/flutter/plugin/platform/n;

.field public final synthetic c:LT/h;


# direct methods
.method public synthetic constructor <init>(Lio/flutter/plugin/platform/n;LT/h;I)V
    .locals 0

    .line 1
    iput p3, p0, Lio/flutter/plugin/platform/k;->a:I

    iput-object p1, p0, Lio/flutter/plugin/platform/k;->b:Lio/flutter/plugin/platform/n;

    iput-object p2, p0, Lio/flutter/plugin/platform/k;->c:LT/h;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onFocusChange(Landroid/view/View;Z)V
    .locals 2

    .line 1
    iget p1, p0, Lio/flutter/plugin/platform/k;->a:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lio/flutter/plugin/platform/k;->b:Lio/flutter/plugin/platform/n;

    .line 7
    .line 8
    if-eqz p2, :cond_1

    .line 9
    .line 10
    iget-object p1, p1, Lio/flutter/plugin/platform/n;->g:LA/a;

    .line 11
    .line 12
    iget-object p2, p0, Lio/flutter/plugin/platform/k;->c:LT/h;

    .line 13
    .line 14
    iget-object p1, p1, LA/a;->c:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p1, LE/h;

    .line 17
    .line 18
    if-nez p1, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget p2, p2, LT/h;->a:I

    .line 22
    .line 23
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    const/4 v0, 0x0

    .line 28
    const-string v1, "viewFocused"

    .line 29
    .line 30
    invoke-virtual {p1, v1, p2, v0}, LE/h;->g(Ljava/lang/String;Ljava/lang/Object;LT/k;)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    :goto_0
    return-void

    .line 38
    :pswitch_0
    iget-object p1, p0, Lio/flutter/plugin/platform/k;->c:LT/h;

    .line 39
    .line 40
    iget-object v0, p0, Lio/flutter/plugin/platform/k;->b:Lio/flutter/plugin/platform/n;

    .line 41
    .line 42
    iget p1, p1, LT/h;->a:I

    .line 43
    .line 44
    if-eqz p2, :cond_3

    .line 45
    .line 46
    iget-object p2, v0, Lio/flutter/plugin/platform/n;->g:LA/a;

    .line 47
    .line 48
    iget-object p2, p2, LA/a;->c:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast p2, LE/h;

    .line 51
    .line 52
    if-nez p2, :cond_2

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_2
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    const/4 v0, 0x0

    .line 60
    const-string v1, "viewFocused"

    .line 61
    .line 62
    invoke-virtual {p2, v1, p1, v0}, LE/h;->g(Ljava/lang/String;Ljava/lang/Object;LT/k;)V

    .line 63
    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_3
    iget-object p2, v0, Lio/flutter/plugin/platform/n;->f:Lio/flutter/plugin/editing/k;

    .line 67
    .line 68
    if-eqz p2, :cond_4

    .line 69
    .line 70
    invoke-virtual {p2, p1}, Lio/flutter/plugin/editing/k;->b(I)V

    .line 71
    .line 72
    .line 73
    :cond_4
    :goto_1
    return-void

    .line 74
    nop

    .line 75
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

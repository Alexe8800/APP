.class public final Lio/flutter/plugin/platform/y;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final i:Lio/flutter/plugin/platform/v;


# instance fields
.field public a:Lio/flutter/plugin/platform/SingleViewPresentation;

.field public final b:Landroid/app/Activity;

.field public final c:Lio/flutter/plugin/platform/a;

.field public final d:I

.field public final e:I

.field public final f:Lio/flutter/plugin/platform/h;

.field public final g:Lio/flutter/plugin/platform/k;

.field public h:Landroid/hardware/display/VirtualDisplay;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lio/flutter/plugin/platform/v;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/hardware/display/VirtualDisplay$Callback;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lio/flutter/plugin/platform/y;->i:Lio/flutter/plugin/platform/v;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/app/Activity;Lio/flutter/plugin/platform/a;Landroid/hardware/display/VirtualDisplay;Lio/flutter/plugin/platform/g;Lio/flutter/plugin/platform/h;Lio/flutter/plugin/platform/k;I)V
    .locals 7

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lio/flutter/plugin/platform/y;->b:Landroid/app/Activity;

    .line 3
    iput-object p2, p0, Lio/flutter/plugin/platform/y;->c:Lio/flutter/plugin/platform/a;

    .line 4
    iput-object p5, p0, Lio/flutter/plugin/platform/y;->f:Lio/flutter/plugin/platform/h;

    .line 5
    iput-object p6, p0, Lio/flutter/plugin/platform/y;->g:Lio/flutter/plugin/platform/k;

    .line 6
    iput p7, p0, Lio/flutter/plugin/platform/y;->e:I

    .line 7
    iput-object p3, p0, Lio/flutter/plugin/platform/y;->h:Landroid/hardware/display/VirtualDisplay;

    .line 8
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p3

    invoke-virtual {p3}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p3

    iget p3, p3, Landroid/util/DisplayMetrics;->densityDpi:I

    iput p3, p0, Lio/flutter/plugin/platform/y;->d:I

    .line 9
    new-instance p3, Lio/flutter/plugin/platform/SingleViewPresentation;

    iget-object p5, p0, Lio/flutter/plugin/platform/y;->h:Landroid/hardware/display/VirtualDisplay;

    .line 10
    invoke-virtual {p5}, Landroid/hardware/display/VirtualDisplay;->getDisplay()Landroid/view/Display;

    move-result-object v2

    move-object v0, p3

    move-object v1, p1

    move-object v3, p4

    move-object v4, p2

    move v5, p7

    move-object v6, p6

    invoke-direct/range {v0 .. v6}, Lio/flutter/plugin/platform/SingleViewPresentation;-><init>(Landroid/content/Context;Landroid/view/Display;Lio/flutter/plugin/platform/g;Lio/flutter/plugin/platform/a;ILandroid/view/View$OnFocusChangeListener;)V

    iput-object p3, p0, Lio/flutter/plugin/platform/y;->a:Lio/flutter/plugin/platform/SingleViewPresentation;

    .line 11
    invoke-virtual {p3}, Landroid/app/Dialog;->show()V

    return-void
.end method


# virtual methods
.method public final a()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/flutter/plugin/platform/y;->a:Lio/flutter/plugin/platform/SingleViewPresentation;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return-object v0

    .line 7
    :cond_0
    invoke-virtual {v0}, Lio/flutter/plugin/platform/SingleViewPresentation;->getView()Lio/flutter/plugin/platform/g;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Lio/flutter/plugin/platform/g;->getView()Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

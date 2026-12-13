.class public final Lb0/w;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Lb0/m;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lb0/m;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb0/w;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lb0/w;->b:Lb0/m;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public postMessage(Ljava/lang/String;)V
    .locals 3
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    iget-object v0, p0, Lb0/w;->b:Lb0/m;

    .line 2
    .line 3
    new-instance v1, Lb0/v;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, v2, p0, p1}, Lb0/v;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object p1, v0, Lb0/m;->a:Lb0/K;

    .line 10
    .line 11
    invoke-virtual {p1, v1}, Lb0/K;->c(Ljava/lang/Runnable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.class public final LT/c;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LQ/a;


# direct methods
.method public constructor <init>(LM/b;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, LQ/a;

    sget-object v1, LU/h;->a:LU/h;

    const/4 v2, 0x0

    .line 3
    const-string v3, "flutter/system"

    invoke-direct {v0, p1, v3, v1, v2}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 4
    iput-object v0, p0, LT/c;->a:LQ/a;

    return-void
.end method

.method public constructor <init>(LU/f;)V
    .locals 4

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    new-instance v0, LQ/a;

    sget-object v1, LU/h;->a:LU/h;

    const/4 v2, 0x0

    .line 7
    const-string v3, "flutter/keyevent"

    invoke-direct {v0, p1, v3, v1, v2}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 8
    iput-object v0, p0, LT/c;->a:LQ/a;

    return-void
.end method

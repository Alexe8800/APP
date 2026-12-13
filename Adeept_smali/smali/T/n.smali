.class public final LT/n;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final b:LE/h;


# instance fields
.field public final a:LQ/a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LE/h;

    .line 2
    .line 3
    const/4 v1, 0x5

    .line 4
    invoke-direct {v0, v1}, LE/h;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LT/n;->b:LE/h;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(LM/b;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LQ/a;

    .line 5
    .line 6
    sget-object v1, LU/h;->a:LU/h;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    const-string v3, "flutter/settings"

    .line 10
    .line 11
    invoke-direct {v0, p1, v3, v1, v2}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, LT/n;->a:LQ/a;

    .line 15
    .line 16
    return-void
.end method

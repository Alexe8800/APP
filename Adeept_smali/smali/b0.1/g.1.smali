.class public final Lb0/g;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final b:Le0/e;


# instance fields
.field public final a:LU/f;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, Lb0/f;->c:Lb0/f;

    .line 2
    .line 3
    new-instance v1, Le0/e;

    .line 4
    .line 5
    invoke-direct {v1, v0}, Le0/e;-><init>(Lo0/a;)V

    .line 6
    .line 7
    .line 8
    sput-object v1, Lb0/g;->b:Le0/e;

    .line 9
    .line 10
    return-void
.end method

.method public constructor <init>(LU/f;)V
    .locals 1

    .line 1
    const-string v0, "binaryMessenger"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lp0/h;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lb0/g;->a:LU/f;

    .line 10
    .line 11
    return-void
.end method

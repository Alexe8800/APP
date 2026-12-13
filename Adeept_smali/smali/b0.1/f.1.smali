.class public final Lb0/f;
.super Lp0/i;
.source "SourceFile"

# interfaces
.implements Lo0/a;


# static fields
.field public static final c:Lb0/f;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lb0/f;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lp0/i;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lb0/f;->c:Lb0/f;

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance v0, Lb0/b;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

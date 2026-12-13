.class public final Lx0/G;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lx0/H;


# instance fields
.field public final b:Lx0/U;


# direct methods
.method public constructor <init>(Lx0/U;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lx0/G;->b:Lx0/U;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final b()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final c()Lx0/U;
    .locals 1

    .line 1
    iget-object v0, p0, Lx0/G;->b:Lx0/U;

    .line 2
    .line 3
    return-object v0
.end method

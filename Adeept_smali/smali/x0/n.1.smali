.class public final Lx0/n;
.super Lp0/i;
.source "SourceFile"

# interfaces
.implements Lo0/l;


# static fields
.field public static final c:Lx0/n;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lx0/n;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Lp0/i;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lx0/n;->c:Lx0/n;

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final h(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Lg0/g;

    .line 2
    .line 3
    instance-of v0, p1, Lx0/p;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p1, Lx0/p;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    :goto_0
    return-object p1
.end method

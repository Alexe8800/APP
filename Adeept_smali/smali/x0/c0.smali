.class public final Lx0/c0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lg0/g;
.implements Lg0/h;


# static fields
.field public static final b:Lx0/c0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lx0/c0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lx0/c0;->b:Lx0/c0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final d(Lg0/i;)Lg0/i;
    .locals 0

    .line 1
    invoke-static {p0, p1}, La/a;->p(Lg0/g;Lg0/i;)Lg0/i;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final e(Ljava/lang/Object;Lo0/p;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-interface {p2, p1, p0}, Lo0/p;->d(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final f(Lg0/h;)Lg0/i;
    .locals 0

    .line 1
    invoke-static {p0, p1}, La/a;->o(Lg0/g;Lg0/h;)Lg0/i;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final getKey()Lg0/h;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final h(Lg0/h;)Lg0/g;
    .locals 0

    .line 1
    invoke-static {p0, p1}, La/a;->f(Lg0/g;Lg0/h;)Lg0/g;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

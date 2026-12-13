.class public abstract Lg0/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lg0/g;


# instance fields
.field public final b:Lg0/h;


# direct methods
.method public constructor <init>(Lg0/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lg0/a;->b:Lg0/h;

    .line 5
    .line 6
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

.method public f(Lg0/h;)Lg0/i;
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
    .locals 1

    .line 1
    iget-object v0, p0, Lg0/a;->b:Lg0/h;

    .line 2
    .line 3
    return-object v0
.end method

.method public h(Lg0/h;)Lg0/g;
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

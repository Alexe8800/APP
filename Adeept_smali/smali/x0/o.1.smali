.class public final Lx0/o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lg0/h;


# instance fields
.field public final b:Lp0/i;

.field public final c:Lg0/h;


# direct methods
.method public constructor <init>(Lg0/h;Lo0/l;)V
    .locals 1

    .line 1
    const-string v0, "baseKey"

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
    check-cast p2, Lp0/i;

    .line 10
    .line 11
    iput-object p2, p0, Lx0/o;->b:Lp0/i;

    .line 12
    .line 13
    instance-of p2, p1, Lx0/o;

    .line 14
    .line 15
    if-eqz p2, :cond_0

    .line 16
    .line 17
    check-cast p1, Lx0/o;

    .line 18
    .line 19
    iget-object p1, p1, Lx0/o;->c:Lg0/h;

    .line 20
    .line 21
    :cond_0
    iput-object p1, p0, Lx0/o;->c:Lg0/h;

    .line 22
    .line 23
    return-void
.end method

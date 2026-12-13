.class public final Lb0/L;
.super Lp0/i;
.source "SourceFile"

# interfaces
.implements Lo0/l;


# instance fields
.field public final synthetic c:I

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lb0/L;->c:I

    iput-object p2, p0, Lb0/L;->d:Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, Lp0/i;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final h(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lb0/L;->c:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Ljava/lang/Throwable;

    .line 7
    .line 8
    sget-object p1, Le0/g;->a:Le0/g;

    .line 9
    .line 10
    iget-object v0, p0, Lb0/L;->d:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, Lx0/e;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Lx0/e;->c(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    return-object p1

    .line 18
    :pswitch_0
    check-cast p1, Le0/d;

    .line 19
    .line 20
    iget-object p1, p1, Le0/d;->b:Ljava/lang/Object;

    .line 21
    .line 22
    new-instance v0, Lb0/M;

    .line 23
    .line 24
    invoke-direct {v0, p1}, Lb0/M;-><init>(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lb0/L;->d:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p1, Lo0/l;

    .line 30
    .line 31
    invoke-interface {p1, v0}, Lo0/l;->h(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    sget-object p1, Le0/g;->a:Le0/g;

    .line 35
    .line 36
    return-object p1

    .line 37
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.class public final synthetic Lz0/d;
.super Lp0/g;
.source "SourceFile"

# interfaces
.implements Lo0/p;


# static fields
.field public static final j:Lz0/d;


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .line 1
    new-instance v7, Lz0/d;

    .line 2
    .line 3
    sget-object v2, Lp0/b;->b:Lp0/b;

    .line 4
    .line 5
    const-class v3, Lz0/e;

    .line 6
    .line 7
    const-string v4, "createSegment"

    .line 8
    .line 9
    const/4 v1, 0x2

    .line 10
    const-string v5, "createSegment(JLkotlinx/coroutines/channels/ChannelSegment;)Lkotlinx/coroutines/channels/ChannelSegment;"

    .line 11
    .line 12
    const/4 v6, 0x1

    .line 13
    move-object v0, v7

    .line 14
    invoke-direct/range {v0 .. v6}, Lp0/g;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 15
    .line 16
    .line 17
    sput-object v7, Lz0/d;->j:Lz0/d;

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final d(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, Ljava/lang/Number;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 4
    .line 5
    .line 6
    move-result-wide v1

    .line 7
    move-object v3, p2

    .line 8
    check-cast v3, Lz0/k;

    .line 9
    .line 10
    sget-object p1, Lz0/e;->a:Lz0/k;

    .line 11
    .line 12
    new-instance p1, Lz0/k;

    .line 13
    .line 14
    iget-object v4, v3, Lz0/k;->e:Lz0/c;

    .line 15
    .line 16
    invoke-static {v4}, Lp0/h;->b(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    const/4 v5, 0x0

    .line 20
    move-object v0, p1

    .line 21
    invoke-direct/range {v0 .. v5}, Lz0/k;-><init>(JLz0/k;Lz0/c;I)V

    .line 22
    .line 23
    .line 24
    return-object p1
.end method

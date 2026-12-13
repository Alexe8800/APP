.class public final synthetic Lb0/p;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lo0/l;


# instance fields
.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lb0/p;->b:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final h(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    const/4 v0, 0x0

    iget v1, p0, Lb0/p;->b:I

    check-cast p1, Le0/d;

    packed-switch v1, :pswitch_data_0

    sget p1, Lb0/e0;->d:I

    return-object v0

    :pswitch_0
    sget p1, Lb0/a0;->c:I

    return-object v0

    :pswitch_1
    sget p1, Lb0/Y;->d:I

    return-object v0

    :pswitch_2
    sget p1, Lb0/S;->h:I

    :pswitch_3
    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

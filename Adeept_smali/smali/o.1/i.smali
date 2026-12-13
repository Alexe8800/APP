.class public Lo/i;
.super Lo/k;
.source "SourceFile"


# instance fields
.field public final a:Landroid/view/WindowInsets$Builder;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lo/k;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, LK/j;->f()Landroid/view/WindowInsets$Builder;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lo/i;->a:Landroid/view/WindowInsets$Builder;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public b()Lo/r;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lo/k;->a()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lo/i;->a:Landroid/view/WindowInsets$Builder;

    .line 5
    .line 6
    invoke-static {v0}, LK/j;->h(Landroid/view/WindowInsets$Builder;)Landroid/view/WindowInsets;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-static {v0, v1}, Lo/r;->a(Landroid/view/WindowInsets;Landroid/view/View;)Lo/r;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v2, v0, Lo/r;->a:Lo/q;

    .line 16
    .line 17
    invoke-virtual {v2, v1}, Lo/q;->j([Lk/b;)V

    .line 18
    .line 19
    .line 20
    return-object v0
.end method

.method public c(Lk/b;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lo/i;->a:Landroid/view/WindowInsets$Builder;

    .line 2
    .line 3
    invoke-virtual {p1}, Lk/b;->b()Landroid/graphics/Insets;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {v0, p1}, LK/j;->p(Landroid/view/WindowInsets$Builder;Landroid/graphics/Insets;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public d(Lk/b;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lo/i;->a:Landroid/view/WindowInsets$Builder;

    .line 2
    .line 3
    invoke-virtual {p1}, Lk/b;->b()Landroid/graphics/Insets;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {v0, p1}, LK/j;->l(Landroid/view/WindowInsets$Builder;Landroid/graphics/Insets;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

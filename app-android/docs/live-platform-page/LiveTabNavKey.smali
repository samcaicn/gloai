.class public final Lcom/metal/ealive/feature/live/api/navigation/LiveTabNavKey;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG0/l;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u00c7\u0002\u0018\u00002\u00020\u0001J\u0013\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00020\u00000\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005"
    }
    d2 = {
        "Lcom/metal/ealive/feature/live/api/navigation/LiveTabNavKey;",
        "LG0/l;",
        "Lkotlinx/serialization/KSerializer;",
        "serializer",
        "()Lkotlinx/serialization/KSerializer;",
        "api_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime Lkotlinx/serialization/e;
.end annotation


# static fields
.field public static final INSTANCE:Lcom/metal/ealive/feature/live/api/navigation/LiveTabNavKey;

.field public static final synthetic a:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/metal/ealive/feature/live/api/navigation/LiveTabNavKey;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lcom/metal/ealive/feature/live/api/navigation/LiveTabNavKey;->INSTANCE:Lcom/metal/ealive/feature/live/api/navigation/LiveTabNavKey;

    sget-object v0, LP3/h;->a:LP3/h;

    new-instance v1, LC0/a;

    const/16 v2, 0xd

    invoke-direct {v1, v2}, LC0/a;-><init>(I)V

    invoke-static {v0, v1}, LF3/n;->u(LP3/h;Lc4/a;)LP3/g;

    move-result-object v0

    sput-object v0, Lcom/metal/ealive/feature/live/api/navigation/LiveTabNavKey;->a:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final serializer()Lkotlinx/serialization/KSerializer;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlinx/serialization/KSerializer;"
        }
    .end annotation

    sget-object v0, Lcom/metal/ealive/feature/live/api/navigation/LiveTabNavKey;->a:Ljava/lang/Object;

    invoke-interface {v0}, LP3/g;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lkotlinx/serialization/KSerializer;

    return-object v0
.end method

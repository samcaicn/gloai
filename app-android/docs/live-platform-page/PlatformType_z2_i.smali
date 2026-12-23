.class public final enum Lz2/i;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final Companion:Lz2/h;

.field public static final enum e:Lz2/i;

.field public static final enum f:Lz2/i;

.field public static final enum h:Lz2/i;

.field public static final enum i:Lz2/i;

.field public static final enum j:Lz2/i;

.field public static final enum k:Lz2/i;

.field public static final enum m:Lz2/i;

.field public static final enum n:Lz2/i;

.field public static final enum p:Lz2/i;

.field public static final enum q:Lz2/i;

.field public static final enum r:Lz2/i;

.field public static final enum s:Lz2/i;

.field public static final enum t:Lz2/i;

.field public static final synthetic v:[Lz2/i;


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ljava/lang/String;

.field public final c:Ljava/lang/String;

.field public final d:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 20

    new-instance v0, Lz2/i;

    const-string v4, "platform_live_universal_version"

    const/4 v5, 0x0

    const-string v1, "PLATFORM_UNIVERSAL"

    const/4 v2, 0x0

    const-string v3, "\u5e73\u53f0\u76f4\u64ad\u901a\u7528\u7248"

    const/16 v6, 0x8

    invoke-direct/range {v0 .. v6}, Lz2/i;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    new-instance v1, Lz2/i;

    const-string v5, "douyin_live_ordinary_version"

    const-string v6, "https://www.douyin.com/"

    const-string v2, "DOUYIN_ORDINARY"

    const/4 v3, 0x1

    const-string v4, "\u6296\u97f3\u76f4\u64ad\u666e\u901a\u7248"

    const/4 v7, 0x4

    invoke-direct/range {v1 .. v7}, Lz2/i;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    sput-object v1, Lz2/i;->e:Lz2/i;

    new-instance v2, Lz2/i;

    const-string v5, "\u6296\u97f3\u56e2\u8d2d"

    const-string v6, "douyin_local_live_professional_version"

    const-string v4, "DOUYIN_LOCAL_PROFESSIONAL"

    const/4 v3, 0x2

    const-string v7, "https://eos.douyin.com/livesite/live/current"

    const-string v8, "https://eos.douyin.com/livesite/live/current"

    invoke-direct/range {v2 .. v8}, Lz2/i;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    sput-object v2, Lz2/i;->f:Lz2/i;

    new-instance v3, Lz2/i;

    const-string v6, "\u5de8\u91cf\u767e\u5e94"

    const-string v7, "douyin_baiying"

    const-string v5, "DOUYIN_BAIYING"

    const/4 v4, 0x3

    const-string v8, "https://buyin.jinritemai.com/dashboard/live/control"

    const-string v9, "https://buyin.jinritemai.com/mpa/account/login?log_out=1&type=24"

    invoke-direct/range {v3 .. v9}, Lz2/i;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    sput-object v3, Lz2/i;->h:Lz2/i;

    new-instance v4, Lz2/i;

    const-string v7, "\u89c6\u9891\u53f7\u76f4\u64ad"

    const-string v8, "wx_sph"

    const-string v6, "WECHAT_SPH"

    const/4 v5, 0x4

    const-string v9, "https://channels.weixin.qq.com/platform/live/liveBuild"

    const-string v10, "https://channels.weixin.qq.com/platform/live/liveBuild"

    invoke-direct/range {v4 .. v10}, Lz2/i;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    sput-object v4, Lz2/i;->i:Lz2/i;

    new-instance v5, Lz2/i;

    const-string v9, "kuaishou_common"

    const-string v10, "https://live.kuaishou.com/cate/DJRY/22088"

    const-string v6, "KUAISHOU_COMMON"

    const/4 v7, 0x5

    const-string v8, "\u5feb\u624b\u76f4\u64ad\u666e\u901a\u7248"

    const/4 v11, 0x4

    invoke-direct/range {v5 .. v11}, Lz2/i;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    sput-object v5, Lz2/i;->j:Lz2/i;

    new-instance v6, Lz2/i;

    const-string v10, "taobao_live_front"

    const-string v11, "https://login.taobao.com/havanaone/login/login.htm"

    const-string v7, "TAOBAO_FRONT"

    const/4 v8, 0x6

    const-string v9, "\u6dd8\u5b9d\u76f4\u64ad\u666e\u901a\u7248"

    const/4 v12, 0x4

    invoke-direct/range {v6 .. v12}, Lz2/i;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    sput-object v6, Lz2/i;->k:Lz2/i;

    new-instance v7, Lz2/i;

    const-string v11, "pdd_live_front"

    const-string v12, "https://mobile.yangkeduo.com/login.html"

    const-string v8, "PDD_FRONT"

    const/4 v9, 0x7

    const-string v10, "\u62fc\u591a\u591a\u666e\u901a\u7248"

    const/4 v13, 0x4

    invoke-direct/range {v7 .. v13}, Lz2/i;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    sput-object v7, Lz2/i;->m:Lz2/i;

    new-instance v8, Lz2/i;

    const-string v11, "\u5c0f\u7ea2\u4e66\u76f4\u64ad"

    const-string v12, "xhs"

    const-string v10, "XIAOHONGSHU"

    const/16 v9, 0x8

    const-string v13, "https://ark.xiaohongshu.com/live_center_control"

    const-string v14, "https://ark.xiaohongshu.com/live_center_control"

    invoke-direct/range {v8 .. v14}, Lz2/i;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    sput-object v8, Lz2/i;->n:Lz2/i;

    new-instance v9, Lz2/i;

    const-string v12, "\u5c0f\u7ea2\u4e66\u4e70\u624b"

    const-string v13, "xiaohongshu_live_center_control_maishou"

    const-string v11, "XIAOHONGSHU_MAISHOU"

    const/16 v10, 0x9

    const-string v14, "https://pgy.xiaohongshu.com/commerce/redlive/live_center_control"

    const-string v15, "https://pgy.xiaohongshu.com/commerce/redlive/live_center_control"

    invoke-direct/range {v9 .. v15}, Lz2/i;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    sput-object v9, Lz2/i;->p:Lz2/i;

    new-instance v10, Lz2/i;

    const-string v13, "\u6dd8\u5b9d\u76f4\u64ad\u4e2d\u63a7"

    const-string v14, "taobao_live_center_control"

    const-string v12, "TAOBAO_LIVE"

    const/16 v11, 0xa

    const-string v15, "https://liveplatform.taobao.com/restful/index/live/list"

    const-string v16, "https://liveplatform.taobao.com/restful/index/live/list"

    invoke-direct/range {v10 .. v16}, Lz2/i;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    sput-object v10, Lz2/i;->q:Lz2/i;

    new-instance v11, Lz2/i;

    const-string v14, "\u591a\u591a\u76f4\u64ad\u4e2d\u63a7"

    const-string v15, "pdd_mobile_live"

    const-string v13, "PDD_MOBILE_LIVE"

    const/16 v12, 0xb

    const-string v16, "https://live.pinduoduo.com/n-creator/live/live-record"

    const-string v17, "https://live.pinduoduo.com/n-creator/live/live-record"

    invoke-direct/range {v11 .. v17}, Lz2/i;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    sput-object v11, Lz2/i;->r:Lz2/i;

    new-instance v12, Lz2/i;

    const-string v15, "\u4eac\u4e1c\u76f4\u64ad\u4e2d\u63a7"

    const-string v16, "jd_live_center_control"

    const-string v14, "JD_LIVE_CENTER_CONTROL"

    const/16 v13, 0xc

    const-string v17, "https://jlive.jd.com/index?from=jingmai"

    const-string v18, "https://jlive.jd.com/index?from=jingmai"

    invoke-direct/range {v12 .. v18}, Lz2/i;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    sput-object v12, Lz2/i;->s:Lz2/i;

    new-instance v13, Lz2/i;

    const-string v16, "\u5feb\u624b\u672c\u5730\u751f\u6d3b"

    const-string v17, "kuaishou_local_live"

    const-string v15, "KUAISHOU_LOCAL_LIVE"

    const/16 v14, 0xd

    const-string v18, "https://lbs.kuaishou.com/sandslash/live/liveHepler"

    const-string v19, "https://lbs.kuaishou.com/sandslash/live/liveHepler"

    invoke-direct/range {v13 .. v19}, Lz2/i;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    sput-object v13, Lz2/i;->t:Lz2/i;

    filled-new-array/range {v0 .. v13}, [Lz2/i;

    move-result-object v0

    sput-object v0, Lz2/i;->v:[Lz2/i;

    invoke-static {v0}, Li1/u;->i([Ljava/lang/Enum;)LW3/b;

    new-instance v0, Lz2/h;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lz2/i;->Companion:Lz2/h;

    return-void
.end method

.method public constructor <init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p2, p1}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    iput-object p3, p0, Lz2/i;->a:Ljava/lang/String;

    .line 3
    iput-object p4, p0, Lz2/i;->b:Ljava/lang/String;

    .line 4
    iput-object p5, p0, Lz2/i;->c:Ljava/lang/String;

    .line 5
    iput-object p6, p0, Lz2/i;->d:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 9

    and-int/lit8 v0, p6, 0x4

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    move-object v7, v1

    goto :goto_0

    .line 6
    :cond_0
    const-string v0, "about:blank"

    move-object v7, v0

    :goto_0
    and-int/lit8 p6, p6, 0x8

    if-eqz p6, :cond_1

    move-object v8, v1

    :goto_1
    move-object v2, p0

    move-object v4, p1

    move v3, p2

    move-object v5, p3

    move-object v6, p4

    goto :goto_2

    :cond_1
    move-object v8, p5

    goto :goto_1

    :goto_2
    invoke-direct/range {v2 .. v8}, Lz2/i;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lz2/i;
    .locals 1

    const-class v0, Lz2/i;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lz2/i;

    return-object p0
.end method

.method public static values()[Lz2/i;
    .locals 1

    sget-object v0, Lz2/i;->v:[Lz2/i;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lz2/i;

    return-object v0
.end method

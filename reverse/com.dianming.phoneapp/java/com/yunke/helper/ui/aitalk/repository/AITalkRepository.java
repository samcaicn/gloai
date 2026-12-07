package com.yunke.helper.ui.aitalk.repository;
public final class AITalkRepository {
    public static final com.yunke.helper.ui.aitalk.repository.AITalkRepository$Companion a = None;
    public static final int b = 0;
    private static volatile com.yunke.helper.ui.aitalk.repository.AITalkRepository$MockMode c = None;
    private static final int d = 35;
    private static final java.util.List e;

    static AITalkRepository()
    {
        com.yunke.helper.ui.aitalk.repository.AITalkRepository.a = new com.yunke.helper.ui.aitalk.repository.AITalkRepository$Companion(0);
        com.yunke.helper.ui.aitalk.repository.AITalkRepository.c = com.yunke.helper.ui.aitalk.repository.AITalkRepository$MockMode.a;
        com.yunke.helper.ui.aitalk.repository.AITalkRepository$Companion$MockTalk v1_1 = new com.yunke.helper.ui.aitalk.repository.AITalkRepository$Companion$MockTalk("开场白·初次添加", "加好友后", "您好，我是XX公司的顾问小云，专注为企业提供一站式营销解决方案。看到您对我们产品很感兴趣，方便花两分钟聊聊您的需求吗？");
        new com.yunke.helper.ui.aitalk.repository.AITalkRepository$Companion$MockTalk("开场白·老客户回访", "回访", "王总您好，好久不见！最近我们上线了新一代的智能营销工具，老客户专属优惠名额还给您留着，本周内开通额外送三个月，要了解一下吗？");
        new com.yunke.helper.ui.aitalk.repository.AITalkRepository$Companion$MockTalk("异议处理·价格贵", "价格异议", "理解您对成本的考虑。其实算下来每天不到一杯咖啡的钱，却能帮您节省两个人工的工作量。我们很多客户一开始也有顾虑，用了之后都反馈回本很快。");
        new com.yunke.helper.ui.aitalk.repository.AITalkRepository$Companion$MockTalk("异议处理·再考虑", "犹豫期", "没问题，买不买都没关系，您可以先体验免费版感受下效果。我先把试用账号发您，您这两天有空试试，有任何问题随时找我。");
        new com.yunke.helper.ui.aitalk.repository.AITalkRepository$Companion$MockTalk("异议处理·没时间", "拒绝开场", "理解您忙，那我长话短说：就一句话——我们能帮您把获客成本降一半。您看明天上午十点还是下午三点，我花五分钟给您演示一下？");
        new com.yunke.helper.ui.aitalk.repository.AITalkRepository$Companion$MockTalk("促单·限时优惠", "活动期", "这次周年庆活动今晚24点就截止了，全年最低价，错过要再等一年。名额只剩最后几个，我现在帮您锁定一个？");
        new com.yunke.helper.ui.aitalk.repository.AITalkRepository$Companion$MockTalk("促单·案例背书", "临门一脚", "跟您同行业的XX公司上个月刚接入，30天新增客户线索提升了47%。他们的运营总监说最惊喜的是自动化跟进功能，我把案例报告发您看看？");
        new com.yunke.helper.ui.aitalk.repository.AITalkRepository$Companion$MockTalk("促单·从众心理", "比价期", "您小区里已经有二十多位业主选了我们这套方案，反馈都很好。大家都在用的东西，踩坑概率最低，您说是不是？");
        new com.yunke.helper.ui.aitalk.repository.AITalkRepository$Companion$MockTalk("售后·使用指导", "成交后", "感谢您的信任！这是您的专属服务群，技术顾问和管理员都在群里，7×12小时响应。我稍后把新手指南发您，跟着操作三分钟就能上手。");
        new com.yunke.helper.ui.aitalk.repository.AITalkRepository$Companion$MockTalk("售后·满意度回访", "交付后一周", "您好，产品用了一周了，体验还顺利吗？我们想收集一下您的使用反馈，如果遇到任何问题，我马上安排顾问一对一帮您解决。");
        new com.yunke.helper.ui.aitalk.repository.AITalkRepository$Companion$MockTalk("节日关怀·通用", "节假日", "提前祝您节日快乐！感谢一路以来的支持与信任。愿您和家人度过一个愉快的假期，生意兴隆，财源广进！");
        com.yunke.helper.ui.aitalk.repository.AITalkRepository.e = kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.aitalk.repository.AITalkRepository$Companion$MockTalk[] {v1_1, new com.yunke.helper.ui.aitalk.repository.AITalkRepository$Companion$MockTalk("朋友圈互动·点赞回复", "日常维护", "谢谢关注！您眼光真好，这款是我们今年的爆款。感兴趣的话私信我，给您申请个老朋友专属价～")}));
        return;
    }

    public AITalkRepository()
    {
        return;
    }

    public static final synthetic java.util.List a()
    {
        return com.yunke.helper.ui.aitalk.repository.AITalkRepository.e;
    }

    public static final synthetic com.yunke.helper.ui.aitalk.repository.AITalkRepository$MockMode b()
    {
        return com.yunke.helper.ui.aitalk.repository.AITalkRepository.c;
    }

    public static final synthetic void c(com.yunke.helper.ui.aitalk.repository.AITalkRepository$MockMode p0)
    {
        com.yunke.helper.ui.aitalk.repository.AITalkRepository.c = p0;
        return;
    }

    public final Object d(int p7, int p8, kotlin.coroutines.Continuation p9)
    {
        int v0_2;
        if (!(p9 instanceof com.yunke.helper.ui.aitalk.repository.AITalkRepository$getTalkList$1)) {
            v0_2 = new com.yunke.helper.ui.aitalk.repository.AITalkRepository$getTalkList$1(this, p9);
        } else {
            v0_2 = ((com.yunke.helper.ui.aitalk.repository.AITalkRepository$getTalkList$1) p9);
            Object v1_2 = ((com.yunke.helper.ui.aitalk.repository.AITalkRepository$getTalkList$1) p9).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.aitalk.repository.AITalkRepository$getTalkList$1) p9).e = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.ui.aitalk.repository.AITalkRepository$Companion v9_1 = v0_2.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.e;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            v0_2.a = p7;
            v0_2.b = p8;
            v0_2.e = 1;
            if (kotlinx.coroutines.DelayKt.delay(500, v0_2) == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                p8 = v0_2.b;
                p7 = v0_2.a;
                kotlin.ResultKt.throwOnFailure(v9_1);
            }
        }
        com.yunke.helper.ui.aitalk.repository.AITalkRepository$Companion v9_5 = com.yunke.helper.ui.aitalk.repository.AITalkRepository$WhenMappings.a[com.yunke.helper.ui.aitalk.repository.AITalkRepository.c.ordinal()];
        if (v9_5 == 1) {
            return kotlin.collections.CollectionsKt.emptyList();
        } else {
            if (v9_5 == 2) {
                throw new java.io.IOException("mock 网络异常");
            } else {
                if (v9_5 != 3) {
                    throw new kotlin.NoWhenBranchMatchedException();
                } else {
                    return com.yunke.helper.ui.aitalk.repository.AITalkRepository$Companion.a(com.yunke.helper.ui.aitalk.repository.AITalkRepository.a, p7, p8);
                }
            }
        }
    }
}

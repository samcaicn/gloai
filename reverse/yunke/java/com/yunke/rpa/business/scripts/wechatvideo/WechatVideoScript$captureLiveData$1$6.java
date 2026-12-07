package com.yunke.rpa.business.scripts.wechatvideo;
final class WechatVideoScript$captureLiveData$1$6 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic kotlin.jvm.internal.Ref$ObjectRef $audienceCount;
    final synthetic kotlin.jvm.internal.Ref$ObjectRef $commentCount;
    final synthetic com.yunke.rpa.model.db.EndLiveEntity $endLiveEntity;
    final synthetic kotlin.jvm.internal.Ref$ObjectRef $followCount;
    final synthetic kotlin.jvm.internal.Ref$ObjectRef $likeCount;
    final synthetic kotlin.jvm.internal.Ref$ObjectRef $maxOnlineCount;
    final synthetic kotlin.jvm.internal.Ref$ObjectRef $shareCount;
    final synthetic java.util.List $statUrl;
    int label;

    public WechatVideoScript$captureLiveData$1$6(kotlin.jvm.internal.Ref$ObjectRef p1, kotlin.jvm.internal.Ref$ObjectRef p2, kotlin.jvm.internal.Ref$ObjectRef p3, kotlin.jvm.internal.Ref$ObjectRef p4, kotlin.jvm.internal.Ref$ObjectRef p5, kotlin.jvm.internal.Ref$ObjectRef p6, java.util.List p7, com.yunke.rpa.model.db.EndLiveEntity p8, kotlin.coroutines.c p9)
    {
        this.$audienceCount = p1;
        this.$likeCount = p2;
        this.$followCount = p3;
        this.$commentCount = p4;
        this.$maxOnlineCount = p5;
        this.$shareCount = p6;
        this.$statUrl = p7;
        this.$endLiveEntity = p8;
        super(2, p9);
        return;
    }

    public final kotlin.coroutines.c create(Object p11, kotlin.coroutines.c p12)
    {
        return new com.yunke.rpa.business.scripts.wechatvideo.WechatVideoScript$captureLiveData$1$6(this.$audienceCount, this.$likeCount, this.$followCount, this.$commentCount, this.$maxOnlineCount, this.$shareCount, this.$statUrl, this.$endLiveEntity, p12);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.scripts.wechatvideo.WechatVideoScript$captureLiveData$1$6) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p21)
    {
        Object v2 = kotlin.coroutines.intrinsics.a.e();
        kotlin.l v0_2 = this.label;
        try {
            if (v0_2 == null) {
                kotlin.e.b(p21);
                if (com.yunke.rpa.business.scripts.wechatvideo.g.f == null) {
                    kotlin.l v0_5 = this.$endLiveEntity;
                    this.label = 2;
                    if (com.yunke.rpa.data.d.e(v0_5, this) == v2) {
                        return v2;
                    }
                } else {
                    kotlin.l v0_1 = new org.json.JSONObject();
                    v0_1.put("观众总数", this.$audienceCount.element);
                    v0_1.put("点赞数", this.$likeCount.element);
                    v0_1.put("关注数", this.$followCount.element);
                    v0_1.put("评论总数", this.$commentCount.element);
                    v0_1.put("最高在线人数", this.$maxOnlineCount.element);
                    v0_1.put("分享次数", this.$shareCount.element);
                    com.yunke.rpa.data.h v5_7 = new com.yunke.rpa.data.h();
                    String v7 = com.yunke.rpa.business.scripts.wechatvideo.g.f;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v7);
                    com.yunke.rpa.model.TaskReportRequest v6_13 = new com.yunke.rpa.model.TaskReportRequest(v7, kotlin.collections.CollectionsKt___CollectionsKt.k0(this.$statUrl, ",", 0, 0, 0, 0, 0, 62, 0), v0_1.toString(), 0, 0, 0, 0, 0, 0, 0, 0, 2040, 0);
                    this.label = 1;
                    if (v5_7.d(v6_13, this) != v2) {
                    }
                }
            } else {
                if (v0_2 == 1) {
                    kotlin.e.b(p21);
                } else {
                    if (v0_2 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.e.b(p21);
                    }
                }
            }
        } catch (kotlin.l v0_4) {
            timber.log.Timber.a.s(v0_4);
        }
        com.yunke.rpa.business.d.e(this.$endLiveEntity);
        com.yunke.rpa.business.scripts.wechatvideo.g.e();
        return kotlin.l.a;
    }
}

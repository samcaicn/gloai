package com.yunke.rpa.business.datareport;
final class EndLiveReportHelper$reportEndLive$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.rpa.model.db.EndLiveEntity $endLiveEntity;
    int label;

    public EndLiveReportHelper$reportEndLive$1(com.yunke.rpa.model.db.EndLiveEntity p1, kotlin.coroutines.c p2)
    {
        this.$endLiveEntity = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.rpa.business.datareport.EndLiveReportHelper$reportEndLive$1(this.$endLiveEntity, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.datareport.EndLiveReportHelper$reportEndLive$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p18)
    {
        Object[] v2_0 = kotlin.coroutines.intrinsics.a.e();
        kotlin.l v0_2 = this.label;
        try {
            if (v0_2 == null) {
                kotlin.e.b(p18);
                Object[] v6_0 = this.$endLiveEntity;
                String v7_1 = new StringBuilder();
                v7_1.append("reportEndLive: ");
                v7_1.append(v6_0);
                String v7_2 = new Object[0];
                timber.log.Timber.a.a(v7_1.toString(), v7_2);
                kotlin.l v0_1 = new com.yunke.rpa.data.h();
                Object[] v6_2 = this.$endLiveEntity;
                String v8_1 = v6_2.getLiveTaskId();
                String v9 = v6_2.getFollowCount();
                String v10 = v6_2.getViewDuration();
                String v11 = v6_2.getGiftGivers();
                String v12 = v6_2.getVirtualGifts();
                String v13 = v6_2.getAudienceCount();
                String v14 = v6_2.getLikeCount();
                String v15 = v6_2.getDealOrderCount();
                Object[] v6_3 = v6_2.getTransactionAmount();
                if (v6_3 == null) {
                    v6_3 = "0";
                }
                String v7_4 = new com.yunke.rpa.model.EndLive(v8_1, v9, v10, v11, v12, v13, v14, v15, v6_3);
                this.label = 1;
                if (v0_1.b(v7_4, this) != v2_0) {
                    Object[] v6_5 = this.$endLiveEntity.getTaskId();
                    this.label = 2;
                    if (com.yunke.rpa.data.d.b(v6_5, this) == v2_0) {
                        return v2_0;
                    }
                }
            } else {
                if (v0_2 == 1) {
                    kotlin.e.b(p18);
                } else {
                    if (v0_2 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.e.b(p18);
                    }
                }
            }
        } catch (kotlin.l v0_4) {
            Object[] v6_4 = new Object[0];
            timber.log.Timber.a.t(v0_4, "uploadEndLive error", v6_4);
        } catch (kotlin.l v0_9) {
            Object[] v2_1 = new Object[0];
            timber.log.Timber.a.t(v0_9, "updateEndLiveUploadState error", v2_1);
        }
        return kotlin.l.a;
    }
}

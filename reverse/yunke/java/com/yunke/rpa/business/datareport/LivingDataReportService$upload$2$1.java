package com.yunke.rpa.business.datareport;
final class LivingDataReportService$upload$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    Object L$0;
    int label;
    final synthetic com.yunke.rpa.business.datareport.d this$0;

    public LivingDataReportService$upload$2$1(com.yunke.rpa.business.datareport.d p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.rpa.business.datareport.LivingDataReportService$upload$2$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.datareport.LivingDataReportService$upload$2$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p26)
    {
        long v1_12;
        String v3_1 = kotlin.coroutines.intrinsics.a.e();
        int v4_1 = this.label;
        try {
            if (v4_1 == 0) {
                kotlin.e.b(p26);
                int v11_5;
                int v4_4 = com.yunke.rpa.model.db.LiveDatabase.Companion;
                int v6_2 = v4_4.getInstance().liveAudienceDao().getTotalCount(this.this$0.e);
                int v7_4 = v4_4.getInstance().liveLikeDao().getTotalCount(this.this$0.e);
                int v8_4 = v4_4.getInstance().liveFollowDao().getTotalCount(this.this$0.e);
                int v9_4 = v4_4.getInstance().liveBarrageDao().getTotalCount(this.this$0.e);
                int v10_4 = v4_4.getInstance().liveBarrageDao().getTotalUserCount(this.this$0.e);
                int v11_4 = v4_4.getInstance().liveBarrageDao().queryLastBarrage(this.this$0.e);
                if (v11_4 == 0) {
                    v11_5 = 0;
                } else {
                    v11_5 = d4.a.c(v11_4.getHideNickName());
                }
                Long v2_4 = this.this$0;
                com.yunke.rpa.model.LivingData v12_0 = new com.yunke.rpa.model.LivingData(this.this$0.d, d4.a.d(((System.currentTimeMillis() - v2_4.b) / ((long) 1000))), d4.a.d(((long) v6_2)), d4.a.c(v10_4), d4.a.c(v9_4), d4.a.c(v4_4.getInstance().liveMatchingRulesDao().queryCountGroupBYUid(this.this$0.e, "keyword", "danmu")), d4.a.c(v4_4.getInstance().liveMatchingRulesDao().queryCount(this.this$0.e, "keyword", "danmu")), d4.a.c(v7_4), d4.a.c(v8_4), v11_5, v2_4.l);
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.this$0.j, v12_0)) {
                    long v5_3;
                    long v1_4 = v12_0.getLiveDuration();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v1_4);
                    long v1_5 = v1_4.longValue();
                    long v5_1 = this.this$0.j;
                    if (v5_1 == 0) {
                        v5_3 = 0;
                    } else {
                        long v5_2 = v5_1.getLiveDuration();
                        if (v5_2 == 0) {
                        } else {
                            v5_3 = v5_2.longValue();
                        }
                    }
                    if ((v1_5 - v5_3) < 15000) {
                        return kotlin.l.a;
                    }
                }
                this.this$0.k = System.currentTimeMillis();
                long v1_10 = this.this$0.c;
                this.L$0 = v12_0;
                this.label = 1;
                if (v1_10.c(v12_0, this) != v3_1) {
                    v1_12 = v12_0;
                    this.this$0.j = v1_12;
                } else {
                    return v3_1;
                }
            } else {
                if (v4_1 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v1_12 = ((com.yunke.rpa.model.LivingData) this.L$0);
                    kotlin.e.b(p26);
                }
            }
        } catch (kotlin.l v0_4) {
            Long v2_1 = new Object[0];
            timber.log.Timber.a.t(v0_4, "uploadLivingData error", v2_1);
        }
        return kotlin.l.a;
    }
}

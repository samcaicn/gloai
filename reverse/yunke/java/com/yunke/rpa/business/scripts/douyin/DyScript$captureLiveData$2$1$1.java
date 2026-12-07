package com.yunke.rpa.business.scripts.douyin;
final class DyScript$captureLiveData$2$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic kotlin.jvm.internal.Ref$ObjectRef $conversionRate;
    final synthetic com.yunke.rpa.model.db.EndLiveEntity $endLiveEntity;
    final synthetic kotlin.jvm.internal.Ref$ObjectRef $productExposure;
    final synthetic kotlin.jvm.internal.Ref$ObjectRef $transactionAmount;
    int label;

    public DyScript$captureLiveData$2$1$1(com.yunke.rpa.model.db.EndLiveEntity p1, kotlin.jvm.internal.Ref$ObjectRef p2, kotlin.jvm.internal.Ref$ObjectRef p3, kotlin.jvm.internal.Ref$ObjectRef p4, kotlin.coroutines.c p5)
    {
        this.$endLiveEntity = p1;
        this.$transactionAmount = p2;
        this.$productExposure = p3;
        this.$conversionRate = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        return new com.yunke.rpa.business.scripts.douyin.DyScript$captureLiveData$2$1$1(this.$endLiveEntity, this.$transactionAmount, this.$productExposure, this.$conversionRate, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.scripts.douyin.DyScript$captureLiveData$2$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p9)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        String v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p9);
            Object v9_2 = timber.log.Timber.a;
            Object[] v3_11 = v9_2.v("DY");
            String v4_0 = this.$endLiveEntity;
            int v5_1 = new StringBuilder();
            v5_1.append("保存直播数据：");
            v5_1.append(v4_0);
            Object[] v6_1 = new Object[0];
            v3_11.k(v5_1.toString(), v6_1);
            if (this.$transactionAmount.element != null) {
                Object[] v3_2 = v9_2.v("DY");
                String v4_3 = this.$transactionAmount.element;
                Object[] v6_3 = new StringBuilder();
                v6_3.append("成交金额：");
                v6_3.append(v4_3);
                Object[] v6_4 = new Object[0];
                v3_2.k(v6_3.toString(), v6_4);
            }
            if (this.$productExposure.element != null) {
                Object[] v3_5 = v9_2.v("DY");
                String v4_6 = this.$productExposure.element;
                Object[] v6_6 = new StringBuilder();
                v6_6.append("商品曝光数：");
                v6_6.append(v4_6);
                Object[] v6_7 = new Object[0];
                v3_5.k(v6_6.toString(), v6_7);
            }
            if (this.$conversionRate.element != null) {
                Object v9_1 = v9_2.v("DY");
                String v1_2 = this.$conversionRate.element;
                Object[] v3_9 = new StringBuilder();
                v3_9.append("商品曝光成交率：");
                v3_9.append(v1_2);
                Object[] v3_10 = new Object[0];
                v9_1.k(v3_9.toString(), v3_10);
            }
            Object v9_3 = this.$endLiveEntity;
            this.label = 1;
            if (com.yunke.rpa.data.d.e(v9_3, this) == v0) {
                return v0;
            }
        } else {
            if (v1_0 != 1) {
                kotlin.l v8_1 = new IllegalStateException;
                v8_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v8_1;
            } else {
                kotlin.e.b(p9);
            }
        }
        com.yunke.rpa.business.d.e(this.$endLiveEntity);
        com.yunke.rpa.business.scripts.douyin.m.u();
        return kotlin.l.a;
    }
}

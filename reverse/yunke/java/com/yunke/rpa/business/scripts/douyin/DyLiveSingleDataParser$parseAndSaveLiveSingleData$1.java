package com.yunke.rpa.business.scripts.douyin;
final class DyLiveSingleDataParser$parseAndSaveLiveSingleData$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.rpa.model.db.LiveSingleDataEntity $liveDataEntity;
    int label;

    public DyLiveSingleDataParser$parseAndSaveLiveSingleData$1(com.yunke.rpa.model.db.LiveSingleDataEntity p1, kotlin.coroutines.c p2)
    {
        this.$liveDataEntity = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.rpa.business.scripts.douyin.DyLiveSingleDataParser$parseAndSaveLiveSingleData$1(this.$liveDataEntity, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.scripts.douyin.DyLiveSingleDataParser$parseAndSaveLiveSingleData$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        Object[] v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p6);
                timber.log.Timber$b v6_7 = this.$liveDataEntity;
                this.label = 1;
                if (com.yunke.rpa.data.d.h(v6_7, this) != v0_0) {
                    timber.log.Timber$b v6_6 = timber.log.Timber.a.v("DyLiveSingleDataParser");
                    kotlin.l v5_3 = this.$liveDataEntity;
                    Object[] v0_3 = new StringBuilder();
                    v0_3.append("抖音直播单场数据保存成功：");
                    v0_3.append(v5_3);
                    Object[] v0_4 = new Object[0];
                    v6_6.k(v0_3.toString(), v0_4);
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    kotlin.l v5_1 = new IllegalStateException;
                    v5_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v5_1;
                } else {
                    kotlin.e.b(p6);
                }
            }
        } catch (kotlin.l v5_2) {
            Object[] v0_1 = new Object[0];
            timber.log.Timber.a.v("DyLiveSingleDataParser").f(v5_2, "抖音直播单场数据保存失败", v0_1);
        }
        return kotlin.l.a;
    }
}

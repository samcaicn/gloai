package com.yunke.helper.ui.newMain.repository;
public final class MineRepository {
    public static final int a;

    static MineRepository()
    {
        return;
    }

    public MineRepository()
    {
        return;
    }

    public final Object a(kotlin.coroutines.Continuation p5)
    {
        String v0_2;
        if (!(p5 instanceof com.yunke.helper.ui.newMain.repository.MineRepository$getCompanyConfigs$1)) {
            v0_2 = new com.yunke.helper.ui.newMain.repository.MineRepository$getCompanyConfigs$1(this, p5);
        } else {
            v0_2 = ((com.yunke.helper.ui.newMain.repository.MineRepository$getCompanyConfigs$1) p5);
            Object v1_2 = ((com.yunke.helper.ui.newMain.repository.MineRepository$getCompanyConfigs$1) p5).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.repository.MineRepository$getCompanyConfigs$1) p5).c = (v1_2 - -2147483648);
            }
        }
        java.util.List v5_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.c;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v5_1);
            java.util.List v5_3 = com.yunke.common.net.d.F().g();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_3, "withProbe().getUsersByLoginUserPhone()");
            v0_2.c = 1;
            v5_1 = com.yunke.helper.utils.CallAwaitKt.awaitCB(v5_3, v0_2);
            if (v5_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v5_1);
            }
        }
        java.util.List v5_7 = ((com.yunke.entity.YunkeDataListEntity) v5_1).getData();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_7, "withProbe().getUsersByLo…panyConfigEntity>>().data");
        return v5_7;
    }
}

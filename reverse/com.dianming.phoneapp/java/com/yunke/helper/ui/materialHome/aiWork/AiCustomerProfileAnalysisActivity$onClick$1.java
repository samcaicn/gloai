package com.yunke.helper.ui.materialHome.aiWork;
final class AiCustomerProfileAnalysisActivity$onClick$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity a;

    AiCustomerProfileAnalysisActivity$onClick$1(com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity p1)
    {
        this.a = p1;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke()
    {
        com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity v0_0 = com.yunke.util.LogUtils.a;
        v0_0.c(com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity.M(this.a).a().getValue());
        int v1_7 = ((com.yunke.common.net.entity.AiReminderEntity) com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity.M(this.a).c().getValue());
        double v2_1 = com.yunke.util.GsonUtils.a.d(v1_7);
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("entity--");
        v3_1.append(v2_1);
        v0_0.c(v3_1.toString());
        if (v1_7 == 0) {
            com.yunke.common.util.a.b(this.a, "获取AI点数失败，请退出重新获取");
            return;
        } else {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(((Boolean) com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity.M(this.a).d().getValue()), Boolean.TRUE)) {
                if (((double) v1_7.getRechargePointsMust()) < v1_7.getRemainingTimes()) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity.M(this.a).a().getValue(), Boolean.FALSE)) {
                        this.a.S(this.a);
                        return;
                    } else {
                        this.a.R(this.a, 2);
                        return;
                    }
                } else {
                    this.a.R(this.a, 3);
                    return;
                }
            } else {
                if (((double) v1_7.getRechargePointsMust()) < v1_7.getRemainingTimes()) {
                    if (((double) v1_7.getRechargePoints()) < v1_7.getRemainingTimes()) {
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity.M(this.a).a().getValue(), Boolean.FALSE)) {
                            this.a.S(this.a);
                            return;
                        } else {
                            this.a.R(this.a, 1);
                            return;
                        }
                    } else {
                        this.a.R(this.a, 5);
                        return;
                    }
                } else {
                    this.a.R(this.a, 4);
                    return;
                }
            }
        }
    }
}

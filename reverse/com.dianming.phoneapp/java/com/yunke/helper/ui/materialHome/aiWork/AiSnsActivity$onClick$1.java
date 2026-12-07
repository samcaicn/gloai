package com.yunke.helper.ui.materialHome.aiWork;
final class AiSnsActivity$onClick$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AiSnsActivity a;

    AiSnsActivity$onClick$1(com.yunke.helper.ui.materialHome.aiWork.AiSnsActivity p1)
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
        com.yunke.util.LogUtils.a.c(com.yunke.helper.ui.materialHome.aiWork.AiSnsActivity.M(this.a).b().getValue());
        com.yunke.helper.ui.materialHome.aiWork.AiSnsActivity v0_8 = ((com.yunke.common.net.entity.AiReminderEntity) com.yunke.helper.ui.materialHome.aiWork.AiSnsActivity.M(this.a).d().getValue());
        if (v0_8 == null) {
            com.yunke.common.util.a.b(this.a, "获取AI点数失败，请退出重新获取");
            return;
        } else {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(((Boolean) com.yunke.helper.ui.materialHome.aiWork.AiSnsActivity.M(this.a).e().getValue()), Boolean.TRUE)) {
                if (((double) v0_8.getRechargePointsMust()) < v0_8.getRemainingTimes()) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.ui.materialHome.aiWork.AiSnsActivity.M(this.a).b().getValue(), Boolean.FALSE)) {
                        this.a.P();
                        return;
                    } else {
                        com.yunke.helper.ui.materialHome.aiWork.AiSnsActivity.M(this.a).v(this.a, 2);
                        return;
                    }
                } else {
                    com.yunke.helper.ui.materialHome.aiWork.AiSnsActivity.M(this.a).v(this.a, 3);
                    return;
                }
            } else {
                if (((double) v0_8.getRechargePointsMust()) < v0_8.getRemainingTimes()) {
                    if (((double) v0_8.getRechargePoints()) < v0_8.getRemainingTimes()) {
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.ui.materialHome.aiWork.AiSnsActivity.M(this.a).b().getValue(), Boolean.FALSE)) {
                            this.a.P();
                            return;
                        } else {
                            com.yunke.helper.ui.materialHome.aiWork.AiSnsActivity.M(this.a).v(this.a, 1);
                            return;
                        }
                    } else {
                        com.yunke.helper.ui.materialHome.aiWork.AiSnsActivity.M(this.a).v(this.a, 5);
                        return;
                    }
                } else {
                    com.yunke.helper.ui.materialHome.aiWork.AiSnsActivity.M(this.a).v(this.a, 4);
                    return;
                }
            }
        }
    }
}

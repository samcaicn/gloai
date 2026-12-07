package com.yunke.helper.ui.wxWindows;
final class AwtCustomersInfoActivity$initLivedata$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity a;

    AwtCustomersInfoActivity$initLivedata$2(com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.common.net.entity.AwtSaveInfoEntity p4)
    {
        com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity v0_0 = com.yunke.util.LogUtils.a;
        v0_0.c("---viewModel.saveInfoLiveData---");
        com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.W(this.a, 0);
        if (p4 != null) {
            com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity v0_1 = this.a;
            if (!com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.T(v0_1)) {
                com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.R(v0_1, p4);
                return;
            } else {
                com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.S(v0_1, p4);
                return;
            }
        } else {
            com.yunke.common.util.a.b(this.a, "保存异常");
            v0_0.c("数据出现异常，保存编辑失败了，没返回东西");
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.common.net.entity.AwtSaveInfoEntity) p1));
        return kotlin.Unit.INSTANCE;
    }
}

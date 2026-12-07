package com.yunke.helper.ui.wxWindows;
final class WechatLastMessageResultActivity$initLiveData$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity a;

    WechatLastMessageResultActivity$initLiveData$1(com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(Integer p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p3, "it");
        if (p3.intValue() < 1) {
            this.a.b0();
        }
        if (p3.intValue() != -1) {
            if (p3.intValue() != -2) {
                if (p3.intValue() == -3) {
                    com.yunke.common.util.a.b(this.a, "生成异常，请退出后重新生成");
                }
                return;
            } else {
                com.yunke.common.util.a.b(this.a, "网络异常！");
                return;
            }
        } else {
            com.yunke.common.util.a.b(this.a, "生成失败！");
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((Integer) p1));
        return kotlin.Unit.INSTANCE;
    }
}

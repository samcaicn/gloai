package com.yunke.helper.ui.wxWindows;
final class WechatHomeWindowActivity$initLiveData$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity a;

    WechatHomeWindowActivity$initLiveData$2(com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(Integer p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p6, "it");
        if (p6.intValue() > 0) {
            if (com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity.N(this.a) == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            int v6_2 = com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity.N(this.a);
            com.yunke.helper.ui.wxWindows.adapter.WechatHomeWindowAdapter v1 = 0;
            if (v6_2 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v6_2 = 0;
            }
            if (!v6_2.getData().isEmpty()) {
                int v6_6 = com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity.N(this.a);
                if (v6_6 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v6_6 = 0;
                }
                int v6_9 = v6_6.getData().iterator();
                while (v6_9.hasNext()) {
                    com.yunke.common.net.entity.WindowFunctionAllEntity v2_1 = v6_9.next();
                    if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.common.net.entity.WindowFunctionAllEntity) v2_1).getName(), "智能分析")) {
                    }
                    com.yunke.common.net.entity.WindowFunctionAllEntity v2_2 = ((com.yunke.common.net.entity.WindowFunctionAllEntity) v2_1);
                    if (v2_2 != null) {
                        int v6_10 = this.a;
                        v2_2.setNewIcon(Boolean.TRUE);
                        int v3_5 = com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity.N(v6_10);
                        if (v3_5 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                            v3_5 = 0;
                        }
                        int v6_12 = com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity.N(v6_10);
                        if (v6_12 != 0) {
                            v1 = v6_12;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        }
                        v3_5.notifyItemChanged(v1.getData().indexOf(v2_2));
                    }
                }
                v2_1 = 0;
            }
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((Integer) p1));
        return kotlin.Unit.INSTANCE;
    }
}

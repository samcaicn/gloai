package com.yunke.helper.ui.wxWindows;
final class WechatHomeWindowActivity$initLiveData$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity a;

    WechatHomeWindowActivity$initLiveData$1(com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.util.List p5)
    {
        com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity.Q(this.a);
        if (!p5.isEmpty()) {
            if ((p5.size() != 1) || (com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity.P(this.a) == 0)) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p5, "it");
                int v0_4 = new java.util.ArrayList();
                android.view.View v5_1 = p5.iterator();
                while (v5_1.hasNext()) {
                    String v1_2 = v5_1.next();
                    boolean v2_3 = com.yunke.helper.utils.FunctionConfigHelper.a.f(((com.yunke.common.net.entity.WindowFunctionAllEntity) v1_2).getName());
                    if ((!v2_3) || (com.yunke.helper.utils.j.b(v2_3.intValue()))) {
                        v0_4.add(v1_2);
                    }
                }
                if (!v0_4.isEmpty()) {
                    android.view.View v5_4 = com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity.N(this.a);
                    String v1_1 = 0;
                    if (v5_4 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v5_4 = 0;
                    }
                    v5_4.setNewInstance(kotlin.jvm.internal.TypeIntrinsics.asMutableList(v0_4));
                    android.view.View v5_7 = com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity.M(this.a);
                    if (v5_7 != null) {
                        v1_1 = v5_7;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    v1_1.vLine.setVisibility(0);
                    return;
                } else {
                    com.yunke.util.LogUtils.a.c("filteredList.isEmpty()--0000");
                    this.a.finish();
                    return;
                }
            } else {
                int v0_10 = this.a;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p5, "it");
                com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity.R(v0_10, ((com.yunke.common.net.entity.WindowFunctionAllEntity) kotlin.collections.CollectionsKt.first(p5)));
                return;
            }
        } else {
            com.yunke.util.LogUtils.a.c("list.isEmpty()--0000");
            this.a.finish();
            return;
        }
    }
}

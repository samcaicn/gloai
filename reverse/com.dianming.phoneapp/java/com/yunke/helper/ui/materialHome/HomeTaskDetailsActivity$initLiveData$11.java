package com.yunke.helper.ui.materialHome;
final class HomeTaskDetailsActivity$initLiveData$11 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity a;

    HomeTaskDetailsActivity$initLiveData$11(com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(Integer p7)
    {
        if ((p7 == null) || (p7.intValue() != 0)) {
            if ((p7 == null) || (p7.intValue() != 1)) {
                if ((p7 == null) || (p7.intValue() != 2)) {
                    if (((p7 == null) || (p7.intValue() != -1)) && ((p7 == null) || (p7.intValue() != 3))) {
                        if ((p7 != null) && (p7.intValue() == -2)) {
                            com.yunke.common.util.a.b(this.a, "网络异常！");
                        }
                    } else {
                        com.yunke.common.util.a.b(this.a, "获取内容失败");
                        return;
                    }
                }
            } else {
                this.a.z0();
                com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity v7_2 = com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.O(this.a);
                if (v7_2 != null) {
                    v7_2.P();
                }
                com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity v7_3 = this.a;
                com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.f0(v7_3, kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(v7_3), 0, 0, new com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity$initLiveData$11$1(this.a, 0), 3, 0));
                return;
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

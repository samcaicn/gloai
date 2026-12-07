package com.yunke.helper.ui.materialHome;
final class HomeTaskDetailsActivity$initView$1 implements androidx.lifecycle.Observer {
    final synthetic com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity a;

    HomeTaskDetailsActivity$initView$1(com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void a(com.yunke.common.net.entity.XhsSmartEntity p7)
    {
        com.yunke.helper.ui.windows.Windows v0_5 = com.yunke.util.GsonUtils.a.d(p7);
        int v1_2 = new StringBuilder();
        v1_2.append("----post内容--");
        v1_2.append(v0_5);
        com.yunke.util.j.c("小红书配图", v1_2.toString());
        com.yunke.helper.ui.windows.Windows v0_2 = com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.O(this.a);
        if (v0_2 != null) {
            v0_2.t();
        }
        com.yunke.helper.ui.windows.Windows v0_4 = com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.Q(this.a);
        String v3 = 0;
        if (v0_4 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_4, 0, 1, 0);
        }
        if (p7 != null) {
            if (android.text.TextUtils.isEmpty(p7.getTaskKey())) {
                p7 = 0;
            }
            if (p7 != null) {
                com.yunke.helper.ui.windows.Windows v0_9 = this.a;
                int v1_3 = p7.getTaskKey();
                int v4 = com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.P(v0_9);
                if (v4 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("task_key");
                    v4 = 0;
                }
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_3, v4)) {
                    String v7_3 = p7.getTaskKey();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_3, "validEvent.taskKey");
                    com.yunke.helper.ui.windows.Windows.a.m0(v7_3, Boolean.TRUE);
                    return;
                } else {
                    com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.T(v0_9, (p7.getRegenerate().booleanValue() ^ 1));
                    int v1_10 = com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.R(v0_9);
                    String v2_2 = com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.P(v0_9);
                    if (v2_2 != null) {
                        v3 = v2_2;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("task_key");
                    }
                    v1_10.y(v3);
                    if (p7.getAiGenerateStatus() == 3) {
                        com.yunke.common.util.a.b(v0_9, "生成失败");
                    }
                    return;
                }
            }
        }
        com.yunke.util.j.c("小红书配图", "----post内容--处理无效事件");
        com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.T(this.a, 0);
        return;
    }

    public bridge synthetic void onChanged(Object p1)
    {
        this.a(((com.yunke.common.net.entity.XhsSmartEntity) p1));
        return;
    }
}

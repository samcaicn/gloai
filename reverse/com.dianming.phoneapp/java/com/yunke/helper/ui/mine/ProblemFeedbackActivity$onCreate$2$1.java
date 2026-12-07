package com.yunke.helper.ui.mine;
public final class ProblemFeedbackActivity$onCreate$2$1 implements com.hjq.permissions.e {
    final synthetic com.yunke.helper.ui.mine.ProblemFeedbackActivity a;

    ProblemFeedbackActivity$onCreate$2$1(com.yunke.helper.ui.mine.ProblemFeedbackActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(java.util.List p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "permissions");
        if (p3 == null) {
            Object[] v2_2 = new Object[0];
            com.blankj.utilcode.util.ToastUtils.S("权限获取失败", v2_2);
            return;
        } else {
            com.hjq.permissions.g0.y(this.a, p2);
            return;
        }
    }

    public void b(java.util.List p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "permissions");
        if (p3 != null) {
            com.yunke.helper.ui.mine.ProblemFeedbackActivity.K(this.a);
            return;
        } else {
            com.yunke.helper.ui.mine.ProblemFeedbackActivity v2_3 = new Object[0];
            com.blankj.utilcode.util.ToastUtils.S("请同意读取权限，以便于更好的分析问题", v2_3);
            return;
        }
    }
}

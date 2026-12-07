package com.yunke.helper.ui.home;
public final class MainActivity$updateLoading$mAppUpdater$1 implements f2.b {
    final synthetic com.yunke.helper.ui.home.MainActivity a;

    MainActivity$updateLoading$mAppUpdater$1(com.yunke.helper.ui.home.MainActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(long p1, long p3, boolean p5)
    {
        if (p5 != null) {
            com.yunke.helper.ui.home.MainActivity.X(this.a, p1, p3);
        }
        return;
    }

    public void b(boolean p4)
    {
        if (p4 == 0) {
            int v4_1;
            android.widget.TextView v1_0 = new Object[0];
            com.blankj.utilcode.util.ToastUtils.W("开始下载…", v1_0);
            int v4_14 = com.yunke.helper.ui.home.MainActivity.P(this.a);
            android.widget.TextView v1_2 = 0;
            if (v4_14 == 0) {
                v4_1 = 0;
            } else {
                v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) v4_14.findViewById(2131362557));
            }
            if (v4_1 != 0) {
                v4_1.setVisibility(0);
            }
            int v4_6;
            int v4_4 = com.yunke.helper.ui.home.MainActivity.P(this.a);
            if (v4_4 == 0) {
                v4_6 = 0;
            } else {
                v4_6 = ((android.widget.TextView) v4_4.findViewById(2131361952));
            }
            if (v4_6 != 0) {
                v4_6.setVisibility(4);
            }
            int v4_9 = com.yunke.helper.ui.home.MainActivity.P(this.a);
            if (v4_9 != 0) {
                v1_2 = ((android.widget.TextView) v4_9.findViewById(2131362037));
            }
            if (v1_2 != null) {
                v1_2.setVisibility(8);
                return;
            } else {
                return;
            }
        } else {
            int v0_4 = new Object[0];
            com.blankj.utilcode.util.ToastUtils.W("已经在下载中,请勿重复下载。", v0_4);
            return;
        }
    }

    public void g(Exception p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "e");
        if (!this.a.isFinishing()) {
            com.yunke.util.LogUtils v0_5 = com.yunke.helper.ui.home.MainActivity.P(this.a);
            if (v0_5 != null) {
                v0_5.dismiss();
            }
            com.yunke.util.LogUtils v0_1 = com.yunke.util.LogUtils.a;
            v0_1.c(p4.getMessage());
            String v4_1 = p4.getMessage();
            String v1_2 = new StringBuilder();
            v1_2.append("--update--下载失败");
            v1_2.append(v4_1);
            com.yunke.util.j.c("wxz", v1_2.toString());
            v0_1.c("下载失败");
        }
        return;
    }

    public void k(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "url");
        return;
    }

    public void l(java.io.File p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "file");
        if (!this.a.isFinishing()) {
            com.yunke.util.LogUtils v2_6 = com.yunke.helper.ui.home.MainActivity.P(this.a);
            if (v2_6 != null) {
                v2_6.dismiss();
            }
            com.yunke.util.j.c("wxz", "--update--下载完成");
            com.yunke.util.LogUtils.a.c("---下载完成");
        }
        return;
    }

    public void onCancel()
    {
        if (!this.a.isFinishing()) {
            com.yunke.util.LogUtils v0_4 = com.yunke.helper.ui.home.MainActivity.P(this.a);
            if (v0_4 != null) {
                v0_4.dismiss();
            }
            com.yunke.util.j.c("wxz", "--update--取消下载");
            com.yunke.util.LogUtils.a.c("取消下载");
        }
        return;
    }
}

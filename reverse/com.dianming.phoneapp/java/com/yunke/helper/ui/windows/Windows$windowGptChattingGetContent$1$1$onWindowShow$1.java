package com.yunke.helper.ui.windows;
public final class Windows$windowGptChattingGetContent$1$1$onWindowShow$1 extends android.content.BroadcastReceiver {
    final synthetic androidx.constraintlayout.widget.Group a;
    final synthetic androidx.constraintlayout.widget.Group b;
    final synthetic com.hjq.window.n c;
    final synthetic android.widget.TextView d;
    final synthetic android.widget.TextView e;
    final synthetic com.google.android.material.progressindicator.LinearProgressIndicator f;
    final synthetic androidx.constraintlayout.widget.ConstraintLayout g;
    final synthetic com.lihang.ShadowLayout h;
    final synthetic android.widget.TextView i;

    Windows$windowGptChattingGetContent$1$1$onWindowShow$1(androidx.constraintlayout.widget.Group p1, androidx.constraintlayout.widget.Group p2, com.hjq.window.n p3, android.widget.TextView p4, android.widget.TextView p5, com.google.android.material.progressindicator.LinearProgressIndicator p6, androidx.constraintlayout.widget.ConstraintLayout p7, com.lihang.ShadowLayout p8, android.widget.TextView p9)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        this.g = p7;
        this.h = p8;
        this.i = p9;
        return;
    }

    public static synthetic void a(com.hjq.window.n p0, androidx.constraintlayout.widget.ConstraintLayout p1)
    {
        com.yunke.helper.ui.windows.Windows$windowGptChattingGetContent$1$1$onWindowShow$1.f(p0, p1);
        return;
    }

    public static synthetic void b(com.hjq.window.n p0, com.lihang.ShadowLayout p1)
    {
        com.yunke.helper.ui.windows.Windows$windowGptChattingGetContent$1$1$onWindowShow$1.e(p0, p1);
        return;
    }

    public static synthetic void c(com.hjq.window.n p0, com.lihang.ShadowLayout p1)
    {
        com.yunke.helper.ui.windows.Windows$windowGptChattingGetContent$1$1$onWindowShow$1.d(p0, p1);
        return;
    }

    private static final void d(com.hjq.window.n p1, com.lihang.ShadowLayout p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "easyWindow");
        com.yunke.util.LogUtils.a.c("---111---222");
        p1.j();
        p1.G();
        return;
    }

    private static final void e(com.hjq.window.n p0, com.lihang.ShadowLayout p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "easyWindow");
        p0.j();
        p0.G();
        return;
    }

    private static final void f(com.hjq.window.n p1, androidx.constraintlayout.widget.ConstraintLayout p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "easyWindow");
        com.yunke.util.LogUtils.a.c("---111---222");
        p1.j();
        p1.G();
        return;
    }

    public void onReceive(android.content.Context p6, android.content.Intent p7)
    {
        if (p7 != null) {
            String v6_4 = p7.getStringExtra("name");
            if (v6_4 != null) {
                String v1_2 = this.i;
                int v2_2 = this.d;
                if (!android.text.TextUtils.isEmpty(v6_4)) {
                    StringBuilder v3_1 = new StringBuilder();
                    v3_1.append("正在对您与");
                    v3_1.append(v6_4);
                    v1_2.setText(v3_1.toString());
                    v2_2.setText("最近的对话记录进行智能分析");
                }
            }
            String v6_3 = p7.getIntExtra("progress", 0);
            if (v6_3 != -1) {
                if (v6_3 < 100) {
                    if (v6_3 > null) {
                        this.f.setProgress(v6_3);
                        android.widget.TextView v7_2 = this.e;
                        StringBuilder v0_1 = new StringBuilder();
                        v0_1.append("请勿操作屏幕 ");
                        v0_1.append(v6_3);
                        v0_1.append("%");
                        v7_2.setText(v0_1.toString());
                    }
                } else {
                    this.d.setText("最近的对话记录进行智能分析");
                    this.e.setVisibility(8);
                    this.f.setVisibility(8);
                    this.g.setVisibility(0);
                    this.h.setVisibility(0);
                    p7.getStringExtra("wxid");
                    this.c.n0(2131361977, new com.yunke.helper.ui.windows.s()).F();
                    this.c.n0(2131362294, new com.yunke.helper.ui.windows.t()).F();
                    return;
                }
            } else {
                this.a.setVisibility(8);
                this.b.setVisibility(0);
                this.c.n0(2131361952, new com.yunke.helper.ui.windows.r()).F();
                return;
            }
        }
        return;
    }
}

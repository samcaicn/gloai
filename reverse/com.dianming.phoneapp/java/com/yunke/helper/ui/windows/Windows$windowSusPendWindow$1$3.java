package com.yunke.helper.ui.windows;
public final class Windows$windowSusPendWindow$1$3 implements com.hjq.window.n$d {
    final synthetic com.hjq.window.n a;
    final synthetic String b;
    final synthetic String c;

    Windows$windowSusPendWindow$1$3(com.hjq.window.n p1, String p2, String p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void d(com.hjq.window.n p5)
    {
        String v1_1;
        super.d(p5);
        String v0_7 = com.yunke.helper.ui.windows.Windows.a.t();
        if (p5 == null) {
            v1_1 = 0;
        } else {
            v1_1 = 1;
        }
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("windowTaskExecuteSuspend onWindowShow ");
        v2_1.append(v1_1);
        com.yunke.util.j.a(v0_7, v2_1.toString());
        if ((!android.text.TextUtils.isEmpty(this.a.t())) && (p5 != null)) {
            String v0_8;
            if (!android.text.TextUtils.isEmpty(this.b)) {
                v0_8 = this.b;
            } else {
                v0_8 = this.c;
            }
            ((android.widget.TextView) p5.n(2131365980)).setText(v0_8);
        }
        return;
    }
}

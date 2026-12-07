package com.yunke.helper.ui.windows;
public final class Windows$windowSuperiorLimitWindow$1$4 implements com.hjq.window.n$d {
    final synthetic String a;

    Windows$windowSuperiorLimitWindow$1$4(String p1)
    {
        this.a = p1;
        return;
    }

    public void d(com.hjq.window.n p10)
    {
        StringBuilder v2_5;
        super.d(p10);
        android.text.Spanned v0_4 = com.yunke.helper.ui.windows.Windows.a.t();
        if (p10 == 0) {
            v2_5 = 0;
        } else {
            v2_5 = 1;
        }
        int v10_1;
        String v3_3 = new StringBuilder();
        v3_3.append("windowTaskExecuteSuspend onWindowShow ");
        v3_3.append(v2_5);
        com.yunke.util.j.a(v0_4, v3_3.toString());
        if (p10 == 0) {
            v10_1 = 0;
        } else {
            v10_1 = ((android.widget.TextView) p10.n(2131365980));
        }
        android.text.Spanned v0_2 = this.a;
        StringBuilder v2_2 = new StringBuilder();
        v2_2.append("您已达到主动添加好友上限");
        v2_2.append(v0_2);
        v2_2.append("次");
        String v3_1 = v2_2.toString();
        android.text.Spanned v0_5 = this.a;
        StringBuilder v2_4 = new StringBuilder();
        v2_4.append("<font color=\"");
        v2_4.append("#1D83FF");
        v2_4.append("\">");
        v2_4.append(v0_5);
        v2_4.append("</font>");
        String vtmp16 = kotlin.text.StringsKt.replace$default(v3_1, this.a, v2_4.toString(), 0, 4, 0);
        if (v10_1 != 0) {
            v10_1.setText(androidx.core.text.HtmlCompat.fromHtml(vtmp16, 0));
            return;
        } else {
            return;
        }
    }
}

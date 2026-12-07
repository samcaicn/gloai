package com.yunke.helper.ui;
 class PushCardActivity$3 implements o.e {
    final synthetic android.widget.TextView a;
    final synthetic com.yunke.helper.ui.PushCardActivity b;

    PushCardActivity$3(com.yunke.helper.ui.PushCardActivity p1, android.widget.TextView p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void a(int p2, int p3, int p4, android.view.View p5)
    {
        String v4_4;
        String v5_3 = "";
        if (com.yunke.helper.ui.PushCardActivity.R(this.b).size() <= 0) {
            v4_4 = "";
        } else {
            v4_4 = ((com.yunke.helper.JsonBean) com.yunke.helper.ui.PushCardActivity.R(this.b).get(p2)).getPickerViewText();
        }
        if ((com.yunke.helper.ui.PushCardActivity.S(this.b).size() > 0) && (((java.util.ArrayList) com.yunke.helper.ui.PushCardActivity.S(this.b).get(p2)).size() > 0)) {
            v5_3 = ((String) ((java.util.ArrayList) com.yunke.helper.ui.PushCardActivity.S(this.b).get(p2)).get(p3));
        }
        Object v2_5 = new StringBuilder();
        v2_5.append(v4_4);
        v2_5.append(v5_3);
        this.a.setText(v2_5.toString());
        return;
    }
}

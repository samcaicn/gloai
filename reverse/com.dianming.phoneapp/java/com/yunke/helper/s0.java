package com.yunke.helper;
public class s0 extends android.app.Dialog implements android.view.View$OnClickListener {
    private final android.app.Activity a;
    private final android.view.WindowManager$LayoutParams b;
    private final int c;
    private final int d;

    public s0(android.app.Activity p2, int p3, int p4)
    {
        super(p2, 2132082974);
        super.a = p2;
        super.c = p3;
        super.d = p4;
        android.view.View v2_1 = android.view.LayoutInflater.from(p2).inflate(2131560565, 0);
        super.setContentView(v2_1);
        int v3_2 = super.getWindow().getAttributes();
        super.b = v3_2;
        v3_2.gravity = 17;
        v3_2.width = -1;
        v3_2.height = -2;
        v3_2.dimAmount = 1053609165;
        super.getWindow().setAttributes(v3_2);
        v2_1.findViewById(2131365892).setOnClickListener(super);
        v2_1.findViewById(2131365662).setOnClickListener(super);
        return;
    }

    public void onClick(android.view.View p4)
    {
        android.app.Activity v4_1 = p4.getId();
        if (v4_1 != 2131365892) {
            if (v4_1 == 2131365662) {
                this.a.startActivity(new android.content.Intent(this.a, com.yunke.helper.ui.web.PayVipWebView));
                this.dismiss();
                this.a.finish();
            }
            return;
        } else {
            com.yunke.common.util.a.b(this.a, "暂未开放");
            this.dismiss();
            return;
        }
    }
}

package com.yunke.helper;
public class r0 extends android.app.Dialog implements android.view.View$OnClickListener {
    private final android.app.Activity a;
    private final android.view.WindowManager$LayoutParams b;

    public r0(android.app.Activity p3)
    {
        super(p3, 2132082974);
        super.a = p3;
        android.view.View v3_3 = android.view.LayoutInflater.from(p3).inflate(2131560564, 0);
        super.setContentView(v3_3);
        int v0_2 = super.getWindow().getAttributes();
        super.b = v0_2;
        v0_2.gravity = 17;
        v0_2.width = -1;
        v0_2.height = -2;
        v0_2.dimAmount = 1053609165;
        super.getWindow().setAttributes(v0_2);
        v3_3.findViewById(2131366103).setOnClickListener(super);
        v3_3.findViewById(2131365662).setOnClickListener(super);
        return;
    }

    public void onClick(android.view.View p4)
    {
        android.app.Activity v4_1 = p4.getId();
        if (v4_1 != 2131366103) {
            if (v4_1 == 2131365662) {
                this.a.startActivity(new android.content.Intent(this.a, com.yunke.helper.ui.web.PayVipWebView));
                this.dismiss();
                this.a.finish();
            }
            return;
        } else {
            com.yunke.helper.ui.BrowserUtil.d(this.a);
            this.dismiss();
            this.a.finish();
            return;
        }
    }
}

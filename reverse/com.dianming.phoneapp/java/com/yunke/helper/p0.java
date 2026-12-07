package com.yunke.helper;
public class p0 extends android.app.Dialog implements android.view.View$OnClickListener {
    private final android.app.Activity a;
    private final android.view.WindowManager$LayoutParams b;
    private final android.widget.EditText c;
    private final java.util.ArrayList d;

    public p0(android.app.Activity p2, java.util.ArrayList p3)
    {
        super(p2, 2132082974);
        super.a = p2;
        super.d = p3;
        android.widget.EditText v2_4 = android.view.LayoutInflater.from(p2).inflate(2131560517, 0);
        super.setContentView(v2_4);
        int v3_2 = super.getWindow().getAttributes();
        super.b = v3_2;
        v3_2.gravity = 17;
        v3_2.width = -1;
        v3_2.height = -2;
        v3_2.dimAmount = 1053609165;
        super.getWindow().setAttributes(v3_2);
        v2_4.findViewById(2131362894).setOnClickListener(super);
        v2_4.findViewById(2131361952).setOnClickListener(super);
        v2_4.findViewById(2131364822).setOnClickListener(super);
        v2_4.findViewById(2131364828).setOnClickListener(super);
        v2_4.findViewById(2131364835).setOnClickListener(super);
        v2_4.findViewById(2131364839).setOnClickListener(super);
        super.c = ((android.widget.EditText) v2_4.findViewById(2131363120));
        return;
    }

    public void onClick(android.view.View p5)
    {
        android.widget.EditText v0_0 = p5.getId();
        if (v0_0 != 2131362894) {
            if (v0_0 != 2131361952) {
                if ((v0_0 == 2131364822) || ((v0_0 == 2131364828) || ((v0_0 == 2131364835) || (v0_0 == 2131364839)))) {
                    this.c.setText(((android.widget.TextView) p5).getText().toString());
                    return;
                }
            } else {
                android.app.Activity v5_5 = new java.util.concurrent.LinkedBlockingQueue();
                android.widget.EditText v0_3 = new java.util.HashMap();
                int v1_4 = this.d.iterator();
                while (v1_4.hasNext()) {
                    String v2_6 = ((com.yunke.common.net.entity.GuestEntity) v1_4.next());
                    if (v2_6.isSelected()) {
                        try {
                            String v3_2 = com.yunke.common.utils.d.b(v2_6.getWxcode());
                        } catch (String v3_3) {
                            android.util.Log.getStackTraceString(v3_3);
                            v3_2 = "";
                        }
                        v5_5.add(v3_2);
                        v0_3.put(v3_2, String.valueOf(v2_6.getId()));
                    }
                }
                com.yunke.helper.task.m4.i2(this.a, v5_5, v0_3, this.c.getText().toString().trim());
                this.dismiss();
                this.a.finish();
            }
            return;
        } else {
            this.dismiss();
            return;
        }
    }
}

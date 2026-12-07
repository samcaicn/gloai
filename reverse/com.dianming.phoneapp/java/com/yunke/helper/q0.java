package com.yunke.helper;
public class q0 extends android.app.Dialog implements android.view.View$OnClickListener {
    private final android.app.Activity a;
    private final android.view.WindowManager$LayoutParams b;
    private final int c;
    private final android.widget.TextView d;

    public q0(android.app.Activity p3, int p4)
    {
        super(p3, 2132082974);
        super.a = p3;
        super.c = p4;
        android.widget.TextView v3_4 = android.view.LayoutInflater.from(p3).inflate(2131560520, 0);
        super.setContentView(v3_4);
        StringBuilder v0_2 = super.getWindow().getAttributes();
        super.b = v0_2;
        v0_2.gravity = 17;
        v0_2.width = -1;
        v0_2.height = -2;
        v0_2.dimAmount = 1053609165;
        super.getWindow().setAttributes(v0_2);
        v3_4.findViewById(2131362037).setOnClickListener(super);
        v3_4.findViewById(2131361892).setOnClickListener(super);
        v3_4.findViewById(2131362838).setOnClickListener(super);
        android.widget.TextView v3_2 = ((android.widget.TextView) v3_4.findViewById(2131364097));
        super.d = v3_2;
        StringBuilder v0_11 = new StringBuilder();
        v0_11.append("上次操作备份到第");
        v0_11.append(p4);
        v0_11.append("个好友，是否继续上一次的备份？");
        v3_2.setText(v0_11.toString());
        return;
    }

    public void onClick(android.view.View p2)
    {
        android.app.Activity v2_1 = p2.getId();
        if (v2_1 != 2131362037) {
            if (v2_1 != 2131361892) {
                if ((v2_1 == 2131362838) && (com.yunke.helper.task.m4.L4(this.a, this.c))) {
                    this.dismiss();
                    this.a.finish();
                }
            } else {
                if (com.yunke.helper.task.m4.L4(this.a, 0)) {
                    this.a.finish();
                    return;
                }
            }
            return;
        } else {
            this.dismiss();
            return;
        }
    }
}

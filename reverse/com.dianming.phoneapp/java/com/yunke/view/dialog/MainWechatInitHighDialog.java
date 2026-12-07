package com.yunke.view.dialog;
public class MainWechatInitHighDialog extends androidx.appcompat.app.AlertDialog$Builder {
    private androidx.appcompat.app.AlertDialog a;

    public MainWechatInitHighDialog(android.content.Context p1, String p2, String p3)
    {
        super(p1);
        super.c(p1, p2, p3);
        return;
    }

    public static synthetic void a(com.yunke.view.dialog.MainWechatInitHighDialog p0, android.view.View p1)
    {
        p0.b();
        return;
    }

    private void b()
    {
        androidx.appcompat.app.AlertDialog v0 = this.a;
        if (v0 != null) {
            v0.dismiss();
        }
        return;
    }

    private void c(android.content.Context p4, String p5, String p6)
    {
        android.widget.TextView v4_4 = android.view.LayoutInflater.from(p4).inflate(com.yunke.enterprise.R$layout.dialog_main_init, 0);
        this.setView(v4_4);
        android.widget.TextView v1_2 = ((android.widget.TextView) v4_4.findViewById(com.yunke.enterprise.R$id.dialog_mass));
        android.widget.TextView v4_3 = ((android.widget.TextView) v4_4.findViewById(com.yunke.enterprise.R$id.tv_button));
        ((android.widget.TextView) v4_4.findViewById(com.yunke.enterprise.R$id.title)).setText(p5);
        v1_2.setText(p6);
        v4_3.setOnClickListener(new n3.a(this));
        return;
    }

    public androidx.appcompat.app.AlertDialog show()
    {
        androidx.appcompat.app.AlertDialog v0_0 = super.show();
        this.a = v0_0;
        v0_0.getWindow().setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(0));
        return this.a;
    }
}

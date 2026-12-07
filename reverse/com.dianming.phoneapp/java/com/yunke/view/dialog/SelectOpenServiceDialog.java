package com.yunke.view.dialog;
public class SelectOpenServiceDialog extends androidx.appcompat.app.AlertDialog$Builder implements android.view.View$OnClickListener {
    private androidx.appcompat.app.AlertDialog a;
    private com.yunke.view.dialog.SelectOpenServiceDialog$a b;

    public SelectOpenServiceDialog(android.content.Context p1, String p2, String p3, String p4)
    {
        super(p1);
        super.d(p1, p2, p3, p4);
        return;
    }

    public static synthetic void a(com.yunke.view.dialog.SelectOpenServiceDialog p0, android.view.View p1)
    {
        p1 = p0.b;
        if (p1 != null) {
            p1.a();
        }
        p0.c();
        return;
    }

    public static synthetic void b(com.yunke.view.dialog.SelectOpenServiceDialog p0, android.view.View p1)
    {
        p0.c();
        return;
    }

    private void c()
    {
        androidx.appcompat.app.AlertDialog v0 = this.a;
        if (v0 != null) {
            v0.dismiss();
        }
        return;
    }

    private void d(android.content.Context p6, String p7, String p8, String p9)
    {
        n3.c v6_8 = android.view.LayoutInflater.from(p6).inflate(com.yunke.enterprise.R$layout.dialog_delete, 0);
        this.setView(v6_8);
        android.widget.TextView v0_0 = ((android.widget.TextView) v6_8.findViewById(com.yunke.enterprise.R$id.title));
        android.widget.TextView v1_2 = ((android.widget.TextView) v6_8.findViewById(com.yunke.enterprise.R$id.tv_left));
        android.widget.TextView v2_2 = ((android.widget.TextView) v6_8.findViewById(com.yunke.enterprise.R$id.tv_right));
        n3.c v6_3 = ((android.widget.TextView) v6_8.findViewById(com.yunke.enterprise.R$id.dialog_mass));
        String v3_2 = new StringBuilder();
        v3_2.append("到【设置>辅助功能>无障碍>");
        v3_2.append(com.blankj.utilcode.util.h.l());
        v3_2.append("辅助服务】去开启辅助功能服务。\n如果已开启，请重启手机重试。");
        v6_3.setText(v3_2.toString());
        v0_0.setText(p7);
        v6_3.setText(p8);
        v2_2.setText(p9);
        v1_2.setOnClickListener(new n3.b(this));
        v2_2.setOnClickListener(new n3.c(this));
        return;
    }

    public com.yunke.view.dialog.SelectOpenServiceDialog e(com.yunke.view.dialog.SelectOpenServiceDialog$a p1)
    {
        this.b = p1;
        return this;
    }

    public void onClick(android.view.View p1)
    {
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

package com.yunke.common;
public class SelectUpdateAppDialog extends androidx.appcompat.app.AlertDialog$Builder implements android.view.View$OnClickListener {
    private androidx.appcompat.app.AlertDialog a;
    private com.yunke.common.SelectUpdateAppDialog$c b;

    public SelectUpdateAppDialog(android.content.Context p1, String p2, String p3, boolean p4)
    {
        super(p1);
        super.d(p1, p2, p3, p4);
        return;
    }

    static bridge synthetic com.yunke.common.SelectUpdateAppDialog$c a(com.yunke.common.SelectUpdateAppDialog p0)
    {
        return p0.b;
    }

    static bridge synthetic void b(com.yunke.common.SelectUpdateAppDialog p0)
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

    private void d(android.content.Context p5, String p6, String p7, boolean p8)
    {
        android.widget.TextView v5_4 = android.view.LayoutInflater.from(p5).inflate(com.yunke.enterprise.R$layout.dialog_update_app, 0);
        this.setView(v5_4);
        android.widget.TextView v1_2 = ((android.widget.TextView) v5_4.findViewById(com.yunke.enterprise.R$id.update_message));
        android.widget.TextView v2_2 = ((android.widget.TextView) v5_4.findViewById(com.yunke.enterprise.R$id.cancel));
        android.widget.TextView v5_3 = ((android.widget.TextView) v5_4.findViewById(com.yunke.enterprise.R$id.btn));
        ((android.widget.TextView) v5_4.findViewById(com.yunke.enterprise.R$id.version_code)).setText(p6);
        v1_2.setText(p7);
        if (!p8) {
            v2_2.setOnClickListener(new com.yunke.common.SelectUpdateAppDialog$a(this));
        } else {
            v2_2.setVisibility(8);
        }
        v5_3.setOnClickListener(new com.yunke.common.SelectUpdateAppDialog$b(this));
        return;
    }

    public com.yunke.common.SelectUpdateAppDialog e(com.yunke.common.SelectUpdateAppDialog$c p1)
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
        try {
            androidx.appcompat.app.AlertDialog v0_0 = super.show();
            this.a = v0_0;
            v0_0.getWindow().setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(0));
            this.a.setCancelable(0);
        } catch (Exception) {
        }
        return this.a;
    }
}

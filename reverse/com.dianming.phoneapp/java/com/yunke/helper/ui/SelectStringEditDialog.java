package com.yunke.helper.ui;
public class SelectStringEditDialog extends androidx.appcompat.app.AlertDialog$Builder implements android.view.View$OnClickListener {
    private android.widget.TextView a;
    private android.widget.EditText b;
    private android.widget.TextView c;
    private androidx.appcompat.app.AlertDialog d;
    private com.yunke.helper.ui.SelectStringEditDialog$onSelectBtnClickListener e;

    public SelectStringEditDialog(android.content.Context p1, String p2, String p3)
    {
        super(p1);
        super.e(p1, p2, p3);
        return;
    }

    static bridge synthetic android.widget.EditText a(com.yunke.helper.ui.SelectStringEditDialog p0)
    {
        return p0.b;
    }

    static bridge synthetic android.widget.TextView b(com.yunke.helper.ui.SelectStringEditDialog p0)
    {
        return p0.c;
    }

    private void c()
    {
        android.os.IBinder v0_2 = this.d.getCurrentFocus();
        if (v0_2 != null) {
            ((android.view.inputmethod.InputMethodManager) this.b.getContext().getSystemService("input_method")).hideSoftInputFromWindow(v0_2.getWindowToken(), 2);
        }
        return;
    }

    private void d()
    {
        if (this.d != null) {
            this.c();
            this.d.dismiss();
        }
        return;
    }

    private void e(android.content.Context p3, String p4, String p5)
    {
        android.widget.TextView v3_7 = android.view.LayoutInflater.from(p3).inflate(2131559135, 0);
        this.setView(v3_7);
        v3_7.findViewById(2131364194).setOnClickListener(this);
        v3_7.findViewById(2131362037).setOnClickListener(this);
        this.c = ((android.widget.TextView) v3_7.findViewById(2131364914));
        this.a = ((android.widget.TextView) v3_7.findViewById(2131366050));
        this.b = ((android.widget.EditText) v3_7.findViewById(2131363062));
        this.a.setText(p4);
        this.b.setHint(p5);
        this.g();
        this.c.setOnFocusChangeListener(new com.yunke.helper.ui.SelectStringEditDialog$1(this));
        return;
    }

    private void g()
    {
        new java.util.Timer().schedule(new com.yunke.helper.ui.SelectStringEditDialog$2(this), 200);
        return;
    }

    public com.yunke.helper.ui.SelectStringEditDialog f(com.yunke.helper.ui.SelectStringEditDialog$onSelectBtnClickListener p1)
    {
        this.e = p1;
        return this;
    }

    public void onClick(android.view.View p2)
    {
        com.yunke.helper.ui.SelectStringEditDialog$onSelectBtnClickListener v2_1 = p2.getId();
        if (v2_1 == 2131362037) {
            com.yunke.helper.ui.SelectStringEditDialog$onSelectBtnClickListener v2_8 = this.e;
            if (v2_8 != null) {
                v2_8.onSelectCancel();
            }
            this.d();
            return;
        } else {
            if (v2_1 == 2131364194) {
                if (android.text.TextUtils.isEmpty(this.b.getText().toString())) {
                    this.e.onSelectCancel();
                } else {
                    this.e.a(this.b.getText().toString());
                }
                this.d();
                return;
            } else {
                return;
            }
        }
    }

    public androidx.appcompat.app.AlertDialog show()
    {
        androidx.appcompat.app.AlertDialog v0_0 = super.show();
        this.d = v0_0;
        v0_0.getWindow().setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(0));
        this.d.setCancelable(0);
        return this.d;
    }
}

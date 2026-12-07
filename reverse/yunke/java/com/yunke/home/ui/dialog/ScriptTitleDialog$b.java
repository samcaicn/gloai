package com.yunke.home.ui.dialog;
public final class ScriptTitleDialog$b implements android.text.TextWatcher {
    public final synthetic com.yunke.home.ui.dialog.ScriptTitleDialog a;

    public ScriptTitleDialog$b(com.yunke.home.ui.dialog.ScriptTitleDialog p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p1)
    {
        android.widget.TextView v0_2 = com.yunke.home.ui.dialog.ScriptTitleDialog.Q(this.a);
        if (v0_2 != null) {
            String v1_1;
            if (p1 == null) {
                v1_1 = 0;
            } else {
                v1_1 = p1.length();
            }
            v0_2.setText(String.valueOf(v1_1));
            return;
        } else {
            return;
        }
    }

    public void beforeTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        return;
    }

    public void onTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        return;
    }
}

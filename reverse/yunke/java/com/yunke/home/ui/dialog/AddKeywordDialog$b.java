package com.yunke.home.ui.dialog;
public final class AddKeywordDialog$b implements android.text.TextWatcher {
    public final synthetic com.yunke.home.ui.dialog.AddKeywordDialog a;

    public AddKeywordDialog$b(com.yunke.home.ui.dialog.AddKeywordDialog p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p1)
    {
        android.widget.TextView v0_2 = com.yunke.home.ui.dialog.AddKeywordDialog.Q(this.a);
        if (v0_2 != null) {
            String v1_2;
            if (p1 == null) {
                v1_2 = 0;
            } else {
                v1_2 = Integer.valueOf(p1.length());
            }
            v0_2.setText(String.valueOf(v1_2));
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
        int v0_2 = com.yunke.home.ui.dialog.AddKeywordDialog.R(this.a);
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvError");
            v0_2 = 0;
        }
        x.c.e(v0_2);
        return;
    }
}

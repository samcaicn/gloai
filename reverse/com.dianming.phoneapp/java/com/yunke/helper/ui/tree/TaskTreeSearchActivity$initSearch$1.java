package com.yunke.helper.ui.tree;
public final class TaskTreeSearchActivity$initSearch$1 implements android.text.TextWatcher {
    final synthetic com.yunke.helper.ui.tree.TaskTreeSearchActivity a;

    TaskTreeSearchActivity$initSearch$1(com.yunke.helper.ui.tree.TaskTreeSearchActivity p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p1)
    {
        return;
    }

    public void beforeTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        return;
    }

    public void onTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        String v1_1;
        if (p1 == null) {
            v1_1 = 0;
        } else {
            String v1_2 = p1.toString();
            if (v1_2 == null) {
            } else {
                v1_1 = kotlin.text.StringsKt.trim(v1_2).toString();
            }
        }
        if (v1_1 == null) {
            v1_1 = "";
        }
        if (v1_1.length() > 0) {
            com.yunke.helper.ui.tree.TaskTreeSearchActivity.M(this.a).d(v1_1);
        }
        return;
    }
}

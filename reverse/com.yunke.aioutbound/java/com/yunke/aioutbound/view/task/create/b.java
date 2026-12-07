package com.yunke.aioutbound.view.task.create;
public final class b implements android.text.TextWatcher {
    public final synthetic com.yunke.aioutbound.view.task.create.CreateTaskAdapter$ViewHolder a;
    public final synthetic com.yunke.aioutbound.bean.CreateTaskBean b;

    public b(com.yunke.aioutbound.view.task.create.CreateTaskAdapter$ViewHolder p1, com.yunke.aioutbound.bean.CreateTaskBean p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void afterTextChanged(android.text.Editable p6)
    {
        String v3_1;
        com.yunke.aioutbound.view.task.create.CreateTaskAdapter$ViewHolder v0 = this.a;
        android.widget.EditText v1_0 = v0.b;
        android.widget.TextView v2 = v1_0.tvCount;
        v2.getClass();
        android.widget.EditText v1_1 = v1_0.etName;
        v1_1.getClass();
        if (p6 == null) {
            v3_1 = 0;
        } else {
            v3_1 = p6.length();
        }
        String v6_1;
        com.yunke.aioutbound.bean.CreateTaskBean v5_1 = this.b;
        v0.a(v2, v1_1, String.valueOf(v3_1), v5_1.getMax());
        if (p6 == null) {
            v6_1 = "";
        } else {
            v6_1 = p6.toString();
            if (v6_1 == null) {
            }
        }
        v5_1.setContent(v6_1);
        return;
    }

    public final void beforeTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        return;
    }

    public final void onTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        return;
    }
}

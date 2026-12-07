package com.yunke.aioutbound.view.main.customer.create;
public final class d implements android.text.TextWatcher {
    public final synthetic wo0 a;
    public final synthetic com.yunke.aioutbound.view.main.customer.create.CreateCustomerAdapter$ViewHolder b;

    public d(wo0 p1, com.yunke.aioutbound.view.main.customer.create.CreateCustomerAdapter$ViewHolder p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void afterTextChanged(android.text.Editable p3)
    {
        String v3_1;
        if (p3 == null) {
            v3_1 = 0;
        } else {
            v3_1 = p3.toString();
        }
        if (v3_1 == null) {
            v3_1 = "";
        }
        wo0 v0 = this.a;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_1, v0.l)) {
            v0.l = v3_1;
            ((mo0) this.b.b).a(v0);
            return;
        } else {
            return;
        }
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

package com.yunke.aioutbound.view.main.customer.create;
public final class e implements android.text.TextWatcher {
    public final synthetic wo0 a;
    public final synthetic com.yunke.aioutbound.view.main.customer.create.CreateCustomerAdapter$ViewHolder b;

    public e(wo0 p1, com.yunke.aioutbound.view.main.customer.create.CreateCustomerAdapter$ViewHolder p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void afterTextChanged(android.text.Editable p6)
    {
        String v6_1;
        if (p6 == null) {
            v6_1 = 0;
        } else {
            v6_1 = p6.toString();
        }
        if (v6_1 == null) {
            v6_1 = "";
        }
        wo0 v0 = this.a;
        java.util.List v2 = v0.m;
        Integer v3_2 = v0.g;
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(v6_1, v0.l)) || (v3_2 == 1)) {
            v0.l = v6_1;
            if ((v3_2 == 1) || (wo0.r.contains(Integer.valueOf(v0.c)))) {
                v2.clear();
                if (v6_1.length() > 0) {
                    v2.add(kotlin.text.StringsKt.i0(v6_1, "###"));
                }
            }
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

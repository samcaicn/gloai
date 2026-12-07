package com.yunke.material;
public final class IndividualMaterialSearchActivity$initView$1 implements android.text.TextWatcher {
    final synthetic com.yunke.material.IndividualMaterialSearchActivity a;

    IndividualMaterialSearchActivity$initView$1(com.yunke.material.IndividualMaterialSearchActivity p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p2)
    {
        android.widget.ImageView v0_1 = com.yunke.material.IndividualMaterialSearchActivity.M(this.a);
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        int v2_1;
        if (!android.text.TextUtils.isEmpty(p2)) {
            v2_1 = 0;
        } else {
            v2_1 = 8;
        }
        v0_1.ivCancel.setVisibility(v2_1);
        return;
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

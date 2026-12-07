package com.yunke.home.ui.goods.add;
public final class AddGoodsActivity$f implements android.text.TextWatcher {
    public final synthetic com.yunke.home.ui.goods.add.AddGoodsActivity a;

    public AddGoodsActivity$f(com.yunke.home.ui.goods.add.AddGoodsActivity p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p2)
    {
        android.widget.TextView v1_2 = com.yunke.home.ui.goods.add.AddGoodsActivity.z(this.a);
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
            v1_2 = 0;
        }
        String v2_1;
        android.widget.TextView v1_4 = v1_2.tvSalesGuaranteeCount;
        if (p2 == null) {
            v2_1 = 0;
        } else {
            v2_1 = p2.length();
        }
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append(v2_1);
        v0_1.append("/100");
        v1_4.setText(v0_1.toString());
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

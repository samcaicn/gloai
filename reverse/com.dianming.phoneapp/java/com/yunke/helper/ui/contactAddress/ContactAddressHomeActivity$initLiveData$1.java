package com.yunke.helper.ui.contactAddress;
final class ContactAddressHomeActivity$initLiveData$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.contactAddress.ContactAddressHomeActivity a;

    ContactAddressHomeActivity$initLiveData$1(com.yunke.helper.ui.contactAddress.ContactAddressHomeActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(Integer p5)
    {
        String v0_2 = com.yunke.helper.ui.contactAddress.ContactAddressHomeActivity.J(this.a);
        com.yunke.helper.ui.databinding.ActivityContactAddressHomeBinding v1 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        v0_2.tvCount.setText(String.valueOf(p5));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p5, "it");
        if (p5.intValue() <= 0) {
            android.widget.TextView v5_3 = com.yunke.helper.ui.contactAddress.ContactAddressHomeActivity.J(this.a);
            if (v5_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_3 = 0;
            }
            v5_3.checkbox.setChecked(0);
            android.widget.TextView v5_6 = com.yunke.helper.ui.contactAddress.ContactAddressHomeActivity.J(this.a);
            if (v5_6 != null) {
                v1 = v5_6;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1.tvAllText.setText("全选");
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((Integer) p1));
        return kotlin.Unit.INSTANCE;
    }
}

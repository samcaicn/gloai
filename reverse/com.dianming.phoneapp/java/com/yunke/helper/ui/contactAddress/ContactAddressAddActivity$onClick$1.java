package com.yunke.helper.ui.contactAddress;
public final class ContactAddressAddActivity$onClick$1 implements com.yunke.helper.dialog.SelectorTimeDialog$OnDismissListener {
    final synthetic com.yunke.helper.ui.contactAddress.ContactAddressAddActivity a;

    ContactAddressAddActivity$onClick$1(com.yunke.helper.ui.contactAddress.ContactAddressAddActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "start");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "end");
        android.widget.TextView v0_7 = Integer.parseInt(p4);
        StringBuilder v1_2 = Integer.parseInt(p5);
        if (v0_7 < v1_2) {
            com.yunke.helper.ui.contactAddress.ContactAddressAddActivity.R(this.a, v0_7);
            com.yunke.helper.ui.contactAddress.ContactAddressAddActivity.P(this.a, v1_2);
            android.widget.TextView v0_3 = com.yunke.helper.ui.contactAddress.ContactAddressAddActivity.N(this.a);
            if (v0_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_3 = 0;
            }
            android.widget.TextView v0_6 = v0_3.tvSleep;
            StringBuilder v1_1 = new StringBuilder();
            v1_1.append("[");
            v1_1.append(p4);
            v1_1.append("-");
            v1_1.append(p5);
            v1_1.append("]");
            v0_6.setText(v1_1.toString());
            return;
        } else {
            com.yunke.helper.util.f.a("开始时间不能大于结束时间");
            return;
        }
    }
}

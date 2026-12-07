package com.yunke.helper.ui;
public final class AddNearPeopleActivity$onClick$1 implements com.yunke.helper.ui.SelectAddCountDialog$onSelectBtnClickListener {
    final synthetic com.yunke.helper.ui.AddNearPeopleActivity a;

    AddNearPeopleActivity$onClick$1(com.yunke.helper.ui.AddNearPeopleActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "text");
        int v0_4 = com.yunke.helper.ui.AddNearPeopleActivity.N(this.a);
        com.yunke.helper.ui.databinding.ActivityAddNearPeopleBinding v1 = 0;
        if (v0_4 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.editText.setText(p4);
        android.widget.TextView v4_2 = com.yunke.helper.ui.AddNearPeopleActivity.N(this.a);
        if (v4_2 != null) {
            v1 = v4_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1.editText.setSelected(1);
        return;
    }

    public void onSelectCancel()
    {
        return;
    }
}

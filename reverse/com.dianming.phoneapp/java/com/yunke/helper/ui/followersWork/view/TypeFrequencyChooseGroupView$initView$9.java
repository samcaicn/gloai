package com.yunke.helper.ui.followersWork.view;
public final class TypeFrequencyChooseGroupView$initView$9 implements android.text.TextWatcher {
    final synthetic com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView a;

    TypeFrequencyChooseGroupView$initView$9(com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p4)
    {
        android.widget.EditText v4_1;
        if (p4 == null) {
            v4_1 = 1;
        } else {
            android.widget.EditText v4_5 = p4.toString();
            if (v4_5 == null) {
            } else {
                android.widget.EditText v4_9 = kotlin.text.StringsKt.toIntOrNull(v4_5);
                if (v4_9 == null) {
                } else {
                    v4_1 = v4_9.intValue();
                }
            }
        }
        com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView.p(this.a, kotlin.ranges.RangesKt.coerceIn(v4_1, 1, 12));
        if (v4_1 != com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView.m(this.a)) {
            android.widget.EditText v4_3 = com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView.l(this.a);
            int v0_4 = 0;
            if (v4_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_3 = 0;
            }
            v4_3.etHourInput.setText(String.valueOf(com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView.m(this.a)));
            android.widget.EditText v4_7 = com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView.l(this.a);
            if (v4_7 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_7 = 0;
            }
            android.widget.EditText v4_8 = v4_7.etHourInput;
            com.yunke.helper.ui.databinding.ViewTypeFrequencyChooseGroupBinding v2_5 = com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView.l(this.a);
            if (v2_5 != null) {
                v0_4 = v2_5;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            int v0_7;
            int v0_6 = v0_4.etHourInput.getText();
            if (v0_6 == 0) {
                v0_7 = 0;
            } else {
                v0_7 = v0_6.length();
            }
            v4_8.setSelection(v0_7);
        }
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

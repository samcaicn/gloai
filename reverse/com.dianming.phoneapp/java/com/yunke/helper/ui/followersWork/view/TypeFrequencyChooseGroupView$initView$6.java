package com.yunke.helper.ui.followersWork.view;
public final class TypeFrequencyChooseGroupView$initView$6 implements android.text.TextWatcher {
    final synthetic com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView a;

    TypeFrequencyChooseGroupView$initView$6(com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p5)
    {
        android.widget.EditText v5_1;
        if (p5 == null) {
            v5_1 = com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView.n(this.a);
        } else {
            android.widget.EditText v5_2 = p5.toString();
            if (v5_2 == null) {
            } else {
                android.widget.EditText v5_10 = kotlin.text.StringsKt.toIntOrNull(v5_2);
                if (v5_10 == null) {
                } else {
                    v5_1 = v5_10.intValue();
                }
            }
        }
        int v0_0 = 0;
        android.text.Editable v2 = 0;
        if (v5_1 <= 30) {
            if (v5_1 != null) {
                com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView.q(this.a, v5_1);
                return;
            } else {
                com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView.q(this.a, 5);
                android.widget.EditText v5_5 = com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView.l(this.a);
                if (v5_5 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v5_5 = 0;
                }
                v5_5.etMinuteInput.setText("5");
                android.widget.EditText v5_8 = com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView.l(this.a);
                if (v5_8 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v5_8 = 0;
                }
                android.widget.EditText v5_9 = v5_8.etMinuteInput;
                android.text.Editable v1_4 = com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView.l(this.a);
                if (v1_4 != null) {
                    v2 = v1_4;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                android.text.Editable v1_6 = v2.etMinuteInput.getText();
                if (v1_6 != null) {
                    v0_0 = v1_6.length();
                }
                v5_9.setSelection(v0_0);
                return;
            }
        } else {
            com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView.q(this.a, 30);
            android.widget.EditText v5_13 = com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView.l(this.a);
            if (v5_13 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_13 = 0;
            }
            v5_13.etMinuteInput.setText("30");
            android.widget.EditText v5_16 = com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView.l(this.a);
            if (v5_16 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_16 = 0;
            }
            android.widget.EditText v5_18 = v5_16.etMinuteInput;
            android.text.Editable v1_9 = com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView.l(this.a);
            if (v1_9 != null) {
                v2 = v1_9;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            android.text.Editable v1_11 = v2.etMinuteInput.getText();
            if (v1_11 != null) {
                v0_0 = v1_11.length();
            }
            v5_18.setSelection(v0_0);
            return;
        }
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

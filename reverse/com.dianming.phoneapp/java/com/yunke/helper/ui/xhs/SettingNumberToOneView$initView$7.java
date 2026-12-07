package com.yunke.helper.ui.xhs;
public final class SettingNumberToOneView$initView$7 implements android.text.TextWatcher {
    final synthetic com.yunke.helper.ui.xhs.SettingNumberToOneView a;

    SettingNumberToOneView$initView$7(com.yunke.helper.ui.xhs.SettingNumberToOneView p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p4)
    {
        android.widget.EditText v4_1 = String.valueOf(p4);
        if (!android.text.TextUtils.isEmpty(v4_1)) {
            android.widget.EditText v4_14 = kotlin.text.StringsKt.toIntOrNull(v4_1);
            if (v4_14 != null) {
                int v1 = 0;
                if (v4_14.intValue() != 0) {
                    if (v4_14.intValue() > 3000) {
                        android.widget.EditText v4_4 = com.yunke.helper.ui.xhs.SettingNumberToOneView.i(this.a);
                        if (v4_4 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v4_4 = 0;
                        }
                        v4_4.et04.setText("3000");
                        android.widget.EditText v4_7 = com.yunke.helper.ui.xhs.SettingNumberToOneView.i(this.a);
                        if (v4_7 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v4_7 = 0;
                        }
                        android.widget.EditText v4_8 = v4_7.et04;
                        int v0_4 = com.yunke.helper.ui.xhs.SettingNumberToOneView.i(this.a);
                        if (v0_4 != 0) {
                            v1 = v0_4;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        v4_8.setSelection(v1.et04.getText().length());
                    }
                } else {
                    android.widget.EditText v4_10 = com.yunke.helper.ui.xhs.SettingNumberToOneView.i(this.a);
                    if (v4_10 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v4_10 = 0;
                    }
                    v4_10.et04.setText("1");
                    android.widget.EditText v4_13 = com.yunke.helper.ui.xhs.SettingNumberToOneView.i(this.a);
                    if (v4_13 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v4_13 = 0;
                    }
                    android.widget.EditText v4_15 = v4_13.et04;
                    int v0_10 = com.yunke.helper.ui.xhs.SettingNumberToOneView.i(this.a);
                    if (v0_10 != 0) {
                        v1 = v0_10;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    v4_15.setSelection(v1.et04.getText().length());
                    return;
                }
            }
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

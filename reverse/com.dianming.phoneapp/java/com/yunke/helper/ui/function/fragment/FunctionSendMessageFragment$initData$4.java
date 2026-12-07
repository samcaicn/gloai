package com.yunke.helper.ui.function.fragment;
public final class FunctionSendMessageFragment$initData$4 implements android.text.TextWatcher {
    final synthetic com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment a;

    FunctionSendMessageFragment$initData$4(com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "s");
        if (p8.toString().length() > 0) {
            String v0_4 = com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment.r(this.a);
            String v1_0 = 0;
            if (v0_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_4 = 0;
            }
            String v0_9;
            String v0_8 = kotlin.text.StringsKt.toIntOrNull(v0_4.editBatchCount.getText().toString());
            int v3_0 = 0;
            if (v0_8 == null) {
                v0_9 = 0;
            } else {
                v0_9 = v0_8.intValue();
            }
            String v5_1 = new StringBuilder();
            v5_1.append("--binding.editBatchCount.toString().toIntOrNull() ?: 0--");
            v5_1.append(v0_9);
            com.yunke.util.LogUtils.a.c(v5_1.toString());
            if (v0_9 > null) {
                android.widget.EditText v8_4;
                int v4_3 = (com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment.v(this.a) / v0_9);
                android.widget.EditText v8_3 = kotlin.text.StringsKt.toIntOrNull(p8.toString());
                if (v8_3 == null) {
                    v8_4 = 0;
                } else {
                    v8_4 = v8_3.intValue();
                }
                if (v8_4 > v4_3) {
                    android.widget.EditText v8_6 = com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment.r(this.a);
                    if (v8_6 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v8_6 = 0;
                    }
                    v8_6.editBatchCountCount.setText(String.valueOf(v4_3));
                    android.widget.EditText v8_9 = com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment.r(this.a);
                    if (v8_9 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v8_9 = 0;
                    }
                    android.widget.EditText v8_10 = v8_9.editBatchCountCount;
                    int v4_6 = com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment.r(this.a);
                    if (v4_6 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v4_6 = 0;
                    }
                    v8_10.setSelection(v4_6.editBatchCountCount.getText().length());
                }
            }
            android.widget.EditText v8_12 = com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment.r(this.a);
            if (v8_12 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v8_12 = 0;
            }
            android.widget.EditText v8_16 = kotlin.text.StringsKt.toIntOrNull(v8_12.editBatchCountCount.getText().toString());
            if (v8_16 != null) {
                v3_0 = v8_16.intValue();
            }
            int v3_1 = (v3_0 * v0_9);
            android.widget.EditText v8_18 = com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment.r(this.a);
            if (v8_18 != null) {
                v1_0 = v8_18;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            android.widget.EditText v8_1 = v1_0.tvBatchCountRight;
            String v0_2 = new StringBuilder();
            v0_2.append("次，目前共发送 ");
            v0_2.append(v3_1);
            v0_2.append(" 人");
            v8_1.setText(v0_2.toString());
        }
        return;
    }

    public void beforeTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "s");
        return;
    }

    public void onTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "s");
        return;
    }
}

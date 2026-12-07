package com.yunke.helper.ui.function.fragment;
public final class FunctionSendMessageFragment$initData$3 implements android.text.TextWatcher {
    final synthetic com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment a;

    FunctionSendMessageFragment$initData$3(com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "s");
        StringBuilder v1_14 = new StringBuilder();
        v1_14.append("---s---");
        v1_14.append(p6);
        com.yunke.util.LogUtils.a.c(v1_14.toString());
        if (p6.toString().length() > 0) {
            android.widget.TextView v6_1;
            android.widget.TextView v6_6 = kotlin.text.StringsKt.toIntOrNull(p6.toString());
            String v0_2 = 0;
            if (v6_6 == null) {
                v6_1 = 0;
            } else {
                v6_1 = v6_6.intValue();
            }
            String v2_0 = 0;
            if (v6_1 > 500) {
                android.widget.TextView v6_8 = com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment.r(this.a);
                if (v6_8 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v6_8 = 0;
                }
                v6_8.editBatchCount.setText(String.valueOf(500));
                android.widget.TextView v6_11 = com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment.r(this.a);
                if (v6_11 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v6_11 = 0;
                }
                android.widget.TextView v6_12 = v6_11.editBatchCount;
                int v4_2 = com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment.r(this.a);
                if (v4_2 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v4_2 = 0;
                }
                v6_12.setSelection(v4_2.editBatchCount.getText().length());
                v6_1 = 500;
            }
            StringBuilder v1_16 = com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment.r(this.a);
            if (v1_16 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_16 = 0;
            }
            StringBuilder v1_21;
            StringBuilder v1_20 = kotlin.text.StringsKt.toIntOrNull(v1_16.editBatchCountCount.getText().toString());
            if (v1_20 == null) {
                v1_21 = 0;
            } else {
                v1_21 = v1_20.intValue();
            }
            if (v1_21 > null) {
                int v4_8 = (com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment.v(this.a) / v1_21);
                if (v6_1 > v4_8) {
                    android.widget.TextView v6_14 = com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment.r(this.a);
                    if (v6_14 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v6_14 = 0;
                    }
                    v6_14.editBatchCount.setText(String.valueOf(v4_8));
                    android.widget.TextView v6_17 = com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment.r(this.a);
                    if (v6_17 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v6_17 = 0;
                    }
                    android.widget.TextView v6_18 = v6_17.editBatchCount;
                    StringBuilder v1_0 = com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment.r(this.a);
                    if (v1_0 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_0 = 0;
                    }
                    v6_18.setSelection(v1_0.editBatchCount.getText().length());
                    v6_1 = v4_8;
                }
            }
            StringBuilder v1_5 = com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment.r(this.a);
            if (v1_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_5 = 0;
            }
            StringBuilder v1_9 = kotlin.text.StringsKt.toIntOrNull(v1_5.editBatchCountCount.getText().toString());
            if (v1_9 != null) {
                v0_2 = v1_9.intValue();
            }
            String v0_3 = (v0_2 * v6_1);
            android.widget.TextView v6_3 = com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment.r(this.a);
            if (v6_3 != null) {
                v2_0 = v6_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            android.widget.TextView v6_4 = v2_0.tvBatchCountRight;
            StringBuilder v1_11 = new StringBuilder();
            v1_11.append("次，目前共发送 ");
            v1_11.append(v0_3);
            v1_11.append(" 人");
            v6_4.setText(v1_11.toString());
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

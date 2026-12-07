package com.yunke.helper.dialog;
public final class BreakUpLabelDialogFragment$onViewCreated$1 implements android.text.TextWatcher {
    final synthetic com.yunke.helper.dialog.BreakUpLabelDialogFragment a;

    BreakUpLabelDialogFragment$onViewCreated$1(com.yunke.helper.dialog.BreakUpLabelDialogFragment p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "s");
        com.yunke.helper.dialog.BreakUpLabelDialogFragment v8_2 = p8.toString();
        int v0_1 = (v8_2.length() - 1);
        int v3 = 0;
        String v4 = 0;
        while (v3 <= v0_1) {
            String v5_0;
            if (v4 != null) {
                v5_0 = v0_1;
            } else {
                v5_0 = v3;
            }
            String v5_3;
            if (kotlin.jvm.internal.Intrinsics.compare(v8_2.charAt(v5_0), 32) > 0) {
                v5_3 = 0;
            } else {
                v5_3 = 1;
            }
            if (v4 != null) {
                if (v5_3 == null) {
                    break;
                }
                v0_1--;
            } else {
                if (v5_3 != null) {
                    v3++;
                } else {
                    v4 = 1;
                }
            }
        }
        com.yunke.helper.dialog.BreakUpLabelDialogFragment v8_3 = v8_2.subSequence(v3, (v0_1 + 1)).toString();
        String v1_1 = new StringBuilder();
        v1_1.append("String trim:  ");
        v1_1.append(v8_3);
        com.yunke.util.LogUtils.a.c(v1_1.toString());
        if (v8_3.length() <= 0) {
            com.yunke.helper.dialog.BreakUpLabelDialogFragment.m(this.a);
            return;
        } else {
            com.yunke.helper.dialog.BreakUpLabelDialogFragment.n(this.a, v8_3);
            return;
        }
    }

    public void beforeTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "charSequence");
        return;
    }

    public void onTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "charSequence");
        return;
    }
}

package com.yunke.helper.dialog;
public final class GroupLabelDialog$onCreate$1 implements android.text.TextWatcher {
    final synthetic com.yunke.helper.dialog.GroupLabelDialog a;

    GroupLabelDialog$onCreate$1(com.yunke.helper.dialog.GroupLabelDialog p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p8)
    {
        com.yunke.helper.dialog.GroupLabelDialog v8_1 = String.valueOf(p8);
        int v0_0 = (v8_1.length() - 1);
        int v3 = 0;
        String v4 = 0;
        while (v3 <= v0_0) {
            String v5_0;
            if (v4 != null) {
                v5_0 = v0_0;
            } else {
                v5_0 = v3;
            }
            String v5_3;
            if (kotlin.jvm.internal.Intrinsics.compare(v8_1.charAt(v5_0), 32) > 0) {
                v5_3 = 0;
            } else {
                v5_3 = 1;
            }
            if (v4 != null) {
                if (v5_3 == null) {
                    break;
                }
                v0_0--;
            } else {
                if (v5_3 != null) {
                    v3++;
                } else {
                    v4 = 1;
                }
            }
        }
        com.yunke.helper.dialog.GroupLabelDialog v8_3 = v8_1.subSequence(v3, (v0_0 + 1)).toString();
        String v1_1 = new StringBuilder();
        v1_1.append("String trim:  ");
        v1_1.append(v8_3);
        com.yunke.util.LogUtils.a.c(v1_1.toString());
        if (android.text.TextUtils.isEmpty(v8_3)) {
            com.yunke.helper.dialog.GroupLabelDialog.W(this.a);
            return;
        } else {
            com.yunke.helper.dialog.GroupLabelDialog.X(this.a, v8_3);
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

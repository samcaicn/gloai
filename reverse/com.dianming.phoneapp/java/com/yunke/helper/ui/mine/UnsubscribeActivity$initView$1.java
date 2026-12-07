package com.yunke.helper.ui.mine;
public final class UnsubscribeActivity$initView$1 implements android.text.TextWatcher {
    final synthetic com.yunke.helper.ui.mine.UnsubscribeActivity a;

    UnsubscribeActivity$initView$1(com.yunke.helper.ui.mine.UnsubscribeActivity p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p9)
    {
        android.widget.Button v0_1 = com.yunke.helper.ui.mine.UnsubscribeActivity.K(this.a);
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        android.widget.Button v0_3 = v0_1.btn;
        int v9_4 = String.valueOf(p9);
        int v2 = 1;
        int v1_1 = (v9_4.length() - 1);
        int v4 = 0;
        int v5 = 0;
        while (v4 <= v1_1) {
            int v6_0;
            if (v5 != 0) {
                v6_0 = v1_1;
            } else {
                v6_0 = v4;
            }
            int v6_3;
            if (kotlin.jvm.internal.Intrinsics.compare(v9_4.charAt(v6_0), 32) > 0) {
                v6_3 = 0;
            } else {
                v6_3 = 1;
            }
            if (v5 != 0) {
                if (v6_3 == 0) {
                    break;
                }
                v1_1--;
            } else {
                if (v6_3 != 0) {
                    v4++;
                } else {
                    v5 = 1;
                }
            }
        }
        if (v9_4.subSequence(v4, (v1_1 + 1)).toString().length() <= 0) {
            v2 = 0;
        }
        v0_3.setEnabled(v2);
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

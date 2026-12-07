package com.yunke.helper.ui.probe;
public final class PlatformArticleSearchActivity$textWatcher$1 implements android.text.TextWatcher {
    final synthetic com.yunke.helper.ui.probe.PlatformArticleSearchActivity a;

    PlatformArticleSearchActivity$textWatcher$1(com.yunke.helper.ui.probe.PlatformArticleSearchActivity p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "s");
        String v0_1 = this.a;
        String v9_5 = p9.toString();
        int v1_0 = (v9_5.length() - 1);
        int v4 = 0;
        int v5 = 0;
        while (v4 <= v1_0) {
            String v6_0;
            if (v5 != 0) {
                v6_0 = v1_0;
            } else {
                v6_0 = v4;
            }
            String v6_3;
            if (kotlin.jvm.internal.Intrinsics.compare(v9_5.charAt(v6_0), 32) > 0) {
                v6_3 = 0;
            } else {
                v6_3 = 1;
            }
            if (v5 != 0) {
                if (v6_3 == null) {
                    break;
                }
                v1_0--;
            } else {
                if (v6_3 != null) {
                    v4++;
                } else {
                    v5 = 1;
                }
            }
        }
        com.yunke.helper.ui.probe.PlatformArticleSearchActivity.O(v0_1, new kotlin.text.Regex(" ").replace(v9_5.subSequence(v4, (v1_0 + 1)).toString(), ""));
        if (!android.text.TextUtils.isEmpty(com.yunke.helper.ui.probe.PlatformArticleSearchActivity.L(this.a))) {
            com.yunke.helper.ui.probe.PlatformArticleSearchActivity.N(this.a).b(com.yunke.helper.ui.probe.PlatformArticleSearchActivity.L(this.a), 1);
            return;
        } else {
            String v9_11 = com.yunke.helper.ui.probe.PlatformArticleSearchActivity.M(this.a);
            if (v9_11 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v9_11 = 0;
            }
            v9_11.setNewInstance(0);
            return;
        }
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

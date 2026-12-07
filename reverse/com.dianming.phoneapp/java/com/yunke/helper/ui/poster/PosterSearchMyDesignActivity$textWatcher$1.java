package com.yunke.helper.ui.poster;
public final class PosterSearchMyDesignActivity$textWatcher$1 implements android.text.TextWatcher {
    final synthetic com.yunke.helper.ui.poster.PosterSearchMyDesignActivity a;

    PosterSearchMyDesignActivity$textWatcher$1(com.yunke.helper.ui.poster.PosterSearchMyDesignActivity p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "s");
        com.yunke.helper.ui.poster.PosterSearchMyDesignActivity v0_1 = this.a;
        com.yunke.helper.widget.EmptyOperationView v9_5 = p9.toString();
        int v1_0 = (v9_5.length() - 1);
        int v4_0 = 0;
        String v5 = 0;
        while (v4_0 <= v1_0) {
            int v6_0;
            if (v5 != null) {
                v6_0 = v1_0;
            } else {
                v6_0 = v4_0;
            }
            int v6_3;
            if (kotlin.jvm.internal.Intrinsics.compare(v9_5.charAt(v6_0), 32) > 0) {
                v6_3 = 0;
            } else {
                v6_3 = 1;
            }
            if (v5 != null) {
                if (v6_3 == 0) {
                    break;
                }
                v1_0--;
            } else {
                if (v6_3 != 0) {
                    v4_0++;
                } else {
                    v5 = 1;
                }
            }
        }
        com.yunke.helper.ui.poster.PosterSearchMyDesignActivity.S(v0_1, new kotlin.text.Regex(" ").replace(v9_5.subSequence(v4_0, (v1_0 + 1)).toString(), ""));
        int v1_4 = 0;
        if (!android.text.TextUtils.isEmpty(com.yunke.helper.ui.poster.PosterSearchMyDesignActivity.P(this.a))) {
            com.yunke.helper.ui.poster.PosterSearchMyDesignActivity.R(this.a, 1);
            com.yunke.helper.widget.EmptyOperationView v9_10 = com.yunke.helper.ui.poster.PosterSearchMyDesignActivity.M(this.a);
            if (v9_10 != null) {
                v1_4 = v9_10;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v1_4.getLoadMoreModule().setEnableLoadMore(0);
            com.yunke.helper.ui.poster.PosterSearchMyDesignActivity.Q(this.a);
            return;
        } else {
            com.yunke.helper.widget.EmptyOperationView v9_14 = com.yunke.helper.ui.poster.PosterSearchMyDesignActivity.M(this.a);
            if (v9_14 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v9_14 = 0;
            }
            v9_14.setNewInstance(0);
            com.yunke.helper.widget.EmptyOperationView v9_16 = com.yunke.helper.ui.poster.PosterSearchMyDesignActivity.M(this.a);
            if (v9_16 != null) {
                v1_4 = v9_16;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v1_4.setEmptyView(new com.yunke.helper.widget.EmptyOperationView(this.a, "请输入海报名称"));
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

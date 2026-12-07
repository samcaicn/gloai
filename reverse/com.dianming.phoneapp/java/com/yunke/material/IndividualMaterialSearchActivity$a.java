package com.yunke.material;
final class IndividualMaterialSearchActivity$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.material.IndividualMaterialSearchActivity a;

    IndividualMaterialSearchActivity$a(com.yunke.material.IndividualMaterialSearchActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(Integer p6)
    {
        int v0 = 0;
        if ((p6 == null) || (p6.intValue() != 0)) {
            String v3_3 = com.yunke.material.IndividualMaterialSearchActivity.M(this.a);
            if (v3_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_3 = 0;
            }
            v3_3.tvText.setVisibility(8);
            String v3_7 = com.yunke.material.IndividualMaterialSearchActivity.M(this.a);
            if (v3_7 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_7 = 0;
            }
            String v3_10;
            android.widget.EditText v6_12;
            v3_7.clType.setVisibility(8);
            if ((p6 == null) || (p6.intValue() != 1)) {
                if ((p6 == null) || (p6.intValue() != 4)) {
                    if ((p6 == null) || (p6.intValue() != 5)) {
                        v3_10 = "";
                        v6_12 = 0;
                    } else {
                        v6_12 = com.yunke.material.R$drawable.icon_hint_file;
                        v3_10 = "搜索文件";
                    }
                } else {
                    v6_12 = com.yunke.material.R$drawable.icon_hint_link;
                    v3_10 = "搜索链接";
                }
            } else {
                v6_12 = com.yunke.material.R$drawable.icon_hint_text;
                v3_10 = "搜索文本";
            }
            android.widget.EditText v4_4 = com.yunke.material.IndividualMaterialSearchActivity.M(this.a);
            if (v4_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_4 = 0;
            }
            v4_4.etSearch.setCompoundDrawablesWithIntrinsicBounds(v6_12, 0, 0, 0);
            android.widget.EditText v6_16 = com.yunke.material.IndividualMaterialSearchActivity.M(this.a);
            if (v6_16 != null) {
                v0 = v6_16;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v0.etSearch.setHint(v3_10);
            return;
        } else {
            android.widget.EditText v6_1 = com.yunke.material.IndividualMaterialSearchActivity.M(this.a);
            if (v6_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v6_1 = 0;
            }
            v6_1.etSearch.setCompoundDrawablesWithIntrinsicBounds(com.yunke.material.R$drawable.search_gray, 0, 0, 0);
            android.widget.EditText v6_4 = com.yunke.material.IndividualMaterialSearchActivity.M(this.a);
            if (v6_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v6_4 = 0;
            }
            v6_4.etSearch.setHint("搜索");
            android.widget.EditText v6_7 = com.yunke.material.IndividualMaterialSearchActivity.M(this.a);
            if (v6_7 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v6_7 = 0;
            }
            v6_7.tvText.setVisibility(0);
            android.widget.EditText v6_10 = com.yunke.material.IndividualMaterialSearchActivity.M(this.a);
            if (v6_10 != null) {
                v0 = v6_10;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v0.clType.setVisibility(0);
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((Integer) p1));
        return kotlin.Unit.INSTANCE;
    }
}

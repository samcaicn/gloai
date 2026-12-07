package com.yunke.home.ui.goods.add;
public final class AddGoodsActivity$g implements android.text.InputFilter {

    public AddGoodsActivity$g()
    {
        return;
    }

    public CharSequence filter(CharSequence p7, int p8, int p9, android.text.Spanned p10, int p11, int p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "source");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "dest");
        String v6_8 = p10.subSequence(0, p11).toString();
        int v7_1 = p7.subSequence(p8, p9);
        int v8_3 = p10.subSequence(p12, p10.length()).toString();
        StringBuilder v9_2 = new StringBuilder();
        v9_2.append(v6_8);
        v9_2.append(v7_1);
        v9_2.append(v8_3);
        String v0 = v9_2.toString();
        if (v0.length() != 0) {
            String v6_3 = kotlin.text.StringsKt__StringsKt.T(v0, 46, 0, 0, 6, 0);
            if ((v6_3 < null) || (((v0.length() - v6_3) - 1) <= 2)) {
                return 0;
            } else {
                return "";
            }
        } else {
            return 0;
        }
    }
}

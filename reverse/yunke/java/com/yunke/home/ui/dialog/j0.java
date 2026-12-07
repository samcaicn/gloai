package com.yunke.home.ui.dialog;
public final class j0 {
    public static final com.yunke.home.ui.dialog.j0 a;

    static j0()
    {
        com.yunke.home.ui.dialog.j0.a = new com.yunke.home.ui.dialog.j0();
        return;
    }

    private j0()
    {
        return;
    }

    public final String a(String p3, String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "companyCode");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "imei");
        String v2_4 = new StringBuilder;
        v2_4();
        v2_4.append("用户ID：");
        if (kotlin.text.StringsKt__StringsKt.W(p3)) {
            p3 = "-";
        }
        v2_4.append(p3);
        v2_4.append(10);
        v2_4.append("企业串码：");
        if (kotlin.text.StringsKt__StringsKt.W(p4)) {
            p4 = "-";
        }
        v2_4.append(p4);
        v2_4.append(10);
        v2_4.append("IMEI：");
        if (kotlin.text.StringsKt__StringsKt.W(p5)) {
            p5 = "-";
        }
        v2_4.append(p5);
        String v2_2 = v2_4.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "toString(...)");
        return v2_2;
    }
}

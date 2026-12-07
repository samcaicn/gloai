package com.yunke.home.ui.timbre;
public final class b0 {
    public static final com.yunke.home.ui.timbre.b0 a;

    static b0()
    {
        com.yunke.home.ui.timbre.b0.a = new com.yunke.home.ui.timbre.b0();
        return;
    }

    private b0()
    {
        return;
    }

    public final void a(android.widget.TextView p1, String p2)
    {
        if ((p2 != null) && (!kotlin.text.StringsKt__StringsKt.W(p2))) {
            p1.setVisibility(0);
            p1.setText(p2);
            return;
        } else {
            p1.setVisibility(8);
            p1.setText("");
            return;
        }
    }

    public final void b(com.yunke.home.databinding.ItemTimbreBinding p3, com.yunke.api.home.model.SpeakInfo p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "binding");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "item");
        String v0_4 = p3.tvType;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "tvType");
        this.a(v0_4, this.e(p4));
        String v0_1 = p3.tvGender;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "tvGender");
        this.a(v0_1, this.d(p4));
        android.widget.TextView v3_1 = p3.tvContent;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "tvContent");
        this.a(v3_1, this.c(p4));
        return;
    }

    public final String c(com.yunke.api.home.model.SpeakInfo p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "item");
        String v1_1 = p2.getSubtitle();
        if ((v1_1 == null) || (kotlin.text.StringsKt__StringsKt.W(v1_1))) {
            return 0;
        } else {
            return v1_1;
        }
    }

    public final String d(com.yunke.api.home.model.SpeakInfo p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "item");
        String v10_2 = p11.getVoiceGender();
        if ((v10_2 == null) || (kotlin.text.StringsKt__StringsKt.W(v10_2))) {
            v10_2 = 0;
        }
        java.util.List v1_0 = p11.getVoiceAge();
        if ((v1_0 == null) || (kotlin.text.StringsKt__StringsKt.W(v1_0))) {
            v1_0 = 0;
        }
        boolean v11_1 = p11.getVoiceCategory();
        if ((!v11_1) || (kotlin.text.StringsKt__StringsKt.W(v11_1))) {
            v11_1 = 0;
        }
        String v10_3 = kotlin.collections.CollectionsKt___CollectionsKt.k0(kotlin.collections.o.n(new String[] {v10_2, v1_0, v11_1})), " ", 0, 0, 0, 0, 0, 62, 0);
        if (!kotlin.text.StringsKt__StringsKt.W(v10_3)) {
            return v10_3;
        } else {
            return 0;
        }
    }

    public final String e(com.yunke.api.home.model.SpeakInfo p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "item");
        String v1_1 = p2.getVoiceLanguages();
        if ((v1_1 == null) || (kotlin.text.StringsKt__StringsKt.W(v1_1))) {
            return 0;
        } else {
            return v1_1;
        }
    }

    public final void f(com.yunke.home.databinding.ItemTimbreBinding p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "binding");
        p2.tvType.setVisibility(8);
        p2.tvGender.setVisibility(8);
        return;
    }
}

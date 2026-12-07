package com.yunke.rpa.business.scripts.facebook;
public abstract class d {
    public static com.yunke.rpa.business.interaction.dataengine.h0 a;
    public static String b;

    public static void a(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "nickname");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "content");
        com.yunke.rpa.business.interaction.dataengine.h0 v0_5 = new StringBuilder();
        v0_5.append(p2);
        v0_5.append(":");
        v0_5.append(p3);
        com.yunke.rpa.business.interaction.dataengine.h0 v0_1 = v0_5.toString();
        if (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.rpa.business.scripts.facebook.d.b, v0_1)) {
            com.yunke.rpa.business.scripts.facebook.d.b = v0_1;
            com.yunke.rpa.business.interaction.dataengine.h0 v0_2 = com.yunke.rpa.business.scripts.facebook.d.a;
            if (v0_2 != null) {
                v0_2.c(p2, p3);
            }
        }
        return;
    }
}

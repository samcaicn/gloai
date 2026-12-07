package com.yunke.home.ui.digitalperson;
public final class ShowDigitalPersonActivity$Companion {

    private ShowDigitalPersonActivity$Companion()
    {
        return;
    }

    public synthetic ShowDigitalPersonActivity$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static synthetic void to$default(com.yunke.home.ui.digitalperson.ShowDigitalPersonActivity$Companion p0, android.content.Context p1, Integer p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.to(p1, p2);
        return;
    }

    public final void to(android.content.Context p2, Integer p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        android.content.Intent v1_1 = new android.content.Intent;
        v1_1();
        v1_1.setClass(p2, com.yunke.home.ui.digitalperson.ShowDigitalPersonActivity);
        if (p3 != 0) {
            v1_1.putExtra("script_id", p3.intValue());
        }
        p2.startActivity(v1_1);
        return;
    }
}

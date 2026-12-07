package com.yunke.home.ui.digitalperson;
public final class DigitalPersonFragment$Companion {

    private DigitalPersonFragment$Companion()
    {
        return;
    }

    public synthetic DigitalPersonFragment$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static synthetic com.yunke.home.ui.digitalperson.DigitalPersonFragment newInstance$default(com.yunke.home.ui.digitalperson.DigitalPersonFragment$Companion p0, Integer p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        return p0.newInstance(p1);
    }

    public final com.yunke.home.ui.digitalperson.DigitalPersonFragment newInstance(Integer p3)
    {
        this = new com.yunke.home.ui.digitalperson.DigitalPersonFragment;
        this();
        android.os.Bundle v0_1 = new android.os.Bundle();
        if (p3 != 0) {
            v0_1.putInt("script_id", p3.intValue());
        }
        this.setArguments(v0_1);
        return this;
    }
}

package com.yunke.rpa.util;
final class ByAuto$isMoto$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.rpa.util.ByAuto$isMoto$2 INSTANCE;

    static ByAuto$isMoto$2()
    {
        com.yunke.rpa.util.ByAuto$isMoto$2.INSTANCE = new com.yunke.rpa.util.ByAuto$isMoto$2();
        return;
    }

    public ByAuto$isMoto$2()
    {
        super(0);
        return;
    }

    public final Boolean invoke()
    {
        Boolean v2_0 = android.os.Build.MANUFACTURER;
        int v1 = 1;
        if ((!kotlin.text.t.u("motorola", v2_0, 1)) && (!kotlin.text.t.u("lenovo", v2_0, 1))) {
            v1 = 0;
        }
        return Boolean.valueOf(v1);
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}

package com.yunke.helper.ui.web;
public final class LanTuWebActivity$AndroidInterface {
    public static final int b = 8;
    private final com.yunke.helper.ui.web.LanTuWebActivity a;

    static LanTuWebActivity$AndroidInterface()
    {
        return;
    }

    public LanTuWebActivity$AndroidInterface(com.yunke.helper.ui.web.LanTuWebActivity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "activity");
        this.a = p2;
        return;
    }

    public final com.yunke.helper.ui.web.LanTuWebActivity a()
    {
        return this.a;
    }

    public final void finishPage()
    {
        this.a.finish();
        return;
    }
}

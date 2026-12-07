package com.yunke.helper.ui.web;
public final class WindowWebActivity$AndroidInterface {
    public static final int b = 8;
    private final com.yunke.helper.ui.web.WindowWebActivity a;

    static WindowWebActivity$AndroidInterface()
    {
        return;
    }

    public WindowWebActivity$AndroidInterface(com.yunke.helper.ui.web.WindowWebActivity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "activity");
        this.a = p2;
        return;
    }

    public final com.yunke.helper.ui.web.WindowWebActivity a()
    {
        return this.a;
    }

    public final void finishPage()
    {
        this.a.finish();
        return;
    }
}

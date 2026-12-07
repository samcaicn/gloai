package com.yunke.rpa.filter;
public final class IntFilter$a implements com.yunke.rpa.filter.IntFilter$c {

    public IntFilter$a()
    {
        return;
    }

    public int a(com.yunke.rpa.model.UiObject p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "object");
        return p1.depth();
    }

    public String toString()
    {
        return "depth";
    }
}

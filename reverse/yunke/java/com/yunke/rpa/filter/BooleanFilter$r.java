package com.yunke.rpa.filter;
public final class BooleanFilter$r implements com.yunke.rpa.filter.BooleanFilter$a {

    public BooleanFilter$r()
    {
        return;
    }

    public boolean a(com.yunke.rpa.model.UiObject p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "node");
        return p1.isVisibleToUser();
    }

    public String toString()
    {
        return "visibleToUser";
    }
}

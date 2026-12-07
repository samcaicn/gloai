package com.yunke.rpa.filter;
public final class BooleanFilter$f implements com.yunke.rpa.filter.BooleanFilter$a {

    public BooleanFilter$f()
    {
        return;
    }

    public boolean a(com.yunke.rpa.model.UiObject p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "node");
        return p1.isContentInvalid();
    }

    public String toString()
    {
        return "contentInvalid";
    }
}

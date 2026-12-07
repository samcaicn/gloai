package com.yunke.rpa.filter;
public final class BooleanFilter$h implements com.yunke.rpa.filter.BooleanFilter$a {

    public BooleanFilter$h()
    {
        return;
    }

    public boolean a(com.yunke.rpa.model.UiObject p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "node");
        return p1.isDismissable();
    }

    public String toString()
    {
        return "dismissable";
    }
}

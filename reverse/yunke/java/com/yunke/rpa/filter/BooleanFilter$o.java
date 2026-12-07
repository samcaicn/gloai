package com.yunke.rpa.filter;
public final class BooleanFilter$o implements com.yunke.rpa.filter.BooleanFilter$a {

    public BooleanFilter$o()
    {
        return;
    }

    public boolean a(com.yunke.rpa.model.UiObject p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "node");
        return p1.isPassword();
    }

    public String toString()
    {
        return "password";
    }
}

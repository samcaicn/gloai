package com.yunke.rpa.uni.filter;
public final class BooleanFilter$Companion$CLICKABLE$1 implements com.yunke.rpa.uni.filter.BooleanFilter$BooleanSupplier {

    BooleanFilter$Companion$CLICKABLE$1()
    {
        return;
    }

    public boolean a(com.yunke.rpa.uni.UiObject p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "node");
        return p2.isClickable();
    }

    public String toString()
    {
        return "clickable";
    }
}

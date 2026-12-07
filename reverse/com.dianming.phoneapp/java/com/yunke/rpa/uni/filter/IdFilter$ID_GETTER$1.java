package com.yunke.rpa.uni.filter;
public final class IdFilter$ID_GETTER$1 implements com.yunke.rpa.uni.filter.KeyGetter {

    IdFilter$ID_GETTER$1()
    {
        return;
    }

    public String a(com.yunke.rpa.uni.UiObject p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "nodeInfo");
        return p2.getViewIdResourceName();
    }

    public String toString()
    {
        return "id";
    }
}

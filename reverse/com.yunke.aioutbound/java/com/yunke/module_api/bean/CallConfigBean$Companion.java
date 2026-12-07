package com.yunke.module_api.bean;
public final class CallConfigBean$Companion {

    private CallConfigBean$Companion()
    {
        return;
    }

    public synthetic CallConfigBean$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final String defaultLanguage()
    {
        if ((!kotlin.jvm.internal.Intrinsics.areEqual("official", "oem_hanyun")) && (!kotlin.jvm.internal.Intrinsics.areEqual("", "jeyjue"))) {
            String v1_1 = 0;
        } else {
            v1_1 = 1;
        }
        if (v1_1 == null) {
            return "zh-CN";
        } else {
            return "en-US";
        }
    }
}

package com.yunke.helper.ui.materialHome.aiNumericalEmployees;
public final class AiNumberReplyPlatformSettingActivity$Companion {

    private AiNumberReplyPlatformSettingActivity$Companion()
    {
        return;
    }

    public synthetic AiNumberReplyPlatformSettingActivity$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final String a(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "type");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p3, "wechat")) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p3, "qw")) {
                if (p3.length() != 0) {
                    return p3;
                } else {
                    return "1";
                }
            } else {
                return "2";
            }
        } else {
            return "1";
        }
    }
}

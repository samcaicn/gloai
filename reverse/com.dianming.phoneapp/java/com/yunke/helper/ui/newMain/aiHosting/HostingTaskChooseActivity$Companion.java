package com.yunke.helper.ui.newMain.aiHosting;
public final class HostingTaskChooseActivity$Companion {

    private HostingTaskChooseActivity$Companion()
    {
        return;
    }

    public synthetic HostingTaskChooseActivity$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final android.content.Intent a(android.content.Context p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "chosenJson");
        android.content.Intent v0_3 = new android.content.Intent(p3, com.yunke.helper.ui.newMain.aiHosting.HostingTaskChooseActivity);
        if (!kotlin.text.StringsKt.isBlank(p4)) {
            v0_3.putExtra("data", p4);
        }
        return v0_3;
    }

    public final Class b(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "taskType");
        String v0_4 = p2.hashCode();
        switch (v0_4) {
            case 48626:
                if (p2.equals("101")) {
                    return com.yunke.helper.ui.materialHome.aiWork.AutomaticFriendVerificationTwoActivity;
                } else {
                }
            case 48627:
                if (p2.equals("102")) {
                    return com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity;
                } else {
                }
            case 48628:
                if (p2.equals("103")) {
                    return com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileSettingActivity;
                } else {
                }
            default:
                switch (v0_4) {
                    case 48879:
                        if (p2.equals("186")) {
                            return com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity;
                        } else {
                        }
                    case 48880:
                        if (p2.equals("187")) {
                            return com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity;
                        } else {
                        }
                    case 48881:
                        if (p2.equals("188")) {
                            return com.yunke.helper.ui.materialHome.aiWork.AiXHSVideoCommentSettingActivity;
                        } else {
                        }
                    default:
                }
        }
        return 0;
    }
}

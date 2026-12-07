package com.yunke.helper;
public final class StartActivityUtil {
    public static final int a;

    static StartActivityUtil()
    {
        return;
    }

    public StartActivityUtil()
    {
        return;
    }

    public final void a(android.app.Activity p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "activity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "name");
        switch (p4.hashCode()) {
            case -223762855:
                if ((!p4.equals("未读消息清理")) || (!com.yunke.helper.task.m4.R2(p3))) {
                } else {
                    p3.finish();
                }
                break;
            case 2594820:
                if (p4.equals("发图文到好友")) {
                    p3.startActivity(new android.content.Intent(p3, com.yunke.helper.ui.SeniorMassSendFriendSettingActivity));
                    p3.finish();
                    return;
                } else {
                }
            case 2908598:
                if (p4.equals("发图文到群组")) {
                    p3.startActivity(new android.content.Intent(p3, com.yunke.helper.ui.MassSendGroupSettingActivity));
                    p3.finish();
                    return;
                } else {
                }
            case 31626851:
                if (p4.equals("素材库")) {
                    p3.startActivity(new android.content.Intent(p3, com.yunke.material.IndividualMaterial2Activity));
                    p3.finish();
                    return;
                } else {
                }
            case 222610887:
                if (p4.equals("转发视频号")) {
                    p3.startActivity(new android.content.Intent(p3, com.yunke.helper.ui.ChattingCardSendFriendActivity));
                    p3.finish();
                    return;
                } else {
                }
            case 807780708:
                if (p4.equals("更多功能")) {
                    p3.startActivity(new android.content.Intent(p3, com.yunke.helper.ui.home.HomeFunctionActivity));
                    p3.finish();
                    return;
                } else {
                }
            case 994237455:
                if (p4.equals("群内好友")) {
                    android.content.Intent v4_13 = new android.content.Intent(p3, com.yunke.helper.ui.GroupAddFriendSettingActivity);
                    v4_13.putExtra("type", 1);
                    p3.startActivity(v4_13);
                    p3.finish();
                    return;
                } else {
                }
            case 994752047:
                if (p4.equals("群发助手")) {
                    p3.startActivity(new android.content.Intent(p3, com.yunke.helper.ui.MassSendFriendSettingActivity));
                    p3.finish();
                    return;
                } else {
                }
            case 1105685003:
                if (p4.equals("语音转发")) {
                    p3.startActivity(new android.content.Intent(p3, com.yunke.helper.ui.VoiceGroupActivity));
                    p3.finish();
                    return;
                } else {
                }
            case 1841047788:
                if (p4.equals("群发9个好友")) {
                    p3.startActivity(new android.content.Intent(p3, com.yunke.helper.ui.ChattingGroupSendFriendActivity));
                    p3.finish();
                    return;
                } else {
                }
            default:
        }
        return;
    }
}

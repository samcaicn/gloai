package com.yunke.helper.ui.newMain.aiHosting.model;
public final class MsgReplyFormState$Companion {

    private MsgReplyFormState$Companion()
    {
        return;
    }

    public synthetic MsgReplyFormState$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState a(String p19, com.yunke.repository.model.MsgReplyConfigsEntity p20, boolean p21)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "platformType");
        if (p20 == null) {
            return new com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState(p19, p21, 1, 0, 0, 1, 0, 0, 1, 0, 0, 0, 0, 1, 0, 1000);
        } else {
            int v0_8;
            com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState v1_2 = kotlin.text.StringsKt.split$default(p20.getMsgType(), new String[] {","}), 0, 0, 6, 0);
            boolean v3_4 = kotlin.text.StringsKt.split$default(p20.getGroupSetting(), new String[] {","}), 0, 0, 6, 0);
            int v0_5 = kotlin.text.StringsKt.split$default(p20.getReceiveContentType(), new String[] {","}), 0, 0, 6, 0);
            int v4_4 = v1_2.contains("1");
            int v8_3 = v1_2.contains("2");
            int v6_2 = v3_4.contains("1");
            int v7_4 = v3_4.contains("2");
            int v10_2 = v8_3;
            int v8_4 = v3_4.contains("3");
            boolean v3_5 = v3_4.contains("4");
            int v5_4 = v0_5.contains("1");
            int v11_2 = v0_5.contains("3");
            int v12_1 = v0_5.contains("34");
            int v13_1 = v0_5.contains("43");
            int v14_1 = v0_5.contains("49");
            int v0_7 = kotlin.text.StringsKt.toIntOrNull(p20.getGroupMsgSplitMode());
            if (v0_7 == 0) {
                v0_8 = 1;
            } else {
                v0_8 = v0_7.intValue();
            }
            int v0_11;
            int v15_1 = v0_8;
            int v0_10 = kotlin.text.StringsKt.toIntOrNull(p20.getContextLines());
            if (v0_10 == 0) {
                v0_11 = 0;
            } else {
                v0_11 = v0_10.intValue();
            }
            int v0_3;
            int v16_0 = v0_11;
            int v0_2 = kotlin.text.StringsKt.toIntOrNull(p20.getSendInterval());
            if (v0_2 == 0) {
                v0_3 = 1000;
            } else {
                v0_3 = v0_2.intValue();
            }
            return new com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState(p19, p21, v4_4, v10_2, v6_2, v7_4, v8_4, v3_5, v5_4, v11_2, v12_1, v13_1, v14_1, v15_1, v16_0, v0_3);
        }
    }

    public final String b(String p3)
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

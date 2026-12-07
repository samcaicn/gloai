package com.yunke.helper.ui.materialHome.viewModel;
public final class HomeMsgViewModel$MsgItemUiModel$Companion {

    private HomeMsgViewModel$MsgItemUiModel$Companion()
    {
        return;
    }

    public synthetic HomeMsgViewModel$MsgItemUiModel$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    private final String a(com.yunke.common.net.entity.TaskSystemMsgEntity p10)
    {
        if (p10.getType() != 1) {
            String v10_3 = p10.getContent();
            if (v10_3 != null) {
                return v10_3;
            } else {
                return "";
            }
        } else {
            int v1_0;
            String v3 = p10.getContent();
            if (v3 == null) {
                v1_0 = -1;
            } else {
                v1_0 = kotlin.text.StringsKt.lastIndexOf$default(v3, "，", 0, 0, 6, 0);
            }
            String v10_1 = p10.getContent();
            if (v1_0 <= -1) {
                if (v10_1 != null) {
                    return v10_1;
                } else {
                    return "";
                }
            } else {
                kotlin.jvm.internal.Intrinsics.checkNotNull(v10_1);
                String v10_2 = v10_1.substring(0, v1_0);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_2, "this as java.lang.String…ing(startIndex, endIndex)");
                return v10_2;
            }
        }
    }

    public final com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$MsgItemUiModel b(com.yunke.common.net.entity.TaskSystemMsgEntity p12)
    {
        int v0_4;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "e");
        int v0_1 = p12.getCreateTime();
        if (v0_1 != 0) {
            v0_4 = v0_1.longValue();
        } else {
            v0_4 = 0;
        }
        String v5_0;
        String v3 = p12.getId();
        if (v3 != null) {
            v5_0 = "";
        } else {
            v3 = "";
            v5_0 = "";
        }
        int v4_1 = p12.getType();
        String v6_0 = p12.getTaskKey();
        if (v6_0 == null) {
            v6_0 = v5_0;
        }
        String v7_0 = p12.getTaskType();
        if (v7_0 == null) {
            v7_0 = v5_0;
        }
        String v8_0 = p12.getTitle();
        if (v8_0 != null) {
            v5_0 = v8_0;
        }
        int v12_2;
        String v8_1 = this.a(p12);
        String v9 = com.yunke.common.utils.e.L(v0_4);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9, "timestrap3Day(createTime)");
        if (p12.getIsRead() != 2) {
            v12_2 = 0;
        } else {
            v12_2 = 1;
        }
        return new com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$MsgItemUiModel(v3, v4_1, v6_0, v7_0, v5_0, v8_1, v9, v12_2);
    }
}

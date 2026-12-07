package com.yunke.helper.ui.newMain.model;
public final class HomeCommonFunctionModelsKt {
    private static final java.util.List COMMON_FUNCTION_POOL;

    static HomeCommonFunctionModelsKt()
    {
        java.util.List v0_3 = new com.yunke.helper.ui.newMain.model.CommonFunctionItem("发送图文", 2131231471, 6, com.yunke.helper.ui.SeniorMassSendFriendSettingActivity, 0, 16, 0);
        new com.yunke.helper.ui.newMain.model.CommonFunctionItem("加好友", 2131232419, 16, com.yunke.helper.ui.ContactAddFriendSettingActivity, 0, 16, 0);
        new com.yunke.helper.ui.newMain.model.CommonFunctionItem("素材库", 2131231972, 191, com.yunke.helper.ui.newMain.material.MaterialLibraryActivity, 1);
        new com.yunke.helper.ui.newMain.model.CommonFunctionItem("点赞评论", 2131231470, 142, com.yunke.helper.ui.LikeCommentsActivity, 0, 16, 0);
        new com.yunke.helper.ui.newMain.model.CommonFunctionItem("自动打招呼", 2131232266, 30, com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity, 0, 16, 0);
        new com.yunke.helper.ui.newMain.model.CommonFunctionItem("转发视频号", 2131231476, 148, com.yunke.helper.ui.ChattingCardSendFriendActivity, 0, 16, 0);
        new com.yunke.helper.ui.newMain.model.CommonFunctionItem("转发图片", 2131231477, 42, com.yunke.helper.ui.PhotoSendFriendActivity, 0, 16, 0);
        new com.yunke.helper.ui.newMain.model.CommonFunctionItem("清理未读", 2131231474, 21, com.yunke.helper.ui.CleanUnreadMessageActivity, 0, 16, 0);
        new com.yunke.helper.ui.newMain.model.CommonFunctionItem("小程序到好友", 2131231472, 53, com.yunke.helper.ui.GroupMiniProgramActivity, 0, 16, 0);
        new com.yunke.helper.ui.newMain.model.CommonFunctionItem("群发助手", 2131231473, 4, com.yunke.helper.ui.MassSendFriendSettingActivity, 0, 16, 0);
        new com.yunke.helper.ui.newMain.model.CommonFunctionItem("发图文到群", 2131232412, 5, com.yunke.helper.ui.MassSendGroupSettingActivity, 0, 16, 0);
        new com.yunke.helper.ui.newMain.model.CommonFunctionItem("转发9个好友", 2131232404, 136, com.yunke.helper.ui.ChattingGroupSendFriendActivity, 0, 16, 0);
        new com.yunke.helper.ui.newMain.model.CommonFunctionItem("转发9个群组", 2131232405, 138, com.yunke.helper.ui.ChattingGroupSendGroupActivity, 0, 16, 0);
        new com.yunke.helper.ui.newMain.model.CommonFunctionItem("发名片到好友", 2131232363, 9, com.yunke.helper.ui.CardMassSendFriendSettingActivity, 0, 16, 0);
        com.yunke.helper.ui.newMain.model.HomeCommonFunctionModelsKt.COMMON_FUNCTION_POOL = kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.model.CommonFunctionItem[] {v0_3, new com.yunke.helper.ui.newMain.model.CommonFunctionItem("发名片到群组", 2131232410, 62, com.yunke.helper.ui.CardMassSendGroupSettingActivity, 0, 16, 0)}));
        return;
    }

    public static final java.util.List assembleCommonFunctions(java.util.Set p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "openIds");
        java.util.ArrayList v1_1 = new java.util.ArrayList();
        java.util.Iterator v0_2 = com.yunke.helper.ui.newMain.model.HomeCommonFunctionModelsKt.COMMON_FUNCTION_POOL.iterator();
        while (v0_2.hasNext()) {
            Object v2_0 = v0_2.next();
            boolean v3_1 = ((com.yunke.helper.ui.newMain.model.CommonFunctionItem) v2_0);
            if ((v3_1.k()) || ((com.yunke.helper.utils.j.b(v3_1.l())) && ((p5.isEmpty()) || (p5.contains(Integer.valueOf(v3_1.l())))))) {
                v1_1.add(v2_0);
            }
        }
        return kotlin.collections.CollectionsKt.take(v1_1, p6);
    }
}

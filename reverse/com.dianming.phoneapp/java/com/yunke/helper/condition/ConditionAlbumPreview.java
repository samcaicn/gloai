package com.yunke.helper.condition;
public class ConditionAlbumPreview implements com.yunke.helper.condition.Condition {

    public ConditionAlbumPreview()
    {
        return;
    }

    public boolean c()
    {
        boolean v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ALBUM_GIRD_VIEW);
        String v1_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FILE_TOP_TEXT);
        android.view.accessibility.AccessibilityNodeInfo v2_0 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CARD_SEARCH_FRIEND_BACK_PUS);
        if ((com.yunke.helper.util.g.f(com.yunke.helper.a0.n().p().a())) && ((v2_0 != null) && (v2_0.getChildCount() > 0))) {
            v2_0 = v2_0.getChild(0);
        }
        int v5_4;
        int v3_6 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FILE_TOP_SEARCH);
        if (!com.yunke.helper.util.g.j(com.yunke.helper.a0.n().p().a())) {
            v5_4 = 1;
        } else {
            v5_4 = android.text.TextUtils.equals("图片和视频", com.yunke.helper.accessibility.n.g0(v1_1));
        }
        if (v5_4 == 0) {
            if (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FILE_TOP_TITLE) == null) {
                v5_4 = 0;
            } else {
                v5_4 = 1;
            }
        }
        if (((!v0_1) && (v1_1 == null)) || ((v2_0 == null) || ((!android.text.TextUtils.equals("返回", com.yunke.helper.accessibility.n.f0(v2_0))) || ((v3_6 != 0) || (v5_4 == 0))))) {
            return 0;
        } else {
            return 1;
        }
    }
}

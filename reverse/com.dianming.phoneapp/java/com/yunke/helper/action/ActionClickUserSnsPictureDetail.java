package com.yunke.helper.action;
public class ActionClickUserSnsPictureDetail implements com.yunke.helper.action.Action {

    public ActionClickUserSnsPictureDetail()
    {
        return;
    }

    private void b(String p8)
    {
        com.yunke.util.j.c("wxz", "---clickBottom-----");
        String v0_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_USER_SNS_ITEM_PIC_OR_VIDEO_DETAIL_BOTTOM_MENU);
        if (v0_3 != null) {
            com.yunke.util.j.c("wxz", "---clickBottom----nodeInfosById != null-");
            int v2_0 = 0;
            while (v2_0 < v0_3.getChildCount()) {
                String v3_1 = v0_3.getChild(v2_0);
                android.view.accessibility.AccessibilityNodeInfo v4 = com.yunke.helper.accessibility.n.S(v3_1, p8);
                String v3_3 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.G(v3_1, "android.widget.TextView"));
                if (!android.text.TextUtils.isEmpty(v3_3)) {
                    StringBuilder v5_3 = new StringBuilder();
                    v5_3.append("---clickBottom----111");
                    v5_3.append(v3_3);
                    com.yunke.util.j.c("wxz", v5_3.toString());
                }
                if (v4 == null) {
                    v2_0++;
                } else {
                    com.yunke.util.j.c("wxz", "---clickBottom----2222");
                    com.yunke.helper.accessibility.n.N0(v4);
                    return;
                }
            }
            com.yunke.util.j.c("wxz", "---clickBottom----没有找到尝试去点击");
            if ((com.yunke.helper.task.TaskId.assertTaskId(43)) || (com.yunke.helper.task.TaskId.assertTaskId(35))) {
                String v8_7 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FRIEND_CIRCLE_HEART);
                if (v8_7 != null) {
                    com.yunke.util.j.c("wxz", "---clickBottom----没有找到尝试去点击--nodeInfosById1 != null");
                    com.yunke.helper.accessibility.n.N0(v8_7);
                }
            }
        }
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p2)
    {
        com.yunke.util.j.c("wxz", "---ActionClickUserSnsPictureDetail-----");
        if (((!com.yunke.helper.task.TaskId.assertTaskId(42)) && (!com.yunke.helper.task.TaskId.assertTaskId(41))) || ((!com.yunke.helper.task.data.y0.Z()) || (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.y0.C())))) {
            if ((!com.yunke.helper.task.TaskId.assertTaskId(43)) && (!com.yunke.helper.task.TaskId.assertTaskId(35))) {
                if (com.yunke.helper.task.data.y0.T()) {
                    com.yunke.helper.accessibility.n.L0();
                    return;
                } else {
                    android.view.accessibility.AccessibilityNodeInfo v2_11 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FRIEND_CIRCLE_TEXT);
                    if (v2_11 != null) {
                        com.yunke.helper.task.data.y0.s0(com.yunke.helper.accessibility.n.g0(v2_11));
                    }
                    com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FRIEND_CIRCLE_HEART));
                    return;
                }
            } else {
                com.yunke.util.j.c("wxz", "ActionClickUserSnsPictureDetail: 去设置详情");
                this.b("详情");
                return;
            }
        } else {
            com.yunke.util.j.c("wxz", "ActionClickUserSnsPictureDetail: 去设置评论");
            this.b("评论");
            com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.plugin.sns.ui.SnsCommentUI");
            return;
        }
    }
}

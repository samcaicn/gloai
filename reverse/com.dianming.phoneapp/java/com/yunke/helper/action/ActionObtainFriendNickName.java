package com.yunke.helper.action;
public class ActionObtainFriendNickName implements com.yunke.helper.action.Action {

    public ActionObtainFriendNickName()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p4)
    {
        String v4_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHATTING_UI_TITLE);
        if (v4_2 != null) {
            String v4_6 = com.yunke.helper.accessibility.n.g0(v4_2);
            if (!android.text.TextUtils.isEmpty(v4_6)) {
                String v4_1 = v4_6.replace("  ", "");
                if (java.util.regex.Pattern.matches(".*?(\\(\\d+\\))$", v4_1)) {
                    v4_1 = v4_1.replaceAll("(\\(\\d+\\))$", "");
                }
                if (!android.text.TextUtils.equals("群聊", v4_1)) {
                    com.yunke.helper.task.data.e0.b(v4_1);
                    com.yunke.helper.task.m4.e2(com.yunke.helper.task.data.e0.b, com.yunke.helper.task.data.e0.d, com.yunke.helper.task.data.e0.e, com.yunke.helper.task.data.e0.c);
                } else {
                    com.yunke.helper.a0.n().p().f("不支持分享到未命名的群组");
                    com.yunke.helper.task.TaskId.stop();
                    return;
                }
            }
        }
        return;
    }
}

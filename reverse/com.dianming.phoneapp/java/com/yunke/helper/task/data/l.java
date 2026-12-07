package com.yunke.helper.task.data;
public class l {
    private static String a = "";
    private static String b = "";

    static l()
    {
        return;
    }

    public l()
    {
        return;
    }

    public static void a(android.view.accessibility.AccessibilityEvent p7)
    {
        if (!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.chatting.ChattingUI")) {
            if (!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.l.a)) {
                com.yunke.helper.task.data.l.a = "";
            }
            if (!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.l.b)) {
                com.yunke.helper.task.data.l.b = "";
            }
            return;
        } else {
            if (!com.yunke.helper.task.data.l.b()) {
                CharSequence v3 = 0;
                if (p7.getEventType() == 8192) {
                    android.content.Context v0_4 = p7.getText();
                    if ((v0_4 != null) && (!v0_4.isEmpty())) {
                        ((CharSequence) v0_4.get(0)).toString();
                        com.yunke.helper.task.data.l.a = ((CharSequence) v0_4.get(0)).toString();
                    }
                }
                if ((p7.getEventType() == 1) && ((android.text.TextUtils.equals(p7.getClassName(), "android.widget.Button")) && (!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.l.a)))) {
                    android.content.Intent v7_9 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHATTING_UI_TITLE);
                    android.content.Context v0_10 = com.yunke.helper.accessibility.n.g0(v7_9);
                    if ((v7_9 != null) && (!android.text.TextUtils.isEmpty(v0_10))) {
                        android.content.Intent v7_12 = new android.content.Intent();
                        if (!android.text.TextUtils.equals(com.yunke.helper.task.data.l.b, v0_10)) {
                            com.yunke.helper.task.data.l.b = v0_10;
                            String v4_3 = com.yunke.helper.accessibility.n.L("android.widget.TextView", "你已添加了");
                            if (v4_3 == null) {
                                String v4_5 = com.yunke.helper.accessibility.n.L("android.widget.TextView", "我通过了你的朋友验证请求，现在我们可以开始聊天了");
                                if (v4_5 != null) {
                                    com.yunke.helper.accessibility.n.g0(v4_5);
                                    v3 = 1;
                                }
                            } else {
                                com.yunke.helper.accessibility.n.g0(v4_3);
                            }
                            v7_12.setComponent(new android.content.ComponentName(com.blankj.utilcode.util.h.n(), "com.yunke.helper.service.WeChatFriendsOperationsService"));
                            v7_12.putExtra("type", 1);
                            v7_12.putExtra("newfriend", v3);
                            v7_12.putExtra("title", v0_10);
                            com.yunke.helper.a0.n().p().a().startService(v7_12);
                            com.yunke.helper.task.data.l.a = "";
                        }
                    }
                }
            }
            return;
        }
    }

    public static boolean b()
    {
        int v1_1;
        android.view.accessibility.AccessibilityNodeInfo v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHATTING_UI_TITLE);
        int v1_2 = com.yunke.helper.accessibility.n.g0(v0_1);
        if ((v0_1 == null) || ((!java.util.regex.Pattern.matches(".*?(\\(\\d+\\))$", v1_2)) && (!"折叠的群聊".equals(v1_2)))) {
            v1_1 = 0;
        } else {
            v1_1 = 1;
        }
        com.yunke.helper.accessibility.n.I1(v0_1);
        return v1_1;
    }
}

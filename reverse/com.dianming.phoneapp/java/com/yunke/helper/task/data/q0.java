package com.yunke.helper.task.data;
public class q0 {
    private static com.yunke.helper.task.data.q0 a = None;
    private static String b = "";
    private static String c = "";
    private static boolean d = False;
    private static boolean e = False;
    private static final java.util.List f;

    static q0()
    {
        com.yunke.helper.task.data.q0.f = java.util.Arrays.asList(new String[] {"com.tencent.mm.plugin.profile.ui.ContactInfoUI", "com.tencent.mm.ui.LauncherUI", "com.tencent.mm.plugin.fts.ui.FTSMainUI"}));
        return;
    }

    public q0()
    {
        return;
    }

    public static com.yunke.helper.task.data.q0 a()
    {
        if (com.yunke.helper.task.data.q0.a == null) {
            com.yunke.helper.task.data.q0.a = new com.yunke.helper.task.data.q0();
        }
        return com.yunke.helper.task.data.q0.a;
    }

    public void b(android.view.accessibility.AccessibilityEvent p10)
    {
        if (!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI")) {
            if (p10.getClassName() != null) {
                StringBuilder v0_22 = com.yunke.util.LogUtils.a;
                String v1_1 = new StringBuilder();
                v1_1.append("其他界面界面：   ");
                v1_1.append(p10.getClassName().toString());
                v0_22.c(v1_1.toString());
                if ((p10.getEventType() != 1) || ((!android.text.TextUtils.equals(p10.getClassName(), "android.widget.Button")) || ((android.text.TextUtils.isEmpty(com.yunke.helper.task.data.q0.c)) || (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.q0.b))))) {
                    if ((com.yunke.helper.task.data.q0.f.contains(p10.getClassName().toString())) && ((!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.q0.b)) || ((!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.q0.c)) || ((com.yunke.helper.task.data.q0.e) || (com.yunke.helper.task.data.q0.d))))) {
                        v0_22.c("------mUi存在初始化一下");
                        com.yunke.helper.task.data.q0.b = "";
                        com.yunke.helper.task.data.q0.c = "";
                        com.yunke.helper.task.data.q0.d = 0;
                        com.yunke.helper.task.data.q0.e = 0;
                    }
                } else {
                    String v10_17 = new StringBuilder();
                    v10_17.append("----正在发送验证消息： ");
                    v10_17.append(com.yunke.helper.task.data.q0.b);
                    v0_22.c(v10_17.toString());
                    com.yunke.helper.task.data.q0.b = "";
                    com.yunke.helper.task.data.q0.c = "";
                    return;
                }
            }
        } else {
            String v1_14 = com.yunke.util.LogUtils.a;
            v1_14.c("到达了发送验证消息界面");
            if ((android.text.TextUtils.isEmpty(com.yunke.helper.task.data.q0.b)) || (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.q0.c))) {
                String v4_0 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ADD_FIREND_VERIFY_MESSAGE);
                String v6_0 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ADD_FIREND_VERIFY_REMARK);
                if ((v4_0 != null) && (!android.text.TextUtils.equals(v4_0.getClassName(), "android.widget.EditText"))) {
                    v4_0 = com.yunke.helper.accessibility.n.G(v4_0, "android.widget.EditText");
                }
                if ((v6_0 != null) && (!android.text.TextUtils.equals(v6_0.getClassName(), "android.widget.EditText"))) {
                    v6_0 = com.yunke.helper.accessibility.n.G(v6_0, "android.widget.EditText");
                }
                String v4_1 = com.yunke.helper.accessibility.n.g0(v4_0);
                if (!android.text.TextUtils.isEmpty(v4_1)) {
                    String v7_5 = new StringBuilder();
                    v7_5.append("初始的验证消息：  ");
                    v7_5.append(v4_1);
                    v1_14.c(v7_5.toString());
                    com.yunke.helper.task.data.q0.b = v4_1;
                }
                String v4_3 = com.yunke.helper.accessibility.n.g0(v6_0);
                if (!android.text.TextUtils.isEmpty(v4_3)) {
                    String v6_3 = new StringBuilder();
                    v6_3.append("初始的备注：  ");
                    v6_3.append(v4_3);
                    v1_14.c(v6_3.toString());
                    com.yunke.helper.task.data.q0.c = v4_3;
                }
            }
            if ((android.text.TextUtils.equals(p10.getClassName(), "android.widget.EditText")) && (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI"))) {
                String v10_1 = p10.getText();
                if ((v10_1 != null) && (v10_1.size() > 0)) {
                    StringBuilder v0_4 = new StringBuilder();
                    v0_4.append("----输入的验证消息：  ");
                    v0_4.append(((CharSequence) v10_1.get(0)).toString());
                    v1_14.c(v0_4.toString());
                    String v10_4 = ((CharSequence) v10_1.get(0)).toString();
                    if ((v10_4.contains(com.yunke.helper.task.data.q0.b)) && (!com.yunke.helper.task.data.q0.d)) {
                        v1_14.c("----准备修改验证消息");
                        com.yunke.helper.task.data.q0.d = 1;
                        com.yunke.helper.task.data.q0.e = 0;
                        com.yunke.helper.task.data.q0.b = v10_4;
                    }
                    if ((v10_4.contains(com.yunke.helper.task.data.q0.c)) && (!com.yunke.helper.task.data.q0.e)) {
                        v1_14.c("----准备修改验证消备注");
                        com.yunke.helper.task.data.q0.e = 1;
                        com.yunke.helper.task.data.q0.d = 0;
                        com.yunke.helper.task.data.q0.c = v10_4;
                    }
                    if (com.yunke.helper.task.data.q0.d) {
                        com.yunke.helper.task.data.q0.b = v10_4;
                        StringBuilder v0_16 = new StringBuilder();
                        v0_16.append("----验证消息替换： ");
                        v0_16.append(v10_4);
                        v1_14.c(v0_16.toString());
                    }
                    if (com.yunke.helper.task.data.q0.e) {
                        com.yunke.helper.task.data.q0.c = v10_4;
                        StringBuilder v0_20 = new StringBuilder();
                        v0_20.append("----验证备注替换： ");
                        v0_20.append(v10_4);
                        v1_14.c(v0_20.toString());
                        return;
                    }
                }
            }
        }
        return;
    }
}

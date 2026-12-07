package com.yunke.helper.task.data;
public class f0 {
    private static com.yunke.helper.task.data.f0 d;
    private static final java.util.List e;
    private static String f;
    public boolean a;
    public boolean b;
    public com.yunke.common.net.request.RepeatFriendBody c;

    static f0()
    {
        com.yunke.helper.task.data.f0.e = java.util.Arrays.asList(new String[] {"com.tencent.mm.chatroom.ui.ChatroomInfoUI", "com.tencent.mm.plugin.fts.ui.FTSMainUI"}));
        com.yunke.helper.task.data.f0.f = "RepeatWeChatSettingMem";
        return;
    }

    public f0()
    {
        this.a = 1;
        this.b = 0;
        return;
    }

    static bridge synthetic void a()
    {
        com.yunke.helper.task.data.f0.h();
        return;
    }

    public static void b()
    {
        com.yunke.helper.accessibility.n.L0();
        com.yunke.helper.w0.g();
        if (com.yunke.helper.action.WechatCurrentActivity.q("com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI")) {
            com.yunke.helper.accessibility.n.L0();
        }
        if (com.yunke.helper.action.WechatCurrentActivity.q("com.tencent.mm.plugin.profile.ui.ContactInfoUI")) {
            com.yunke.helper.accessibility.n.L0();
            com.yunke.helper.w0.g();
            if (com.yunke.helper.action.WechatCurrentActivity.q("com.tencent.mm.plugin.fts.ui.FTSMainUI")) {
                android.view.accessibility.AccessibilityNodeInfo v0_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_INPUT_EDIT_TEXT);
                if ((v0_3 != null) && (!android.text.TextUtils.isEmpty(com.yunke.helper.accessibility.n.g0(v0_3)))) {
                    com.yunke.helper.accessibility.n.C1(v0_3, "");
                }
            }
        }
        com.yunke.helper.task.data.f0.d().a = 1;
        com.yunke.helper.task.data.f0.d().c = 0;
        com.yunke.helper.task.data.f0.d().b = 0;
        return;
    }

    public static void c()
    {
        int v0_4 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_PP_DETAIL_ADD2CONTACTS);
        String v1_1 = com.yunke.helper.accessibility.n.g0(v0_4);
        if ((v0_4 != 0) && (("添加到通讯录".endsWith(v1_1)) || ("打招呼".endsWith(v1_1)))) {
            String v4_1;
            int v0_3 = b3.e.c();
            String v1_0 = b3.e.a();
            String v2 = b3.e.f();
            com.yunke.common.net.request.RepeatFriendBody v3_1 = new com.yunke.common.net.request.RepeatFriendBody();
            if (com.yunke.common.i.d() == null) {
                v4_1 = "";
            } else {
                v4_1 = com.yunke.common.i.d().getUserCompanyId();
            }
            v3_1.setCompanyCode(v4_1);
            if (!android.text.TextUtils.isEmpty(v0_3)) {
                int v0_6;
                if (!"女".equals(v0_3)) {
                    v0_6 = "1";
                } else {
                    v0_6 = "0";
                }
                v3_1.setGender(v0_6);
            }
            v3_1.setRegion(v1_0);
            com.yunke.helper.task.data.f0.d().c = v3_1;
            if ((com.yunke.helper.util.g.v(com.yunke.helper.a0.n().p().a())) && (!android.text.TextUtils.isEmpty(v2))) {
                v3_1.setFriendNickname(v2);
                com.yunke.helper.task.data.f0.f(v3_1, 0);
            }
        }
        return;
    }

    public static com.yunke.helper.task.data.f0 d()
    {
        if (com.yunke.helper.task.data.f0.d == null) {
            com.yunke.helper.task.data.f0.d = new com.yunke.helper.task.data.f0();
        }
        return com.yunke.helper.task.data.f0.d;
    }

    public static void e()
    {
        com.yunke.common.net.request.RepeatFriendBody v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ADD_FIREND_VERIFY_REMARK);
        if ((v0_1 != null) && (!android.text.TextUtils.equals(v0_1.getClassName(), "android.widget.EditText"))) {
            v0_1 = com.yunke.helper.accessibility.n.G(v0_1, "android.widget.EditText");
        }
        com.yunke.common.net.request.RepeatFriendBody v0_2 = com.yunke.helper.accessibility.n.g0(v0_1);
        if (!android.text.TextUtils.isEmpty(v0_2)) {
            com.yunke.helper.task.data.f0.d().c.setFriendNickname(v0_2);
            com.yunke.helper.task.data.f0.f(com.yunke.helper.task.data.f0.d().c, 1);
        }
        return;
    }

    private static void f(com.yunke.common.net.request.RepeatFriendBody p2, boolean p3)
    {
        com.yunke.helper.task.data.f0$a v0_1 = new StringBuilder();
        v0_1.append("重复好友上传：");
        v0_1.append(com.yunke.util.GsonUtils.a.d(p2));
        com.yunke.util.j.c("wxz", v0_1.toString());
        com.yunke.common.net.d.with().p(p2).enqueue(new com.yunke.helper.task.data.f0$a(p3));
        return;
    }

    public static void g(CharSequence p5)
    {
        com.yunke.util.j.c(com.yunke.helper.task.data.f0.f, "---isShowWindow----111");
        com.yunke.helper.task.data.f0.d();
        if (!android.text.TextUtils.isEmpty(p5)) {
            if ((!android.text.TextUtils.equals("com.tencent.mm.plugin.profile.ui.ContactInfoUI", p5)) && (!com.yunke.helper.action.WechatCurrentActivity.q("com.tencent.mm.plugin.profile.ui.ContactInfoUI"))) {
                if ((!android.text.TextUtils.equals("com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI", p5)) && (!com.yunke.helper.action.WechatCurrentActivity.q("com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI"))) {
                    if ((com.yunke.helper.action.WechatCurrentActivity.q("com.tencent.mm.plugin.finder.feed.ui.OccupyFinderUI11")) || ((com.yunke.helper.action.WechatCurrentActivity.q("com.tencent.mm.ui.chatting.ChattingUI")) || ((com.yunke.helper.action.WechatCurrentActivity.q("com.tencent.mm.plugin.account.bind.ui.MobileFriendUI")) || ((com.yunke.helper.action.WechatCurrentActivity.q("com.tencent.mm.ui.LauncherUI")) || ((com.yunke.helper.task.data.f0.e.contains(p5.toString())) && ((!com.yunke.helper.task.data.f0.d().a) || (com.yunke.helper.task.data.f0.d().c != null))))))) {
                        com.yunke.util.j.c(com.yunke.helper.task.data.f0.f, "---isShowWindow----444");
                        p5.toString();
                        com.yunke.helper.task.data.f0.d().a = 1;
                        com.yunke.helper.task.data.f0.d().c = 0;
                        com.yunke.helper.task.data.f0.d().b = 0;
                        return;
                    }
                } else {
                    com.yunke.util.j.c(com.yunke.helper.task.data.f0.f, "---isShowWindow----333");
                    if (!com.yunke.helper.task.data.f0.d().b) {
                        if (com.yunke.helper.task.data.f0.d().a) {
                            if (com.yunke.helper.task.data.f0.d().c == null) {
                                com.yunke.common.net.request.RepeatFriendBody v0_26;
                                boolean v5_26 = new com.yunke.common.net.request.RepeatFriendBody();
                                if (com.yunke.common.i.d() == null) {
                                    v0_26 = "";
                                } else {
                                    v0_26 = com.yunke.common.i.d().getUserCompanyId();
                                }
                                v5_26.setCompanyCode(v0_26);
                                com.yunke.helper.task.data.f0.d().c = v5_26;
                            }
                            if (!com.yunke.helper.task.data.f0.d().b) {
                                com.yunke.helper.task.data.f0.e();
                            }
                        }
                        return;
                    } else {
                        com.yunke.helper.task.data.f0.h();
                        return;
                    }
                }
            } else {
                com.yunke.util.j.c(com.yunke.helper.task.data.f0.f, "---isShowWindow----222");
                if (!com.yunke.helper.task.data.f0.d().a) {
                    if ((com.yunke.helper.task.data.f0.d().c != null) && (com.yunke.common.utils.b0.e("key_repeat_setting", 0) == 2)) {
                        com.yunke.helper.task.data.f0.d().a = 1;
                        com.yunke.helper.task.data.f0.d().c = 0;
                        com.yunke.helper.task.data.f0.d().b = 0;
                    }
                } else {
                    if (!com.yunke.helper.task.data.f0.d().b) {
                        com.yunke.helper.task.data.f0.c();
                        return;
                    }
                }
            }
        }
        return;
    }

    private static void h()
    {
        if (com.yunke.common.utils.b0.e("key_repeat_setting", 0) == 1) {
            com.yunke.helper.task.data.f0.b();
        }
        com.yunke.helper.a0.n().p().g("fl_repeat_wechat_notify", com.yunke.helper.a0.n().p().a());
        return;
    }
}

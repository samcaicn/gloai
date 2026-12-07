package com.yunke.helper.ui.wxWindows;
public class CustomersInfoUtil {

    public CustomersInfoUtil()
    {
        return;
    }

    public static synthetic void a(String p5, String p6, String p7, String p8, String p9, int p10)
    {
        int v0_3 = com.yunke.helper.accessibility.n.W(com.yunke.helper.util.WechatUI.ID_ANDROID_TEXTVIEW_TITLE).iterator();
        do {
            int v0_1;
            int v3 = 1;
            if (!v0_3.hasNext()) {
                v0_1 = 0;
            } else {
                String v1_1 = ((android.view.accessibility.AccessibilityNodeInfo) v0_3.next());
            }
            if (v0_1 == 0) {
                String v1_2 = com.yunke.helper.util.h.m();
                if (v1_2 != null) {
                    com.yunke.helper.accessibility.n.N0(v1_2);
                    v0_1 = 1;
                }
            }
            if (v0_1 != 0) {
                v3 = v0_1;
            } else {
                String v1_3 = com.yunke.helper.accessibility.n.T("设置备注和标签");
                if (v1_3 == null) {
                    String v1_5 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FIREND_DETAIL_DESPRATION);
                    if (v1_5 == null) {
                    } else {
                        com.yunke.helper.accessibility.n.V0(v1_5);
                    }
                } else {
                    com.yunke.helper.accessibility.n.N0(v1_3);
                }
            }
            if (v3 != 0) {
                String v1_11;
                com.yunke.helper.w0.g();
                int v0_5 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.util.h.v());
                com.yunke.helper.accessibility.n.L0();
                com.yunke.helper.w0.g();
                com.yunke.common.net.request.WxCustomerBody v5_2 = new com.yunke.common.net.request.WxCustomerBody().customerWechatAlias(p5).wechatAlias(com.yunke.helper.a0.n().o());
                if (!android.text.TextUtils.isEmpty(p6)) {
                    v1_11 = p6;
                } else {
                    v1_11 = v0_5;
                }
                com.yunke.common.net.request.WxCustomerBody v5_4 = v5_2.customerWechatNickname(v1_11).customerWechatArea(p7);
                if (android.text.TextUtils.isEmpty(p6)) {
                    v0_5 = 0;
                }
                com.yunke.helper.ui.wxWindows.CustomersInfoUtil.i(v5_4.customerWechatRemark(v0_5).customerWechatPhone(p8).customerWechatLabels(p9), p10);
            }
            return;
        } while(!"设置备注和标签".equals(com.yunke.helper.accessibility.n.g0(v1_1)));
        com.yunke.helper.accessibility.n.N0(v1_1);
        v0_1 = 1;
    }

    public static synthetic void b(com.yunke.common.net.request.WxCustomerBody p3, int p4)
    {
        if (com.yhao.floatwindow.d.g(" function_contact_info") == null) {
            com.yunke.helper.ui.FloatWindowUtils.Q().U(" function_contact_info", com.yunke.helper.a0.n().p().a());
        }
        com.yunke.helper.ui.WindowContactInfo v1_0 = com.yhao.floatwindow.d.g(" function_contact_info");
        if (v1_0 != null) {
            ((com.yunke.helper.ui.WindowContactInfo) v1_0.c()).t(p3, p4);
        }
        com.yunke.helper.ui.FloatWindowUtils.Q().V(" function_contact_info", com.yunke.helper.a0.n().p().a());
        return;
    }

    static bridge synthetic com.yunke.common.net.request.WxCustomerBody c(com.yunke.common.net.entity.ContactInfoEntity p0)
    {
        return com.yunke.helper.ui.wxWindows.CustomersInfoUtil.g(p0);
    }

    static bridge synthetic void d(com.yunke.common.net.request.WxCustomerBody p0, int p1)
    {
        com.yunke.helper.ui.wxWindows.CustomersInfoUtil.i(p0, p1);
        return;
    }

    public static void e(String p1, String p2, String p3, String p4, String p5, String p6, String p7, int p8)
    {
        com.yunke.helper.WindowCheckService.f(com.yunke.helper.a0.n().p().a());
        com.yunke.common.net.request.WxCustomerBody v1_7 = new com.yunke.common.net.request.WxCustomerBody().customerWechatAlias(p2).wechatAlias(com.yunke.helper.a0.n().o()).customerWechatNickname(p1).customerWechatArea(p3).customerWechatRemark(p5).customerWechatDetail(p4).customerWechatPhone(p6).setId("").customerWechatLabels(p7);
        if (com.yunke.common.net.PrivateDomainAddress.a.w(com.yunke.common.net.d.h(), "avatr.com")) {
            android.content.Intent v2_7 = new android.content.Intent(com.yunke.helper.a0.n().p().a(), com.yunke.helper.service.WindowDataUpdateService);
            v2_7.putExtra("type", "awt_function_contact_info");
            v2_7.putExtra("data", v1_7);
            com.yunke.helper.a0.n().p().a().startService(v2_7);
        }
        com.yunke.helper.ui.wxWindows.CustomersInfoUtil.i(v1_7, p8);
        return;
    }

    public static void f(int p4)
    {
        com.yunke.helper.a0.n().p().c0("跳转中，请勿触碰或进行其他操作");
        if ((!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.chatting.ChattingUI")) || (android.text.TextUtils.isEmpty(com.yunke.helper.a0.n().o()))) {
            com.yunke.helper.ui.wxWindows.CustomersInfoUtil.h(p4);
            return;
        } else {
            retrofit2.Call v0_5 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHATTING_UI_TITLE);
            com.yunke.helper.ui.wxWindows.CustomersInfoUtil$1 v1_0 = com.yunke.helper.accessibility.n.g0(v0_5);
            if ((v0_5 == null) || (android.text.TextUtils.isEmpty(v1_0))) {
                com.yunke.helper.ui.wxWindows.CustomersInfoUtil.h(p4);
                return;
            } else {
                retrofit2.Call v0_8 = com.yunke.common.net.PrivateDomainAddress.a;
                if ((!v0_8.w(com.yunke.common.net.d.h(), "avatr.com")) && (!v0_8.a())) {
                    com.yunke.helper.ui.wxWindows.CustomersInfoUtil.h(p4);
                    return;
                } else {
                    com.yunke.common.net.d.with().i1(new com.yunke.common.net.request.ContactInfoBody().setCustomerWechatNickName(v1_0).setUserWechat(com.yunke.helper.a0.n().o())).enqueue(new com.yunke.helper.ui.wxWindows.CustomersInfoUtil$1(p4));
                    return;
                }
            }
        }
    }

    private static com.yunke.common.net.request.WxCustomerBody g(com.yunke.common.net.entity.ContactInfoEntity p3)
    {
        com.yunke.common.net.request.WxCustomerBody v0_1 = new com.yunke.common.net.request.WxCustomerBody();
        if (p3 != null) {
            v0_1.customerWechatAlias(p3.getCustomerWechat()).wechatAlias(com.yunke.helper.a0.n().o()).customerWechatNickname(p3.getCustomerWechatNickName()).customerWechatArea(p3.getCustomerWechatArea()).customerWechatRemark(p3.getCustomerWechatRemark()).customerWechatPhone(p3.getCustomerWechatPhone()).setId(p3.getId()).customerWechatLabels(p3.getCustomerWechatLabels());
        }
        return v0_1;
    }

    public static void h(int p8)
    {
        if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.profile.ui.ContactInfoUI")) {
            String v2 = b3.e.h();
            if (!android.text.TextUtils.isEmpty(v2)) {
                String v3 = b3.e.f();
                String v4 = b3.e.a();
                b3.e.b();
                com.yunke.helper.w0.a().c(new com.yunke.helper.ui.wxWindows.c(v2, v3, v4, b3.e.g(), b3.e.d(), p8));
                return;
            } else {
                com.yunke.helper.a0.n().p().f("该好友微信号为空");
                return;
            }
        } else {
            com.yunke.helper.ui.FloatWindowUtil.Q().D0();
            com.yunke.helper.task.m4.n3(com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHATTING_UI_TITLE)), p8);
            return;
        }
    }

    private static void i(com.yunke.common.net.request.WxCustomerBody p3, int p4)
    {
        if (!com.yunke.common.net.PrivateDomainAddress.a.w(com.yunke.common.net.d.h(), "avatr.com")) {
            com.yunke.helper.w0.d(new com.yunke.helper.ui.wxWindows.b(p3, p4));
            return;
        } else {
            android.content.Intent v4_2 = new android.content.Intent(com.yunke.helper.a0.n().p().a(), com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity);
            v4_2.putExtra("body", p3);
            v4_2.addFlags(268435456);
            com.yunke.helper.a0.n().p().a().startActivity(v4_2);
            return;
        }
    }
}

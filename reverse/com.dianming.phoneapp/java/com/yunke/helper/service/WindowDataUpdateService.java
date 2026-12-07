package com.yunke.helper.service;
public final class WindowDataUpdateService extends android.app.IntentService {

    public WindowDataUpdateService()
    {
        super(com.yunke.helper.service.WindowDataUpdateService.getName());
        return;
    }

    public static final synthetic void a(com.yunke.helper.service.WindowDataUpdateService p0, String p1, com.yunke.common.net.request.WxCustomerBody p2)
    {
        p0.e(p1, p2);
        return;
    }

    public static final synthetic void b(com.yunke.helper.service.WindowDataUpdateService p0, String p1, com.yunke.common.net.request.WxCustomerBody p2)
    {
        p0.f(p1, p2);
        return;
    }

    public static final synthetic void c(com.yunke.helper.service.WindowDataUpdateService p0, com.yunke.common.net.request.WxCustomerBody p1)
    {
        p0.g(p1);
        return;
    }

    private final void d(com.yunke.common.net.request.WxCustomerBody p5)
    {
        com.yunke.util.LogUtils.a.c("-----WindowDataUpdateService---getContactInfo");
        if (android.text.TextUtils.isEmpty(p5.getId())) {
            retrofit2.Call v0_7 = new com.yunke.common.net.request.NewCustomersBody();
            v0_7.setSource("WXZ");
            v0_7.setUserWechat(p5.getWechatAlias());
            v0_7.setCustomerWechat(p5.getCustomerWechatAlias());
            v0_7.setCustomerWechatPhone(p5.getCustomerWechatPhone());
            v0_7.setCustomerWechatNickName(p5.getCustomerWechatNickname());
            v0_7.setCustomerWechatRemark(p5.getCustomerWechatRemark());
            v0_7.setCustomerWechatDetail(p5.getCustomerWechatDetail());
            v0_7.setCustomerWechatArea(p5.getCustomerWechatArea());
            v0_7.setCustomerWechatLabels(p5.getCustomerWechatLabels());
            com.yunke.helper.service.WindowDataUpdateService$getContactInfo$2 v1_11 = com.yunke.util.GsonUtils.a.d(v0_7);
            String v2_1 = new StringBuilder();
            v2_1.append("----");
            v2_1.append(v1_11);
            com.yunke.util.j.c("wxz", v2_1.toString());
            com.yunke.common.net.d.with().v(v0_7).enqueue(new com.yunke.helper.service.WindowDataUpdateService$getContactInfo$1(p5));
        }
        com.yunke.common.net.d.with().T(p5).enqueue(new com.yunke.helper.service.WindowDataUpdateService$getContactInfo$2(this, p5));
        return;
    }

    private final void e(String p3, com.yunke.common.net.request.WxCustomerBody p4)
    {
        com.yunke.util.LogUtils.a.c("-----WindowDataUpdateService---getCustomerLable");
        com.yunke.common.net.d.with().C().enqueue(new com.yunke.helper.service.WindowDataUpdateService$getCustomerLable$1(this, p3, p4));
        return;
    }

    private final void f(String p4, com.yunke.common.net.request.WxCustomerBody p5)
    {
        com.yunke.util.LogUtils.a.c("-----WindowDataUpdateService---getFlowInfo");
        com.yunke.common.net.d.with().I(new com.yunke.common.net.request.QueryGenjinBody().customerAlie(p5.getCustomerWechatAlias()).saleAlie(p5.getWechatAlias()).customerId(p4)).enqueue(new com.yunke.helper.service.WindowDataUpdateService$getFlowInfo$1(p4));
        return;
    }

    private final void g(com.yunke.common.net.request.WxCustomerBody p3)
    {
        retrofit2.Call v3_3;
        com.yunke.util.LogUtils.a.c("-----WindowDataUpdateService---getRepeatFriend");
        com.yunke.helper.service.WindowDataUpdateService$getRepeatFriend$1 v0_4 = new com.yunke.common.net.request.RepeatFriendBody();
        java.util.Objects.toString(p3);
        v0_4.setFriendNickname(p3.getCustomerWechatNickname());
        v0_4.setRegion(p3.getCustomerWechatArea());
        if (com.yunke.common.i.d() == null) {
            v3_3 = "";
        } else {
            v3_3 = com.yunke.common.i.d().getUserCompanyId();
        }
        v0_4.setCompanyCode(v3_3);
        com.yunke.common.net.d.with().p(v0_4).enqueue(new com.yunke.helper.service.WindowDataUpdateService$getRepeatFriend$1());
        return;
    }

    public final void h(com.yunke.common.net.request.WxCustomerBody p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "weChatbody");
        com.yunke.helper.service.WindowDataUpdateService$updateInfo$1 v0_2 = new com.yunke.common.net.request.NewCustomersBody();
        v0_2.setSource("WXZ");
        v0_2.setUserWechat(p4.getWechatAlias());
        v0_2.setCustomerWechat(p4.getCustomerWechatAlias());
        v0_2.setCustomerWechatPhone(p4.getCustomerWechatPhone());
        v0_2.setCustomerWechatNickName(p4.getCustomerWechatNickname());
        v0_2.setCustomerWechatRemark(p4.getCustomerWechatRemark());
        v0_2.setCustomerWechatDetail(p4.getCustomerWechatDetail());
        v0_2.setCustomerWechatArea(p4.getCustomerWechatArea());
        v0_2.setCustomerWechatLabels(p4.getCustomerWechatLabels());
        retrofit2.Call v4_3 = com.yunke.util.GsonUtils.a.d(v0_2);
        String v1_7 = new StringBuilder();
        v1_7.append("----awt更新--");
        v1_7.append(v4_3);
        com.yunke.util.j.c("wxz", v1_7.toString());
        com.yunke.common.net.d.with().v(v0_2).enqueue(new com.yunke.helper.service.WindowDataUpdateService$updateInfo$1());
        return;
    }

    protected void onHandleIntent(android.content.Intent p6)
    {
        if (p6 != null) {
            boolean v0_3 = p6.getStringExtra("type");
            if (v0_3) {
                String v1_2 = v0_3.hashCode();
                if (v1_2 == -290731021) {
                    if (v0_3.equals("awt_function_contact_info")) {
                        com.yunke.common.net.request.WxCustomerBody v6_1 = p6.getSerializableExtra("data");
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v6_1, "null cannot be cast to non-null type com.yunke.common.net.request.WxCustomerBody");
                        this.h(((com.yunke.common.net.request.WxCustomerBody) v6_1));
                    }
                } else {
                    if ((v1_2 == -96283052) && (v0_3.equals(" function_contact_info"))) {
                        com.yunke.common.net.request.WxCustomerBody v6_3 = p6.getSerializableExtra("data");
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v6_3, "null cannot be cast to non-null type com.yunke.common.net.request.WxCustomerBody");
                        this.d(((com.yunke.common.net.request.WxCustomerBody) v6_3));
                        return;
                    }
                }
            }
        }
        return;
    }
}

package com.yunke.common.net;
public interface g {
    public static final String A = "http://wxz.et-b.cn/share/agreement.html";
    public static final String B = "http://wxz.et-b.cn/share/Privacy.html";
    public static final String C = "https://letssell.yunkecn.com/qxx/#/pages/red-envelope/protocol/index";
    public static final String D = "https://letssell.yunkecn.com/qxx/#/pages/red-envelope/record-detail/index?redEnvelopeId=";
    public static final String E = "https://work.weixin.qq.com/kfid/kfce99f21fae939f7bf";
    public static final boolean a = False;
    public static final boolean b = False;
    public static final boolean c = False;
    public static final boolean d = False;
    public static final boolean e = True;
    public static final String f = "https://crm.yunkecn.com/";
    public static final String g = "https://wxz.yunkecn.com/api/";
    public static final String h = "https://ykphone.yunkecn.com/usercenter/";
    public static final String i = "https://crm.yunkecn.com";
    public static final String j = "https://crm.yunkecn.com/wxz/";
    public static final String k = "https://ykphone.yunkecn.com";
    public static final String l = "https://letssell.yunkecn.com/";
    public static final String m = "https://cms.yunkecn.com";
    public static final String n = "https://wxz.weitanzhen.com/";
    public static final String o = "https://yonlink.yoncsp.cn/";
    public static final String p = "ws://qawxznetty.yunkecn.com/netty/ws";
    public static final String q = "https://wxz.weitanzhen.com/website/vip/0";
    public static final String r = "https://letssell.yunkecn.com/qxx/#/pages/task/index?taskKey=";
    public static final String s = "https://wxz.weitanzhen.com/website/poster/0";
    public static final String t = "https://wxz.weitanzhen.com/website/membership?token=";
    public static final String u = "https://crm.yunkecn.com/sub-yunxiaozhi/";
    public static final String v = "https://crm.yunkecn.com/sub-yunxiaozhi/pay/pack?";
    public static final String w = "https://ykphone.yunkecn.com/yunkeCellPhone/initial/getDomainByIMEI";
    public static final String x = "https://wxz.weitanzhen.com/website/privacypolicy";
    public static final String y = "https://middleware.yunke.ai";
    public static final String z = "https://api.yunkecn.com/";

    public abstract retrofit2.Call A(java.util.List p0);

    public abstract retrofit2.Call A0(com.yunke.common.net.request.NonVipFunctionStatus p0);

    public abstract retrofit2.Call B(com.yunke.common.net.request.RecommendMaterialBody p0);

    public abstract retrofit2.Call B0(com.yunke.common.net.request.AssociatedBody p0);

    public abstract retrofit2.Call C();

    public abstract retrofit2.Call C0(int p0, String p1);

    public abstract retrofit2.Call D(com.yunke.common.net.request.material.RequestMaterialBody p0);

    public abstract retrofit2.Call D0(com.yunke.common.net.request.material.TransmitMaterialBody p0);

    public abstract retrofit2.Call E(com.yunke.repository.db.table.TaskTiktokAddFriendsModel p0);

    public abstract retrofit2.Call E0(int p0, long p1, String p2, okhttp3.MultipartBody$Part p3);

    public abstract retrofit2.Call F(java.util.List p0);

    public abstract retrofit2.Call F0(String p0);

    public abstract retrofit2.Call G(com.yunke.common.net.request.ContactLabelBody p0);

    public abstract retrofit2.Call G0();

    public abstract retrofit2.Call H();

    public abstract retrofit2.Call H0(com.yunke.common.net.request.NoReplyCusBody p0);

    public abstract retrofit2.Call I(com.yunke.common.net.request.QueryGenjinBody p0);

    public abstract retrofit2.Call I0(java.util.List p0);

    public abstract retrofit2.Call J(com.yunke.common.net.request.UserBody p0);

    public abstract retrofit2.Call J0(com.yunke.common.net.request.DeletePhoneBody p0);

    public abstract retrofit2.Call K(com.yunke.common.net.request.ModifyPhoneBody p0);

    public abstract retrofit2.Call K0(com.yunke.common.net.request.QueryCompanyNameBody p0);

    public abstract retrofit2.Call L(com.yunke.common.net.request.QueryCompanyNameBody p0);

    public abstract retrofit2.Call L0(com.yunke.common.net.request.MyAddressBookListBody p0);

    public abstract retrofit2.Call M(com.yunke.common.net.request.RegistBody p0);

    public abstract retrofit2.Call M0();

    public abstract retrofit2.Call N(com.yunke.common.net.request.material.LableBody p0);

    public abstract retrofit2.Call N0(com.yunke.common.net.request.OrderBody p0);

    public abstract retrofit2.Call O(com.yunke.common.net.request.VoiceBody p0);

    public abstract retrofit2.Call O0(com.yunke.common.net.request.TaskCompleteBody p0);

    public abstract retrofit2.Call P(com.yunke.common.net.request.RequestLastestTaskBody p0);

    public abstract retrofit2.Call P0();

    public abstract retrofit2.Call Q(com.yunke.common.net.request.EmptyBody p0);

    public abstract retrofit2.Call Q0(com.yunke.common.net.request.EditSaleProgressBody p0);

    public abstract retrofit2.Call R(java.util.List p0);

    public abstract retrofit2.Call R0(com.yunke.common.net.request.material.RequestMaterialBody p0);

    public abstract retrofit2.Call S(com.yunke.common.net.request.EmptyBody p0);

    public abstract retrofit2.Call S0(com.yunke.common.net.request.TaskKeyBody p0);

    public abstract retrofit2.Call T(com.yunke.common.net.request.WxCustomerBody p0);

    public abstract retrofit2.Call T0(com.yunke.common.net.request.GetFriendSetBody p0);

    public abstract retrofit2.Call U(com.yunke.common.net.request.MyCardMessageBody p0);

    public abstract retrofit2.Call U0(com.yunke.common.net.request.GetClueFriendBody p0);

    public abstract retrofit2.Call V(com.yunke.common.net.request.CalendarDateBody p0);

    public abstract retrofit2.Call V0(java.util.List p0);

    public abstract retrofit2.Call W(com.yunke.common.net.request.material.RequestMaterialBody p0);

    public abstract retrofit2.Call W0(com.yunke.common.net.request.EmptyBody p0);

    public abstract retrofit2.Call X(com.yunke.common.net.request.EmptyBody p0);

    public abstract retrofit2.Call X0(com.yunke.common.net.request.TaskKeyBody p0);

    public abstract retrofit2.Call Y(String p0, String p1, okhttp3.MultipartBody$Part p2);

    public abstract retrofit2.Call Y0(java.util.List p0);

    public abstract retrofit2.Call Z(java.util.List p0);

    public abstract retrofit2.Call Z0(String p0);

    public abstract retrofit2.Call a(com.yunke.common.net.request.material.NameBody p0);

    public abstract retrofit2.Call a0(com.yunke.common.net.request.SimpleBody p0);

    public abstract retrofit2.Call a1();

    public abstract retrofit2.Call b0(com.yunke.common.net.request.TaskNewBody p0);

    public abstract retrofit2.Call b1(com.yunke.common.net.request.FunctionListBody p0);

    public abstract retrofit2.Call c0(com.yunke.common.net.request.material.TransmitMaterialBody p0);

    public abstract retrofit2.Call c1(com.yunke.common.net.request.AssociatedBody p0);

    public abstract retrofit2.Call d0(String p0, String p1, String p2, String p3);

    public abstract retrofit2.Call d1(com.yunke.common.net.request.SimpleBody p0);

    public abstract retrofit2.Call downloadFile(String p0);

    public abstract retrofit2.Call e0(com.yunke.common.net.request.WxCustomerEditBody p0);

    public abstract retrofit2.Call e1();

    public abstract retrofit2.Call f(com.yunke.common.net.request.UpdateAppBody p0);

    public abstract retrofit2.Call f0(com.yunke.common.net.request.material.TransmitMaterialBody p0);

    public abstract retrofit2.Call f1(com.yunke.common.net.request.ResetPasswordBody p0);

    public abstract retrofit2.Call g(String p0, String p1);

    public abstract retrofit2.Call g0(com.yunke.common.net.request.UpWeCard p0);

    public abstract retrofit2.Call g1(com.yunke.common.net.request.ContactInfoBody p0);

    public abstract retrofit2.Call h(com.yunke.common.net.request.probe.MessageBody p0);

    public abstract retrofit2.Call h0(com.yunke.common.net.request.AddAccurateGuestFriendBody p0);

    public abstract retrofit2.Call h1();

    public abstract retrofit2.Call i(com.yunke.common.net.request.EmptyBody p0);

    public abstract retrofit2.Call i0(com.yunke.common.net.request.material.RequestMaterialBody p0);

    public abstract retrofit2.Call i1(com.yunke.common.net.request.ContactInfoBody p0);

    public abstract retrofit2.Call j(com.yunke.common.net.request.ChatGptBody p0);

    public abstract retrofit2.Call j0(com.yunke.common.net.request.SimpleBody p0);

    public abstract retrofit2.Call j1(com.yunke.common.net.request.WwCustomerBody p0);

    public abstract retrofit2.Call k(String p0, String p1, String p2, String p3);

    public abstract retrofit2.Call k0(com.yunke.common.net.request.EmptyBody p0);

    public abstract retrofit2.Call k1(com.yunke.common.net.request.material.PublishEventBody p0);

    public abstract retrofit2.Call l(String p0);

    public abstract retrofit2.Call l0(com.yunke.common.net.request.SendVerifyCodeBody p0);

    public abstract retrofit2.Call l1(com.yunke.common.net.request.EditSaleLableBody p0);

    public abstract retrofit2.Call m(com.yunke.common.net.request.MaterialInfoBody p0);

    public abstract retrofit2.Call m0();

    public abstract retrofit2.Call m1(com.yunke.common.net.request.SimpleBody p0);

    public abstract retrofit2.Call n(com.yunke.common.net.request.PageBody p0);

    public abstract retrofit2.Call n0(int p0);

    public abstract retrofit2.Call n1();

    public abstract retrofit2.Call o(com.yunke.common.net.request.TaskCloseBody p0);

    public abstract retrofit2.Call o0(com.yunke.common.net.request.CheckPhoneBody p0);

    public abstract retrofit2.Call o1(com.yunke.common.net.request.LoginBody p0);

    public abstract retrofit2.Call p(com.yunke.common.net.request.RepeatFriendBody p0);

    public abstract retrofit2.Call p0(okhttp3.RequestBody p0, okhttp3.RequestBody p1, okhttp3.RequestBody p2, okhttp3.RequestBody p3, java.util.List p4);

    public abstract retrofit2.Call p1();

    public abstract retrofit2.Call q(com.yunke.common.net.request.WakeupCusBody p0);

    public abstract retrofit2.Call q0(com.yunke.common.net.request.material.PublishEventBody p0);

    public abstract retrofit2.Call q1();

    public abstract retrofit2.Call r(int p0);

    public abstract retrofit2.Call r0(java.util.Map p0, okhttp3.MultipartBody$Part p1);

    public abstract retrofit2.Call r1(com.yunke.common.net.request.ResetPasswordBody p0);

    public abstract retrofit2.Call s();

    public abstract retrofit2.Call s0(com.yunke.repository.model.PostWechatInfoReceiverModel p0);

    public abstract retrofit2.Call s1();

    public abstract retrofit2.Call t(com.yunke.common.net.request.TimelineBody p0);

    public abstract retrofit2.Call t0(com.yunke.common.net.entity.PublishLabelGroupEntity p0);

    public abstract retrofit2.Call t1(String p0, String p1, okhttp3.MultipartBody$Part p2);

    public abstract retrofit2.Call u(com.yunke.common.net.request.SetCustomerLableBody p0);

    public abstract retrofit2.Call u0(com.yunke.common.net.request.material.MaterialLabelBody p0);

    public abstract retrofit2.Call u1(com.yunke.common.net.request.MyVoiceListBody p0);

    public abstract retrofit2.Call v(com.yunke.common.net.request.NewCustomersBody p0);

    public abstract retrofit2.Call v0(com.yunke.common.net.request.TaskKeyBody p0);

    public abstract retrofit2.Call v1(com.yunke.repository.model.FriendSendRecordModel p0);

    public abstract retrofit2.Call w(com.yunke.common.net.request.ResetPasswordBody p0);

    public abstract retrofit2.Call w0();

    public abstract retrofit2.Call x(com.yunke.common.net.request.WeWorkAutoFriendBody p0);

    public abstract retrofit2.Call x0(com.yunke.common.net.request.BatchNonVipFunctionStatusBody p0);

    public abstract retrofit2.Call y();

    public abstract retrofit2.Call y0(com.yunke.common.net.request.LoginBody p0);

    public abstract retrofit2.Call z(java.util.List p0);

    public abstract retrofit2.Call z0(com.yunke.common.net.request.OrderBody p0);
}

package glide.w_.a.f.g_;

import com.six.common.bean.EquipmentBean;
import com.six.common.bean.HuifuMiniappOrderStatusBean;
import com.six.common.bean.PayVipBean;
import com.six.common.bean.UserInfoBean;
import com.six.common.bean.VersionBean;
import com.six.common.bean.VipInfoBean;
import com.six.common.bean.VipProductBean2;
import com.six.common.bean.VipRetainBean;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.requestBean.EquipmentRequest;
import com.six.common.net.requestBean.PhoneLoginRequest;
import com.six.common.net.requestBean.WechatLoginRequest;
import com.six.common.net.requestBean.paymentVipRequest;
import glide.w_.a.m.c;
import java.util.List;
import java.util.Map;
import k.a.g;
import s.z.o;

/* compiled from: CommonModuleApi.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public interface a {
    public static final String a = "http://api.ycxj.top/common/api/agreement/toServerAccord?pid=" + glide.w_.a.b.a.c + "&productId=15&channel=" + c.n();
    public static final String b = "http://api.ycxj.top/common/api/agreement/toPrivatePolicy?pid=" + glide.w_.a.b.a.c + "&productId=15&channel=" + c.n();

    @o("common/api/main/open")
    g<BaseObjectResponse<EquipmentBean>> a(@s.z.a EquipmentRequest equipmentRequest);

    @o("common/api/project/getVipRetain")
    g<BaseObjectResponse<VipRetainBean>> b();

    @o("common/api/project/newGuoshen")
    g<BaseObjectResponse<String>> c();

    @o("common/api/project/getNewVersion")
    g<BaseObjectResponse<VersionBean>> d();

    @o("common/api/user/writeoff")
    g<BaseObjectResponse<Object>> e();

    @o("common/api/feedback/getFeedbackNoRead")
    g<BaseObjectResponse<String>> f();

    @o("common/api/pay/getPayUrl")
    g<BaseObjectResponse<PayVipBean>> g(@s.z.a paymentVipRequest paymentviprequest);

    @o("common/api/mobile/sendPhoneCode")
    g<BaseObjectResponse<Object>> h(@s.z.a PhoneLoginRequest phoneLoginRequest);

    @o("common/api/user/getUserVip")
    g<BaseObjectResponse<VipInfoBean>> i();

    @o("common/api/project/yc/getVipItemNew")
    g<BaseObjectResponse<List<VipProductBean2>>> j();

    @o("https://api.ycxj.top/common/api/pay/huifu/miniapp/status")
    g<BaseObjectResponse<HuifuMiniappOrderStatusBean>> k(@s.z.a Map<String, String> map);

    @o("common/api/weChat/login")
    g<BaseObjectResponse<UserInfoBean>> l(@s.z.a WechatLoginRequest wechatLoginRequest);
}

package glide.w_.a.f.g_;

import com.six.common.bean.WechatOpenIdBean;
import com.six.common.bean.WechatUserInfoBean;
import k.a.g;
import s.z.f;
import s.z.t;

/* compiled from: TencentService.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public interface b {
    @f("sns/oauth2/access_token")
    g<WechatOpenIdBean> a(@t("appid") String str, @t("secret") String str2, @t("code") String str3, @t("grant_type") String str4);

    @f("sns/userinfo")
    g<WechatUserInfoBean> b(@t("access_token") String str, @t("openid") String str2);
}

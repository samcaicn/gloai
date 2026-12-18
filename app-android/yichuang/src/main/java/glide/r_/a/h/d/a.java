package glide.r_.a.h.d;

import com.google.gson.JsonObject;
import com.luxin.yichuang.bean.ActivityNotifyBean;
import com.luxin.yichuang.bean.AddressInfoBean;
import com.luxin.yichuang.bean.BannerBean;
import com.luxin.yichuang.bean.CourseBean;
import com.luxin.yichuang.bean.CourseStudyBean;
import com.luxin.yichuang.bean.CxYqmBean;
import com.luxin.yichuang.bean.DaiLiShanInfo;
import com.luxin.yichuang.bean.EwmBean;
import com.luxin.yichuang.bean.FloatWindowBean;
import com.luxin.yichuang.bean.ForegroundBean;
import com.luxin.yichuang.bean.ForegroundPageBean;
import com.luxin.yichuang.bean.GameFileBean;
import com.luxin.yichuang.bean.GameInfoBean;
import com.luxin.yichuang.bean.HbCjBean;
import com.luxin.yichuang.bean.HbCjDetailsBean;
import com.luxin.yichuang.bean.HomeVideoBean;
import com.luxin.yichuang.bean.HomeZbExampleBean;
import com.luxin.yichuang.bean.InvitationInfoBean;
import com.luxin.yichuang.bean.KeFuConfigInfoBean;
import com.luxin.yichuang.bean.KsUserInfoBean;
import com.luxin.yichuang.bean.LeadBean;
import com.luxin.yichuang.bean.LinkPromotionBean;
import com.luxin.yichuang.bean.LiveDrainageBean;
import com.luxin.yichuang.bean.LiveTaibenBean;
import com.luxin.yichuang.bean.LiveTaibenListBean;
import com.luxin.yichuang.bean.LiveThemeBean;
import com.luxin.yichuang.bean.LiveThemePageBean;
import com.luxin.yichuang.bean.LiveUseVipBean;
import com.luxin.yichuang.bean.LiveWordsTypeBean;
import com.luxin.yichuang.bean.MainNoticeBean;
import com.luxin.yichuang.bean.MaterialHotListBean;
import com.luxin.yichuang.bean.MaterialItemBean;
import com.luxin.yichuang.bean.NoticeBean;
import com.luxin.yichuang.bean.OrderBean;
import com.luxin.yichuang.bean.PayTgBean;
import com.luxin.yichuang.bean.PendantBean;
import com.luxin.yichuang.bean.PendantBeanTitle;
import com.luxin.yichuang.bean.PhotoNetBean;
import com.luxin.yichuang.bean.PromotionalMaterialsBean;
import com.luxin.yichuang.bean.PtVipBean;
import com.luxin.yichuang.bean.PtkListBean;
import com.luxin.yichuang.bean.RegisterCodeInfoBean;
import com.luxin.yichuang.bean.ScPtVipJhmBean;
import com.luxin.yichuang.bean.ScPtVipJhmUseInfoBean;
import com.luxin.yichuang.bean.SceneShootTypeBean;
import com.luxin.yichuang.bean.ServiceQRBean;
import com.luxin.yichuang.bean.ShouQuanInfoBean;
import com.luxin.yichuang.bean.SoundEffectBean;
import com.luxin.yichuang.bean.TdScAuthUserBean;
import com.luxin.yichuang.bean.TdScBuyTdzBean;
import com.luxin.yichuang.bean.TdScLimitBean;
import com.luxin.yichuang.bean.TdScPackBean;
import com.luxin.yichuang.bean.TdzInfoBean;
import com.luxin.yichuang.bean.TdzPayScBean;
import com.luxin.yichuang.bean.TgCjDetailsBean;
import com.luxin.yichuang.bean.TgCjGjMainDetailsBean;
import com.luxin.yichuang.bean.TgCjzMainDetailsBean;
import com.luxin.yichuang.bean.TgCountBean;
import com.luxin.yichuang.bean.TgGjDetailsBean;
import com.luxin.yichuang.bean.TgScAllBean;
import com.luxin.yichuang.bean.TgScGzBean;
import com.luxin.yichuang.bean.TgScMainBean;
import com.luxin.yichuang.bean.TgVipBean;
import com.luxin.yichuang.bean.ThemeBgNumBean;
import com.luxin.yichuang.bean.TkmBean;
import com.luxin.yichuang.bean.UpTdscBean;
import com.luxin.yichuang.bean.UpUserBean;
import com.luxin.yichuang.bean.UseCjBean;
import com.luxin.yichuang.bean.UseCjDetailBean;
import com.luxin.yichuang.bean.VipFunctionBean;
import com.luxin.yichuang.bean.VipTopQy;
import com.luxin.yichuang.bean.XnZbInfoBean;
import com.luxin.yichuang.bean.XnZbUserBean;
import com.luxin.yichuang.bean.ZbReservationBean;
import com.luxin.yichuang.net.requestBean.CommonRequest;
import com.luxin.yichuang.net.requestBean.HomeZbExampleRequest;
import com.luxin.yichuang.net.requestBean.KsGetTokenByCodeRequest;
import com.luxin.yichuang.net.requestBean.LinkPromotionRequest;
import com.luxin.yichuang.net.requestBean.LiveTaibenRequest;
import com.luxin.yichuang.net.requestBean.MaterialDetarialsRequest;
import com.luxin.yichuang.net.requestBean.MaterialListRequest;
import com.luxin.yichuang.net.requestBean.MaterialSearchRequest;
import com.luxin.yichuang.net.requestBean.SYLoginRequest;
import com.luxin.yichuang.net.requestBean.ServiceQRRequest;
import com.luxin.yichuang.net.requestBean.SetTimeOutBean;
import com.luxin.yichuang.net.requestBean.TdScAuthRequestBean;
import com.luxin.yichuang.net.requestBean.TdScRequest;
import com.luxin.yichuang.net.requestBean.TdzZtRequest;
import com.luxin.yichuang.net.requestBean.TgScRequest;
import com.luxin.yichuang.net.requestBean.UseCdkRequest;
import com.luxin.yichuang.net.requestBean.WechatBindRequest;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.six.common.bean.PayVipBean2;
import com.six.common.bean.UserInfoBean;
import com.six.common.bean.UserOneBean;
import com.six.common.bean.VipProductBean2;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.requestBean.PhoneLoginRequest;
import java.util.List;
import k.a.g;
import o.d0;
import s.z.f;
import s.z.l;
import s.z.o;
import s.z.q;
import s.z.t;

/* compiled from: LiveBoxModuleApi.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public interface a {
    @o("yc/api/teamTopic/getAgentTeamTopic1")
    g<BaseObjectResponse<List<LiveThemeBean>>> A();

    @o("yc/api/material/topicByVip2")
    g<BaseObjectResponse<List<LiveThemeBean>>> A0(@s.z.a CommonRequest commonRequest);

    @o("yc/api/userTopic/ortherGuajian")
    g<BaseObjectResponse<List<TgScMainBean>>> A1(@s.z.a TgScRequest tgScRequest);

    @o("yc/api/userTopic/followList")
    g<BaseObjectResponse<List<TgScGzBean>>> A2();

    @o("yc/api/orTher/xiaboUpload")
    g<BaseObjectResponse<Object>> B(@s.z.a TgScRequest tgScRequest);

    @o("common/api/user/updateHead")
    g<BaseObjectResponse<Object>> B0(@s.z.a WechatBindRequest wechatBindRequest);

    @o("yc/api/userTopic/allType")
    g<BaseObjectResponse<List<TgScMainBean>>> B1();

    @f("yc/api/script/isVip")
    g<BaseObjectResponse<LiveUseVipBean>> B2(@t("userId") int i);

    @o("yc/api/pendant/search")
    g<BaseObjectResponse<List<PendantBean.ListDTO>>> C(@s.z.a CommonRequest commonRequest);

    @o("yc/api/pendant/getNewestPendantList")
    g<BaseObjectResponse<PendantBean>> C0(@s.z.a CommonRequest commonRequest);

    @o("yc/api/userTopic/allGuajianPage")
    g<BaseObjectResponse<TgScAllBean>> C1(@s.z.a TgScRequest tgScRequest);

    @o("yc/api/pendant/getTypeList")
    g<BaseObjectResponse<List<PendantBeanTitle>>> C2();

    @o("common/api/user/isUpdate")
    g<BaseObjectResponse<Integer>> D();

    @o("common/api/cdk/cdkUseDetail")
    g<BaseObjectResponse<ScPtVipJhmUseInfoBean>> D0(@s.z.a PhoneLoginRequest phoneLoginRequest);

    @o("yc/api/homePage/getIndustryList")
    g<BaseObjectResponse<List<MaterialHotListBean.MaterialTypesBean>>> D1();

    @o("yc/api/pay/goodsList")
    g<BaseObjectResponse<List<VipProductBean2>>> D2();

    @o("yc/api/shouyeShipin/title1")
    g<BaseObjectResponse<String>> E();

    @o("yc/api/orTher/getYouxiConfig")
    g<BaseObjectResponse<List<GameInfoBean>>> E0();

    @o("yc/api/notice/getNotice")
    g<BaseObjectResponse<List<NoticeBean>>> E1();

    @o("yc/api/material/getMaterialInfo")
    g<BaseObjectResponse<MaterialHotListBean.HotListBean>> E2(@s.z.a MaterialDetarialsRequest materialDetarialsRequest);

    @o("yc/api/userTopic/toDetail")
    g<BaseObjectResponse<TgGjDetailsBean>> F(@s.z.a TdzZtRequest tdzZtRequest);

    @o("yc/api/course/getConfig")
    g<BaseObjectResponse<JsonObject>> F0(@s.z.a CommonRequest commonRequest);

    @o("yc/api/userMaterial/uploadGuanfang")
    @l
    g<BaseObjectResponse<String>> F1(@q d0.b bVar, @t("type") int i, @t("userId") String str);

    @o("yc/api/peixunYuyue/detail")
    g<BaseObjectResponse<ZbReservationBean>> F2(@s.z.a CommonRequest commonRequest);

    @o("yc/api/homePage/detail")
    g<BaseObjectResponse<UseCjDetailBean>> G(@s.z.a LinkPromotionRequest linkPromotionRequest);

    @o("yc/api/userTopic/updateProtect")
    g<BaseObjectResponse<Object>> G0(@s.z.a CommonRequest commonRequest);

    @o("common/api/promotion/getContentInfo")
    g<BaseObjectResponse<LinkPromotionBean>> G1(@s.z.a LinkPromotionRequest linkPromotionRequest);

    @o("yc/api/teamTopic/isLimit")
    g<BaseObjectResponse<TdScLimitBean>> G2(@s.z.a TdScRequest tdScRequest);

    @o("yc/api/teamTopic/getOtherTeamTopic1")
    g<BaseObjectResponse<List<LiveThemeBean>>> H(@s.z.a TdzZtRequest tdzZtRequest);

    @o("yc/api/orTher/funtionLimit")
    g<BaseObjectResponse<List<VipFunctionBean>>> H0();

    @o("yc/api/shouyeShipin/shouye")
    g<BaseObjectResponse<List<HomeVideoBean>>> H1();

    @o("yc/api/userMaterial/uploadFile1")
    @l
    g<BaseObjectResponse<String>> H2(@q d0.b bVar, @t("type") int i, @t("userId") String str);

    @o("common/api/promotion/getLead")
    g<BaseObjectResponse<LeadBean>> I();

    @o("yc/api/material/topicOne")
    g<BaseObjectResponse<LiveThemeBean>> I0();

    @o("yc/api/userTopic/allByUser")
    g<BaseObjectResponse<List<TgScMainBean>>> I1(@s.z.a TgScRequest tgScRequest);

    @o("yc/api/config/banner")
    g<BaseObjectResponse<List<BannerBean>>> I2();

    @o("yc/api/teamTopic/bianpaiAuth")
    g<BaseObjectResponse<Integer>> J();

    @o("common/api/user/getUserByPhone")
    g<BaseObjectResponse<ShouQuanInfoBean>> J0(@s.z.a TdScAuthRequestBean tdScAuthRequestBean);

    @o("yc/api/teamTopic/bianPaiZhuti")
    g<BaseObjectResponse<String>> J1(@s.z.a TemplateEntity templateEntity);

    @o("yc/api/peixunYuyue/getErweima")
    g<BaseObjectResponse<EwmBean>> J2();

    @o("yc/api/peixunYuyue/list")
    g<BaseObjectResponse<List<ZbReservationBean>>> K();

    @o("yc/api/material/bianPaiBackground")
    g<BaseObjectResponse<String>> K0(@s.z.a BgBean bgBean);

    @o("yc/api/pai/report")
    g<BaseObjectResponse<LiveThemeBean>> K1(@s.z.a MaterialListRequest materialListRequest);

    @o("yc/api/material/getNewestTopicList2")
    g<BaseObjectResponse<LiveThemePageBean>> K2(@s.z.a CommonRequest commonRequest);

    @o("yc/api/material/getTopicType")
    g<BaseObjectResponse<List<MaterialHotListBean.MaterialTypesBean>>> L();

    @o("yc/api/teamTopic2/addFengCai")
    g<BaseObjectResponse<Object>> L0(@s.z.a TdScRequest tdScRequest);

    @o("yc/api/orTher/kaiboUpload")
    g<BaseObjectResponse<Object>> L1(@s.z.a TgScRequest tgScRequest);

    @o("common/api/cdk/cdkList")
    g<BaseObjectResponse<List<ScPtVipJhmBean>>> L2();

    @o("yc/api/pai/zuijin")
    g<BaseObjectResponse<List<PtkListBean>>> M(@s.z.a MaterialListRequest materialListRequest);

    @o("yc/api/userMaterial/uploadMaterial")
    @l
    g<BaseObjectResponse<String>> M0(@q d0.b bVar, @t("userId") String str, @t("picUrl") String str2);

    @o("yc/api/course/getRelationCourse")
    g<BaseObjectResponse<CourseStudyBean>> M1(@s.z.a LinkPromotionRequest linkPromotionRequest);

    @o("common/api/mobile/updatePwd")
    g<BaseObjectResponse<String>> M2(@s.z.a SYLoginRequest sYLoginRequest);

    @o("yc/api/userTopic/saveTopic")
    g<BaseObjectResponse<String>> N(@s.z.a TemplateEntity templateEntity);

    @o("yc/api/orTher/getYouxiFile")
    g<BaseObjectResponse<GameFileBean>> N0();

    @o("yc/api/kuaiShou/getToken")
    g<BaseObjectResponse<KsUserInfoBean>> N1(@s.z.a KsGetTokenByCodeRequest ksGetTokenByCodeRequest);

    @o("common/api/project/getActive")
    g<BaseObjectResponse<List<ActivityNotifyBean>>> N2();

    @o("common/api/cdk/updateStatus")
    g<BaseObjectResponse<String>> O(@s.z.a PhoneLoginRequest phoneLoginRequest);

    @o("yc/api/userTopic/selectCount")
    g<BaseObjectResponse<TgCountBean>> O0();

    @o("common/api/user/updateCode")
    g<BaseObjectResponse<Integer>> O1(@s.z.a PhoneLoginRequest phoneLoginRequest);

    @o("yc/api/teamTopic2/teamPack1")
    g<BaseObjectResponse<List<TdScPackBean>>> O2();

    @o("yc/api/teamTopic2/getTimeOut")
    g<BaseObjectResponse<SetTimeOutBean>> P();

    @o("yc/api/userAuth/getAuthList")
    g<BaseObjectResponse<List<TdScAuthUserBean>>> P0();

    @o("yc/api/homePage/getCourseTypeList")
    g<BaseObjectResponse<List<MaterialHotListBean.MaterialTypesBean>>> P1(@s.z.a HomeZbExampleRequest homeZbExampleRequest);

    @o("yc/api/config/getKf")
    g<BaseObjectResponse<ServiceQRBean>> P2();

    @o("common/api/mobile/isRegister")
    g<BaseObjectResponse<RegisterCodeInfoBean>> Q(@s.z.a SYLoginRequest sYLoginRequest);

    @f("yc/api/script/getUserScriptById")
    g<BaseObjectResponse<LiveTaibenBean>> Q0(@t("id") int i);

    @o("yc/api/pay/updateAddress")
    g<BaseObjectResponse<Object>> Q1(@s.z.a LinkPromotionRequest linkPromotionRequest);

    @o("yc/api/user/isTanChuang")
    g<BaseObjectResponse<Boolean>> Q2();

    @o("yc/api/teamTopic/setTopicAuth")
    g<BaseObjectResponse<Object>> R(@s.z.a CommonRequest commonRequest);

    @o("yc/api/teamTopic2/index")
    g<BaseObjectResponse<List<TdzInfoBean>>> R0(@s.z.a TdScRequest tdScRequest);

    @o("yc/api/config/teGong")
    g<BaseObjectResponse<TgVipBean>> R1();

    @o("yc/api/userTopic/submitEdti")
    g<BaseObjectResponse<String>> R2(@s.z.a TdzZtRequest tdzZtRequest);

    @o("yc/api/teamTopic/setTopicIsShow")
    g<BaseObjectResponse<Object>> S(@s.z.a CommonRequest commonRequest);

    @o("yc/api/script/getWordsType")
    g<BaseObjectResponse<List<LiveWordsTypeBean>>> S0();

    @o("yc/api/homePage/index")
    g<BaseObjectResponse<List<UseCjBean>>> S1();

    @o("yc/api/userTopic/info")
    g<BaseObjectResponse<TgScGzBean>> S2(@s.z.a TgScRequest tgScRequest);

    @o("yc/api/userTopic/saveChangJing")
    g<BaseObjectResponse<String>> T(@s.z.a BgBean bgBean);

    @o("common/api/user/discountCode")
    g<BaseObjectResponse<CxYqmBean>> T0(@s.z.a PhoneLoginRequest phoneLoginRequest);

    @o("yc/api/teamTopic2/delFengCai")
    g<BaseObjectResponse<Object>> T1(@s.z.a TdScRequest tdScRequest);

    @o("yc/api/config/getVoiceList")
    g<BaseObjectResponse<List<SoundEffectBean>>> T2();

    @o("yc/api/teamTopic/sortTopic ")
    g<BaseObjectResponse<Object>> U(@s.z.a CommonRequest commonRequest);

    @o("yc/api/material/meterialByVip")
    g<BaseObjectResponse<MaterialItemBean>> U0(@s.z.a CommonRequest commonRequest);

    @o("yc/api/hotChangJing/detail")
    g<BaseObjectResponse<HbCjDetailsBean>> U1(@s.z.a CommonRequest commonRequest);

    @o("yc/api/teamTopic/getMyTeamTopic")
    g<BaseObjectResponse<List<LiveThemeBean>>> U2();

    @o("common/api/mobile/useCdk")
    g<BaseObjectResponse<Integer>> V();

    @o("yc/api/agent/agentLaunchPage")
    g<BaseObjectResponse<String>> V0();

    @o("yc/api/userTopic/updateStatus")
    g<BaseObjectResponse<Object>> V1(@s.z.a TdzZtRequest tdzZtRequest);

    @o("yc/api/pay/goodsDetail")
    g<BaseObjectResponse<VipProductBean2>> V2(@s.z.a LinkPromotionRequest linkPromotionRequest);

    @o("yc/api/teamTopic/getMyTeamTopic1")
    g<BaseObjectResponse<List<LiveThemeBean>>> W();

    @o("yc/api/shouyeShipin/edit")
    g<BaseObjectResponse<HomeVideoBean>> W0(@s.z.a LinkPromotionRequest linkPromotionRequest);

    @o("common/api/project/getSuspensionWindow")
    g<BaseObjectResponse<FloatWindowBean>> W1();

    @o("yc/api/material/getMaterialList")
    g<BaseObjectResponse<MaterialItemBean>> W2(@s.z.a MaterialListRequest materialListRequest);

    @o("yc/api/teamTopic2/zhuboInfo")
    g<BaseObjectResponse<TdzInfoBean>> X(@s.z.a TdScRequest tdScRequest);

    @o("yc/api/pai/changjingzuDetail")
    g<BaseObjectResponse<LiveThemeBean>> X0(@s.z.a MaterialListRequest materialListRequest);

    @o("yc/api/team/myUpUser")
    g<BaseObjectResponse<UpUserBean>> X1();

    @o("yc/api/userTopic/yiGouSucai")
    g<BaseObjectResponse<List<TgScMainBean>>> X2(@s.z.a TdzZtRequest tdzZtRequest);

    @o("common/api/cdk/cdkListIsYongjiu")
    g<BaseObjectResponse<List<ScPtVipJhmBean>>> Y();

    @f("yc/api/script/delUserScript")
    g<BaseObjectResponse<Object>> Y0(@t("id") int i);

    @o("yc/api/script/getLiveScript")
    g<BaseObjectResponse<LiveTaibenListBean>> Y1(@s.z.a LiveTaibenRequest liveTaibenRequest);

    @o("yc/api/userTopic/del")
    g<BaseObjectResponse<Object>> Z(@s.z.a TdzZtRequest tdzZtRequest);

    @o("yc/api/kuaiShou/delUserToken")
    g<BaseObjectResponse<String>> Z0();

    @o("common/api/project/getPuTongVip")
    g<BaseObjectResponse<VipProductBean2>> Z1();

    @o("yc/api/teamTopic/isFromAgent")
    g<BaseObjectResponse<DaiLiShanInfo>> a();

    @o("yc/api/user/limitCount")
    g<BaseObjectResponse<ThemeBgNumBean>> a0(@s.z.a CommonRequest commonRequest);

    @o("yc/api/pai/type")
    g<BaseObjectResponse<List<SceneShootTypeBean>>> a1();

    @o("yc/api/material/getTopicList2")
    g<BaseObjectResponse<List<LiveThemeBean>>> a2(@s.z.a CommonRequest commonRequest);

    @o("common/api/cdk/customCdk")
    g<BaseObjectResponse<String>> b(@s.z.a PhoneLoginRequest phoneLoginRequest);

    @o("yc/api/teamTopic/checkFile")
    g<BaseObjectResponse<List<String>>> b0(@s.z.a TdScRequest tdScRequest);

    @o("yc/api/script/saveOrUpdateScript")
    g<BaseObjectResponse<Integer>> b1(@s.z.a LiveTaibenBean liveTaibenBean);

    @o("yc/api/team/mainNotice")
    g<BaseObjectResponse<String>> b2();

    @o("yc/api/question/putQuestion")
    g<BaseObjectResponse<XnZbInfoBean>> c(@s.z.a LinkPromotionRequest linkPromotionRequest);

    @o("yc/api/teamTopic2/upTiyan")
    g<BaseObjectResponse<Object>> c0(@s.z.a TdScRequest tdScRequest);

    @o("yc/api/tuiguangSucai/list")
    g<BaseObjectResponse<PromotionalMaterialsBean>> c1(@s.z.a CommonRequest commonRequest);

    @o("common/api/promotion/getOneLevelPartner")
    g<BaseObjectResponse<LiveDrainageBean>> c2();

    @o("yc/api/notice/getMainNotice")
    g<BaseObjectResponse<List<MainNoticeBean>>> d();

    @o("common/api/weChat/bind")
    g<BaseObjectResponse<UserInfoBean>> d0(@s.z.a WechatBindRequest wechatBindRequest);

    @o("yc/api/pay/payOrder")
    g<BaseObjectResponse<PayVipBean2>> d1(@s.z.a LinkPromotionRequest linkPromotionRequest);

    @o("yc/api/pay/orderDetail")
    g<BaseObjectResponse<OrderBean>> d2(@s.z.a LinkPromotionRequest linkPromotionRequest);

    @o("yc/api/teamTopic2/receive")
    g<BaseObjectResponse<String>> e();

    @o("yc/api/pay/delAddress")
    g<BaseObjectResponse<Object>> e0(@s.z.a LinkPromotionRequest linkPromotionRequest);

    @o("yc/api/peixunYuyue/saveErweima")
    g<BaseObjectResponse<Object>> e1(@s.z.a TdzZtRequest tdzZtRequest);

    @o("yc/api/config/upLive")
    g<BaseObjectResponse<Object>> e2(@s.z.a CommonRequest commonRequest);

    @o("yc/api/teamTopic/isFromAgent1")
    g<BaseObjectResponse<DaiLiShanInfo>> f();

    @o("yc/api/userTopic/myGuajian")
    g<BaseObjectResponse<List<TgScMainBean>>> f0();

    @o("yc/api/userAuth/updateAuthStatus")
    g<BaseObjectResponse<Object>> f1(@s.z.a TdScAuthRequestBean tdScAuthRequestBean);

    @o("yc/api/homePage/getSceneList")
    g<BaseObjectResponse<List<HomeZbExampleBean>>> f2(@s.z.a HomeZbExampleRequest homeZbExampleRequest);

    @o("yc/api/pay/setAddressDefault")
    g<BaseObjectResponse<Object>> g(@s.z.a LinkPromotionRequest linkPromotionRequest);

    @o("yc/api/shouyeShipin/getUsers")
    g<BaseObjectResponse<XnZbUserBean>> g0();

    @o("yc/api/peixunYuyue/erweimaTanChuang")
    g<BaseObjectResponse<EwmBean>> g1();

    @o("yc/api/teamTopic/isLimi")
    g<BaseObjectResponse<Boolean>> g2();

    @o("yc/api/pendant/getPendantList")
    g<BaseObjectResponse<PendantBean>> h(@s.z.a MaterialListRequest materialListRequest);

    @o("yc/api/userTopic/shouyePage")
    g<BaseObjectResponse<TgScAllBean>> h0(@s.z.a TgScRequest tgScRequest);

    @o("yc/api/config/getConfig")
    g<BaseObjectResponse<PtVipBean>> h1(@s.z.a PtVipBean ptVipBean);

    @o("yc/api/userTopic/noShen")
    g<BaseObjectResponse<List<TgScMainBean>>> h2(@s.z.a TdzZtRequest tdzZtRequest);

    @o("yc/api/userFunction/getUserFunctionList")
    g<BaseObjectResponse<List<VipTopQy>>> i();

    @o("yc/api/material/getNewestMaterialList")
    g<BaseObjectResponse<MaterialItemBean>> i0(@s.z.a CommonRequest commonRequest);

    @o("yc/api/userTopic/banner")
    g<BaseObjectResponse<List<BannerBean>>> i1();

    @o("common/api/user/yc/getUserInfo")
    g<BaseObjectResponse<UserOneBean>> i2();

    @o("yc/api/teamTopic/teamTopicDetail")
    g<BaseObjectResponse<LiveThemeBean>> j(@s.z.a TdzZtRequest tdzZtRequest);

    @o("common/api/mobile/login")
    g<BaseObjectResponse<UserInfoBean>> j0(@s.z.a SYLoginRequest sYLoginRequest);

    @o("yc/api/teamTopic2/upName")
    g<BaseObjectResponse<TdScBuyTdzBean>> j1();

    @o("yc/api/userTopic/myChangjing")
    g<BaseObjectResponse<List<TgScMainBean>>> j2();

    @o("yc/api/userTopic/toEdti")
    g<BaseObjectResponse<TgCjGjMainDetailsBean>> k(@s.z.a TdzZtRequest tdzZtRequest);

    @o("yc/api/userTopic/allChangjingPage")
    g<BaseObjectResponse<TgScAllBean>> k0(@s.z.a TgScRequest tgScRequest);

    @o("common/api/mobile/getUpUser")
    g<BaseObjectResponse<InvitationInfoBean>> k1();

    @o("yc/api/pai/changjinDetail")
    g<BaseObjectResponse<MaterialHotListBean.HotListBean>> k2(@s.z.a MaterialListRequest materialListRequest);

    @o("yc/api/teamTopic/removeTopic")
    g<BaseObjectResponse<Object>> l(@s.z.a CommonRequest commonRequest);

    @o("yc/api/material/searchMaterial")
    g<BaseObjectResponse<List<MaterialHotListBean.HotListBean>>> l0(@s.z.a MaterialSearchRequest materialSearchRequest);

    @o("yc/api/userTopic/saveGuaJian")
    g<BaseObjectResponse<String>> l1(@s.z.a PendantCustomEntity pendantCustomEntity);

    @o("yc/api/shouyeShipin/isTan")
    g<BaseObjectResponse<Integer>> l2();

    @o("yc/api/peixunYuyue/myTingkeMa")
    g<BaseObjectResponse<List<TkmBean>>> m();

    @o("yc/api/userTopic/toEdti")
    g<BaseObjectResponse<TgCjzMainDetailsBean>> m0(@s.z.a TdzZtRequest tdzZtRequest);

    @o("common/api/mobile/invitation")
    g<BaseObjectResponse<InvitationInfoBean>> m1(@s.z.a CommonRequest commonRequest);

    @o("yc/api/config/get53Kf")
    g<BaseObjectResponse<KeFuConfigInfoBean>> m2();

    @o("yc/api/material/getSearchTopic2")
    g<BaseObjectResponse<List<LiveThemeBean>>> n(@s.z.a MaterialSearchRequest materialSearchRequest);

    @o("yc/api/material/detailTopic")
    g<BaseObjectResponse<LiveThemeBean>> n0(@s.z.a TdzZtRequest tdzZtRequest);

    @o("yc/api/userMaterial/getMaterialList")
    g<BaseObjectResponse<PhotoNetBean>> n1(@s.z.a CommonRequest commonRequest);

    @o("common/api/promotion/getShareInfo")
    g<BaseObjectResponse<LinkPromotionBean>> n2(@s.z.a LinkPromotionRequest linkPromotionRequest);

    @o("yc/api/material/bianPaiZhuti")
    g<BaseObjectResponse<String>> o(@s.z.a TemplateEntity templateEntity);

    @o("yc/api/material/downloadCount")
    g<BaseObjectResponse<Object>> o0(@s.z.a CommonRequest commonRequest);

    @o("yc/api/material/getHotTopicList2")
    g<BaseObjectResponse<List<LiveThemeBean>>> o1();

    @o("yc/api/userAuth/addAuth")
    g<BaseObjectResponse<Integer>> o2(@s.z.a TdScAuthRequestBean tdScAuthRequestBean);

    @o("yc/api/pai/list")
    g<BaseObjectResponse<List<PtkListBean>>> p(@s.z.a MaterialListRequest materialListRequest);

    @o("yc/api/teamTopic2/upAuth")
    g<BaseObjectResponse<UpTdscBean>> p0();

    @o("yc/api/userAuth/getAuthUser")
    g<BaseObjectResponse<List<TdScBuyTdzBean.SellerNameDTO>>> p1();

    @o("yc/api/userTopic/recentUpdatePage")
    g<BaseObjectResponse<TgScAllBean>> p2(@s.z.a TgScRequest tgScRequest);

    @o("yc/api/config/getConfigsKey")
    g<BaseObjectResponse<List<PtVipBean>>> q(@s.z.a PtVipBean ptVipBean);

    @o("yc/api/pay/getUserAddress")
    g<BaseObjectResponse<List<AddressInfoBean>>> q0();

    @o("yc/api/material/bianPaiUser")
    g<BaseObjectResponse<Integer>> q1();

    @o("yc/api/userBeauty/getSwitch")
    g<BaseObjectResponse<Integer>> q2();

    @o("yc/api/kuaiShou/getUserToken")
    g<BaseObjectResponse<KsUserInfoBean>> r();

    @o("yc/api/userTopic/ortherTopic")
    g<BaseObjectResponse<List<TgScMainBean>>> r0(@s.z.a TgScRequest tgScRequest);

    @o("yc/api/userTopic/addFollow")
    g<BaseObjectResponse<Object>> r1(@s.z.a TgScRequest tgScRequest);

    @o("common/api/pay/h5/useCdk")
    g<BaseObjectResponse<Object>> r2(@s.z.a UseCdkRequest useCdkRequest);

    @o("yc/api/teamTopic2/editJianJie")
    g<BaseObjectResponse<Object>> s(@s.z.a TdScRequest tdScRequest);

    @o("common/api/cdk/activeCdk")
    g<BaseObjectResponse<String>> s0(@s.z.a PhoneLoginRequest phoneLoginRequest);

    @o("yc/api/userTopic/toDetail")
    g<BaseObjectResponse<LiveThemeBean>> s1(@s.z.a TdzZtRequest tdzZtRequest);

    @o("yc/api/teamTopic2/teamPack2")
    g<BaseObjectResponse<List<TdScPackBean>>> s2();

    @o("yc/api/material/getHotFores")
    g<BaseObjectResponse<ForegroundBean>> t();

    @o("yc/api/teamTopic2/myTeamPack")
    g<BaseObjectResponse<TdScPackBean>> t0();

    @o("common/api/mobile/checkCode")
    g<BaseObjectResponse<Object>> t1(@s.z.a SYLoginRequest sYLoginRequest);

    @o("yc/api/peixunYuyue/tanWeixin")
    g<BaseObjectResponse<Integer>> t2();

    @o("yc/api/teamTopic2/payInfo")
    g<BaseObjectResponse<List<TdzPayScBean>>> u(@s.z.a TdScRequest tdScRequest);

    @o("yc/api/homePage/getCourseList")
    g<BaseObjectResponse<List<HomeZbExampleBean>>> u0(@s.z.a HomeZbExampleRequest homeZbExampleRequest);

    @o("yc/api/hotChangJing/list")
    g<BaseObjectResponse<List<HbCjBean>>> u1();

    @o("yc/api/userTopic/toDetail")
    g<BaseObjectResponse<TgCjDetailsBean>> u2(@s.z.a TdzZtRequest tdzZtRequest);

    @o("yc/api/tuiguangSucai/copy")
    g<BaseObjectResponse<String>> v();

    @o("yc/api/userTopic/allTopicPage")
    g<BaseObjectResponse<TgScAllBean>> v0(@s.z.a TgScRequest tgScRequest);

    @o("common/api/cdk/generateCdk")
    g<BaseObjectResponse<String>> v1(@s.z.a PhoneLoginRequest phoneLoginRequest);

    @o("yc/api/material/getFores")
    g<BaseObjectResponse<ForegroundPageBean>> v2(@s.z.a CommonRequest commonRequest);

    @o("yc/api/script/getUserScript")
    g<BaseObjectResponse<LiveTaibenListBean>> w(@s.z.a LiveTaibenRequest liveTaibenRequest);

    @o("yc/api/userTopic/myTopic")
    g<BaseObjectResponse<List<TgScMainBean>>> w0();

    @o("yc/api/pay/payTopicOrder")
    g<BaseObjectResponse<PayTgBean>> w1(@s.z.a TdzZtRequest tdzZtRequest);

    @o("yc/api/teamTopic2/setTimeOut")
    g<BaseObjectResponse<String>> w2(@s.z.a SetTimeOutBean setTimeOutBean);

    @o("yc/api/course/getOneCourse")
    g<BaseObjectResponse<CourseStudyBean>> x(@s.z.a LinkPromotionRequest linkPromotionRequest);

    @o("yc/api/course/getCourseByKey")
    g<BaseObjectResponse<CourseBean>> x0(@s.z.a CommonRequest commonRequest);

    @o("yc/api/pay/orderList")
    g<BaseObjectResponse<List<OrderBean>>> x1();

    @o("yc/api/userTopic/delFollow")
    g<BaseObjectResponse<Object>> x2(@s.z.a TgScRequest tgScRequest);

    @o("common/api/cdk/selectCdk")
    g<BaseObjectResponse<Boolean>> y(@s.z.a PhoneLoginRequest phoneLoginRequest);

    @o("yc/api/peixunYuyue/updateErweimaKaiguan")
    g<BaseObjectResponse<Object>> y0(@s.z.a TdzZtRequest tdzZtRequest);

    @o("yc/api/material/getHotList")
    g<BaseObjectResponse<MaterialHotListBean>> y1(@s.z.a CommonRequest commonRequest);

    @o("common/api/cdk/updateRemark")
    g<BaseObjectResponse<String>> y2(@s.z.a PhoneLoginRequest phoneLoginRequest);

    @o("common/api/promotion/getFWH")
    g<BaseObjectResponse<ServiceQRBean>> z(@s.z.a ServiceQRRequest serviceQRRequest);

    @o("yc/api/pay/addUserAddress")
    g<BaseObjectResponse<AddressInfoBean>> z0(@s.z.a LinkPromotionRequest linkPromotionRequest);

    @o("common/api/user/updateName")
    g<BaseObjectResponse<Object>> z1(@s.z.a WechatBindRequest wechatBindRequest);

    @o("yc/api/userTopic/ortherChangjing")
    g<BaseObjectResponse<List<TgScMainBean>>> z2(@s.z.a TgScRequest tgScRequest);
}

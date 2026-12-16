package com.bytedance.android.livesdk.config;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* compiled from: InternalPhoneNumberAuthContentConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b#\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001e\u0010\f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001e\u0010\u000f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001e\u0010\u0012\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001e\u0010\u0015\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\u001e\u0010\u0018\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR\u001e\u0010\u001b\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR\u001e\u0010\u001e\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\bR\u001e\u0010!\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0006\"\u0004\b#\u0010\bR\u001e\u0010$\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0006\"\u0004\b&\u0010\b¨\u0006'"}, d2 = {"Lcom/bytedance/android/livesdk/config/InternalPhoneNumberAuthContentConfig;", "", "()V", "confirmButtonText", "", "getConfirmButtonText", "()Ljava/lang/String;", "setConfirmButtonText", "(Ljava/lang/String;)V", "dialogContentTemplate", "getDialogContentTemplate", "setDialogContentTemplate", "linkText", "getLinkText", "setLinkText", "mobileAgreement", "getMobileAgreement", "setMobileAgreement", "mobileAgreementName", "getMobileAgreementName", "setMobileAgreementName", "privacyPolicyName", "getPrivacyPolicyName", "setPrivacyPolicyName", "telecomAgreement", "getTelecomAgreement", "setTelecomAgreement", "telecomAgreementName", "getTelecomAgreementName", "setTelecomAgreementName", "unicomAgreement", "getUnicomAgreement", "setUnicomAgreement", "unicomAgreementName", "getUnicomAgreementName", "setUnicomAgreementName", "userAgreementName", "getUserAgreementName", "setUserAgreementName", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.config.o, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class InternalPhoneNumberAuthContentConfig {

    @SerializedName("user_agreement_name")
    private String a = "用户协议";

    @SerializedName("privacy_policy_name")
    private String b = "隐私政策";

    @SerializedName("confirm_button_text")
    private String c = "授权本号码登陆抖音";

    @SerializedName("link_text")
    private String d = "授权即表示已阅读并同意 用户协议 和 隐私政策，以及{##service_provider_agreement##}";

    @SerializedName("dialog_content_template")
    private String e = "授权说明：\n1、使用本机号码关联抖音账号，或使用本机号码创建抖音账号来使用抖音直播服务。\n2、创建新账号时，将向抖音同步你{##app_name##}账号的头像、昵称";

    @SerializedName("unicom_agreement")
    private String f = "https://opencloud.wostore.cn/authz/resource/html/disclaimer.html?fromsdk=true";

    @SerializedName("mobile_agreement")
    private String g = "https://wap.cmpassport.com/resources/html/contract.html";

    @SerializedName("telecom_agreement")
    private String h = "https://e.189.cn/sdk/agreement/detail.do?hidetop=true";

    @SerializedName("unicom_agreement_name")
    private String i = "《中国联通服务条款》";

    @SerializedName("mobile_agreement_name")
    private String j = "《中国移动服务条款》";

    @SerializedName("telecom_agreement_name")
    private String k = "《中国电信服务条款》";
}

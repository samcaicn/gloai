package com.bytedance.android.livesdk.config;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* compiled from: InternalAuthDialogContentConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001e\u0010\f\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0012\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001e\u0010\u0015\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/livesdk/config/InternalAuthDialogContentConfig;", "", "()V", "dialogContentTemplate", "", "getDialogContentTemplate", "()Ljava/lang/String;", "setDialogContentTemplate", "(Ljava/lang/String;)V", "linkText", "getLinkText", "setLinkText", "needProtocolCheck", "", "getNeedProtocolCheck", "()Z", "setNeedProtocolCheck", "(Z)V", "privacyPolicyName", "getPrivacyPolicyName", "setPrivacyPolicyName", "userAgreementName", "getUserAgreementName", "setUserAgreementName", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.config.m, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class InternalAuthDialogContentConfig {

    @SerializedName("user_agreement_name")
    private String a = "《抖音用户协议》";

    @SerializedName("privacy_policy_name")
    private String b = "《抖音隐私政策》";

    @SerializedName("link_text")
    private String c = "授权即表示已阅读并同意《抖音隐私政策》《抖音用户协议》";

    @SerializedName("dialog_content_template")
    private String d = "1、同意向抖音同步当前账号所绑定的手机号【%s】，并为你绑定该手机号所登录的抖音号。\n2、如果该手机号未登录过抖音号，则会用该手机号创建新的抖音号。";

    @SerializedName("need_protocol_check")
    private boolean e = true;
}

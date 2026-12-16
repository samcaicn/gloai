package com.bytedance.android.livesdk.config;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* compiled from: InternalFollowSyncContentConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001e\u0010\f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001e\u0010\u000f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001e\u0010\u0012\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/livesdk/config/InternalFollowSyncContentConfig;", "", "()V", "dialogContentTemplate", "", "getDialogContentTemplate", "()Ljava/lang/String;", "setDialogContentTemplate", "(Ljava/lang/String;)V", "followDouyinToastContentTemplate", "getFollowDouyinToastContentTemplate", "setFollowDouyinToastContentTemplate", "followHostFailedToastContentTemplate", "getFollowHostFailedToastContentTemplate", "setFollowHostFailedToastContentTemplate", "xtSyncFollowSuccessToast", "getXtSyncFollowSuccessToast", "setXtSyncFollowSuccessToast", "xtSyncUnFollowDialogContent", "getXtSyncUnFollowDialogContent", "setXtSyncUnFollowDialogContent", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.config.n, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class InternalFollowSyncContentConfig {

    @SerializedName("dialog_content_template")
    private String a = "该主播在抖音和{host}同时活跃，你可以授权我们使用你在{host}所登录帐号，在{host}关注TA，以帮助你更便利的与TA互动。";

    @SerializedName("saas_sync_follow_success")
    private String b = "抖音账号{userName}关注主播抖音账号成功。";

    @SerializedName("saas_sync_follow_failed")
    private String c = "因未将跟{host}同步关注关系，未能为你在{host}关注该主播。";

    @SerializedName("xt_sync_follow_success_toast")
    private String d = "已关注该主播的{host}和抖音账号";

    @SerializedName("xt_sync_unfollow_dialog_content")
    private String e = "确认不再关注主播的{host}和抖音账号？";

    /* renamed from: a, reason: from getter */
    public final String getA() {
        return this.a;
    }

    /* renamed from: b, reason: from getter */
    public final String getB() {
        return this.b;
    }

    /* renamed from: c, reason: from getter */
    public final String getC() {
        return this.c;
    }

    /* renamed from: d, reason: from getter */
    public final String getD() {
        return this.d;
    }

    /* renamed from: e, reason: from getter */
    public final String getE() {
        return this.e;
    }
}

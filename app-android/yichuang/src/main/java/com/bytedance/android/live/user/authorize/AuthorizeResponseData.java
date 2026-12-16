package com.bytedance.android.live.user.authorize;

import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* compiled from: AuthorizeResponseData.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R \u0010\u0015\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001e\u0010\u001b\u001a\u00020\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R \u0010!\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\f\"\u0004\b#\u0010\u000eR \u0010$\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\f\"\u0004\b&\u0010\u000e¨\u0006'"}, d2 = {"Lcom/bytedance/android/live/user/authorize/AuthorizeResponseData;", "", "()V", "certificationData", "Lcom/bytedance/android/live/user/authorize/AuthorizeCertificationData;", "getCertificationData", "()Lcom/bytedance/android/live/user/authorize/AuthorizeCertificationData;", "setCertificationData", "(Lcom/bytedance/android/live/user/authorize/AuthorizeCertificationData;)V", "content", "", "getContent", "()Ljava/lang/String;", "setContent", "(Ljava/lang/String;)V", "contentData", "Lcom/bytedance/android/live/user/authorize/AuthorizeContentData;", "getContentData", "()Lcom/bytedance/android/live/user/authorize/AuthorizeContentData;", "setContentData", "(Lcom/bytedance/android/live/user/authorize/AuthorizeContentData;)V", "relationData", "Lcom/bytedance/android/live/user/authorize/AuthorizeRelationData;", "getRelationData", "()Lcom/bytedance/android/live/user/authorize/AuthorizeRelationData;", "setRelationData", "(Lcom/bytedance/android/live/user/authorize/AuthorizeRelationData;)V", "show", "", "getShow", "()Z", "setShow", "(Z)V", IHostAction.BUNDLE_TITLE, "getTitle", "setTitle", "toastContent", "getToastContent", "setToastContent", "account-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.user.authorize.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class AuthorizeResponseData {

    @SerializedName(IHostAction.BUNDLE_TITLE)
    private String a;

    @SerializedName("content")
    private String b;

    @SerializedName("show")
    private boolean c;

    @SerializedName("toast")
    private String d;

    @SerializedName("user_certification")
    private AuthorizeCertificationData e;

    @SerializedName("user_content")
    private AuthorizeContentData f;

    @SerializedName("user_relation")
    private AuthorizeRelationData g;

    /* renamed from: a, reason: from getter */
    public final String getA() {
        return this.a;
    }

    /* renamed from: b, reason: from getter */
    public final String getB() {
        return this.b;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getC() {
        return this.c;
    }

    /* renamed from: d, reason: from getter */
    public final String getD() {
        return this.d;
    }

    /* renamed from: e, reason: from getter */
    public final AuthorizeCertificationData getE() {
        return this.e;
    }

    /* renamed from: f, reason: from getter */
    public final AuthorizeContentData getF() {
        return this.f;
    }

    /* renamed from: g, reason: from getter */
    public final AuthorizeRelationData getG() {
        return this.g;
    }
}

package com.bytedance.android.dy.saas.auth.account;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* compiled from: ResponseDef.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0010\u0018\u00002\u00020\u0001BS\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\fR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0013\u0010\u0011R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u001a\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0015\u0010\u0011R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000eR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/dy/saas/auth/account/AuthAccessToken;", "", "refreshToken", "", "scope", "accessToken", "description", "errorCode", "", "expiresIn", "openId", "refreshExpiresIn", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;)V", "getAccessToken", "()Ljava/lang/String;", "getDescription", "getErrorCode", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getExpiresIn", "getOpenId", "getRefreshExpiresIn", "getRefreshToken", "getScope", "ds_douyin_auth_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.dy.saas.auth.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AuthAccessToken {

    /* renamed from: a, reason: collision with root package name */
    @SerializedName("refresh_token")
    private final String f1986a;

    /* renamed from: b, reason: collision with root package name */
    @SerializedName("scope")
    private final String f1987b;

    /* renamed from: c, reason: collision with root package name */
    @SerializedName("access_token")
    private final String f1988c;

    @SerializedName("description")
    private final String d;

    @SerializedName("error_code")
    private final Long e;

    @SerializedName("expires_in")
    private final Long f;

    @SerializedName("open_id")
    private final String g;

    @SerializedName("refresh_expires_in")
    private final Long h;

    /* renamed from: a, reason: from getter */
    public final String getF1986a() {
        return this.f1986a;
    }

    /* renamed from: b, reason: from getter */
    public final String getF1988c() {
        return this.f1988c;
    }

    /* renamed from: c, reason: from getter */
    public final String getD() {
        return this.d;
    }

    /* renamed from: d, reason: from getter */
    public final Long getE() {
        return this.e;
    }

    /* renamed from: e, reason: from getter */
    public final Long getF() {
        return this.f;
    }

    /* renamed from: f, reason: from getter */
    public final String getG() {
        return this.g;
    }

    /* renamed from: g, reason: from getter */
    public final Long getH() {
        return this.h;
    }
}

package com.bytedance.android.dy.saas.auth;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: Token.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003JA\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\r¨\u0006\u001d"}, d2 = {"Lcom/bytedance/android/dy/saas/auth/Token;", "", "accessToken", "", "openId", "expireAt", "", "refreshTokenExpireAt", "refreshToken", "(Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;)V", "getAccessToken", "()Ljava/lang/String;", "getExpireAt", "()J", "getOpenId", "getRefreshToken", "getRefreshTokenExpireAt", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "ds_douyin_auth_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.dy.saas.auth.Token, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final /* data */ class Token {

    /* renamed from: a, reason: collision with root package name and from toString */
    private final String accessToken;

    /* renamed from: b, reason: collision with root package name and from toString */
    private final String openId;

    /* renamed from: Token, reason: collision with root package name and from toString */
    private final long expireAt;

    /* renamed from: d, reason: from toString */
    private final long refreshTokenExpireAt;

    /* renamed from: e, reason: from toString */
    private final String refreshToken;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, Token.class)) {
            return false;
        }
        Token token = (Token) ZeusTransformUtils.preCheckCast(other, Token.class, "com.byted.broadcast.lite");
        return l.a(this.accessToken, token.accessToken) && l.a(this.openId, token.openId) && this.expireAt == token.expireAt && this.refreshTokenExpireAt == token.refreshTokenExpireAt && l.a(this.refreshToken, token.refreshToken);
    }

    public int hashCode() {
        String str = this.accessToken;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.openId;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        long j = this.expireAt;
        int i = (hashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.refreshTokenExpireAt;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str3 = this.refreshToken;
        return i2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "Token(accessToken=" + this.accessToken + ", openId=" + this.openId + ", expireAt=" + this.expireAt + ", refreshTokenExpireAt=" + this.refreshTokenExpireAt + ", refreshToken=" + this.refreshToken + ")";
    }

    public Token(String str, String str2, long j, long j2, String str3) {
        this.accessToken = str;
        this.openId = str2;
        this.expireAt = j;
        this.refreshTokenExpireAt = j2;
        this.refreshToken = str3;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessToken() {
        return this.accessToken;
    }

    /* renamed from: b, reason: from getter */
    public final String getOpenId() {
        return this.openId;
    }

    /* renamed from: Token, reason: from getter */
    public final long getExpireAt() {
        return this.expireAt;
    }

    /* renamed from: d, reason: from getter */
    public final long getRefreshTokenExpireAt() {
        return this.refreshTokenExpireAt;
    }

    /* renamed from: e, reason: from getter */
    public final String getRefreshToken() {
        return this.refreshToken;
    }
}

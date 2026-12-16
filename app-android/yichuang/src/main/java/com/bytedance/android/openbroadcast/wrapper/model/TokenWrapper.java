package com.bytedance.android.openbroadcast.wrapper.model;

import com.bytedance.geckox.Constants;
import kotlin.Metadata;

/* compiled from: TokenWrapper.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0013\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B5\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0002\u0010\nR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000eR\u001a\u0010\t\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/openbroadcast/wrapper/model/TokenWrapper;", "", "()V", "openId", "", "accessToken", "expireAt", "", "refreshToken", "refreshTokenExpireAt", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;J)V", "getAccessToken", "()Ljava/lang/String;", "setAccessToken", "(Ljava/lang/String;)V", "getExpireAt", "()J", "setExpireAt", "(J)V", "getOpenId", "setOpenId", "getRefreshToken", "setRefreshToken", "getRefreshTokenExpireAt", "setRefreshTokenExpireAt", "Companion", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class TokenWrapper {
    public static final String BASE_CLASS_NAME = "com.bytedance.android.openlive.broadcast.api.model.Token";
    private String accessToken;
    private long expireAt;
    private String openId;
    private String refreshToken;
    private long refreshTokenExpireAt;

    public TokenWrapper() {
    }

    public TokenWrapper(String str, String str2, long j, String str3, long j2) {
        this.openId = str;
        this.accessToken = str2;
        this.expireAt = j;
        this.refreshToken = str3;
        this.refreshTokenExpireAt = j2;
    }

    public final String getOpenId() {
        return this.openId;
    }

    public final void setOpenId(String str) {
        this.openId = str;
    }

    public final String getAccessToken() {
        return this.accessToken;
    }

    public final void setAccessToken(String str) {
        this.accessToken = str;
    }

    public final long getExpireAt() {
        return this.expireAt;
    }

    public final void setExpireAt(long j) {
        this.expireAt = j;
    }

    public final String getRefreshToken() {
        return this.refreshToken;
    }

    public final void setRefreshToken(String str) {
        this.refreshToken = str;
    }

    public final long getRefreshTokenExpireAt() {
        return this.refreshTokenExpireAt;
    }

    public final void setRefreshTokenExpireAt(long j) {
        this.refreshTokenExpireAt = j;
    }
}

package com.bytedance.android.dy.saas.auth.account;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: AuthConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J?\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/dy/saas/auth/account/AuthConfig;", "", "clientKey", "", "scope", "callerLocalEntry", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "optionalScope0", "optionalScope1", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCallerLocalEntry", "()Ljava/lang/String;", "getClientKey", "getOptionalScope0", "getOptionalScope1", "getScope", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "ds_douyin_auth_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.dy.saas.auth.a.d, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final /* data */ class AuthConfig {

    /* renamed from: a, reason: collision with root package name and from toString */
    private final String clientKey;

    /* renamed from: b, reason: collision with root package name and from toString */
    private final String scope;

    /* renamed from: c, reason: collision with root package name and from toString */
    private final String optionalScope0;

    /* renamed from: d, reason: from toString */
    private final String optionalScope1;

    /* renamed from: e, reason: from toString */
    private final String callerLocalEntry;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, AuthConfig.class)) {
            return false;
        }
        AuthConfig authConfig = (AuthConfig) ZeusTransformUtils.preCheckCast(other, AuthConfig.class, "com.byted.broadcast.lite");
        return l.a(this.clientKey, authConfig.clientKey) && l.a(this.scope, authConfig.scope) && l.a(this.optionalScope0, authConfig.optionalScope0) && l.a(this.optionalScope1, authConfig.optionalScope1) && l.a(this.callerLocalEntry, authConfig.callerLocalEntry);
    }

    public int hashCode() {
        String str = this.clientKey;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.scope;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.optionalScope0;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.optionalScope1;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.callerLocalEntry;
        return hashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        return "AuthConfig(clientKey=" + this.clientKey + ", scope=" + this.scope + ", optionalScope0=" + this.optionalScope0 + ", optionalScope1=" + this.optionalScope1 + ", callerLocalEntry=" + this.callerLocalEntry + ")";
    }

    public AuthConfig(String str, String str2, String str3, String str4, String str5) {
        l.d(str, "clientKey");
        l.d(str2, "scope");
        l.d(str5, "callerLocalEntry");
        this.clientKey = str;
        this.scope = str2;
        this.optionalScope0 = str3;
        this.optionalScope1 = str4;
        this.callerLocalEntry = str5;
    }

    /* renamed from: a, reason: from getter */
    public final String getClientKey() {
        return this.clientKey;
    }

    /* renamed from: b, reason: from getter */
    public final String getScope() {
        return this.scope;
    }

    /* renamed from: c, reason: from getter */
    public final String getOptionalScope0() {
        return this.optionalScope0;
    }

    /* renamed from: d, reason: from getter */
    public final String getOptionalScope1() {
        return this.optionalScope1;
    }

    /* renamed from: e, reason: from getter */
    public final String getCallerLocalEntry() {
        return this.callerLocalEntry;
    }
}

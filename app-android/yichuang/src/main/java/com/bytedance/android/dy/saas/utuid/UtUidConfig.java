package com.bytedance.android.dy.saas.utuid;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: UtUidConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001d\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005¢\u0006\u0002\u0010\u000bJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003JO\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u0005HÆ\u0001J\u0013\u0010 \u001a\u00020\u00032\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000f\"\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006%"}, d2 = {"Lcom/bytedance/android/dy/saas/utuid/UtUidConfig;", "", "enable", "", "webcastAppId", "", "generalAppId", "partner", "partnerSecret", "originalPartner", "originalUUID", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEnable", "()Z", "getGeneralAppId", "()Ljava/lang/String;", "getOriginalPartner", "getOriginalUUID", "getPartner", "setPartner", "(Ljava/lang/String;)V", "getPartnerSecret", "setPartnerSecret", "getWebcastAppId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "ds_uid_fetcher_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.dy.saas.utuid.UtUidConfig, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final /* data */ class UtUidConfig {

    /* renamed from: a, reason: collision with root package name and from toString */
    private final boolean enable;

    /* renamed from: b, reason: collision with root package name and from toString */
    private final String webcastAppId;

    /* renamed from: c, reason: collision with root package name and from toString */
    private final String generalAppId;

    /* renamed from: d, reason: from toString */
    private String partner;

    /* renamed from: e, reason: from toString */
    private String partnerSecret;

    /* renamed from: f, reason: from toString */
    private final String originalPartner;

    /* renamed from: g, reason: from toString */
    private final String originalUUID;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, UtUidConfig.class)) {
            return false;
        }
        UtUidConfig utUidConfig = (UtUidConfig) ZeusTransformUtils.preCheckCast(other, UtUidConfig.class, "com.byted.broadcast.lite");
        return this.enable == utUidConfig.enable && l.a(this.webcastAppId, utUidConfig.webcastAppId) && l.a(this.generalAppId, utUidConfig.generalAppId) && l.a(this.partner, utUidConfig.partner) && l.a(this.partnerSecret, utUidConfig.partnerSecret) && l.a(this.originalPartner, utUidConfig.originalPartner) && l.a(this.originalUUID, utUidConfig.originalUUID);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    public int hashCode() {
        boolean z = this.enable;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        String str = this.webcastAppId;
        int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.generalAppId;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.partner;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.partnerSecret;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.originalPartner;
        int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.originalUUID;
        return hashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        return "UtUidConfig(enable=" + this.enable + ", webcastAppId=" + this.webcastAppId + ", generalAppId=" + this.generalAppId + ", partner=" + this.partner + ", partnerSecret=" + this.partnerSecret + ", originalPartner=" + this.originalPartner + ", originalUUID=" + this.originalUUID + ")";
    }

    public UtUidConfig(boolean z, String str, String str2, String str3, String str4, String str5, String str6) {
        l.d(str, "webcastAppId");
        l.d(str2, "generalAppId");
        l.d(str3, "partner");
        l.d(str4, "partnerSecret");
        l.d(str5, "originalPartner");
        l.d(str6, "originalUUID");
        this.enable = z;
        this.webcastAppId = str;
        this.generalAppId = str2;
        this.partner = str3;
        this.partnerSecret = str4;
        this.originalPartner = str5;
        this.originalUUID = str6;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getEnable() {
        return this.enable;
    }

    /* renamed from: b, reason: from getter */
    public final String getWebcastAppId() {
        return this.webcastAppId;
    }

    /* renamed from: c, reason: from getter */
    public final String getGeneralAppId() {
        return this.generalAppId;
    }

    public final void a(String str) {
        l.d(str, "<set-?>");
        this.partner = str;
    }

    /* renamed from: d, reason: from getter */
    public final String getPartner() {
        return this.partner;
    }

    public final void b(String str) {
        l.d(str, "<set-?>");
        this.partnerSecret = str;
    }

    /* renamed from: e, reason: from getter */
    public final String getPartnerSecret() {
        return this.partnerSecret;
    }

    /* renamed from: f, reason: from getter */
    public final String getOriginalPartner() {
        return this.originalPartner;
    }

    public /* synthetic */ UtUidConfig(boolean z, String str, String str2, String str3, String str4, String str5, String str6, int i, g gVar) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? "" : str2, str3, str4, (i & 32) != 0 ? "" : str5, (i & 64) != 0 ? "" : str6);
    }

    /* renamed from: g, reason: from getter */
    public final String getOriginalUUID() {
        return this.originalUUID;
    }
}

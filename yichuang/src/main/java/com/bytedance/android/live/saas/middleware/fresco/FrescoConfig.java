package com.bytedance.android.live.saas.middleware.fresco;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: FrescoConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/fresco/FrescoConfig;", "", "standalone", "", "isToBVersion", "nativeDir", "", "(ZZLjava/lang/String;)V", "()Z", "getNativeDir", "()Ljava/lang/String;", "getStandalone", "setStandalone", "(Z)V", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class FrescoConfig {
    private final boolean isToBVersion;
    private final String nativeDir;
    private boolean standalone;

    public FrescoConfig() {
        this(false, false, null, 7, null);
    }

    public static /* synthetic */ FrescoConfig copy$default(FrescoConfig frescoConfig, boolean z, boolean z2, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = frescoConfig.standalone;
        }
        if ((i & 2) != 0) {
            z2 = frescoConfig.isToBVersion;
        }
        if ((i & 4) != 0) {
            str = frescoConfig.nativeDir;
        }
        return frescoConfig.copy(z, z2, str);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getStandalone() {
        return this.standalone;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIsToBVersion() {
        return this.isToBVersion;
    }

    /* renamed from: component3, reason: from getter */
    public final String getNativeDir() {
        return this.nativeDir;
    }

    public final FrescoConfig copy(boolean standalone, boolean isToBVersion, String nativeDir) {
        l.d(nativeDir, "nativeDir");
        return new FrescoConfig(standalone, isToBVersion, nativeDir);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, FrescoConfig.class)) {
            return false;
        }
        FrescoConfig frescoConfig = (FrescoConfig) ZeusTransformUtils.preCheckCast(other, FrescoConfig.class, "com.byted.broadcast.lite");
        return this.standalone == frescoConfig.standalone && this.isToBVersion == frescoConfig.isToBVersion && l.a(this.nativeDir, frescoConfig.nativeDir);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public int hashCode() {
        boolean z = this.standalone;
        var r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        boolean z2 = this.isToBVersion;
        int i2 = (i + (z2 ? 1 : z2 ? 1 : 0)) * 31;
        String str = this.nativeDir;
        return i2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "FrescoConfig(standalone=" + this.standalone + ", isToBVersion=" + this.isToBVersion + ", nativeDir=" + this.nativeDir + ")";
    }

    public FrescoConfig(boolean z, boolean z2, String str) {
        l.d(str, "nativeDir");
        this.standalone = z;
        this.isToBVersion = z2;
        this.nativeDir = str;
    }

    public /* synthetic */ FrescoConfig(boolean z, boolean z2, String str, int i, g gVar) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? "" : str);
    }

    public final String getNativeDir() {
        return this.nativeDir;
    }

    public final boolean getStandalone() {
        return this.standalone;
    }

    public final boolean isToBVersion() {
        return this.isToBVersion;
    }

    public final void setStandalone(boolean z) {
        this.standalone = z;
    }
}

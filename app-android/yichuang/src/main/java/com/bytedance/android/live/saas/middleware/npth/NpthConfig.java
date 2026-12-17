package com.bytedance.android.live.saas.middleware.npth;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: NpthConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0017\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bHÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003JK\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0006HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000eR\u001f\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001d"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/npth/NpthConfig;", "", "standalone", "", "isToBVersion", "appId", "", "params", "", "initEnable", "(ZZLjava/lang/String;Ljava/util/Map;Z)V", "getAppId", "()Ljava/lang/String;", "getInitEnable", "()Z", "getParams", "()Ljava/util/Map;", "getStandalone", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class NpthConfig {
    private final String appId;
    private final boolean initEnable;
    private final boolean isToBVersion;
    private final Map<String, Object> params;
    private final boolean standalone;

    public NpthConfig() {
        this(false, false, null, null, false, 31, null);
    }

    public static /* synthetic */ NpthConfig copy$default(NpthConfig npthConfig, boolean z, boolean z2, String str, Map map, boolean z3, int i, Object obj) {
        Map<String, ? extends Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if ((i & 1) != 0) {
            z = npthConfig.standalone;
        }
        boolean z4 = z;
        if ((i & 2) != 0) {
            z2 = npthConfig.isToBVersion;
        }
        boolean z5 = z2;
        if ((i & 4) != 0) {
            str = npthConfig.appId;
        }
        String str2 = str;
        if ((i & 8) != 0) {
            map2 = npthConfig.params;
        }
        Map<String, ? extends Object> map3 = map2;
        if ((i & 16) != 0) {
            z3 = npthConfig.initEnable;
        }
        return npthConfig.copy(z4, z5, str2, map3, z3);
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
    public final String getAppId() {
        return this.appId;
    }

    public final Map<String, Object> component4() {
        return this.params;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getInitEnable() {
        return this.initEnable;
    }

    public final NpthConfig copy(boolean standalone, boolean isToBVersion, String appId, Map<String, ? extends Object> params, boolean initEnable) {
        Map map = (Map) ZeusTransformUtils.wrapperContextForParams(params, Map.class, "com.byted.broadcast.lite");
        l.d(map, "params");
        return new NpthConfig(standalone, isToBVersion, appId, map, initEnable);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, NpthConfig.class)) {
            return false;
        }
        NpthConfig npthConfig = (NpthConfig) ZeusTransformUtils.preCheckCast(other, NpthConfig.class, "com.byted.broadcast.lite");
        return this.standalone == npthConfig.standalone && this.isToBVersion == npthConfig.isToBVersion && l.a(this.appId, npthConfig.appId) && l.a(this.params, npthConfig.params) && this.initEnable == npthConfig.initEnable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    public int hashCode() {
        boolean z = this.standalone;
        var r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        var r2 = this.isToBVersion;
        int i2 = r2;
        if (r2 != 0) {
            i2 = 1;
        }
        int i3 = (i + i2) * 31;
        String str = this.appId;
        int hashCode = (i3 + (str != null ? str.hashCode() : 0)) * 31;
        Map<String, Object> map = this.params;
        int hashCode2 = (hashCode + (map != null ? map.hashCode() : 0)) * 31;
        boolean z2 = this.initEnable;
        return hashCode2 + (z2 ? 1 : z2 ? 1 : 0);
    }

    public String toString() {
        return "NpthConfig(standalone=" + this.standalone + ", isToBVersion=" + this.isToBVersion + ", appId=" + this.appId + ", params=" + this.params + ", initEnable=" + this.initEnable + ")";
    }

    public NpthConfig(boolean z, boolean z2, String str, Map<String, ? extends Object> map, boolean z3) {
        Map<String, Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(map2, "params");
        this.standalone = z;
        this.isToBVersion = z2;
        this.appId = str;
        this.params = map2;
        this.initEnable = z3;
    }

    public /* synthetic */ NpthConfig(boolean z, boolean z2, String str, Map map, boolean z3, int i, g gVar) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : str, (i & 8) != 0 ? ak.a() : (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"), (i & 16) != 0 ? true : z3);
    }

    public final String getAppId() {
        return this.appId;
    }

    public final boolean getInitEnable() {
        return this.initEnable;
    }

    public final Map<String, Object> getParams() {
        return this.params;
    }

    public final boolean getStandalone() {
        return this.standalone;
    }

    public final boolean isToBVersion() {
        return this.isToBVersion;
    }
}

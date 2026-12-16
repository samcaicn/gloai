package com.bytedance.android.live.saas.middleware.network;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: NetworkConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005¢\u0006\u0002\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J=\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u000bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/network/NetworkConfig;", "", "retrofit", "Lcom/bytedance/android/live/saas/middleware/network/IRetrofitProvider;", "standalone", "", "cornet", "isCornet2B", "bypassOfflineCheck", "(Lcom/bytedance/android/live/saas/middleware/network/IRetrofitProvider;ZZZZ)V", "getBypassOfflineCheck", "()Z", "getCornet", "getRetrofit", "()Lcom/bytedance/android/live/saas/middleware/network/IRetrofitProvider;", "getStandalone", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class NetworkConfig {
    private final boolean bypassOfflineCheck;
    private final boolean cornet;
    private final boolean isCornet2B;
    private final IRetrofitProvider retrofit;
    private final boolean standalone;

    public static /* synthetic */ NetworkConfig copy$default(NetworkConfig networkConfig, IRetrofitProvider iRetrofitProvider, boolean z, boolean z2, boolean z3, boolean z4, int i, Object obj) {
        IRetrofitProvider iRetrofitProvider2 = (IRetrofitProvider) ZeusTransformUtils.wrapperContextForParams(iRetrofitProvider, IRetrofitProvider.class, "com.byted.broadcast.lite");
        if ((i & 1) != 0) {
            iRetrofitProvider2 = networkConfig.retrofit;
        }
        if ((i & 2) != 0) {
            z = networkConfig.standalone;
        }
        boolean z5 = z;
        if ((i & 4) != 0) {
            z2 = networkConfig.cornet;
        }
        boolean z6 = z2;
        if ((i & 8) != 0) {
            z3 = networkConfig.isCornet2B;
        }
        boolean z7 = z3;
        if ((i & 16) != 0) {
            z4 = networkConfig.bypassOfflineCheck;
        }
        return networkConfig.copy(iRetrofitProvider2, z5, z6, z7, z4);
    }

    /* renamed from: component1, reason: from getter */
    public final IRetrofitProvider getRetrofit() {
        return this.retrofit;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getStandalone() {
        return this.standalone;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getCornet() {
        return this.cornet;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getIsCornet2B() {
        return this.isCornet2B;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getBypassOfflineCheck() {
        return this.bypassOfflineCheck;
    }

    public final NetworkConfig copy(IRetrofitProvider retrofit, boolean standalone, boolean cornet, boolean isCornet2B, boolean bypassOfflineCheck) {
        return new NetworkConfig((IRetrofitProvider) ZeusTransformUtils.wrapperContextForParams(retrofit, IRetrofitProvider.class, "com.byted.broadcast.lite"), standalone, cornet, isCornet2B, bypassOfflineCheck);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, NetworkConfig.class)) {
            return false;
        }
        NetworkConfig networkConfig = (NetworkConfig) ZeusTransformUtils.preCheckCast(other, NetworkConfig.class, "com.byted.broadcast.lite");
        return l.a(this.retrofit, networkConfig.retrofit) && this.standalone == networkConfig.standalone && this.cornet == networkConfig.cornet && this.isCornet2B == networkConfig.isCornet2B && this.bypassOfflineCheck == networkConfig.bypassOfflineCheck;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        IRetrofitProvider iRetrofitProvider = this.retrofit;
        int hashCode = (iRetrofitProvider != null ? iRetrofitProvider.hashCode() : 0) * 31;
        boolean z = this.standalone;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (hashCode + i) * 31;
        boolean z2 = this.cornet;
        int i3 = z2;
        if (z2 != 0) {
            i3 = 1;
        }
        int i4 = (i2 + i3) * 31;
        boolean z3 = this.isCornet2B;
        int i5 = z3;
        if (z3 != 0) {
            i5 = 1;
        }
        int i6 = (i4 + i5) * 31;
        boolean z4 = this.bypassOfflineCheck;
        return i6 + (z4 ? 1 : z4 ? 1 : 0);
    }

    public String toString() {
        return "NetworkConfig(retrofit=" + this.retrofit + ", standalone=" + this.standalone + ", cornet=" + this.cornet + ", isCornet2B=" + this.isCornet2B + ", bypassOfflineCheck=" + this.bypassOfflineCheck + ")";
    }

    public NetworkConfig(IRetrofitProvider iRetrofitProvider, boolean z, boolean z2, boolean z3, boolean z4) {
        this.retrofit = (IRetrofitProvider) ZeusTransformUtils.wrapperContextForParams(iRetrofitProvider, IRetrofitProvider.class, "com.byted.broadcast.lite");
        this.standalone = z;
        this.cornet = z2;
        this.isCornet2B = z3;
        this.bypassOfflineCheck = z4;
    }

    public final IRetrofitProvider getRetrofit() {
        return this.retrofit;
    }

    public /* synthetic */ NetworkConfig(IRetrofitProvider iRetrofitProvider, boolean z, boolean z2, boolean z3, boolean z4, int i, g gVar) {
        this((IRetrofitProvider) ZeusTransformUtils.wrapperContextForParams(iRetrofitProvider, IRetrofitProvider.class, "com.byted.broadcast.lite"), z, (i & 4) != 0 ? false : z2, (i & 8) != 0 ? false : z3, (i & 16) != 0 ? false : z4);
    }

    public final boolean getBypassOfflineCheck() {
        return this.bypassOfflineCheck;
    }

    public final boolean getCornet() {
        return this.cornet;
    }

    public final boolean getStandalone() {
        return this.standalone;
    }

    public final boolean isCornet2B() {
        return this.isCornet2B;
    }
}

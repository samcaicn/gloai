package com.bytedance.android.live.saas.middleware.sec;

import com.bytedance.android.live.base.api.IHostPermissionWrapper;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: SecConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\nHÆ\u0003J?\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\bHÖ\u0001R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/sec/SecConfig;", "", "impl", "Lcom/bytedance/android/live/saas/middleware/sec/ISecSdk;", "standalone", "", "isToBVersion", "id", "", "hostPermission", "Lcom/bytedance/android/live/base/api/IHostPermissionWrapper;", "(Lcom/bytedance/android/live/saas/middleware/sec/ISecSdk;ZZLjava/lang/String;Lcom/bytedance/android/live/base/api/IHostPermissionWrapper;)V", "getHostPermission", "()Lcom/bytedance/android/live/base/api/IHostPermissionWrapper;", "getId", "()Ljava/lang/String;", "getImpl", "()Lcom/bytedance/android/live/saas/middleware/sec/ISecSdk;", "()Z", "getStandalone", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class SecConfig {
    private final IHostPermissionWrapper hostPermission;
    private final String id;
    private final ISecSdk impl;
    private final boolean isToBVersion;
    private final boolean standalone;

    public SecConfig() {
        this(null, false, false, null, null, 31, null);
    }

    public static /* synthetic */ SecConfig copy$default(SecConfig secConfig, ISecSdk iSecSdk, boolean z, boolean z2, String str, IHostPermissionWrapper iHostPermissionWrapper, int i, Object obj) {
        ISecSdk iSecSdk2 = (ISecSdk) ZeusTransformUtils.wrapperContextForParams(iSecSdk, ISecSdk.class, "com.byted.broadcast.lite");
        IHostPermissionWrapper iHostPermissionWrapper2 = (IHostPermissionWrapper) ZeusTransformUtils.wrapperContextForParams(iHostPermissionWrapper, IHostPermissionWrapper.class, "com.byted.broadcast.lite");
        if ((i & 1) != 0) {
            iSecSdk2 = secConfig.impl;
        }
        ISecSdk iSecSdk3 = iSecSdk2;
        if ((i & 2) != 0) {
            z = secConfig.standalone;
        }
        boolean z3 = z;
        if ((i & 4) != 0) {
            z2 = secConfig.isToBVersion;
        }
        boolean z4 = z2;
        if ((i & 8) != 0) {
            str = secConfig.id;
        }
        String str2 = str;
        if ((i & 16) != 0) {
            iHostPermissionWrapper2 = secConfig.hostPermission;
        }
        return secConfig.copy(iSecSdk3, z3, z4, str2, iHostPermissionWrapper2);
    }

    /* renamed from: component1, reason: from getter */
    public final ISecSdk getImpl() {
        return this.impl;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getStandalone() {
        return this.standalone;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getIsToBVersion() {
        return this.isToBVersion;
    }

    /* renamed from: component4, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component5, reason: from getter */
    public final IHostPermissionWrapper getHostPermission() {
        return this.hostPermission;
    }

    public final SecConfig copy(ISecSdk impl, boolean standalone, boolean isToBVersion, String id, IHostPermissionWrapper hostPermission) {
        ISecSdk iSecSdk = (ISecSdk) ZeusTransformUtils.wrapperContextForParams(impl, ISecSdk.class, "com.byted.broadcast.lite");
        IHostPermissionWrapper iHostPermissionWrapper = (IHostPermissionWrapper) ZeusTransformUtils.wrapperContextForParams(hostPermission, IHostPermissionWrapper.class, "com.byted.broadcast.lite");
        l.d(id, "id");
        return new SecConfig(iSecSdk, standalone, isToBVersion, id, iHostPermissionWrapper);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, SecConfig.class)) {
            return false;
        }
        SecConfig secConfig = (SecConfig) ZeusTransformUtils.preCheckCast(other, SecConfig.class, "com.byted.broadcast.lite");
        return l.a(this.impl, secConfig.impl) && this.standalone == secConfig.standalone && this.isToBVersion == secConfig.isToBVersion && l.a(this.id, secConfig.id) && l.a(this.hostPermission, secConfig.hostPermission);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        ISecSdk iSecSdk = this.impl;
        int hashCode = (iSecSdk != null ? iSecSdk.hashCode() : 0) * 31;
        boolean z = this.standalone;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (hashCode + i) * 31;
        boolean z2 = this.isToBVersion;
        int i3 = (i2 + (z2 ? 1 : z2 ? 1 : 0)) * 31;
        String str = this.id;
        int hashCode2 = (i3 + (str != null ? str.hashCode() : 0)) * 31;
        IHostPermissionWrapper iHostPermissionWrapper = this.hostPermission;
        return hashCode2 + (iHostPermissionWrapper != null ? iHostPermissionWrapper.hashCode() : 0);
    }

    public String toString() {
        return "SecConfig(impl=" + this.impl + ", standalone=" + this.standalone + ", isToBVersion=" + this.isToBVersion + ", id=" + this.id + ", hostPermission=" + this.hostPermission + ")";
    }

    public SecConfig(ISecSdk iSecSdk, boolean z, boolean z2, String str, IHostPermissionWrapper iHostPermissionWrapper) {
        ISecSdk iSecSdk2 = (ISecSdk) ZeusTransformUtils.wrapperContextForParams(iSecSdk, ISecSdk.class, "com.byted.broadcast.lite");
        IHostPermissionWrapper iHostPermissionWrapper2 = (IHostPermissionWrapper) ZeusTransformUtils.wrapperContextForParams(iHostPermissionWrapper, IHostPermissionWrapper.class, "com.byted.broadcast.lite");
        l.d(str, "id");
        this.impl = iSecSdk2;
        this.standalone = z;
        this.isToBVersion = z2;
        this.id = str;
        this.hostPermission = iHostPermissionWrapper2;
    }

    public /* synthetic */ SecConfig(ISecSdk iSecSdk, boolean z, boolean z2, String str, IHostPermissionWrapper iHostPermissionWrapper, int i, g gVar) {
        this((i & 1) != 0 ? (ISecSdk) ZeusTransformUtils.preCheckCast((Object) null, ISecSdk.class, "com.byted.broadcast.lite") : (ISecSdk) ZeusTransformUtils.wrapperContextForParams(iSecSdk, ISecSdk.class, "com.byted.broadcast.lite"), (i & 2) != 0 ? false : z, (i & 4) != 0 ? false : z2, (i & 8) != 0 ? "" : str, (i & 16) != 0 ? (IHostPermissionWrapper) ZeusTransformUtils.preCheckCast((Object) null, IHostPermissionWrapper.class, "com.byted.broadcast.lite") : (IHostPermissionWrapper) ZeusTransformUtils.wrapperContextForParams(iHostPermissionWrapper, IHostPermissionWrapper.class, "com.byted.broadcast.lite"));
    }

    public final ISecSdk getImpl() {
        return this.impl;
    }

    public final boolean getStandalone() {
        return this.standalone;
    }

    public final IHostPermissionWrapper getHostPermission() {
        return this.hostPermission;
    }

    public final String getId() {
        return this.id;
    }

    public final boolean isToBVersion() {
        return this.isToBVersion;
    }
}

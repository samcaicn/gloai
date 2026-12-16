package com.bytedance.android.annie.param;

import com.bytedance.android.annie.param.IGlobalPropsProvider;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: GlobalPropsCache.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u0010\b\u001a\u00020\tH\u0016J\u0012\u0010\n\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0002J\b\u0010\f\u001a\u00020\u0006H\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/bytedance/android/annie/param/GlobalPropsCache;", "Lcom/bytedance/android/annie/param/IGlobalPropsProvider;", "()V", "cache", "Lcom/bytedance/android/annie/param/GlobalPropsParams;", "clear", "", "get", "hasCache", "", "set", "params", "tryPrepareCacheOnBackground", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.g.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
final class GlobalPropsCache implements IGlobalPropsProvider {

    /* renamed from: a, reason: collision with root package name */
    public static final GlobalPropsCache f1461a = new GlobalPropsCache();

    /* renamed from: b, reason: collision with root package name */
    private static GlobalPropsParams f1462b;

    private GlobalPropsCache() {
    }

    @Override // com.bytedance.android.annie.param.IGlobalPropsProvider
    public void a(long j, String str, boolean z) {
        IGlobalPropsProvider.a.a(this, j, str, z);
    }

    @Override // com.bytedance.android.annie.param.IGlobalPropsProvider
    public GlobalPropsParams a() {
        GlobalPropsParams a2;
        GlobalPropsParams globalPropsParams = f1462b;
        if (globalPropsParams == null) {
            return null;
        }
        a2 = globalPropsParams.a((r95 & 1) != 0 ? globalPropsParams.channel : null, (r95 & 2) != 0 ? globalPropsParams.aid : null, (r95 & 4) != 0 ? globalPropsParams.appName : null, (r95 & 8) != 0 ? globalPropsParams.appTheme : null, (r95 & 16) != 0 ? globalPropsParams.versionCode : null, (r95 & 32) != 0 ? globalPropsParams.updateVersionCode : null, (r95 & 64) != 0 ? globalPropsParams.webcastSdkVersion : null, (r95 & 128) != 0 ? globalPropsParams.isTeenMode : 0, (r95 & 256) != 0 ? globalPropsParams.location : null, (r95 & 512) != 0 ? globalPropsParams.containerID : null, (r95 & 1024) != 0 ? globalPropsParams.initTimestamp : null, (r95 & 2048) != 0 ? globalPropsParams.offline : 0, (r95 & 4096) != 0 ? globalPropsParams.lynxVersion : null, (r95 & 8192) != 0 ? globalPropsParams.userID : null, (r95 & 16384) != 0 ? globalPropsParams.secUserID : null, (r95 & 32768) != 0 ? globalPropsParams.anchorID : null, (r95 & 65536) != 0 ? globalPropsParams.secAnchorID : null, (r95 & 131072) != 0 ? globalPropsParams.roomID : null, (r95 & 262144) != 0 ? globalPropsParams.settings : null, (r95 & 524288) != 0 ? globalPropsParams.queryItems : null, (r95 & 1048576) != 0 ? globalPropsParams.injectJson : (Map) ZeusTransformUtils.wrapperContextForParams((Object) null, Map.class, "com.byted.broadcast.lite"), (r95 & 2097152) != 0 ? globalPropsParams.openUDid : null, (r95 & 4194304) != 0 ? globalPropsParams.deviceId : null, (r95 & 8388608) != 0 ? globalPropsParams.devicePlatform : null, (r95 & 16777216) != 0 ? globalPropsParams.orientation : 0, (r95 & 33554432) != 0 ? globalPropsParams.screenWidth : 0.0f, (r95 & 67108864) != 0 ? globalPropsParams.screenHeight : 0.0f, (r95 & 134217728) != 0 ? globalPropsParams.realScreenHeight : 0.0f, (r95 & 268435456) != 0 ? globalPropsParams.screenWidthPx : 0, (r95 & 536870912) != 0 ? globalPropsParams.screenHeightPx : 0, (r95 & 1073741824) != 0 ? globalPropsParams.statusBarHeight : 0.0f, (r95 & Integer.MIN_VALUE) != 0 ? globalPropsParams.bottomBarHeight : 0, (r96 & 1) != 0 ? globalPropsParams.isNotch : 0, (r96 & 2) != 0 ? globalPropsParams.perf : 0, (r96 & 4) != 0 ? globalPropsParams.isPad : 0, (r96 & 8) != 0 ? globalPropsParams.os : null, (r96 & 16) != 0 ? globalPropsParams.osVersion : null, (r96 & 32) != 0 ? globalPropsParams.ac : null, (r96 & 64) != 0 ? globalPropsParams.currentNetworkQualityInfo : null, (r96 & 128) != 0 ? globalPropsParams.webcastLocale : null, (r96 & 256) != 0 ? globalPropsParams.webcastGpsAccess : null, (r96 & 512) != 0 ? globalPropsParams.language : null, (r96 & 1024) != 0 ? globalPropsParams.webcastLanguage : null, (r96 & 2048) != 0 ? globalPropsParams.deviceType : null, (r96 & 4096) != 0 ? globalPropsParams.systemFontScale : 0.0f, (r96 & 8192) != 0 ? globalPropsParams.deviceBrand : null, (r96 & 16384) != 0 ? globalPropsParams.iid : null, (r96 & 32768) != 0 ? globalPropsParams.minorStatus : null, (r96 & 65536) != 0 ? globalPropsParams.osApi : null, (r96 & 131072) != 0 ? globalPropsParams.fakeRegion : null, (r96 & 262144) != 0 ? globalPropsParams.hostAbi : null, (r96 & 524288) != 0 ? globalPropsParams.cpuSupport64 : null, (r96 & 1048576) != 0 ? globalPropsParams.resolution : null, (r96 & 2097152) != 0 ? globalPropsParams.ts : null, (r96 & 4194304) != 0 ? globalPropsParams.manifestVersionCode : null, (r96 & 8388608) != 0 ? globalPropsParams.oaid : null, (r96 & 16777216) != 0 ? globalPropsParams.cdid : null, (r96 & 33554432) != 0 ? globalPropsParams.appType : null, (r96 & 67108864) != 0 ? globalPropsParams.dpi : null, (r96 & 134217728) != 0 ? globalPropsParams.effectChannel : null, (r96 & 268435456) != 0 ? globalPropsParams.versionName : null, (r96 & 536870912) != 0 ? globalPropsParams.addressBookAccess : null, (r96 & 1073741824) != 0 ? globalPropsParams.rticket : null, (r96 & Integer.MIN_VALUE) != 0 ? globalPropsParams.isAndroidPad : null, (r97 & 1) != 0 ? globalPropsParams.webcastVersion : 0, (r97 & 2) != 0 ? globalPropsParams.padOptType : 0, (r97 & 4) != 0 ? globalPropsParams.containerName : null, (r97 & 8) != 0 ? globalPropsParams.deviceScore : null, (r97 & 16) != 0 ? globalPropsParams.prefetchData : (Map) ZeusTransformUtils.wrapperContextForParams((Object) null, Map.class, "com.byted.broadcast.lite"), (r97 & 32) != 0 ? globalPropsParams.storageData : (Map) ZeusTransformUtils.wrapperContextForParams((Object) null, Map.class, "com.byted.broadcast.lite"), (r97 & 64) != 0 ? globalPropsParams.fromCache : false);
        return a2;
    }
}

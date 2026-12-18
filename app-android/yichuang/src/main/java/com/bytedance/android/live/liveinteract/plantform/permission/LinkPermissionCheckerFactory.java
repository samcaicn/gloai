package com.bytedance.android.live.liveinteract.plantform.permission;

import com.bytedance.android.live.liveinteract.plantform.permission.checker_.AndroidCameraPermissionChecker;
import com.bytedance.android.live.liveinteract.plantform.permission.checker_.AndroidPermissionChecker;
import com.bytedance.android.live.liveinteract.plantform.permission.checker_.CurrUserLoginChecker;
import com.bytedance.android.live.liveinteract.plantform.permission.checker_.InteractPluginChecker;
import com.bytedance.android.live.liveinteract.plantform.permission.checker_.ServerCameraChecker;
import com.bytedance.android.live.liveinteract.plantform.permission.checker_.ServerPermissionChecker;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.foundation.IHostPlugin;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* compiled from: LinkPermissionCheckerFactory.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007J\u0010\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006H\u0007J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006H\u0007J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/bytedance/android/live/liveinteract/plantform/permission/LinkPermissionCheckerFactory;", "", "()V", "OPENLIVE_PLUGIN", "", "createAndroidCameraChecker", "Lcom/bytedance/android/live/liveinteract/plantform/permission/Checker;", "isKtvCamera", "", "createCameraChecker", "createChecker", "Lcom/bytedance/android/live/liveinteract/plantform/permission/model/LinkCheckResult;", "getNormalChecker", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.plantform.f.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LinkPermissionCheckerFactory {
    public static final LinkPermissionCheckerFactory a = new LinkPermissionCheckerFactory();

    private LinkPermissionCheckerFactory() {
    }

    @JvmStatic
    public static final Checker<LinkCheckResult> a() {
        return a.c();
    }

    @JvmStatic
    public static final Checker<Object> b() {
        return (Checker) ZeusTransformUtils.preCheckCast(new ServerCameraChecker((Checker) ZeusTransformUtils.preCheckCast(new AndroidCameraPermissionChecker(false, 1, null), Checker.class, "com.byted.broadcast.lite")), Checker.class, "com.byted.broadcast.lite");
    }

    public static /* synthetic */ Checker a(boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return a(z);
    }

    @JvmStatic
    public static final Checker<Object> a(boolean z) {
        return (Checker) ZeusTransformUtils.preCheckCast(new AndroidCameraPermissionChecker(z), Checker.class, "com.byted.broadcast.lite");
    }

    private final Checker<LinkCheckResult> c() {
        AndroidPermissionChecker androidPermissionChecker = new AndroidPermissionChecker((Checker) ZeusTransformUtils.preCheckCast(new CurrUserLoginChecker(), Checker.class, "com.byted.broadcast.lite"));
        IHostPlugin iHostPlugin = (IHostPlugin) ZeusTransformUtils.preCheckCast(e.a(IHostPlugin.class), IHostPlugin.class, "com.byted.broadcast.lite");
        if (iHostPlugin == null || !iHostPlugin.checkPluginInstalled("com.bytedance.android.openlive.plugin")) {
            return (Checker) ZeusTransformUtils.preCheckCast(new ServerPermissionChecker((Checker) ZeusTransformUtils.preCheckCast(androidPermissionChecker, Checker.class, "com.byted.broadcast.lite")), Checker.class, "com.byted.broadcast.lite");
        }
        return (Checker) ZeusTransformUtils.preCheckCast(new ServerPermissionChecker((Checker) ZeusTransformUtils.preCheckCast(new InteractPluginChecker((Checker) ZeusTransformUtils.preCheckCast(androidPermissionChecker, Checker.class, "com.byted.broadcast.lite")), Checker.class, "com.byted.broadcast.lite")), Checker.class, "com.byted.broadcast.lite");
    }
}

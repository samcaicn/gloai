package com.bytedance.android.livesdk.player.utils;

import android.content.Context;
import android.telephony.TelephonyManager;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* compiled from: PlayerTelephonyManagerUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0007J\u000f\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/bytedance/android/livesdk/player/utils/PlayerTelephonyManagerUtils;", "", "()V", "getNetworkOperatorCode", "", "getNetworkType", "", "()Ljava/lang/Integer;", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.bytedance.android.livesdk.player.e.i, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class PlayerTelephonyManagerUtils {
    public static final PlayerTelephonyManagerUtils a = new PlayerTelephonyManagerUtils();

    private PlayerTelephonyManagerUtils() {
    }

    @JvmStatic
    public static final Integer a() {
        Context context;
        ILivePlayerHostService hostService = LivePlayerService.INSTANCE.hostService();
        Object systemService = (hostService == null || (context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(hostService.context(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) ? null : context.getSystemService("phone");
        TelephonyManager telephonyManager = (TelephonyManager) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(systemService, TelephonyManager.class) ? systemService : null, TelephonyManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (telephonyManager == null) {
            return 0;
        }
        return Integer.valueOf(telephonyManager.getNetworkType());
    }

    @JvmStatic
    public static final String b() {
        Context context;
        ILivePlayerHostService hostService = LivePlayerService.INSTANCE.hostService();
        Object systemService = (hostService == null || (context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(hostService.context(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) ? null : context.getSystemService("phone");
        Objects.requireNonNull(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        return ((TelephonyManager) ZeusTransformUtils.preCheckCast(systemService, TelephonyManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getNetworkOperator();
    }
}

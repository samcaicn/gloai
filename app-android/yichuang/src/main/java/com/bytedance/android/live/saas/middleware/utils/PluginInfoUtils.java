package com.bytedance.android.live.saas.middleware.utils;

import android.util.Log;
import android.util.Pair;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.common.utility.reflect.JavaCalls;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: PluginInfoUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\r\u001a\u00020\u0004J\b\u0010\u000e\u001a\u00020\u000fH\u0002J\u0006\u0010\u0010\u001a\u00020\u0007J\u0006\u0010\u0011\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/utils/PluginInfoUtils;", "", "()V", "isBroadcastPlugin", "", "pluginVersion", "Landroid/util/Pair;", "", "", "getPluginVersion", "()Landroid/util/Pair;", "setPluginVersion", "(Landroid/util/Pair;)V", "checkBroadcastPlugin", "checkPluginVersion", "", "getPluginVersionCode", "getPluginVersionName", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PluginInfoUtils {
    public static final PluginInfoUtils INSTANCE = new PluginInfoUtils();
    private static boolean isBroadcastPlugin;
    private static Pair<Long, String> pluginVersion;

    private PluginInfoUtils() {
    }

    public final Pair<Long, String> getPluginVersion() {
        return pluginVersion;
    }

    public final void setPluginVersion(Pair<Long, String> pair) {
        pluginVersion = pair;
    }

    public final long getPluginVersionCode() {
        Long l;
        checkPluginVersion();
        Pair<Long, String> pair = pluginVersion;
        return (pair == null || (l = (Long) ZeusTransformUtils.preCheckCast(pair.first, Long.class, "com.byted.broadcast.lite")) == null) ? 2114 : l.longValue();
    }

    public final String getPluginVersionName() {
        String str;
        checkPluginVersion();
        Pair<Long, String> pair = pluginVersion;
        return (pair == null || (str = (String) ZeusTransformUtils.preCheckCast(pair.second, String.class, "com.byted.broadcast.lite")) == null) ? "2.1.1.4" : str;
    }

    private final void checkPluginVersion() {
        if (pluginVersion == null) {
            pluginVersion = (Pair) ZeusTransformUtils.preCheckCast(JavaCalls.callStaticMethod("com.bytedance.android.openlive.plugin.LivePluginApplication", "getPluginVersion", new Object[0]), Pair.class, "com.byted.broadcast.lite");
        }
        if (pluginVersion == null) {
            pluginVersion = (Pair) ZeusTransformUtils.preCheckCast(JavaCalls.callStaticMethod("com.bytedance.android.openbroadcast.plugin.BroadcastPluginApplication", "getPluginVersion", new Object[0]), Pair.class, "com.byted.broadcast.lite");
        }
    }

    public final boolean checkBroadcastPlugin() {
        if (isBroadcastPlugin) {
            return true;
        }
        try {
            ZeusTransformUtils.forName("com.bytedance.android.openbroadcast.plugin.BroadcastPluginApplication", "com.byted.broadcast.lite");
            isBroadcastPlugin = true;
            return true;
        } catch (Exception e) {
            Log.d("PluginInfoUtils", "Meet exception when find broadcast class", (Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, "com.byted.broadcast.lite"));
            return false;
        }
    }
}

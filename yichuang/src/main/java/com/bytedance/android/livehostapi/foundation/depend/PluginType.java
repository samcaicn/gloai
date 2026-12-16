package com.bytedance.android.livehostapi.foundation.depend;

import android.content.Context;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.foundation.IHostPlugin;
import com.bytedance.android.livehostapi.platform.IHostMonitor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public enum PluginType {
    BaseSo("base_so", true, "com.ss.android.live.baseso"),
    LiveResource("live_engine", true, "com.ss.android.open.live.resource") { // from class: com.bytedance.android.livehostapi.foundation.depend.PluginType.1
        @Override // com.bytedance.android.livehostapi.foundation.depend.PluginType
        public void load(Context context, boolean z) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            try {
                IHostPlugin iHostPlugin = (IHostPlugin) ZeusTransformUtils.preCheckCast(e.a(IHostPlugin.class), IHostPlugin.class, "com.byted.broadcast.lite");
                if (!z) {
                    return;
                }
                try {
                    iHostPlugin.loadLibrary(0, context2, PluginType.LiveResource.getPackageName(), "lens", getClass().getClassLoader());
                } catch (Throwable unused) {
                }
                try {
                    iHostPlugin.loadLibrary(0, context2, PluginType.LiveResource.getPackageName(), "ttquic", getClass().getClassLoader());
                } catch (Throwable unused2) {
                }
                iHostPlugin.loadLibrary(1, context2, PluginType.LiveResource.getPackageName(), "avframework", getClass().getClassLoader());
                iHostPlugin.loadLibrary(0, context2, PluginType.LiveResource.getPackageName(), "ies_render", getClass().getClassLoader());
                try {
                    iHostPlugin.loadLibrary(0, context2, PluginType.LiveResource.getPackageName(), "agora", getClass().getClassLoader());
                } catch (Throwable unused3) {
                }
                try {
                    iHostPlugin.loadLibrary(0, context2, PluginType.LiveResource.getPackageName(), "zegoliveroom", getClass().getClassLoader());
                } catch (Throwable unused4) {
                }
                try {
                    iHostPlugin.loadLibrary(1, context2, PluginType.LiveResource.getPackageName(), "bytertc", getClass().getClassLoader());
                } catch (Throwable unused5) {
                }
            } catch (Throwable th) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("message", th.getMessage());
                    jSONObject.put("service", "hotsoon_live_soplugin_load_failed");
                    ((IHostMonitor) ZeusTransformUtils.preCheckCast(e.a(IHostMonitor.class), IHostMonitor.class, "com.byted.broadcast.lite")).monitorStatusRate("ttlive_soplugin_load_error", 1, PluginType.generateFinalExtra(jSONObject));
                } catch (Throwable unused6) {
                }
                th.printStackTrace();
            }
        }
    },
    Camera("camera", true, "com.ss.android.ugc.live.liveshortvideo_so"),
    LiveSDK("live_sdk", true, "com.ss.android.ies.live.sdk"),
    Player("player", false, "com.ss.android.ugc.live.player"),
    XGPlayer("player", false, "com.ss.ttm"),
    LITE_PLAYER_CONTAINER("player", false, "com.bytedance.common.plugin.lite"),
    Live("liveplugin", false, "com.bytedance.android.liveplugin"),
    MiniGameEngine("minigamelite", true, "com.ss.android.ugc.aweme.minigamelite") { // from class: com.bytedance.android.livehostapi.foundation.depend.PluginType.2
        @Override // com.bytedance.android.livehostapi.foundation.depend.PluginType
        public boolean isInstalled() {
            return ((IHostPlugin) ZeusTransformUtils.preCheckCast(e.a(IHostPlugin.class), IHostPlugin.class, "com.byted.broadcast.lite")).checkPluginInstalled(getPackageName());
        }
    };

    private final boolean mNeedPreload;
    private final String mPackageName;
    private final String mType;

    public void load(Context context, boolean z) {
    }

    public static PluginType valueOf(String str) {
        return (PluginType) ZeusTransformUtils.preCheckCast(Enum.valueOf(PluginType.class, str), PluginType.class, "com.byted.broadcast.lite");
    }

    PluginType(String str, boolean z, String str2) {
        this.mType = str;
        this.mNeedPreload = z;
        this.mPackageName = str2;
    }

    public String getType() {
        return this.mType;
    }

    public String getPackageName() {
        return this.mPackageName;
    }

    public boolean isInstalled() {
        IHostPlugin iHostPlugin = (IHostPlugin) ZeusTransformUtils.preCheckCast(e.a(IHostPlugin.class), IHostPlugin.class, "com.byted.broadcast.lite");
        return iHostPlugin.isFull() || iHostPlugin.checkPluginInstalled(getPackageName());
    }

    public void checkInstall(Context context, IHostPlugin.Callback callback) {
        checkInstall((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "", (IHostPlugin.Callback) ZeusTransformUtils.wrapperContextForParams(callback, IHostPlugin.Callback.class, "com.byted.broadcast.lite"));
    }

    public void checkInstall(Context context, String str, IHostPlugin.Callback callback) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        IHostPlugin.Callback callback2 = (IHostPlugin.Callback) ZeusTransformUtils.wrapperContextForParams(callback, IHostPlugin.Callback.class, "com.byted.broadcast.lite");
        if (!isInstalled()) {
            ((IHostPlugin) ZeusTransformUtils.preCheckCast(e.a(IHostPlugin.class), IHostPlugin.class, "com.byted.broadcast.lite")).check(context2, this, str, callback2);
        } else if (callback2 != null) {
            callback2.onSuccess(getPackageName());
        }
    }

    public void checkInstall(Context context, String str, IHostPlugin.Callback callback, boolean z) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        IHostPlugin.Callback callback2 = (IHostPlugin.Callback) ZeusTransformUtils.wrapperContextForParams(callback, IHostPlugin.Callback.class, "com.byted.broadcast.lite");
        if (!isInstalled()) {
            ((IHostPlugin) ZeusTransformUtils.preCheckCast(e.a(IHostPlugin.class), IHostPlugin.class, "com.byted.broadcast.lite")).check(context2, this, str, callback2, z);
        } else if (callback2 != null) {
            callback2.onSuccess(getPackageName());
        }
    }

    public void preload() {
        ((IHostPlugin) ZeusTransformUtils.preCheckCast(e.a(IHostPlugin.class), IHostPlugin.class, "com.byted.broadcast.lite")).preload(getPackageName());
    }

    public boolean isNeedPreload() {
        return this.mNeedPreload;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JSONObject generateFinalExtra(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("tag", "ttlive_sdk");
            jSONObject2.put("ttlive_sdk_version", String.valueOf(2114));
            if (jSONObject != null) {
                jSONObject2.put("extra", jSONObject);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject2;
    }
}

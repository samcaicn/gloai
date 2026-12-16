package com.bytedance.android.openlive.wrapper;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.ss.com.vboost.b;
import android.ss.com.vboost.e;
import com.bytedance.android.live.core.b.a;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ar;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livehostapi.wrap.AbsHostAction;
import com.bytedance.android.liveplugin.api.DefaultHostActionParam;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.openlive.Live;
import com.bytedance.applog.server.Api;
import com.bytedance.common.jato.Jato;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: LiveHostActionWrapper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J \u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J(\u0010\u0011\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0006H\u0016J\b\u0010\u0018\u001a\u00020\fH\u0016J\u0010\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u000eH\u0002J\u001c\u0010\u001b\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000eH\u0016J \u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\nH\u0016J&\u0010\u001d\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J$\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0 H\u0016J\u001a\u0010!\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\"\u001a\u00020#H\u0016J\u0018\u0010$\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0018\u0010%\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n2\u0006\u0010&\u001a\u00020\u000eH\u0016J \u0010'\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n2\u0006\u0010(\u001a\u00020)2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0018\u0010*\u001a\u00020\u00062\u0006\u0010+\u001a\u00020#2\u0006\u0010,\u001a\u00020#H\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/bytedance/android/openlive/wrapper/LiveHostActionWrapper;", "Lcom/bytedance/android/livehostapi/wrap/AbsHostAction;", "param", "Lcom/bytedance/android/liveplugin/api/DefaultHostActionParam;", "(Lcom/bytedance/android/liveplugin/api/DefaultHostActionParam;)V", "finishLivePlayActivity", "", "getScanQRIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "handleSchema", "", ILiveRoomPlayFragment.ENTER_ROOM_SCHEME, "", "bundle", "Landroid/os/Bundle;", "handleSchemaWithCallback", "s", "jsonObject", "Lorg/json/JSONObject;", "schemeCallback", "Lcom/bytedance/android/livehostapi/platform/IHostAction$SchemeCallback;", "initLynxEnv", "isCanOpenHostProfilePage", "isInvalidScheme", "scheme", "openLiveBrowser", "url", "openLiveLynx", "openUserProfilePage", "userId", "", "requestBlockGc", Api.KEY_DURATION, "", "startBroadcast", "startFeed", "feedParamsString", "startLive", "roomId", "", "startVBoost", "scene", "timeout", "live-host-integration-default_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LiveHostActionWrapper extends AbsHostAction {
    private final DefaultHostActionParam param;

    private final boolean isInvalidScheme(String scheme) {
        return false;
    }

    public boolean handleSchemaWithCallback(Context context, String s, JSONObject jsonObject, IHostAction.SchemeCallback schemeCallback) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        IHostAction.SchemeCallback schemeCallback2 = (IHostAction.SchemeCallback) ZeusTransformUtils.wrapperContextForParams(schemeCallback, IHostAction.SchemeCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(context2, "context");
        l.d(s, "s");
        l.d(jsonObject, "jsonObject");
        l.d(schemeCallback2, "schemeCallback");
        return false;
    }

    public void initLynxEnv() {
    }

    public LiveHostActionWrapper(DefaultHostActionParam defaultHostActionParam) {
        this.param = defaultHostActionParam;
    }

    public void openLiveLynx(String url, Bundle bundle, Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        DefaultHostActionParam defaultHostActionParam = this.param;
        if (defaultHostActionParam != null) {
            defaultHostActionParam.openLiveLynx(url, bundle, context2);
        }
    }

    public void openLiveBrowser(String url, Bundle bundle, Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(url, "url");
        l.d(bundle, "bundle");
        l.d(context2, "context");
        DefaultHostActionParam defaultHostActionParam = this.param;
        if (defaultHostActionParam != null) {
            defaultHostActionParam.openLiveBrowser(url, bundle, context2);
        }
    }

    public void openLiveBrowser(Context context, String url) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        DefaultHostActionParam defaultHostActionParam = this.param;
        if (defaultHostActionParam != null) {
            defaultHostActionParam.openLiveBrowser(context2, url);
        }
    }

    public boolean isCanOpenHostProfilePage() {
        DefaultHostActionParam defaultHostActionParam = this.param;
        if (defaultHostActionParam != null) {
            return defaultHostActionParam.isCanOpenHostProfilePage();
        }
        return false;
    }

    public void openUserProfilePage(String userId, Map<String, String> bundle) {
        Map map = (Map) ZeusTransformUtils.wrapperContextForParams(bundle, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(userId, "userId");
        l.d(map, "bundle");
        DefaultHostActionParam defaultHostActionParam = this.param;
        if (defaultHostActionParam != null) {
            defaultHostActionParam.openUserProfilePage(userId, map);
        }
    }

    public void finishLivePlayActivity() {
        DefaultHostActionParam defaultHostActionParam = this.param;
        if (defaultHostActionParam != null) {
            defaultHostActionParam.finishLivePlayActivity();
        }
    }

    public Intent getScanQRIntent(Context context) {
        Intent scanQRIntent;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(context2, "context");
        DefaultHostActionParam defaultHostActionParam = this.param;
        return (defaultHostActionParam == null || (scanQRIntent = defaultHostActionParam.getScanQRIntent(context2)) == null) ? new Intent() : scanQRIntent;
    }

    public boolean handleSchema(Context context, String schema, Bundle bundle) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(context2, "context");
        l.d(schema, ILiveRoomPlayFragment.ENTER_ROOM_SCHEME);
        l.d(bundle, "bundle");
        DefaultHostActionParam defaultHostActionParam = this.param;
        if (defaultHostActionParam != null) {
            return defaultHostActionParam.handleSchema(context2, schema, bundle);
        }
        return false;
    }

    public void startLive(Context context, long roomId, Bundle bundle) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(context2, "context");
        l.d(bundle, "bundle");
        DefaultHostActionParam defaultHostActionParam = this.param;
        if (defaultHostActionParam != null) {
            defaultHostActionParam.startLive(context2, roomId, bundle);
        }
    }

    public void startBroadcast(Context context, Bundle bundle) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(context2, "context");
        l.d(bundle, "bundle");
        DefaultHostActionParam defaultHostActionParam = this.param;
        if (defaultHostActionParam != null) {
            defaultHostActionParam.startBroadcast(context2, bundle);
        }
    }

    public void startFeed(Context context, String feedParamsString) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(context2, "context");
        l.d(feedParamsString, "feedParamsString");
        DefaultHostActionParam defaultHostActionParam = this.param;
        if (defaultHostActionParam != null) {
            defaultHostActionParam.startFeed(context2, feedParamsString);
        }
    }

    public void requestBlockGc(Context context, int duration) {
        if (Live.INSTANCE.getEnableGcVBoost()) {
            try {
                Jato.requestBlockGc(duration);
            } catch (Throwable th) {
                a.b("LiveHostActionWrapper", "requestBlockGc: error.", th);
            }
        }
    }

    public void startVBoost(int scene, int timeout) {
        if (Live.INSTANCE.getEnableGcVBoost() && timeout > 0) {
            int a = ar.a("debug.ttlive.start.vboost.state", 0);
            SettingKey settingKey = LiveConfigSettingKeys.LIVE_TOB_USE_CPU_BOOST_OR_VBOOST;
            l.b(settingKey, "LiveConfigSettingKeys.LI…B_USE_CPU_BOOST_OR_VBOOST");
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if ((num != null && num.intValue() == 0) || a == 0) {
                return;
            }
            SettingKey settingKey2 = LiveConfigSettingKeys.LIVE_TOB_USE_CPU_BOOST_OR_VBOOST;
            l.b(settingKey2, "LiveConfigSettingKeys.LI…B_USE_CPU_BOOST_OR_VBOOST");
            Integer num2 = (Integer) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if ((num2 != null && num2.intValue() == 1) || a == 1) {
                try {
                    Jato.tryCpuBoost(timeout);
                    return;
                } catch (Throwable th) {
                    a.b("LiveHostActionWrapper", "startVBoost: tryCpuBoost error(scene=" + scene + ", timeout=" + timeout + ").", th);
                    return;
                }
            }
            SettingKey settingKey3 = LiveConfigSettingKeys.LIVE_TOB_USE_CPU_BOOST_OR_VBOOST;
            l.b(settingKey3, "LiveConfigSettingKeys.LI…B_USE_CPU_BOOST_OR_VBOOST");
            Integer num3 = (Integer) ZeusTransformUtils.preCheckCast(settingKey3.getValue(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if ((num3 != null && num3.intValue() == 2) || a == 2) {
                try {
                    if (scene == 0) {
                        b.a(e.g, timeout);
                    } else if (scene == 1) {
                        b.a(e.u, timeout);
                    } else if (scene == 2) {
                        b.a(e.v, timeout);
                    } else if (scene != 3) {
                    } else {
                        b.a(e.w, timeout);
                    }
                } catch (Throwable th2) {
                    a.b("LiveHostActionWrapper", "startVBoost: requestOptimizedScene error(scene=" + scene + ", timeout=" + timeout + ").", th2);
                }
            }
        }
    }
}

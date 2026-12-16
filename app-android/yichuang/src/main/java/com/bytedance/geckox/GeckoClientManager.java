package com.bytedance.geckox;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.GeckoConfig;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.o;
import kotlin.p;

/* compiled from: GeckoClientManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u0005J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0006R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/bytedance/geckox/GeckoClientManager;", "", "()V", "geckoClientRegister", "", "", "Lcom/bytedance/geckox/GeckoClient;", "getGeckoClientFromRegister", "accessKey", "registerGeckoClient", "", "client", "geckox_noasanRelease"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class GeckoClientManager {
    public static final GeckoClientManager INSTANCE = new GeckoClientManager();
    private static final Map<String, GeckoClient> geckoClientRegister = (Map) ZeusTransformUtils.preCheckCast(new ConcurrentHashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);

    private GeckoClientManager() {
    }

    public final void registerGeckoClient(String accessKey, GeckoClient client) {
        l.d(accessKey, "accessKey");
        l.d(client, "client");
        Map<String, GeckoClient> map = geckoClientRegister;
        if (map.get(accessKey) == null) {
            map.put(accessKey, client);
        }
    }

    public final GeckoClient getGeckoClientFromRegister(String accessKey) {
        Object f;
        GeckoClient geckoClient;
        l.d(accessKey, "accessKey");
        Map<String, GeckoClient> map = geckoClientRegister;
        if (map.get(accessKey) != null) {
            return (GeckoClient) ZeusTransformUtils.preCheckCast(map.get(accessKey), GeckoClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        try {
            o.a aVar = o.a;
            GeckoGlobalManager inst = GeckoGlobalManager.inst();
            l.b(inst, "GeckoGlobalManager.inst()");
            Map<String, String> accessKeyDirs = inst.getAccessKeyDirs();
            if (accessKeyDirs.containsKey(accessKey)) {
                GeckoGlobalManager inst2 = GeckoGlobalManager.inst();
                l.b(inst2, "GeckoGlobalManager.inst()");
                GeckoGlobalConfig globalConfig = inst2.getGlobalConfig();
                l.b(globalConfig, "geckoConfig");
                geckoClient = GeckoClient.create(new GeckoConfig.Builder((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(globalConfig.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).appId(globalConfig.getAppId()).appVersion(globalConfig.getAppVersion()).deviceId(globalConfig.getDeviceId()).netStack(globalConfig.getNetWork()).statisticMonitor(globalConfig.getStatisticMonitor()).host(globalConfig.getHost()).accessKey(accessKey).allLocalAccessKeys(accessKey).resRootDir(new File((String) ZeusTransformUtils.preCheckCast(accessKeyDirs.get(accessKey), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))).build());
            } else {
                geckoClient = null;
            }
            f = o.f(geckoClient);
        } catch (Throwable th) {
            o.a aVar2 = o.a;
            f = o.f(p.a(th));
        }
        return (GeckoClient) ZeusTransformUtils.preCheckCast(o.b(f) ? null : f, GeckoClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}

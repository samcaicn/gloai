package com.bytedance.sdk.open.aweme.c.c;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.date.DateDef;
import com.bytedance.sdk.open.aweme.c.c.g;
import com.bytedance.sdk.open.aweme.core.OpenHostInfoService;
import com.bytedance.sdk.open.aweme.core.OpenServiceManager;
import com.bytedance.sdk.open.aweme.core.net.OpenHostRequest;
import com.bytedance.sdk.open.aweme.core.net.OpenHostResponse;
import com.bytedance.sdk.open.aweme.f.i;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d {
    protected b a;
    private Context b;
    private volatile int c;
    private volatile long d;
    private volatile boolean e;
    private final List<Integer> f;
    private e g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class a implements Runnable {
        final /* synthetic */ boolean a;
        final /* synthetic */ String b;
        final /* synthetic */ Map c;
        final /* synthetic */ d d;

        a(d dVar, boolean z, String str, Map map) {
            Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.d = dVar;
            this.a = z;
            this.b = str;
            this.c = map2;
        }

        @Override // java.lang.Runnable
        public void run() {
            f a;
            f a2 = this.d.g.a();
            if (!this.d.a(this.a, a2)) {
                com.bytedance.sdk.open.aweme.f.d.a("OpenSettingsUpdater", "cannot update " + a2.c());
                return;
            }
            synchronized (this) {
                if (this.d.e) {
                    com.bytedance.sdk.open.aweme.f.d.b("OpenSettingsUpdater", "is updating, ignore " + this.b);
                    return;
                }
                this.d.e = true;
                try {
                    try {
                        d dVar = this.d;
                        a = d.a(dVar, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(dVar.b, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), a2, this.c, this.b);
                    } catch (Exception unused) {
                        d.d(this.d);
                    }
                    if (a == null) {
                        d.d(this.d);
                        return;
                    }
                    this.d.c = 0;
                    com.bytedance.sdk.open.a.b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.d.b, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(a.f());
                    boolean a3 = this.d.g.a(a);
                    this.d.a.a(a);
                    if (!a3) {
                        com.bytedance.sdk.open.aweme.f.d.c("OpenSettingsUpdater", "saveSettingsModel fail");
                    }
                } finally {
                    d dVar2 = this.d;
                    dVar2.d = dVar2.a(dVar2.c);
                    this.d.e = false;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface b {
        void a(f fVar);
    }

    public d(Context context, e eVar, b bVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.c = 0;
        this.d = 0L;
        this.e = false;
        this.f = Arrays.asList(0, 60, 60, 120, 240, 600);
        this.b = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.g = eVar;
        this.a = bVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long a(int i) {
        long currentTimeMillis;
        long intValue;
        if (i == 0) {
            currentTimeMillis = System.currentTimeMillis();
            intValue = DateDef.HOUR;
        } else {
            int min = Math.min(i, this.f.size() - 1);
            currentTimeMillis = System.currentTimeMillis();
            intValue = ((Integer) ZeusTransformUtils.preCheckCast(this.f.get(min), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue() * 1000;
        }
        return currentTimeMillis + intValue;
    }

    private f a(Context context, f fVar, Map<String, String> map, String str) throws Exception {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        g.b a2 = new g.b().a((Map<String, String>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).h(fVar.d()).a(fVar.g()).d("Android").e(Build.MODEL).f(Build.BRAND).i(Build.VERSION.RELEASE).a(Build.VERSION.SDK_INT);
        OpenHostInfoService openHostInfoService = (OpenHostInfoService) ZeusTransformUtils.preCheckCast(OpenServiceManager.getInst().getService(OpenHostInfoService.class), OpenHostInfoService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (openHostInfoService != null) {
            a2.a(openHostInfoService.getAppId()).b(openHostInfoService.getAppName()).g(openHostInfoService.getDeviceId()).m(openHostInfoService.getInstallId()).j(openHostInfoService.getChannel()).c(openHostInfoService.getVersionCode()).k(openHostInfoService.getUpdateVersionCode()).l(openHostInfoService.getVersionName());
        }
        g a3 = a2.a();
        com.bytedance.sdk.open.aweme.f.d.b("OpenSettingsUpdater", "requestSettingsModel");
        OpenHostResponse a4 = com.bytedance.sdk.open.aweme.c.b.a.a(context2).a(new OpenHostRequest.Builder(a3.a()).addHostCommonParams(false).get().build());
        h hVar = new h();
        hVar.a = a4.code;
        hVar.b = a4.message;
        try {
            JSONObject jSONObject = new JSONObject(a4.body.stringBody());
            hVar.a(jSONObject);
            boolean equals = TextUtils.equals("success", jSONObject.getString("message"));
            hVar.c = equals;
            if (equals) {
                hVar.f = jSONObject.getJSONObject("data").getString("ctx_infos");
                hVar.e = jSONObject.getJSONObject("data").getJSONObject("vid_info");
                hVar.g = jSONObject.getJSONObject("data").optLong("settings_time", 0L);
                hVar.d = jSONObject.getJSONObject("data").getJSONObject("settings");
            }
        } catch (Exception unused) {
        }
        if (hVar.a != 200) {
            return null;
        }
        return a(fVar, hVar);
    }

    static /* synthetic */ f a(d dVar, Context context, f fVar, Map map, String str) throws Exception {
        return dVar.a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), fVar, (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str);
    }

    private f a(f fVar, h hVar) throws Exception {
        JSONObject jSONObject;
        JSONObject jSONObject2 = hVar.e;
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        JSONObject jSONObject3 = jSONObject2;
        String str = TextUtils.isEmpty(hVar.f) ? "" : hVar.f;
        long j = hVar.g;
        long currentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject4 = new JSONObject();
        if (fVar.c() == 0) {
            JSONObject jSONObject5 = hVar.d;
            if (jSONObject5 != null) {
                jSONObject = jSONObject5;
                return new f(currentTimeMillis, str, jSONObject, jSONObject3, j);
            }
        } else {
            jSONObject4 = new JSONObject(fVar.e().toString());
            JSONObject jSONObject6 = hVar.d;
            if (jSONObject6 != null) {
                Iterator<String> keys = jSONObject6.keys();
                while (keys.hasNext()) {
                    String str2 = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    try {
                        jSONObject4.put(str2, hVar.d.get(str2));
                    } catch (Exception unused) {
                    }
                }
            }
        }
        jSONObject = jSONObject4;
        return new f(currentTimeMillis, str, jSONObject, jSONObject3, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(boolean z, f fVar) {
        if (!com.bytedance.sdk.open.aweme.f.f.a(this.b)) {
            com.bytedance.sdk.open.aweme.f.d.b("OpenSettingsUpdater", "network not available");
            return false;
        }
        if (z) {
            com.bytedance.sdk.open.aweme.f.d.b("OpenSettingsUpdater", "force update");
            return true;
        }
        if (fVar.b()) {
            com.bytedance.sdk.open.aweme.f.d.b("OpenSettingsUpdater", "settings is valid");
            return false;
        }
        if (System.currentTimeMillis() >= this.d) {
            return true;
        }
        com.bytedance.sdk.open.aweme.f.d.b("OpenSettingsUpdater", "frequency limit " + System.currentTimeMillis() + this.d);
        return false;
    }

    static /* synthetic */ int d(d dVar) {
        int i = dVar.c;
        dVar.c = i + 1;
        return i;
    }

    public void a(Map<String, String> map, boolean z, String str) {
        i.a(new a(this, z, str, (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
    }
}

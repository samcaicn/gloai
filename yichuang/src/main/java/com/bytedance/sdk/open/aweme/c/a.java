package com.bytedance.sdk.open.aweme.c;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.sdk.open.aweme.core.OpenEventService;
import com.bytedance.sdk.open.aweme.core.OpenServiceManager;
import com.bytedance.sdk.open.aweme.f.g_;
import com.bytedance.sdk.open.aweme.f.i_;
import com.bytedance.sdk.open.aweme.init.DouYinSdkContext;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    private static volatile OpenEventService a;
    private final long b;
    private final String c;
    private final d d;

    /* renamed from: com.bytedance.sdk.open.aweme.c.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class C0098a {
        private final String b;
        private final long a = System.currentTimeMillis();
        private final c c = new c();

        public C0098a(String str) {
            this.b = str;
            b();
        }

        private void b() {
            this.c.a(Api.KEY_SDK_VERSION, "0.2.0.10");
            if (DouYinSdkContext.inst().getClientKey() != null) {
                this.c.a("client_key", DouYinSdkContext.inst().getClientKey());
            }
            this.c.a("is_open", Integer.valueOf(!g.a() ? 1 : 0));
            try {
                Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(DouYinSdkContext.inst().getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.c.a("douyin_install", Integer.valueOf(com.bytedance.sdk.open.aweme.f.a_.a(context, "com.ss.android.ugc.aweme") ? 1 : 0));
                this.c.a("dylite_install", Integer.valueOf(com.bytedance.sdk.open.aweme.f.a_.a(context, "com.ss.android.ugc.aweme.lite") ? 1 : 0));
            } catch (Exception unused) {
            }
        }

        public C0098a a(String str, Object obj) {
            this.c.a(str, obj);
            return this;
        }

        public C0098a a(JSONObject jSONObject) {
            this.c.a(jSONObject);
            return this;
        }

        public a a() {
            return new a(this.a, this.b, this.c, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            JSONObject jSONObject = new JSONObject();
            try {
                if (a.this.d != null) {
                    a.b(jSONObject, a.this.d.a());
                }
                OpenEventService a = a.a();
                if (a != null) {
                    a.sendEventV3(a.this.c, jSONObject);
                } else if (g.a()) {
                    com.bytedance.sdk.open.aweme.f.d_.d("OpenEvent", "please implement OpenEventService");
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class c implements d {
        private JSONObject a;

        public c a(String str, Object obj) {
            if (str != null && obj != null) {
                try {
                    if (this.a == null) {
                        this.a = new JSONObject();
                    }
                    this.a.put(str, obj);
                } catch (JSONException unused) {
                }
            }
            return this;
        }

        public c a(JSONObject jSONObject) {
            if (this.a == null) {
                this.a = new JSONObject();
            }
            a.b(this.a, jSONObject);
            return this;
        }

        @Override // com.bytedance.sdk.open.aweme.c.a_.d
        public JSONObject a() {
            return this.a;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface d {
        JSONObject a();
    }

    private a(long j, String str, d dVar) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = j;
        this.c = str;
        this.d = dVar2;
    }

    /* synthetic */ a(long j, String str, d dVar, b bVar) {
        this(j, str, (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    static /* synthetic */ OpenEventService a() {
        return c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null || jSONObject2 == null) {
            return;
        }
        try {
            Iterator<String> keys = jSONObject2.keys();
            while (keys.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                jSONObject.put(str, jSONObject2.get(str));
            }
        } catch (Throwable unused) {
        }
    }

    private static OpenEventService c() {
        a = (OpenEventService) ZeusTransformUtils.preCheckCast(OpenServiceManager.getInst().getService(OpenEventService.class), OpenEventService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return a;
    }

    public void b() {
        if (TextUtils.isEmpty(this.c)) {
            return;
        }
        i.a(new b());
    }
}

package com.bytedance.sdk.component.log.impl.e;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.net.Api;
import com.bytedance.sdk.component.log.impl.d.g;
import com.bytedance.sdk.component.log.impl.h;
import com.bytedance.sdk.component.log.impl.i;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.security.SecureRandom;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* compiled from: TrackAdUrlImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c implements b {
    private final Context a;
    private final e b;

    static /* synthetic */ void a(c cVar, List list, String str) {
        cVar.a((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str);
    }

    public c(Context context, e eVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        e eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = eVar2;
    }

    public Context getContext() {
        Context context = this.a;
        return context == null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(i.d().getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : context;
    }

    @Override // com.bytedance.sdk.component.log.impl.e.b
    public void a(String str, List<String> list, boolean z) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!i.d().l().canUseSDK() || list2 == null || list2.size() == 0) {
            return;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            i.d().l().providerLogExecutor().execute(new a(new d(UUID.randomUUID().toString() + "_" + System.currentTimeMillis(), (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), z, 5), str));
        }
    }

    @Override // com.bytedance.sdk.component.log.impl.e.b
    public void a(final String str) {
        if (i.d().l().canUseSDK()) {
            com.bytedance.sdk.component.log.impl.d.i iVar = new com.bytedance.sdk.component.log.impl.d.i("trackFailedUrls") { // from class: com.bytedance.sdk.component.log.impl.e.c.1
                @Override // java.lang.Runnable
                public void run() {
                    new Handler(Looper.getMainLooper()).post(new Runnable(this, c.this.b.a()) { // from class: com.bytedance.sdk.component.log.impl.e.c.1.1
                        final /* synthetic */ List a;
                        final /* synthetic */ AnonymousClass1 b;

                        {
                            List list = (List) ZeusTransformUtils.wrapperContextForParams(r4, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                            this.b = this;
                            this.a = list;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            c.a(c.this, this.a, str);
                        }
                    });
                }
            };
            iVar.a(1);
            i.d().l().providerLogExecutor().execute(iVar);
        }
    }

    private void a(List<d> list, String str) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list2 == null || list2.size() == 0) {
            return;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            i.d().l().providerLogExecutor().execute(new a((d) ZeusTransformUtils.preCheckCast(it.next(), d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TrackAdUrlImpl.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class a extends com.bytedance.sdk.component.log.impl.d.i {
        private final d b;
        private final String c;

        private a(d dVar, String str) {
            super("AdsStats");
            this.b = dVar;
            this.c = str;
        }

        private String c(String str) {
            h logNetDepend;
            if (TextUtils.isEmpty(str)) {
                return str;
            }
            if (str.contains("{TS}") || str.contains("__TS__")) {
                long currentTimeMillis = System.currentTimeMillis();
                str = str.replace("{TS}", String.valueOf(currentTimeMillis)).replace("__TS__", String.valueOf(currentTimeMillis));
            }
            if ((str.contains("{UID}") || str.contains("__UID__")) && !TextUtils.isEmpty(this.c)) {
                str = str.replace("{UID}", this.c).replace("__UID__", this.c);
            }
            com.bytedance.sdk.component.log.impl.f l = i.d().l();
            if (l == null || (logNetDepend = l.getLogNetDepend()) == null) {
                return str;
            }
            String oaid = logNetDepend.getOAID();
            return ((str.contains("{OAID}") || str.contains("__OAID__")) && !TextUtils.isEmpty(oaid)) ? str.replace("{OAID}", oaid).replace("__OAID__", oaid) : str;
        }

        boolean a(String str) {
            return !TextUtils.isEmpty(str) && (str.startsWith("http://") || str.startsWith(Api.SCHEMA_HTTPS));
        }

        String b(String str) {
            if (TextUtils.isEmpty(str)) {
                return str;
            }
            try {
                return str.replace("[ss_random]", String.valueOf(new SecureRandom().nextLong())).replace("[ss_timestamp]", String.valueOf(System.currentTimeMillis()));
            } catch (Exception e) {
                e.printStackTrace();
                return str;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (i.d().l().canUseSDK() && a(this.b.b())) {
                if (this.b.d() == 0) {
                    c.this.b.delete(this.b);
                    return;
                }
                while (this.b.d() > 0) {
                    try {
                        if (this.b.d() == 5) {
                            c.this.b.insert(this.b);
                        }
                    } catch (Throwable unused) {
                    }
                    if (!i.d().l().isAvailableNet((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(c.this.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                        return;
                    }
                    String b = this.b.b();
                    if (i.d().l().sdkType() == 0) {
                        b = c(this.b.b());
                        if (this.b.c()) {
                            b = b(b);
                        }
                    }
                    com.bytedance.sdk.component.log.impl.d.d providerGetExecutor = i.d().l().providerGetExecutor();
                    providerGetExecutor.addHeader("User-Agent", i.d().l().getWebViewUA());
                    providerGetExecutor.setUrl(b);
                    g gVar = null;
                    try {
                        gVar = providerGetExecutor.execute();
                    } catch (Throwable unused2) {
                    }
                    if (gVar != null && gVar.isSuccess()) {
                        c.this.b.delete(this.b);
                        com.bytedance.sdk.component.log.impl.b.c.a("trackurl", "track success : " + this.b.b());
                        return;
                    }
                    com.bytedance.sdk.component.log.impl.b.c.a("trackurl", "track fail : " + this.b.b());
                    d dVar = this.b;
                    dVar.a(dVar.d() + (-1));
                    if (this.b.d() == 0) {
                        c.this.b.delete(this.b);
                        com.bytedance.sdk.component.log.impl.b.c.a("trackurl", "track fail and delete : " + this.b.b());
                        return;
                    }
                    c.this.b.update(this.b);
                }
            }
        }
    }
}

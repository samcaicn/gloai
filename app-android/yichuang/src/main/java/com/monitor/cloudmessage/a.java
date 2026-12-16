package com.monitor.cloudmessage;

import android.content.Context;
import android.os.AsyncTask;
import com.apm.insight.log.ILog;
import com.apm.insight.log.VLog;
import com.apmplus.sdk.cloudmessage.b.e;
import com.monitor.cloudmessage.a.d;
import com.monitor.cloudmessage.c.c;
import com.monitor.cloudmessage.config.SDKCloudInitConfig;
import com.monitor.cloudmessage.d.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* compiled from: CloudMessageManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class a {
    List<b> a;
    public final ExecutorService b;
    volatile String c;

    /* renamed from: e, reason: collision with root package name */
    long f128e;

    /* renamed from: g, reason: collision with root package name */
    private Context f130g;
    private com.monitor.cloudmessage.a.b h;
    private d i;
    private volatile String k;
    private volatile String l;
    private volatile String m;

    /* renamed from: d, reason: collision with root package name */
    volatile WeakReference<Object> f127d = null;
    private final long n = 120000;

    /* renamed from: f, reason: collision with root package name */
    public e f129f = new com.apmplus.sdk.cloudmessage.b.b();
    private volatile boolean j = true;

    public a(SDKCloudInitConfig sDKCloudInitConfig) {
        this.k = "";
        this.c = "";
        this.l = "";
        this.m = "";
        if (sDKCloudInitConfig != null) {
            this.f130g = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(sDKCloudInitConfig.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
            this.c = sDKCloudInitConfig.getAid();
            this.m = sDKCloudInitConfig.getUpdateVersionCode();
            if (sDKCloudInitConfig.getDynamicParams() != null) {
                this.k = sDKCloudInitConfig.getDynamicParams().getUserId();
                this.l = sDKCloudInitConfig.getDynamicParams().getDid();
            }
            com.monitor.cloudmessage.h.d.a = sDKCloudInitConfig.isDebug();
        }
        this.b = (ExecutorService) ZeusTransformUtils.preCheckCast(AsyncTask.THREAD_POOL_EXECUTOR, ExecutorService.class, "com.byted.broadcast.lite");
        ArrayList arrayList = new ArrayList(10);
        com.monitor.cloudmessage.d.a.a aVar = new com.monitor.cloudmessage.d.a.a();
        aVar.a(this.c);
        arrayList.add(aVar);
        this.a = Collections.unmodifiableList(arrayList);
        com.monitor.cloudmessage.f.b a = com.monitor.cloudmessage.f.b.a(this.c);
        a.c = sDKCloudInitConfig;
        a.b = new File(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(sDKCloudInitConfig.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getFilesDir(), "cloud_uploading" + sDKCloudInitConfig.getAid());
        com.monitor.cloudmessage.a.b bVar = this.h;
        if (bVar != null) {
            a(bVar);
            this.h = null;
        }
        d dVar = this.i;
        if (dVar != null) {
            a(dVar);
            this.i = null;
        }
        com.monitor.cloudmessage.a.b bVar2 = new com.monitor.cloudmessage.a.b() { // from class: com.monitor.cloudmessage.a.1
            private List<String> b;

            @Override // com.monitor.cloudmessage.a.b
            public final List<String> a(long j, long j2) {
                List<String> list;
                if (j < j2) {
                    VLog.flush();
                    try {
                        Thread.sleep(1000L);
                    } catch (InterruptedException e2) {
                        e2.printStackTrace();
                    }
                    ILog vLog = VLog.getInstance(a.this.c);
                    if (vLog != null) {
                        this.b = vLog.getFilesOfAllProcesses(j, j2);
                        if (com.monitor.cloudmessage.h.d.a()) {
                            com.monitor.cloudmessage.h.d.b("ApmInsight", "iLog get vlog list size:" + this.b.size());
                        }
                    }
                    if (com.monitor.cloudmessage.h.d.a() && (list = this.b) != null && list.size() > 0) {
                        for (int i = 0; i < this.b.size(); i++) {
                            com.monitor.cloudmessage.h.d.b("ApmInsight", "iLog get vlog List result:" + ((String) ZeusTransformUtils.preCheckCast(this.b.get(i), String.class, "com.byted.broadcast.lite")));
                        }
                    }
                }
                return this.b;
            }

            @Override // com.monitor.cloudmessage.a.c
            public final c a() {
                List<String> list = this.b;
                boolean z = list != null && list.size() > 0;
                return c.a(z, z ? "log file get" : "log file not get", null);
            }
        };
        if (this.j) {
            a(bVar2);
        } else {
            this.h = bVar2;
        }
        if (com.monitor.cloudmessage.f.b.a(this.c).c.isDebug()) {
            com.monitor.cloudmessage.h.d.b("ApmInsight", "CloudMessageManager Init:" + this.c);
        }
    }

    private void a(d dVar) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        if (dVar2 != null) {
            Iterator<b> it = this.a.iterator();
            while (it.hasNext()) {
                b bVar = (b) ZeusTransformUtils.preCheckCast(it.next(), b.class, "com.byted.broadcast.lite");
                if (ZeusTransformUtils.instanceOf(bVar, com.monitor.cloudmessage.d.a.b.class)) {
                    ((com.monitor.cloudmessage.d.a.b) ZeusTransformUtils.preCheckCast(bVar, com.monitor.cloudmessage.d.a.b.class, "com.byted.broadcast.lite")).b = dVar2;
                    return;
                }
            }
        }
    }

    private void a(com.monitor.cloudmessage.a.b bVar) {
        com.monitor.cloudmessage.a.b bVar2 = (com.monitor.cloudmessage.a.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.monitor.cloudmessage.a.b.class, "com.byted.broadcast.lite");
        if (bVar2 != null) {
            Iterator<b> it = this.a.iterator();
            while (it.hasNext()) {
                b bVar3 = (b) ZeusTransformUtils.preCheckCast(it.next(), b.class, "com.byted.broadcast.lite");
                if (ZeusTransformUtils.instanceOf(bVar3, com.monitor.cloudmessage.d.a.a.class)) {
                    ((com.monitor.cloudmessage.d.a.a) ZeusTransformUtils.preCheckCast(bVar3, com.monitor.cloudmessage.d.a.a.class, "com.byted.broadcast.lite")).b = bVar2;
                    return;
                }
            }
        }
    }

    public final void a(Runnable runnable) {
        this.b.execute((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: CloudMessageManager.java */
    /* renamed from: com.monitor.cloudmessage.a$3, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class AnonymousClass3 implements Runnable {
        public AnonymousClass3() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:68:0x0288, code lost:
        
            r4 = (java.lang.String) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r8.getValue(), java.lang.String.class, "com.byted.broadcast.lite");
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void run() {
            /*
                Method dump skipped, instructions count: 793
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.monitor.cloudmessage.a.AnonymousClass3.run():void");
        }
    }

    public static boolean a(JSONObject jSONObject) {
        return jSONObject == null || jSONObject.length() == 0;
    }

    public static byte[] a(String str) {
        if (str != null) {
            try {
                if (str.length() > 0) {
                    return str.getBytes("UTF-8");
                }
            } catch (UnsupportedEncodingException unused) {
                return str.getBytes();
            }
        }
        return null;
    }
}

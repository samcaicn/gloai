package com.bytedance.common.jato;

import android.app.Application;
import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import com.ss.android.ugc.bytex.pthread.base.PThreadExecutorsUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import org.json.JSONObject;

/* compiled from: JatoSdkMonitor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class e {
    private static boolean a;
    private static ExecutorService b = PThreadExecutorsUtils.newFixedThreadPool(1, new ThreadFactory() { // from class: com.bytedance.common.jato.e.1
        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            thread.setName("jato_monitor");
            return thread;
        }
    });

    public static synchronized void a(Context context, a aVar) {
        synchronized (e.class) {
            b.execute(new Runnable((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), aVar) { // from class: com.bytedance.common.jato.e.2
                final /* synthetic */ Context a;
                final /* synthetic */ a b;

                {
                    this.a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(r3, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    this.b = aVar;
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (e.a || this.a == null) {
                        return;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("host_aid", this.b.a());
                        jSONObject.put("update_version_code", this.b.b());
                        jSONObject.put(Api.KEY_APP_VERSION, this.b.c());
                        jSONObject.put("package_name", this.b.d());
                        jSONObject.put(Api.KEY_DEVICE_ID, this.b.e());
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(this.b.g());
                        SDKMonitorUtils.setConfigUrl("2021", arrayList);
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(this.b.f());
                        SDKMonitorUtils.setDefaultReportUrl("2021", arrayList2);
                        Context context2 = this.a;
                        if (!ZeusTransformUtils.instanceOf(context2, Application.class)) {
                            context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.getApplicationContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        }
                        SDKMonitorUtils.initMonitor(context2, "2021", jSONObject, new SDKMonitor.IGetExtendParams() { // from class: com.bytedance.common.jato.e.2.1
                            @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
                            public Map<String, String> getCommonParams() {
                                return null;
                            }

                            @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
                            public String getSessionId() {
                                return null;
                            }
                        });
                    } finally {
                        try {
                        } finally {
                        }
                    }
                }
            });
        }
    }

    public static synchronized SDKMonitor a() {
        SDKMonitor sDKMonitorUtils;
        synchronized (e.class) {
            sDKMonitorUtils = SDKMonitorUtils.getInstance("2021");
        }
        return sDKMonitorUtils;
    }

    public static synchronized ExecutorService b() {
        ExecutorService executorService;
        synchronized (e.class) {
            executorService = b;
        }
        return executorService;
    }

    public static void a(final long j) {
        b.execute(new Runnable() { // from class: com.bytedance.common.jato.e.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("init_cost", j);
                    e.a().monitorDuration("jato_base", jSONObject, null);
                } catch (Throwable unused) {
                }
            }
        });
    }
}

package com.ss.mediakit.net;

import com.ss.mediakit.net.AVMDLNetClient;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import glide.aa;
import glide.ab;
import glide.ac;
import glide.ad;
import glide.e_;
import glide.f_;
import glide.v_;
import glide.x_;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class AVMDLHTTPNetwork extends AVMDLNetClient {
    private static final int HTTP_TIME_OUT = 10;
    public static final v JSON = v.a("application/json");
    private static x mClient;
    private e mCall;

    @Override // com.ss.mediakit.net.AVMDLNetClient
    public void startTask(String str, Map<String, String> map, AVMDLNetClient.CompletionListener completionListener) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        AVMDLNetClient.CompletionListener completionListener2 = (AVMDLNetClient.CompletionListener) ZeusTransformUtils.wrapperContextForParams(completionListener, AVMDLNetClient.CompletionListener.class, "com.byted.broadcast.lite");
        synchronized (AVMDLHTTPNetwork.class) {
            if (mClient == null) {
                mClient = new x().z().a(10L, TimeUnit.SECONDS).c(10L, TimeUnit.SECONDS).b(10L, TimeUnit.SECONDS).a();
            }
        }
        aa.a a = new aa.a().a(str);
        if (map2 != null) {
            Iterator it = map2.keySet().iterator();
            while (it.hasNext()) {
                String str2 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                a.a(str2, (String) ZeusTransformUtils.preCheckCast(map2.get(str2), String.class, "com.byted.broadcast.lite"));
            }
        }
        e a2 = mClient.a(a.c());
        this.mCall = a2;
        a2.a(new f(this, completionListener2) { // from class: com.ss.mediakit.net.AVMDLHTTPNetwork.1
            final /* synthetic */ AVMDLHTTPNetwork this$0;
            final /* synthetic */ AVMDLNetClient.CompletionListener val$listener;

            {
                AVMDLNetClient.CompletionListener completionListener3 = (AVMDLNetClient.CompletionListener) ZeusTransformUtils.wrapperContextForParams(completionListener2, AVMDLNetClient.CompletionListener.class, "com.byted.broadcast.lite");
                this.this$0 = this;
                this.val$listener = completionListener3;
            }

            @Override // glide.f
            public void onFailure(e eVar, IOException iOException) {
                this.val$listener.onCompletion(null, new Error(0, null, null, iOException.toString()));
            }

            @Override // glide.f
            public void onResponse(e eVar, ac acVar) {
                ad adVar;
                Throwable th;
                JSONObject jSONObject;
                try {
                    adVar = acVar.h();
                } catch (Throwable th2) {
                    adVar = null;
                    th = th2;
                }
                try {
                    try {
                        jSONObject = new JSONObject(adVar.f());
                        e = null;
                    } catch (Exception e2) {
                        e = e2;
                        e.printStackTrace();
                        jSONObject = null;
                    }
                    if (e == null && !acVar.d()) {
                        e = new Exception("http fail");
                        acVar.c();
                    }
                    if (adVar != null) {
                        try {
                            adVar.close();
                        } catch (Exception unused) {
                        }
                    }
                    if (e == null) {
                        this.val$listener.onCompletion(jSONObject, null);
                    } else {
                        this.val$listener.onCompletion(jSONObject, new Error(0, null, null, e.toString()));
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (adVar != null) {
                        try {
                            adVar.close();
                        } catch (Exception unused2) {
                        }
                    }
                    throw th;
                }
            }
        });
    }

    @Override // com.ss.mediakit.net.AVMDLNetClient
    public void startTask(String str, Map<String, String> map, JSONObject jSONObject, int i, AVMDLNetClient.CompletionListener completionListener) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        AVMDLNetClient.CompletionListener completionListener2 = (AVMDLNetClient.CompletionListener) ZeusTransformUtils.wrapperContextForParams(completionListener, AVMDLNetClient.CompletionListener.class, "com.byted.broadcast.lite");
        synchronized (AVMDLHTTPNetwork.class) {
            if (mClient == null) {
                mClient = new x().z().a(10L, TimeUnit.SECONDS).c(10L, TimeUnit.SECONDS).b(10L, TimeUnit.SECONDS).a();
            }
        }
        aa.a a = new aa.a().a(str);
        if (map2 != null && map2.size() > 0) {
            Iterator it = map2.keySet().iterator();
            while (it.hasNext()) {
                String str2 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                a.b(str2, (String) ZeusTransformUtils.preCheckCast(map2.get(str2), String.class, "com.byted.broadcast.lite"));
            }
        }
        if (i == 1) {
            a.a(ab.create(JSON, String.valueOf(jSONObject)));
        }
        e a2 = mClient.a(a.c());
        this.mCall = a2;
        a2.a(new f(this, completionListener2) { // from class: com.ss.mediakit.net.AVMDLHTTPNetwork.2
            final /* synthetic */ AVMDLHTTPNetwork this$0;
            final /* synthetic */ AVMDLNetClient.CompletionListener val$listener;

            {
                AVMDLNetClient.CompletionListener completionListener3 = (AVMDLNetClient.CompletionListener) ZeusTransformUtils.wrapperContextForParams(completionListener2, AVMDLNetClient.CompletionListener.class, "com.byted.broadcast.lite");
                this.this$0 = this;
                this.val$listener = completionListener3;
            }

            @Override // glide.f
            public void onFailure(e eVar, IOException iOException) {
                this.val$listener.onCompletion(null, new Error(0, null, null, iOException.toString()));
            }

            @Override // glide.f
            public void onResponse(e eVar, ac acVar) throws IOException {
                ad adVar;
                Throwable th;
                String exc;
                JSONObject jSONObject2;
                try {
                    adVar = acVar.h();
                } catch (Throwable th2) {
                    adVar = null;
                    th = th2;
                }
                try {
                    try {
                        jSONObject2 = new JSONObject(adVar.f());
                        exc = null;
                    } catch (Exception e2) {
                        exc = e2.toString();
                        e2.printStackTrace();
                        jSONObject2 = null;
                    }
                    if (!acVar.d()) {
                        exc = acVar.e();
                        acVar.c();
                    }
                    if (adVar != null) {
                        try {
                            adVar.close();
                        } catch (Exception unused) {
                        }
                    }
                    if (exc == null) {
                        this.val$listener.onCompletion(jSONObject2, null);
                    } else {
                        this.val$listener.onCompletion(jSONObject2, new Error(0, null, null, exc.toString()));
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (adVar != null) {
                        try {
                            adVar.close();
                        } catch (Exception unused2) {
                        }
                    }
                    throw th;
                }
            }
        });
    }

    @Override // com.ss.mediakit.net.AVMDLNetClient
    public void cancel() {
        e eVar = this.mCall;
        if (eVar == null || eVar.e()) {
            return;
        }
        this.mCall.c();
    }
}

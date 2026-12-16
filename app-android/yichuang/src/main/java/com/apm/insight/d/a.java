package com.apm.insight.d;

import android.content.Context;
import com.apm.insight.CrashType;
import com.apm.insight.IUploadCallback;
import com.apm.insight.g;
import com.apm.insight.k.e;
import com.apm.insight.runtime.a.f;
import com.apm.insight.runtime.q;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a {
    public static void a(String str) {
        a(str, null, null, null);
    }

    public static void a(String str, Map<? extends String, ? extends String> map, Map<String, String> map2, IUploadCallback iUploadCallback) {
        a(str, (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"), (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, "com.byted.broadcast.lite"), null, (IUploadCallback) ZeusTransformUtils.wrapperContextForParams(iUploadCallback, IUploadCallback.class, "com.byted.broadcast.lite"));
    }

    public static void a(String str, Map<? extends String, ? extends String> map, Map<String, String> map2, Map<String, String> map3, IUploadCallback iUploadCallback) {
        Map map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        Map map5 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, "com.byted.broadcast.lite");
        Map map6 = (Map) ZeusTransformUtils.wrapperContextForParams(map3, Map.class, "com.byted.broadcast.lite");
        IUploadCallback iUploadCallback2 = (IUploadCallback) ZeusTransformUtils.wrapperContextForParams(iUploadCallback, IUploadCallback.class, "com.byted.broadcast.lite");
        try {
            q.b().a(new Runnable(System.currentTimeMillis(), str, map4, map5, map6, iUploadCallback2) { // from class: com.apm.insight.d.a.1

                /* renamed from: a, reason: collision with root package name */
                final /* synthetic */ long f588a;

                /* renamed from: b, reason: collision with root package name */
                final /* synthetic */ String f589b;

                /* renamed from: c, reason: collision with root package name */
                final /* synthetic */ Map f590c;
                final /* synthetic */ Map d;
                final /* synthetic */ Map e;
                final /* synthetic */ IUploadCallback f;

                {
                    Map map7 = (Map) ZeusTransformUtils.wrapperContextForParams(map4, Map.class, "com.byted.broadcast.lite");
                    Map map8 = (Map) ZeusTransformUtils.wrapperContextForParams(map5, Map.class, "com.byted.broadcast.lite");
                    Map map9 = (Map) ZeusTransformUtils.wrapperContextForParams(map6, Map.class, "com.byted.broadcast.lite");
                    IUploadCallback iUploadCallback3 = (IUploadCallback) ZeusTransformUtils.wrapperContextForParams(iUploadCallback2, IUploadCallback.class, "com.byted.broadcast.lite");
                    this.f590c = map7;
                    this.d = map8;
                    this.e = map9;
                    this.f = iUploadCallback3;
                }

                @Override // java.lang.Runnable
                public void run() {
                    boolean z;
                    try {
                        com.apm.insight.entity.a a2 = f.a().a(CrashType.DART, com.apm.insight.entity.a.a(this.f588a, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.f589b));
                        if (this.f590c != null) {
                            JSONObject optJSONObject = a2.h().optJSONObject("custom");
                            if (optJSONObject == null) {
                                optJSONObject = new JSONObject();
                            }
                            com.apm.insight.entity.a.a(optJSONObject, (Map<? extends String, ? extends String>) this.f590c);
                            a2.a("custom", optJSONObject);
                        }
                        if (this.d != null) {
                            JSONObject optJSONObject2 = a2.h().optJSONObject("custom_long");
                            if (optJSONObject2 == null) {
                                optJSONObject2 = new JSONObject();
                            }
                            com.apm.insight.entity.a.a(optJSONObject2, (Map<? extends String, ? extends String>) this.d);
                            a2.a("custom_long", optJSONObject2);
                        }
                        if (this.e != null) {
                            JSONObject optJSONObject3 = a2.h().optJSONObject("filters");
                            if (optJSONObject3 == null) {
                                optJSONObject3 = new JSONObject();
                                a2.a("filters", optJSONObject3);
                            }
                            com.apm.insight.entity.a.a(optJSONObject3, (Map<? extends String, ? extends String>) this.e);
                        }
                        z = e.a().a(this.f588a, a2.h());
                    } catch (Throwable unused) {
                        z = false;
                    }
                    IUploadCallback iUploadCallback3 = this.f;
                    if (iUploadCallback3 != null) {
                        try {
                            iUploadCallback3.afterUpload(z);
                        } catch (Throwable unused2) {
                        }
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }
}

package com.ss.avframework.livestreamv2.d.a;

import android.content.Context;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.avframework.livestreamv2.d.a.c;
import com.ss.avframework.utils.AVLog;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BmfFunctorBrightenFilter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class b extends a {

    /* renamed from: g, reason: collision with root package name */
    private static final String f716g = "b";
    private c.a h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(Context context, JSONObject jSONObject) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        String str = f716g;
        AVLog.g(str, "load bright module");
        if (c() != 0) {
            return;
        }
        if (context2 != null && jSONObject != null) {
            try {
                jSONObject.getInt("init_fps");
                jSONObject.getInt("normal_fps");
                jSONObject.getInt("long_sw");
                jSONObject.getInt("lum_thre");
                try {
                    try {
                        this.h = c.a.a(c.b.a("Brighten_Module", "c++", "libbmf_hydra.so", ""), (JsonObject) ZeusTransformUtils.preCheckCast(new JsonParser().parse(jSONObject.toString()), JsonObject.class, "com.byted.broadcast.lite"));
                        AVLog.g(str, "load bright module success");
                        return;
                    } catch (Throwable th) {
                        c.a aVar = this.h;
                        if (aVar != null) {
                            try {
                                aVar.a();
                            } catch (Throwable unused) {
                            }
                            this.h = null;
                        }
                        a(-5, f716g, "Create ModuleFunctor failed.", th);
                        return;
                    }
                } catch (Throwable th2) {
                    a(f716g, "Create ModuleInfo failed.", th2);
                    if (th2 == c.a) {
                        this.b = -2;
                        return;
                    } else {
                        this.b = -4;
                        return;
                    }
                }
            } catch (Throwable th3) {
                a(-3, f716g, "Check initParams failed: " + jSONObject, th3);
                return;
            }
        }
        a(-3, str, "Param error. context: " + context2 + ", initParams: " + jSONObject, null);
    }

    @Override // com.ss.avframework.livestreamv2.d.a.a
    public synchronized void a() {
        try {
            c.a aVar = this.h;
            if (aVar != null) {
                aVar.a();
                this.h = null;
            }
        } finally {
        }
    }
}

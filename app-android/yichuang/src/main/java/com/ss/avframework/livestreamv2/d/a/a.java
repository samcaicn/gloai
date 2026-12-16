package com.ss.avframework.livestreamv2.d.a;

import android.content.Context;
import android.util.Log;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.InvocationTargetException;
import org.json.JSONObject;

/* compiled from: BmfBrightenFilter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public abstract class a {

    /* renamed from: g, reason: collision with root package name */
    private static final String f712g = "a";
    protected volatile boolean a = true;
    protected volatile int b = 0;
    protected volatile int c = 0;

    /* renamed from: d, reason: collision with root package name */
    protected volatile int f713d = 0;

    /* renamed from: e, reason: collision with root package name */
    protected long f714e = 0;

    /* renamed from: f, reason: collision with root package name */
    protected final String[] f715f = {"hmp", "bmf_module_sdk", "bmf_hydra"};

    public abstract void a();

    public static a a(Context context, JSONObject jSONObject) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null || jSONObject == null) {
            return null;
        }
        return new b(context2, jSONObject);
    }

    public void a(boolean z) {
        this.a = z;
    }

    public JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("last_code", this.b);
            synchronized (this) {
                jSONObject.put("avg_cost_time", this.f713d > 0 ? Math.round((this.c * 1.0f) / this.f713d) : 0);
                this.c = 0;
                this.f713d = 0;
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public void a(int i, String str, String str2, Throwable th) {
        this.b = i;
        a(f712g, str2, th);
    }

    public static void a(String str, String str2, Throwable th) {
        if (th != null) {
            if (ZeusTransformUtils.instanceOf(th, InvocationTargetException.class)) {
                th = ((InvocationTargetException) ZeusTransformUtils.preCheckCast(th, InvocationTargetException.class, "com.byted.broadcast.lite")).getTargetException();
            }
            str2 = str2 + " stack: " + Log.getStackTraceString(th);
        }
        AVLog.h(str, str2);
    }

    public int c() {
        boolean a;
        String str;
        if (this.b != 0) {
            return this.b;
        }
        for (String str2 : this.f715f) {
            try {
                a = d.a(str2);
                str = "LibraryLoader.loadLibrary(" + str2 + "): " + a;
                AVLog.e(f712g, str);
            } catch (Throwable th) {
                String str3 = f712g;
                a(str3, "", th);
                try {
                    System.loadLibrary(str2);
                    AVLog.e(str3, "System.loadLibrary(" + str2 + ") success");
                } catch (Throwable th2) {
                    a(-1, f712g, "load library (" + str2 + ") failed. ", th2);
                }
            }
            if (!a) {
                throw new Exception(str);
                break;
            }
        }
        return this.b;
    }
}

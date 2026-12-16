package com.apm.insight.k;

import android.content.Context;
import android.text.TextUtils;
import com.apm.insight.CrashType;
import com.apm.insight.Npth;
import com.apm.insight.l.r;
import com.apm.insight.runtime.s;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private static volatile e f687a;

    /* renamed from: b, reason: collision with root package name */
    private volatile Context f688b;

    private e(Context context) {
        this.f688b = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
    }

    public static e a() {
        if (f687a == null) {
            f687a = new e((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.apm.insight.g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        }
        return f687a;
    }

    public void a(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() <= 0) {
            return;
        }
        try {
            String f = f.f();
            File file = new File(com.apm.insight.l.o.a(this.f688b), com.apm.insight.l.o.d());
            com.apm.insight.l.i.a(file, file.getName(), f, jSONObject, f.b());
            if (f.a(f, jSONObject.toString()).a()) {
                com.apm.insight.l.i.a(file);
            }
        } catch (Throwable th) {
            com.apm.insight.l.q.b(th);
        }
    }

    public void a(JSONObject jSONObject, long j, boolean z) {
        File[] fileArr;
        if (jSONObject != null && jSONObject.length() > 0) {
            try {
                String c2 = f.c();
                int i = 0;
                File file = new File(com.apm.insight.l.o.a(this.f688b), com.apm.insight.g.a(j, CrashType.ANR, false, false));
                com.apm.insight.l.i.a(file, file.getName(), c2, jSONObject, f.b());
                if (z && !Npth.isStopUpload()) {
                    jSONObject.put("upload_scene", "direct");
                    jSONObject.put("crash_uuid", file.getName());
                    r.a(jSONObject);
                    if (com.apm.insight.runtime.a.j()) {
                        HashMap<String, s.a> a2 = s.a(j, "anr_trace");
                        fileArr = new File[a2.size() + 2];
                        Iterator<Map.Entry<String, s.a>> it = a2.entrySet().iterator();
                        while (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                            if (!((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite")).equals(com.apm.insight.l.a.c(this.f688b))) {
                                fileArr[i] = com.apm.insight.l.o.a(this.f688b, ((s.a) ZeusTransformUtils.preCheckCast(entry.getValue(), s.a.class, "com.byted.broadcast.lite")).f873b);
                                i++;
                            }
                        }
                    } else {
                        fileArr = new File[2];
                    }
                    fileArr[fileArr.length - 1] = com.apm.insight.l.o.a(this.f688b, com.apm.insight.g.f());
                    fileArr[fileArr.length - 2] = s.a(j);
                    if (!f.a(c2, jSONObject.toString(), fileArr).a()) {
                        return;
                    }
                    com.apm.insight.l.i.a(file);
                    if (!Npth.hasCrash()) {
                        com.apm.insight.l.i.a(com.apm.insight.l.o.e((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.apm.insight.g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")));
                    }
                    com.apm.insight.runtime.h.a(com.apm.insight.l.o.k((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.apm.insight.g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), CrashType.ANR, file.getName());
                }
            } catch (Throwable unused) {
            }
        }
    }

    public boolean a(long j, JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.length() > 0) {
            try {
                String c2 = f.c();
                File file = new File(com.apm.insight.l.o.a(this.f688b), com.apm.insight.l.o.a(com.apm.insight.g.e()));
                com.apm.insight.l.i.a(file, file.getName(), c2, jSONObject, f.a());
                jSONObject.put("upload_scene", "direct");
                r.a(jSONObject);
                if (!f.a(c2, jSONObject.toString(), true).a()) {
                    return false;
                }
                com.apm.insight.l.i.a(file);
                return true;
            } catch (Throwable th) {
                com.apm.insight.l.q.b(th);
            }
        }
        return false;
    }

    public boolean a(String str, String str2, String str3, List<String> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && list2 != null && list2.size() != 0) {
            try {
                return f.a(f.d(), str, str2, str3, list2);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return false;
    }

    public boolean a(JSONObject jSONObject, File file, File file2) {
        try {
            String g = f.g();
            r.a(jSONObject);
            return f.a(g, jSONObject.toString(), file, file2, s.a(System.currentTimeMillis())).a();
        } catch (Throwable th) {
            com.apm.insight.l.q.b(th);
            return false;
        }
    }

    public void b(final JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0) {
            return;
        }
        com.apm.insight.runtime.q.b().a(new Runnable() { // from class: com.apm.insight.k.e.1
            @Override // java.lang.Runnable
            public void run() {
                String c2 = f.c();
                try {
                    jSONObject.put("upload_scene", "direct");
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                f.a(c2, jSONObject.toString(), false);
            }
        });
    }
}

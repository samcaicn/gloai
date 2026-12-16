package com.apm.insight.entity;

import android.text.TextUtils;
import com.apm.insight.CrashType;
import com.apm.insight.f;
import com.apm.insight.l.i;
import com.apm.insight.l.l;
import com.apm.insight.l.q;
import com.apm.insight.l.v;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private static ConcurrentLinkedQueue<f> f603a = new ConcurrentLinkedQueue<>();

    /* renamed from: b, reason: collision with root package name */
    private static ConcurrentHashMap<Integer, f> f604b = new ConcurrentHashMap<>();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface a {
        void a(JSONObject jSONObject);
    }

    public static File a(File file) {
        return new File(file, "all_data.json");
    }

    public static JSONArray a() {
        f fVar;
        JSONArray jSONArray = new JSONArray();
        Iterator<f> it = f603a.iterator();
        while (it.hasNext() && (fVar = (f) ZeusTransformUtils.preCheckCast(it.next(), f.class, "com.byted.broadcast.lite")) != null) {
            jSONArray.put(fVar.d());
        }
        return jSONArray;
    }

    public static JSONArray a(Object obj) {
        JSONArray jSONArray = new JSONArray();
        Iterator<f> it = f603a.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            f fVar = (f) ZeusTransformUtils.preCheckCast(it.next(), f.class, "com.byted.broadcast.lite");
            if (fVar != null && fVar.a(obj)) {
                jSONArray.put(fVar.a(CrashType.JAVA, null, true));
                break;
            }
        }
        return jSONArray;
    }

    public static JSONArray a(Object obj, Throwable th, StackTraceElement[] stackTraceElementArr) {
        Iterator<f> it = f603a.iterator();
        while (it.hasNext()) {
            f fVar = (f) ZeusTransformUtils.preCheckCast(it.next(), f.class, "com.byted.broadcast.lite");
            if (fVar != null && fVar.a(obj)) {
                JSONArray a2 = fVar.a(stackTraceElementArr, th);
                JSONArray jSONArray = new JSONArray();
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("aid", fVar.c());
                    jSONObject.put("lines", a2);
                    jSONArray.put(jSONObject);
                } catch (Throwable unused) {
                }
                return jSONArray;
            }
        }
        return null;
    }

    public static JSONArray a(String str) {
        f fVar;
        JSONArray jSONArray = new JSONArray();
        String[] split = str.split("\n");
        Iterator<f> it = f603a.iterator();
        while (it.hasNext() && (fVar = (f) ZeusTransformUtils.preCheckCast(it.next(), f.class, "com.byted.broadcast.lite")) != null) {
            if (com.apm.insight.runtime.a.b(fVar.c())) {
                JSONArray a2 = fVar.a(split);
                if (!l.a(a2)) {
                    jSONArray.put(fVar.a(CrashType.ANR, a2));
                }
            }
        }
        return jSONArray;
    }

    public static JSONArray a(String str, String str2, JSONArray jSONArray) {
        JSONObject optJSONObject;
        JSONArray jSONArray2 = new JSONArray();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject optJSONObject2 = jSONArray.optJSONObject(i);
            if (optJSONObject2 != null && (optJSONObject = optJSONObject2.optJSONObject("header")) != null) {
                String valueOf = String.valueOf(optJSONObject.opt("aid"));
                if (com.apm.insight.runtime.a.c(valueOf)) {
                    try {
                        String c2 = f.c(valueOf);
                        if (!TextUtils.isEmpty(c2)) {
                            optJSONObject.put("x-auth-token", c2);
                        }
                    } catch (Throwable unused) {
                    }
                    if (!TextUtils.isEmpty(optJSONObject.optString("package"))) {
                        JSONArray optJSONArray = optJSONObject.optJSONArray("so_list");
                        if (!l.a(optJSONArray)) {
                            for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                                if (!str.contains(optJSONArray.optString(i2))) {
                                }
                            }
                        }
                    }
                    jSONArray2.put(optJSONObject2);
                    break;
                }
            }
        }
        return jSONArray2;
    }

    public static JSONArray a(Throwable th, Thread thread, File file) {
        f fVar;
        JSONArray jSONArray = new JSONArray();
        StackTraceElement[] b2 = v.b(th);
        Iterator<f> it = f603a.iterator();
        while (it.hasNext() && (fVar = (f) ZeusTransformUtils.preCheckCast(it.next(), f.class, "com.byted.broadcast.lite")) != null) {
            if (com.apm.insight.runtime.a.a(fVar.c())) {
                JSONArray a2 = fVar.a(b2, th);
                if (!l.a(a2)) {
                    jSONArray.put(fVar.a(CrashType.JAVA, a2));
                }
            } else {
                q.a((Object) ("not enable javaCrash aid: " + fVar.c()));
            }
        }
        if (l.a(jSONArray)) {
            return null;
        }
        if (file != null) {
            try {
                i.a(new File(file, "all_data.json"), jSONArray, false);
            } catch (IOException unused) {
            }
        }
        return jSONArray;
    }

    public static void a(f fVar) {
        f603a.add(fVar);
        if (fVar.e()) {
            f604b.put(4444, fVar);
        }
    }

    public static void a(File file, CrashType crashType) {
        f fVar;
        if (file == null) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<f> it = f603a.iterator();
        while (it.hasNext() && (fVar = (f) ZeusTransformUtils.preCheckCast(it.next(), f.class, "com.byted.broadcast.lite")) != null) {
            if (com.apm.insight.runtime.a.c(fVar.c())) {
                jSONArray.put(fVar.a(crashType));
            } else {
                q.a((Object) ("not enable NativeCrash aid: " + fVar.c()));
            }
        }
        if (l.a(jSONArray)) {
            return;
        }
        try {
            i.a(new File(file, "all_data.json"), jSONArray, false);
        } catch (Exception unused) {
        }
    }

    public static void a(JSONObject jSONObject, JSONArray jSONArray, a aVar) {
        JSONObject optJSONObject;
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        q.a((Object) ("uploadFromFile with allData " + jSONArray));
        JSONArray jSONArray2 = new JSONArray();
        for (int i = 0; i < jSONArray.length() && (optJSONObject = jSONArray.optJSONObject(i)) != null; i++) {
            if (l.a(optJSONObject, 0, "header", "single_upload") == 1) {
                JSONObject jSONObject2 = new JSONObject();
                com.apm.insight.entity.a.b(jSONObject2, jSONObject);
                com.apm.insight.entity.a.b(jSONObject2, optJSONObject);
                aVar2.a(jSONObject2);
            } else {
                try {
                    String c2 = f.c(l.b(optJSONObject, "header", "aid"));
                    if (!TextUtils.isEmpty(c2)) {
                        JSONObject jSONObject3 = (JSONObject) ZeusTransformUtils.preCheckCast(optJSONObject.remove("header"), JSONObject.class, "com.byted.broadcast.lite");
                        jSONObject3.put("x-auth-token", c2);
                        optJSONObject.put("header", jSONObject3);
                    }
                } catch (Throwable unused) {
                }
                jSONArray2.put(optJSONObject);
            }
        }
        if (jSONArray2.length() == 0) {
            return;
        }
        JSONObject jSONObject4 = new JSONObject();
        com.apm.insight.entity.a.b(jSONObject4, jSONObject);
        try {
            jSONObject4.put("all_data", jSONArray2);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        aVar2.a(jSONObject4);
    }

    public static String b(Object obj) {
        Iterator<f> it = f603a.iterator();
        while (it.hasNext()) {
            f fVar = (f) ZeusTransformUtils.preCheckCast(it.next(), f.class, "com.byted.broadcast.lite");
            if (fVar != null && fVar.a(obj)) {
                return fVar.c();
            }
        }
        return null;
    }

    public static JSONArray b() {
        f fVar;
        JSONArray jSONArray = new JSONArray();
        Iterator<f> it = f603a.iterator();
        while (it.hasNext() && (fVar = (f) ZeusTransformUtils.preCheckCast(it.next(), f.class, "com.byted.broadcast.lite")) != null) {
            jSONArray.put(fVar.a((CrashType) null));
        }
        return jSONArray;
    }

    public static JSONArray b(String str) {
        f fVar;
        JSONArray jSONArray = new JSONArray();
        Iterator<f> it = f603a.iterator();
        while (it.hasNext() && (fVar = (f) ZeusTransformUtils.preCheckCast(it.next(), f.class, "com.byted.broadcast.lite")) != null) {
            if (com.apm.insight.runtime.a.d(fVar.c()) && fVar.b(str) != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("aid", fVar.c());
                    jSONObject.put("header", jSONObject2);
                    jSONArray.put(jSONObject);
                } catch (Throwable unused) {
                }
            }
        }
        return jSONArray;
    }

    public static int c() {
        return f603a.size();
    }

    public static List<String> d() {
        f fVar;
        ArrayList arrayList = new ArrayList();
        Iterator<f> it = f603a.iterator();
        while (it.hasNext() && (fVar = (f) ZeusTransformUtils.preCheckCast(it.next(), f.class, "com.byted.broadcast.lite")) != null) {
            arrayList.add(fVar.c());
        }
        return arrayList;
    }
}

package f.d.b.k;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.apm.insight.CrashType;
import f.d.b.l;
import f.d.b.u.i;
import f.d.b.u.p;
import f.d.b.u.u;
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

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class b {
    public static ConcurrentLinkedQueue<l> a = new ConcurrentLinkedQueue<>();
    public static ConcurrentHashMap<Integer, l> b = new ConcurrentHashMap<>();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public interface a {
        void a(JSONObject jSONObject);
    }

    public static File a(File file) {
        return new File(file, "all_data.json");
    }

    @NonNull
    public static JSONArray b() {
        l next;
        JSONArray jSONArray = new JSONArray();
        Iterator<l> it = a.iterator();
        while (it.hasNext() && (next = it.next()) != null) {
            jSONArray.put(next.s());
        }
        return jSONArray;
    }

    @NonNull
    public static JSONArray c(Object obj) {
        JSONArray jSONArray = new JSONArray();
        Iterator<l> it = a.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            l next = it.next();
            if (next != null && next.l(obj)) {
                jSONArray.put(next.g(CrashType.JAVA, null, true));
                break;
            }
        }
        return jSONArray;
    }

    public static JSONArray d(Object obj, Throwable th, StackTraceElement[] stackTraceElementArr) {
        Iterator<l> it = a.iterator();
        while (it.hasNext()) {
            l next = it.next();
            if (next != null && next.l(obj)) {
                JSONArray c2 = next.c(stackTraceElementArr, th);
                JSONArray jSONArray = new JSONArray();
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("aid", next.p());
                    jSONObject.put("lines", c2);
                    jSONArray.put(jSONObject);
                } catch (Throwable unused) {
                }
                return jSONArray;
            }
        }
        return null;
    }

    @NonNull
    public static JSONArray e(String str) {
        l next;
        JSONArray jSONArray = new JSONArray();
        String[] split = str.split("\n");
        Iterator<l> it = a.iterator();
        while (it.hasNext() && (next = it.next()) != null) {
            if (f.d.b.w.b.k(next.p())) {
                JSONArray d2 = next.d(split);
                if (!f.d.b.u.l.f(d2)) {
                    jSONArray.put(next.f(CrashType.ANR, d2));
                }
            }
        }
        return jSONArray;
    }

    @NonNull
    public static JSONArray f(String str, String str2, JSONArray jSONArray) {
        JSONObject optJSONObject;
        JSONArray jSONArray2 = new JSONArray();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject optJSONObject2 = jSONArray.optJSONObject(i);
            if (optJSONObject2 != null && (optJSONObject = optJSONObject2.optJSONObject("header")) != null) {
                String valueOf = String.valueOf(optJSONObject.opt("aid"));
                if (f.d.b.w.b.m(valueOf)) {
                    try {
                        String q = l.q(valueOf);
                        if (!TextUtils.isEmpty(q)) {
                            optJSONObject.put("x-auth-token", q);
                        }
                    } catch (Throwable unused) {
                    }
                    if (!TextUtils.isEmpty(optJSONObject.optString("package"))) {
                        JSONArray optJSONArray = optJSONObject.optJSONArray("so_list");
                        if (!f.d.b.u.l.f(optJSONArray)) {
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

    @Nullable
    public static JSONArray g(Throwable th, Thread thread, @Nullable File file) {
        l next;
        JSONArray jSONArray = new JSONArray();
        StackTraceElement[] t = u.t(th);
        Iterator<l> it = a.iterator();
        while (it.hasNext() && (next = it.next()) != null) {
            if (f.d.b.w.b.i(next.p())) {
                JSONArray c2 = next.c(t, th);
                if (!f.d.b.u.l.f(c2)) {
                    jSONArray.put(next.f(CrashType.JAVA, c2));
                }
            } else {
                p.a("not enable javaCrash aid: " + next.p());
            }
        }
        if (f.d.b.u.l.f(jSONArray)) {
            return null;
        }
        if (file != null) {
            try {
                i.m(new File(file, "all_data.json"), jSONArray, false);
            } catch (IOException unused) {
            }
        }
        return jSONArray;
    }

    public static void h(@NonNull l lVar) {
        a.add(lVar);
        if (lVar.t()) {
            b.put(4444, lVar);
        }
    }

    public static void i(File file, CrashType crashType) {
        l next;
        if (file == null) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<l> it = a.iterator();
        while (it.hasNext() && (next = it.next()) != null) {
            if (f.d.b.w.b.m(next.p())) {
                jSONArray.put(next.e(crashType));
            } else {
                p.a("not enable NativeCrash aid: " + next.p());
            }
        }
        if (f.d.b.u.l.f(jSONArray)) {
            return;
        }
        try {
            i.m(new File(file, "all_data.json"), jSONArray, false);
        } catch (Exception unused) {
        }
    }

    public static void j(JSONObject jSONObject, JSONArray jSONArray, a aVar) {
        JSONObject optJSONObject;
        p.a("uploadFromFile with allData " + jSONArray);
        JSONArray jSONArray2 = new JSONArray();
        for (int i = 0; i < jSONArray.length() && (optJSONObject = jSONArray.optJSONObject(i)) != null; i++) {
            if (f.d.b.u.l.a(optJSONObject, 0, "header", "single_upload") == 1) {
                JSONObject jSONObject2 = new JSONObject();
                f.d.b.k.a.w(jSONObject2, jSONObject);
                f.d.b.k.a.w(jSONObject2, optJSONObject);
                aVar.a(jSONObject2);
            } else {
                try {
                    String q = l.q(f.d.b.u.l.i(optJSONObject, "header", "aid"));
                    if (!TextUtils.isEmpty(q)) {
                        JSONObject jSONObject3 = (JSONObject) optJSONObject.remove("header");
                        jSONObject3.put("x-auth-token", q);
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
        f.d.b.k.a.w(jSONObject4, jSONObject);
        try {
            jSONObject4.put("all_data", jSONArray2);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        aVar.a(jSONObject4);
    }

    @Nullable
    public static String k(Object obj) {
        Iterator<l> it = a.iterator();
        while (it.hasNext()) {
            l next = it.next();
            if (next != null && next.l(obj)) {
                return next.p();
            }
        }
        return null;
    }

    @NonNull
    public static JSONArray l() {
        l next;
        JSONArray jSONArray = new JSONArray();
        Iterator<l> it = a.iterator();
        while (it.hasNext() && (next = it.next()) != null) {
            jSONArray.put(next.e(null));
        }
        return jSONArray;
    }

    public static JSONArray m(String str) {
        l next;
        JSONArray jSONArray = new JSONArray();
        Iterator<l> it = a.iterator();
        while (it.hasNext() && (next = it.next()) != null) {
            if (f.d.b.w.b.o(next.p()) && next.n(str) != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("aid", next.p());
                    jSONObject.put("header", jSONObject2);
                    jSONArray.put(jSONObject);
                } catch (Throwable unused) {
                }
            }
        }
        return jSONArray;
    }

    public static int n() {
        return a.size();
    }

    public static List<String> o() {
        l next;
        ArrayList arrayList = new ArrayList();
        Iterator<l> it = a.iterator();
        while (it.hasNext() && (next = it.next()) != null) {
            arrayList.add(next.p());
        }
        return arrayList;
    }
}

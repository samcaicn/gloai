package com.ss.videoarch.strategy.inferenceEngine.b;

import android.text.TextUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.locks.ReentrantLock;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: OptRecord.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class b {

    /* renamed from: d, reason: collision with root package name */
    private static String f1365d = "(^((([0-9A-Fa-f]{1,4}:){7}(([0-9A-Fa-f]{1,4}){1}|:))|(([0-9A-Fa-f]{1,4}:){6}((:[0-9A-Fa-f]{1,4}){1}|((22[0-3]|2[0-1][0-9]|[0-1][0-9][0-9]|([0-9]){1,2})([.](25[0-5]|2[0-4][0-9]|[0-1][0-9][0-9]|([0-9]){1,2})){3})|:))|(([0-9A-Fa-f]{1,4}:){5}((:[0-9A-Fa-f]{1,4}){1,2}|:((22[0-3]|2[0-1][0-9]|[0-1][0-9][0-9]|([0-9]){1,2})([.](25[0-5]|2[0-4][0-9]|[0-1][0-9][0-9]|([0-9]){1,2})){3})|:))|(([0-9A-Fa-f]{1,4}:){4}((:[0-9A-Fa-f]{1,4}){1,3}|:((22[0-3]|2[0-1][0-9]|[0-1][0-9][0-9]|([0-9]){1,2})([.](25[0-5]|2[0-4][0-9]|[0-1][0-9][0-9]|([0-9]){1,2})){3})|:))|(([0-9A-Fa-f]{1,4}:){3}((:[0-9A-Fa-f]{1,4}){1,4}|:((22[0-3]|2[0-1][0-9]|[0-1][0-9][0-9]|([0-9]){1,2})([.](25[0-5]|2[0-4][0-9]|[0-1][0-9][0-9]|([0-9]){1,2})){3})|:))|(([0-9A-Fa-f]{1,4}:){2}((:[0-9A-Fa-f]{1,4}){1,5}|:((22[0-3]|2[0-1][0-9]|[0-1][0-9][0-9]|([0-9]){1,2})([.](25[0-5]|2[0-4][0-9]|[0-1][0-9][0-9]|([0-9]){1,2})){3})|:))|(([0-9A-Fa-f]{1,4}:){1}((:[0-9A-Fa-f]{1,4}){1,6}|:((22[0-3]|2[0-1][0-9]|[0-1][0-9][0-9]|([0-9]){1,2})([.](25[0-5]|2[0-4][0-9]|[0-1][0-9][0-9]|([0-9]){1,2})){3})|:))|(:((:[0-9A-Fa-f]{1,4}){1,7}|(:[fF]{4}){0,1}:((22[0-3]|2[0-1][0-9]|[0-1][0-9][0-9]|([0-9]){1,2})([.](25[0-5]|2[0-4][0-9]|[0-1][0-9][0-9]|([0-9]){1,2})){3})|:)))$)";
    public final String a;
    public int b;

    /* renamed from: f, reason: collision with root package name */
    private List<String> f1367f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    private List<String> f1368g = new ArrayList();
    private List<String> h = new ArrayList();
    private ReentrantLock i = new ReentrantLock();
    private final List<String> j = new ArrayList(10);
    private final List<String> k = new ArrayList();
    private String l = null;
    public int c = -1;

    /* renamed from: e, reason: collision with root package name */
    private final Random f1366e = new Random(System.currentTimeMillis());

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(String str, int i) {
        this.b = 0;
        this.a = str;
        this.b = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String a(boolean z) {
        this.i.lock();
        List<String> list = this.f1367f;
        if (list != null && !list.isEmpty()) {
            String str = (String) ZeusTransformUtils.preCheckCast(this.f1367f.get(0), String.class, "com.byted.broadcast.lite");
            this.i.unlock();
            return str;
        }
        List<String> list2 = this.h;
        if (list2 != null && !list2.isEmpty()) {
            String str2 = (String) ZeusTransformUtils.preCheckCast(this.h.get(0), String.class, "com.byted.broadcast.lite");
            this.i.unlock();
            return str2;
        }
        List<String> list3 = this.f1368g;
        if (list3 != null && !list3.isEmpty()) {
            Iterator<String> it = this.f1368g.iterator();
            while (it.hasNext()) {
                String str3 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                if (b(str3)) {
                    if (z) {
                        this.i.unlock();
                        return str3;
                    }
                } else if (!z) {
                    this.i.unlock();
                    return str3;
                }
            }
            String str4 = (String) ZeusTransformUtils.preCheckCast(this.f1368g.get(0), String.class, "com.byted.broadcast.lite");
            this.i.unlock();
            return str4;
        }
        this.i.unlock();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public JSONArray a() {
        this.i.lock();
        JSONArray jSONArray = new JSONArray();
        List<String> list = this.f1367f;
        if (list != null && this.h != null) {
            if (!list.isEmpty()) {
                for (int i = 0; i < this.f1367f.size(); i++) {
                    jSONArray.put(this.f1367f.get(i));
                }
            }
            if (!this.h.isEmpty()) {
                for (int i2 = 0; i2 < this.h.size(); i2++) {
                    jSONArray.put(this.h.get(i2));
                }
            }
        }
        this.i.unlock();
        return jSONArray;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<String> b() {
        this.i.lock();
        ArrayList arrayList = new ArrayList();
        List<String> list = this.f1367f;
        if (list != null && !list.isEmpty()) {
            arrayList.addAll(this.f1367f);
        }
        List<String> list2 = this.h;
        if (list2 != null && !list2.isEmpty()) {
            arrayList.addAll(this.h);
        }
        List<String> list3 = this.f1368g;
        if (list3 != null && !list3.isEmpty()) {
            arrayList.addAll(this.f1368g);
        }
        this.i.unlock();
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public JSONObject c() {
        this.i.lock();
        JSONObject jSONObject = new JSONObject();
        List<String> list = this.f1368g;
        if (list != null && list.size() != 0) {
            Iterator<String> it = this.f1368g.iterator();
            while (it.hasNext()) {
                try {
                    jSONObject.put((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite"), "local_dns");
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            }
        }
        List<String> list2 = this.h;
        if (list2 != null && list2.size() != 0) {
            Iterator<String> it2 = this.h.iterator();
            while (it2.hasNext()) {
                try {
                    jSONObject.put((String) ZeusTransformUtils.preCheckCast(it2.next(), String.class, "com.byted.broadcast.lite"), "remote_local_dns");
                } catch (JSONException e3) {
                    e3.printStackTrace();
                }
            }
        }
        List<String> list3 = this.f1367f;
        if (list3 != null && list3.size() != 0) {
            Iterator<String> it3 = this.f1367f.iterator();
            while (it3.hasNext()) {
                try {
                    jSONObject.put((String) ZeusTransformUtils.preCheckCast(it3.next(), String.class, "com.byted.broadcast.lite"), "http_dns");
                } catch (JSONException e4) {
                    e4.printStackTrace();
                }
            }
        }
        this.i.unlock();
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(List<String> list) {
        List<String> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        this.i.lock();
        this.f1367f = list2;
        this.i.unlock();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str) {
        this.l = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean b(List<String> list) {
        List<String> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        this.i.lock();
        this.h = list2;
        this.i.unlock();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean c(List<String> list) {
        List<String> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        this.i.lock();
        this.f1368g = list2;
        if (list2 == null || list2.isEmpty()) {
            this.c = 0;
        } else {
            this.c = 1;
        }
        this.i.unlock();
        return true;
    }

    public List<String> d() {
        return this.f1368g;
    }

    public static boolean b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return Pattern.compile(f1365d).matcher(Normalizer.normalize(str, Normalizer.Form.NFKC)).matches();
    }
}

package com.ss.optimizer.live.sdk.dns.b;

import android.util.Log;
import android.util.Pair;
import com.ss.optimizer.live.sdk.dns.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: PlayerParamConfig.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class b {
    public static int a = 0;
    public static int b = 0;
    public static int c = 600;

    /* renamed from: d, reason: collision with root package name */
    public static int f1061d = 1000;

    /* renamed from: e, reason: collision with root package name */
    public static int f1062e = 20;

    /* renamed from: f, reason: collision with root package name */
    public static double f1063f = 0.1d;

    /* renamed from: g, reason: collision with root package name */
    private static b f1064g;
    private d h = null;
    private String i = null;
    private Map<String, a> j = new LinkedHashMap<String, a>() { // from class: com.ss.optimizer.live.sdk.dns.b.b.1
        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<String, a> entry) {
            return size() > 20;
        }
    };
    private int[] k = {8, 7, 6, 5, 4, 3, 2};
    private ConcurrentHashMap<Integer, Pair> l = new ConcurrentHashMap<>();
    private int m = c;
    private int n = f1061d;
    private double o = f1063f;
    private int p = 1000;

    public static b a() {
        if (f1064g == null) {
            synchronized (b.class) {
                if (f1064g == null) {
                    f1064g = new b();
                }
            }
        }
        return f1064g;
    }

    public void b() {
        int[] iArr;
        c();
        double d2 = 0.0d;
        int i = 0;
        double d3 = 0.0d;
        while (true) {
            if (i >= this.k.length) {
                break;
            }
            d3 += Math.cbrt(8 - r6[i]);
            i++;
        }
        int i2 = this.n;
        int i3 = this.m;
        int i4 = i2 - i3;
        String str = "PlayerParamConfig";
        Log.d("PlayerParamConfig", "denominator:" + d3 + " offset:" + i4);
        int i5 = 1;
        while (true) {
            iArr = this.k;
            if (i5 >= iArr.length) {
                break;
            }
            Log.d(str, "network type:" + this.k[i5]);
            d2 += Math.cbrt((double) (8 - this.k[i5]));
            String str2 = str;
            int i6 = (int) (((double) this.m) + ((d2 / d3) * ((double) i4)));
            Log.d(str2, "level:" + i6);
            this.l.put(Integer.valueOf(this.k[i5 + (-1)]), new Pair(Integer.valueOf(i3), Integer.valueOf(i6)));
            Log.d(str2, "first: " + i3 + " second: " + i6);
            i5++;
            i3 = i6;
            str = str2;
        }
        String str3 = str;
        if (i5 == iArr.length) {
            this.l.put(Integer.valueOf(this.k[i5 - 1]), new Pair(Integer.valueOf(i3), Integer.valueOf(this.n)));
            Log.d(str3, "first: " + i3 + " second: " + this.n);
        }
    }

    private void c() {
        d dVar = this.h;
        if (dVar != null) {
            this.m = ((Integer) ZeusTransformUtils.preCheckCast(dVar.a("min_start_play_buffer", Integer.valueOf(c)), Integer.class, "com.byted.broadcast.lite")).intValue();
            this.n = ((Integer) ZeusTransformUtils.preCheckCast(this.h.a("max_start_play_buffer", Integer.valueOf(f1061d)), Integer.class, "com.byted.broadcast.lite")).intValue();
            this.o = ((Double) ZeusTransformUtils.preCheckCast(this.h.a("attenuation_coefficient", Double.valueOf(f1063f)), Double.class, "com.byted.broadcast.lite")).doubleValue();
            this.p = ((Integer) ZeusTransformUtils.preCheckCast(this.h.a("attenuation_time_offset", 1000), Integer.class, "com.byted.broadcast.lite")).intValue();
            Log.d("PlayerParamConfig", "mMinStartPlayBuffer:" + this.m + " mMaxStartPlayBuffer:" + this.n + " mCoefficient:" + this.o + " mAttenuationTimeOffset:" + this.p);
        }
    }

    public void a(d dVar) {
        this.h = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
    }

    public void a(String str, int i, int i2) {
        a aVar = new a();
        aVar.a = str;
        aVar.b = i;
        aVar.c = i2;
        aVar.f1059d = System.currentTimeMillis();
        this.i = str;
        this.j.put(str, aVar);
    }

    public <T> T a(String str, T t, int i, int i2) {
        str.hashCode();
        return !str.equals("net_effective_connection_type_strategy") ? (str.equals("live_start_play_buffer_thres") && t.getClass() == Long.class) ? (T) Long.valueOf(a(((Long) ZeusTransformUtils.preCheckCast(t, Long.class, "com.byted.broadcast.lite")).longValue(), i, i2)) : t : t.getClass() == JSONObject.class ? (T) a((JSONObject) ZeusTransformUtils.preCheckCast(t, JSONObject.class, "com.byted.broadcast.lite")) : t;
    }

    private long a(long j, int i, int i2) {
        JSONObject jSONObject;
        double d2;
        String str;
        a aVar;
        d dVar = this.h;
        if (dVar == null) {
            return j;
        }
        String str2 = (String) ZeusTransformUtils.preCheckCast(dVar.a("TTNet_NQE_INFO", ""), String.class, "com.byted.broadcast.lite");
        if (str2.length() == 0) {
            return j;
        }
        try {
            jSONObject = new JSONObject(str2);
        } catch (JSONException e2) {
            jSONObject = null;
            e2.printStackTrace();
        }
        if (jSONObject == null) {
            return j;
        }
        int optInt = jSONObject.optInt("net_effective_connection_type");
        if (optInt == 1) {
            optInt = 7;
        }
        Pair pair = (Pair) ZeusTransformUtils.preCheckCast(this.l.get(Integer.valueOf(optInt)), Pair.class, "com.byted.broadcast.lite");
        if (pair == null) {
            return j;
        }
        if (i2 != 0 || (str = this.i) == null || (aVar = (a) ZeusTransformUtils.preCheckCast(this.j.get(str), a.class, "com.byted.broadcast.lite")) == null) {
            d2 = 1.0d;
        } else {
            i = aVar.b;
            i2 = aVar.c;
            d2 = 1.0d / Math.exp((this.o * (System.currentTimeMillis() - aVar.f1059d)) / this.p);
        }
        int i3 = (int) ((i2 * 0.41935483870967744d) + (i * 0.5806451612903226d));
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(pair.second, Integer.class, "com.byted.broadcast.lite")).intValue() - ((Integer) ZeusTransformUtils.preCheckCast(pair.first, Integer.class, "com.byted.broadcast.lite")).intValue();
        Log.d("PlayerParamConfig", "startPlayBufferStep:" + intValue + " coefficientOfAttenuation:" + d2);
        if (i3 < f1062e) {
            intValue = (int) (((1.0d / (Math.exp(-i3) + 1.0d)) - 0.5d) * 2.0d * intValue);
        }
        int i4 = (int) (d2 * intValue);
        long intValue2 = ((Integer) ZeusTransformUtils.preCheckCast(pair.first, Integer.class, "com.byted.broadcast.lite")).intValue() + i4;
        Log.d("PlayerParamConfig", "start play buffer:" + intValue2 + " offset: " + i4);
        return intValue2;
    }

    private JSONObject a(JSONObject jSONObject) {
        JSONObject jSONObject2;
        d dVar = this.h;
        if (dVar == null) {
            return null;
        }
        String str = (String) ZeusTransformUtils.preCheckCast(dVar.a("TTNet_NQE_INFO", ""), String.class, "com.byted.broadcast.lite");
        if (str.length() == 0) {
            return null;
        }
        try {
            jSONObject2 = new JSONObject(str);
        } catch (JSONException e2) {
            e2.printStackTrace();
            jSONObject2 = null;
        }
        if (jSONObject2 == null) {
            return null;
        }
        int optInt = jSONObject2.optInt("net_effective_connection_type");
        if (optInt == 1) {
            optInt = 7;
        }
        if (jSONObject == null || !jSONObject.has(String.valueOf(optInt))) {
            return null;
        }
        try {
            return jSONObject.getJSONObject(String.valueOf(optInt));
        } catch (JSONException e3) {
            e3.printStackTrace();
            return null;
        }
    }
}

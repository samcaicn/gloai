package com.ss.videoarch.strategy.inferenceEngine.c;

import android.util.Log;
import android.util.Pair;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: StaticConfigStrategy.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a {
    public static int a = 600;
    public static int b = 1000;
    public static int c = 20;

    /* renamed from: d, reason: collision with root package name */
    public static double f1369d = 0.1d;

    /* renamed from: f, reason: collision with root package name */
    public static double f1370f = 1.05d;

    /* renamed from: g, reason: collision with root package name */
    public static double f1371g = 15.0d;
    public static long h = 0;
    public static long i = 80000;

    /* renamed from: e, reason: collision with root package name */
    int f1372e = 0;
    private int p = a;
    private int q = b;
    private double r = f1369d;
    private int s = 1000;
    private int[] t = {8, 7, 6, 5, 4, 3, 2};
    private ConcurrentHashMap<Integer, Pair> u = new ConcurrentHashMap<>();
    public String j = null;
    public JSONObject k = null;
    public Map<String, com.ss.videoarch.strategy.inferenceEngine.c.a_.a> l = new LinkedHashMap<String, com.ss.videoarch.strategy.inferenceEngine.c.a_.a>() { // from class: com.ss.videoarch.strategy.inferenceEngine.c.a_.1
        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<String, com.ss.videoarch.strategy.inferenceEngine.c.a_.a> entry) {
            return size() > 20;
        }
    };
    private double v = f1370f;
    private double w = f1371g;
    private long x = h;
    private long y = i;
    private int[] z = {1, 2, 3, 4, 5, 6, 7, 8};
    public Map<Integer, Long> m = new LinkedHashMap();
    private ConcurrentHashMap<Integer, JSONObject> A = new ConcurrentHashMap<>();
    public JSONObject n = new JSONObject();
    public JSONObject o = new JSONObject();

    public void a(JSONObject jSONObject) {
        int[] iArr;
        JSONObject optJSONObject;
        if (jSONObject != null && jSONObject.has("AutoStartPlayBufferParam") && (optJSONObject = jSONObject.optJSONObject("AutoStartPlayBufferParam")) != null) {
            this.p = optJSONObject.optInt("MinStartPlayBuffer");
            this.q = optJSONObject.optInt("MaxStartPlayBuffer");
            this.r = optJSONObject.optDouble("AttenuationCoefficient");
            this.s = optJSONObject.optInt("AttenuationTimeOffset");
        }
        Log.d("StaticConfigStrategy", "mMinStartPlayBuffer:" + this.p + " mMaxStartPlayBuffer:" + this.q + " mCoefficient:" + this.r + " mAttenuationTimeOffset:" + this.s);
        int i2 = 0;
        double d2 = 0.0d;
        double d3 = 0.0d;
        while (true) {
            if (i2 >= this.t.length) {
                break;
            }
            d3 += Math.cbrt(8 - r7[i2]);
            i2++;
        }
        int i3 = this.q;
        int i4 = this.p;
        int i5 = i3 - i4;
        Log.d("StaticConfigStrategy", "denominator:" + d3 + " offset:" + i5);
        int i6 = 1;
        while (true) {
            iArr = this.t;
            if (i6 >= iArr.length) {
                break;
            }
            Log.d("StaticConfigStrategy", "network type:" + this.t[i6]);
            d2 += Math.cbrt((double) (8 - this.t[i6]));
            int i7 = i6;
            int i8 = (int) (((double) this.p) + ((d2 / d3) * ((double) i5)));
            Log.d("StaticConfigStrategy", "level:" + i8);
            this.u.put(Integer.valueOf(this.t[i7 + (-1)]), new Pair(Integer.valueOf(i4), Integer.valueOf(i8)));
            Log.d("StaticConfigStrategy", "first: " + i4 + " second: " + i8);
            i6 = i7 + 1;
            i4 = i8;
        }
        int i9 = i6;
        if (i9 == iArr.length) {
            this.u.put(Integer.valueOf(this.t[i9 - 1]), new Pair(Integer.valueOf(i4), Integer.valueOf(this.q)));
            Log.d("StaticConfigStrategy", "first: " + i4 + " second: " + this.q);
        }
    }

    public void a(JSONObject jSONObject, String str) {
        JSONObject jSONObject2;
        JSONObject optJSONObject;
        if (jSONObject != null && jSONObject.has("AutoTransParam")) {
            jSONObject2 = jSONObject.optJSONObject("AutoTransParam");
        } else {
            if (!str.equals("")) {
                try {
                    jSONObject2 = new JSONObject(str);
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            }
            jSONObject2 = null;
        }
        if (jSONObject2 != null) {
            this.v = jSONObject2.optDouble("MinMultiple");
            this.w = jSONObject2.optDouble("MaxMultiple");
            this.x = jSONObject2.optLong("MinBandWidth");
            this.y = jSONObject2.optLong("MaxBandWidth");
            JSONObject optJSONObject2 = jSONObject2.has("NetWorkTypeDefaultBandWidth") ? jSONObject2.optJSONObject("NetWorkTypeDefaultBandWidth") : null;
            if (optJSONObject2 != null) {
                for (int i2 : this.z) {
                    if (optJSONObject2.has(String.valueOf(i2)) && (optJSONObject = optJSONObject2.optJSONObject(String.valueOf(i2))) != null) {
                        try {
                            this.o.put(String.valueOf(i2), optJSONObject);
                        } catch (JSONException e3) {
                            e3.printStackTrace();
                        }
                        Log.d("StaticConfigStrategy", "network type:" + i2 + ",defaultBandWidth:" + optJSONObject.toString());
                    }
                }
            }
        }
    }

    public <T> T a(T t, String str, JSONObject jSONObject, String str2) {
        JSONObject jSONObject2;
        double d2;
        String str3;
        com.ss.videoarch.strategy.inferenceEngine.c.a_.a aVar;
        int a2 = a(str2);
        if (a2 == 0) {
            return t;
        }
        if (a2 == 1) {
            a2 = 7;
        }
        Pair pair = (Pair) ZeusTransformUtils.preCheckCast(this.u.get(Integer.valueOf(a2)), Pair.class, "com.byted.broadcast.lite");
        if (pair == null) {
            return t;
        }
        try {
            jSONObject2 = new JSONObject(str);
        } catch (JSONException e2) {
            jSONObject2 = null;
            e2.printStackTrace();
        }
        if (jSONObject2 == null) {
            return t;
        }
        int optInt = jSONObject2.has("retryTotalCount") ? jSONObject2.optInt("retryTotalCount") : 0;
        int optInt2 = jSONObject2.has("stallTotalCount") ? jSONObject2.optInt("stallTotalCount") : 0;
        if (optInt != this.f1372e || (str3 = this.j) == null || (aVar = (com.ss.videoarch.strategy.inferenceEngine.c.a_.a) ZeusTransformUtils.preCheckCast(this.l.get(str3), com.ss.videoarch.strategy.inferenceEngine.c.a_.a.class, "com.byted.broadcast.lite")) == null) {
            d2 = 1.0d;
        } else {
            optInt2 = aVar.b;
            optInt = aVar.c;
            d2 = 1.0d / Math.exp((this.r * (System.currentTimeMillis() - aVar.f1373d)) / this.s);
        }
        int i2 = (int) ((optInt * 0.41935483870967744d) + (optInt2 * 0.5806451612903226d));
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(pair.second, Integer.class, "com.byted.broadcast.lite")).intValue() - ((Integer) ZeusTransformUtils.preCheckCast(pair.first, Integer.class, "com.byted.broadcast.lite")).intValue();
        Log.d("StaticConfigStrategy", "startPlayBufferStep:" + intValue + " coefficientOfAttenuation:" + d2);
        if (i2 < c) {
            intValue = (int) (((1.0d / (Math.exp(-i2) + 1.0d)) - 0.5d) * 2.0d * intValue);
        }
        int i3 = (int) (d2 * intValue);
        T t2 = (T) Long.valueOf(((Integer) ZeusTransformUtils.preCheckCast(pair.first, Integer.class, "com.byted.broadcast.lite")).intValue() + i3);
        Log.d("StaticConfigStrategy", "start play buffer:" + t2 + " offset: " + i3);
        return t2;
    }

    public JSONObject b(JSONObject jSONObject, String str) {
        JSONObject optJSONObject;
        Log.d("StaticConfigStrategy", "into getNetConnectionTypeStrategy");
        if (jSONObject == null) {
            return null;
        }
        JSONObject optJSONObject2 = (jSONObject.has("LowLatencyFlvDefaultStrategy") && (optJSONObject = jSONObject.optJSONObject("LowLatencyFlvDefaultStrategy")) != null && optJSONObject.has("netEffectiveConnectionTypeStrategy")) ? optJSONObject.optJSONObject("netEffectiveConnectionTypeStrategy") : null;
        int a2 = a(str);
        if (a2 == 1) {
            a2 = 7;
        }
        if (optJSONObject2 == null || !optJSONObject2.has(String.valueOf(a2))) {
            return null;
        }
        try {
            return optJSONObject2.getJSONObject(String.valueOf(a2));
        } catch (JSONException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public void a(JSONObject jSONObject, int i2) {
        com.ss.videoarch.strategy.inferenceEngine.c.a_.a aVar = new com.ss.videoarch.strategy.inferenceEngine.c.a_.a();
        if (jSONObject != null) {
            aVar.a = jSONObject.optString("sessionId");
            aVar.b = jSONObject.optInt("stallTotalCount");
            aVar.c = jSONObject.optInt("retryTotalCount");
            aVar.f1373d = System.currentTimeMillis();
            String optString = jSONObject.optString("sessionId");
            this.j = optString;
            this.l.put(optString, aVar);
            if (i2 == 1) {
                int a2 = a(jSONObject.optString("nqeInfo"));
                long optLong = jSONObject.optLong("downloadSpeed");
                JSONObject jSONObject2 = this.n;
                if (jSONObject2 == null || !jSONObject2.has(String.valueOf(a2)) || this.n.optLong(String.valueOf(a2)) < optLong) {
                    try {
                        this.n.put(String.valueOf(a2), optLong);
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x012a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.json.JSONObject a(java.lang.String r22, java.lang.String r23, boolean r24, com.ss.videoarch.strategy.c.a r25) {
        /*
            Method dump skipped, instructions count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.videoarch.strategy.inferenceEngine.c.a_.a(java.lang.String, java.lang.String, boolean, com.ss.videoarch.strategy.c.a):org.json.JSONObject");
    }

    private int a(String str) {
        JSONObject jSONObject;
        if (str.length() == 0) {
            return 0;
        }
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException e2) {
            jSONObject = null;
            e2.printStackTrace();
        }
        if (jSONObject == null) {
            return 0;
        }
        return jSONObject.optInt("net_effective_connection_type");
    }
}

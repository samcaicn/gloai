package glide.v_.a.h;

import java.math.BigDecimal;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;
import org.json.JSONObject;

/* compiled from: SignUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class d {
    public static final String[] a = {"0", "1", "2", "3", "4", "5", "6", "7", "8", "9", "a", glide.m_.c.j.b.f322f, "c", "d", glide.s_.a.c.c.e.a, "f"};

    /* compiled from: SignUtil.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class a implements Comparator<Map.Entry<String, Object>> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Map.Entry<String, Object> entry, Map.Entry<String, Object> entry2) {
            return entry.getKey().toString().compareTo(entry2.getKey());
        }
    }

    public static SortedMap<String, Object> a(JSONObject jSONObject) {
        HashMap hashMap = new HashMap();
        try {
            hashMap.put("appid", jSONObject.getString("appid"));
            hashMap.put("nonce_str", jSONObject.getString("nonce_str"));
            hashMap.put("sign_type", jSONObject.getString("sign_type"));
            hashMap.put("out_trade_no", jSONObject.getString("out_trade_no"));
            hashMap.put("total_fee", Integer.valueOf(new BigDecimal(100).multiply(new BigDecimal(jSONObject.getString("total_fee"))).intValue()));
            hashMap.put("trade_type", jSONObject.getString("trade_type"));
            hashMap.put("create_time", jSONObject.getString("create_time"));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return f(hashMap);
    }

    public static String b(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b : bArr) {
            stringBuffer.append(c(b));
        }
        return stringBuffer.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:0:?, code lost:
    
        r3 = r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String c(byte r3) {
        /*
            if (r3 >= 0) goto L4
            int r3 = r3 + 256
        L4:
            int r0 = r3 / 16
            int r3 = r3 % 16
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String[] r2 = glide.v_.a.h.d.a
            r0 = r2[r0]
            r1.append(r0)
            r3 = r2[r3]
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: glide.v_.a.h.d.c(byte):java.lang.String");
    }

    public static String d(int i) {
        String[] strArr = {"0", "1", "2", "3", "4", "5", "6", "7", "8", "9", "A", "B", "C", "D", "E", "F"};
        StringBuilder sb = new StringBuilder(i);
        for (int i2 = 0; i2 < i; i2++) {
            sb.append(strArr[(int) (Math.random() * 15)]);
        }
        return sb.toString();
    }

    public static String e(SortedMap<String, Object> sortedMap, String str) {
        StringBuffer stringBuffer = new StringBuffer();
        for (Map.Entry<String, Object> entry : sortedMap.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && !"".equals(value) && !"sign".equals(key) && !"key".equals(key)) {
                stringBuffer.append(key + "=" + value + "&");
            }
        }
        stringBuffer.append("key=" + str);
        return g(stringBuffer.toString(), "utf-8").toUpperCase();
    }

    public static SortedMap<String, Object> f(Map<String, Object> map) {
        ArrayList arrayList = new ArrayList(map.entrySet());
        Collections.sort(arrayList, new a());
        TreeMap treeMap = new TreeMap();
        for (int i = 0; i < arrayList.size(); i++) {
            String[] split = ((Map.Entry) arrayList.get(i)).toString().split("=");
            treeMap.put(split[0], split[1]);
        }
        return treeMap;
    }

    public static String g(String str, String str2) {
        String b;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            if (str2 != null && !"".equals(str2)) {
                b = b(messageDigest.digest(str.getBytes(str2)));
                return b;
            }
            b = b(messageDigest.digest(str.getBytes()));
            return b;
        } catch (Exception unused) {
            return null;
        }
    }
}

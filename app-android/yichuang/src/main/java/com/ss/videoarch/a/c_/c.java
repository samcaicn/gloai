package com.ss.videoarch.a.c_;

import android.text.TextUtils;
import com.ss.android.socialbase.downloader.constants.DownloadConstants;
import com.ss.texturerender.TextureRenderKeys;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LiveStreamInfo.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class c {
    private JSONObject j;
    private JSONObject k;
    private int l;
    private String m;
    private String n;
    private String r;
    private String s;
    private boolean y;
    private boolean o = false;
    private long p = -1;
    private int q = -1;
    private String t = "";
    private String u = "";
    private int v = 0;
    private final String w = "LiveStreamInfo";
    public int a = 0;
    public int b = 0;
    private int x = 0;
    public int c = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f1285d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f1286e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f1287f = 0;

    /* renamed from: g, reason: collision with root package name */
    public String f1288g = "";
    public boolean h = false;
    public JSONObject i = null;

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a3, code lost:
    
        r6.y = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public c(org.json.JSONObject r7) {
        /*
            r6 = this;
            java.lang.String r0 = "list"
            java.lang.String r1 = "default"
            java.lang.String r2 = "common"
            r6.<init>()
            r3 = 0
            r6.o = r3
            r4 = -1
            r6.p = r4
            r4 = -1
            r6.q = r4
            java.lang.String r4 = ""
            r6.t = r4
            r6.u = r4
            r6.v = r3
            java.lang.String r5 = "LiveStreamInfo"
            r6.w = r5
            r6.a = r3
            r6.b = r3
            r6.x = r3
            r6.y = r3
            r6.c = r3
            r6.f1285d = r3
            r6.f1286e = r3
            r6.f1287f = r3
            r6.f1288g = r4
            r6.h = r3
            r4 = 0
            r6.i = r4
            if (r7 != 0) goto L39
            return
        L39:
            java.lang.String r4 = "data"
            org.json.JSONObject r4 = r7.getJSONObject(r4)     // Catch: org.json.JSONException -> La9
            r6.j = r4     // Catch: org.json.JSONException -> La9
            boolean r4 = r7.has(r2)     // Catch: org.json.JSONException -> La9
            if (r4 == 0) goto L4d
            org.json.JSONObject r7 = r7.getJSONObject(r2)     // Catch: org.json.JSONException -> La9
            r6.k = r7     // Catch: org.json.JSONException -> La9
        L4d:
            org.json.JSONObject r7 = r6.k     // Catch: org.json.JSONException -> La9
            if (r7 == 0) goto Lad
            java.lang.String r2 = "auto"
            org.json.JSONObject r7 = r7.getJSONObject(r2)     // Catch: org.json.JSONException -> La9
            if (r7 == 0) goto L7b
            boolean r2 = r7.has(r1)     // Catch: org.json.JSONException -> La9
            if (r2 == 0) goto L7b
            java.lang.String r1 = r7.getString(r1)     // Catch: org.json.JSONException -> La9
            r6.m = r1     // Catch: org.json.JSONException -> La9
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: org.json.JSONException -> La9
            r1.<init>()     // Catch: org.json.JSONException -> La9
            java.lang.String r2 = "mDefaultResolution: "
            r1.append(r2)     // Catch: org.json.JSONException -> La9
            java.lang.String r2 = r6.m     // Catch: org.json.JSONException -> La9
            r1.append(r2)     // Catch: org.json.JSONException -> La9
            java.lang.String r1 = r1.toString()     // Catch: org.json.JSONException -> La9
            com.ss.videoarch.a.a_.d.b(r5, r1)     // Catch: org.json.JSONException -> La9
        L7b:
            r1 = 1
            r6.y = r1     // Catch: org.json.JSONException -> La9
            if (r7 == 0) goto Lad
            boolean r1 = r7.has(r0)     // Catch: org.json.JSONException -> La9
            if (r1 == 0) goto Lad
            org.json.JSONArray r7 = r7.optJSONArray(r0)     // Catch: org.json.JSONException -> La9
            if (r7 == 0) goto Lad
            int r0 = r7.length()     // Catch: org.json.JSONException -> La9
            if (r0 <= 0) goto Lad
            r0 = 0
        L93:
            int r1 = r7.length()     // Catch: org.json.JSONException -> La9
            if (r0 >= r1) goto Lad
            java.lang.String r1 = r7.getString(r0)     // Catch: org.json.JSONException -> La9
            boolean r1 = r6.f(r1)     // Catch: org.json.JSONException -> La9
            if (r1 != 0) goto La6
            r6.y = r3     // Catch: org.json.JSONException -> La9
            goto Lad
        La6:
            int r0 = r0 + 1
            goto L93
        La9:
            r7 = move-exception
            r7.printStackTrace()
        Lad:
            r6.l = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.videoarch.a.c_.c.<init>(org.json.JSONObject):void");
    }

    public boolean a() {
        JSONObject jSONObject = this.k;
        if (jSONObject == null || !jSONObject.has("secret_key")) {
            return false;
        }
        this.f1288g = this.k.optString("secret_key");
        return true;
    }

    public String b() {
        return this.f1288g;
    }

    public boolean a(int i) {
        this.l = i | this.l;
        return true;
    }

    public void a(String str, String str2, String str3) {
        this.n = str;
        this.r = str2;
        this.s = str3;
    }

    public void a(String str, String str2) {
        this.t = str;
        this.u = str2;
    }

    public void a(boolean z) {
        this.o = z;
    }

    public JSONObject a(String str) {
        JSONObject jSONObject = this.i;
        if (jSONObject != null) {
            return jSONObject;
        }
        JSONObject jSONObject2 = null;
        try {
            String optString = this.j.optString("origin");
            if (optString != null) {
                JSONObject jSONObject3 = new JSONObject(optString);
                if (jSONObject3.has(str)) {
                    jSONObject2 = new JSONObject(new JSONObject(jSONObject3.optString(str)).optString("sdk_params"));
                }
            }
            if (jSONObject2 != null) {
                this.i = new JSONObject();
                if (jSONObject2.has("resolution")) {
                    String optString2 = jSONObject2.optString("resolution");
                    if (!TextUtils.isEmpty(optString2) && optString2.contains(TextureRenderKeys.KEY_IS_X)) {
                        this.i.put("push_client_resolution", optString2.replace('x', '*'));
                    }
                }
                if (jSONObject2.has("VCodec")) {
                    this.i.put("push_client_codec_type", jSONObject2.optString("VCodec"));
                }
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return this.i;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String b(java.lang.String r7, java.lang.String r8, java.lang.String r9) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.videoarch.a.c_.c.b(java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }

    public String b(String str) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONArray jSONArray;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        if (!jSONObject.has("adaptationSet") || (jSONObject2 = jSONObject.getJSONObject("adaptationSet")) == null || !jSONObject2.has("representation") || (jSONArray = jSONObject2.getJSONArray("representation")) == null) {
            return null;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject3 = jSONArray.getJSONObject(i);
            if (jSONObject3.has("defaultSelect") && jSONObject3.has("url") && jSONObject3.optInt("defaultSelect") == 1) {
                return jSONObject3.getString("url");
            }
        }
        return null;
    }

    public String c(String str, String str2, String str3) {
        String str4;
        if (this.k == null) {
            return null;
        }
        try {
            str4 = new JSONObject(this.k.getJSONObject(str.equals("rtmp") ? "rtmp_ports" : "http_ports").optString(str2)).optString(str3);
        } catch (JSONException e2) {
            e2.printStackTrace();
            str4 = null;
        }
        if (TextUtils.isEmpty(str4)) {
            return null;
        }
        return str4;
    }

    public String b(String str, String str2) {
        if (h(str)) {
            str = this.m;
        }
        try {
            String m = m(str, str2);
            if (m != null) {
                return new JSONObject(m).optString("AvLines");
            }
            return null;
        } catch (JSONException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public int c(String str, String str2) {
        if (h(str)) {
            str = this.m;
        }
        if (!f(str)) {
            return -1;
        }
        try {
            String m = m(str, str2);
            if (m != null) {
                return new JSONObject(m).optInt("CheckSilenceInterval");
            }
            return -1;
        } catch (JSONException e2) {
            e2.printStackTrace();
            return -1;
        }
    }

    public String d(String str, String str2) {
        String str3;
        if (h(str)) {
            str = this.m;
        }
        if (!f(str)) {
            return null;
        }
        try {
            str3 = new JSONObject(this.j.getJSONObject(str).getJSONObject(str2).optString("sdk_params")).optString("SuggestFormat");
        } catch (JSONException e2) {
            e2.printStackTrace();
            str3 = null;
        }
        if (str3 == null || str3.isEmpty()) {
            return null;
        }
        return str3;
    }

    public String e(String str, String str2) {
        String str3;
        if (h(str)) {
            str = this.m;
        }
        if (!f(str)) {
            return null;
        }
        try {
            str3 = new JSONObject(this.j.getJSONObject(str).getJSONObject(str2).optString("sdk_params")).optString("SuggestProtocol");
        } catch (JSONException e2) {
            e2.printStackTrace();
            str3 = null;
        }
        if (str3 == null || str3.isEmpty()) {
            return null;
        }
        return str3;
    }

    public String f(String str, String str2) {
        String str3;
        if (h(str)) {
            str = this.m;
        }
        if (!f(str)) {
            return null;
        }
        try {
            str3 = new JSONObject(this.j.getJSONObject(str).getJSONObject(str2).optString("sdk_params")).optString("SuggestAccessCode");
        } catch (JSONException e2) {
            e2.printStackTrace();
            str3 = null;
        }
        if (str3 == null || str3.isEmpty()) {
            return null;
        }
        return str3;
    }

    public String g(String str, String str2) {
        if (h(str)) {
            str = this.m;
        }
        if (!f(str)) {
            return null;
        }
        try {
            return new JSONObject(this.j.getJSONObject(str).getJSONObject(str2).optString("sdk_params")).optString("VCodec");
        } catch (JSONException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public long h(String str, String str2) {
        if (h(str)) {
            str = this.m;
        }
        if (!f(str)) {
            return 0L;
        }
        if (str.equals("origin")) {
            long j = this.p;
            if (j > 0) {
                return j;
            }
        }
        try {
            return new JSONObject(this.j.getJSONObject(str).getJSONObject(str2).optString("sdk_params")).optLong("vbitrate");
        } catch (JSONException e2) {
            e2.printStackTrace();
            return 0L;
        }
    }

    public long i(String str, String str2) {
        if (h(str)) {
            str = this.m;
        }
        if (!f(str)) {
            return -1L;
        }
        try {
            return new JSONObject(this.j.getJSONObject(str).getJSONObject(str2).optString("sdk_params")).optLong("FastOpenDuration");
        } catch (JSONException e2) {
            e2.printStackTrace();
            return -1L;
        }
    }

    public void b(int i) {
        this.v = i;
    }

    public JSONObject j(String str, String str2) {
        if (h(str)) {
            str = this.m;
        }
        if (!f(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(new JSONObject(this.j.getJSONObject(str).getJSONObject(str2).optString("sdk_params")).optString("NNSR"));
            this.a = jSONObject.optInt("ShorterSideUpperBound");
            this.b = jSONObject.optInt("LongerSideUpperBound");
            this.x = jSONObject.optInt("FrameRateUpperBound");
            return jSONObject;
        } catch (JSONException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public JSONObject k(String str, String str2) {
        if (h(str)) {
            str = this.m;
        }
        if (!f(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(new JSONObject(this.j.getJSONObject(str).getJSONObject(str2).optString("sdk_params")).optString("ASF"));
            this.c = jSONObject.optInt("LongerSideUpperBound");
            this.f1285d = jSONObject.optInt("LongerSideLowerBound");
            this.f1286e = jSONObject.optInt("ShorterSideUpperBound");
            this.f1287f = jSONObject.optInt("ShorterSideLowerBound");
            return jSONObject;
        } catch (JSONException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public boolean a(int i, int i2) {
        int max = Math.max(i, i2);
        int min = Math.min(i, i2);
        return max >= this.f1285d && max <= this.c && min >= this.f1287f && min <= this.f1286e;
    }

    public boolean a(int i, int i2, float f2) {
        return Math.max(i, i2) <= this.b && Math.min(i, i2) <= this.a;
    }

    public long l(String str, String str2) {
        if (h(str)) {
            str = this.m;
        }
        if (!f(str)) {
            return 0L;
        }
        try {
            return new JSONObject(this.j.getJSONObject(str).getJSONObject(str2).optString("sdk_params")).optLong("gop");
        } catch (JSONException e2) {
            e2.printStackTrace();
            return 0L;
        }
    }

    public void c(String str) {
        if (h(str)) {
            str = this.m;
        }
        if (f(str)) {
            this.m = str;
        }
    }

    public String c() {
        return this.m;
    }

    public JSONObject d() {
        JSONObject jSONObject = this.k;
        if (jSONObject == null) {
            return null;
        }
        try {
            return jSONObject.getJSONObject("auto");
        } catch (JSONException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public String e() {
        JSONObject jSONObject = this.k;
        if (jSONObject == null || !jSONObject.has("rule_ids")) {
            return null;
        }
        return this.k.optString("rule_ids");
    }

    public boolean d(String str) {
        JSONArray optJSONArray;
        if (h(str)) {
            str = this.m;
        }
        if (!f(str)) {
            return false;
        }
        try {
            JSONObject d2 = d();
            if (d2 != null && d2.has("list") && (optJSONArray = d2.optJSONArray("list")) != null && optJSONArray.length() > 0) {
                for (int i = 0; i < optJSONArray.length(); i++) {
                    String string = optJSONArray.getString(i);
                    if (string != null && string.equals(str) && (!string.equals("origin") || this.o)) {
                        return true;
                    }
                }
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return false;
    }

    public String f() {
        JSONObject jSONObject = this.k;
        if (jSONObject == null || !jSONObject.has("session_id")) {
            return null;
        }
        return this.k.optString("session_id");
    }

    public Map<String, String> g() {
        JSONObject jSONObject = this.k;
        if (jSONObject != null && jSONObject.has("header")) {
            HashMap hashMap = new HashMap();
            try {
                JSONObject jSONObject2 = this.k.getJSONObject("header");
                Iterator<String> keys = jSONObject2.keys();
                while (keys.hasNext()) {
                    String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite");
                    hashMap.put(str, jSONObject2.getString(str));
                }
                return hashMap;
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        return null;
    }

    public String h() {
        JSONObject jSONObject = this.k;
        if (jSONObject != null && jSONObject.has(DownloadConstants.QUERY_KEY)) {
            StringBuilder sb = new StringBuilder();
            try {
                JSONObject jSONObject2 = this.k.getJSONObject(DownloadConstants.QUERY_KEY);
                Iterator<String> keys = jSONObject2.keys();
                while (keys.hasNext()) {
                    String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite");
                    String string = jSONObject2.getString(str);
                    String encode = URLEncoder.encode(str, "UTF-8");
                    String encode2 = URLEncoder.encode(string, "UTF-8");
                    sb.append("&");
                    sb.append(encode);
                    sb.append("=");
                    sb.append(encode2);
                }
                return sb.toString();
            } catch (UnsupportedEncodingException | JSONException e2) {
                e2.printStackTrace();
            }
        }
        return null;
    }

    public String m(String str, String str2) {
        if (h(str)) {
            str = this.m;
        }
        if (!f(str)) {
            return null;
        }
        try {
            return this.j.getJSONObject(str).getJSONObject(str2).optString("sdk_params");
        } catch (JSONException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public String a(long j, String str) {
        JSONObject jSONObject = this.j;
        if (jSONObject == null || jSONObject.length() <= 0) {
            return null;
        }
        Iterator<String> keys = this.j.keys();
        while (keys.hasNext()) {
            String str2 = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite");
            if (d(str2) && j == h(str2, str) / 1000) {
                return str2;
            }
        }
        return null;
    }

    public boolean a(String str, String str2, long j) {
        char c;
        if (j > 0 && this.p > 0) {
            return true;
        }
        long j2 = -1;
        String str3 = "ld";
        boolean z = false;
        while (!TextUtils.isEmpty(str3)) {
            if (!TextUtils.isEmpty(b(str3, str, str2))) {
                long h = h(str3, str2);
                if (str3.equals("origin") && h <= j2) {
                    if (j > 0) {
                        this.p = j;
                        h = j;
                        z = false;
                    } else {
                        z = true;
                    }
                }
                j2 = h;
            }
            str3.hashCode();
            switch (str3.hashCode()) {
                case -1008619738:
                    if (str3.equals("origin")) {
                        c = 0;
                        break;
                    }
                    break;
                case 3324:
                    if (str3.equals("hd")) {
                        c = 1;
                        break;
                    }
                    break;
                case 3448:
                    if (str3.equals("ld")) {
                        c = 2;
                        break;
                    }
                    break;
                case 3665:
                    if (str3.equals("sd")) {
                        c = 3;
                        break;
                    }
                    break;
                case 115761:
                    if (str3.equals("uhd")) {
                        c = 4;
                        break;
                    }
                    break;
            }
            c = 65535;
            str3 = null;
            switch (c) {
                case 1:
                    str3 = "uhd";
                    break;
                case 2:
                    str3 = "sd";
                    break;
                case 3:
                    str3 = "hd";
                    break;
                case 4:
                    str3 = "origin";
                    break;
            }
        }
        return z;
    }

    public boolean e(String str) {
        JSONObject jSONObject = this.j;
        if (jSONObject == null || jSONObject.length() <= 0) {
            return false;
        }
        int i = this.q;
        if (i >= 0) {
            return i == 1;
        }
        this.q = 1;
        Iterator<String> keys = this.j.keys();
        String str2 = null;
        String str3 = null;
        while (true) {
            if (!keys.hasNext()) {
                break;
            }
            String str4 = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite");
            if (d(str4)) {
                str3 = g(str4, str);
                if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && !str3.equals(str2)) {
                    this.q = 0;
                    break;
                }
                if (!TextUtils.isEmpty(str3)) {
                    str2 = str3;
                }
            }
        }
        if (TextUtils.isEmpty(str3) && TextUtils.isEmpty(str2)) {
            this.q = 0;
        }
        return this.q == 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b7 A[Catch: JSONException -> 0x0176, TryCatch #0 {JSONException -> 0x0176, blocks: (B:10:0x0024, B:11:0x0033, B:13:0x0039, B:16:0x004e, B:19:0x0055, B:23:0x007d, B:25:0x0085, B:26:0x0092, B:29:0x00ac, B:31:0x00b7, B:33:0x00be, B:34:0x00d3, B:36:0x00db, B:37:0x00f1, B:40:0x00f9, B:43:0x0103, B:45:0x010d, B:46:0x011c, B:48:0x0125, B:51:0x0131, B:52:0x013a, B:56:0x0119, B:58:0x008b, B:70:0x014c, B:72:0x0157, B:73:0x015c), top: B:9:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0125 A[Catch: JSONException -> 0x0176, TryCatch #0 {JSONException -> 0x0176, blocks: (B:10:0x0024, B:11:0x0033, B:13:0x0039, B:16:0x004e, B:19:0x0055, B:23:0x007d, B:25:0x0085, B:26:0x0092, B:29:0x00ac, B:31:0x00b7, B:33:0x00be, B:34:0x00d3, B:36:0x00db, B:37:0x00f1, B:40:0x00f9, B:43:0x0103, B:45:0x010d, B:46:0x011c, B:48:0x0125, B:51:0x0131, B:52:0x013a, B:56:0x0119, B:58:0x008b, B:70:0x014c, B:72:0x0157, B:73:0x015c), top: B:9:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0131 A[Catch: JSONException -> 0x0176, TryCatch #0 {JSONException -> 0x0176, blocks: (B:10:0x0024, B:11:0x0033, B:13:0x0039, B:16:0x004e, B:19:0x0055, B:23:0x007d, B:25:0x0085, B:26:0x0092, B:29:0x00ac, B:31:0x00b7, B:33:0x00be, B:34:0x00d3, B:36:0x00db, B:37:0x00f1, B:40:0x00f9, B:43:0x0103, B:45:0x010d, B:46:0x011c, B:48:0x0125, B:51:0x0131, B:52:0x013a, B:56:0x0119, B:58:0x008b, B:70:0x014c, B:72:0x0157, B:73:0x015c), top: B:9:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String a(java.lang.String r28, java.lang.String r29, java.lang.String r30, java.lang.String r31) {
        /*
            Method dump skipped, instructions count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.videoarch.a.c_.c.a(java.lang.String, java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }

    private String g(String str) {
        int indexOf;
        int indexOf2 = str.indexOf(".com");
        int indexOf3 = str.indexOf(".com:");
        StringBuilder sb = new StringBuilder(str);
        if (!TextUtils.isEmpty(this.u)) {
            if (indexOf3 != -1) {
                int i = indexOf3 + 5;
                int i2 = i + 1;
                while (i2 < sb.length() && sb.charAt(i2) - '0' >= 0 && sb.charAt(i2) - '0' <= 9) {
                    i2++;
                }
                sb.replace(i, i2, this.u);
            } else if (indexOf2 != -1 && ((indexOf = str.indexOf("vhost")) == -1 || indexOf > indexOf2)) {
                sb.insert(indexOf2 + 4, ":" + this.u);
            }
        }
        StringBuilder sb2 = new StringBuilder(sb.toString());
        int indexOf4 = sb2.indexOf("://");
        if (!TextUtils.isEmpty(this.t)) {
            if (this.t.equals("kcp")) {
                if (indexOf4 != -1) {
                    sb2.replace(0, indexOf4, "httpk");
                }
            } else if (this.t.equals("quic") || this.t.equals("quicu")) {
                if (indexOf4 != -1) {
                    sb2.replace(0, indexOf4, "httpq");
                }
            } else if (this.t.equals("tls")) {
                if (indexOf4 != -1) {
                    sb2.replace(0, indexOf4, "https");
                }
            } else if (this.t.equals("tcp") && indexOf4 != -1) {
                sb2.replace(0, indexOf4, "http");
            }
        }
        return sb2.toString();
    }

    public boolean f(String str) {
        JSONObject jSONObject;
        JSONObject jSONObject2 = this.j;
        if (jSONObject2 == null) {
            return false;
        }
        try {
            jSONObject = jSONObject2.getJSONObject(str);
        } catch (JSONException e2) {
            e2.printStackTrace();
            jSONObject = null;
        }
        return jSONObject != null;
    }

    public boolean d(String str, String str2, String str3) {
        if (this.j == null || !f(str) || !f(str2)) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add("ld");
        arrayList.add("sd");
        arrayList.add("hd");
        arrayList.add("uhd");
        arrayList.add("origin");
        int indexOf = arrayList.indexOf(str);
        int indexOf2 = arrayList.indexOf(str2);
        return (indexOf == -1 || indexOf2 == -1 || indexOf <= indexOf2) ? false : true;
    }

    private boolean h(String str) {
        return (TextUtils.isEmpty(str) || !str.equals("auto") || TextUtils.isEmpty(this.m)) ? false : true;
    }
}

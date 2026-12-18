package com.ss.videoarch.strategy.inferenceEngine.b;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import androidx.collection.ArrayMap;
import com.ss.android.ugc.bytex.pthread.base.proxy.PThreadPoolExecutor;
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import com.ss.videoarch.strategy.inferenceEngine.networkStrategy.NetworkProber;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: DnsOptimizer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a {
    private static final Map<String, com.ss.videoarch.strategy.inferenceEngine.b.b> G = new ArrayMap();
    private static List<String> J = new ArrayList();
    private static List<String> K = new ArrayList();
    public long A;
    private volatile d B;
    private volatile c C;
    private final ThreadPoolExecutor D;
    private final ThreadPoolExecutor E;
    private ReentrantLock F;
    private final List<com.ss.videoarch.strategy.inferenceEngine.b.c> H;
    private final List<String> I;
    private boolean L;
    private Set<String> M;
    private Map<String, Integer> N;
    private boolean O;
    private String P;
    private int Q;
    private boolean R;
    private int S;
    private boolean T;
    private final int U;
    private boolean V;
    public Handler a;
    public boolean b;
    public int c;

    /* renamed from: d, reason: collision with root package name */
    public int f1357d;

    /* renamed from: e, reason: collision with root package name */
    public int f1358e;

    /* renamed from: f, reason: collision with root package name */
    public int f1359f;

    /* renamed from: g, reason: collision with root package name */
    public int f1360g;
    public int h;
    public long i;
    public int j;
    public long k;
    public int l;
    public int m;
    public int n;
    public boolean o;
    public int p;
    public boolean q;
    public int r;
    public String s;
    public int t;
    public int u;
    public boolean v;
    public int w;
    public boolean x;
    public boolean y;
    public int z;

    /* compiled from: DnsOptimizer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface c {
        void a(String str, String str2);
    }

    /* compiled from: DnsOptimizer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface d {
        void a(String str);
    }

    private String d() {
        return "\n    \"GetDomainInfosRequest\":{\n        \"Enabled\":true\n     }\n";
    }

    static /* synthetic */ int c(a aVar) {
        int i = aVar.Q;
        aVar.Q = i + 1;
        return i;
    }

    public a(d dVar, int i) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        this.F = new ReentrantLock();
        this.a = new Handler(Looper.getMainLooper());
        this.H = new LinkedList();
        this.I = new ArrayList();
        this.L = false;
        this.b = false;
        this.O = false;
        this.P = null;
        this.Q = 0;
        this.R = false;
        this.S = -1;
        this.c = -1;
        this.f1357d = -1;
        this.f1358e = -1;
        this.f1359f = 0;
        this.f1360g = -1;
        this.h = 2;
        this.T = false;
        this.i = 5000L;
        this.j = -1;
        this.k = 0L;
        this.l = -1;
        this.m = -1;
        this.n = -1;
        this.o = false;
        this.p = -1;
        this.U = 0;
        this.q = false;
        this.r = -1;
        this.s = "";
        this.t = AVMDLDataLoader.KeyIsLiveSetLoaderType;
        this.V = false;
        this.u = -1;
        this.v = false;
        this.w = -1;
        this.x = false;
        this.y = false;
        this.z = -1;
        this.A = 5000L;
        this.B = dVar2;
        ThreadPoolExecutor c2 = com.ss.videoarch.strategy.b_.c.a().c();
        if (c2 == null) {
            PThreadPoolExecutor pThreadPoolExecutor = new PThreadPoolExecutor(1, 2, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new b());
            this.D = pThreadPoolExecutor;
            if (i == 1) {
                pThreadPoolExecutor.allowCoreThreadTimeOut(true);
            }
        } else {
            this.D = c2;
        }
        PThreadPoolExecutor pThreadPoolExecutor2 = new PThreadPoolExecutor(1, 2, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC0064a());
        this.E = pThreadPoolExecutor2;
        if (i == 1) {
            pThreadPoolExecutor2.allowCoreThreadTimeOut(true);
        }
    }

    public void a(Handler handler) {
        this.a = handler;
    }

    public void a(c cVar) {
        this.C = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
    }

    public JSONObject a(final String str) {
        JSONObject jSONObject;
        JSONArray jSONArray;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("StartStrategySDKCost", this.u);
            if (!this.L && !this.O) {
                jSONObject2.put("HasSendFirstRequest", this.v);
                jSONObject2.put("FirstResponseCost", this.w);
                jSONObject2.put("IsRemoteSorted", this.O);
                return jSONObject2;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        Map<String, com.ss.videoarch.strategy.inferenceEngine.b.b> map = G;
        com.ss.videoarch.strategy.inferenceEngine.b.b bVar = (com.ss.videoarch.strategy.inferenceEngine.b.b) ZeusTransformUtils.preCheckCast(map.get(str), com.ss.videoarch.strategy.inferenceEngine.b.b.class, "com.byted.broadcast.lite");
        String str2 = null;
        if (bVar != null) {
            str2 = bVar.a(a());
            jSONObject = bVar.c();
            jSONArray = bVar.a();
        } else {
            jSONObject = null;
            jSONArray = null;
        }
        if (this.f1357d == 1 && this.n == 1 && str2 == null && this.b && !this.x && map.containsKey(str)) {
            this.a.post(new Runnable() { // from class: com.ss.videoarch.strategy.inferenceEngine.b.a.1
                @Override // java.lang.Runnable
                public void run() {
                    a aVar = a.this;
                    aVar.a(aVar.B, str);
                }
            });
        }
        try {
            jSONObject2.put("Ip", str2);
            jSONObject2.put("EvaluatorSymbol", jSONObject);
            jSONObject2.put("RemoteResult", jSONArray);
            jSONObject2.put("RequestId", this.P);
            if (TextUtils.isEmpty(str2)) {
                Set<String> set = this.M;
                if (set != null && set.size() > 0) {
                    jSONObject2.put("HasGetDomainInfos", true);
                    if (this.M.contains(str)) {
                        jSONObject2.put("IsHostContained", true);
                    } else {
                        jSONObject2.put("IsHostContained", false);
                    }
                    if (bVar != null) {
                        jSONObject2.put("HasLocalDNSResult", bVar.c);
                    } else {
                        jSONObject2.put("HasLocalDNSResult", -1);
                    }
                } else {
                    jSONObject2.put("HasGetDomainInfos", false);
                }
                boolean z = this.x;
                if (z) {
                    jSONObject2.put("HasResetDNSResults", z);
                }
                jSONObject2.put("RetryFailStopScedule", this.y);
            }
        } catch (JSONException e3) {
            e3.printStackTrace();
        }
        return jSONObject2;
    }

    private void a(com.ss.videoarch.strategy.b_.a_.a aVar) {
        this.O = aVar.i;
        if (aVar.c != -1) {
            this.f1357d = aVar.c;
        }
        if (aVar.b != -1) {
            this.c = aVar.b;
        }
        if (aVar.f1334e == 1 && aVar.f1336g != null && !aVar.f1336g.isEmpty()) {
            this.f1359f = aVar.f1334e;
            this.s = aVar.f1336g;
            this.t = aVar.h;
        }
        if (aVar.f1335f == 1) {
            this.f1358e = aVar.f1335f;
        }
        if (aVar.m == 1) {
            this.l = aVar.m;
        }
    }

    public void a(com.ss.videoarch.strategy.b_.a_.a aVar, String str) {
        this.L = true;
        if (aVar != null) {
            if (this.M == null) {
                this.M = aVar.a();
                this.N = aVar.b();
            }
            this.P = aVar.k;
            a(aVar);
            Set<String> set = this.M;
            if (set == null || set.size() == 0) {
                G.clear();
                return;
            }
            Set hashSet = new HashSet();
            if (str == null) {
                hashSet = this.M;
            } else {
                hashSet.add(str);
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                String str2 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                com.ss.videoarch.strategy.inferenceEngine.b.b bVar = (com.ss.videoarch.strategy.inferenceEngine.b.b) ZeusTransformUtils.preCheckCast(G.get(str2), com.ss.videoarch.strategy.inferenceEngine.b.b.class, "com.byted.broadcast.lite");
                if (bVar == null) {
                    if (this.N.get(str2) != null) {
                        bVar = new com.ss.videoarch.strategy.inferenceEngine.b.b(str2, ((Integer) ZeusTransformUtils.preCheckCast(this.N.get(str2), Integer.class, "com.byted.broadcast.lite")).intValue());
                    } else {
                        bVar = new com.ss.videoarch.strategy.inferenceEngine.b.b(str2, 0);
                    }
                }
                JSONArray a = aVar.a(str2);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                if (a != null) {
                    for (int i = 0; i < a.length(); i++) {
                        JSONObject optJSONObject = a.optJSONObject(i);
                        if (optJSONObject.has("IP") && optJSONObject.has("DomainParseType")) {
                            if (optJSONObject.optInt("DomainParseType") == 0) {
                                arrayList2.add(optJSONObject.optString("IP"));
                            } else {
                                arrayList.add(optJSONObject.optString("IP"));
                            }
                        }
                    }
                }
                bVar.a(arrayList);
                bVar.b(arrayList2);
                bVar.a(aVar.l);
                G.put(str2, bVar);
                if (this.l == 1) {
                    String a2 = bVar.a(a());
                    if (!TextUtils.isEmpty(a2) && this.C != null) {
                        this.C.a(str2, a2);
                    }
                }
            }
            if (this.T) {
                return;
            }
            this.T = true;
            a(this.B, (String) null);
        }
    }

    public void a(d dVar, String str) {
        Set<String> set;
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        if (dVar2 == null) {
            return;
        }
        if (str == null) {
            Map<String, com.ss.videoarch.strategy.inferenceEngine.b.b> map = G;
            if (map != null && map.size() != 0 && (set = this.M) != null && set.size() != 0) {
                this.Q = 0;
                if (this.f1360g == 1) {
                    this.F.lock();
                    K.clear();
                    this.F.unlock();
                }
                J.clear();
                Iterator<String> it = this.M.iterator();
                while (it.hasNext()) {
                    String str2 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                    com.ss.videoarch.strategy.inferenceEngine.b.b bVar = (com.ss.videoarch.strategy.inferenceEngine.b.b) ZeusTransformUtils.preCheckCast(G.get(str2), com.ss.videoarch.strategy.inferenceEngine.b.b.class, "com.byted.broadcast.lite");
                    if (this.f1357d == 1 && bVar != null && bVar.b == 1) {
                        if (this.h != 2) {
                            if (TextUtils.equals(str2.substring(0, 4), this.h == 1 ? "pull" : "push")) {
                            }
                        }
                        J.add(bVar.a);
                    }
                }
                this.V = false;
                Iterator<com.ss.videoarch.strategy.inferenceEngine.b.b> it2 = G.values().iterator();
                while (it2.hasNext()) {
                    a((com.ss.videoarch.strategy.inferenceEngine.b.b) ZeusTransformUtils.preCheckCast(it2.next(), com.ss.videoarch.strategy.inferenceEngine.b.b.class, "com.byted.broadcast.lite"), dVar2, str);
                }
                this.x = false;
                return;
            }
            dVar2.a(str);
            return;
        }
        a((com.ss.videoarch.strategy.inferenceEngine.b.b) ZeusTransformUtils.preCheckCast(G.get(str), com.ss.videoarch.strategy.inferenceEngine.b.b.class, "com.byted.broadcast.lite"), dVar2, str);
    }

    public boolean a() {
        return this.c == 1 && (this.f1358e == 0 || this.p == 0);
    }

    public String a(boolean z, String str) {
        String b2;
        int i;
        if (!TextUtils.equals(str, null)) {
            String c2 = this.f1357d == 1 ? c(str) : "";
            b2 = this.O ? b(str) : "";
            if (b2.equals("")) {
                return c2;
            }
            if (!c2.equals("")) {
                return b2 + "," + c2;
            }
        } else {
            if (z) {
                return "" + d();
            }
            String c3 = (this.f1357d == 1 && ((i = this.f1360g) == 0 || (i == 1 && this.V))) ? c((String) null) : "";
            b2 = this.O ? b((String) null) : "";
            if (b2.equals("")) {
                return c3;
            }
            if (!c3.equals("")) {
                return b2 + "," + c3;
            }
        }
        return b2;
    }

    private String b(String str) {
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            Map<String, com.ss.videoarch.strategy.inferenceEngine.b.b> map = G;
            if (map != null && map.size() != 0) {
                sb.append("\"SelectNodeRequest\":{\"Enabled\":true,\"IsNeedIPV6\":" + a() + ",\"IPs\":{");
                Iterator<com.ss.videoarch.strategy.inferenceEngine.b.b> it = map.values().iterator();
                int i = 0;
                while (it.hasNext()) {
                    com.ss.videoarch.strategy.inferenceEngine.b.b bVar = (com.ss.videoarch.strategy.inferenceEngine.b.b) ZeusTransformUtils.preCheckCast(it.next(), com.ss.videoarch.strategy.inferenceEngine.b.b.class, "com.byted.broadcast.lite");
                    List<String> d2 = bVar.d();
                    if (d2 != null && d2.size() != 0) {
                        if (i != 0) {
                            sb.append(",");
                        }
                        sb.append("\"" + bVar.a + "\":[");
                        for (int i2 = 0; i2 < d2.size(); i2++) {
                            if (i2 != 0) {
                                sb.append(",");
                            }
                            sb.append("\"" + ((String) ZeusTransformUtils.preCheckCast(d2.get(i2), String.class, "com.byted.broadcast.lite")) + "\"");
                        }
                        sb.append("]");
                        i++;
                    }
                }
                sb.append("}}");
            }
        } else {
            Map<String, com.ss.videoarch.strategy.inferenceEngine.b.b> map2 = G;
            if (map2 != null && map2.size() != 0) {
                sb.append("\"SelectNodeRequest\":{\"Enabled\":true,\"IsNeedIPV6\":" + a() + ",\"IPs\":{");
                sb.append("\"" + str + "\":[");
                com.ss.videoarch.strategy.inferenceEngine.b.b bVar2 = (com.ss.videoarch.strategy.inferenceEngine.b.b) ZeusTransformUtils.preCheckCast(map2.get(str), com.ss.videoarch.strategy.inferenceEngine.b.b.class, "com.byted.broadcast.lite");
                List<String> arrayList = new ArrayList<>();
                if (bVar2 != null) {
                    arrayList = bVar2.d();
                }
                if (arrayList != null && arrayList.size() != 0) {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        if (i3 != 0) {
                            sb.append(",");
                        }
                        sb.append("\"" + ((String) ZeusTransformUtils.preCheckCast(arrayList.get(i3), String.class, "com.byted.broadcast.lite")) + "\"");
                    }
                }
                sb.append("]}}");
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x009c, code lost:
    
        if (android.text.TextUtils.equals(r7.substring(0, 4), r6.h == 1 ? "pull" : "push") != false) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String c(java.lang.String r7) {
        /*
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "com.byted.broadcast.lite"
            r2 = 0
            java.lang.String r3 = "\""
            if (r7 != 0) goto L6c
            java.lang.String r7 = "\"HTTPDNSRequest\":{\"Enabled\":true,\"DomainNames\":["
            r0.append(r7)
            java.util.List<java.lang.String> r7 = com.ss.videoarch.strategy.inferenceEngine.b.a.J
            java.util.Iterator r7 = r7.iterator()
        L17:
            boolean r4 = r7.hasNext()
            if (r4 == 0) goto L4e
            java.lang.Object r4 = r7.next()
            java.lang.Class<java.lang.String> r5 = java.lang.String.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r1)
            java.lang.String r4 = (java.lang.String) r4
            if (r2 == 0) goto L30
            java.lang.String r5 = ","
            r0.append(r5)
        L30:
            boolean r5 = android.text.TextUtils.isEmpty(r4)
            if (r5 != 0) goto L4b
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r3)
            r5.append(r4)
            r5.append(r3)
            java.lang.String r4 = r5.toString()
            r0.append(r4)
        L4b:
            int r2 = r2 + 1
            goto L17
        L4e:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r1 = "],\"IsNeedIPV6\":"
            r7.append(r1)
            boolean r1 = r6.a()
            r7.append(r1)
            java.lang.String r1 = "}"
            r7.append(r1)
            java.lang.String r7 = r7.toString()
            r0.append(r7)
            goto Ld5
        L6c:
            java.util.Map<java.lang.String, com.ss.videoarch.strategy.inferenceEngine.b.b> r4 = com.ss.videoarch.strategy.inferenceEngine.b.a.G
            java.lang.Object r5 = r4.get(r7)
            if (r5 == 0) goto Ld5
            java.lang.Object r4 = r4.get(r7)
            java.lang.Class<com.ss.videoarch.strategy.inferenceEngine.b.b> r5 = com.ss.videoarch.strategy.inferenceEngine.b.b.class
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r1)
            com.ss.videoarch.strategy.inferenceEngine.b.b r1 = (com.ss.videoarch.strategy.inferenceEngine.b.b) r1
            int r1 = r1.b
            r4 = 1
            if (r1 != r4) goto Ld5
            int r1 = r6.h
            r5 = 2
            if (r1 == r5) goto L9e
            r1 = 4
            java.lang.String r1 = r7.substring(r2, r1)
            int r2 = r6.h
            if (r2 != r4) goto L96
            java.lang.String r2 = "pull"
            goto L98
        L96:
            java.lang.String r2 = "push"
        L98:
            boolean r1 = android.text.TextUtils.equals(r1, r2)
            if (r1 == 0) goto Ld5
        L9e:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "\"HTTPDNSRequest\":{\"Enabled\":true,\"IsNeedIPV6\":"
            r1.append(r2)
            boolean r2 = r6.a()
            r1.append(r2)
            java.lang.String r2 = ",\"DomainNames\":["
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.append(r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r3)
            r1.append(r7)
            r1.append(r3)
            java.lang.String r7 = r1.toString()
            r0.append(r7)
            java.lang.String r7 = "]}"
            r0.append(r7)
        Ld5:
            java.lang.String r7 = r0.toString()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.videoarch.strategy.inferenceEngine.b.a.c(java.lang.String):java.lang.String");
    }

    public void b() {
        Set<String> set = this.M;
        if (set == null || set.size() == 0) {
            G.clear();
            return;
        }
        Iterator<String> it = this.M.iterator();
        while (it.hasNext()) {
            com.ss.videoarch.strategy.inferenceEngine.b.b bVar = (com.ss.videoarch.strategy.inferenceEngine.b.b) ZeusTransformUtils.preCheckCast(G.get((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite")), com.ss.videoarch.strategy.inferenceEngine.b.b.class, "com.byted.broadcast.lite");
            if (bVar != null) {
                bVar.b((List<String>) null);
                bVar.c(null);
                bVar.a((List<String>) null);
            }
        }
    }

    public void c() {
        if (this.L) {
            this.H.clear();
            G.clear();
            this.L = false;
        }
    }

    private void a(com.ss.videoarch.strategy.inferenceEngine.b.b bVar, d dVar, String str) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        if (this.L) {
            com.ss.videoarch.strategy.inferenceEngine.b.c cVar = new com.ss.videoarch.strategy.inferenceEngine.b.c(bVar.a);
            synchronized (this.H) {
                this.H.add(cVar);
            }
            Future<?> submit = this.D.submit(new Runnable(this, cVar, str, bVar, dVar2) { // from class: com.ss.videoarch.strategy.inferenceEngine.b.a.2
                final /* synthetic */ com.ss.videoarch.strategy.inferenceEngine.b.c a;
                final /* synthetic */ String b;
                final /* synthetic */ com.ss.videoarch.strategy.inferenceEngine.b.b c;

                /* renamed from: d, reason: collision with root package name */
                final /* synthetic */ d f1361d;

                /* renamed from: e, reason: collision with root package name */
                final /* synthetic */ a f1362e;

                {
                    d dVar3 = (d) ZeusTransformUtils.wrapperContextForParams(dVar2, d.class, "com.byted.broadcast.lite");
                    this.f1362e = this;
                    this.f1361d = dVar3;
                }

                @Override // java.lang.Runnable
                public void run() {
                    boolean z;
                    boolean z2;
                    synchronized (this.f1362e.H) {
                        z = !this.f1362e.H.contains(this.a);
                    }
                    if (z) {
                        Log.e("DnsOptimizer", "has cancelled");
                        return;
                    }
                    if (this.b != null && this.c.b() != null && !this.c.b().isEmpty()) {
                        synchronized (this.f1362e.H) {
                            this.f1362e.H.remove(this.a);
                        }
                        return;
                    }
                    List<String> a = this.a.a();
                    if (a != null && !a.isEmpty()) {
                        if (this.f1362e.f1358e == 1 && !this.f1362e.o) {
                            Iterator<String> it = a.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                String str2 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                                if (!TextUtils.isEmpty(str2) && str2.contains(":")) {
                                    this.f1362e.p = (int) NetworkProber.a().a(0, str2, 80, null);
                                    Log.d("DnsOptimizer", "onParseIPV6Address ip: " + str2 + ",result: " + this.f1362e.p);
                                    this.f1362e.o = true;
                                    break;
                                }
                            }
                        }
                        if (this.f1362e.f1359f == 1 && !this.f1362e.q && !this.f1362e.s.isEmpty() && this.f1362e.s.contentEquals(this.a.a) && this.f1362e.t != -1) {
                            Iterator<String> it2 = a.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                String str3 = (String) ZeusTransformUtils.preCheckCast(it2.next(), String.class, "com.byted.broadcast.lite");
                                if (!TextUtils.isEmpty(str3) && !str3.contains(":")) {
                                    this.f1362e.r = ((int) NetworkProber.a().a(1, str3, this.f1362e.t, this.f1362e.s)) >= 0 ? 1 : 0;
                                    this.f1362e.q = true;
                                    Log.d("DnsOptimizer", "EnableUDPProbe: " + this.f1362e.f1359f + " mUDPProbeHostName:" + this.f1362e.s + " ,result: " + this.f1362e.r);
                                }
                            }
                        }
                    }
                    if (this.f1362e.z == 1 && this.f1362e.A >= this.f1362e.i) {
                        try {
                            Thread.sleep(this.f1362e.A);
                        } catch (InterruptedException e2) {
                            e2.printStackTrace();
                        }
                        a = null;
                    }
                    this.c.c(a);
                    synchronized (this.f1362e.H) {
                        z2 = this.f1362e.H.remove(this.a) ? false : true;
                    }
                    if (z2) {
                        return;
                    }
                    if (this.b == null) {
                        a.c(this.f1362e);
                    }
                    if (this.f1362e.Q == this.f1362e.M.size() || this.b != null) {
                        this.f1362e.b = true;
                        if (this.f1362e.f1357d == 1 && this.f1362e.V) {
                            return;
                        }
                        this.f1361d.a(this.b);
                    }
                }
            });
            if (this.f1357d == 1 && this.m == 1) {
                this.E.submit(new Runnable(this, submit, bVar, dVar2, str) { // from class: com.ss.videoarch.strategy.inferenceEngine.b.a.3
                    final /* synthetic */ Future a;
                    final /* synthetic */ com.ss.videoarch.strategy.inferenceEngine.b.b b;
                    final /* synthetic */ d c;

                    /* renamed from: d, reason: collision with root package name */
                    final /* synthetic */ String f1363d;

                    /* renamed from: e, reason: collision with root package name */
                    final /* synthetic */ a f1364e;

                    {
                        Future future = (Future) ZeusTransformUtils.wrapperContextForParams(submit, Future.class, "com.byted.broadcast.lite");
                        d dVar3 = (d) ZeusTransformUtils.wrapperContextForParams(dVar2, d.class, "com.byted.broadcast.lite");
                        this.f1364e = this;
                        this.a = future;
                        this.b = bVar;
                        this.c = dVar3;
                        this.f1363d = str;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            this.a.get(this.f1364e.i, TimeUnit.MILLISECONDS);
                        } catch (Exception e2) {
                            this.a.cancel(true);
                            this.f1364e.b = true;
                            if (!this.f1364e.V) {
                                Log.w("DnsOptimizer", "post request when host " + this.b.a + "localdns timeout");
                                this.c.a(this.f1363d);
                            }
                            this.f1364e.V = true;
                            e2.printStackTrace();
                        }
                    }
                });
            }
        }
    }

    public int a(int i, int i2) {
        if (i != 0) {
            return i != 1 ? i2 : this.r;
        }
        return this.p;
    }

    /* compiled from: DnsOptimizer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    private static class b implements ThreadFactory {
        private final ThreadGroup a;
        private final AtomicInteger b;
        private final String c;

        private b() {
            ThreadGroup threadGroup;
            this.b = new AtomicInteger(1);
            SecurityManager securityManager = System.getSecurityManager();
            if (securityManager != null) {
                threadGroup = securityManager.getThreadGroup();
            } else {
                threadGroup = Thread.currentThread().getThreadGroup();
            }
            this.a = threadGroup;
            this.c = "dns-optimizer-";
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
            Thread thread = new Thread(this.a, runnable2, this.c + this.b.getAndIncrement(), 0L);
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            if (thread.getPriority() != 1) {
                thread.setPriority(1);
            }
            return thread;
        }
    }

    /* compiled from: DnsOptimizer.java */
    /* renamed from: com.ss.videoarch.strategy.inferenceEngine.b.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    private static class ThreadFactoryC0064a implements ThreadFactory {
        private final ThreadGroup a;
        private final AtomicInteger b;
        private final String c;

        private ThreadFactoryC0064a() {
            ThreadGroup threadGroup;
            this.b = new AtomicInteger(1);
            SecurityManager securityManager = System.getSecurityManager();
            if (securityManager != null) {
                threadGroup = securityManager.getThreadGroup();
            } else {
                threadGroup = Thread.currentThread().getThreadGroup();
            }
            this.a = threadGroup;
            this.c = "dns-optimizer-listen-";
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
            Thread thread = new Thread(this.a, runnable2, this.c + this.b.getAndIncrement(), 0L);
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            if (thread.getPriority() != 1) {
                thread.setPriority(1);
            }
            return thread;
        }
    }
}

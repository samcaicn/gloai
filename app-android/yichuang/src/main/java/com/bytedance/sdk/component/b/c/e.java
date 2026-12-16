package com.bytedance.sdk.component.b.c;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.frameworks.baselib.network.http.util.HttpHost;
import com.bytedance.sdk.component.a.b.aa;
import com.bytedance.sdk.component.a.b.y;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.net.InetAddress;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

/* compiled from: TNCManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class e {
    private a c;
    private boolean d;
    private b e;
    private Context g;
    private d h;
    private int s;
    private long b = 0;
    private boolean f = false;
    private int i = 0;
    private long j = 19700101000L;
    private int k = 0;
    private HashMap<String, Integer> l = new HashMap<>();
    private HashMap<String, Integer> m = new HashMap<>();
    private int n = 0;
    private HashMap<String, Integer> o = new HashMap<>();
    private HashMap<String, Integer> p = new HashMap<>();
    private boolean q = true;
    private Map<String, Integer> r = new HashMap();
    Handler a = new Handler(Looper.getMainLooper()) { // from class: com.bytedance.sdk.component.b.c.e.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 10000) {
                return;
            }
            e.this.a(message.arg1 != 0);
        }
    };

    private boolean a(int i) {
        return i >= 200 && i < 400;
    }

    private e() {
    }

    public e(int i) {
        this.s = i;
    }

    public String a() {
        return "ttnet_tnc_config" + this.s;
    }

    public a b() {
        return this.c;
    }

    public boolean c() {
        return this.d;
    }

    public b d() {
        return this.e;
    }

    public void e() {
        this.r.clear();
    }

    public c f() {
        d dVar = this.h;
        if (dVar != null) {
            return dVar.c();
        }
        return null;
    }

    public Map<String, String> g() {
        c f = f();
        if (f != null) {
            return f.d;
        }
        return null;
    }

    public d h() {
        return this.h;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String a(java.lang.String r7) {
        /*
            r6 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 != 0) goto L100
            java.lang.String r0 = "/network/get_network"
            boolean r0 = r7.contains(r0)
            if (r0 != 0) goto L100
            java.lang.String r0 = "/get_domains/v4"
            boolean r0 = r7.contains(r0)
            if (r0 != 0) goto L100
            java.lang.String r0 = "/ies/speed"
            boolean r0 = r7.contains(r0)
            if (r0 == 0) goto L20
            goto L100
        L20:
            r0 = 0
            java.net.URL r1 = new java.net.URL     // Catch: java.lang.Throwable -> L31
            r1.<init>(r7)     // Catch: java.lang.Throwable -> L31
            java.lang.String r2 = r1.getProtocol()     // Catch: java.lang.Throwable -> L31
            java.lang.String r0 = r1.getHost()     // Catch: java.lang.Throwable -> L2f
            goto L36
        L2f:
            r1 = move-exception
            goto L33
        L31:
            r1 = move-exception
            r2 = r0
        L33:
            r1.printStackTrace()
        L36:
            boolean r1 = android.text.TextUtils.isEmpty(r2)
            if (r1 != 0) goto L100
            java.lang.String r1 = "http"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L4c
            java.lang.String r1 = "https"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L100
        L4c:
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 == 0) goto L54
            goto L100
        L54:
            boolean r1 = r6.d(r0)
            java.lang.String r3 = "TNCManager"
            if (r1 == 0) goto L71
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "handleHostMapping, TNC host faild num over limit: "
            r1.append(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            com.bytedance.sdk.component.b.d.b.b(r3, r0)
            return r7
        L71:
            java.util.Map r1 = r6.g()
            if (r1 == 0) goto Lec
            boolean r4 = r1.containsKey(r0)
            if (r4 != 0) goto L7e
            goto Lec
        L7e:
            java.lang.Object r1 = r1.get(r0)
            java.lang.Class<java.lang.String> r4 = java.lang.String.class
            java.lang.String r5 = "com.byted.broadcast.lite"
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r4, r5)
            java.lang.String r1 = (java.lang.String) r1
            boolean r4 = android.text.TextUtils.isEmpty(r1)
            if (r4 == 0) goto L93
            return r7
        L93:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "handleHostMapping, match, origin: "
            r4.append(r5)
            r4.append(r7)
            java.lang.String r4 = r4.toString()
            com.bytedance.sdk.component.b.d.b.b(r3, r4)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r2)
            java.lang.String r5 = "://"
            r4.append(r5)
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r2)
            r4.append(r5)
            r4.append(r1)
            java.lang.String r1 = r4.toString()
            boolean r2 = r7.startsWith(r0)
            if (r2 == 0) goto Ld7
            java.lang.String r7 = r7.replaceFirst(r0, r1)
        Ld7:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "handleHostMapping, target: "
            r0.append(r1)
            r0.append(r7)
            java.lang.String r0 = r0.toString()
            com.bytedance.sdk.component.b.d.b.b(r3, r0)
            return r7
        Lec:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "handleHostMapping, nomatch: "
            r1.append(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            com.bytedance.sdk.component.b.d.b.b(r3, r0)
        L100:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.b.c.e.a(java.lang.String):java.lang.String");
    }

    public synchronized void a(y yVar, aa aaVar) {
        if (yVar == null || aaVar == null) {
            return;
        }
        if (this.q) {
            if (com.bytedance.sdk.component.b.d.e.a(this.g)) {
                URL url = null;
                try {
                    url = yVar.a().a();
                } catch (Exception unused) {
                }
                if (url == null) {
                    return;
                }
                String protocol = url.getProtocol();
                String host = url.getHost();
                String path = url.getPath();
                String a = a(yVar);
                int c = aaVar.c();
                if (HttpHost.DEFAULT_SCHEME_NAME.equals(protocol) || "https".equals(protocol)) {
                    if (TextUtils.isEmpty(a)) {
                        return;
                    }
                    com.bytedance.sdk.component.b.d.b.b("TNCManager", "onResponse, url: " + protocol + "://" + host + "#" + a + "#" + c);
                    c f = f();
                    if (f != null && f.b) {
                        a(aaVar, host);
                    }
                    if (f == null) {
                        return;
                    }
                    com.bytedance.sdk.component.b.d.b.b("TNCManager", "onResponse, url matched: " + protocol + "://" + host + "#" + a + "#" + c + " " + this.k + "#" + this.l.size() + "#" + this.m.size() + " " + this.n + "#" + this.o.size() + "#" + this.p.size());
                    if (c > 0) {
                        if (a(c)) {
                            if (this.k > 0 || this.n > 0) {
                                i();
                            }
                            c(host);
                        } else if (!b(c)) {
                            this.n++;
                            this.o.put(path, 0);
                            this.p.put(a, 0);
                            if (this.n >= f.h && this.o.size() >= f.i && this.p.size() >= f.j) {
                                com.bytedance.sdk.component.b.d.b.b("TNCManager", "onResponse, url doUpdate: " + protocol + "://" + host + "#" + a + "#" + c);
                                a(false, 0L);
                                i();
                            }
                            b(host);
                        }
                    }
                }
            }
        }
    }

    private String a(y yVar) {
        if (yVar == null || yVar.a() == null) {
            return "";
        }
        if (yVar.a().a() != null) {
            try {
            } catch (Exception unused) {
                return "";
            }
        }
        return InetAddress.getByName(yVar.a().a().getHost()).getHostAddress();
    }

    private void b(String str) {
        Map<String, String> g;
        if (TextUtils.isEmpty(str) || (g = g()) == null || !g.containsValue(str)) {
            return;
        }
        if (this.r.get(str) == null) {
            this.r.put(str, 1);
        } else {
            this.r.put(str, Integer.valueOf(((Integer) ZeusTransformUtils.preCheckCast(this.r.get(str), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue() + 1));
        }
    }

    private void c(String str) {
        if (!TextUtils.isEmpty(str) && this.r.containsKey(str)) {
            this.r.put(str, 0);
        }
    }

    private boolean d(String str) {
        Map<String, String> g = g();
        if (g == null) {
            return false;
        }
        String str2 = (String) ZeusTransformUtils.preCheckCast(g.get(str), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (TextUtils.isEmpty(str2) || this.r.get(str2) == null || ((Integer) ZeusTransformUtils.preCheckCast(this.r.get(str2), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue() < 3) {
            return false;
        }
        com.bytedance.sdk.component.b.d.b.b("TNCManager", "handleHostMapping, TNC host faild num over limit: " + str);
        return true;
    }

    public synchronized void a(y yVar, Exception exc) {
        if (yVar != null) {
            if (yVar.a() != null && exc != null) {
                if (this.q) {
                    if (com.bytedance.sdk.component.b.d.e.a(this.g)) {
                        URL url = null;
                        try {
                            url = yVar.a().a();
                        } catch (Exception unused) {
                        }
                        if (url == null) {
                            return;
                        }
                        String protocol = url.getProtocol();
                        String host = url.getHost();
                        String path = url.getPath();
                        String a = a(yVar);
                        if (HttpHost.DEFAULT_SCHEME_NAME.equals(protocol) || "https".equals(protocol)) {
                            c f = f();
                            if (f == null) {
                                return;
                            }
                            com.bytedance.sdk.component.b.d.b.b("TNCManager", "onError, url matched: " + protocol + "://" + host + "#" + a + "# " + this.k + "#" + this.l.size() + "#" + this.m.size() + " " + this.n + "#" + this.o.size() + "#" + this.p.size());
                            this.k = this.k + 1;
                            this.l.put(path, 0);
                            this.m.put(a, 0);
                            if (this.k >= f.e && this.l.size() >= f.f && this.m.size() >= f.g) {
                                com.bytedance.sdk.component.b.d.b.b("TNCManager", "onError, url doUpate: " + protocol + "://" + host + "#" + a);
                                a(false, 0L);
                                i();
                            }
                            b(host);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00a1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(com.bytedance.sdk.component.a.b.aa r12, java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.b.c.e.a(com.bytedance.sdk.component.a.b.aa, java.lang.String):void");
    }

    private void a(boolean z, long j) {
        if (this.a.hasMessages(10000)) {
            return;
        }
        Message obtainMessage = this.a.obtainMessage();
        obtainMessage.what = 10000;
        obtainMessage.arg1 = z ? 1 : 0;
        if (j > 0) {
            this.a.sendMessageDelayed(obtainMessage, j);
        } else {
            this.a.sendMessage(obtainMessage);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z) {
        if (f() == null) {
            return;
        }
        com.bytedance.sdk.component.b.d.b.b("TNCManager", "doUpdateRemote, " + z);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (!z && this.b + (r0.k * 1000) > elapsedRealtime) {
            com.bytedance.sdk.component.b.d.b.b("TNCManager", "doUpdateRemote, time limit");
        } else {
            this.b = elapsedRealtime;
            g.a().a(this.s, this.g).b(com.bytedance.sdk.component.b.d.e.a(this.g));
        }
    }

    private void i() {
        com.bytedance.sdk.component.b.d.b.b("TNCManager", "resetTNCControlState");
        this.k = 0;
        this.l.clear();
        this.m.clear();
        this.n = 0;
        this.o.clear();
        this.p.clear();
    }

    private boolean b(int i) {
        if (i < 100 || i >= 1000) {
            return true;
        }
        c f = f();
        if (f == null || TextUtils.isEmpty(f.m)) {
            return false;
        }
        String str = f.m;
        StringBuilder sb = new StringBuilder();
        sb.append("");
        sb.append(i);
        return str.contains(sb.toString());
    }
}

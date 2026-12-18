package com.mob.mcl.b;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import com.mob.MobSDK;
import com.mob.apc.b;
import com.mob.commons.ab;
import com.mob.mcl.BusinessMessageListener;
import com.mob.mcl.MobMCL;
import com.mob.mcl.TcpStatus;
import com.mob.mcl.c.h;
import com.mob.mgs.OnIdChangeListener;
import com.mob.tools.MobLog;
import com.mob.tools.network.HttpResponseCallback;
import com.mob.tools.network.NetworkHelper;
import com.mob.tools.network.StringPart;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.Data;
import com.mob.tools.utils.HashonHelper;
import com.mob.tools.utils.UIHandler;
import com.mob.tools.utils.e;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class a {
    public static final ExecutorService a = Executors.newSingleThreadExecutor();
    private static AtomicBoolean b = new AtomicBoolean(false);
    private static NetworkHelper c = new NetworkHelper();
    private static CopyOnWriteArraySet<String> d = new CopyOnWriteArraySet<>();

    /* renamed from: com.mob.mcl.b.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class C0147a implements b.InterfaceC0138b {
        private C0147a() {
        }

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0128 -> B:11:0x0138). Please report as a decompilation issue!!! */
        @Override // com.mob.apc.b.InterfaceC0138b
        public com.mob.apc.a a(String str, com.mob.apc.a aVar, long j) {
            com.mob.apc.a a = com.mob.mcl.a_.a.a().a(str, aVar);
            if (a != null) {
                try {
                    Object obj = a.d;
                    if (obj != null && (obj instanceof com.mob.mcl.a_.b)) {
                        com.mob.mcl.a_.b bVar = (com.mob.mcl.a_.b) obj;
                        NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
                        networkTimeOut.readTimout = bVar.f274f;
                        networkTimeOut.connectionTimeout = bVar.g;
                        if ("POST".equals(bVar.a)) {
                            a.d = null;
                            a.a(true, bVar.b, com.mob.mcl.a_.b.a(bVar.c), new StringPart().append(bVar.d), bVar.e, com.mob.mcl.a_.a(bVar.b, a), networkTimeOut);
                        } else if ("GET".equals(bVar.a)) {
                            com.mob.mcl.a_.a.a().b(a.a(true, bVar.b, null, com.mob.mcl.a_.b.a(bVar.c), networkTimeOut), a);
                        }
                    } else if (a.a == 9004) {
                        String string = aVar.e.getString("data");
                        long j2 = aVar.e.getLong("uniqueId");
                        if (!TextUtils.isEmpty(string)) {
                            try {
                                HashMap fromJson = HashonHelper.fromJson(h.b().a(h.b().h(), string));
                                String str2 = (String) fromJson.get("workId");
                                int a2 = h.a((HashMap<String, Object>) fromJson, "expire", 0);
                                boolean z = h.a((HashMap<String, Object>) fromJson, "needRepeat", 0) == 1;
                                int a3 = h.a((HashMap<String, Object>) fromJson, "type", 0);
                                String str3 = (String) fromJson.get("data");
                                if (a3 != 1 && a3 != 2) {
                                    boolean a4 = h.b().a(j2, str2, a2, a3, str3);
                                    Bundle bundle = new Bundle();
                                    bundle.putBoolean("needRepeat", z);
                                    bundle.putInt("repeat", a4 ? 1 : 0);
                                    a.e = bundle;
                                } else {
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putString("data", str3);
                                    bundle2.putString("workId", str2);
                                    bundle2.putLong("uniqueId", aVar.e.getLong("uniqueId"));
                                    bundle2.putInt("expire", a2);
                                    bundle2.putInt("msgType", a3);
                                    int a5 = h.b().a(bundle2);
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putBoolean("needRepeat", z);
                                    bundle3.putInt("repeat", a5);
                                    a.e = bundle3;
                                }
                            } catch (Throwable th) {
                                com.mob.mcl.d.b.a().a(th);
                            }
                        }
                    }
                } catch (Throwable th2) {
                    com.mob.mcl.d.b.a().a(th2);
                }
            }
            return a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(final int i) {
        if (i < 6) {
            boolean isInMainProcess = DH.SyncMtd.isInMainProcess();
            com.mob.mcl.d.b.a().b("tp rgs, main p: " + isInMainProcess);
            final boolean z = !isInMainProcess && com.mob.mcl.a_.a.a().b();
            a(5000, new e<Boolean>() { // from class: com.mob.mcl.b.a.4
                @Override // com.mob.tools.utils.e
                public void a(Boolean bool) {
                    if (!bool.booleanValue()) {
                        if (!z && !h.b().a()) {
                            int i2 = i;
                            if (i2 == 0) {
                                a.b(i2 + 1, 10);
                                return;
                            }
                            if (i2 == 1) {
                                a.b(i2 + 1, 30);
                                return;
                            }
                            if (i2 == 2) {
                                a.b(i2 + 1, 60);
                                return;
                            }
                            if (i2 == 3) {
                                a.b(i2 + 1, 180);
                                return;
                            } else if (i2 == 4) {
                                a.b(i2 + 1, 300);
                                return;
                            } else {
                                h.b().b(TcpStatus.obtain(20));
                                return;
                            }
                        }
                        h.b().b(TcpStatus.obtain(22));
                        return;
                    }
                    h.b().b(TcpStatus.obtain(10));
                }
            });
        }
    }

    public static void b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        d.remove(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Runnable c(final int i) {
        return new Runnable() { // from class: com.mob.mcl.b.a.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    a.d(i);
                } catch (Throwable th) {
                    com.mob.mcl.d.b.a().a(th);
                }
            }
        };
    }

    public static void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        d.add(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(final int i, int i2) {
        com.mob.mcl.d.b.a().b("sched: count: " + i + ", delay: " + i2);
        UIHandler.sendEmptyMessageDelayed(0, (long) (i2 * 1000), new Handler.Callback() { // from class: com.mob.mcl.b.a.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                try {
                    if (h.b().c()) {
                        return false;
                    }
                    a.a.execute(a.c(i));
                    return false;
                } catch (Throwable th) {
                    MobLog.getInstance().d(th);
                    return false;
                }
            }
        });
    }

    private static void d() {
        try {
        } finally {
            try {
            } finally {
            }
        }
        if (!b.getAndSet(true)) {
            boolean isInMainProcess = DH.SyncMtd.isInMainProcess();
            com.mob.mcl.d.b.a().b("rgs tp, main p: " + isInMainProcess);
            if (isInMainProcess) {
                if (!h.b().g) {
                    b.set(false);
                } else if (h.b().d()) {
                    h.b().a(3000, new e<Boolean>() { // from class: com.mob.mcl.b.a.7
                        @Override // com.mob.tools.utils.e
                        public void a(Boolean bool) {
                            if (bool.booleanValue()) {
                                com.mob.mcl.c.b.a();
                                a.b.set(false);
                            } else {
                                com.mob.mcl.d.b.a().a("tp reg failed");
                            }
                        }
                    });
                } else {
                    a.execute(new Runnable() { // from class: com.mob.mcl.b.a.8
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                if (h.b().c()) {
                                    return;
                                }
                                if (!h.b().d()) {
                                    h.b().f();
                                }
                                h.b().a(new e<Boolean>() { // from class: com.mob.mcl.b.a.8.1
                                    @Override // com.mob.tools.utils.e
                                    public void a(Boolean bool) {
                                        if (h.b().i) {
                                            return;
                                        }
                                        a.b(new e<Void>() { // from class: com.mob.mcl.b.a.8.1.1
                                            @Override // com.mob.tools.utils.e
                                            public void a(Void r1) {
                                            }
                                        });
                                    }
                                });
                            } catch (Throwable unused) {
                            }
                        }
                    });
                }
            }
        }
    }

    public static void a(Context context, String str, String str2) {
        Context applicationContext;
        com.mob.mcl.d.b.a().a("mcl ini");
        if (context == null) {
            applicationContext = MobSDK.getContext();
        } else {
            applicationContext = context.getApplicationContext();
        }
        h.b().a(applicationContext, str, str2);
        com.mob.mcl.a_.a.a().a(applicationContext, new C0147a());
        ab.a().a("use_config", false);
        b(0, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(final e<Void> eVar) {
        if (!com.mob.mcl.a_.a.a().b()) {
            com.mob.mcl.a_.a.a().a(new e<Void>() { // from class: com.mob.mcl.b.a.9
                @Override // com.mob.tools.utils.e
                public void a(Void r2) {
                    e eVar2 = e.this;
                    if (eVar2 != null) {
                        eVar2.a(null);
                    }
                }
            });
        } else if (eVar != null) {
            eVar.a(null);
        }
    }

    public static long b() {
        h.b().g();
        return h.b().l;
    }

    private static void a(int i, final e<Boolean> eVar) {
        Boolean bool = Boolean.FALSE;
        if (b.getAndSet(true)) {
            if (eVar != null) {
                eVar.a(bool);
                return;
            }
            return;
        }
        try {
            boolean isInMainProcess = DH.SyncMtd.isInMainProcess();
            com.mob.mcl.d.b.a().b("init tp, main p: " + isInMainProcess);
            if (isInMainProcess) {
                h.b().f();
                if (!h.b().g) {
                    b.set(false);
                    h.b().a(TcpStatus.obtain(21).setDetailedMsg("global: " + h.b().g));
                    if (eVar != null) {
                        eVar.a(bool);
                    }
                } else if (h.b().d()) {
                    h.b().a(i, new e<Boolean>() { // from class: com.mob.mcl.b.a.5
                        @Override // com.mob.tools.utils.e
                        public void a(Boolean bool2) {
                            if (bool2.booleanValue()) {
                                com.mob.mcl.c.b.a();
                                if (h.b().i) {
                                    a.b.set(false);
                                    e eVar2 = e.this;
                                    if (eVar2 != null) {
                                        eVar2.a(Boolean.TRUE);
                                        return;
                                    }
                                    return;
                                }
                                a.b(new e<Void>() { // from class: com.mob.mcl.b.a.5.1
                                    @Override // com.mob.tools.utils.e
                                    public void a(Void r2) {
                                        a.b.set(false);
                                        e eVar3 = e.this;
                                        if (eVar3 != null) {
                                            eVar3.a(Boolean.TRUE);
                                        }
                                    }
                                });
                                return;
                            }
                            com.mob.mcl.d.b.a().a("tp reg failed");
                            a.b(new e<Void>() { // from class: com.mob.mcl.b.a.5.2
                                @Override // com.mob.tools.utils.e
                                public void a(Void r2) {
                                    a.b.set(false);
                                    e eVar3 = e.this;
                                    if (eVar3 != null) {
                                        eVar3.a(Boolean.FALSE);
                                    }
                                }
                            });
                        }
                    });
                } else {
                    h.b().a(TcpStatus.obtain(21).setDetailedMsg("unavailable(global: " + h.b().g + ", connect: " + h.b().h + ")"));
                    com.mob.mcl.d.b.a().a("tp reg avail false");
                }
                return;
            }
            h.b().a(TcpStatus.obtain(21).setDetailedMsg("sub process"));
            b(new e<Void>() { // from class: com.mob.mcl.b.a.6
                @Override // com.mob.tools.utils.e
                public void a(Void r2) {
                    a.b.set(false);
                    e eVar2 = e.this;
                    if (eVar2 != null) {
                        eVar2.a(Boolean.FALSE);
                    }
                }
            });
        } finally {
            try {
            } finally {
            }
        }
    }

    public static String a(boolean z, String str, HashMap<String, Object> hashMap, HashMap<String, String> hashMap2, NetworkHelper.NetworkTimeOut networkTimeOut) {
        CopyOnWriteArraySet<String> copyOnWriteArraySet;
        if (!z && (copyOnWriteArraySet = d) != null) {
            Iterator<String> it = copyOnWriteArraySet.iterator();
            while (it.hasNext()) {
                if (str.equals(it.next())) {
                    String httpGetNew = c.httpGetNew(str, hashMap, hashMap2, networkTimeOut);
                    com.mob.mcl.d.b.a().a("mcl htp");
                    return httpGetNew;
                }
            }
        }
        if (hashMap != null) {
            String a2 = a(hashMap);
            if (a2.length() > 0) {
                str = str + "?" + a2;
            }
            hashMap = null;
        }
        if (h.b().e()) {
            if (!h.b().c()) {
                d();
            }
            if (h.b().c()) {
                HashMap<String, Object> a3 = h.b().a(1004, networkTimeOut.readTimout, a("GET", str, hashMap2, null));
                if (a3 != null) {
                    com.mob.mcl.d.b.a().a("mcl tp");
                    return HashonHelper.fromHashMap(a3);
                }
                if (!z) {
                    String httpGetNew2 = c.httpGetNew(str, hashMap, hashMap2, networkTimeOut);
                    com.mob.mcl.d.b.a().a("mcl htp");
                    return httpGetNew2;
                }
            }
        }
        if (z) {
            return null;
        }
        if (h.b().e()) {
            if (!com.mob.mcl.a_.a.a().b()) {
                b(5, 0);
            }
            return a(str, hashMap2, networkTimeOut);
        }
        return c.httpGetNew(str, null, hashMap2, networkTimeOut);
    }

    public static void a(boolean z, String str, HashMap<String, String> hashMap, StringPart stringPart, int i, HttpResponseCallback httpResponseCallback, NetworkHelper.NetworkTimeOut networkTimeOut) {
        CopyOnWriteArraySet<String> copyOnWriteArraySet;
        if (!z && (copyOnWriteArraySet = d) != null && !copyOnWriteArraySet.isEmpty()) {
            Iterator<String> it = d.iterator();
            while (it.hasNext()) {
                if (str.equals(it.next())) {
                    c.rawPost(str, hashMap, stringPart, i, httpResponseCallback, networkTimeOut);
                    return;
                }
            }
        }
        if (h.b().e()) {
            if (!h.b().c()) {
                d();
            }
            if (h.b().c()) {
                HashMap<String, Object> a2 = h.b().a(1004, networkTimeOut.readTimout, a("POST", str, hashMap, stringPart));
                if (a2 != null) {
                    httpResponseCallback.onResponse(com.mob.mcl.a_.a(new b(a2)));
                    return;
                } else if (!z) {
                    c.rawPost(str, hashMap, stringPart, i, httpResponseCallback, networkTimeOut);
                    return;
                }
            }
        }
        if (z) {
            httpResponseCallback.onResponse(null);
        } else {
            if (h.b().e()) {
                if (!com.mob.mcl.a_.a.a().b()) {
                    b(5, 0);
                }
                a(str, hashMap, stringPart, i, httpResponseCallback, networkTimeOut);
                return;
            }
            c.rawPost(str, hashMap, stringPart, i, httpResponseCallback, networkTimeOut);
        }
    }

    public static void a(boolean z, String str, HashMap<String, String> hashMap, byte[] bArr, int i, HttpResponseCallback httpResponseCallback, NetworkHelper.NetworkTimeOut networkTimeOut) {
        CopyOnWriteArraySet<String> copyOnWriteArraySet;
        if (!z && (copyOnWriteArraySet = d) != null && !copyOnWriteArraySet.isEmpty()) {
            Iterator<String> it = d.iterator();
            while (it.hasNext()) {
                if (str.equals(it.next())) {
                    a(str, hashMap, bArr, i, httpResponseCallback, networkTimeOut);
                    return;
                }
            }
        }
        if (h.b().e()) {
            if (!h.b().c()) {
                d();
            }
            if (h.b().c()) {
                HashMap<String, Object> a2 = h.b().a(1004, networkTimeOut.readTimout, a("POST", str, hashMap, new StringPart().append(Base64.encodeToString(bArr, 2))));
                if (a2 != null) {
                    httpResponseCallback.onResponse(com.mob.mcl.a_.a(new b(a2)));
                    return;
                } else if (!z) {
                    a(str, hashMap, bArr, i, httpResponseCallback, networkTimeOut);
                    return;
                }
            }
        }
        if (z) {
            httpResponseCallback.onResponse(null);
            return;
        }
        if (h.b().e()) {
            if (!com.mob.mcl.a_.a.a().b()) {
                b(5, 0);
            }
            String a3 = com.mob.mcl.a_.a.a().a("POST", str, hashMap, new StringPart().append(Base64.encodeToString(bArr, 2)), i, networkTimeOut);
            if (!TextUtils.isEmpty(a3)) {
                httpResponseCallback.onResponse(com.mob.mcl.a_.a(new b(HashonHelper.fromJson(a3), true)));
                return;
            } else {
                a(str, hashMap, bArr, i, httpResponseCallback, networkTimeOut);
                return;
            }
        }
        a(str, hashMap, bArr, i, httpResponseCallback, networkTimeOut);
    }

    private static void a(String str, HashMap<String, String> hashMap, byte[] bArr, int i, HttpResponseCallback httpResponseCallback, NetworkHelper.NetworkTimeOut networkTimeOut) {
        if (hashMap != null) {
            hashMap.remove("Content-Length");
            hashMap.remove("sign");
        }
        c.httpPostWithBytes(str, bArr, hashMap, i, httpResponseCallback, networkTimeOut);
    }

    private static String a(String str, String str2, HashMap<String, String> hashMap, StringPart stringPart) {
        HashMap hashMap2 = new HashMap();
        hashMap2.put("type", str);
        hashMap2.put("url", str2);
        HashMap hashMap3 = new HashMap();
        if (hashMap != null) {
            hashMap3.putAll(hashMap);
        }
        hashMap2.put("headers", hashMap3);
        if (stringPart != null) {
            hashMap2.put("body", stringPart.toString());
        }
        return HashonHelper.fromHashMap(hashMap2);
    }

    private static String a(String str, HashMap<String, String> hashMap, NetworkHelper.NetworkTimeOut networkTimeOut) {
        String a2 = com.mob.mcl.a_.a.a().a("GET", str, hashMap, null, 0, networkTimeOut);
        if (!TextUtils.isEmpty(a2)) {
            com.mob.mcl.d.b.a().a("mcl apc");
            return a2;
        }
        String httpGetNew = c.httpGetNew(str, null, hashMap, networkTimeOut);
        com.mob.mcl.d.b.a().a("mcl htp");
        return httpGetNew;
    }

    private static void a(String str, HashMap<String, String> hashMap, StringPart stringPart, int i, HttpResponseCallback httpResponseCallback, NetworkHelper.NetworkTimeOut networkTimeOut) {
        String a2 = com.mob.mcl.a_.a.a().a("POST", str, hashMap, stringPart, i, networkTimeOut);
        if (!TextUtils.isEmpty(a2)) {
            httpResponseCallback.onResponse(com.mob.mcl.a_.a(new b(HashonHelper.fromJson(a2), true)));
        } else {
            c.rawPost(str, hashMap, stringPart, i, httpResponseCallback, networkTimeOut);
        }
    }

    private static String a(HashMap<String, Object> hashMap) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, Object> entry : hashMap.entrySet()) {
            String urlEncode = Data.urlEncode(entry.getKey(), "utf-8");
            String urlEncode2 = entry.getValue() == null ? "" : Data.urlEncode(String.valueOf(entry.getValue()), "utf-8");
            if (sb.length() > 0) {
                sb.append('&');
            }
            sb.append(urlEncode);
            sb.append('=');
            sb.append(urlEncode2);
        }
        return sb.toString();
    }

    public static String a() {
        h.b().g();
        return h.b().k;
    }

    public static void a(OnIdChangeListener onIdChangeListener) {
        h.b().a(onIdChangeListener);
        h.b().g();
    }

    public static void a(String str, long j, final e<Boolean> eVar) {
        Boolean bool = Boolean.FALSE;
        h.b().a(str, j);
        try {
            if (h.b().d()) {
                if (!h.b().c()) {
                    a(3000, new e<Boolean>() { // from class: com.mob.mcl.b.a.10
                        @Override // com.mob.tools.utils.e
                        public void a(Boolean bool2) {
                            h.b().b(new e<Boolean>() { // from class: com.mob.mcl.b.a.10.1
                                @Override // com.mob.tools.utils.e
                                public void a(Boolean bool3) {
                                    e eVar2 = e.this;
                                    if (eVar2 != null) {
                                        eVar2.a(bool3);
                                    }
                                }
                            });
                        }
                    });
                } else {
                    h.b().b(new e<Boolean>() { // from class: com.mob.mcl.b.a.2
                        @Override // com.mob.tools.utils.e
                        public void a(Boolean bool2) {
                            e eVar2 = e.this;
                            if (eVar2 != null) {
                                eVar2.a(bool2);
                            }
                        }
                    });
                }
            } else if (eVar != null) {
                eVar.a(bool);
            }
        } catch (Throwable th) {
            com.mob.mcl.d.b.a().a(th);
            if (eVar != null) {
                eVar.a(bool);
            }
        }
    }

    public static void a(MobMCL.ELPMessageListener eLPMessageListener) {
        h.b().a(eLPMessageListener);
    }

    public static void a(int i, BusinessMessageListener businessMessageListener) {
        h.b().a(i, businessMessageListener);
    }
}

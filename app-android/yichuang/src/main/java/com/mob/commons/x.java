package com.mob.commons;

import android.os.Process;
import android.text.TextUtils;
import com.mob.MobSDK;
import com.mob.tools.MobLog;
import com.mob.tools.log.NLog;
import com.mob.tools.network.NetworkHelper;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.Data;
import com.mob.tools.utils.FileLocker;
import com.mob.tools.utils.HashonHelper;
import java.net.InetSocketAddress;
import java.nio.channels.ServerSocketChannel;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class x {
    private static volatile boolean a = true;
    private static AtomicInteger b = new AtomicInteger(-1);
    private static AtomicBoolean c = new AtomicBoolean(false);
    private static AtomicBoolean d = new AtomicBoolean(false);
    private static w e = new w();

    /* renamed from: f, reason: collision with root package name */
    private static volatile String f271f;

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(boolean z, boolean z2) {
        if (!z2) {
            e.a();
        }
        if (!z) {
            if (z2) {
                return;
            }
            e.b();
            return;
        }
        if (TextUtils.isEmpty(C0244r.a)) {
            String k = ab.a().k();
            if (TextUtils.isEmpty(k)) {
                k = i();
            }
            if (!TextUtils.isEmpty(k)) {
                C0244r.c = k;
                ab.a().e(k);
            }
        } else {
            C0244r.c = C0244r.a;
            ab.a().e(C0244r.a);
        }
        if (TextUtils.isEmpty(C0244r.b)) {
            String l = ab.a().l();
            if (!TextUtils.isEmpty(l)) {
                C0244r.d = l;
            }
        } else {
            C0244r.d = C0244r.b;
            ab.a().f(C0244r.b);
        }
        CountDownLatch g = g();
        MobLog.getInstance().d(DH.SyncMtd.isInMainProcess() ? "main" : "sub", new Object[0]);
        if (!z2) {
            a(g);
        } else {
            aa.a();
            b.h();
        }
    }

    public static int d() {
        int c2 = c();
        return c2 != -1 ? c2 : e();
    }

    public static int e() {
        int b2 = ab.b() ? ab.a().b(ab.e, -1) : -1;
        MobLog.getInstance().d("get py grtd status cac: " + b2, new Object[0]);
        return b2;
    }

    public static String f() {
        return "ecpgnjvr<1fxsowaktq0{EKhPmziWUVCNdy2uDJFH|LYZQGTXRO:43l87;/6MI>\"@A?\\9[)_]5=.(S'~盺朼-";
    }

    public static CountDownLatch g() {
        if (!d.getAndSet(true)) {
            return com.mob.tools.b_.c.a(MobSDK.getContext()).a();
        }
        return new CountDownLatch(0);
    }

    public static boolean h() {
        String a2 = u.a();
        return (TextUtils.isEmpty(a2) || TextUtils.isEmpty(a2.trim()) || TextUtils.equals(a2, i())) ? false : true;
    }

    public static String i() {
        if (f271f == null) {
            String str = null;
            try {
                String absolutePath = MobSDK.getContext().getFilesDir().getAbsolutePath();
                if (!TextUtils.isEmpty(absolutePath)) {
                    String substring = absolutePath.substring(0, absolutePath.lastIndexOf(l.a("001n")));
                    if (!TextUtils.isEmpty(substring)) {
                        str = substring.substring(substring.lastIndexOf(l.a("001n")) + 1);
                    }
                }
                if (!TextUtils.isEmpty(str)) {
                    String CRC32 = Data.CRC32(str.getBytes("utf-8"));
                    if (!TextUtils.isEmpty(CRC32)) {
                        String byteToHex = Data.byteToHex(CRC32.getBytes());
                        if (!TextUtils.isEmpty(byteToHex)) {
                            f271f = "s" + byteToHex;
                        }
                    }
                }
            } catch (Throwable th) {
                MobLog.getInstance().d(th);
            }
        }
        return f271f;
    }

    private static void k() {
        try {
            ServerSocketChannel open = ServerSocketChannel.open();
            open.configureBlocking(false);
            try {
                open.socket().bind(new InetSocketAddress(37926));
                q.a = false;
                open.close();
            } catch (Throwable unused) {
                q.a = true;
            }
        } catch (Throwable unused2) {
        }
    }

    private static void l() {
        l.a().a(new k() { // from class: com.mob.commons.x.3
            @Override // com.mob.commons.k
            public void a(boolean z, boolean z2, long j) {
                if (z) {
                    MobLog.getInstance().d("fg.", new Object[0]);
                    boolean unused = x.a = true;
                } else {
                    MobLog.getInstance().d("bg.", new Object[0]);
                    boolean unused2 = x.a = false;
                }
            }
        });
    }

    public static int c() {
        MobLog.getInstance().d("get py grtd status mem: " + b.get(), new Object[0]);
        return b.get();
    }

    public static void a(final boolean z) {
        z.c.execute(new com.mob.tools.utils.i() { // from class: com.mob.commons.x.1
            @Override // com.mob.tools.utils.i
            public void a() {
                com.mob.tools.c_.a.b.set(Boolean.TRUE);
                com.mob.tools.b_.a();
                if (!TextUtils.isEmpty("M-")) {
                    Thread.currentThread().setName("M-" + l.a("0042inknjmjh"));
                }
                int b2 = ab.b() ? ab.a().b(ab.e, -1) : -1;
                if (x.b.get() == -1) {
                    x.b.set(b2);
                }
                if (x.b.get() == 1) {
                    x.b(true, z);
                } else {
                    x.b(false, z);
                }
                NLog mobLog = MobLog.getInstance();
                StringBuilder sb = new StringBuilder();
                sb.append(z ? l.a("002Sfl;h") : "");
                sb.append("init cfg over. py ");
                sb.append(x.b.get());
                mobLog.d(sb.toString(), new Object[0]);
                com.mob.tools.c_.a.b.set(Boolean.FALSE);
            }
        });
    }

    public static void a(final CountDownLatch countDownLatch) {
        if (c.compareAndSet(false, true)) {
            if (ab.a().q() == 0) {
                ab.a().a(System.currentTimeMillis());
            }
            C0244r.a(MobSDK.getContext());
            k();
            l();
            aa.a();
            q.a().b();
            new com.mob.tools.utils.j("PY-C") { // from class: com.mob.commons.x.2
                @Override // com.mob.tools.utils.j
                public void a() {
                    com.mob.tools.c_.a.b.set(Boolean.TRUE);
                    MobLog.getInstance().d("g lk st: " + Process.myPid(), new Object[0]);
                    boolean a2 = p.a(p.a(p.g), new o() { // from class: com.mob.commons.x.2.1
                        @Override // com.mob.commons.o
                        public boolean a(FileLocker fileLocker) {
                            MobLog.getInstance().d("g lk pd: " + Process.myPid() + ", proc st", new Object[0]);
                            long currentTimeMillis = System.currentTimeMillis();
                            ab.r();
                            b.a(countDownLatch);
                            MobLog.getInstance().d("g lk pd: " + Process.myPid() + ", proc ed, dur: " + (System.currentTimeMillis() - currentTimeMillis) + ", release: y", new Object[0]);
                            return false;
                        }
                    });
                    MobLog.getInstance().d("g lk res: " + a2 + Process.myPid(), new Object[0]);
                    com.mob.tools.c_.a.b.set(Boolean.FALSE);
                }
            }.start();
        }
    }

    public static boolean a() {
        return a;
    }

    public static boolean b() {
        return b.get() == 1;
    }

    public static void b(final boolean z) {
        b.set(z ? 1 : 0);
        MobLog.getInstance().d("submit py: " + z, new Object[0]);
        new com.mob.tools.utils.j(l.a("004,inknjmjg")) { // from class: com.mob.commons.x.4
            @Override // com.mob.tools.utils.j
            public void a() {
                int e2 = x.e();
                ab.a().a(ab.e, z ? 1 : 0);
                if (!z || e2 == 1) {
                    return;
                }
                CountDownLatch g = x.g();
                MobLog.getInstance().d(DH.SyncMtd.isInMainProcess() ? "main" : "sub", new Object[0]);
                x.a(g);
                DH.requester(MobSDK.getContext()).getDetailNetworkTypeForStatic().request(new DH.DHResponder() { // from class: com.mob.commons.x.4.1
                    @Override // com.mob.tools.utils.DH.DHResponder
                    public void onResponse(DH.DHResponse dHResponse) {
                        try {
                            x.b(z, dHResponse.getDetailNetworkTypeForStatic());
                        } catch (Throwable th) {
                            MobLog.getInstance().d(th);
                            try {
                                x.b(z, dHResponse.getDetailNetworkTypeForStatic());
                            } catch (Throwable th2) {
                                MobLog.getInstance().d(th2);
                            }
                        }
                    }
                });
            }
        }.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(boolean z, String str) {
        HashMap<String, Object> a2 = u.a(str);
        a2.put(l.a("009Jfkhkhfglfl.hhSinKl"), String.valueOf(z));
        String str2 = i.a().a("gclg") + l.a("036nl_flfkff;fe6geEnlCfmYi3fk8e8geYnf5fiOkj^fmflfkifKfk5fkfm3gn3hkOkfkOfihk");
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put(l.a("003$gjMh(ge"), u.a());
        hashMap.put(l.a("013Ugmhk(h?fljmggfe1hgkBfkLk?ge"), aa.f());
        String httpGet = new NetworkHelper().httpGet(str2, a2, hashMap);
        MobLog.getInstance().d("RS sp: " + httpGet, new Object[0]);
        HashMap fromJson = HashonHelper.fromJson(httpGet);
        if (fromJson != null) {
            if ("200".equals(String.valueOf(fromJson.get(l.a("004eMfmfe4h"))))) {
                return;
            }
            throw new Throwable("RS code is not 200: " + httpGet);
        }
        throw new Throwable("RS is illegal: " + httpGet);
    }
}

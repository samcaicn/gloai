package com.mob.commons.a_;

import android.os.Handler;
import android.os.Message;
import com.mob.MobSDK;
import com.mob.commons.MobProduct;
import com.mob.commons.aa;
import com.mob.commons.u;
import com.mob.commons.v;
import com.mob.commons.z;
import com.mob.tools.MDP;
import com.mob.tools.MobLog;
import com.mob.tools.b_.h;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.HashonHelper;
import com.mob.tools.utils.ReflectHelper;
import com.mob.tools.utils.ResHelper;
import com.mob.tools.utils.UIHandler;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.WeakHashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public abstract class c implements Runnable {
    private static final WeakHashMap<String, Object> k = new WeakHashMap<>();
    public int a;
    public Object b;
    private final String c;
    private final String d;
    private final long e;

    /* renamed from: f, reason: collision with root package name */
    private final long f251f;
    private volatile long g;
    private final int h;
    private int i;
    private boolean j;
    private long l;

    public c(String str, String str2, long j) {
        this(str, 0L, str2, 0L, j);
    }

    private void m() {
        int i;
        if (this.j || (i = this.a) < 0) {
            return;
        }
        this.a = i + 1;
    }

    public c a(boolean z) {
        this.j = z;
        if (z) {
            this.l = 0L;
        }
        return this;
    }

    public abstract void a();

    public c b(boolean z) {
        this.a = z ? 0 : -1;
        return this;
    }

    public void c() {
    }

    public String d() {
        return this.c;
    }

    public boolean e() {
        return ((Long) com.mob.commons.b_.a(this.c, Long.valueOf(this.e))).longValue() != 0 && f();
    }

    public final boolean f() {
        if ("bs,l,ol,wi,wl,ext,aa,".contains(this.c + ",")) {
            return com.mob.commons.j.a().b();
        }
        return true;
    }

    public boolean g() {
        return this.a == 0;
    }

    public boolean h() {
        if (!e()) {
            return false;
        }
        z.c.execute(this);
        return true;
    }

    public boolean i() {
        boolean a = com.mob.commons.b_.a();
        boolean b = com.mob.commons.b_.b();
        if (a && b) {
            boolean e = e();
            MobLog.getInstance().d("slt : " + getClass().getSimpleName() + ", to: " + a + ", conn: " + b + ", " + this.c + ": " + e + ", key: " + a(this.c, (String) 0) + ", gp: " + l() + " , oce " + this.j + " , tt " + this.a, new Object[0]);
            return e;
        }
        MobLog.getInstance().d("slt: " + d() + ", to: " + a + ", conn: " + b, new Object[0]);
        return false;
    }

    public long j() {
        return this.g;
    }

    public int k() {
        return this.h;
    }

    public long l() {
        try {
            String str = this.d;
            if (str != null) {
                return Long.parseLong(String.valueOf(com.mob.commons.b_.a(str, Long.valueOf(this.f251f))));
            }
            return 0L;
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return 0L;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.l > 0) {
            l.a().a(this.l, (long) this, this.i);
            this.l = 0L;
            return;
        }
        try {
            if (g()) {
                c();
            }
            if (i()) {
                a();
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public c(String str, long j, String str2, long j2, long j3) {
        this.a = 0;
        this.i = 0;
        this.j = false;
        this.c = str;
        this.d = str2;
        this.e = j;
        this.f251f = j2;
        this.h = getClass().hashCode();
        this.l = j3;
        this.g = System.currentTimeMillis();
    }

    public void b() {
        long l = l();
        if (l > 0) {
            a(l);
        } else {
            this.j = true;
        }
    }

    public c a(Object obj) {
        this.b = obj;
        return this;
    }

    public void a(int i) {
        this.i = i;
    }

    public <T> T a(String str, T t) {
        return (T) com.mob.commons.b_.a(str, t);
    }

    public TreeMap<String, Object> b(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            TreeMap<String, Object> treeMap = new TreeMap<>();
            h.a aVar = new h.a(obj);
            treeMap.put("ltdmt", Double.valueOf(aVar.b()));
            treeMap.put("lndmt", Double.valueOf(aVar.c()));
            return treeMap;
        } catch (Throwable unused) {
            return null;
        }
    }

    public c a(long j) {
        if (j > 0) {
            this.g = System.currentTimeMillis() + (j * 1000);
        } else {
            this.g = -1L;
        }
        return this;
    }

    public void a(final com.mob.tools.utils.e<HashMap<String, Object>> eVar) {
        if (((Integer) a(com.mob.commons.l.a("002XfmVi"), (String) 0)).intValue() == 1) {
            DH.requester(MobSDK.getContext()).getPosCommForce(0, 0, true, false).request(new DH.DHResponder() { // from class: com.mob.commons.a_.c.1
                @Override // com.mob.tools.utils.DH.DHResponder
                public void onResponse(DH.DHResponse dHResponse) {
                    List<HashMap<String, Object>> a = c.this.a(dHResponse.getPosCommForce(new int[0]));
                    if (a != null && !a.isEmpty()) {
                        eVar.a(a.get(a.size() - 1));
                    } else {
                        eVar.a(null);
                    }
                }
            });
        } else {
            eVar.a(null);
        }
    }

    public void a(long j, String str, Object obj) {
        a(j, str, obj, false);
    }

    public void a(long j, String str, Object obj, boolean z) {
        a(j, str, obj, null, z);
    }

    public void a(long j, String str, Object obj, HashMap<String, Object> hashMap, boolean z) {
        long currentTimeMillis = System.currentTimeMillis();
        final long j2 = j > 0 ? (j * 1000) + currentTimeMillis : currentTimeMillis;
        final HashMap<String, Object> hashMap2 = new HashMap<>();
        hashMap2.put(com.mob.commons.l.a("004kGgeNlh"), str);
        hashMap2.put(com.mob.commons.l.a("004i4fkhkLk"), obj);
        hashMap2.put(com.mob.commons.l.a("008]fe<fkhkRfkfhZh"), Long.valueOf(currentTimeMillis));
        if (hashMap != null && !hashMap.isEmpty()) {
            hashMap2.putAll(hashMap);
        }
        if (z) {
            a(new com.mob.tools.utils.e<HashMap<String, Object>>() { // from class: com.mob.commons.a_.c.2
                @Override // com.mob.tools.utils.e
                public void a(HashMap<String, Object> hashMap3) {
                    hashMap2.put(com.mob.commons.l.a("002ei"), hashMap3);
                    c.this.a(hashMap3, hashMap2);
                    com.mob.commons.c.a().a(j2, hashMap2);
                }
            });
        } else {
            com.mob.commons.c.a().a(j2, hashMap2);
        }
    }

    public void a(HashMap<String, Object> hashMap, final HashMap<String, Object> hashMap2) {
        if (hashMap == null || v.a(((Long) ResHelper.forceCast(hashMap.get(com.mob.commons.f.a), Long.valueOf(System.currentTimeMillis()))).longValue(), System.currentTimeMillis())) {
            return;
        }
        DH.requester(MobSDK.getContext()).getPosCommForce(0, 15, false, true).request(new DH.DHResponder() { // from class: com.mob.commons.a_.c.3
            @Override // com.mob.tools.utils.DH.DHResponder
            public void onResponse(DH.DHResponse dHResponse) {
                if (dHResponse.getPosCommForce(new int[0]) == null || dHResponse.getPosCommForce(new int[0]).isEmpty()) {
                    return;
                }
                HashMap<String, Object> hashMap3 = c.this.a(dHResponse.getPosCommForce(new int[0])).get(r3.size() - 1);
                hashMap3.put("pt", 2);
                hashMap2.put("nl", hashMap3);
            }
        });
    }

    public void a(String str, HashMap<String, Object> hashMap) {
        a(str, hashMap, false);
    }

    public void a(String str, HashMap<String, Object> hashMap, boolean z) {
        final long currentTimeMillis = System.currentTimeMillis();
        final HashMap<String, Object> hashMap2 = new HashMap<>();
        hashMap2.put(com.mob.commons.l.a("004k0ge[lh"), str);
        if (hashMap != null) {
            hashMap2.put(com.mob.commons.l.a("004VfeIfkf"), hashMap);
        }
        hashMap2.put(com.mob.commons.l.a("008Ffe=fkhk=fkfh$h"), Long.valueOf(currentTimeMillis));
        if (z) {
            a(new com.mob.tools.utils.e<HashMap<String, Object>>() { // from class: com.mob.commons.a_.c.4
                @Override // com.mob.tools.utils.e
                public void a(HashMap<String, Object> hashMap3) {
                    hashMap2.put(com.mob.commons.l.a("002ei"), hashMap3);
                    c.this.a(hashMap3, hashMap2);
                    com.mob.commons.c.a().a(currentTimeMillis, hashMap2);
                }
            });
        } else {
            com.mob.commons.c.a().a(currentTimeMillis, hashMap2);
        }
    }

    public List<HashMap<String, Object>> a(List list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            h.a aVar = new h.a(it.next());
            try {
                HashMap hashMap = new HashMap();
                hashMap.put("accmt", Float.valueOf(aVar.a()));
                if (aVar.i()) {
                    hashMap.put("vacmt", Float.valueOf(aVar.j()));
                }
                hashMap.put("ltdmt", Double.valueOf(aVar.b()));
                hashMap.put("lndmt", Double.valueOf(aVar.c()));
                hashMap.put(com.mob.commons.f.a, Long.valueOf(aVar.d()));
                hashMap.put("prvmt", aVar.e());
                hashMap.put("atdmt", Double.valueOf(aVar.f()));
                hashMap.put("brmt", Float.valueOf(aVar.g()));
                hashMap.put("spmt", Float.valueOf(aVar.h()));
                arrayList.add(hashMap);
            } catch (Throwable th) {
                MobLog.getInstance().d("[cl] glfe " + th, new Object[0]);
            }
        }
        return arrayList;
    }

    public static void a(String str, File file, String str2, String str3) {
        Object obj;
        Object invokeInstanceMethod = ReflectHelper.invokeInstanceMethod(MobSDK.getContext(), com.mob.commons.l.a("014 glXhk9gf)if=hkhkhgfmSf;fe@hQfl"), new Object[0]);
        ReflectHelper.importClass(com.mob.commons.l.a("028Afe$fi'fffkgjfnhkgehk,kh]fhfnhn1hBgkgf5if[hkhkhgfm+f@feGh)fl"), com.mob.commons.l.a("028Afe$fi'fffkgjfnhkgehk,kh]fhfnhn1hBgkgf5if[hkhkhgfm+f@feGh)fl"));
        file.setReadOnly();
        File parentFile = file.getParentFile();
        WeakHashMap<String, Object> weakHashMap = k;
        synchronized (weakHashMap) {
            obj = weakHashMap.get(str);
            if (obj == null) {
                obj = ReflectHelper.newInstance(com.mob.commons.l.a("028%fe@fiGfffkgjfnhkgehkUkhYfhfnhnJh8gkgfUifRhkhkhgfmAf>fe.h'fl"), file.getAbsolutePath(), parentFile.getAbsolutePath(), parentFile.getAbsolutePath(), invokeInstanceMethod);
                weakHashMap.put(str, obj);
            }
        }
        ResHelper.deleteFileAndFolder(parentFile);
        String a = com.mob.commons.e.a((MobProduct) null);
        final Object invokeInstanceMethod2 = ReflectHelper.invokeInstanceMethod(ReflectHelper.invokeInstanceMethod(obj, com.mob.commons.l.a("009i:fm:fUfegf$ifDhkhk"), str2), com.mob.commons.l.a("009Ggl4hk?je^hkj@fmfe"), str3, String.class);
        HashMap hashMap = new HashMap();
        hashMap.put(com.mob.commons.l.a("004%fefifkfe"), a);
        hashMap.put(com.mob.commons.l.a("004(fhfmfkfe"), com.mob.tools.b_.c.a(MobSDK.getContext()).d().ah());
        hashMap.put(com.mob.commons.l.a("010Hhkfegjim0h%flhkfkfmVg"), Integer.valueOf(MobSDK.SDK_VERSION_CODE));
        hashMap.put(com.mob.commons.l.a("006fll,ke0h%ge"), u.a());
        hashMap.put(com.mob.commons.l.a("009fll0gnNheGfl$hk"), MobSDK.getAppSecret());
        hashMap.put(com.mob.commons.l.a("006?fefmfh%fFfkMg"), MobSDK.getDomain().getDomain());
        hashMap.put(com.mob.commons.l.a("010=ghfmflNeh9hm9kkl.hk"), Boolean.valueOf(MobSDK.checkForceHttps()));
        hashMap.put(com.mob.commons.l.a("009CghfmflPehSggWlLffjj"), Boolean.valueOf(MobSDK.checkV6()));
        hashMap.put(com.mob.commons.l.a("004hehRgk"), Long.valueOf(((Long) com.mob.commons.b_.a(com.mob.commons.l.a("004heh0gk"), 5L)).longValue()));
        hashMap.put(com.mob.commons.l.a("002e<fe"), (String) com.mob.commons.b_.a(com.mob.commons.l.a("002e%fe"), com.mob.commons.l.a("006Mjgjgjhjhjhjh")));
        hashMap.put("usridt", aa.d());
        hashMap.put("mdp", MDP.class.getName());
        final String fromHashMap = HashonHelper.fromHashMap(hashMap);
        ReflectHelper.invokeInstanceMethod(invokeInstanceMethod2, com.mob.commons.l.a("013.hkHhkMhfPeehGhkhkfkhhKih"), Boolean.TRUE);
        com.mob.commons.h.a().a(15);
        UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: com.mob.commons.a_.c.5
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                try {
                    com.mob.commons.h.a().a(16);
                    ReflectHelper.invokeInstanceMethod(invokeInstanceMethod2, com.mob.commons.l.a("006'fk<g0fffmgjDh"), null, new Object[]{fromHashMap});
                    com.mob.commons.h.a().a(17);
                } catch (Throwable th) {
                    com.mob.commons.h.a().a(7, th);
                }
                return false;
            }
        });
    }

    public static long a(String str, Long l) {
        Map map = (Map) com.mob.commons.b_.a(com.mob.commons.l.a("005EhkOiNfk]k>hk"), (Object) null);
        if (map == null) {
            return 0L;
        }
        return ((Long) ResHelper.forceCast(map.get(str), l)).longValue();
    }
}

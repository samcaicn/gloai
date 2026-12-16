package com.mob.commons;

import android.text.TextUtils;
import com.mob.tools.MobLog;
import com.mob.tools.network.NetworkHelper;
import com.mob.tools.utils.HashonHelper;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class i {
    private static i e;
    private ArrayList<String> h;
    private volatile HashMap<String, Long> i;
    private ReentrantReadWriteLock j;
    private ReentrantReadWriteLock k;
    private static final CountDownLatch c = new CountDownLatch(1);
    private static final String d = C0244r.b("006^dcfggbgbfgdf");
    public static HashMap<String, String> a = new HashMap<>();
    private static final ArrayList<String> b = new ArrayList<>(Arrays.asList(C0244r.b("017ci8chgj i^egckdbdgehcbdgehck4b;cjce"), C0244r.b("017ciEchgj@i<geckdbdgehcbdgehck;b6cjce"), C0244r.b("017ciZchgj5i(gdckdbdgehcbdgehckWbNcjce"), C0244r.b("017ci5chgjTi?ieckdbdgehcbdgehck:bNcjce"), C0244r.b("017ciEchgj i!gkckdbdgehcbdgehckCb]cjce"), C0244r.b("018ci?chgjKiSegckcecjeeehcfci3fSckIb cjce"), C0244r.b("018ci=chgjVi$geckcecjeeehcfci;fOck0bGcjce"), C0244r.b("018ci?chgj!i9gdckcecjeeehcfci3f!ck9b)cjce"), C0244r.b("018ciSchgj9iSieckcecjeeehcfci fJck.b%cjce"), C0244r.b("018ciEchgj;iTgkckcecjeeehcfci.fAckOb?cjce")));
    private volatile CountDownLatch l = c;

    /* renamed from: f, reason: collision with root package name */
    private volatile HashMap<String, HashMap<String, ArrayList<String>>> f265f = ab.a().m();
    private volatile HashMap<String, String> g = ab.a().n();

    static {
        a.put("gcfg", C0244r.b("016ci;chgjHb(ckcbcfXhOch3f0ehckPbBcjce"));
        a.put("gclg", C0244r.b("016ciYchgjcbckcbcf=h;ch)fHehck)bGcjce"));
        a.put("el", C0244r.b("018ci2chgj8eOdh_bRckcbcfAhWchEf,ehckRb!cjce"));
        a.put("dg", C0244r.b("020+cb*eQccehgjcb8chcSckcbcf8h5ch?f-ehckPb;cjce"));
        a.put("dtc", "api-df.dutils.com");
        a.put("tcig", "m.mpl.dutils.com");
        a.put("gdg", "api-gd.dutils.com");
    }

    private i() {
        ArrayList<String> o = ab.a().o();
        this.h = o;
        if (o == null || o.isEmpty()) {
            this.h = b;
        }
        this.i = ab.a().p();
        this.j = new ReentrantReadWriteLock();
        this.k = new ReentrantReadWriteLock();
    }

    private static boolean c(String str) {
        if (TextUtils.isEmpty(str) || str.equals("127.0.0.1") || str.startsWith("10.") || str.startsWith("192.168")) {
            return false;
        }
        if (str.startsWith("172.")) {
            String[] split = str.split("\\.");
            if (split.length > 1) {
                try {
                    int parseInt = Integer.parseInt(split[1]);
                    return parseInt < 16 || parseInt > 31;
                } catch (Throwable th) {
                    MobLog.getInstance().d(th, "DM " + th.getMessage(), new Object[0]);
                }
            }
        }
        return true;
    }

    public void b() {
        if (this.l != c && this.l.getCount() != 0) {
            MobLog.getInstance().d("DM obt abort", new Object[0]);
            return;
        }
        MobLog.getInstance().d("DM obt start", new Object[0]);
        this.l = new CountDownLatch(1);
        z.c.execute(new Runnable() { // from class: com.mob.commons.i.1
            @Override // java.lang.Runnable
            public void run() {
                i iVar = i.this;
                iVar.a(iVar.l, 0);
            }
        });
    }

    public static i a() {
        if (e == null) {
            synchronized (i.class) {
                if (e == null) {
                    e = new i();
                }
            }
        }
        return e;
    }

    private boolean b(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                InetAddress[] allByName = InetAddress.getAllByName(str);
                if (allByName != null) {
                    for (InetAddress inetAddress : allByName) {
                        if (!c(inetAddress.getHostAddress())) {
                            MobLog.getInstance().d("DM ck ht: " + str + ", fai", new Object[0]);
                            return false;
                        }
                    }
                }
                MobLog.getInstance().d("DM ck ht: " + str + ", suc", new Object[0]);
                return true;
            } catch (Throwable th) {
                MobLog.getInstance().d(th, "DM " + th.getMessage(), new Object[0]);
            }
        }
        MobLog.getInstance().d("DM ck ht: " + str + ", fai_emp|exp", new Object[0]);
        return false;
    }

    public String a(String str) {
        return v.a(a().a(d, str, a.get(str), false));
    }

    public String a(String str, String str2, String str3, boolean z) {
        HashMap<String, ArrayList<String>> hashMap;
        ArrayList<String> arrayList;
        MobLog.getInstance().d("DM get: " + str + "-" + str2 + "-" + str3 + "-" + z, new Object[0]);
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            boolean z2 = this.l.getCount() == 0;
            try {
                if (this.j.readLock().tryLock(3000L, TimeUnit.MILLISECONDS) && this.f265f != null && this.f265f.containsKey(str) && (hashMap = this.f265f.get(str)) != null && hashMap.containsKey(str2) && (arrayList = hashMap.get(str2)) != null && !arrayList.isEmpty()) {
                    Iterator<String> it = arrayList.iterator();
                    while (it.hasNext()) {
                        String next = it.next();
                        if (z && a(str, str2)) {
                            if (a(str, str2, next)) {
                                MobLog.getInstance().d("DM rtn [cac|chk]: " + str + "-" + str2 + ": " + next, new Object[0]);
                                HashMap<String, String> hashMap2 = this.g;
                                StringBuilder sb = new StringBuilder();
                                sb.append(str);
                                sb.append("-");
                                sb.append(str2);
                                hashMap2.put(sb.toString(), next);
                                ab.a().d(this.g);
                                try {
                                    this.j.readLock().unlock();
                                } catch (Throwable th) {
                                    MobLog.getInstance().d(th, "DM " + th.getMessage(), new Object[0]);
                                }
                                return next;
                            }
                        } else {
                            if (this.g.containsKey(str + "-" + str2)) {
                                String str4 = this.g.get(str + "-" + str2);
                                MobLog.getInstance().d("DM rtn [cac|chk_abt]: " + str + "-" + str2 + ": " + str4, new Object[0]);
                                try {
                                    this.j.readLock().unlock();
                                } catch (Throwable th2) {
                                    MobLog.getInstance().d(th2, "DM " + th2.getMessage(), new Object[0]);
                                }
                                return str4;
                            }
                            if (!TextUtils.isEmpty(next)) {
                                MobLog.getInstance().d("DM rtn [cac]: " + str + "-" + str2 + ": " + next, new Object[0]);
                                try {
                                    this.j.readLock().unlock();
                                } catch (Throwable th3) {
                                    MobLog.getInstance().d(th3, "DM " + th3.getMessage(), new Object[0]);
                                }
                                return next;
                            }
                        }
                    }
                }
                try {
                    this.j.readLock().unlock();
                } catch (Throwable th4) {
                    MobLog.getInstance().d(th4, "DM " + th4.getMessage(), new Object[0]);
                }
            } catch (Throwable th5) {
                try {
                    MobLog.getInstance().d(th5, "DM " + th5.getMessage(), new Object[0]);
                    try {
                        this.j.readLock().unlock();
                    } catch (Throwable th6) {
                        MobLog.getInstance().d(th6, "DM " + th6.getMessage(), new Object[0]);
                    }
                } catch (Throwable th7) {
                    try {
                        this.j.readLock().unlock();
                    } catch (Throwable th8) {
                        MobLog.getInstance().d(th8, "DM " + th8.getMessage(), new Object[0]);
                    }
                    throw th7;
                }
            }
            try {
                this.g.remove(str + "-" + str2);
                ab.a().d(this.g);
                if (z && a(str, str2)) {
                    if (a(str, str2, str3)) {
                        MobLog.getInstance().d("DM rtn [def|chk_true]: " + str + "-" + str2 + ": " + str3, new Object[0]);
                        HashMap<String, String> hashMap3 = this.g;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(str);
                        sb2.append("-");
                        sb2.append(str2);
                        hashMap3.put(sb2.toString(), str3);
                        ab.a().d(this.g);
                        return str3;
                    }
                    if (!z2) {
                        if (this.l.await(5000L, TimeUnit.MILLISECONDS)) {
                            MobLog.getInstance().d("DM awt next", new Object[0]);
                            return a(str, str2, str3, z);
                        }
                        MobLog.getInstance().d("DM rtn [def|awt_to]" + str + "-" + str2 + ": " + str3, new Object[0]);
                        return str3;
                    }
                    MobLog.getInstance().d("DM rtn [def|chk_false]" + str + "-" + str2 + ": " + str3, new Object[0]);
                    return str3;
                }
                if (this.g.containsKey(str + "-" + str2)) {
                    String str5 = this.g.get(str + "-" + str2);
                    MobLog.getInstance().d("DM rtn [def|chk_abt]: " + str + "-" + str2 + ": " + str5, new Object[0]);
                    return str5;
                }
                MobLog.getInstance().d("DM rtn [def]" + str + "-" + str2 + ": " + str3, new Object[0]);
                return str3;
            } catch (Throwable th9) {
                MobLog.getInstance().d(th9, "DM " + th9.getMessage(), new Object[0]);
                MobLog.getInstance().d("DM rtn [def|exp]" + str + "-" + str2 + ": " + str3, new Object[0]);
                return str3;
            }
        }
        MobLog.getInstance().d("DM Params 'sName' or 'aName' is null", new Object[0]);
        return str3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(CountDownLatch countDownLatch, int i) {
        try {
            ArrayList<String> arrayList = this.h;
            if (arrayList != null && i < arrayList.size()) {
                String a2 = v.a(this.h.get(i) + "/dm");
                HashMap<String, Object> hashMap = new HashMap<>();
                hashMap.put(C0244r.b("006ciiOdgDeAdb"), u.a());
                NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
                networkTimeOut.connectionTimeout = 3000;
                networkTimeOut.readTimout = 5000;
                String httpGetNew = new NetworkHelper().httpGetNew(a2, hashMap, null, networkTimeOut);
                MobLog.getInstance().d("DM resp: " + httpGetNew, new Object[0]);
                HashMap fromJson = HashonHelper.fromJson(httpGetNew);
                if (fromJson != null && !fromJson.isEmpty()) {
                    Object obj = fromJson.get(C0244r.b("004bGcjcbJe"));
                    if (obj != null) {
                        if (((Integer) obj).intValue() == 200) {
                            HashMap hashMap2 = (HashMap) fromJson.get(C0244r.b("004Qcb chc"));
                            if (hashMap2 != null && !hashMap2.isEmpty()) {
                                try {
                                    HashMap hashMap3 = (HashMap) hashMap2.get(C0244r.b("004=cb?chc"));
                                    if (hashMap3 != null && !hashMap3.isEmpty()) {
                                        HashMap hashMap4 = new HashMap();
                                        for (Map.Entry entry : hashMap3.entrySet()) {
                                            String str = (String) entry.getKey();
                                            HashMap hashMap5 = (HashMap) entry.getValue();
                                            HashMap hashMap6 = new HashMap();
                                            if (hashMap5 != null && !hashMap5.isEmpty()) {
                                                for (Map.Entry entry2 : hashMap5.entrySet()) {
                                                    String str2 = (String) entry2.getKey();
                                                    ArrayList arrayList2 = (ArrayList) entry2.getValue();
                                                    ArrayList arrayList3 = new ArrayList();
                                                    if (arrayList2 != null && !arrayList2.isEmpty()) {
                                                        Iterator it = arrayList2.iterator();
                                                        while (it.hasNext()) {
                                                            String str3 = (String) it.next();
                                                            if (b(str3)) {
                                                                arrayList3.add(str3);
                                                            }
                                                        }
                                                    }
                                                    if (!arrayList3.isEmpty()) {
                                                        hashMap6.put(str2, arrayList3);
                                                    }
                                                }
                                            }
                                            if (!hashMap6.isEmpty()) {
                                                hashMap4.put(str, hashMap6);
                                            }
                                        }
                                        if (!hashMap4.isEmpty()) {
                                            try {
                                                MobLog.getInstance().d("DM busi w 2 cac: " + hashMap4, new Object[0]);
                                                if (this.j.writeLock().tryLock(3000L, TimeUnit.MILLISECONDS)) {
                                                    this.f265f.clear();
                                                    this.f265f.putAll(hashMap4);
                                                    ab.a().c(this.f265f);
                                                }
                                                try {
                                                    this.j.writeLock().unlock();
                                                } catch (Throwable th) {
                                                    MobLog.getInstance().d(th, "DM " + th.getMessage(), new Object[0]);
                                                }
                                            } catch (Throwable th2) {
                                                try {
                                                    MobLog.getInstance().d(th2, "DM " + th2.getMessage(), new Object[0]);
                                                    try {
                                                        this.j.writeLock().unlock();
                                                    } catch (Throwable th3) {
                                                        MobLog.getInstance().d(th3, "DM " + th3.getMessage(), new Object[0]);
                                                    }
                                                } finally {
                                                }
                                            }
                                        } else {
                                            MobLog.getInstance().d("DM busi no avai dm", new Object[0]);
                                        }
                                    }
                                } finally {
                                    try {
                                    } finally {
                                    }
                                }
                                try {
                                    ArrayList arrayList4 = (ArrayList) hashMap2.get("p");
                                    if (arrayList4 != null && !arrayList4.isEmpty()) {
                                        ArrayList arrayList5 = new ArrayList();
                                        Iterator it2 = arrayList4.iterator();
                                        while (it2.hasNext()) {
                                            String str4 = (String) it2.next();
                                            if (b(str4)) {
                                                arrayList5.add(str4);
                                            }
                                        }
                                        if (!arrayList5.isEmpty()) {
                                            MobLog.getInstance().d("DM prx w 2 cac: " + arrayList5, new Object[0]);
                                            this.h.clear();
                                            this.h.addAll(arrayList5);
                                            ab.a().a(this.h);
                                        } else {
                                            MobLog.getInstance().d("DM prx no avai dm", new Object[0]);
                                        }
                                    }
                                } catch (Throwable th4) {
                                    MobLog.getInstance().d(th4, "DM " + th4.getMessage(), new Object[0]);
                                }
                            }
                        } else {
                            a(countDownLatch, i + 1);
                        }
                    } else {
                        a(countDownLatch, i + 1);
                    }
                } else {
                    a(countDownLatch, i + 1);
                }
            } else {
                MobLog.getInstance().w("DM No pdm");
            }
        } catch (Throwable th5) {
            try {
                MobLog.getInstance().d(th5, "DM " + th5.getMessage(), new Object[0]);
                a(countDownLatch, i + 1);
                if (countDownLatch.getCount() <= 0) {
                }
            } finally {
                if (countDownLatch.getCount() > 0) {
                }
            }
        }
    }

    private boolean a(String str, String str2) {
        Long l;
        boolean z = true;
        try {
            if (this.k.readLock().tryLock(3000L, TimeUnit.MILLISECONDS)) {
                String str3 = str + "_" + str2;
                if (this.i != null && this.i.containsKey(str3) && (l = this.i.get(str3)) != null) {
                    if (System.currentTimeMillis() - l.longValue() < 1800000) {
                        z = false;
                    }
                }
            }
            try {
                this.k.readLock().unlock();
            } catch (Throwable th) {
                MobLog.getInstance().d(th, "DM " + th.getMessage(), new Object[0]);
            }
        } catch (Throwable th2) {
            try {
                MobLog.getInstance().d(th2, "DM " + th2.getMessage(), new Object[0]);
                try {
                    this.k.readLock().unlock();
                } catch (Throwable th3) {
                    MobLog.getInstance().d(th3, "DM " + th3.getMessage(), new Object[0]);
                }
            } catch (Throwable th4) {
                try {
                    this.k.readLock().unlock();
                } catch (Throwable th5) {
                    MobLog.getInstance().d(th5, "DM " + th5.getMessage(), new Object[0]);
                }
                throw th4;
            }
        }
        MobLog.getInstance().d("DM ck dur: " + str + "-" + str2 + ", pass: " + z, new Object[0]);
        return z;
    }

    private boolean a(String str, String str2, String str3) {
        boolean b2 = b(str3);
        if (b2) {
            try {
                if (this.k.writeLock().tryLock(3000L, TimeUnit.MILLISECONDS)) {
                    this.i.put(str + "_" + str2, Long.valueOf(System.currentTimeMillis()));
                    ab.a().e(this.i);
                }
                try {
                    this.k.writeLock().unlock();
                } catch (Throwable th) {
                    MobLog.getInstance().d(th, "DM " + th.getMessage(), new Object[0]);
                }
            } catch (Throwable th2) {
                try {
                    MobLog.getInstance().d(th2, "DM " + th2.getMessage(), new Object[0]);
                    try {
                        this.k.writeLock().unlock();
                    } catch (Throwable th3) {
                        MobLog.getInstance().d(th3, "DM " + th3.getMessage(), new Object[0]);
                    }
                } catch (Throwable th4) {
                    try {
                        this.k.writeLock().unlock();
                    } catch (Throwable th5) {
                        MobLog.getInstance().d(th5, "DM " + th5.getMessage(), new Object[0]);
                    }
                    throw th4;
                }
            }
        }
        return b2;
    }
}

package android.ss.com.vboost.d;

import android.content.Context;
import android.ss.com.vboost.CapabilityType;
import android.ss.com.vboost.VboostListener;
import android.ss.com.vboost.e.a;
import android.util.SparseBooleanArray;
import com.ss.android.ugc.bytex.pthread.base.proxy.PThreadScheduledThreadPoolExecutor;
import com.ss.android.ugc.bytex.thread_rename.base.DefaultThreadFactory;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONObject;

/* compiled from: RequestManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    private static final String f133a = "f";
    private static boolean j = false;
    private static volatile boolean k = true;

    /* renamed from: b, reason: collision with root package name */
    private Map<CapabilityType, TreeSet<d>> f134b;

    /* renamed from: c, reason: collision with root package name */
    private final transient ReentrantLock f135c;
    private final Condition d;
    private Map<CapabilityType, d> e;
    private ScheduledExecutorService f;
    private ConcurrentHashMap<d, android.ss.com.vboost.d> g;
    private ConcurrentHashMap<android.ss.com.vboost.d, d> h;
    private SparseBooleanArray i;
    private WeakReference<VboostListener.a> l;
    private a.InterfaceC0001a m;

    public static void a(boolean z) {
        k = z;
    }

    public void a(HashSet<Integer> hashSet) {
        Iterator<Integer> it = hashSet.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(it.next(), Integer.class, "com.byted.broadcast.lite");
            synchronized (this.i) {
                this.i.append(num.intValue(), true);
            }
        }
    }

    public static f a() {
        return a.f139a;
    }

    /* compiled from: RequestManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    private static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final f f139a = new f();
    }

    private f() {
        this.f134b = new HashMap();
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f135c = reentrantLock;
        this.d = reentrantLock.newCondition();
        this.e = new HashMap();
        this.f = null;
        this.g = new ConcurrentHashMap<>();
        this.h = new ConcurrentHashMap<>();
        this.i = new SparseBooleanArray();
        this.m = new a.InterfaceC0001a() { // from class: android.ss.com.vboost.d.f.1
            @Override // android.ss.com.vboost.e.a.InterfaceC0001a
            public void a(String str, JSONObject jSONObject, String str2, String str3, String str4) {
                if (f.this.l == null || f.this.l.get() == null) {
                    return;
                }
                ((VboostListener.a) ZeusTransformUtils.preCheckCast(f.this.l.get(), VboostListener.a.class, "com.byted.broadcast.lite")).a(str, jSONObject, str2, str3, str4);
            }
        };
        this.f = new PThreadScheduledThreadPoolExecutor(2, new DefaultThreadFactory("equestManager"));
    }

    public void a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (!k || j) {
            return;
        }
        android.ss.com.vboost.e.c.b(f133a, "register context.");
        android.ss.com.vboost.c.c.a(context2);
        j = true;
    }

    public boolean a(CapabilityType capabilityType) {
        if (!j) {
            android.ss.com.vboost.e.c.a(f133a, "registerApplication must be called before!!!");
            return false;
        }
        return android.ss.com.vboost.c.c.a().a(capabilityType);
    }

    private d b(android.ss.com.vboost.d dVar) {
        if (dVar.f118a < CapabilityType.TYPE_MIN.b() || dVar.f118a > CapabilityType.TYPE_MAX.b()) {
            android.ss.com.vboost.e.c.d(f133a, "capability out of range, must give a boost type for a request!!! request:" + dVar.f118a);
            return null;
        }
        if (!a(CapabilityType.a(dVar.f118a))) {
            android.ss.com.vboost.e.c.c(f133a, "not support this capability!");
            return null;
        }
        d dVar2 = (d) ZeusTransformUtils.preCheckCast(this.h.remove(dVar), d.class, "com.byted.broadcast.lite");
        if (dVar2 == null) {
            dVar2 = new d(CapabilityType.a(dVar.f118a));
            dVar2.m = dVar;
        }
        dVar2.k = c.ASYNC;
        switch (AnonymousClass2.f137a[CapabilityType.a(dVar.f118a).ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                if (dVar.f119b > android.ss.com.vboost.f.LEVEL_9.ordinal() || dVar.f119b < android.ss.com.vboost.f.LEVEL_0.ordinal()) {
                    android.ss.com.vboost.e.c.c(f133a, "your request level is out of range:[" + android.ss.com.vboost.f.LEVEL_0.ordinal() + "," + android.ss.com.vboost.f.LEVEL_9.ordinal() + "]");
                    if (dVar.f119b > android.ss.com.vboost.f.LEVEL_9.ordinal()) {
                        dVar2.f128b = android.ss.com.vboost.f.LEVEL_9;
                    }
                    if (dVar.f119b < android.ss.com.vboost.f.LEVEL_0.ordinal()) {
                        dVar2.f128b = android.ss.com.vboost.f.LEVEL_0;
                    }
                } else {
                    dVar2.f128b = android.ss.com.vboost.f.a(dVar.f119b);
                }
                if (dVar.f120c < 50) {
                    android.ss.com.vboost.e.c.c(f133a, "timeout must more than 50");
                    dVar2.f129c = 50L;
                    break;
                } else {
                    dVar2.f129c = dVar.f120c;
                    break;
                }
            case 9:
                if (dVar.d <= 1) {
                    android.ss.com.vboost.e.c.c(f133a, "your request tid is error");
                    return null;
                }
                dVar2.d = dVar.d;
                dVar2.i = dVar.h;
                dVar2.j = true;
                if (dVar.f > android.ss.com.vboost.c.SUPER.a() || dVar.f < android.ss.com.vboost.c.SILVER.a()) {
                    android.ss.com.vboost.e.c.c(f133a, "your request cluster is out of range:[" + android.ss.com.vboost.c.SILVER.a() + "," + android.ss.com.vboost.c.SUPER.a() + "]");
                    if (dVar.f > android.ss.com.vboost.c.SUPER.a()) {
                        dVar2.f = android.ss.com.vboost.c.SUPER;
                    }
                    if (dVar.f < android.ss.com.vboost.c.SILVER.a()) {
                        dVar2.f = android.ss.com.vboost.c.SILVER;
                    }
                } else {
                    dVar2.f = android.ss.com.vboost.c.a(dVar.f);
                }
                dVar2.k = c.DIRECT;
                break;
                break;
            case 10:
                if (dVar.i != null) {
                    dVar2.h = new android.ss.com.vboost.i();
                    dVar2.h.f166a = dVar.i.getInt("scene_type");
                    dVar2.h.f167b = dVar.i.getFloat("intensity");
                    dVar2.h.f168c = dVar.i.getFloat("sharpness");
                    dVar2.h.d = dVar.i.getFloat("duration");
                    dVar2.h.e = dVar.i.getString("jsonFilePath");
                    break;
                } else {
                    return null;
                }
            case 11:
                if (dVar.d <= 1) {
                    android.ss.com.vboost.e.c.c(f133a, "your request tid is error");
                    return null;
                }
                if (dVar.e > android.ss.com.vboost.f.LEVEL_9.ordinal() || dVar.e < android.ss.com.vboost.f.LEVEL_0.ordinal()) {
                    android.ss.com.vboost.e.c.c(f133a, "your request level is out of range:[" + android.ss.com.vboost.f.LEVEL_0.ordinal() + "," + android.ss.com.vboost.f.LEVEL_9.ordinal() + "]");
                    if (dVar.f119b > android.ss.com.vboost.f.LEVEL_9.ordinal()) {
                        dVar2.f128b = android.ss.com.vboost.f.LEVEL_9;
                    }
                    if (dVar.f119b < android.ss.com.vboost.f.LEVEL_0.ordinal()) {
                        dVar2.f128b = android.ss.com.vboost.f.LEVEL_0;
                    }
                }
                dVar2.d = dVar.d;
                dVar2.e = dVar.e;
                dVar2.f128b = android.ss.com.vboost.f.a(dVar.e);
                dVar2.i = dVar.h;
                dVar2.j = true;
                dVar2.k = c.DIRECT;
                break;
            case 14:
                synchronized (this.i) {
                    if (this.i.get(dVar.g.a()) && android.ss.com.vboost.e.a(dVar.g.a())) {
                        String str = f133a;
                        android.ss.com.vboost.e.c.a(str, "request preset_scene " + dVar.g.b());
                        dVar2.g = dVar.g;
                        dVar2.k = c.ASYNC;
                        if (!dVar.h) {
                            if (dVar.f120c > 0) {
                                dVar2.i = false;
                                dVar2.f129c = dVar.f120c;
                                dVar2.j = false;
                                dVar2.a(g.USE_OURS);
                                break;
                            } else {
                                dVar2.i = false;
                                dVar2.j = true;
                                dVar2.f129c = 30000L;
                                dVar2.a(g.USE_OURS);
                                break;
                            }
                        } else {
                            android.ss.com.vboost.e.c.a(str, "restore scene " + dVar2.g.b());
                            dVar2.i = true;
                            dVar2.j = false;
                            dVar2.k = c.DIRECT;
                            dVar2.a(g.ONE_TIME);
                            h c2 = dVar2.c();
                            if (c2 != null) {
                                c2.a().cancel(true);
                                break;
                            }
                        }
                    }
                    android.ss.com.vboost.e.c.c(f133a, "scene " + dVar.g.b() + " is forbidden or invalid!!!");
                    return null;
                }
            case 15:
                dVar2.k = c.DIRECT;
                break;
        }
        if (dVar.i != null) {
            dVar2.l = new e();
            dVar2.l.f132a = dVar.i;
        }
        return dVar2;
    }

    public Object a(android.ss.com.vboost.d dVar) {
        Object obj = null;
        if (!k) {
            android.ss.com.vboost.e.c.a(f133a, "vboost not enable!");
            return null;
        }
        if (!j) {
            android.ss.com.vboost.e.c.a(f133a, "registerApplication must be called before!!!");
            return null;
        }
        d b2 = b(dVar);
        if (b2 != null) {
            obj = c(b2);
            this.g.put(b2, dVar);
            if (b2.j) {
                this.h.put(dVar, b2);
            }
        }
        return obj;
    }

    private void b(d dVar) {
        android.ss.com.vboost.e.c.a(f133a, "set timeout task");
        h hVar = new h(dVar);
        hVar.a(this.f.schedule(hVar, dVar.a(), TimeUnit.MILLISECONDS));
        dVar.a(hVar);
    }

    private Object c(d dVar) {
        Object obj;
        String str = f133a;
        android.ss.com.vboost.e.c.a(str, "commit request lock");
        this.f135c.lock();
        try {
            if (dVar.k == c.ASYNC) {
                TreeSet<d> treeSet = (TreeSet) ZeusTransformUtils.preCheckCast(this.f134b.get(dVar.f127a), TreeSet.class, "com.byted.broadcast.lite");
                if (treeSet == null) {
                    treeSet = new TreeSet<>();
                    this.f134b.put(dVar.f127a, treeSet);
                }
                boolean add = treeSet.add(dVar);
                android.ss.com.vboost.e.c.a(str, treeSet.toString());
                obj = dVar;
                if (add) {
                    boolean e = e(dVar);
                    obj = dVar;
                    if (e) {
                        b(dVar.f127a);
                        obj = dVar;
                    }
                }
            } else {
                this.e.put(dVar.f127a, dVar);
                obj = android.ss.com.vboost.d.a.a(dVar);
            }
            return obj;
        } finally {
            this.f135c.unlock();
        }
    }

    private void b(CapabilityType capabilityType) {
        String str = f133a;
        android.ss.com.vboost.e.c.a(str, "do request");
        TreeSet treeSet = (TreeSet) ZeusTransformUtils.preCheckCast(this.f134b.get(capabilityType), TreeSet.class, "com.byted.broadcast.lite");
        StringBuilder sb = new StringBuilder();
        sb.append("doRequest:");
        sb.append(treeSet == null ? "null" : treeSet.toString());
        android.ss.com.vboost.e.c.a(str, sb.toString());
        if (treeSet == null || treeSet.isEmpty()) {
            return;
        }
        d dVar = (d) ZeusTransformUtils.preCheckCast(treeSet.pollFirst(), d.class, "com.byted.broadcast.lite");
        dVar.a(System.currentTimeMillis());
        if (d(dVar)) {
            b(dVar);
            dVar.f129c = dVar.a();
        }
        if (e(dVar)) {
            if (dVar.d() == g.USE_OURS && dVar.a() <= 50) {
                b(dVar.f127a);
                return;
            }
            android.ss.com.vboost.e.c.a(str, "Async notify provider");
            this.f.submit(new b(dVar));
            this.e.put(dVar.f127a, dVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(d dVar, boolean z) {
        android.ss.com.vboost.e.c.a(f133a, "completeTimeoutRequest to schedule next request.");
        this.f135c.lock();
        if (z) {
            try {
                this.h.remove(dVar.m);
            } finally {
                this.f135c.unlock();
            }
        }
        if (dVar.c() == null || z) {
            this.g.remove(dVar);
            this.e.remove(dVar.f127a);
            TreeSet treeSet = (TreeSet) ZeusTransformUtils.preCheckCast(this.f134b.get(dVar.f127a), TreeSet.class, "com.byted.broadcast.lite");
            if (treeSet != null && !treeSet.isEmpty()) {
                b(dVar.f127a);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(d dVar) {
        android.ss.com.vboost.e.c.a(f133a, "completeDirectRequest to schedule next request.");
        this.f135c.lock();
        try {
            this.g.remove(dVar);
            this.e.remove(dVar.f127a);
        } finally {
            this.f135c.unlock();
        }
    }

    private boolean d(d dVar) {
        boolean z = dVar.d() == g.USE_OURS && dVar.a() > 50;
        android.ss.com.vboost.e.c.a(f133a, "Should set timeout task:" + z);
        return z;
    }

    private boolean e(d dVar) {
        d dVar2 = (d) ZeusTransformUtils.preCheckCast(this.e.get(dVar.f127a), d.class, "com.byted.broadcast.lite");
        boolean z = true;
        if (this.e != null && dVar2 != null) {
            if ((r1 = AnonymousClass2.f138b[dVar.b().ordinal()]) != 1) {
                z = false;
                if ((dVar.d() != g.USE_OURS || dVar.d() == g.USE_PROVIDERS) && dVar.a() <= 50) {
                    return false;
                }
                android.ss.com.vboost.e.c.a(f133a, "Should notify provider:" + z);
            } else {
                z = false;
                if (dVar.d() != g.USE_OURS) {
                }
                return false;
            }
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RequestManager.java */
    /* renamed from: android.ss.com.vboost.d.f$2, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static /* synthetic */ class AnonymousClass2 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f137a;

        /* renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f138b;

        static {
            int[] iArr = new int[i.values().length];
            f138b = iArr;
            try {
                iArr[i.LAGER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f138b[i.SMALL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f138b[i.FIFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f138b[i.LIFO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[CapabilityType.values().length];
            f137a = iArr2;
            try {
                iArr2[CapabilityType.CPU_FREQ_MAX.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f137a[CapabilityType.GPU_FREQ_MAX.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f137a[CapabilityType.BUS_FREQ_MAX.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f137a[CapabilityType.CPU_FREQ_MIN.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f137a[CapabilityType.GPU_FREQ_MIN.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f137a[CapabilityType.BUS_FREQ_MIN.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f137a[CapabilityType.UFS_FREQ_MAX.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f137a[CapabilityType.UFS_FREQ_MIN.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f137a[CapabilityType.CPU_AFFINITY.ordinal()] = 9;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f137a[CapabilityType.VIBRATE_ENHANCE.ordinal()] = 10;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f137a[CapabilityType.TASK_PRIORITY.ordinal()] = 11;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f137a[CapabilityType.CPU_CORE_MAX.ordinal()] = 12;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f137a[CapabilityType.CPU_CORE_MIN.ordinal()] = 13;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f137a[CapabilityType.PRESET_SCENE.ordinal()] = 14;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f137a[CapabilityType.THUMB_FETCH.ordinal()] = 15;
            } catch (NoSuchFieldError unused19) {
            }
        }
    }
}

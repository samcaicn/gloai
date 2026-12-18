package ca.da.ca.da;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import ca.da.ca.da.g;
import ca.da.ca.fa.h;
import ca.da.ca.ia.j;
import ca.da.ca.ja.i;
import ca.da.ca.ja.k;
import ca.da.ca.ja.l;
import ca.da.ca.ja.n;
import ca.da.ca.ja.r;
import ca.da.ca.ja.s;
import ca.da.ca.ja.t;
import ca.da.da.m;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Engine.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class c implements Handler.Callback, Comparator<ca.da.ca.ia.b> {
    public static HandlerThread w;

    /* renamed from: a, reason: collision with root package name */
    public boolean f320a;

    /* renamed from: b, reason: collision with root package name */
    public Application f321b;

    /* renamed from: c, reason: collision with root package name */
    public ca.da.ca.fa.g f322c;
    public final ArrayList<ca.da.ca.ia.b> d;
    public volatile ca.da.ca.ia.d e;
    public h f;
    public volatile Handler g;
    public e h;
    public f i;
    public g j;
    public com.apm.applog.e k;
    public Handler l;
    public long m;
    public volatile boolean n;
    public ca.da.ca.da.a o;
    public volatile d p;
    public CopyOnWriteArrayList<ca.da.ca.da.a> q;
    public volatile boolean r;
    public volatile long s;
    public final List<a> t;
    public volatile ca.da.ca.ea.a u;
    public boolean v;

    /* compiled from: Engine.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public abstract class a<T> {

        /* renamed from: a, reason: collision with root package name */
        public T f323a;

        public a(c cVar, T t) {
            this.f323a = t;
        }
    }

    /* compiled from: Engine.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public class b extends a<String> {
        public b(String str) {
            super(c.this, str);
        }
    }

    public c(Application application, ca.da.ca.fa.g gVar, h hVar) {
        Application application2 = (Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, "com.byted.broadcast.lite");
        this.d = new ArrayList<>(32);
        this.q = new CopyOnWriteArrayList<>();
        this.t = new ArrayList();
        this.v = true;
        this.f321b = application2;
        this.f322c = gVar;
        this.f = hVar;
        this.j = new g(this);
        if (w == null) {
            synchronized (c.class) {
                if (w == null) {
                    HandlerThread handlerThread = new HandlerThread("bd_tracker_w");
                    handlerThread.start();
                    w = handlerThread;
                }
            }
        }
        Handler handler = new Handler(w.getLooper(), this);
        this.l = handler;
        h hVar2 = this.f;
        ((ca.da.ca.ja.f) ZeusTransformUtils.preCheckCast(hVar2.g, ca.da.ca.ja.f.class, "com.byted.broadcast.lite")).f379b.a(handler);
        ((m) ZeusTransformUtils.preCheckCast(ca.da.da.f.f408b.b(hVar2.f339b), m.class, "com.byted.broadcast.lite")).a();
        if (this.f322c.f336b.t()) {
            h hVar3 = this.f;
            String u = this.f322c.f336b.u();
            k kVar = hVar3.g;
            if (ZeusTransformUtils.instanceOf(kVar, ca.da.ca.ja.f.class)) {
                ((ca.da.ca.ja.f) ZeusTransformUtils.preCheckCast(kVar, ca.da.ca.ja.f.class, "com.byted.broadcast.lite")).a(hVar3.f339b, u);
            }
            hVar3.f340c.e.edit().remove("device_token").commit();
        }
        if (this.f322c.f336b.N() != null && !this.f322c.k()) {
            this.f322c.f336b.N();
        }
        this.l.sendEmptyMessage(10);
        if (this.f322c.f336b.c()) {
            this.n = true;
            this.l.sendEmptyMessage(1);
        }
    }

    public static boolean e() {
        return false;
    }

    public void a(boolean z, Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l lVar = i.f384a;
        if (lVar != null) {
            lVar.a(z, context2);
        } else {
            r.a("can't find ET, should compile with ET", (Throwable) null);
        }
    }

    public ca.da.ca.ia.d b() {
        if (this.e == null) {
            synchronized (this) {
                ca.da.ca.ia.d dVar = this.e;
                if (dVar == null) {
                    dVar = new ca.da.ca.ia.d(this, this.f322c.f336b.I());
                }
                this.e = dVar;
            }
        }
        return this.e;
    }

    public com.apm.applog.e c() {
        if (this.k == null) {
            com.apm.applog.e p = this.f322c.f336b.p();
            this.k = p;
            if (p == null) {
                this.k = s.f397a;
            }
        }
        return this.k;
    }

    @Override // java.util.Comparator
    public int compare(ca.da.ca.ia.b bVar, ca.da.ca.ia.b bVar2) {
        long j = ((ca.da.ca.ia.b) ZeusTransformUtils.preCheckCast(bVar, ca.da.ca.ia.b.class, "com.byted.broadcast.lite")).f359b - ((ca.da.ca.ia.b) ZeusTransformUtils.preCheckCast(bVar2, ca.da.ca.ia.b.class, "com.byted.broadcast.lite")).f359b;
        if (j < 0) {
            return -1;
        }
        return j > 0 ? 1 : 0;
    }

    public void d() {
    }

    public void d(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0) {
        }
    }

    public void e(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0) {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [android.os.Handler$Callback, ca.da.ca.da.c] */
    /* JADX WARN: Type inference failed for: r6v0, types: [ca.da.ca.da.g$a] */
    /* JADX WARN: Type inference failed for: r6v1, types: [ca.da.ca.ea.a] */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v2 */
    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        Map<String, ?> map;
        ca.da.ca.ea.a aVar;
        Set set;
        Set set2;
        boolean z = false;
        var r6 = 0;
        String[] strArr = null;
        r6 = 0;
        r6 = 0;
        switch (message.what) {
            case 1:
                ca.da.ca.fa.g gVar = this.f322c;
                gVar.a(gVar.e.getBoolean("bav_log_collect", false));
                if (this.f.j()) {
                    if (this.f322c.k()) {
                        HandlerThread handlerThread = new HandlerThread("bd_tracker_n");
                        handlerThread.start();
                        this.g = new Handler(handlerThread.getLooper(), this);
                        this.g.sendEmptyMessage(2);
                        if (this.d.size() > 0) {
                            this.l.removeMessages(4);
                            this.l.sendEmptyMessageDelayed(4, 1000L);
                        }
                        Application application = this.f321b;
                        ca.da.ca.ja.m.f386a = true;
                        com.bytedance.apm.common.utility.a.c.a(new n(application));
                        r.a("net|worker start", (Throwable) null);
                    }
                } else {
                    this.l.removeMessages(1);
                    this.l.sendEmptyMessageDelayed(1, 1000L);
                }
                return true;
            case 2:
                e eVar = new e(this);
                this.h = eVar;
                this.q.add(eVar);
                f fVar = new f(this);
                this.i = fVar;
                this.q.add(fVar);
                c();
                if (this.f.f_.getInt("version_code", 0) == this.f.h() && TextUtils.equals(this.f322c.e.getString("channel", ""), this.f322c.d())) {
                    if (this.f322c.f336b.M()) {
                        try {
                            SharedPreferences sharedPreferences = this.f321b.getSharedPreferences("sp_filter_name", 0);
                            HashSet hashSet = new HashSet();
                            HashMap hashMap = new HashMap();
                            try {
                                map = sharedPreferences.getAll();
                            } catch (Throwable unused) {
                                map = null;
                            }
                            if (map != null && map.size() > 0) {
                                Iterator<Map.Entry<String, ?>> it = map.entrySet().iterator();
                                int i = 0;
                                while (it.hasNext()) {
                                    Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                                    if (entry != null) {
                                        String str = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite");
                                        if ("is_block".equals(str)) {
                                            i = sharedPreferences.getInt("is_block", 0);
                                        } else if ("events".equals(str)) {
                                            try {
                                                set2 = (Set) ZeusTransformUtils.preCheckCast(entry.getValue(), Set.class, "com.byted.broadcast.lite");
                                            } catch (Throwable unused2) {
                                                set2 = null;
                                            }
                                            if (set2 != null && set2.size() > 0) {
                                                hashSet.addAll(set2);
                                            }
                                        } else if (!TextUtils.isEmpty(str)) {
                                            HashSet hashSet2 = new HashSet();
                                            try {
                                                set = (Set) ZeusTransformUtils.preCheckCast(entry.getValue(), Set.class, "com.byted.broadcast.lite");
                                            } catch (Throwable unused3) {
                                                set = null;
                                            }
                                            if (set != null && set.size() > 0) {
                                                hashSet2.addAll(set);
                                            }
                                            if (hashSet2.size() > 0) {
                                                hashMap.put(str, hashSet2);
                                            }
                                        }
                                    }
                                }
                                if (i > 0) {
                                    aVar = new ca.da.ca.ea.c(hashSet, hashMap);
                                } else {
                                    aVar = new ca.da.ca.ea.b(hashSet, hashMap);
                                }
                                r6 = aVar;
                            }
                        } catch (Throwable unused4) {
                        }
                        a(r6);
                    }
                } else {
                    e eVar2 = this.h;
                    if (eVar2 != null) {
                        eVar2.i();
                    }
                    if (this.f322c.f336b.M()) {
                        try {
                            this.f321b.getSharedPreferences("sp_filter_name", 0).edit().clear().commit();
                        } catch (Throwable unused5) {
                        }
                        a(null);
                    }
                }
                this.g.removeMessages(6);
                this.g.sendEmptyMessage(6);
                return true;
            case 3:
            case 5:
            default:
                r.a((Throwable) null);
                return true;
            case 4:
                a((String[]) message.obj, false);
                return true;
            case 6:
                this.g.removeMessages(6);
                long j = 15000;
                if (!this.f322c.f336b.D() || this.j.b()) {
                    long j2 = Long.MAX_VALUE;
                    Iterator<ca.da.ca.da.a> it2 = this.q.iterator();
                    while (it2.hasNext()) {
                        ca.da.ca.da.a aVar2 = (ca.da.ca.da.a) ZeusTransformUtils.preCheckCast(it2.next(), ca.da.ca.da.a.class, "com.byted.broadcast.lite");
                        if (!aVar2.e) {
                            long a2 = aVar2.a();
                            if (a2 < j2) {
                                j2 = a2;
                            }
                        }
                    }
                    long currentTimeMillis = j2 - System.currentTimeMillis();
                    if (!this.v || currentTimeMillis <= 15000) {
                        j = currentTimeMillis;
                    }
                }
                this.g.sendEmptyMessageDelayed(6, j);
                if (this.t.size() > 0) {
                    synchronized (this.t) {
                        Iterator<a> it3 = this.t.iterator();
                        while (it3.hasNext()) {
                            a aVar3 = (a) ZeusTransformUtils.preCheckCast(it3.next(), a.class, "com.byted.broadcast.lite");
                            if (aVar3 != null) {
                                b bVar = (b) ZeusTransformUtils.preCheckCast(aVar3, b.class, "com.byted.broadcast.lite");
                                c.this.a((String) ZeusTransformUtils.preCheckCast(bVar.f323a, String.class, "com.byted.broadcast.lite"));
                            }
                        }
                        this.t.clear();
                    }
                }
                return true;
            case 7:
                synchronized (this.d) {
                    ArrayList<ca.da.ca.ia.b> arrayList = this.d;
                    if (g.p == null) {
                        g.p = new g.b(r6);
                    }
                    g.p.a(0L);
                    arrayList.add(g.p);
                }
                a(null, false);
                return true;
            case 8:
                ArrayList<ca.da.ca.ia.b> arrayList2 = (ArrayList) ZeusTransformUtils.preCheckCast(message.obj, ArrayList.class, "com.byted.broadcast.lite");
                if (!a(arrayList2)) {
                    b().a(arrayList2);
                }
                return true;
            case 9:
                ca.da.ca.da.a aVar4 = this.o;
                if (!aVar4.e) {
                    long a3 = aVar4.a();
                    if (!aVar4.e) {
                        this.g.sendEmptyMessageDelayed(9, a3 - System.currentTimeMillis());
                    }
                }
                return true;
            case 10:
                synchronized (this.d) {
                    ca.da.ca.fa.b.a(this.d);
                }
                int size = ca.da.ca.fa.b.f331b.size();
                if (size > 0) {
                    strArr = new String[size];
                    ca.da.ca.fa.b.f331b.toArray(strArr);
                    ca.da.ca.fa.b.f331b.clear();
                }
                a(strArr, false);
                return true;
            case 11:
            case 13:
                return true;
            case 12:
                Object[] objArr = (Object[]) message.obj;
                String str2 = (String) ZeusTransformUtils.preCheckCast(objArr[0], String.class, "com.byted.broadcast.lite");
                j jVar = (j) ZeusTransformUtils.preCheckCast(objArr[1], j.class, "com.byted.broadcast.lite");
                a(this.i);
                if (jVar == null && (jVar = ca.da.ca.ca.a.a()) != null) {
                    jVar = (j) ZeusTransformUtils.preCheckCast(jVar.m7clone(), j.class, "com.byted.broadcast.lite");
                }
                ArrayList<ca.da.ca.ia.b> arrayList3 = new ArrayList<>();
                long currentTimeMillis2 = System.currentTimeMillis();
                if (jVar != null) {
                    long j3 = currentTimeMillis2 - jVar.f359b;
                    jVar.a(currentTimeMillis2);
                    jVar.l = j3 >= 0 ? j3 : 0L;
                    jVar.p = this.j.m;
                    this.j.a(jVar);
                    arrayList3.add(jVar);
                }
                h hVar = this.f;
                if (hVar.a("user_unique_id", str2)) {
                    ca.ca.ca.ca.a.a(hVar.f340c.f337c, "user_unique_id", str2);
                    z = true;
                }
                if (z) {
                    if (str2 != null) {
                        this.f322c.l();
                    }
                    this.r = true;
                    a(this.h);
                    a(true);
                }
                if (jVar != null) {
                    j jVar2 = (j) ZeusTransformUtils.preCheckCast(jVar.m7clone(), j.class, "com.byted.broadcast.lite");
                    jVar2.a(currentTimeMillis2 + 1);
                    jVar2.l = -1L;
                    this.j.a(jVar2, arrayList3, true).o = this.j.m;
                    this.j.a(jVar2);
                    arrayList3.add(jVar2);
                }
                if (!arrayList3.isEmpty()) {
                    b().a(arrayList3);
                }
                a(this.i);
                return true;
            case 14:
                a(null, true);
                return true;
            case 15:
                Object[] objArr2 = (Object[]) message.obj;
                boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(objArr2[0], Boolean.class, "com.byted.broadcast.lite")).booleanValue();
                String str3 = (String) ZeusTransformUtils.preCheckCast(objArr2[1], String.class, "com.byted.broadcast.lite");
                if (booleanValue) {
                    if (this.p == null) {
                        this.p = new d(this, str3);
                        this.q.add(this.p);
                        this.g.removeMessages(6);
                        this.g.sendEmptyMessage(6);
                    }
                } else if (this.p != null) {
                    this.p.e = true;
                    this.q.remove(this.p);
                    this.p = null;
                }
                return true;
            case 16:
                b((ca.da.ca.ia.b) ZeusTransformUtils.preCheckCast(message.obj, ca.da.ca.ia.b.class, "com.byted.broadcast.lite"));
                return true;
        }
    }

    public final boolean a(ArrayList<ca.da.ca.ia.b> arrayList) {
        boolean z = true;
        String[] a2 = ca.da.ca.ba.b.a(this, this.f.d(), true);
        JSONObject a3 = t.a(this.f.d());
        if (a2.length > 0) {
            int a4 = ca.da.ca.ba.a.a(a2, ca.da.ca.ia.i.a(arrayList, a3), this.f322c);
            if (a4 != 200) {
                if (ca.da.ca.ba.a.a(a4)) {
                    this.m = System.currentTimeMillis();
                }
            } else {
                this.m = 0L;
                r.a("sendRealTime, " + z);
                return z;
            }
        }
        z = false;
        r.a("sendRealTime, " + z);
        return z;
    }

    public void c(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0) {
        }
    }

    public void b(ca.da.ca.ia.b bVar) {
        d dVar = this.p;
        if ((ZeusTransformUtils.instanceOf(bVar, ca.da.ca.ia.g.class) || ZeusTransformUtils.instanceOf(bVar, ca.da.ca.ia.k.class)) && dVar != null) {
            ca.da.ca.ba.a.a(this, bVar.f(), dVar.f);
        }
    }

    public boolean a(boolean z) {
        if ((!this.f320a || z) && this.g != null) {
            this.f320a = true;
            this.g.removeMessages(11);
            this.g.sendEmptyMessage(11);
        }
        return this.f320a;
    }

    public void b(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0) {
        }
    }

    public void a(String[] strArr, boolean z) {
        ArrayList<ca.da.ca.ia.b> arrayList;
        ArrayList<ca.da.ca.ia.b> b2;
        String str;
        synchronized (this.d) {
            arrayList = (ArrayList) ZeusTransformUtils.preCheckCast(this.d.clone(), ArrayList.class, "com.byted.broadcast.lite");
            this.d.clear();
        }
        if (strArr != null) {
            arrayList.ensureCapacity(arrayList.size() + strArr.length);
            for (String str2 : strArr) {
                arrayList.add(ca.da.ca.ia.b.a(str2));
            }
        }
        if (!arrayList.isEmpty()) {
            boolean M = this.f322c.f336b.M();
            ca.da.ca.ea.a aVar = this.u;
            ca.da.ca.ea.a aVar2 = com.apm.applog.a.f;
            if ((M && aVar != null) || aVar2 != null) {
                Iterator<ca.da.ca.ia.b> it = arrayList.iterator();
                while (it.hasNext()) {
                    ca.da.ca.ia.b bVar = (ca.da.ca.ia.b) ZeusTransformUtils.preCheckCast(it.next(), ca.da.ca.ia.b.class, "com.byted.broadcast.lite");
                    if (ZeusTransformUtils.instanceOf(bVar, ca.da.ca.ia.g.class)) {
                        ca.da.ca.ia.g gVar = (ca.da.ca.ia.g) ZeusTransformUtils.preCheckCast(bVar, ca.da.ca.ia.g.class, "com.byted.broadcast.lite");
                        String str3 = gVar.n;
                        String c2 = gVar.c();
                        if ((aVar2 != null && !aVar2.a(str3, c2)) || (aVar != null && !aVar.a(str3, c2))) {
                            it.remove();
                        }
                    } else if (ZeusTransformUtils.instanceOf(bVar, ca.da.ca.ia.e.class)) {
                        ca.da.ca.ia.e eVar = (ca.da.ca.ia.e) ZeusTransformUtils.preCheckCast(bVar, ca.da.ca.ia.e.class, "com.byted.broadcast.lite");
                        if (aVar2 != null && !aVar2.a(eVar.m, eVar.o)) {
                            it.remove();
                        }
                    }
                }
            }
        }
        boolean a2 = this.f322c.a(arrayList);
        if (arrayList.size() > 0 && this.f322c.k()) {
            if (!a2 && arrayList.size() <= 100) {
                Iterator<ca.da.ca.ia.b> it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    a((ca.da.ca.ia.b) ZeusTransformUtils.preCheckCast(it2.next(), ca.da.ca.ia.b.class, "com.byted.broadcast.lite"));
                }
            } else {
                if (i.a()) {
                    Iterator<ca.da.ca.ia.b> it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        ca.da.ca.ia.b bVar2 = (ca.da.ca.ia.b) ZeusTransformUtils.preCheckCast(it3.next(), ca.da.ca.ia.b.class, "com.byted.broadcast.lite");
                        if (ZeusTransformUtils.instanceOf(bVar2, ca.da.ca.ia.e.class)) {
                            str = NotificationCompat.CATEGORY_EVENT;
                        } else if (ZeusTransformUtils.instanceOf(bVar2, ca.da.ca.ia.g.class)) {
                            str = "event_v3";
                        } else if (ZeusTransformUtils.instanceOf(bVar2, ca.da.ca.ia.f.class)) {
                            str = "log_data";
                        } else if (ZeusTransformUtils.instanceOf(bVar2, ca.da.ca.ia.h.class)) {
                            str = "launch";
                        } else {
                            str = ZeusTransformUtils.instanceOf(bVar2, ca.da.ca.ia.m.class) ? "terminate" : null;
                        }
                        if (str != null) {
                            JSONArray jSONArray = new JSONArray();
                            jSONArray.put(bVar2.f());
                            i.a(str, jSONArray);
                        }
                    }
                }
                Collections.sort(arrayList, this);
                ArrayList<ca.da.ca.ia.b> arrayList2 = new ArrayList<>(arrayList.size());
                Iterator<ca.da.ca.ia.b> it4 = arrayList.iterator();
                boolean z2 = false;
                boolean z3 = false;
                boolean z4 = false;
                while (it4.hasNext()) {
                    ca.da.ca.ia.b bVar3 = (ca.da.ca.ia.b) ZeusTransformUtils.preCheckCast(it4.next(), ca.da.ca.ia.b.class, "com.byted.broadcast.lite");
                    z2 |= this.j.a(bVar3, arrayList2);
                    if (ZeusTransformUtils.instanceOf(bVar3, j.class)) {
                        z4 = g.b(bVar3);
                        z3 = true;
                    }
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        this.g.obtainMessage(16, bVar3).sendToTarget();
                    } else {
                        b(bVar3);
                    }
                }
                String[] c3 = c().c();
                if (this.g != null && c3 != null && c3.length > 0 && System.currentTimeMillis() - this.m > 900000 && (b2 = this.f322c.b(arrayList2)) != null && b2.size() > 0) {
                    this.g.obtainMessage(8, b2).sendToTarget();
                }
                b().a(arrayList2);
                if (z3) {
                    if (z4) {
                        this.l.removeMessages(7);
                    } else {
                        this.l.sendEmptyMessageDelayed(7, this.f322c.h());
                    }
                }
                if (z2) {
                    a(this.i);
                }
                if (!this.f320a && this.j.i && this.g != null && this.f322c.f336b.E()) {
                    a(false);
                }
            }
        }
        if (z && this.f322c.k()) {
            long currentTimeMillis = System.currentTimeMillis();
            if (Math.abs(currentTimeMillis - this.s) > 10000) {
                this.s = currentTimeMillis;
                a(this.i);
            }
        }
    }

    public final void a(ca.da.ca.da.a aVar) {
        if (this.g == null || aVar == null) {
            return;
        }
        aVar.i();
        if (Looper.myLooper() == this.g.getLooper()) {
            aVar.a();
        } else {
            this.g.removeMessages(6);
            this.g.sendEmptyMessage(6);
        }
    }

    public void a(ca.da.ca.ia.b bVar) {
        int size;
        if (bVar == null) {
            return;
        }
        if (bVar.f359b == 0) {
            r.a((Throwable) null);
        }
        synchronized (this.d) {
            size = this.d.size();
            this.d.add(bVar);
        }
        boolean instanceOf = ZeusTransformUtils.instanceOf(bVar, j.class);
        if (size % 10 == 0 || instanceOf) {
            this.l.removeMessages(4);
            if (!instanceOf && size == 0) {
                this.l.sendEmptyMessageDelayed(4, 300L);
            } else {
                this.l.sendEmptyMessage(4);
            }
        }
    }

    public void a(String str) {
        String g = this.f.g();
        if ((!TextUtils.isEmpty(str) || TextUtils.isEmpty(g)) && (TextUtils.isEmpty(str) || TextUtils.equals(str, g))) {
            return;
        }
        if (this.g != null) {
            j a2 = ca.da.ca.ca.a.a();
            if (a2 != null) {
                a2 = (j) ZeusTransformUtils.preCheckCast(a2.m7clone(), j.class, "com.byted.broadcast.lite");
            }
            Message obtainMessage = this.g.obtainMessage(12, new Object[]{str, a2});
            this.g.removeMessages(12);
            if (a2 != null && !TextUtils.isEmpty(this.j.m)) {
                obtainMessage.sendToTarget();
                return;
            } else {
                this.g.sendMessageDelayed(obtainMessage, 300L);
                return;
            }
        }
        synchronized (this.t) {
            this.t.add(new b(str));
        }
    }

    public void a(ca.da.ca.ea.a aVar) {
        this.u = aVar;
    }

    public void a(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0) {
        }
    }

    public final ca.da.ca.ia.h a() {
        try {
            com.apm.applog.a a2 = com.apm.applog.a.a(this.f.a());
            if (a2 == null) {
                return null;
            }
            this.j.c();
            ca.da.ca.ia.h hVar = new ca.da.ca.ia.h();
            hVar.d = this.j.e;
            hVar.f360c = 10001L;
            hVar.a(System.currentTimeMillis());
            hVar.m = this.f.i();
            hVar.l = this.f.h();
            hVar.e = g.n;
            hVar.f = a2.l();
            hVar.g = a2.k();
            hVar.h = a2.h();
            this.f322c.g();
            hVar.p = 0;
            r.a("Engine create Launch sid = " + hVar.d);
            return hVar;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }
}

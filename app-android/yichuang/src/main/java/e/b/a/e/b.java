package e.b.a.e;

import android.app.Application;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import cn.sharesdk.onekeyshare.BuildConfig;
import e.b.a.e.f;
import e.b.a.i.g;
import e.b.a.i.h;
import e.b.a.l.j;
import e.b.a.l.m;
import e.b.a.m.i;
import e.b.a.m.k;
import e.b.a.m.n;
import e.b.a.m.r;
import e.b.a.m.s;
import e.b.a.m.t;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Engine.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class b implements Handler.Callback, Comparator<e.b.a.l.b> {
    public static HandlerThread v;
    public boolean a;
    public Application b;

    /* renamed from: c, reason: collision with root package name */
    public g f276c;

    /* renamed from: e, reason: collision with root package name */
    public volatile e.b.a.l.d f278e;

    /* renamed from: f, reason: collision with root package name */
    public h f279f;
    public volatile Handler g;
    public d h;
    public e i;
    public glide.d_.a.e k;
    public Handler l;
    public long m;
    public e.b.a.e.a n;
    public volatile c o;
    public volatile boolean q;
    public volatile long r;
    public volatile e.b.a.g.a t;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList<e.b.a.l.b> f277d = new ArrayList<>(32);
    public CopyOnWriteArrayList<e.b.a.e.a> p = new CopyOnWriteArrayList<>();
    public final List<a> s = new ArrayList();
    public boolean u = true;
    public f j = new f(this);

    /* compiled from: Engine.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public abstract class a<T> {
        public T a;

        public a(b bVar, T t) {
            this.a = t;
        }
    }

    /* compiled from: Engine.java */
    /* renamed from: e.b.a.e.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class C0007b extends a<String> {
        public C0007b(String str) {
            super(b.this, str);
        }
    }

    public b(Application application, g gVar, h hVar) {
        this.b = application;
        this.f276c = gVar;
        this.f279f = hVar;
        if (v == null) {
            synchronized (b.class) {
                if (v == null) {
                    HandlerThread handlerThread = new HandlerThread("bd_tracker_w");
                    handlerThread.start();
                    v = handlerThread;
                }
            }
        }
        Handler handler = new Handler(v.getLooper(), this);
        this.l = handler;
        h hVar2 = this.f279f;
        ((e.b.a.m.f) hVar2.g).b.b(handler);
        e.b.b.g.b.b(hVar2.b).a();
        if (this.f276c.b.I()) {
            h hVar3 = this.f279f;
            String h = this.f276c.b.h();
            k kVar = hVar3.g;
            if (kVar instanceof e.b.a.m.f) {
                ((e.b.a.m.f) kVar).d(hVar3.b, h);
            }
            hVar3.f297c.f295e.edit().remove("device_token").commit();
        }
        if (this.f276c.b.m() != null && !this.f276c.l()) {
            this.f276c.b.m();
        }
        this.l.sendEmptyMessage(10);
        if (this.f276c.b.b()) {
            this.l.sendEmptyMessage(1);
        }
    }

    public static boolean l() {
        return false;
    }

    public final void a(e.b.a.e.a aVar) {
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

    public void b(e.b.a.g.a aVar) {
        this.t = aVar;
    }

    public void c(e.b.a.l.b bVar) {
        int size;
        if (bVar == null) {
            return;
        }
        if (bVar.b == 0) {
            r.d(null);
        }
        synchronized (this.f277d) {
            size = this.f277d.size();
            this.f277d.add(bVar);
        }
        boolean z = bVar instanceof j;
        if (size % 10 == 0 || z) {
            this.l.removeMessages(4);
            if (!z && size == 0) {
                this.l.sendEmptyMessageDelayed(4, 300L);
            } else {
                this.l.sendEmptyMessage(4);
            }
        }
    }

    @Override // java.util.Comparator
    public int compare(e.b.a.l.b bVar, e.b.a.l.b bVar2) {
        long j = bVar.b - bVar2.b;
        if (j < 0) {
            return -1;
        }
        return j > 0 ? 1 : 0;
    }

    public void d(String str) {
        String l = this.f279f.l();
        if ((!TextUtils.isEmpty(str) || TextUtils.isEmpty(l)) && (TextUtils.isEmpty(str) || TextUtils.equals(str, l))) {
            return;
        }
        if (this.g != null) {
            j a2 = e.b.a.c.a.a();
            if (a2 != null) {
                a2 = (j) a2.clone();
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
        synchronized (this.s) {
            this.s.add(new C0007b(str));
        }
    }

    public void e(String[] strArr, boolean z) {
        ArrayList<e.b.a.l.b> arrayList;
        ArrayList<e.b.a.l.b> d2;
        String str;
        synchronized (this.f277d) {
            arrayList = (ArrayList) this.f277d.clone();
            this.f277d.clear();
        }
        if (strArr != null) {
            arrayList.ensureCapacity(arrayList.size() + strArr.length);
            for (String str2 : strArr) {
                arrayList.add(e.b.a.l.b.d(str2));
            }
        }
        if (!arrayList.isEmpty()) {
            boolean L = this.f276c.b.L();
            e.b.a.g.a aVar = this.t;
            e.b.a.g.a aVar2 = glide.d_.a.a.j;
            if ((L && aVar != null) || aVar2 != null) {
                Iterator<e.b.a.l.b> it = arrayList.iterator();
                while (it.hasNext()) {
                    e.b.a.l.b next = it.next();
                    if (next instanceof e.b.a.l.g) {
                        e.b.a.l.g gVar = (e.b.a.l.g) next;
                        String str3 = gVar.n;
                        String j = gVar.j();
                        if ((aVar2 != null && !aVar2.b(str3, j)) || (aVar != null && !aVar.b(str3, j))) {
                            it.remove();
                        }
                    } else if (next instanceof e.b.a.l.e) {
                        e.b.a.l.e eVar = (e.b.a.l.e) next;
                        if (aVar2 != null && !aVar2.b(eVar.m, eVar.o)) {
                            it.remove();
                        }
                    }
                }
            }
        }
        boolean b = this.f276c.b(arrayList);
        if (arrayList.size() > 0 && this.f276c.l()) {
            if (!b && arrayList.size() <= 100) {
                Iterator<e.b.a.l.b> it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    c(it2.next());
                }
            } else {
                if (i.b()) {
                    Iterator<e.b.a.l.b> it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        e.b.a.l.b next2 = it3.next();
                        if (next2 instanceof e.b.a.l.e) {
                            str = "event";
                        } else if (next2 instanceof e.b.a.l.g) {
                            str = "event_v3";
                        } else if (next2 instanceof e.b.a.l.f) {
                            str = "log_data";
                        } else if (next2 instanceof e.b.a.l.h) {
                            str = "launch";
                        } else {
                            str = next2 instanceof m ? "terminate" : null;
                        }
                        if (str != null) {
                            JSONArray jSONArray = new JSONArray();
                            jSONArray.put(next2.n());
                            i.a(str, jSONArray);
                        }
                    }
                }
                Collections.sort(arrayList, this);
                ArrayList<e.b.a.l.b> arrayList2 = new ArrayList<>(arrayList.size());
                Iterator<e.b.a.l.b> it4 = arrayList.iterator();
                boolean z2 = false;
                boolean z3 = false;
                boolean z4 = false;
                while (it4.hasNext()) {
                    e.b.a.l.b next3 = it4.next();
                    z2 |= this.j.e(next3, arrayList2);
                    if (next3 instanceof j) {
                        z4 = glide.g(next3);
                        z3 = true;
                    }
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        this.g.obtainMessage(16, next3).sendToTarget();
                    } else {
                        i(next3);
                    }
                }
                String[] a2 = j().a();
                if (this.g != null && a2 != null && a2.length > 0 && System.currentTimeMillis() - this.m > 900000 && (d2 = this.f276c.d(arrayList2)) != null && d2.size() > 0) {
                    this.g.obtainMessage(8, d2).sendToTarget();
                }
                h().k(arrayList2);
                if (z3) {
                    if (z4) {
                        this.l.removeMessages(7);
                    } else {
                        this.l.sendEmptyMessageDelayed(7, this.f276c.i());
                    }
                }
                if (z2) {
                    a(this.i);
                }
                if (!this.a && this.j.i && this.g != null && this.f276c.b.G()) {
                    g(false);
                }
            }
        }
        if (z && this.f276c.l()) {
            long currentTimeMillis = System.currentTimeMillis();
            if (Math.abs(currentTimeMillis - this.r) > 10000) {
                this.r = currentTimeMillis;
                a(this.i);
            }
        }
    }

    public final boolean f(ArrayList<e.b.a.l.b> arrayList) {
        boolean z = true;
        String[] d2 = e.b.a.b.b.d(this, this.f279f.h(), true);
        JSONObject b = t.b(this.f279f.h());
        if (d2.length > 0) {
            int a2 = e.b.a.b.a.a(d2, e.b.a.l.i.q(arrayList, b), this.f276c);
            if (a2 != 200) {
                if (e.b.a.b.a.f(a2)) {
                    this.m = System.currentTimeMillis();
                }
            } else {
                this.m = 0L;
                r.b("sendRealTime, " + z);
                return z;
            }
        }
        z = false;
        r.b("sendRealTime, " + z);
        return z;
    }

    public boolean g(boolean z) {
        if ((!this.a || z) && this.g != null) {
            this.a = true;
            this.g.removeMessages(11);
            this.g.sendEmptyMessage(11);
        }
        return this.a;
    }

    public e.b.a.l.d h() {
        if (this.f278e == null) {
            synchronized (this) {
                e.b.a.l.d dVar = this.f278e;
                if (dVar == null) {
                    dVar = new e.b.a.l.d(this, this.f276c.b.j());
                }
                this.f278e = dVar;
            }
        }
        return this.f278e;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [e.b.a.e.b, android.os.Handler$Callback] */
    /* JADX WARN: Type inference failed for: r6v0, types: [e.b.a.e.f$a] */
    /* JADX WARN: Type inference failed for: r6v1, types: [e.b.a.g.a] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v2 */
    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        Map<String, ?> map;
        Object obj;
        Set set;
        Set set2;
        boolean z = false;
        var r6 = 0;
        String[] strArr = null;
        r6 = 0;
        r6 = 0;
        switch (message.what) {
            case 1:
                g gVar = this.f276c;
                gVar.a(gVar.f295e.getBoolean("bav_log_collect", false));
                if (this.f279f.o()) {
                    if (this.f276c.l()) {
                        HandlerThread handlerThread = new HandlerThread("bd_tracker_n");
                        handlerThread.start();
                        this.g = new Handler(handlerThread.getLooper(), this);
                        this.g.sendEmptyMessage(2);
                        if (this.f277d.size() > 0) {
                            this.l.removeMessages(4);
                            this.l.sendEmptyMessageDelayed(4, 1000L);
                        }
                        Application application = this.b;
                        e.b.a.m.m.a = true;
                        glide.h_.a.a.a.f.c_.a(new n(application));
                        r.c("net|worker start", null);
                    }
                } else {
                    this.l.removeMessages(1);
                    this.l.sendEmptyMessageDelayed(1, 1000L);
                }
                return true;
            case 2:
                d dVar = new d(this);
                this.h = dVar;
                this.p.add(dVar);
                e eVar = new e(this);
                this.i = eVar;
                this.p.add(eVar);
                j();
                if (this.f279f.f300f.getInt("version_code", 0) == this.f279f.m() && TextUtils.equals(this.f276c.f295e.getString("channel", BuildConfig.FLAVOR), this.f276c.f())) {
                    if (this.f276c.b.L()) {
                        try {
                            SharedPreferences sharedPreferences = this.b.getSharedPreferences("sp_filter_name", 0);
                            HashSet hashSet = new HashSet();
                            HashMap hashMap = new HashMap();
                            try {
                                map = sharedPreferences.getAll();
                            } catch (Throwable unused) {
                                map = null;
                            }
                            if (map != null && map.size() > 0) {
                                int i = 0;
                                for (Map.Entry<String, ?> entry : map.entrySet()) {
                                    if (entry != null) {
                                        String key = entry.getKey();
                                        if ("is_block".equals(key)) {
                                            i = sharedPreferences.getInt("is_block", 0);
                                        } else if ("events".equals(key)) {
                                            try {
                                                set2 = (Set) entry.getValue();
                                            } catch (Throwable unused2) {
                                                set2 = null;
                                            }
                                            if (set2 != null && set2.size() > 0) {
                                                hashSet.addAll(set2);
                                            }
                                        } else if (!TextUtils.isEmpty(key)) {
                                            HashSet hashSet2 = new HashSet();
                                            try {
                                                set = (Set) entry.getValue();
                                            } catch (Throwable unused3) {
                                                set = null;
                                            }
                                            if (set != null && set.size() > 0) {
                                                hashSet2.addAll(set);
                                            }
                                            if (hashSet2.size() > 0) {
                                                hashMap.put(key, hashSet2);
                                            }
                                        }
                                    }
                                }
                                if (i > 0) {
                                    obj = new e.b.a.g.c(hashSet, hashMap);
                                } else {
                                    obj = new e.b.a.g.b(hashSet, hashMap);
                                }
                                r6 = obj;
                            }
                        } catch (Throwable unused4) {
                        }
                        b(r6);
                    }
                } else {
                    d dVar2 = this.h;
                    if (dVar2 != null) {
                        dVar2.i();
                    }
                    if (this.f276c.b.L()) {
                        try {
                            this.b.getSharedPreferences("sp_filter_name", 0).edit().clear().commit();
                        } catch (Throwable unused5) {
                        }
                        b(null);
                    }
                }
                this.g.removeMessages(6);
                this.g.sendEmptyMessage(6);
                return true;
            case 3:
            case 5:
            default:
                r.d(null);
                return true;
            case 4:
                e((String[]) message.obj, false);
                return true;
            case 6:
                this.g.removeMessages(6);
                long j = 15000;
                if (!this.f276c.b.N() || this.j.f()) {
                    long j2 = Long.MAX_VALUE;
                    Iterator<e.b.a.e.a> it = this.p.iterator();
                    while (it.hasNext()) {
                        e.b.a.e.a next = it.next();
                        if (!next.f275e) {
                            long a2 = next.a();
                            if (a2 < j2) {
                                j2 = a2;
                            }
                        }
                    }
                    long currentTimeMillis = j2 - System.currentTimeMillis();
                    if (!this.u || currentTimeMillis <= 15000) {
                        j = currentTimeMillis;
                    }
                }
                this.g.sendEmptyMessageDelayed(6, j);
                if (this.s.size() > 0) {
                    synchronized (this.s) {
                        for (a aVar : this.s) {
                            if (aVar != null) {
                                C0007b c0007b = (C0007b) aVar;
                                b.this.d((String) c0007b.a);
                            }
                        }
                        this.s.clear();
                    }
                }
                return true;
            case 7:
                synchronized (this.f277d) {
                    ArrayList<e.b.a.l.b> arrayList = this.f277d;
                    if (glide.p == null) {
                        glide.p = new glide.b(r6);
                    }
                    glide.p.g(0L);
                    arrayList.add(glide.p);
                }
                e(null, false);
                return true;
            case 8:
                ArrayList<e.b.a.l.b> arrayList2 = (ArrayList) message.obj;
                if (!f(arrayList2)) {
                    h().k(arrayList2);
                }
                return true;
            case 9:
                e.b.a.e.a aVar2 = this.n;
                if (!aVar2.f275e) {
                    long a3 = aVar2.a();
                    if (!aVar2.f275e) {
                        this.g.sendEmptyMessageDelayed(9, a3 - System.currentTimeMillis());
                    }
                }
                return true;
            case 10:
                synchronized (this.f277d) {
                    e.b.a.i.b.a(this.f277d);
                }
                LinkedList<String> linkedList = e.b.a.i.b.b;
                int size = linkedList.size();
                if (size > 0) {
                    strArr = new String[size];
                    linkedList.toArray(strArr);
                    linkedList.clear();
                }
                e(strArr, false);
                return true;
            case 11:
            case 13:
                return true;
            case 12:
                Object[] objArr = (Object[]) message.obj;
                String str = (String) objArr[0];
                j jVar = (j) objArr[1];
                a(this.i);
                if (jVar == null && (jVar = e.b.a.c.a.a()) != null) {
                    jVar = (j) jVar.clone();
                }
                ArrayList<e.b.a.l.b> arrayList3 = new ArrayList<>();
                long currentTimeMillis2 = System.currentTimeMillis();
                if (jVar != null) {
                    long j3 = currentTimeMillis2 - jVar.b;
                    jVar.g(currentTimeMillis2);
                    jVar.l = j3 >= 0 ? j3 : 0L;
                    jVar.p = this.j.m;
                    this.j.d(jVar);
                    arrayList3.add(jVar);
                }
                h hVar = this.f279f;
                if (hVar.e("user_unique_id", str)) {
                    e.a.a.a.a_.c(hVar.f297c.f293c, "user_unique_id", str);
                    z = true;
                }
                if (z) {
                    if (str != null) {
                        this.f276c.m();
                    }
                    this.q = true;
                    a(this.h);
                    g(true);
                }
                if (jVar != null) {
                    j jVar2 = (j) jVar.clone();
                    jVar2.g(currentTimeMillis2 + 1);
                    jVar2.l = -1L;
                    this.j.b(jVar2, arrayList3, true).o = this.j.m;
                    this.j.d(jVar2);
                    arrayList3.add(jVar2);
                }
                if (!arrayList3.isEmpty()) {
                    h().k(arrayList3);
                }
                a(this.i);
                return true;
            case 14:
                e(null, true);
                return true;
            case 15:
                Object[] objArr2 = (Object[]) message.obj;
                boolean booleanValue = ((Boolean) objArr2[0]).booleanValue();
                String str2 = (String) objArr2[1];
                if (booleanValue) {
                    if (this.o == null) {
                        this.o = new c(this, str2);
                        this.p.add(this.o);
                        this.g.removeMessages(6);
                        this.g.sendEmptyMessage(6);
                    }
                } else if (this.o != null) {
                    this.o.f275e = true;
                    this.p.remove(this.o);
                    this.o = null;
                }
                return true;
            case 16:
                i((e.b.a.l.b) message.obj);
                return true;
        }
    }

    public void i(e.b.a.l.b bVar) {
        c cVar = this.o;
        if (((bVar instanceof e.b.a.l.g) || (bVar instanceof e.b.a.l.k)) && cVar != null) {
            e.b.a.b.a.g(this, bVar.n(), cVar.f280f);
        }
    }

    @NonNull
    public glide.d_.a.e j() {
        if (this.k == null) {
            glide.d_.a.e B = this.f276c.b.B();
            this.k = B;
            if (B == null) {
                this.k = s.a;
            }
        }
        return this.k;
    }

    public void k() {
    }
}

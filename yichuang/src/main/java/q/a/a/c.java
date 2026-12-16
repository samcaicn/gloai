package q.a.a;

import android.inputmethodservice.navigationbar.NavigationBarInflaterView;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.logging.Level;
import org.greenrobot.eventbus.EventBusException;
import org.greenrobot.eventbus.ThreadMode;

/* compiled from: EventBus.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class c {

    /* renamed from: s, reason: collision with root package name */
    public static volatile c f85509s;

    /* renamed from: t, reason: collision with root package name */
    public static final d f85510t = new d();
    public static final Map<Class<?>, List<Class<?>>> u = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    public final Map<Class<?>, CopyOnWriteArrayList<p>> f85511a;

    /* renamed from: b, reason: collision with root package name */
    public final Map<Object, List<Class<?>>> f85512b;

    /* renamed from: c, reason: collision with root package name */
    public final Map<Class<?>, Object> f85513c;

    /* renamed from: d, reason: collision with root package name */
    public final ThreadLocal<C1035c> f85514d;

    /* renamed from: e, reason: collision with root package name */
    public final g f85515e;

    /* renamed from: f, reason: collision with root package name */
    public final k f85516f;

    /* renamed from: g, reason: collision with root package name */
    public final q.a.a.b f85517g;

    /* renamed from: h, reason: collision with root package name */
    public final q.a.a.a f85518h;

    /* renamed from: i, reason: collision with root package name */
    public final o f85519i;

    /* renamed from: j, reason: collision with root package name */
    public final ExecutorService f85520j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f85521k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f85522l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f85523m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f85524n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f85525o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f85526p;

    /* renamed from: q, reason: collision with root package name */
    public final int f85527q;

    /* renamed from: r, reason: collision with root package name */
    public final f f85528r;

    /* compiled from: EventBus.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class a extends ThreadLocal<C1035c> {
        public a(c cVar) {
        }

        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C1035c initialValue() {
            return new C1035c();
        }
    }

    /* compiled from: EventBus.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f85529a;

        static {
            int[] iArr = new int[ThreadMode.values().length];
            f85529a = iArr;
            try {
                iArr[ThreadMode.POSTING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f85529a[ThreadMode.MAIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f85529a[ThreadMode.MAIN_ORDERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f85529a[ThreadMode.BACKGROUND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f85529a[ThreadMode.ASYNC.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* compiled from: EventBus.java */
    /* renamed from: q.a.a.c$c, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class C1035c {

        /* renamed from: a, reason: collision with root package name */
        public final List<Object> f85530a = new ArrayList();

        /* renamed from: b, reason: collision with root package name */
        public boolean f85531b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f85532c;

        /* renamed from: d, reason: collision with root package name */
        public p f85533d;

        /* renamed from: e, reason: collision with root package name */
        public Object f85534e;

        /* renamed from: f, reason: collision with root package name */
        public boolean f85535f;
    }

    public c() {
        this(f85510t);
    }

    public c(d dVar) {
        this.f85514d = new a(this);
        this.f85528r = dVar.b();
        this.f85511a = new HashMap();
        this.f85512b = new HashMap();
        this.f85513c = new ConcurrentHashMap();
        g c2 = dVar.c();
        this.f85515e = c2;
        this.f85516f = c2 != null ? c2.a(this) : null;
        this.f85517g = new q.a.a.b(this);
        this.f85518h = new q.a.a.a(this);
        List<q.a.a.r.b> list = dVar.f85546j;
        this.f85527q = list != null ? list.size() : 0;
        this.f85519i = new o(dVar.f85546j, dVar.f85544h, dVar.f85543g);
        this.f85522l = dVar.f85537a;
        this.f85523m = dVar.f85538b;
        this.f85524n = dVar.f85539c;
        this.f85525o = dVar.f85540d;
        this.f85521k = dVar.f85541e;
        this.f85526p = dVar.f85542f;
        this.f85520j = dVar.f85545i;
    }

    public static void a(List<Class<?>> list, Class<?>[] clsArr) {
        for (Class<?> cls : clsArr) {
            if (!list.contains(cls)) {
                list.add(cls);
                a(list, cls.getInterfaces());
            }
        }
    }

    public static c c() {
        c cVar = f85509s;
        if (cVar == null) {
            synchronized (c.class) {
                cVar = f85509s;
                if (cVar == null) {
                    cVar = new c();
                    f85509s = cVar;
                }
            }
        }
        return cVar;
    }

    public static List<Class<?>> k(Class<?> cls) {
        List<Class<?>> list;
        Map<Class<?>, List<Class<?>>> map = u;
        synchronized (map) {
            list = map.get(cls);
            if (list == null) {
                list = new ArrayList<>();
                for (Class<?> cls2 = cls; cls2 != null; cls2 = cls2.getSuperclass()) {
                    list.add(cls2);
                    a(list, cls2.getInterfaces());
                }
                u.put(cls, list);
            }
        }
        return list;
    }

    public final void b(p pVar, Object obj) {
        if (obj != null) {
            o(pVar, obj, i());
        }
    }

    public ExecutorService d() {
        return this.f85520j;
    }

    public f e() {
        return this.f85528r;
    }

    public final void f(p pVar, Object obj, Throwable th) {
        if (!(obj instanceof m)) {
            if (this.f85521k) {
                throw new EventBusException("Invoking subscriber failed", th);
            }
            if (this.f85522l) {
                this.f85528r.b(Level.SEVERE, "Could not dispatch event: " + ((Object) obj.getClass()) + " to subscribing class " + ((Object) pVar.f85582a.getClass()), th);
            }
            if (this.f85524n) {
                l(new m(this, th, obj, pVar.f85582a));
                return;
            }
            return;
        }
        if (this.f85522l) {
            f fVar = this.f85528r;
            Level level = Level.SEVERE;
            fVar.b(level, "SubscriberExceptionEvent subscriber " + ((Object) pVar.f85582a.getClass()) + " threw an exception", th);
            m mVar = (m) obj;
            this.f85528r.b(level, "Initial event " + mVar.f85562b + " caused exception in " + mVar.f85563c, mVar.f85561a);
        }
    }

    public void g(i iVar) {
        Object obj = iVar.f85556a;
        p pVar = iVar.f85557b;
        i.b(iVar);
        if (pVar.f85584c) {
            h(pVar, obj);
        }
    }

    public void h(p pVar, Object obj) {
        try {
            pVar.f85583b.f85564a.invoke(pVar.f85582a, obj);
        } catch (IllegalAccessException e2) {
            throw new IllegalStateException("Unexpected exception", e2);
        } catch (InvocationTargetException e3) {
            f(pVar, obj, e3.getCause());
        }
    }

    public final boolean i() {
        g gVar = this.f85515e;
        return gVar == null || gVar.b();
    }

    public synchronized boolean j(Object obj) {
        return this.f85512b.containsKey(obj);
    }

    public void l(Object obj) {
        C1035c c1035c = this.f85514d.get();
        List<Object> list = c1035c.f85530a;
        list.add(obj);
        if (c1035c.f85531b) {
            return;
        }
        c1035c.f85532c = i();
        c1035c.f85531b = true;
        if (c1035c.f85535f) {
            throw new EventBusException("Internal error. Abort state was not reset");
        }
        while (true) {
            try {
                if (list.isEmpty()) {
                    return;
                } else {
                    m(list.remove(0), c1035c);
                }
            } finally {
                c1035c.f85531b = false;
                c1035c.f85532c = false;
            }
        }
    }

    public final void m(Object obj, C1035c c1035c) {
        boolean n2;
        Class<?> cls = obj.getClass();
        if (this.f85526p) {
            List<Class<?>> k2 = k(cls);
            int size = k2.size();
            n2 = false;
            for (int i2 = 0; i2 < size; i2++) {
                n2 |= n(obj, c1035c, k2.get(i2));
            }
        } else {
            n2 = n(obj, c1035c, cls);
        }
        if (n2) {
            return;
        }
        if (this.f85523m) {
            this.f85528r.a(Level.FINE, "No subscribers registered for event " + ((Object) cls));
        }
        if (!this.f85525o || cls == h.class || cls == m.class) {
            return;
        }
        l(new h(this, obj));
    }

    public final boolean n(Object obj, C1035c c1035c, Class<?> cls) {
        CopyOnWriteArrayList<p> copyOnWriteArrayList;
        synchronized (this) {
            copyOnWriteArrayList = this.f85511a.get(cls);
        }
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        Iterator<p> iterator2 = copyOnWriteArrayList.iterator2();
        while (iterator2.getHasNext()) {
            p next = iterator2.next();
            c1035c.f85534e = obj;
            c1035c.f85533d = next;
            try {
                o(next, obj, c1035c.f85532c);
                if (c1035c.f85535f) {
                    return true;
                }
            } finally {
                c1035c.f85534e = null;
                c1035c.f85533d = null;
                c1035c.f85535f = false;
            }
        }
        return true;
    }

    public final void o(p pVar, Object obj, boolean z) {
        int i2 = b.f85529a[pVar.f85583b.f85565b.ordinal()];
        if (i2 == 1) {
            h(pVar, obj);
            return;
        }
        if (i2 == 2) {
            if (z) {
                h(pVar, obj);
                return;
            } else {
                this.f85516f.a(pVar, obj);
                return;
            }
        }
        if (i2 == 3) {
            k kVar = this.f85516f;
            if (kVar != null) {
                kVar.a(pVar, obj);
                return;
            } else {
                h(pVar, obj);
                return;
            }
        }
        if (i2 == 4) {
            if (z) {
                this.f85517g.a(pVar, obj);
                return;
            } else {
                h(pVar, obj);
                return;
            }
        }
        if (i2 == 5) {
            this.f85518h.a(pVar, obj);
            return;
        }
        throw new IllegalStateException("Unknown thread mode: " + ((Object) pVar.f85583b.f85565b));
    }

    public void p(Object obj) {
        List<n> a2 = this.f85519i.a(obj.getClass());
        synchronized (this) {
            Iterator<n> iterator2 = a2.iterator2();
            while (iterator2.getHasNext()) {
                q(obj, iterator2.next());
            }
        }
    }

    public final void q(Object obj, n nVar) {
        Class<?> cls = nVar.f85566c;
        p pVar = new p(obj, nVar);
        CopyOnWriteArrayList<p> copyOnWriteArrayList = this.f85511a.get(cls);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            this.f85511a.put(cls, copyOnWriteArrayList);
        } else if (copyOnWriteArrayList.contains(pVar)) {
            throw new EventBusException("Subscriber " + ((Object) obj.getClass()) + " already registered to event " + ((Object) cls));
        }
        int size = copyOnWriteArrayList.size();
        for (int i2 = 0; i2 <= size; i2++) {
            if (i2 == size || nVar.f85567d > copyOnWriteArrayList.get(i2).f85583b.f85567d) {
                copyOnWriteArrayList.add(i2, pVar);
                break;
            }
        }
        List<Class<?>> list = this.f85512b.get(obj);
        if (list == null) {
            list = new ArrayList<>();
            this.f85512b.put(obj, list);
        }
        list.add(cls);
        if (nVar.f85568e) {
            if (!this.f85526p) {
                b(pVar, this.f85513c.get(cls));
                return;
            }
            for (Map.Entry<Class<?>, Object> entry : this.f85513c.entrySet()) {
                if (cls.isAssignableFrom(entry.getKey())) {
                    b(pVar, entry.getValue());
                }
            }
        }
    }

    public synchronized void r(Object obj) {
        List<Class<?>> list = this.f85512b.get(obj);
        if (list != null) {
            Iterator<Class<?>> iterator2 = list.iterator2();
            while (iterator2.getHasNext()) {
                s(obj, iterator2.next());
            }
            this.f85512b.remove(obj);
        } else {
            this.f85528r.a(Level.WARNING, "Subscriber to unregister was not registered before: " + ((Object) obj.getClass()));
        }
    }

    public final void s(Object obj, Class<?> cls) {
        CopyOnWriteArrayList<p> copyOnWriteArrayList = this.f85511a.get(cls);
        if (copyOnWriteArrayList != null) {
            int size = copyOnWriteArrayList.size();
            int i2 = 0;
            while (i2 < size) {
                p pVar = copyOnWriteArrayList.get(i2);
                if (pVar.f85582a == obj) {
                    pVar.f85584c = false;
                    copyOnWriteArrayList.remove(i2);
                    i2--;
                    size--;
                }
                i2++;
            }
        }
    }

    public String toString() {
        return "EventBus[indexCount=" + this.f85527q + ", eventInheritance=" + this.f85526p + NavigationBarInflaterView.SIZE_MOD_END;
    }
}

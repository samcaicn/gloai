package com.volcengine.zeus.service.a;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.volcengine.zeus.Zeus;
import com.volcengine.zeus.log.ZeusLogger;
import com.volcengine.zeus.plugin.Plugin;
import com.volcengine.zeus.plugin.PluginManager;
import glide.a0.a.h;
import glide.a0.a.m;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class a extends h.a {

    /* renamed from: h, reason: collision with root package name */
    public static volatile a f1h;
    public final HashMap<ComponentName, IBinder> b = new HashMap<>();
    public final HashMap<ComponentName, b> c = new HashMap<>();
    public final C0005a<Intent> d = new C0005a<>();
    public final HashMap<ComponentName, glide.a0.a.y.a> e = new HashMap<>();

    /* renamed from: f, reason: collision with root package name */
    public final HashSet<ComponentName> f2f = new HashSet<>();

    /* renamed from: g, reason: collision with root package name */
    public final HashSet<ComponentName> f3g = new HashSet<>();
    public final Handler a = new Handler(Looper.getMainLooper());

    /* renamed from: com.volcengine.zeus.service.a.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class C0005a<T> extends HashMap<m, T> {
        public C0005a() {
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final boolean containsKey(@Nullable Object obj) {
            if (super.containsKey(obj)) {
                return true;
            }
            if (!(obj instanceof m)) {
                return false;
            }
            Iterator<m> it = keySet().iterator();
            while (it.hasNext()) {
                try {
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
                if (it.next().a() == ((m) obj).a()) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        @Nullable
        public final T remove(@Nullable Object obj) {
            m mVar;
            T t2 = (T) super.remove(obj);
            if (t2 != null) {
                return t2;
            }
            Iterator<m> it = keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    mVar = null;
                    break;
                }
                mVar = it.next();
                try {
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
                if (mVar.a() == ((m) obj).a()) {
                    break;
                }
            }
            return (T) super.remove(mVar);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class b extends HashSet<m> {
        public b() {
        }

        @Override // java.util.HashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(@Nullable Object obj) {
            if (super.contains(obj)) {
                return true;
            }
            if (!(obj instanceof m)) {
                return false;
            }
            Iterator<m> it = iterator();
            while (it.hasNext()) {
                try {
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
                if (it.next().a() == ((m) obj).a()) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.HashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(@Nullable Object obj) {
            if (super.remove(obj)) {
                return true;
            }
            m mVar = null;
            Iterator<m> it = iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                m next = it.next();
                try {
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
                if (next.a() == ((m) obj).a()) {
                    mVar = next;
                    break;
                }
            }
            return super.remove(mVar);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class c implements Runnable {
        public final /* synthetic */ Intent a;
        public final /* synthetic */ String b;

        public c(Intent intent, String str) {
            this.a = intent;
            this.b = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            a.this.p(this.a, this.b);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class d implements Runnable {
        public final /* synthetic */ Intent a;

        public d(a aVar, Intent intent) {
            this.a = intent;
        }

        @Override // java.lang.Runnable
        public final void run() {
            a.m().j(this.a.getComponent());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class e implements Runnable {
        public final /* synthetic */ Intent a;
        public final /* synthetic */ m b;
        public final /* synthetic */ String c;

        public e(Intent intent, m mVar, int i2, String str) {
            this.a = intent;
            this.b = mVar;
            this.c = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                a.this.k(this.a, this.b, this.c);
            } catch (RemoteException e) {
                ZeusLogger.errReport(ZeusLogger.TAG_SERVICE, "bindService failed", e);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class f implements Runnable {
        public final /* synthetic */ m a;

        public f(m mVar) {
            this.a = mVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            a.this.n(this.a);
        }
    }

    public static a m() {
        if (f1h == null) {
            synchronized (a.class) {
                if (f1h == null) {
                    f1h = new a();
                }
            }
        }
        return f1h;
    }

    public static glide.a0.a.y.a r(Intent intent, String str) {
        glide.a0.a.y.a s2 = s(intent, str);
        if (s2 != null) {
            s2.onCreate();
        }
        return s2;
    }

    public static glide.a0.a.y.a s(Intent intent, String str) {
        boolean z;
        ComponentName component = intent.getComponent();
        Plugin plugin = PluginManager.getInstance().getPlugin(str);
        try {
            z = Zeus.loadPlugin(str);
        } catch (Exception e2) {
            e = e2;
            z = false;
        }
        try {
            glide.a0.a.y.a aVar = (glide.a0.a.y.a) plugin.mClassLoader.loadClass(component.getClassName()).newInstance();
            aVar.attach(plugin);
            return aVar;
        } catch (Exception e3) {
            e = e3;
            ZeusLogger.errReport(ZeusLogger.TAG_SERVICE, "newServiceInstance failed! loadPlugin = ".concat(String.valueOf(z)), e);
            throw new RuntimeException(e);
        }
    }

    @Override // glide.a0.a.h
    public final ComponentName a(Intent intent, String str) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return p(intent, str);
        }
        this.a.post(new c(intent, str));
        return intent.getComponent();
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return null;
    }

    @Override // glide.a0.a.h
    public final boolean b(Intent intent, String str) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            m().j(intent.getComponent());
            return true;
        }
        this.a.post(new d(this, intent));
        return true;
    }

    @Override // glide.a0.a.h
    public final void c(m mVar) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            n(mVar);
        } else {
            this.a.post(new f(mVar));
        }
    }

    @Override // glide.a0.a.h
    public final boolean d(Intent intent, m mVar, int i2, String str) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return k(intent, mVar, str);
        }
        this.a.post(new e(intent, mVar, i2, str));
        return true;
    }

    public final synchronized boolean j(ComponentName componentName) {
        if (!this.e.containsKey(componentName)) {
            return false;
        }
        this.f3g.add(componentName);
        return o(componentName);
    }

    public final synchronized boolean k(Intent intent, m mVar, String str) {
        ComponentName component = intent.getComponent();
        if (!this.e.containsKey(component)) {
            glide.a0.a.y.a r2 = r(intent, str);
            if (r2 == null) {
                return false;
            }
            this.e.put(component, r2);
        }
        glide.a0.a.y.a aVar = this.e.get(component);
        if (!this.b.containsKey(component)) {
            this.b.put(component, aVar.onBind(intent));
        }
        IBinder iBinder = this.b.get(component);
        if (iBinder != null) {
            if (this.c.containsKey(component)) {
                if (!this.c.get(component).contains(mVar)) {
                    this.c.get(component).add(mVar);
                    this.d.put(mVar, intent);
                    mVar.e(component, iBinder);
                }
            } else {
                b bVar = new b();
                bVar.add(mVar);
                this.c.put(component, bVar);
                this.d.put(mVar, intent);
                mVar.e(component, iBinder);
            }
        }
        return true;
    }

    public final synchronized void n(m mVar) {
        for (ComponentName componentName : this.c.keySet()) {
            b bVar = this.c.get(componentName);
            if (bVar.contains(mVar)) {
                bVar.remove(mVar);
                Intent remove = this.d.remove(mVar);
                if (bVar.size() == 0) {
                    this.c.remove(componentName);
                    glide.a0.a.y.a aVar = this.e.get(componentName);
                    if (aVar != null) {
                        aVar.onUnbind(remove);
                    }
                }
                o(componentName);
                return;
            }
        }
    }

    public final boolean o(ComponentName componentName) {
        if (!this.f2f.contains(componentName)) {
            if (this.c.get(componentName) != null) {
                return false;
            }
            q(componentName);
            return true;
        }
        if (!this.f3g.contains(componentName) || this.c.containsKey(componentName)) {
            return false;
        }
        q(componentName);
        return true;
    }

    public final synchronized ComponentName p(Intent intent, String str) {
        ComponentName component = intent.getComponent();
        if (!this.e.containsKey(component)) {
            glide.a0.a.y.a r2 = r(intent, str);
            if (r2 == null) {
                return component;
            }
            this.e.put(component, r2);
            this.f2f.add(component);
        }
        glide.a0.a.y.a aVar = this.e.get(component);
        if (aVar != null) {
            aVar.onStartCommand(intent, 0, 0);
        }
        return component;
    }

    public final void q(ComponentName componentName) {
        glide.a0.a.y.a remove = this.e.remove(componentName);
        this.f3g.remove(componentName);
        this.b.remove(componentName);
        this.f2f.remove(componentName);
        if (remove != null) {
            remove.onDestroy();
        }
    }
}

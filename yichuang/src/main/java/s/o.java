package s;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import s.e;
import s.h;

/* compiled from: Platform.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class o {
    public static final o b = e();
    public final boolean a;

    /* compiled from: Platform.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class a extends o {

        /* compiled from: Platform.java */
        /* renamed from: s.o$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
        public static class ExecutorC0059a implements Executor {
            public final Handler a = new Handler(Looper.getMainLooper());

            @Override // java.util.concurrent.Executor
            public void execute(Runnable runnable) {
                this.a.post(runnable);
            }
        }

        public a() {
            super(Build.VERSION.SDK_INT >= 24);
        }

        @Override // s.o
        public Executor b() {
            return new ExecutorC0059a();
        }
    }

    public o(boolean z) {
        this.a = z;
    }

    public static o e() {
        try {
            Class.forName("android.os.Build");
            if (Build.VERSION.SDK_INT != 0) {
                return new a();
            }
        } catch (ClassNotFoundException unused) {
        }
        return new o(true);
    }

    public static o f() {
        return b;
    }

    public List<? extends e.a> a(@Nullable Executor executor) {
        i iVar = new i(executor);
        return this.a ? Arrays.asList(g.a, iVar) : Collections.singletonList(iVar);
    }

    @Nullable
    public Executor b() {
        return null;
    }

    public List<? extends h.a> c() {
        if (this.a) {
            return Collections.singletonList(m.a);
        }
        return Collections.emptyList();
    }

    public int d() {
        return this.a ? 1 : 0;
    }

    @Nullable
    public Object g(Method method, Class<?> cls, Object obj, @Nullable Object... objArr) {
        Constructor declaredConstructor = MethodHandles.Lookup.class.getDeclaredConstructor(Class.class, Integer.TYPE);
        declaredConstructor.setAccessible(true);
        return ((MethodHandles.Lookup) declaredConstructor.newInstance(cls, -1)).unreflectSpecial(method, cls).bindTo(obj).invokeWithArguments(objArr);
    }

    public boolean h(Method method) {
        return this.a && method.isDefault();
    }
}

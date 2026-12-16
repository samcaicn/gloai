package q.e.e;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Queue;
import org.slf4j.helpers.NOPLogger;

/* compiled from: SubstituteLogger.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class d implements q.e.b {
    public final String a;
    public volatile q.e.b b;
    public Boolean c;
    public Method d;
    public q.e.d.a e;

    /* renamed from: f, reason: collision with root package name */
    public Queue<q.e.d.c> f612f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f613g;

    public d(String str, Queue<q.e.d.c> queue, boolean z) {
        this.a = str;
        this.f612f = queue;
        this.f613g = z;
    }

    public q.e.b b() {
        if (this.b != null) {
            return this.b;
        }
        if (this.f613g) {
            return NOPLogger.NOP_LOGGER;
        }
        return c();
    }

    public final q.e.b c() {
        if (this.e == null) {
            this.e = new q.e.d.a(this, this.f612f);
        }
        return this.e;
    }

    public boolean d() {
        Boolean bool = this.c;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            this.d = this.b.getClass().getMethod("log", q.e.d.b.class);
            this.c = Boolean.TRUE;
        } catch (NoSuchMethodException unused) {
            this.c = Boolean.FALSE;
        }
        return this.c.booleanValue();
    }

    @Override // q.e.b
    public void debug(String str) {
        b().debug(str);
    }

    public boolean e() {
        return this.b instanceof NOPLogger;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && d.class == obj.getClass() && this.a.equals(((d) obj).a);
    }

    @Override // q.e.b
    public void error(String str) {
        b().error(str);
    }

    public boolean f() {
        return this.b == null;
    }

    public void g(q.e.d.b bVar) {
        if (d()) {
            try {
                this.d.invoke(this.b, bVar);
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused) {
            }
        }
    }

    @Override // q.e.b
    public String getName() {
        return this.a;
    }

    public void h(q.e.b bVar) {
        this.b = bVar;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @Override // q.e.b
    public void info(String str) {
        b().info(str);
    }

    @Override // q.e.b
    public boolean isDebugEnabled() {
        return b().isDebugEnabled();
    }

    @Override // q.e.b
    public boolean isErrorEnabled() {
        return b().isErrorEnabled();
    }

    @Override // q.e.b
    public boolean isInfoEnabled() {
        return b().isInfoEnabled();
    }

    @Override // q.e.b
    public boolean isTraceEnabled() {
        return b().isTraceEnabled();
    }

    @Override // q.e.b
    public boolean isWarnEnabled() {
        return b().isWarnEnabled();
    }

    @Override // q.e.b
    public void trace(String str) {
        b().trace(str);
    }

    @Override // q.e.b
    public void warn(String str) {
        b().warn(str);
    }

    @Override // q.e.b
    public void debug(String str, Object obj) {
        b().debug(str, obj);
    }

    @Override // q.e.b
    public void error(String str, Object obj) {
        b().error(str, obj);
    }

    @Override // q.e.b
    public void info(String str, Object obj) {
        b().info(str, obj);
    }

    @Override // q.e.b
    public void trace(String str, Object obj) {
        b().trace(str, obj);
    }

    @Override // q.e.b
    public void warn(String str, Object obj) {
        b().warn(str, obj);
    }

    @Override // q.e.b
    public void debug(String str, Object obj, Object obj2) {
        b().debug(str, obj, obj2);
    }

    @Override // q.e.b
    public void error(String str, Object obj, Object obj2) {
        b().error(str, obj, obj2);
    }

    @Override // q.e.b
    public void info(String str, Object obj, Object obj2) {
        b().info(str, obj, obj2);
    }

    @Override // q.e.b
    public void trace(String str, Object obj, Object obj2) {
        b().trace(str, obj, obj2);
    }

    @Override // q.e.b
    public void warn(String str, Object obj, Object obj2) {
        b().warn(str, obj, obj2);
    }

    @Override // q.e.b
    public void debug(String str, Object... objArr) {
        b().debug(str, objArr);
    }

    @Override // q.e.b
    public void error(String str, Object... objArr) {
        b().error(str, objArr);
    }

    @Override // q.e.b
    public void info(String str, Object... objArr) {
        b().info(str, objArr);
    }

    @Override // q.e.b
    public void trace(String str, Object... objArr) {
        b().trace(str, objArr);
    }

    @Override // q.e.b
    public void warn(String str, Object... objArr) {
        b().warn(str, objArr);
    }

    @Override // q.e.b
    public void debug(String str, Throwable th) {
        b().debug(str, th);
    }

    @Override // q.e.b
    public void error(String str, Throwable th) {
        b().error(str, th);
    }

    @Override // q.e.b
    public void info(String str, Throwable th) {
        b().info(str, th);
    }

    @Override // q.e.b
    public void trace(String str, Throwable th) {
        b().trace(str, th);
    }

    @Override // q.e.b
    public void warn(String str, Throwable th) {
        b().warn(str, th);
    }
}

package q.e.d;

import java.util.Queue;
import org.slf4j.Marker;
import org.slf4j.event.Level;
import q.e.e.d;

/* compiled from: EventRecodingLogger.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class a implements q.e.b {
    public String a;
    public d b;
    public Queue<c> c;

    public a(d dVar, Queue<c> queue) {
        this.b = dVar;
        this.a = dVar.getName();
        this.c = queue;
    }

    public final void b(Level level, String str, Object[] objArr, Throwable th) {
        c(level, null, str, objArr, th);
    }

    public final void c(Level level, Marker marker, String str, Object[] objArr, Throwable th) {
        c cVar = new c();
        cVar.i(System.currentTimeMillis());
        cVar.c(level);
        cVar.d(this.b);
        cVar.e(this.a);
        cVar.f(str);
        cVar.b(objArr);
        cVar.h(th);
        cVar.g(Thread.currentThread().getName());
        this.c.add(cVar);
    }

    @Override // q.e.b
    public void debug(String str) {
        b(Level.TRACE, str, null, null);
    }

    @Override // q.e.b
    public void error(String str) {
        b(Level.ERROR, str, null, null);
    }

    @Override // q.e.b
    public String getName() {
        return this.a;
    }

    @Override // q.e.b
    public void info(String str) {
        b(Level.INFO, str, null, null);
    }

    @Override // q.e.b
    public boolean isDebugEnabled() {
        return true;
    }

    @Override // q.e.b
    public boolean isErrorEnabled() {
        return true;
    }

    @Override // q.e.b
    public boolean isInfoEnabled() {
        return true;
    }

    @Override // q.e.b
    public boolean isTraceEnabled() {
        return true;
    }

    @Override // q.e.b
    public boolean isWarnEnabled() {
        return true;
    }

    @Override // q.e.b
    public void trace(String str) {
        b(Level.TRACE, str, null, null);
    }

    @Override // q.e.b
    public void warn(String str) {
        b(Level.WARN, str, null, null);
    }

    @Override // q.e.b
    public void debug(String str, Object obj) {
        b(Level.DEBUG, str, new Object[]{obj}, null);
    }

    @Override // q.e.b
    public void error(String str, Object obj) {
        b(Level.ERROR, str, new Object[]{obj}, null);
    }

    @Override // q.e.b
    public void info(String str, Object obj) {
        b(Level.INFO, str, new Object[]{obj}, null);
    }

    @Override // q.e.b
    public void trace(String str, Object obj) {
        b(Level.TRACE, str, new Object[]{obj}, null);
    }

    @Override // q.e.b
    public void warn(String str, Object obj) {
        b(Level.WARN, str, new Object[]{obj}, null);
    }

    @Override // q.e.b
    public void debug(String str, Object obj, Object obj2) {
        b(Level.DEBUG, str, new Object[]{obj, obj2}, null);
    }

    @Override // q.e.b
    public void error(String str, Object obj, Object obj2) {
        b(Level.ERROR, str, new Object[]{obj, obj2}, null);
    }

    @Override // q.e.b
    public void info(String str, Object obj, Object obj2) {
        b(Level.INFO, str, new Object[]{obj, obj2}, null);
    }

    @Override // q.e.b
    public void trace(String str, Object obj, Object obj2) {
        b(Level.TRACE, str, new Object[]{obj, obj2}, null);
    }

    @Override // q.e.b
    public void warn(String str, Object obj, Object obj2) {
        b(Level.WARN, str, new Object[]{obj, obj2}, null);
    }

    @Override // q.e.b
    public void debug(String str, Object... objArr) {
        b(Level.DEBUG, str, objArr, null);
    }

    @Override // q.e.b
    public void error(String str, Object... objArr) {
        b(Level.ERROR, str, objArr, null);
    }

    @Override // q.e.b
    public void info(String str, Object... objArr) {
        b(Level.INFO, str, objArr, null);
    }

    @Override // q.e.b
    public void trace(String str, Object... objArr) {
        b(Level.TRACE, str, objArr, null);
    }

    @Override // q.e.b
    public void warn(String str, Object... objArr) {
        b(Level.WARN, str, objArr, null);
    }

    @Override // q.e.b
    public void debug(String str, Throwable th) {
        b(Level.DEBUG, str, null, th);
    }

    @Override // q.e.b
    public void error(String str, Throwable th) {
        b(Level.ERROR, str, null, th);
    }

    @Override // q.e.b
    public void info(String str, Throwable th) {
        b(Level.INFO, str, null, th);
    }

    @Override // q.e.b
    public void trace(String str, Throwable th) {
        b(Level.TRACE, str, null, th);
    }

    @Override // q.e.b
    public void warn(String str, Throwable th) {
        b(Level.WARN, str, null, th);
    }
}

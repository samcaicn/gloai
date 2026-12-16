package WV;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class YW {
    public final Unsafe a;

    public YW(Unsafe unsafe) {
        this.a = unsafe;
    }

    public final int a(Class cls) {
        return this.a.arrayBaseOffset(cls);
    }

    public final int b(Class cls) {
        return this.a.arrayIndexScale(cls);
    }

    public abstract void c(long j, byte[] bArr, long j2, long j3);

    public abstract boolean d(long j, Object obj);

    public abstract byte e(long j);

    public abstract double f(long j, Object obj);

    public abstract float g(long j, Object obj);

    public final int h(long j, Object obj) {
        return this.a.getInt(obj, j);
    }

    public final long i(long j, Object obj) {
        return this.a.getLong(obj, j);
    }

    public final Object j(long j, Object obj) {
        return this.a.getObject(obj, j);
    }

    public final long k(Field field) {
        return this.a.objectFieldOffset(field);
    }

    public abstract void l(Object obj, long j, boolean z);

    public abstract void m(Object obj, long j, byte b);

    public abstract void n(Object obj, long j, double d);

    public abstract void o(float f, long j, Object obj);

    public final void p(int i, long j, Object obj) {
        this.a.putInt(obj, j, i);
    }

    public final void q(Object obj, long j, long j2) {
        this.a.putLong(obj, j, j2);
    }

    public final void r(Object obj, long j, Object obj2) {
        this.a.putObject(obj, j, obj2);
    }
}

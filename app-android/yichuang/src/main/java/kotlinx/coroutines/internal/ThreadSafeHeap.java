package kotlinx.coroutines.internal;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.Comparable;
import java.util.Arrays;
import kotlin.Metadata;
import kotlinx.coroutines.ac;
import kotlinx.coroutines.internal.ThreadSafeHeapNode;

/* compiled from: ThreadSafeHeap.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0002\u0018\u0002\b\u0017\u0018\u0000*\u0012\b\u0000\u0010\u0003*\u00020\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u000602j\u0002`3B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00028\u0000H\u0001¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00028\u0000¢\u0006\u0004\b\n\u0010\tJ.\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00028\u00002\u0014\u0010\r\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\f0\u000bH\u0086\b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0005J\u0011\u0010\u0011\u001a\u0004\u0018\u00018\u0000H\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00028\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00028\u00002\u0006\u0010\u001a\u001a\u00020\u0019H\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ&\u0010\u001e\u001a\u0004\u0018\u00018\u00002\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\f0\u000bH\u0086\b¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b \u0010\u0012J\u0018\u0010\"\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u0019H\u0082\u0010¢\u0006\u0004\b\"\u0010#J\u0018\u0010$\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u0019H\u0082\u0010¢\u0006\u0004\b$\u0010#J\u001f\u0010&\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u00192\u0006\u0010%\u001a\u00020\u0019H\u0002¢\u0006\u0004\b&\u0010'R \u0010(\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0013\u0010*\u001a\u00020\f8F@\u0006¢\u0006\u0006\u001a\u0004\b*\u0010+R$\u00100\u001a\u00020\u00192\u0006\u0010,\u001a\u00020\u00198F@BX\u0086\u000e¢\u0006\f\u001a\u0004\b-\u0010.\"\u0004\b/\u0010#¨\u00061"}, d2 = {"Lkotlinx/coroutines/internal/ThreadSafeHeap;", "Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "", "T", "<init>", "()V", "node", "", "addImpl", "(Lkotlinx/coroutines/internal/ThreadSafeHeapNode;)V", "addLast", "Lkotlin/Function1;", "", "cond", "addLastIf", "(Lkotlinx/coroutines/internal/ThreadSafeHeapNode;Lkotlin/jvm/functions/Function1;)Z", "clear", "firstImpl", "()Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "peek", "", "realloc", "()[Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "remove", "(Lkotlinx/coroutines/internal/ThreadSafeHeapNode;)Z", "", "index", "removeAtImpl", "(I)Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "predicate", "removeFirstIf", "(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "removeFirstOrNull", "i", "siftDownFrom", "(I)V", "siftUpFrom", "j", "swap", "(II)V", "a", "[Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "isEmpty", "()Z", "value", "getSize", "()I", "setSize", "size", "kotlinx-coroutines-core", "", "Lkotlinx/coroutines/internal/SynchronizedObject;"}, k = 1, mv = {1, 1, 16})
/* renamed from: kotlinx.coroutines.internal.x, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class ThreadSafeHeap<T extends ThreadSafeHeapNode & Comparable<? super T>> {
    private volatile int _size = 0;
    private T[] a;

    /* renamed from: a, reason: from getter */
    public final int get_size() {
        return this._size;
    }

    private final void b(int i) {
        this._size = i;
    }

    public final boolean b() {
        return get_size() == 0;
    }

    public final T e() {
        T[] tArr = this.a;
        if (tArr != null) {
            return tArr[0];
        }
        return null;
    }

    public final T a(int i) {
        if (ac.a()) {
            if (!(get_size() > 0)) {
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new AssertionError(), Throwable.class, "com.byted.broadcast.lite"));
            }
        }
        T[] tArr = this.a;
        if (tArr == null) {
            kotlin.jvm.internal.l.a();
        }
        b(get_size() - 1);
        if (i < get_size()) {
            a(i, get_size());
            int i2 = (i - 1) / 2;
            if (i > 0) {
                Object obj = tArr[i];
                if (obj == null) {
                    kotlin.jvm.internal.l.a();
                }
                Comparable comparable = (Comparable) ZeusTransformUtils.preCheckCast(obj, Comparable.class, "com.byted.broadcast.lite");
                Object obj2 = tArr[i2];
                if (obj2 == null) {
                    kotlin.jvm.internal.l.a();
                }
                if (comparable.compareTo(obj2) < 0) {
                    a(i, i2);
                    c(i2);
                }
            }
            d(i);
        }
        T t = (T) tArr[get_size()];
        if (t == null) {
            kotlin.jvm.internal.l.a();
        }
        if (ac.a()) {
            if (!(t.b() == ((ThreadSafeHeap) ZeusTransformUtils.preCheckCast(this, ThreadSafeHeap.class, "com.byted.broadcast.lite")))) {
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new AssertionError(), Throwable.class, "com.byted.broadcast.lite"));
            }
        }
        t.a((ThreadSafeHeap) ZeusTransformUtils.preCheckCast(null, ThreadSafeHeap.class, "com.byted.broadcast.lite"));
        t.a(-1);
        tArr[get_size()] = (ThreadSafeHeapNode) ZeusTransformUtils.preCheckCast(null, ThreadSafeHeapNode.class, "com.byted.broadcast.lite");
        return t;
    }

    public final void b(T t) {
        ThreadSafeHeapNode threadSafeHeapNode = (ThreadSafeHeapNode) ZeusTransformUtils.wrapperContextForParams(t, ThreadSafeHeapNode.class, "com.byted.broadcast.lite");
        if (ac.a()) {
            if (!(threadSafeHeapNode.b() == null)) {
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new AssertionError(), Throwable.class, "com.byted.broadcast.lite"));
            }
        }
        threadSafeHeapNode.a((ThreadSafeHeap<?>) ZeusTransformUtils.preCheckCast(this, ThreadSafeHeap.class, "com.byted.broadcast.lite"));
        ThreadSafeHeapNode[] threadSafeHeapNodeArr = (T[]) f();
        int i = get_size();
        b(i + 1);
        threadSafeHeapNodeArr[i] = threadSafeHeapNode;
        threadSafeHeapNode.a(i);
        c(i);
    }

    private final void c(int i) {
        while (i > 0) {
            T[] tArr = this.a;
            if (tArr == null) {
                kotlin.jvm.internal.l.a();
            }
            int i2 = (i - 1) / 2;
            T t = tArr[i2];
            if (t == null) {
                kotlin.jvm.internal.l.a();
            }
            Comparable comparable = (Comparable) ZeusTransformUtils.preCheckCast(t, Comparable.class, "com.byted.broadcast.lite");
            T t2 = tArr[i];
            if (t2 == null) {
                kotlin.jvm.internal.l.a();
            }
            if (comparable.compareTo(t2) <= 0) {
                return;
            }
            a(i, i2);
            i = i2;
        }
    }

    private final void d(int i) {
        while (true) {
            int i2 = (i * 2) + 1;
            if (i2 >= get_size()) {
                return;
            }
            T[] tArr = this.a;
            if (tArr == null) {
                kotlin.jvm.internal.l.a();
            }
            int i3 = i2 + 1;
            if (i3 < get_size()) {
                T t = tArr[i3];
                if (t == null) {
                    kotlin.jvm.internal.l.a();
                }
                Comparable comparable = (Comparable) ZeusTransformUtils.preCheckCast(t, Comparable.class, "com.byted.broadcast.lite");
                T t2 = tArr[i2];
                if (t2 == null) {
                    kotlin.jvm.internal.l.a();
                }
                if (comparable.compareTo(t2) < 0) {
                    i2 = i3;
                }
            }
            T t3 = tArr[i];
            if (t3 == null) {
                kotlin.jvm.internal.l.a();
            }
            Comparable comparable2 = (Comparable) ZeusTransformUtils.preCheckCast(t3, Comparable.class, "com.byted.broadcast.lite");
            T t4 = tArr[i2];
            if (t4 == null) {
                kotlin.jvm.internal.l.a();
            }
            if (comparable2.compareTo(t4) <= 0) {
                return;
            }
            a(i, i2);
            i = i2;
        }
    }

    private final T[] f() {
        T[] tArr = this.a;
        if (tArr == null) {
            T[] tArr2 = (T[]) new ThreadSafeHeapNode[4];
            this.a = tArr2;
            return tArr2;
        }
        if (get_size() < tArr.length) {
            return tArr;
        }
        Object[] copyOf = Arrays.copyOf(tArr, get_size() * 2);
        kotlin.jvm.internal.l.b(copyOf, "java.util.Arrays.copyOf(this, newSize)");
        T[] tArr3 = (T[]) ((ThreadSafeHeapNode[]) copyOf);
        this.a = tArr3;
        return tArr3;
    }

    private final void a(int i, int i2) {
        T[] tArr = this.a;
        if (tArr == null) {
            kotlin.jvm.internal.l.a();
        }
        T t = tArr[i2];
        if (t == null) {
            kotlin.jvm.internal.l.a();
        }
        T t2 = tArr[i];
        if (t2 == null) {
            kotlin.jvm.internal.l.a();
        }
        tArr[i] = t;
        tArr[i2] = t2;
        t.a(i);
        t2.a(i2);
    }

    public final T c() {
        T e2;
        synchronized (this) {
            e2 = e();
        }
        return e2;
    }

    public final T d() {
        T a;
        synchronized (this) {
            a = get_size() > 0 ? a(0) : null;
        }
        return a;
    }

    public final boolean a(T t) {
        boolean z;
        ThreadSafeHeapNode threadSafeHeapNode = (ThreadSafeHeapNode) ZeusTransformUtils.wrapperContextForParams(t, ThreadSafeHeapNode.class, "com.byted.broadcast.lite");
        synchronized (this) {
            z = true;
            if (threadSafeHeapNode.b() == null) {
                z = false;
            } else {
                int c = threadSafeHeapNode.c();
                if (ac.a()) {
                    if (!(c >= 0)) {
                        throw ((Throwable) ZeusTransformUtils.preCheckCast(new AssertionError(), Throwable.class, "com.byted.broadcast.lite"));
                    }
                }
                a(c);
            }
        }
        return z;
    }
}

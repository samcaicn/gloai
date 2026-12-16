package kotlinx.coroutines.internal;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.TypeCastException;
import kotlin.ab;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CopyableThrowable;

/* compiled from: ExceptionsConstuctor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u001a*\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0006j\u0004\u0018\u0001`\u00072\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\fH\u0002\u001a1\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0006j\u0002`\u00072\u0014\b\u0004\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0006H\u0082\b\u001a!\u0010\u000f\u001a\u0004\u0018\u0001H\u0010\"\b\b\u0000\u0010\u0010*\u00020\u00052\u0006\u0010\u0011\u001a\u0002H\u0010H\u0000¢\u0006\u0002\u0010\u0012\u001a\u001b\u0010\u0013\u001a\u00020\t*\u0006\u0012\u0002\b\u00030\u00042\b\b\u0002\u0010\u0014\u001a\u00020\tH\u0082\u0010\u001a\u0018\u0010\u0015\u001a\u00020\t*\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0016\u001a\u00020\tH\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"4\u0010\u0002\u001a(\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0006j\u0002`\u00070\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000*(\b\u0002\u0010\u0017\"\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00062\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0006¨\u0006\u0018"}, d2 = {"cacheLock", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "exceptionCtors", "Ljava/util/WeakHashMap;", "Ljava/lang/Class;", "", "Lkotlin/Function1;", "Lkotlinx/coroutines/internal/Ctor;", "throwableFields", "", "createConstructor", "constructor", "Ljava/lang/reflect/Constructor;", "safeCtor", "block", "tryCopyException", "E", "exception", "(Ljava/lang/Throwable;)Ljava/lang/Throwable;", "fieldsCount", "accumulator", "fieldsCountOrDefault", "defaultValue", "Ctor", "kotlinx-coroutines-core"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class d {
    private static final int a = a(Throwable.class, -1);
    private static final ReentrantReadWriteLock b = new ReentrantReadWriteLock();
    private static final WeakHashMap<Class<? extends Throwable>, Function1<Throwable, Throwable>> c = new WeakHashMap<>();

    /* compiled from: ExceptionsConstuctor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "E", "", "it", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static final class f extends Lambda implements Function1 {
        public static final f a = new f();

        f() {
            super(1);
        }

        public final Void a(Throwable th) {
            return null;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Object invoke(Object obj) {
            return a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: ExceptionsConstuctor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "E", "", "it", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static final class g extends Lambda implements Function1 {
        public static final g a = new g();

        g() {
            super(1);
        }

        public final Void a(Throwable th) {
            return null;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Object invoke(Object obj) {
            return a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    public static final <E extends Throwable> E a(E e2) {
        Object f2;
        ReentrantReadWriteLock.ReadLock readLock;
        int readHoldCount;
        ReentrantReadWriteLock.WriteLock writeLock;
        if (ZeusTransformUtils.instanceOf(e2, CopyableThrowable.class)) {
            try {
                Result.a aVar = Result.a;
                f2 = Result.f(((CopyableThrowable) ZeusTransformUtils.preCheckCast(e2, CopyableThrowable.class, "com.byted.broadcast.lite")).a());
            } catch (Throwable th) {
                Result.a aVar2 = Result.a;
                f2 = Result.f(kotlin.p.a(th));
            }
            return (E) ZeusTransformUtils.preCheckCast(Result.b(f2) ? null : f2, Throwable.class, "com.byted.broadcast.lite");
        }
        ReentrantReadWriteLock reentrantReadWriteLock = b;
        ReentrantReadWriteLock.ReadLock readLock2 = reentrantReadWriteLock.readLock();
        readLock2.lock();
        try {
            Function1 function1 = (Function1) ZeusTransformUtils.preCheckCast(c.get(e2.getClass()), Function1.class, "com.byted.broadcast.lite");
            if (function1 != null) {
                return (E) ZeusTransformUtils.preCheckCast(function1.invoke(e2), Throwable.class, "com.byted.broadcast.lite");
            }
            int i = 0;
            if (a != a(e2.getClass(), 0)) {
                readLock = reentrantReadWriteLock.readLock();
                readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
                for (int i2 = 0; i2 < readHoldCount; i2++) {
                    readLock.unlock();
                }
                writeLock = reentrantReadWriteLock.writeLock();
                writeLock.lock();
                try {
                    ((Map) ZeusTransformUtils.preCheckCast(c, Map.class, "com.byted.broadcast.lite")).put(e2.getClass(), f.a);
                    ab abVar = ab.a;
                    return null;
                } finally {
                    while (i < readHoldCount) {
                        readLock.lock();
                        i++;
                    }
                    writeLock.unlock();
                }
            }
            Function1<Throwable, Throwable> function12 = (Function1) ZeusTransformUtils.preCheckCast(null, Function1.class, "com.byted.broadcast.lite");
            Iterator it = kotlin.collections.j.c(e2.getClass().getConstructors(), (Comparator) ZeusTransformUtils.preCheckCast(new e(), Comparator.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext() && (function12 = a((Constructor<?>) ZeusTransformUtils.preCheckCast(it.next(), Constructor.class, "com.byted.broadcast.lite"))) == null) {
            }
            ReentrantReadWriteLock reentrantReadWriteLock2 = b;
            readLock = reentrantReadWriteLock2.readLock();
            readHoldCount = reentrantReadWriteLock2.getWriteHoldCount() == 0 ? reentrantReadWriteLock2.getReadHoldCount() : 0;
            for (int i3 = 0; i3 < readHoldCount; i3++) {
                readLock.unlock();
            }
            writeLock = reentrantReadWriteLock2.writeLock();
            writeLock.lock();
            try {
                ((Map) ZeusTransformUtils.preCheckCast(c, Map.class, "com.byted.broadcast.lite")).put(e2.getClass(), function12 != null ? function12 : (Function1) ZeusTransformUtils.preCheckCast(g.a, Function1.class, "com.byted.broadcast.lite"));
                ab abVar2 = ab.a;
                while (i < readHoldCount) {
                    readLock.lock();
                    i++;
                }
                writeLock.unlock();
                if (function12 != null) {
                    return (E) ZeusTransformUtils.preCheckCast(function12.invoke(e2), Throwable.class, "com.byted.broadcast.lite");
                }
                return null;
            } finally {
                while (i < readHoldCount) {
                    readLock.lock();
                    i++;
                }
                writeLock.unlock();
            }
        } finally {
            readLock2.unlock();
        }
    }

    private static final Function1<Throwable, Throwable> a(Constructor<?> constructor) {
        Class<?>[] parameterTypes = constructor.getParameterTypes();
        int length = parameterTypes.length;
        if (length == 0) {
            return (Function1) ZeusTransformUtils.preCheckCast(new C0077d(constructor), Function1.class, "com.byted.broadcast.lite");
        }
        if (length != 1) {
            if (length == 2 && kotlin.jvm.internal.l.a(parameterTypes[0], String.class) && kotlin.jvm.internal.l.a(parameterTypes[1], Throwable.class)) {
                return (Function1) ZeusTransformUtils.preCheckCast(new a(constructor), Function1.class, "com.byted.broadcast.lite");
            }
            return null;
        }
        Class<?> cls = parameterTypes[0];
        if (!kotlin.jvm.internal.l.a(cls, Throwable.class)) {
            if (kotlin.jvm.internal.l.a(cls, String.class)) {
                return (Function1) ZeusTransformUtils.preCheckCast(new c(constructor), Function1.class, "com.byted.broadcast.lite");
            }
            return null;
        }
        return (Function1) ZeusTransformUtils.preCheckCast(new b(constructor), Function1.class, "com.byted.broadcast.lite");
    }

    /* compiled from: ExceptionsConstuctor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0003¨\u0006\u0004"}, d2 = {"<anonymous>", "", "e", "invoke", "kotlinx/coroutines/internal/ExceptionsConstuctorKt$safeCtor$1"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a extends Lambda implements Function1<Throwable, Throwable> {
        final /* synthetic */ Constructor a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Constructor constructor) {
            super(1);
            this.a = constructor;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Throwable invoke(Throwable th) {
            return a((Throwable) ZeusTransformUtils.preCheckCast(th, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final Throwable a(Throwable th) {
            Object f2;
            Object newInstance;
            try {
                Result.a aVar = Result.a;
                newInstance = this.a.newInstance(th.getMessage(), th);
            } catch (Throwable th2) {
                Result.a aVar2 = Result.a;
                f2 = Result.f(kotlin.p.a(th2));
            }
            if (newInstance != null) {
                f2 = Result.f((Throwable) ZeusTransformUtils.preCheckCast(newInstance, Throwable.class, "com.byted.broadcast.lite"));
                if (Result.b(f2)) {
                    f2 = null;
                }
                return (Throwable) ZeusTransformUtils.preCheckCast(f2, Throwable.class, "com.byted.broadcast.lite");
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Throwable");
        }
    }

    /* compiled from: ExceptionsConstuctor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0003¨\u0006\u0004"}, d2 = {"<anonymous>", "", "e", "invoke", "kotlinx/coroutines/internal/ExceptionsConstuctorKt$safeCtor$1"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class b extends Lambda implements Function1<Throwable, Throwable> {
        final /* synthetic */ Constructor a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Constructor constructor) {
            super(1);
            this.a = constructor;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Throwable invoke(Throwable th) {
            return a((Throwable) ZeusTransformUtils.preCheckCast(th, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final Throwable a(Throwable th) {
            Object f2;
            Object newInstance;
            try {
                Result.a aVar = Result.a;
                newInstance = this.a.newInstance(th);
            } catch (Throwable th2) {
                Result.a aVar2 = Result.a;
                f2 = Result.f(kotlin.p.a(th2));
            }
            if (newInstance != null) {
                f2 = Result.f((Throwable) ZeusTransformUtils.preCheckCast(newInstance, Throwable.class, "com.byted.broadcast.lite"));
                if (Result.b(f2)) {
                    f2 = null;
                }
                return (Throwable) ZeusTransformUtils.preCheckCast(f2, Throwable.class, "com.byted.broadcast.lite");
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Throwable");
        }
    }

    /* compiled from: ExceptionsConstuctor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0003¨\u0006\u0004"}, d2 = {"<anonymous>", "", "e", "invoke", "kotlinx/coroutines/internal/ExceptionsConstuctorKt$safeCtor$1"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class c extends Lambda implements Function1<Throwable, Throwable> {
        final /* synthetic */ Constructor a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Constructor constructor) {
            super(1);
            this.a = constructor;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Throwable invoke(Throwable th) {
            return a((Throwable) ZeusTransformUtils.preCheckCast(th, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final Throwable a(Throwable th) {
            Object f2;
            Object newInstance;
            try {
                Result.a aVar = Result.a;
                newInstance = this.a.newInstance(th.getMessage());
            } catch (Throwable th2) {
                Result.a aVar2 = Result.a;
                f2 = Result.f(kotlin.p.a(th2));
            }
            if (newInstance != null) {
                Throwable th3 = (Throwable) ZeusTransformUtils.preCheckCast(newInstance, Throwable.class, "com.byted.broadcast.lite");
                th3.initCause(th);
                f2 = Result.f(th3);
                if (Result.b(f2)) {
                    f2 = null;
                }
                return (Throwable) ZeusTransformUtils.preCheckCast(f2, Throwable.class, "com.byted.broadcast.lite");
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Throwable");
        }
    }

    /* compiled from: ExceptionsConstuctor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0003¨\u0006\u0004"}, d2 = {"<anonymous>", "", "e", "invoke", "kotlinx/coroutines/internal/ExceptionsConstuctorKt$safeCtor$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: kotlinx.coroutines.internal.d$d, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class C0077d extends Lambda implements Function1<Throwable, Throwable> {
        final /* synthetic */ Constructor a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0077d(Constructor constructor) {
            super(1);
            this.a = constructor;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Throwable invoke(Throwable th) {
            return a((Throwable) ZeusTransformUtils.preCheckCast(th, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final Throwable a(Throwable th) {
            Object f2;
            Object newInstance;
            try {
                Result.a aVar = Result.a;
                newInstance = this.a.newInstance(new Object[0]);
            } catch (Throwable th2) {
                Result.a aVar2 = Result.a;
                f2 = Result.f(kotlin.p.a(th2));
            }
            if (newInstance != null) {
                Throwable th3 = (Throwable) ZeusTransformUtils.preCheckCast(newInstance, Throwable.class, "com.byted.broadcast.lite");
                th3.initCause(th);
                f2 = Result.f(th3);
                if (Result.b(f2)) {
                    f2 = null;
                }
                return (Throwable) ZeusTransformUtils.preCheckCast(f2, Throwable.class, "com.byted.broadcast.lite");
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Throwable");
        }
    }

    private static final int a(Class<?> cls, int i) {
        Object f2;
        JvmClassMappingKt.getKotlinClass(cls);
        try {
            Result.a aVar = Result.a;
            f2 = Result.f(Integer.valueOf(a(cls, 0, 1, null)));
        } catch (Throwable th) {
            Result.a aVar2 = Result.a;
            f2 = Result.f(kotlin.p.a(th));
        }
        Integer valueOf = Integer.valueOf(i);
        if (Result.b(f2)) {
            f2 = valueOf;
        }
        return ((Number) ZeusTransformUtils.preCheckCast(f2, Number.class, "com.byted.broadcast.lite")).intValue();
    }

    static /* synthetic */ int a(Class cls, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return b(cls, i);
    }

    private static final int b(Class<?> cls, int i) {
        do {
            int length = cls.getDeclaredFields().length;
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3++) {
                if (!Modifier.isStatic(r0[i3].getModifiers())) {
                    i2++;
                }
            }
            i += i2;
            cls = cls.getSuperclass();
        } while (cls != null);
        return i;
    }

    /* compiled from: Comparisons.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class e<T> implements Comparator<T> {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return kotlin.a.a.a((Comparable) ZeusTransformUtils.preCheckCast(Integer.valueOf(((Constructor) ZeusTransformUtils.preCheckCast(t2, Constructor.class, "com.byted.broadcast.lite")).getParameterTypes().length), Comparable.class, "com.byted.broadcast.lite"), (Comparable) ZeusTransformUtils.preCheckCast(Integer.valueOf(((Constructor) ZeusTransformUtils.preCheckCast(t, Constructor.class, "com.byted.broadcast.lite")).getParameterTypes().length), Comparable.class, "com.byted.broadcast.lite"));
        }
    }
}

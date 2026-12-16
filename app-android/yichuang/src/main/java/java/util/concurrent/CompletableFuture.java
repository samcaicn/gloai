package java.util.concurrent;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.VarHandle;
import java.util.Objects;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.locks.LockSupport;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class CompletableFuture<T> implements Future<T>, CompletionStage<T> {
    static final int ASYNC = 1;
    private static final Executor ASYNC_POOL;
    static final int NESTED = -1;
    private static final VarHandle NEXT;
    static final AltResult NIL = new AltResult(null);
    private static final VarHandle RESULT;
    private static final VarHandle STACK;
    static final int SYNC = 0;
    private static final boolean USE_COMMON_POOL;
    volatile Object result;
    volatile Completion stack;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public interface AsynchronousCompletionTask {
    }

    @Override // java.util.concurrent.CompletionStage
    public /* bridge */ /* synthetic */ CompletionStage runAfterBoth(CompletionStage completionStage, Runnable runnable) {
        return runAfterBoth((CompletionStage<?>) completionStage, runnable);
    }

    @Override // java.util.concurrent.CompletionStage
    public /* bridge */ /* synthetic */ CompletionStage runAfterBothAsync(CompletionStage completionStage, Runnable runnable) {
        return runAfterBothAsync((CompletionStage<?>) completionStage, runnable);
    }

    @Override // java.util.concurrent.CompletionStage
    public /* bridge */ /* synthetic */ CompletionStage runAfterBothAsync(CompletionStage completionStage, Runnable runnable, Executor executor) {
        return runAfterBothAsync((CompletionStage<?>) completionStage, runnable, executor);
    }

    @Override // java.util.concurrent.CompletionStage
    public /* bridge */ /* synthetic */ CompletionStage runAfterEither(CompletionStage completionStage, Runnable runnable) {
        return runAfterEither((CompletionStage<?>) completionStage, runnable);
    }

    @Override // java.util.concurrent.CompletionStage
    public /* bridge */ /* synthetic */ CompletionStage runAfterEitherAsync(CompletionStage completionStage, Runnable runnable) {
        return runAfterEitherAsync((CompletionStage<?>) completionStage, runnable);
    }

    @Override // java.util.concurrent.CompletionStage
    public /* bridge */ /* synthetic */ CompletionStage runAfterEitherAsync(CompletionStage completionStage, Runnable runnable, Executor executor) {
        return runAfterEitherAsync((CompletionStage<?>) completionStage, runnable, executor);
    }

    final boolean internalComplete(Object r) {
        return (boolean) RESULT.compareAndSet(this, null, r);
    }

    final boolean tryPushStack(Completion c) {
        Completion h = this.stack;
        (void) NEXT.set(c, h);
        return (boolean) STACK.compareAndSet(this, h, c);
    }

    final void pushStack(Completion c) {
        do {
        } while (!tryPushStack(c));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class AltResult {
        final Throwable ex;

        AltResult(Throwable x) {
            this.ex = x;
        }
    }

    static {
        USE_COMMON_POOL = ForkJoinPool.getCommonPoolParallelism() > 1;
        ASYNC_POOL = USE_COMMON_POOL ? ForkJoinPool.commonPool() : new ThreadPerTaskExecutor();
        try {
            MethodHandles.Lookup l = MethodHandles.lookup();
            RESULT = l.findVarHandle(CompletableFuture.class, "result", Object.class);
            STACK = l.findVarHandle(CompletableFuture.class, "stack", Completion.class);
            NEXT = l.findVarHandle(Completion.class, "next", Completion.class);
        } catch (ReflectiveOperationException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    final boolean completeNull() {
        return (boolean) RESULT.compareAndSet(this, null, NIL);
    }

    final Object encodeValue(T t) {
        return t == null ? NIL : t;
    }

    final boolean completeValue(T t) {
        return (boolean) RESULT.compareAndSet(this, null, t == null ? NIL : t);
    }

    static AltResult encodeThrowable(Throwable x) {
        return new AltResult(x instanceof CompletionException ? x : new CompletionException(x));
    }

    final boolean completeThrowable(Throwable x) {
        return (boolean) RESULT.compareAndSet(this, null, encodeThrowable(x));
    }

    static Object encodeThrowable(Throwable x, Object r) {
        if (!(x instanceof CompletionException)) {
            x = new CompletionException(x);
        } else if ((r instanceof AltResult) && x == ((AltResult) r).ex) {
            return r;
        }
        return new AltResult(x);
    }

    final boolean completeThrowable(Throwable x, Object r) {
        return (boolean) RESULT.compareAndSet(this, null, encodeThrowable(x, r));
    }

    Object encodeOutcome(T t, Throwable x) {
        return x == null ? t == null ? NIL : t : encodeThrowable(x);
    }

    static Object encodeRelay(Object r) {
        Throwable x;
        if ((r instanceof AltResult) && (x = ((AltResult) r).ex) != null && !(x instanceof CompletionException)) {
            return new AltResult(new CompletionException(x));
        }
        return r;
    }

    final boolean completeRelay(Object r) {
        return (boolean) RESULT.compareAndSet(this, null, encodeRelay(r));
    }

    private static Object reportGet(Object r) throws InterruptedException, ExecutionException {
        Throwable cause;
        if (r == null) {
            throw new InterruptedException();
        }
        if (r instanceof AltResult) {
            Throwable th = ((AltResult) r).ex;
            Throwable x = th;
            if (th == null) {
                return null;
            }
            if (x instanceof CancellationException) {
                throw ((CancellationException) x);
            }
            if ((x instanceof CompletionException) && (cause = x.getCause()) != null) {
                x = cause;
            }
            throw new ExecutionException(x);
        }
        return r;
    }

    private static Object reportJoin(Object r) {
        if (r instanceof AltResult) {
            Throwable x = ((AltResult) r).ex;
            if (x == null) {
                return null;
            }
            if (x instanceof CancellationException) {
                throw ((CancellationException) x);
            }
            if (x instanceof CompletionException) {
                throw ((CompletionException) x);
            }
            throw new CompletionException(x);
        }
        return r;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    static final class ThreadPerTaskExecutor implements Executor {
        ThreadPerTaskExecutor() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable r) {
            Objects.requireNonNull(r);
            new Thread(r).start();
        }
    }

    static Executor screenExecutor(Executor e) {
        if (!USE_COMMON_POOL && e == ForkJoinPool.commonPool()) {
            return ASYNC_POOL;
        }
        if (e == null) {
            throw new NullPointerException();
        }
        return e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static abstract class Completion extends ForkJoinTask<Void> implements Runnable, AsynchronousCompletionTask {
        volatile Completion next;

        abstract boolean isLive();

        abstract CompletableFuture<?> tryFire(int i);

        Completion() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            tryFire(1);
        }

        @Override // java.util.concurrent.ForkJoinTask
        public final boolean exec() {
            tryFire(1);
            return false;
        }

        @Override // java.util.concurrent.ForkJoinTask
        public final Void getRawResult() {
            return null;
        }

        @Override // java.util.concurrent.ForkJoinTask
        public final void setRawResult(Void v) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    final void postComplete() {
        CompletableFuture completableFuture = this;
        while (true) {
            Completion completion = completableFuture.stack;
            Completion h = completion;
            if (completion == null) {
                if (completableFuture == this) {
                    return;
                }
                completableFuture = this;
                Completion completion2 = this.stack;
                h = completion2;
                if (completion2 == null) {
                    return;
                }
            }
            VarHandle varHandle = STACK;
            Completion t = h.next;
            if ((boolean) varHandle.compareAndSet(completableFuture, h, t)) {
                if (t != null) {
                    if (completableFuture != this) {
                        pushStack(h);
                    } else {
                        (boolean) NEXT.compareAndSet(h, t, null);
                    }
                }
                CompletableFuture tryFire = h.tryFire(-1);
                completableFuture = tryFire == null ? this : tryFire;
            }
        }
    }

    final void cleanStack() {
        Completion p = this.stack;
        boolean unlinked = false;
        while (p != null) {
            if (p.isLive()) {
                if (unlinked) {
                    return;
                }
                Completion q = p.next;
                while (q != null) {
                    Completion s = q.next;
                    if (q.isLive()) {
                        p = q;
                        q = s;
                    } else if (!(boolean) NEXT.weakCompareAndSet(p, q, s)) {
                        q = p.next;
                    } else {
                        return;
                    }
                }
                return;
            }
            VarHandle varHandle = STACK;
            Completion p2 = p.next;
            if ((boolean) varHandle.weakCompareAndSet(this, p, p2)) {
                unlinked = true;
                p = p2;
            } else {
                p = this.stack;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static abstract class UniCompletion<T, V> extends Completion {
        CompletableFuture<V> dep;
        Executor executor;
        CompletableFuture<T> src;

        UniCompletion(Executor executor, CompletableFuture<V> dep, CompletableFuture<T> src) {
            this.executor = executor;
            this.dep = dep;
            this.src = src;
        }

        final boolean claim() {
            Executor e = this.executor;
            if (compareAndSetForkJoinTaskTag((short) 0, (short) 1)) {
                if (e == null) {
                    return true;
                }
                this.executor = null;
                e.execute(this);
            }
            return false;
        }

        @Override // java.util.concurrent.CompletableFuture.Completion
        final boolean isLive() {
            return this.dep != null;
        }
    }

    final void unipush(Completion c) {
        if (c == null) {
            return;
        }
        while (true) {
            if (tryPushStack(c)) {
                break;
            } else if (this.result != null) {
                (void) NEXT.set(c, null);
                break;
            }
        }
        if (this.result != null) {
            c.tryFire(0);
        }
    }

    final CompletableFuture<T> postFire(CompletableFuture<?> a, int mode) {
        if (a != null && a.stack != null) {
            Object r = a.result;
            if (r == null) {
                a.cleanStack();
            }
            if (mode >= 0 && (r != null || a.result != null)) {
                a.postComplete();
            }
        }
        if (this.result != null && this.stack != null) {
            if (mode < 0) {
                return this;
            }
            postComplete();
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class UniApply<T, V> extends UniCompletion<T, V> {
        Function<? super T, ? extends V> fn;

        UniApply(Executor executor, CompletableFuture<V> dep, CompletableFuture<T> src, Function<? super T, ? extends V> fn) {
            super(executor, dep, src);
            this.fn = fn;
        }

        @Override // java.util.concurrent.CompletableFuture.Completion
        final CompletableFuture<V> tryFire(int mode) {
            CompletableFuture<V> d;
            Function<? super T, ? extends V> f;
            CompletableFuture<T> a = this.src;
            if (a != null) {
                Object obj = a.result;
                Object r = obj;
                if (obj != null && (d = this.dep) != null && (f = this.fn) != null) {
                    if (d.result == null) {
                        if (r instanceof AltResult) {
                            Throwable x = ((AltResult) r).ex;
                            if (x != null) {
                                d.completeThrowable(x, r);
                            } else {
                                r = null;
                            }
                        }
                        if (mode <= 0) {
                            try {
                                if (!claim()) {
                                    return null;
                                }
                            } catch (Throwable ex) {
                                d.completeThrowable(ex);
                            }
                        }
                        d.completeValue(f.apply(r));
                    }
                    this.src = null;
                    this.dep = null;
                    this.fn = null;
                    return d.postFire(a, mode);
                }
            }
            return null;
        }
    }

    private <V> CompletableFuture<V> uniApplyStage(Executor executor, Function<? super T, ? extends V> function) {
        if (function == null) {
            throw new NullPointerException();
        }
        Object obj = this.result;
        if (obj != null) {
            return uniApplyNow(obj, executor, function);
        }
        CompletableFuture<V> completableFuture = (CompletableFuture<V>) newIncompleteFuture();
        unipush(new UniApply(executor, completableFuture, this, function));
        return completableFuture;
    }

    private <V> CompletableFuture<V> uniApplyNow(Object obj, Executor executor, Function<? super T, ? extends V> function) {
        CompletableFuture<V> completableFuture = (CompletableFuture<V>) newIncompleteFuture();
        if (obj instanceof AltResult) {
            Throwable th = ((AltResult) obj).ex;
            if (th != null) {
                completableFuture.result = encodeThrowable(th, obj);
                return completableFuture;
            }
            obj = null;
        }
        try {
            if (executor != null) {
                executor.execute(new UniApply(null, completableFuture, this, function));
            } else {
                completableFuture.result = completableFuture.encodeValue(function.apply(obj));
            }
        } catch (Throwable th2) {
            completableFuture.result = encodeThrowable(th2);
        }
        return completableFuture;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class UniAccept<T> extends UniCompletion<T, Void> {
        Consumer<? super T> fn;

        UniAccept(Executor executor, CompletableFuture<Void> dep, CompletableFuture<T> src, Consumer<? super T> fn) {
            super(executor, dep, src);
            this.fn = fn;
        }

        @Override // java.util.concurrent.CompletableFuture.Completion
        final CompletableFuture<Void> tryFire(int mode) {
            CompletableFuture<V> completableFuture;
            Consumer<? super T> f;
            CompletableFuture<T> a = this.src;
            if (a != null) {
                Object obj = a.result;
                Object r = obj;
                if (obj != null && (completableFuture = this.dep) != 0 && (f = this.fn) != null) {
                    if (completableFuture.result == null) {
                        if (r instanceof AltResult) {
                            Throwable x = ((AltResult) r).ex;
                            if (x != null) {
                                completableFuture.completeThrowable(x, r);
                            } else {
                                r = null;
                            }
                        }
                        if (mode <= 0) {
                            try {
                                if (!claim()) {
                                    return null;
                                }
                            } catch (Throwable ex) {
                                completableFuture.completeThrowable(ex);
                            }
                        }
                        f.accept(r);
                        completableFuture.completeNull();
                    }
                    this.src = null;
                    this.dep = null;
                    this.fn = null;
                    return completableFuture.postFire(a, mode);
                }
            }
            return null;
        }
    }

    private CompletableFuture<Void> uniAcceptStage(Executor e, Consumer<? super T> f) {
        if (f == null) {
            throw new NullPointerException();
        }
        Object r = this.result;
        if (r != null) {
            return uniAcceptNow(r, e, f);
        }
        CompletableFuture newIncompleteFuture = newIncompleteFuture();
        unipush(new UniAccept(e, newIncompleteFuture, this, f));
        return newIncompleteFuture;
    }

    private CompletableFuture<Void> uniAcceptNow(Object r, Executor e, Consumer<? super T> f) {
        CompletableFuture newIncompleteFuture = newIncompleteFuture();
        if (r instanceof AltResult) {
            Throwable x = ((AltResult) r).ex;
            if (x != null) {
                newIncompleteFuture.result = encodeThrowable(x, r);
                return newIncompleteFuture;
            }
            r = null;
        }
        try {
            if (e != null) {
                e.execute(new UniAccept(null, newIncompleteFuture, this, f));
            } else {
                f.accept(r);
                newIncompleteFuture.result = NIL;
            }
        } catch (Throwable ex) {
            newIncompleteFuture.result = encodeThrowable(ex);
        }
        return newIncompleteFuture;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class UniRun<T> extends UniCompletion<T, Void> {
        Runnable fn;

        UniRun(Executor executor, CompletableFuture<Void> dep, CompletableFuture<T> src, Runnable fn) {
            super(executor, dep, src);
            this.fn = fn;
        }

        @Override // java.util.concurrent.CompletableFuture.Completion
        final CompletableFuture<Void> tryFire(int mode) {
            Object r;
            CompletableFuture<V> completableFuture;
            Runnable f;
            Throwable x;
            CompletableFuture<T> a = this.src;
            if (a == null || (r = a.result) == null || (completableFuture = this.dep) == 0 || (f = this.fn) == null) {
                return null;
            }
            if (completableFuture.result == null) {
                if ((r instanceof AltResult) && (x = ((AltResult) r).ex) != null) {
                    completableFuture.completeThrowable(x, r);
                } else {
                    if (mode <= 0) {
                        try {
                            if (!claim()) {
                                return null;
                            }
                        } catch (Throwable ex) {
                            completableFuture.completeThrowable(ex);
                        }
                    }
                    f.run();
                    completableFuture.completeNull();
                }
            }
            this.src = null;
            this.dep = null;
            this.fn = null;
            return completableFuture.postFire(a, mode);
        }
    }

    private CompletableFuture<Void> uniRunStage(Executor e, Runnable f) {
        if (f == null) {
            throw new NullPointerException();
        }
        Object r = this.result;
        if (r != null) {
            return uniRunNow(r, e, f);
        }
        CompletableFuture newIncompleteFuture = newIncompleteFuture();
        unipush(new UniRun(e, newIncompleteFuture, this, f));
        return newIncompleteFuture;
    }

    private CompletableFuture<Void> uniRunNow(Object r, Executor e, Runnable f) {
        Throwable x;
        CompletableFuture newIncompleteFuture = newIncompleteFuture();
        if ((r instanceof AltResult) && (x = ((AltResult) r).ex) != null) {
            newIncompleteFuture.result = encodeThrowable(x, r);
        } else {
            try {
                if (e != null) {
                    e.execute(new UniRun(null, newIncompleteFuture, this, f));
                } else {
                    f.run();
                    newIncompleteFuture.result = NIL;
                }
            } catch (Throwable ex) {
                newIncompleteFuture.result = encodeThrowable(ex);
            }
        }
        return newIncompleteFuture;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class UniWhenComplete<T> extends UniCompletion<T, T> {
        BiConsumer<? super T, ? super Throwable> fn;

        UniWhenComplete(Executor executor, CompletableFuture<T> dep, CompletableFuture<T> src, BiConsumer<? super T, ? super Throwable> fn) {
            super(executor, dep, src);
            this.fn = fn;
        }

        @Override // java.util.concurrent.CompletableFuture.Completion
        final CompletableFuture<T> tryFire(int mode) {
            Object r;
            CompletableFuture<V> completableFuture;
            BiConsumer<? super T, ? super Throwable> f;
            CompletableFuture<T> a = this.src;
            if (a != null && (r = a.result) != null && (completableFuture = this.dep) != 0 && (f = this.fn) != null) {
                if (completableFuture.uniWhenComplete(r, f, mode > 0 ? null : this)) {
                    this.src = null;
                    this.dep = null;
                    this.fn = null;
                    return completableFuture.postFire(a, mode);
                }
            }
            return null;
        }
    }

    final boolean uniWhenComplete(Object r, BiConsumer<? super T, ? super Throwable> f, UniWhenComplete<T> c) {
        Object obj;
        Throwable x = null;
        if (this.result == null) {
            if (c != null) {
                try {
                    if (!c.claim()) {
                        return false;
                    }
                } catch (Throwable ex) {
                    if (x == null) {
                        x = ex;
                    } else if (x != ex) {
                        x.addSuppressed(ex);
                    }
                }
            }
            if (r instanceof AltResult) {
                x = ((AltResult) r).ex;
                obj = null;
            } else {
                obj = r;
            }
            f.accept(obj, x);
            if (x == null) {
                internalComplete(r);
                return true;
            }
            completeThrowable(x, r);
        }
        return true;
    }

    private CompletableFuture<T> uniWhenCompleteStage(Executor executor, BiConsumer<? super T, ? super Throwable> biConsumer) {
        if (biConsumer == null) {
            throw new NullPointerException();
        }
        CompletableFuture<T> completableFuture = (CompletableFuture<T>) newIncompleteFuture();
        Object obj = this.result;
        if (obj == null) {
            unipush(new UniWhenComplete(executor, completableFuture, this, biConsumer));
        } else if (executor == null) {
            completableFuture.uniWhenComplete(obj, biConsumer, null);
        } else {
            try {
                executor.execute(new UniWhenComplete(null, completableFuture, this, biConsumer));
            } catch (Throwable th) {
                completableFuture.result = encodeThrowable(th);
            }
        }
        return completableFuture;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class UniHandle<T, V> extends UniCompletion<T, V> {
        BiFunction<? super T, Throwable, ? extends V> fn;

        UniHandle(Executor executor, CompletableFuture<V> dep, CompletableFuture<T> src, BiFunction<? super T, Throwable, ? extends V> fn) {
            super(executor, dep, src);
            this.fn = fn;
        }

        @Override // java.util.concurrent.CompletableFuture.Completion
        final CompletableFuture<V> tryFire(int i) {
            Object obj;
            CompletableFuture<V> completableFuture;
            BiFunction<? super T, Throwable, ? extends V> biFunction;
            CompletableFuture<T> completableFuture2 = this.src;
            if (completableFuture2 != null && (obj = completableFuture2.result) != null && (completableFuture = this.dep) != null && (biFunction = this.fn) != null) {
                if (completableFuture.uniHandle(obj, biFunction, i > 0 ? null : this)) {
                    this.src = null;
                    this.dep = null;
                    this.fn = null;
                    return completableFuture.postFire(completableFuture2, i);
                }
            }
            return null;
        }
    }

    final <S> boolean uniHandle(Object r, BiFunction<? super S, Throwable, ? extends T> f, UniHandle<S, T> c) {
        Throwable x;
        Object obj;
        if (this.result == null) {
            if (c != null) {
                try {
                    if (!c.claim()) {
                        return false;
                    }
                } catch (Throwable ex) {
                    completeThrowable(ex);
                    return true;
                }
            }
            if (r instanceof AltResult) {
                x = ((AltResult) r).ex;
                obj = null;
            } else {
                x = null;
                obj = r;
            }
            completeValue(f.apply(obj, x));
            return true;
        }
        return true;
    }

    private <V> CompletableFuture<V> uniHandleStage(Executor executor, BiFunction<? super T, Throwable, ? extends V> biFunction) {
        if (biFunction == null) {
            throw new NullPointerException();
        }
        CompletableFuture<V> completableFuture = (CompletableFuture<V>) newIncompleteFuture();
        Object obj = this.result;
        if (obj == null) {
            unipush(new UniHandle(executor, completableFuture, this, biFunction));
        } else if (executor == null) {
            completableFuture.uniHandle(obj, biFunction, null);
        } else {
            try {
                executor.execute(new UniHandle(null, completableFuture, this, biFunction));
            } catch (Throwable th) {
                completableFuture.result = encodeThrowable(th);
            }
        }
        return completableFuture;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class UniExceptionally<T> extends UniCompletion<T, T> {
        Function<? super Throwable, ? extends T> fn;

        UniExceptionally(Executor executor, CompletableFuture<T> dep, CompletableFuture<T> src, Function<? super Throwable, ? extends T> fn) {
            super(executor, dep, src);
            this.fn = fn;
        }

        @Override // java.util.concurrent.CompletableFuture.Completion
        final CompletableFuture<T> tryFire(int mode) {
            Object r;
            CompletableFuture<V> completableFuture;
            Function<? super Throwable, ? extends T> f;
            CompletableFuture<T> a = this.src;
            if (a != null && (r = a.result) != null && (completableFuture = this.dep) != 0 && (f = this.fn) != null) {
                if (completableFuture.uniExceptionally(r, f, mode > 0 ? null : this)) {
                    this.src = null;
                    this.dep = null;
                    this.fn = null;
                    return completableFuture.postFire(a, mode);
                }
            }
            return null;
        }
    }

    final boolean uniExceptionally(Object r, Function<? super Throwable, ? extends T> f, UniExceptionally<T> c) {
        Throwable x;
        if (this.result == null) {
            if (c != null) {
                try {
                    if (!c.claim()) {
                        return false;
                    }
                } catch (Throwable ex) {
                    completeThrowable(ex);
                    return true;
                }
            }
            if ((r instanceof AltResult) && (x = ((AltResult) r).ex) != null) {
                completeValue(f.apply(x));
                return true;
            }
            internalComplete(r);
            return true;
        }
        return true;
    }

    private CompletableFuture<T> uniExceptionallyStage(Executor executor, Function<Throwable, ? extends T> function) {
        if (function == null) {
            throw new NullPointerException();
        }
        CompletableFuture<T> completableFuture = (CompletableFuture<T>) newIncompleteFuture();
        Object obj = this.result;
        if (obj == null) {
            unipush(new UniExceptionally(executor, completableFuture, this, function));
        } else if (executor == null) {
            completableFuture.uniExceptionally(obj, function, null);
        } else {
            try {
                executor.execute(new UniExceptionally(null, completableFuture, this, function));
            } catch (Throwable th) {
                completableFuture.result = encodeThrowable(th);
            }
        }
        return completableFuture;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class UniComposeExceptionally<T> extends UniCompletion<T, T> {
        Function<Throwable, ? extends CompletionStage<T>> fn;

        UniComposeExceptionally(Executor executor, CompletableFuture<T> dep, CompletableFuture<T> src, Function<Throwable, ? extends CompletionStage<T>> fn) {
            super(executor, dep, src);
            this.fn = fn;
        }

        @Override // java.util.concurrent.CompletableFuture.Completion
        final CompletableFuture<T> tryFire(int mode) {
            Object r;
            CompletableFuture<V> completableFuture;
            Function<Throwable, ? extends CompletionStage<T>> f;
            Throwable x;
            CompletableFuture<T> a = this.src;
            if (a == null || (r = a.result) == null || (completableFuture = this.dep) == 0 || (f = this.fn) == null) {
                return null;
            }
            if (completableFuture.result == null) {
                if ((r instanceof AltResult) && (x = ((AltResult) r).ex) != null) {
                    if (mode <= 0) {
                        try {
                            if (!claim()) {
                                return null;
                            }
                        } catch (Throwable ex) {
                            completableFuture.completeThrowable(ex);
                        }
                    }
                    CompletableFuture<T> g = f.apply(x).toCompletableFuture();
                    Object r2 = g.result;
                    if (r2 != null) {
                        completableFuture.completeRelay(r2);
                    } else {
                        g.unipush(new UniRelay(completableFuture, g));
                        if (completableFuture.result == null) {
                            return null;
                        }
                    }
                } else {
                    completableFuture.internalComplete(r);
                }
            }
            this.src = null;
            this.dep = null;
            this.fn = null;
            return completableFuture.postFire(a, mode);
        }
    }

    private CompletableFuture<T> uniComposeExceptionallyStage(Executor executor, Function<Throwable, ? extends CompletionStage<T>> function) {
        Throwable th;
        if (function == null) {
            throw new NullPointerException();
        }
        CompletableFuture<T> completableFuture = (CompletableFuture<T>) newIncompleteFuture();
        Object obj = this.result;
        if (obj == null) {
            unipush(new UniComposeExceptionally(executor, completableFuture, this, function));
        } else if (!(obj instanceof AltResult) || (th = ((AltResult) obj).ex) == null) {
            completableFuture.internalComplete(obj);
        } else {
            try {
                if (executor != null) {
                    executor.execute(new UniComposeExceptionally(null, completableFuture, this, function));
                } else {
                    CompletableFuture<T> completableFuture2 = function.apply(th).toCompletableFuture();
                    Object obj2 = completableFuture2.result;
                    if (obj2 != null) {
                        completableFuture.result = encodeRelay(obj2);
                    } else {
                        completableFuture2.unipush(new UniRelay(completableFuture, completableFuture2));
                    }
                }
            } catch (Throwable th2) {
                completableFuture.result = encodeThrowable(th2);
            }
        }
        return completableFuture;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class UniRelay<U, T extends U> extends UniCompletion<T, U> {
        UniRelay(CompletableFuture<U> dep, CompletableFuture<T> src) {
            super(null, dep, src);
        }

        @Override // java.util.concurrent.CompletableFuture.Completion
        final CompletableFuture<U> tryFire(int mode) {
            Object r;
            CompletableFuture<V> completableFuture;
            CompletableFuture<T> completableFuture2 = this.src;
            if (completableFuture2 == null || (r = completableFuture2.result) == null || (completableFuture = this.dep) == 0) {
                return null;
            }
            if (completableFuture.result == null) {
                completableFuture.completeRelay(r);
            }
            this.src = null;
            this.dep = null;
            return completableFuture.postFire(completableFuture2, mode);
        }
    }

    private static <U, T extends U> CompletableFuture<U> uniCopyStage(CompletableFuture<T> src) {
        CompletableFuture<U> d = src.newIncompleteFuture();
        Object r = src.result;
        if (r != null) {
            d.result = encodeRelay(r);
        } else {
            src.unipush(new UniRelay(d, src));
        }
        return d;
    }

    private MinimalStage<T> uniAsMinimalStage() {
        Object r = this.result;
        if (r != null) {
            return new MinimalStage<>(encodeRelay(r));
        }
        MinimalStage<T> d = new MinimalStage<>();
        unipush(new UniRelay(d, this));
        return d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class UniCompose<T, V> extends UniCompletion<T, V> {
        Function<? super T, ? extends CompletionStage<V>> fn;

        UniCompose(Executor executor, CompletableFuture<V> dep, CompletableFuture<T> src, Function<? super T, ? extends CompletionStage<V>> fn) {
            super(executor, dep, src);
            this.fn = fn;
        }

        @Override // java.util.concurrent.CompletableFuture.Completion
        final CompletableFuture<V> tryFire(int mode) {
            CompletableFuture<V> d;
            Function<? super T, ? extends CompletionStage<V>> f;
            CompletableFuture<T> a = this.src;
            if (a != null) {
                Object obj = a.result;
                Object r = obj;
                if (obj != null && (d = this.dep) != null && (f = this.fn) != null) {
                    if (d.result == null) {
                        if (r instanceof AltResult) {
                            Throwable x = ((AltResult) r).ex;
                            if (x != null) {
                                d.completeThrowable(x, r);
                            } else {
                                r = null;
                            }
                        }
                        if (mode <= 0) {
                            try {
                                if (!claim()) {
                                    return null;
                                }
                            } catch (Throwable ex) {
                                d.completeThrowable(ex);
                            }
                        }
                        CompletableFuture<V> g = f.apply(r).toCompletableFuture();
                        Object r2 = g.result;
                        if (r2 != null) {
                            d.completeRelay(r2);
                        } else {
                            g.unipush(new UniRelay(d, g));
                            if (d.result == null) {
                                return null;
                            }
                        }
                    }
                    this.src = null;
                    this.dep = null;
                    this.fn = null;
                    return d.postFire(a, mode);
                }
            }
            return null;
        }
    }

    private <V> CompletableFuture<V> uniComposeStage(Executor executor, Function<? super T, ? extends CompletionStage<V>> function) {
        if (function == null) {
            throw new NullPointerException();
        }
        CompletableFuture<V> completableFuture = (CompletableFuture<V>) newIncompleteFuture();
        Object obj = this.result;
        Object obj2 = obj;
        if (obj == null) {
            unipush(new UniCompose(executor, completableFuture, this, function));
        } else {
            if (obj2 instanceof AltResult) {
                Throwable th = ((AltResult) obj2).ex;
                if (th != null) {
                    completableFuture.result = encodeThrowable(th, obj2);
                    return completableFuture;
                }
                obj2 = null;
            }
            try {
                if (executor != null) {
                    executor.execute(new UniCompose(null, completableFuture, this, function));
                } else {
                    CompletableFuture<V> completableFuture2 = function.apply(obj2).toCompletableFuture();
                    Object obj3 = completableFuture2.result;
                    if (obj3 != null) {
                        completableFuture.result = encodeRelay(obj3);
                    } else {
                        completableFuture2.unipush(new UniRelay(completableFuture, completableFuture2));
                    }
                }
            } catch (Throwable th2) {
                completableFuture.result = encodeThrowable(th2);
            }
        }
        return completableFuture;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static abstract class BiCompletion<T, U, V> extends UniCompletion<T, V> {
        CompletableFuture<U> snd;

        BiCompletion(Executor executor, CompletableFuture<V> dep, CompletableFuture<T> src, CompletableFuture<U> snd) {
            super(executor, dep, src);
            this.snd = snd;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class CoCompletion extends Completion {
        BiCompletion<?, ?, ?> base;

        CoCompletion(BiCompletion<?, ?, ?> base) {
            this.base = base;
        }

        @Override // java.util.concurrent.CompletableFuture.Completion
        final CompletableFuture<?> tryFire(int mode) {
            CompletableFuture<?> d;
            BiCompletion<?, ?, ?> c = this.base;
            if (c == null || (d = c.tryFire(mode)) == null) {
                return null;
            }
            this.base = null;
            return d;
        }

        @Override // java.util.concurrent.CompletableFuture.Completion
        final boolean isLive() {
            BiCompletion<?, ?, ?> c = this.base;
            return (c == null || c.dep == null) ? false : true;
        }
    }

    final void bipush(CompletableFuture<?> b, BiCompletion<?, ?, ?> c) {
        if (c == null) {
            return;
        }
        while (this.result == null) {
            if (tryPushStack(c)) {
                if (b.result == null) {
                    b.unipush(new CoCompletion(c));
                    return;
                } else {
                    if (this.result != null) {
                        c.tryFire(0);
                        return;
                    }
                    return;
                }
            }
        }
        b.unipush(c);
    }

    final CompletableFuture<T> postFire(CompletableFuture<?> a, CompletableFuture<?> b, int mode) {
        if (b != null && b.stack != null) {
            Object r = b.result;
            if (r == null) {
                b.cleanStack();
            }
            if (mode >= 0 && (r != null || b.result != null)) {
                b.postComplete();
            }
        }
        return postFire(a, mode);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class BiApply<T, U, V> extends BiCompletion<T, U, V> {
        BiFunction<? super T, ? super U, ? extends V> fn;

        BiApply(Executor executor, CompletableFuture<V> dep, CompletableFuture<T> src, CompletableFuture<U> snd, BiFunction<? super T, ? super U, ? extends V> fn) {
            super(executor, dep, src, snd);
            this.fn = fn;
        }

        @Override // java.util.concurrent.CompletableFuture.Completion
        final CompletableFuture<V> tryFire(int i) {
            Object obj;
            CompletableFuture<U> completableFuture;
            Object obj2;
            CompletableFuture<V> completableFuture2;
            BiFunction<? super T, ? super U, ? extends V> biFunction;
            CompletableFuture<T> completableFuture3 = this.src;
            if (completableFuture3 != null && (obj = completableFuture3.result) != null && (completableFuture = this.snd) != null && (obj2 = completableFuture.result) != null && (completableFuture2 = this.dep) != null && (biFunction = this.fn) != null) {
                if (completableFuture2.biApply(obj, obj2, biFunction, i > 0 ? null : this)) {
                    this.src = null;
                    this.snd = null;
                    this.dep = null;
                    this.fn = null;
                    return completableFuture2.postFire(completableFuture3, completableFuture, i);
                }
            }
            return null;
        }
    }

    final <R, S> boolean biApply(Object r, Object s, BiFunction<? super R, ? super S, ? extends T> f, BiApply<R, S, T> c) {
        if (this.result == null) {
            if (r instanceof AltResult) {
                Throwable x = ((AltResult) r).ex;
                if (x != null) {
                    completeThrowable(x, r);
                    return true;
                }
                r = null;
            }
            if (s instanceof AltResult) {
                Throwable x2 = ((AltResult) s).ex;
                if (x2 != null) {
                    completeThrowable(x2, s);
                    return true;
                }
                s = null;
            }
            if (c != null) {
                try {
                    if (!c.claim()) {
                        return false;
                    }
                } catch (Throwable ex) {
                    completeThrowable(ex);
                    return true;
                }
            }
            completeValue(f.apply(r, s));
            return true;
        }
        return true;
    }

    private <U, V> CompletableFuture<V> biApplyStage(Executor executor, CompletionStage<U> completionStage, BiFunction<? super T, ? super U, ? extends V> biFunction) {
        CompletableFuture<U> completableFuture;
        Object obj;
        if (biFunction == null || (completableFuture = completionStage.toCompletableFuture()) == null) {
            throw new NullPointerException();
        }
        CompletableFuture<U> newIncompleteFuture = newIncompleteFuture();
        Object obj2 = this.result;
        if (obj2 == null || (obj = completableFuture.result) == null) {
            bipush(completableFuture, new BiApply(executor, newIncompleteFuture, this, completableFuture, biFunction));
        } else if (executor == null) {
            newIncompleteFuture.biApply(obj2, obj, biFunction, null);
        } else {
            try {
                executor.execute(new BiApply(null, newIncompleteFuture, this, completableFuture, biFunction));
            } catch (Throwable th) {
                newIncompleteFuture.result = encodeThrowable(th);
            }
        }
        return newIncompleteFuture;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class BiAccept<T, U> extends BiCompletion<T, U, Void> {
        BiConsumer<? super T, ? super U> fn;

        BiAccept(Executor executor, CompletableFuture<Void> dep, CompletableFuture<T> src, CompletableFuture<U> snd, BiConsumer<? super T, ? super U> fn) {
            super(executor, dep, src, snd);
            this.fn = fn;
        }

        @Override // java.util.concurrent.CompletableFuture.Completion
        final CompletableFuture<Void> tryFire(int mode) {
            Object r;
            CompletableFuture<U> b;
            Object s;
            CompletableFuture<V> completableFuture;
            BiConsumer<? super T, ? super U> f;
            CompletableFuture<T> a = this.src;
            if (a != null && (r = a.result) != null && (b = this.snd) != null && (s = b.result) != null && (completableFuture = this.dep) != 0 && (f = this.fn) != null) {
                if (completableFuture.biAccept(r, s, f, mode > 0 ? null : this)) {
                    this.src = null;
                    this.snd = null;
                    this.dep = null;
                    this.fn = null;
                    return completableFuture.postFire(a, b, mode);
                }
            }
            return null;
        }
    }

    final <R, S> boolean biAccept(Object r, Object s, BiConsumer<? super R, ? super S> f, BiAccept<R, S> c) {
        if (this.result == null) {
            if (r instanceof AltResult) {
                Throwable x = ((AltResult) r).ex;
                if (x != null) {
                    completeThrowable(x, r);
                    return true;
                }
                r = null;
            }
            if (s instanceof AltResult) {
                Throwable x2 = ((AltResult) s).ex;
                if (x2 != null) {
                    completeThrowable(x2, s);
                    return true;
                }
                s = null;
            }
            if (c != null) {
                try {
                    if (!c.claim()) {
                        return false;
                    }
                } catch (Throwable ex) {
                    completeThrowable(ex);
                    return true;
                }
            }
            f.accept(r, s);
            completeNull();
            return true;
        }
        return true;
    }

    private <U> CompletableFuture<Void> biAcceptStage(Executor executor, CompletionStage<U> completionStage, BiConsumer<? super T, ? super U> biConsumer) {
        CompletableFuture<U> completableFuture;
        Object obj;
        if (biConsumer == null || (completableFuture = completionStage.toCompletableFuture()) == null) {
            throw new NullPointerException();
        }
        CompletableFuture<U> newIncompleteFuture = newIncompleteFuture();
        Object obj2 = this.result;
        if (obj2 == null || (obj = completableFuture.result) == null) {
            bipush(completableFuture, new BiAccept(executor, newIncompleteFuture, this, completableFuture, biConsumer));
        } else if (executor == null) {
            newIncompleteFuture.biAccept(obj2, obj, biConsumer, null);
        } else {
            try {
                executor.execute(new BiAccept(null, newIncompleteFuture, this, completableFuture, biConsumer));
            } catch (Throwable th) {
                newIncompleteFuture.result = encodeThrowable(th);
            }
        }
        return newIncompleteFuture;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class BiRun<T, U> extends BiCompletion<T, U, Void> {
        Runnable fn;

        BiRun(Executor executor, CompletableFuture<Void> dep, CompletableFuture<T> src, CompletableFuture<U> snd, Runnable fn) {
            super(executor, dep, src, snd);
            this.fn = fn;
        }

        @Override // java.util.concurrent.CompletableFuture.Completion
        final CompletableFuture<Void> tryFire(int mode) {
            Object r;
            CompletableFuture<U> b;
            Object s;
            CompletableFuture<V> completableFuture;
            Runnable f;
            CompletableFuture<T> a = this.src;
            if (a != null && (r = a.result) != null && (b = this.snd) != null && (s = b.result) != null && (completableFuture = this.dep) != 0 && (f = this.fn) != null) {
                if (completableFuture.biRun(r, s, f, mode > 0 ? null : this)) {
                    this.src = null;
                    this.snd = null;
                    this.dep = null;
                    this.fn = null;
                    return completableFuture.postFire(a, b, mode);
                }
            }
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x001c, code lost:
    
        if (r1 != null) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x000f, code lost:
    
        if (r1 == null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x001e, code lost:
    
        completeThrowable(r2, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:?, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final boolean biRun(java.lang.Object r4, java.lang.Object r5, java.lang.Runnable r6, java.util.concurrent.CompletableFuture.BiRun<?, ?> r7) {
        /*
            r3 = this;
            java.lang.Object r0 = r3.result
            if (r0 != 0) goto L37
            boolean r0 = r4 instanceof java.util.concurrent.CompletableFuture.AltResult
            if (r0 == 0) goto L11
            r0 = r4
            r1 = r4
            java.util.concurrent.CompletableFuture$AltResult r1 = (java.util.concurrent.CompletableFuture.AltResult) r1
            java.lang.Throwable r1 = r1.ex
            r2 = r1
            if (r1 != 0) goto L1e
        L11:
            boolean r0 = r5 instanceof java.util.concurrent.CompletableFuture.AltResult
            if (r0 == 0) goto L22
            r0 = r5
            r1 = r5
            java.util.concurrent.CompletableFuture$AltResult r1 = (java.util.concurrent.CompletableFuture.AltResult) r1
            java.lang.Throwable r1 = r1.ex
            r2 = r1
            if (r1 == 0) goto L22
        L1e:
            r3.completeThrowable(r2, r0)
            goto L37
        L22:
            if (r7 == 0) goto L2c
            boolean r0 = r7.claim()     // Catch: java.lang.Throwable -> L33
            if (r0 != 0) goto L2c
            r0 = 0
            return r0
        L2c:
            r6.run()     // Catch: java.lang.Throwable -> L33
            r3.completeNull()     // Catch: java.lang.Throwable -> L33
            goto L37
        L33:
            r0 = move-exception
            r3.completeThrowable(r0)
        L37:
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: java.util.concurrent.CompletableFuture.biRun(java.lang.Object, java.lang.Object, java.lang.Runnable, java.util.concurrent.CompletableFuture$BiRun):boolean");
    }

    private CompletableFuture<Void> biRunStage(Executor e, CompletionStage<?> o, Runnable f) {
        CompletableFuture<?> b;
        Object s;
        if (f == null || (b = o.toCompletableFuture()) == null) {
            throw new NullPointerException();
        }
        CompletableFuture newIncompleteFuture = newIncompleteFuture();
        Object r = this.result;
        if (r == null || (s = b.result) == null) {
            bipush(b, new BiRun(e, newIncompleteFuture, this, b, f));
        } else if (e == null) {
            newIncompleteFuture.biRun(r, s, f, null);
        } else {
            try {
                e.execute(new BiRun(null, newIncompleteFuture, this, b, f));
            } catch (Throwable ex) {
                newIncompleteFuture.result = encodeThrowable(ex);
            }
        }
        return newIncompleteFuture;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class BiRelay<T, U> extends BiCompletion<T, U, Void> {
        BiRelay(CompletableFuture<Void> dep, CompletableFuture<T> src, CompletableFuture<U> snd) {
            super(null, dep, src, snd);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x002a, code lost:
        
            if (r7 == null) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0039, code lost:
        
            r0.completeThrowable(r8, r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0037, code lost:
        
            if (r7 != null) goto L23;
         */
        @Override // java.util.concurrent.CompletableFuture.Completion
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        final java.util.concurrent.CompletableFuture<java.lang.Void> tryFire(int r10) {
            /*
                r9 = this;
                java.util.concurrent.CompletableFuture<T> r0 = r9.src
                r1 = r0
                r2 = 0
                if (r0 == 0) goto L4b
                java.lang.Object r0 = r1.result
                r3 = r0
                if (r0 == 0) goto L4b
                java.util.concurrent.CompletableFuture<U> r0 = r9.snd
                r4 = r0
                if (r0 == 0) goto L4b
                java.lang.Object r0 = r4.result
                r5 = r0
                if (r0 == 0) goto L4b
                java.util.concurrent.CompletableFuture<V> r0 = r9.dep
                r6 = r0
                if (r0 != 0) goto L1b
                goto L4b
            L1b:
                java.lang.Object r0 = r6.result
                if (r0 != 0) goto L40
                boolean r0 = r3 instanceof java.util.concurrent.CompletableFuture.AltResult
                if (r0 == 0) goto L2c
                r0 = r3
                r7 = r3
                java.util.concurrent.CompletableFuture$AltResult r7 = (java.util.concurrent.CompletableFuture.AltResult) r7
                java.lang.Throwable r7 = r7.ex
                r8 = r7
                if (r7 != 0) goto L39
            L2c:
                boolean r0 = r5 instanceof java.util.concurrent.CompletableFuture.AltResult
                if (r0 == 0) goto L3d
                r0 = r5
                r7 = r5
                java.util.concurrent.CompletableFuture$AltResult r7 = (java.util.concurrent.CompletableFuture.AltResult) r7
                java.lang.Throwable r7 = r7.ex
                r8 = r7
                if (r7 == 0) goto L3d
            L39:
                r6.completeThrowable(r8, r0)
                goto L40
            L3d:
                r6.completeNull()
            L40:
                r9.src = r2
                r9.snd = r2
                r9.dep = r2
                java.util.concurrent.CompletableFuture r0 = r6.postFire(r1, r4, r10)
                return r0
            L4b:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: java.util.concurrent.CompletableFuture.BiRelay.tryFire(int):java.util.concurrent.CompletableFuture");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0047, code lost:
    
        if (r7 == null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0056, code lost:
    
        r0.result = encodeThrowable(r8, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0054, code lost:
    
        if (r7 != null) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static java.util.concurrent.CompletableFuture<java.lang.Void> andTree(java.util.concurrent.CompletableFuture<?>[] r9, int r10, int r11) {
        /*
            java.util.concurrent.CompletableFuture r0 = new java.util.concurrent.CompletableFuture
            r0.<init>()
            if (r10 <= r11) goto Ld
            java.util.concurrent.CompletableFuture$AltResult r1 = java.util.concurrent.CompletableFuture.NIL
            r0.result = r1
            goto L6a
        Ld:
            int r1 = r10 + r11
            int r1 = r1 >>> 1
            if (r10 != r1) goto L16
            r2 = r9[r10]
            goto L1a
        L16:
            java.util.concurrent.CompletableFuture r2 = andTree(r9, r10, r1)
        L1a:
            r3 = r2
            if (r2 == 0) goto L6b
            if (r10 != r11) goto L21
            r2 = r3
            goto L2e
        L21:
            int r2 = r1 + 1
            if (r11 != r2) goto L28
            r2 = r9[r11]
            goto L2e
        L28:
            int r2 = r1 + 1
            java.util.concurrent.CompletableFuture r2 = andTree(r9, r2, r11)
        L2e:
            r4 = r2
            if (r2 == 0) goto L6b
            java.lang.Object r2 = r3.result
            r5 = r2
            if (r2 == 0) goto L62
            java.lang.Object r2 = r4.result
            r6 = r2
            if (r2 != 0) goto L3c
            goto L62
        L3c:
            boolean r2 = r5 instanceof java.util.concurrent.CompletableFuture.AltResult
            if (r2 == 0) goto L49
            r2 = r5
            r7 = r5
            java.util.concurrent.CompletableFuture$AltResult r7 = (java.util.concurrent.CompletableFuture.AltResult) r7
            java.lang.Throwable r7 = r7.ex
            r8 = r7
            if (r7 != 0) goto L56
        L49:
            boolean r2 = r6 instanceof java.util.concurrent.CompletableFuture.AltResult
            if (r2 == 0) goto L5d
            r2 = r6
            r7 = r6
            java.util.concurrent.CompletableFuture$AltResult r7 = (java.util.concurrent.CompletableFuture.AltResult) r7
            java.lang.Throwable r7 = r7.ex
            r8 = r7
            if (r7 == 0) goto L5d
        L56:
            java.lang.Object r7 = encodeThrowable(r8, r2)
            r0.result = r7
            goto L6a
        L5d:
            java.util.concurrent.CompletableFuture$AltResult r2 = java.util.concurrent.CompletableFuture.NIL
            r0.result = r2
            goto L6a
        L62:
            java.util.concurrent.CompletableFuture$BiRelay r2 = new java.util.concurrent.CompletableFuture$BiRelay
            r2.<init>(r0, r3, r4)
            r3.bipush(r4, r2)
        L6a:
            return r0
        L6b:
            java.lang.NullPointerException r2 = new java.lang.NullPointerException
            r2.<init>()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: java.util.concurrent.CompletableFuture.andTree(java.util.concurrent.CompletableFuture[], int, int):java.util.concurrent.CompletableFuture");
    }

    final void orpush(CompletableFuture<?> b, BiCompletion<?, ?, ?> c) {
        if (c == null) {
            return;
        }
        while (true) {
            if (tryPushStack(c)) {
                break;
            } else if (this.result != null) {
                (void) NEXT.set(c, null);
                break;
            }
        }
        if (this.result != null) {
            c.tryFire(0);
        } else {
            b.unipush(new CoCompletion(c));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class OrApply<T, U extends T, V> extends BiCompletion<T, U, V> {
        Function<? super T, ? extends V> fn;

        OrApply(Executor executor, CompletableFuture<V> dep, CompletableFuture<T> src, CompletableFuture<U> snd, Function<? super T, ? extends V> fn) {
            super(executor, dep, src, snd);
            this.fn = fn;
        }

        /* JADX WARN: Code restructure failed: missing block: B:8:0x0013, code lost:
        
            if (r0 != null) goto L10;
         */
        @Override // java.util.concurrent.CompletableFuture.Completion
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        final java.util.concurrent.CompletableFuture<V> tryFire(int r9) {
            /*
                r8 = this;
                java.util.concurrent.CompletableFuture<T> r0 = r8.src
                r1 = r0
                r2 = 0
                if (r0 == 0) goto L59
                java.util.concurrent.CompletableFuture<U> r0 = r8.snd
                r3 = r0
                if (r0 == 0) goto L59
                java.lang.Object r0 = r1.result
                r4 = r0
                if (r0 != 0) goto L15
                java.lang.Object r0 = r3.result
                r4 = r0
                if (r0 == 0) goto L59
            L15:
                java.util.concurrent.CompletableFuture<V> r0 = r8.dep
                r5 = r0
                if (r0 == 0) goto L59
                java.util.function.Function<? super T, ? extends V> r0 = r8.fn
                r6 = r0
                if (r0 != 0) goto L20
                goto L59
            L20:
                java.lang.Object r0 = r5.result
                if (r0 != 0) goto L4c
                if (r9 > 0) goto L2d
                boolean r0 = r8.claim()     // Catch: java.lang.Throwable -> L48
                if (r0 != 0) goto L2d
                return r2
            L2d:
                boolean r0 = r4 instanceof java.util.concurrent.CompletableFuture.AltResult     // Catch: java.lang.Throwable -> L48
                if (r0 == 0) goto L3e
                r0 = r4
                java.util.concurrent.CompletableFuture$AltResult r0 = (java.util.concurrent.CompletableFuture.AltResult) r0     // Catch: java.lang.Throwable -> L48
                java.lang.Throwable r0 = r0.ex     // Catch: java.lang.Throwable -> L48
                r7 = r0
                if (r0 == 0) goto L3d
                r5.completeThrowable(r7, r4)     // Catch: java.lang.Throwable -> L48
                goto L4c
            L3d:
                r4 = 0
            L3e:
                r0 = r4
                java.lang.Object r7 = r6.apply(r0)     // Catch: java.lang.Throwable -> L48
                r5.completeValue(r7)     // Catch: java.lang.Throwable -> L48
                goto L4c
            L48:
                r0 = move-exception
                r5.completeThrowable(r0)
            L4c:
                r8.src = r2
                r8.snd = r2
                r8.dep = r2
                r8.fn = r2
                java.util.concurrent.CompletableFuture r0 = r5.postFire(r1, r3, r9)
                return r0
            L59:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: java.util.concurrent.CompletableFuture.OrApply.tryFire(int):java.util.concurrent.CompletableFuture");
        }
    }

    private <U extends T, V> CompletableFuture<V> orApplyStage(Executor executor, CompletionStage<U> completionStage, Function<? super T, ? extends V> function) {
        CompletableFuture<U> completableFuture;
        if (function == null || (completableFuture = completionStage.toCompletableFuture()) == null) {
            throw new NullPointerException();
        }
        CompletableFuture completableFuture2 = this;
        Object obj = this.result;
        Object obj2 = obj;
        if (obj == null) {
            completableFuture2 = completableFuture;
            Object obj3 = completableFuture.result;
            if (obj3 == null) {
                CompletableFuture<V> completableFuture3 = (CompletableFuture<V>) newIncompleteFuture();
                orpush(completableFuture, new OrApply(executor, completableFuture3, this, completableFuture, function));
                return completableFuture3;
            }
            obj2 = obj3;
        }
        return completableFuture2.uniApplyNow(obj2, executor, function);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class OrAccept<T, U extends T> extends BiCompletion<T, U, Void> {
        Consumer<? super T> fn;

        OrAccept(Executor executor, CompletableFuture<Void> dep, CompletableFuture<T> src, CompletableFuture<U> snd, Consumer<? super T> fn) {
            super(executor, dep, src, snd);
            this.fn = fn;
        }

        /* JADX WARN: Code restructure failed: missing block: B:8:0x0013, code lost:
        
            if (r0 != null) goto L10;
         */
        @Override // java.util.concurrent.CompletableFuture.Completion
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        final java.util.concurrent.CompletableFuture<java.lang.Void> tryFire(int r9) {
            /*
                r8 = this;
                java.util.concurrent.CompletableFuture<T> r0 = r8.src
                r1 = r0
                r2 = 0
                if (r0 == 0) goto L58
                java.util.concurrent.CompletableFuture<U> r0 = r8.snd
                r3 = r0
                if (r0 == 0) goto L58
                java.lang.Object r0 = r1.result
                r4 = r0
                if (r0 != 0) goto L15
                java.lang.Object r0 = r3.result
                r4 = r0
                if (r0 == 0) goto L58
            L15:
                java.util.concurrent.CompletableFuture<V> r0 = r8.dep
                r5 = r0
                if (r0 == 0) goto L58
                java.util.function.Consumer<? super T> r0 = r8.fn
                r6 = r0
                if (r0 != 0) goto L20
                goto L58
            L20:
                java.lang.Object r0 = r5.result
                if (r0 != 0) goto L4b
                if (r9 > 0) goto L2d
                boolean r0 = r8.claim()     // Catch: java.lang.Throwable -> L47
                if (r0 != 0) goto L2d
                return r2
            L2d:
                boolean r0 = r4 instanceof java.util.concurrent.CompletableFuture.AltResult     // Catch: java.lang.Throwable -> L47
                if (r0 == 0) goto L3e
                r0 = r4
                java.util.concurrent.CompletableFuture$AltResult r0 = (java.util.concurrent.CompletableFuture.AltResult) r0     // Catch: java.lang.Throwable -> L47
                java.lang.Throwable r0 = r0.ex     // Catch: java.lang.Throwable -> L47
                r7 = r0
                if (r0 == 0) goto L3d
                r5.completeThrowable(r7, r4)     // Catch: java.lang.Throwable -> L47
                goto L4b
            L3d:
                r4 = 0
            L3e:
                r0 = r4
                r6.accept(r0)     // Catch: java.lang.Throwable -> L47
                r5.completeNull()     // Catch: java.lang.Throwable -> L47
                goto L4b
            L47:
                r0 = move-exception
                r5.completeThrowable(r0)
            L4b:
                r8.src = r2
                r8.snd = r2
                r8.dep = r2
                r8.fn = r2
                java.util.concurrent.CompletableFuture r0 = r5.postFire(r1, r3, r9)
                return r0
            L58:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: java.util.concurrent.CompletableFuture.OrAccept.tryFire(int):java.util.concurrent.CompletableFuture");
        }
    }

    private <U extends T> CompletableFuture<Void> orAcceptStage(Executor e, CompletionStage<U> o, Consumer<? super T> f) {
        CompletableFuture<T> completableFuture;
        if (f == null || (completableFuture = o.toCompletableFuture()) == null) {
            throw new NullPointerException();
        }
        CompletableFuture<T> completableFuture2 = this;
        Object obj = this.result;
        Object r = obj;
        if (obj == null) {
            completableFuture2 = completableFuture;
            Object r2 = completableFuture.result;
            if (r2 == null) {
                CompletableFuture newIncompleteFuture = newIncompleteFuture();
                orpush(completableFuture, new OrAccept(e, newIncompleteFuture, this, completableFuture, f));
                return newIncompleteFuture;
            }
            r = r2;
        }
        return completableFuture2.uniAcceptNow(r, e, f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class OrRun<T, U> extends BiCompletion<T, U, Void> {
        Runnable fn;

        OrRun(Executor executor, CompletableFuture<Void> dep, CompletableFuture<T> src, CompletableFuture<U> snd, Runnable fn) {
            super(executor, dep, src, snd);
            this.fn = fn;
        }

        /* JADX WARN: Code restructure failed: missing block: B:8:0x0013, code lost:
        
            if (r0 != null) goto L10;
         */
        @Override // java.util.concurrent.CompletableFuture.Completion
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        final java.util.concurrent.CompletableFuture<java.lang.Void> tryFire(int r9) {
            /*
                r8 = this;
                java.util.concurrent.CompletableFuture<T> r0 = r8.src
                r1 = r0
                r2 = 0
                if (r0 == 0) goto L55
                java.util.concurrent.CompletableFuture<U> r0 = r8.snd
                r3 = r0
                if (r0 == 0) goto L55
                java.lang.Object r0 = r1.result
                r4 = r0
                if (r0 != 0) goto L15
                java.lang.Object r0 = r3.result
                r4 = r0
                if (r0 == 0) goto L55
            L15:
                java.util.concurrent.CompletableFuture<V> r0 = r8.dep
                r5 = r0
                if (r0 == 0) goto L55
                java.lang.Runnable r0 = r8.fn
                r6 = r0
                if (r0 != 0) goto L20
                goto L55
            L20:
                java.lang.Object r0 = r5.result
                if (r0 != 0) goto L48
                if (r9 > 0) goto L2d
                boolean r0 = r8.claim()     // Catch: java.lang.Throwable -> L44
                if (r0 != 0) goto L2d
                return r2
            L2d:
                boolean r0 = r4 instanceof java.util.concurrent.CompletableFuture.AltResult     // Catch: java.lang.Throwable -> L44
                if (r0 == 0) goto L3d
                r0 = r4
                java.util.concurrent.CompletableFuture$AltResult r0 = (java.util.concurrent.CompletableFuture.AltResult) r0     // Catch: java.lang.Throwable -> L44
                java.lang.Throwable r0 = r0.ex     // Catch: java.lang.Throwable -> L44
                r7 = r0
                if (r0 == 0) goto L3d
                r5.completeThrowable(r7, r4)     // Catch: java.lang.Throwable -> L44
                goto L43
            L3d:
                r6.run()     // Catch: java.lang.Throwable -> L44
                r5.completeNull()     // Catch: java.lang.Throwable -> L44
            L43:
                goto L48
            L44:
                r0 = move-exception
                r5.completeThrowable(r0)
            L48:
                r8.src = r2
                r8.snd = r2
                r8.dep = r2
                r8.fn = r2
                java.util.concurrent.CompletableFuture r0 = r5.postFire(r1, r3, r9)
                return r0
            L55:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: java.util.concurrent.CompletableFuture.OrRun.tryFire(int):java.util.concurrent.CompletableFuture");
        }
    }

    private CompletableFuture<Void> orRunStage(Executor e, CompletionStage<?> o, Runnable f) {
        CompletableFuture<T> completableFuture;
        if (f == null || (completableFuture = o.toCompletableFuture()) == null) {
            throw new NullPointerException();
        }
        CompletableFuture<T> completableFuture2 = this;
        Object obj = this.result;
        Object r = obj;
        if (obj == null) {
            completableFuture2 = completableFuture;
            Object r2 = completableFuture.result;
            if (r2 == null) {
                CompletableFuture newIncompleteFuture = newIncompleteFuture();
                orpush(completableFuture, new OrRun(e, newIncompleteFuture, this, completableFuture, f));
                return newIncompleteFuture;
            }
            r = r2;
        }
        return completableFuture2.uniRunNow(r, e, f);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    static class AnyOf extends Completion {
        CompletableFuture<Object> dep;
        CompletableFuture<?> src;
        CompletableFuture<?>[] srcs;

        AnyOf(CompletableFuture<Object> dep, CompletableFuture<?> src, CompletableFuture<?>[] srcs) {
            this.dep = dep;
            this.src = src;
            this.srcs = srcs;
        }

        @Override // java.util.concurrent.CompletableFuture.Completion
        final CompletableFuture<Object> tryFire(int mode) {
            Object r;
            CompletableFuture<Object> d;
            CompletableFuture<?>[] as;
            CompletableFuture<?> a = this.src;
            if (a == null || (r = a.result) == null || (d = this.dep) == null || (as = this.srcs) == null) {
                return null;
            }
            this.src = null;
            this.dep = null;
            this.srcs = null;
            if (d.completeRelay(r)) {
                for (CompletableFuture<?> b : as) {
                    if (b != a) {
                        b.cleanStack();
                    }
                }
                if (mode < 0) {
                    return d;
                }
                d.postComplete();
            }
            return null;
        }

        @Override // java.util.concurrent.CompletableFuture.Completion
        final boolean isLive() {
            CompletableFuture<Object> d = this.dep;
            return d != null && d.result == null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class AsyncSupply<T> extends ForkJoinTask<Void> implements Runnable, AsynchronousCompletionTask {
        CompletableFuture<T> dep;
        Supplier<? extends T> fn;

        AsyncSupply(CompletableFuture<T> dep, Supplier<? extends T> fn) {
            this.dep = dep;
            this.fn = fn;
        }

        @Override // java.util.concurrent.ForkJoinTask
        public final Void getRawResult() {
            return null;
        }

        @Override // java.util.concurrent.ForkJoinTask
        public final void setRawResult(Void v) {
        }

        @Override // java.util.concurrent.ForkJoinTask
        public final boolean exec() {
            run();
            return false;
        }

        @Override // java.lang.Runnable
        public void run() {
            Supplier<? extends T> f;
            CompletableFuture<T> d = this.dep;
            if (d != null && (f = this.fn) != null) {
                this.dep = null;
                this.fn = null;
                if (d.result == null) {
                    try {
                        d.completeValue(f.get());
                    } catch (Throwable ex) {
                        d.completeThrowable(ex);
                    }
                }
                d.postComplete();
            }
        }
    }

    static <U> CompletableFuture<U> asyncSupplyStage(Executor e, Supplier<U> f) {
        if (f == null) {
            throw new NullPointerException();
        }
        CompletableFuture<U> d = new CompletableFuture<>();
        e.execute(new AsyncSupply(d, f));
        return d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class AsyncRun extends ForkJoinTask<Void> implements Runnable, AsynchronousCompletionTask {
        CompletableFuture<Void> dep;
        Runnable fn;

        AsyncRun(CompletableFuture<Void> dep, Runnable fn) {
            this.dep = dep;
            this.fn = fn;
        }

        @Override // java.util.concurrent.ForkJoinTask
        public final Void getRawResult() {
            return null;
        }

        @Override // java.util.concurrent.ForkJoinTask
        public final void setRawResult(Void v) {
        }

        @Override // java.util.concurrent.ForkJoinTask
        public final boolean exec() {
            run();
            return false;
        }

        @Override // java.lang.Runnable
        public void run() {
            Runnable f;
            CompletableFuture<Void> d = this.dep;
            if (d != null && (f = this.fn) != null) {
                this.dep = null;
                this.fn = null;
                if (d.result == null) {
                    try {
                        f.run();
                        d.completeNull();
                    } catch (Throwable ex) {
                        d.completeThrowable(ex);
                    }
                }
                d.postComplete();
            }
        }
    }

    static CompletableFuture<Void> asyncRunStage(Executor e, Runnable f) {
        if (f == null) {
            throw new NullPointerException();
        }
        CompletableFuture<Void> d = new CompletableFuture<>();
        e.execute(new AsyncRun(d, f));
        return d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class Signaller extends Completion implements ForkJoinPool.ManagedBlocker {
        final long deadline;
        boolean interrupted;
        final boolean interruptible;
        long nanos;
        volatile Thread thread = Thread.currentThread();

        Signaller(boolean interruptible, long nanos, long deadline) {
            this.interruptible = interruptible;
            this.nanos = nanos;
            this.deadline = deadline;
        }

        @Override // java.util.concurrent.CompletableFuture.Completion
        final CompletableFuture<?> tryFire(int ignore) {
            Thread w = this.thread;
            if (w != null) {
                this.thread = null;
                LockSupport.unpark(w);
            }
            return null;
        }

        @Override // java.util.concurrent.ForkJoinPool.ManagedBlocker
        public boolean isReleasable() {
            if (Thread.interrupted()) {
                this.interrupted = true;
            }
            if (this.interrupted && this.interruptible) {
                return true;
            }
            if (this.deadline != 0) {
                if (this.nanos <= 0) {
                    return true;
                }
                long nanoTime = this.deadline - System.nanoTime();
                this.nanos = nanoTime;
                if (nanoTime <= 0) {
                    return true;
                }
            }
            return this.thread == null;
        }

        @Override // java.util.concurrent.ForkJoinPool.ManagedBlocker
        public boolean block() {
            while (!isReleasable()) {
                if (this.deadline == 0) {
                    LockSupport.park(this);
                } else {
                    LockSupport.parkNanos(this, this.nanos);
                }
            }
            return true;
        }

        @Override // java.util.concurrent.CompletableFuture.Completion
        final boolean isLive() {
            return this.thread != null;
        }
    }

    private Object waitingGet(boolean interruptible) {
        if (interruptible && Thread.interrupted()) {
            return null;
        }
        Signaller q = null;
        boolean queued = false;
        while (true) {
            Object r = this.result;
            if (r == null) {
                if (q == null) {
                    q = new Signaller(interruptible, 0L, 0L);
                    if (Thread.currentThread() instanceof ForkJoinWorkerThread) {
                        ForkJoinPool.helpAsyncBlocker(defaultExecutor(), q);
                    }
                } else if (!queued) {
                    queued = tryPushStack(q);
                } else {
                    if (interruptible && q.interrupted) {
                        q.thread = null;
                        cleanStack();
                        return null;
                    }
                    try {
                        ForkJoinPool.managedBlock(q);
                    } catch (InterruptedException e) {
                        q.interrupted = true;
                    }
                }
            } else {
                if (q != null) {
                    q.thread = null;
                    if (q.interrupted) {
                        Thread.currentThread().interrupt();
                    }
                }
                postComplete();
                return r;
            }
        }
    }

    private Object timedGet(long nanos) throws TimeoutException {
        boolean interrupted;
        Object r;
        boolean interrupted2;
        long d = System.nanoTime() + nanos;
        long deadline = d == 0 ? 1L : d;
        boolean interrupted3 = false;
        Object r2 = null;
        boolean queued = false;
        Signaller q = null;
        long nanos2 = nanos;
        while (true) {
            if (interrupted3) {
                break;
            }
            interrupted = Thread.interrupted();
            if (interrupted) {
                interrupted3 = interrupted;
                break;
            }
            r = this.result;
            if (r == null && nanos2 > 0) {
                if (q == null) {
                    q = new Signaller(true, nanos2, deadline);
                    if (Thread.currentThread() instanceof ForkJoinWorkerThread) {
                        ForkJoinPool.helpAsyncBlocker(defaultExecutor(), q);
                    }
                    interrupted3 = interrupted;
                    r2 = r;
                } else if (!queued) {
                    queued = tryPushStack(q);
                    interrupted3 = interrupted;
                    r2 = r;
                } else {
                    try {
                        ForkJoinPool.managedBlock(q);
                        interrupted2 = q.interrupted;
                    } catch (InterruptedException e) {
                    }
                    try {
                        nanos2 = q.nanos;
                        interrupted3 = interrupted2;
                        r2 = r;
                    } catch (InterruptedException e2) {
                        interrupted3 = true;
                        r2 = r;
                    }
                }
            }
        }
        interrupted3 = interrupted;
        r2 = r;
        if (q != null) {
            q.thread = null;
            if (r2 == null) {
                cleanStack();
            }
        }
        if (r2 != null) {
            if (interrupted3) {
                Thread.currentThread().interrupt();
            }
            postComplete();
            return r2;
        }
        if (interrupted3) {
            return null;
        }
        throw new TimeoutException();
    }

    public CompletableFuture() {
    }

    CompletableFuture(Object r) {
        (void) RESULT.setRelease(this, r);
    }

    public static <U> CompletableFuture<U> supplyAsync(Supplier<U> supplier) {
        return asyncSupplyStage(ASYNC_POOL, supplier);
    }

    public static <U> CompletableFuture<U> supplyAsync(Supplier<U> supplier, Executor executor) {
        return asyncSupplyStage(screenExecutor(executor), supplier);
    }

    public static CompletableFuture<Void> runAsync(Runnable runnable) {
        return asyncRunStage(ASYNC_POOL, runnable);
    }

    public static CompletableFuture<Void> runAsync(Runnable runnable, Executor executor) {
        return asyncRunStage(screenExecutor(executor), runnable);
    }

    public static <U> CompletableFuture<U> completedFuture(U value) {
        return new CompletableFuture<>(value == null ? NIL : value);
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.result != null;
    }

    @Override // java.util.concurrent.Future
    public T get() throws InterruptedException, ExecutionException {
        Object obj = this.result;
        Object obj2 = obj;
        if (obj == null) {
            obj2 = waitingGet(true);
        }
        return (T) reportGet(obj2);
    }

    @Override // java.util.concurrent.Future
    public T get(long j, TimeUnit timeUnit) throws InterruptedException, ExecutionException, TimeoutException {
        long nanos = timeUnit.toNanos(j);
        Object obj = this.result;
        Object obj2 = obj;
        if (obj == null) {
            obj2 = timedGet(nanos);
        }
        return (T) reportGet(obj2);
    }

    public T join() {
        Object obj = this.result;
        Object obj2 = obj;
        if (obj == null) {
            obj2 = waitingGet(false);
        }
        return (T) reportJoin(obj2);
    }

    public T getNow(T t) {
        Object obj = this.result;
        return obj == null ? t : (T) reportJoin(obj);
    }

    public boolean complete(T value) {
        boolean triggered = completeValue(value);
        postComplete();
        return triggered;
    }

    public boolean completeExceptionally(Throwable ex) {
        if (ex == null) {
            throw new NullPointerException();
        }
        boolean triggered = internalComplete(new AltResult(ex));
        postComplete();
        return triggered;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.CompletionStage
    public <U> CompletableFuture<U> thenApply(Function<? super T, ? extends U> function) {
        return (CompletableFuture<U>) uniApplyStage(null, function);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.CompletionStage
    public <U> CompletableFuture<U> thenApplyAsync(Function<? super T, ? extends U> function) {
        return (CompletableFuture<U>) uniApplyStage(defaultExecutor(), function);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.CompletionStage
    public <U> CompletableFuture<U> thenApplyAsync(Function<? super T, ? extends U> function, Executor executor) {
        return (CompletableFuture<U>) uniApplyStage(screenExecutor(executor), function);
    }

    @Override // java.util.concurrent.CompletionStage
    public CompletableFuture<Void> thenAccept(Consumer<? super T> action) {
        return uniAcceptStage(null, action);
    }

    @Override // java.util.concurrent.CompletionStage
    public CompletableFuture<Void> thenAcceptAsync(Consumer<? super T> action) {
        return uniAcceptStage(defaultExecutor(), action);
    }

    @Override // java.util.concurrent.CompletionStage
    public CompletableFuture<Void> thenAcceptAsync(Consumer<? super T> action, Executor executor) {
        return uniAcceptStage(screenExecutor(executor), action);
    }

    @Override // java.util.concurrent.CompletionStage
    public CompletableFuture<Void> thenRun(Runnable action) {
        return uniRunStage(null, action);
    }

    @Override // java.util.concurrent.CompletionStage
    public CompletableFuture<Void> thenRunAsync(Runnable action) {
        return uniRunStage(defaultExecutor(), action);
    }

    @Override // java.util.concurrent.CompletionStage
    public CompletableFuture<Void> thenRunAsync(Runnable action, Executor executor) {
        return uniRunStage(screenExecutor(executor), action);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.CompletionStage
    public <U, V> CompletableFuture<V> thenCombine(CompletionStage<? extends U> completionStage, BiFunction<? super T, ? super U, ? extends V> fn) {
        return biApplyStage(null, completionStage, fn);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.CompletionStage
    public <U, V> CompletableFuture<V> thenCombineAsync(CompletionStage<? extends U> completionStage, BiFunction<? super T, ? super U, ? extends V> fn) {
        return biApplyStage(defaultExecutor(), completionStage, fn);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.CompletionStage
    public <U, V> CompletableFuture<V> thenCombineAsync(CompletionStage<? extends U> completionStage, BiFunction<? super T, ? super U, ? extends V> fn, Executor executor) {
        return biApplyStage(screenExecutor(executor), completionStage, fn);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.CompletionStage
    public <U> CompletableFuture<Void> thenAcceptBoth(CompletionStage<? extends U> completionStage, BiConsumer<? super T, ? super U> action) {
        return biAcceptStage(null, completionStage, action);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.CompletionStage
    public <U> CompletableFuture<Void> thenAcceptBothAsync(CompletionStage<? extends U> completionStage, BiConsumer<? super T, ? super U> action) {
        return biAcceptStage(defaultExecutor(), completionStage, action);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.CompletionStage
    public <U> CompletableFuture<Void> thenAcceptBothAsync(CompletionStage<? extends U> completionStage, BiConsumer<? super T, ? super U> action, Executor executor) {
        return biAcceptStage(screenExecutor(executor), completionStage, action);
    }

    @Override // java.util.concurrent.CompletionStage
    public CompletableFuture<Void> runAfterBoth(CompletionStage<?> other, Runnable action) {
        return biRunStage(null, other, action);
    }

    @Override // java.util.concurrent.CompletionStage
    public CompletableFuture<Void> runAfterBothAsync(CompletionStage<?> other, Runnable action) {
        return biRunStage(defaultExecutor(), other, action);
    }

    @Override // java.util.concurrent.CompletionStage
    public CompletableFuture<Void> runAfterBothAsync(CompletionStage<?> other, Runnable action, Executor executor) {
        return biRunStage(screenExecutor(executor), other, action);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.CompletionStage
    public <U> CompletableFuture<U> applyToEither(CompletionStage<? extends T> completionStage, Function<? super T, U> function) {
        return (CompletableFuture<U>) orApplyStage(null, completionStage, function);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.CompletionStage
    public <U> CompletableFuture<U> applyToEitherAsync(CompletionStage<? extends T> completionStage, Function<? super T, U> function) {
        return (CompletableFuture<U>) orApplyStage(defaultExecutor(), completionStage, function);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.CompletionStage
    public <U> CompletableFuture<U> applyToEitherAsync(CompletionStage<? extends T> completionStage, Function<? super T, U> function, Executor executor) {
        return (CompletableFuture<U>) orApplyStage(screenExecutor(executor), completionStage, function);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.CompletionStage
    public CompletableFuture<Void> acceptEither(CompletionStage<? extends T> completionStage, Consumer<? super T> action) {
        return orAcceptStage(null, completionStage, action);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.CompletionStage
    public CompletableFuture<Void> acceptEitherAsync(CompletionStage<? extends T> completionStage, Consumer<? super T> action) {
        return orAcceptStage(defaultExecutor(), completionStage, action);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.CompletionStage
    public CompletableFuture<Void> acceptEitherAsync(CompletionStage<? extends T> completionStage, Consumer<? super T> action, Executor executor) {
        return orAcceptStage(screenExecutor(executor), completionStage, action);
    }

    @Override // java.util.concurrent.CompletionStage
    public CompletableFuture<Void> runAfterEither(CompletionStage<?> other, Runnable action) {
        return orRunStage(null, other, action);
    }

    @Override // java.util.concurrent.CompletionStage
    public CompletableFuture<Void> runAfterEitherAsync(CompletionStage<?> other, Runnable action) {
        return orRunStage(defaultExecutor(), other, action);
    }

    @Override // java.util.concurrent.CompletionStage
    public CompletableFuture<Void> runAfterEitherAsync(CompletionStage<?> other, Runnable action, Executor executor) {
        return orRunStage(screenExecutor(executor), other, action);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.CompletionStage
    public <U> CompletableFuture<U> thenCompose(Function<? super T, ? extends CompletionStage<U>> function) {
        return (CompletableFuture<U>) uniComposeStage(null, function);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.CompletionStage
    public <U> CompletableFuture<U> thenComposeAsync(Function<? super T, ? extends CompletionStage<U>> function) {
        return (CompletableFuture<U>) uniComposeStage(defaultExecutor(), function);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.CompletionStage
    public <U> CompletableFuture<U> thenComposeAsync(Function<? super T, ? extends CompletionStage<U>> function, Executor executor) {
        return (CompletableFuture<U>) uniComposeStage(screenExecutor(executor), function);
    }

    @Override // java.util.concurrent.CompletionStage
    public CompletableFuture<T> whenComplete(BiConsumer<? super T, ? super Throwable> action) {
        return uniWhenCompleteStage(null, action);
    }

    @Override // java.util.concurrent.CompletionStage
    public CompletableFuture<T> whenCompleteAsync(BiConsumer<? super T, ? super Throwable> action) {
        return uniWhenCompleteStage(defaultExecutor(), action);
    }

    @Override // java.util.concurrent.CompletionStage
    public CompletableFuture<T> whenCompleteAsync(BiConsumer<? super T, ? super Throwable> action, Executor executor) {
        return uniWhenCompleteStage(screenExecutor(executor), action);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.CompletionStage
    public <U> CompletableFuture<U> handle(BiFunction<? super T, Throwable, ? extends U> biFunction) {
        return (CompletableFuture<U>) uniHandleStage(null, biFunction);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.CompletionStage
    public <U> CompletableFuture<U> handleAsync(BiFunction<? super T, Throwable, ? extends U> biFunction) {
        return (CompletableFuture<U>) uniHandleStage(defaultExecutor(), biFunction);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.CompletionStage
    public <U> CompletableFuture<U> handleAsync(BiFunction<? super T, Throwable, ? extends U> biFunction, Executor executor) {
        return (CompletableFuture<U>) uniHandleStage(screenExecutor(executor), biFunction);
    }

    @Override // java.util.concurrent.CompletionStage
    public CompletableFuture<T> toCompletableFuture() {
        return this;
    }

    @Override // java.util.concurrent.CompletionStage
    public CompletableFuture<T> exceptionally(Function<Throwable, ? extends T> fn) {
        return uniExceptionallyStage(null, fn);
    }

    @Override // java.util.concurrent.CompletionStage
    public CompletableFuture<T> exceptionallyAsync(Function<Throwable, ? extends T> fn) {
        return uniExceptionallyStage(defaultExecutor(), fn);
    }

    @Override // java.util.concurrent.CompletionStage
    public CompletableFuture<T> exceptionallyAsync(Function<Throwable, ? extends T> fn, Executor executor) {
        return uniExceptionallyStage(screenExecutor(executor), fn);
    }

    @Override // java.util.concurrent.CompletionStage
    public CompletableFuture<T> exceptionallyCompose(Function<Throwable, ? extends CompletionStage<T>> fn) {
        return uniComposeExceptionallyStage(null, fn);
    }

    @Override // java.util.concurrent.CompletionStage
    public CompletableFuture<T> exceptionallyComposeAsync(Function<Throwable, ? extends CompletionStage<T>> fn) {
        return uniComposeExceptionallyStage(defaultExecutor(), fn);
    }

    @Override // java.util.concurrent.CompletionStage
    public CompletableFuture<T> exceptionallyComposeAsync(Function<Throwable, ? extends CompletionStage<T>> fn, Executor executor) {
        return uniComposeExceptionallyStage(screenExecutor(executor), fn);
    }

    public static CompletableFuture<Void> allOf(CompletableFuture<?>... cfs) {
        return andTree(cfs, 0, cfs.length - 1);
    }

    public static CompletableFuture<Object> anyOf(CompletableFuture<?>... cfs) {
        int n = cfs.length;
        if (n <= 1) {
            if (n == 0) {
                return new CompletableFuture<>();
            }
            return uniCopyStage(cfs[0]);
        }
        for (CompletableFuture<?> completableFuture : cfs) {
            Object r = completableFuture.result;
            if (r != null) {
                return new CompletableFuture<>(encodeRelay(r));
            }
        }
        CompletableFuture<?>[] cfs2 = (CompletableFuture[]) cfs.clone();
        CompletableFuture<Object> d = new CompletableFuture<>();
        for (CompletableFuture<?> cf : cfs2) {
            cf.unipush(new AnyOf(d, cf, cfs2));
        }
        if (d.result != null) {
            int i = 0;
            int len = cfs2.length;
            while (i < len) {
                if (cfs2[i].result != null) {
                    while (true) {
                        i++;
                        if (i < len) {
                            if (cfs2[i].result == null) {
                                cfs2[i].cleanStack();
                            }
                        }
                    }
                }
                i++;
            }
        }
        return d;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean mayInterruptIfRunning) {
        boolean cancelled = this.result == null && internalComplete(new AltResult(new CancellationException()));
        postComplete();
        return cancelled || isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        Object r = this.result;
        return (r instanceof AltResult) && (((AltResult) r).ex instanceof CancellationException);
    }

    public boolean isCompletedExceptionally() {
        Object r = this.result;
        return (r instanceof AltResult) && r != NIL;
    }

    public void obtrudeValue(T value) {
        this.result = value == null ? NIL : value;
        postComplete();
    }

    public void obtrudeException(Throwable ex) {
        if (ex == null) {
            throw new NullPointerException();
        }
        this.result = new AltResult(ex);
        postComplete();
    }

    public int getNumberOfDependents() {
        int count = 0;
        for (Completion p = this.stack; p != null; p = p.next) {
            count++;
        }
        return count;
    }

    public String toString() {
        String str;
        Object r = this.result;
        int count = 0;
        for (Completion p = this.stack; p != null; p = p.next) {
            count++;
        }
        StringBuilder append = new StringBuilder().append(super.toString());
        if (r == null) {
            if (count == 0) {
                str = "[Not completed]";
            } else {
                str = "[Not completed, " + count + " dependents]";
            }
        } else if ((r instanceof AltResult) && ((AltResult) r).ex != null) {
            str = "[Completed exceptionally: " + ((Object) ((AltResult) r).ex) + "]";
        } else {
            str = "[Completed normally]";
        }
        return append.append(str).toString();
    }

    public <U> CompletableFuture<U> newIncompleteFuture() {
        return new CompletableFuture<>();
    }

    public Executor defaultExecutor() {
        return ASYNC_POOL;
    }

    public CompletableFuture<T> copy() {
        return uniCopyStage(this);
    }

    public CompletionStage<T> minimalCompletionStage() {
        return uniAsMinimalStage();
    }

    public CompletableFuture<T> completeAsync(Supplier<? extends T> supplier, Executor executor) {
        if (supplier == null || executor == null) {
            throw new NullPointerException();
        }
        executor.execute(new AsyncSupply(this, supplier));
        return this;
    }

    public CompletableFuture<T> completeAsync(Supplier<? extends T> supplier) {
        return completeAsync(supplier, defaultExecutor());
    }

    public CompletableFuture<T> orTimeout(long timeout, TimeUnit unit) {
        if (unit == null) {
            throw new NullPointerException();
        }
        if (this.result == null) {
            whenComplete((BiConsumer) new Canceller(Delayer.delay(new Timeout(this), timeout, unit)));
        }
        return this;
    }

    public CompletableFuture<T> completeOnTimeout(T value, long timeout, TimeUnit unit) {
        if (unit == null) {
            throw new NullPointerException();
        }
        if (this.result == null) {
            whenComplete((BiConsumer) new Canceller(Delayer.delay(new DelayedCompleter(this, value), timeout, unit)));
        }
        return this;
    }

    public static Executor delayedExecutor(long delay, TimeUnit unit, Executor executor) {
        if (unit == null || executor == null) {
            throw new NullPointerException();
        }
        return new DelayedExecutor(delay, unit, executor);
    }

    public static Executor delayedExecutor(long delay, TimeUnit unit) {
        if (unit == null) {
            throw new NullPointerException();
        }
        return new DelayedExecutor(delay, unit, ASYNC_POOL);
    }

    public static <U> CompletionStage<U> completedStage(U value) {
        return new MinimalStage(value == null ? NIL : value);
    }

    public static <U> CompletableFuture<U> failedFuture(Throwable ex) {
        if (ex == null) {
            throw new NullPointerException();
        }
        return new CompletableFuture<>(new AltResult(ex));
    }

    public static <U> CompletionStage<U> failedStage(Throwable ex) {
        if (ex == null) {
            throw new NullPointerException();
        }
        return new MinimalStage(new AltResult(ex));
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    static final class Delayer {
        static final ScheduledThreadPoolExecutor delayer;

        Delayer() {
        }

        static ScheduledFuture<?> delay(Runnable command, long delay, TimeUnit unit) {
            return delayer.schedule(command, delay, unit);
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
        static final class DaemonThreadFactory implements ThreadFactory {
            DaemonThreadFactory() {
            }

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable r) {
                Thread t = new Thread(r);
                t.setDaemon(true);
                t.setName("CompletableFutureDelayScheduler");
                return t;
            }
        }

        static {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new DaemonThreadFactory());
            delayer = scheduledThreadPoolExecutor;
            scheduledThreadPoolExecutor.setRemoveOnCancelPolicy(true);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    static final class DelayedExecutor implements Executor {
        final long delay;
        final Executor executor;
        final TimeUnit unit;

        DelayedExecutor(long delay, TimeUnit unit, Executor executor) {
            this.delay = delay;
            this.unit = unit;
            this.executor = executor;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable r) {
            Delayer.delay(new TaskSubmitter(this.executor, r), this.delay, this.unit);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    static final class TaskSubmitter implements Runnable {
        final Runnable action;
        final Executor executor;

        TaskSubmitter(Executor executor, Runnable action) {
            this.executor = executor;
            this.action = action;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.executor.execute(this.action);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    static final class Timeout implements Runnable {
        final CompletableFuture<?> f;

        Timeout(CompletableFuture<?> f) {
            this.f = f;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f != null && !this.f.isDone()) {
                this.f.completeExceptionally(new TimeoutException());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    static final class DelayedCompleter<U> implements Runnable {
        final CompletableFuture<U> f;
        final U u;

        DelayedCompleter(CompletableFuture<U> f, U u) {
            this.f = f;
            this.u = u;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f != null) {
                this.f.complete(this.u);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    static final class Canceller implements BiConsumer<Object, Throwable> {
        final Future<?> f;

        Canceller(Future<?> f) {
            this.f = f;
        }

        @Override // java.util.function.BiConsumer
        public void accept(Object ignore, Throwable ex) {
            if (ex == null && this.f != null && !this.f.isDone()) {
                this.f.cancel(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class MinimalStage<T> extends CompletableFuture<T> {
        MinimalStage() {
        }

        MinimalStage(Object r) {
            super(r);
        }

        @Override // java.util.concurrent.CompletableFuture
        public <U> CompletableFuture<U> newIncompleteFuture() {
            return new MinimalStage();
        }

        @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
        public T get() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
        public T get(long timeout, TimeUnit unit) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.concurrent.CompletableFuture
        public T getNow(T valueIfAbsent) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.concurrent.CompletableFuture
        public T join() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.concurrent.CompletableFuture
        public boolean complete(T value) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.concurrent.CompletableFuture
        public boolean completeExceptionally(Throwable ex) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
        public boolean cancel(boolean mayInterruptIfRunning) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.concurrent.CompletableFuture
        public void obtrudeValue(T value) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.concurrent.CompletableFuture
        public void obtrudeException(Throwable ex) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
        public boolean isDone() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
        public boolean isCancelled() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.concurrent.CompletableFuture
        public boolean isCompletedExceptionally() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.concurrent.CompletableFuture
        public int getNumberOfDependents() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.concurrent.CompletableFuture
        public CompletableFuture<T> completeAsync(Supplier<? extends T> supplier, Executor executor) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.concurrent.CompletableFuture
        public CompletableFuture<T> completeAsync(Supplier<? extends T> supplier) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.concurrent.CompletableFuture
        public CompletableFuture<T> orTimeout(long timeout, TimeUnit unit) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.concurrent.CompletableFuture
        public CompletableFuture<T> completeOnTimeout(T value, long timeout, TimeUnit unit) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.CompletionStage
        public CompletableFuture<T> toCompletableFuture() {
            Object r = this.result;
            if (r != null) {
                return new CompletableFuture<>(encodeRelay(r));
            }
            CompletableFuture<T> d = new CompletableFuture<>();
            unipush(new UniRelay(d, this));
            return d;
        }
    }
}

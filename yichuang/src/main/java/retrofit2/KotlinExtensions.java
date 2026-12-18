package retrofit2;

import java.lang.reflect.Method;
import kotlin.KotlinNullPointerException;
import kotlin.Result;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import l.e;
import l.h;
import s.f;
import s.k;
import s.r;

/* compiled from: KotlinExtensions.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_17_035.dex */
public final class KotlinExtensions {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: KotlinExtensions.kt */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_17_035.dex */
    public static final class a<T> implements f<T> {
        public final /* synthetic */ CancellableContinuation a;

        public a(CancellableContinuation cancellableContinuation) {
            this.a = cancellableContinuation;
        }

        public void a(s.d<T> dVar, Throwable th) {
            l.m.b.f.f(dVar, "call");
            l.m.b.f.f(th, "t");
            l.j.a aVar = this.a;
            Result.a aVar2 = Result.Companion;
            aVar.resumeWith(Result.m3constructorimpl(e.a(th)));
        }

        public void b(s.d<T> dVar, r<T> rVar) {
            l.m.b.f.f(dVar, "call");
            l.m.b.f.f(rVar, "response");
            if (rVar.d()) {
                Object a = rVar.a();
                if (a == null) {
                    Object i = dVar.S().i(k.class);
                    if (i != null) {
                        l.m.b.f.b(i, "call.request().tag(Invocation::class.java)!!");
                        Method a2 = ((k) i).a();
                        StringBuilder sb = new StringBuilder();
                        sb.append("Response from ");
                        l.m.b.f.b(a2, "method");
                        Class<?> declaringClass = a2.getDeclaringClass();
                        l.m.b.f.b(declaringClass, "method.declaringClass");
                        sb.append(declaringClass.getName());
                        sb.append('.');
                        sb.append(a2.getName());
                        sb.append(" was null but response body type was declared as non-null");
                        KotlinNullPointerException kotlinNullPointerException = new KotlinNullPointerException(sb.toString());
                        l.j.a aVar = this.a;
                        Result.a aVar2 = Result.Companion;
                        aVar.resumeWith(Result.m3constructorimpl(e.a(kotlinNullPointerException)));
                        return;
                    }
                    l.m.b.f.k();
                    throw null;
                }
                l.j.a aVar3 = this.a;
                Result.a aVar4 = Result.Companion;
                aVar3.resumeWith(Result.m3constructorimpl(a));
                return;
            }
            l.j.a aVar5 = this.a;
            HttpException httpException = new HttpException(rVar);
            Result.a aVar6 = Result.Companion;
            aVar5.resumeWith(Result.m3constructorimpl(e.a(httpException)));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: KotlinExtensions.kt */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_17_035.dex */
    public static final class b<T> implements f<T> {
        public final /* synthetic */ CancellableContinuation a;

        public b(CancellableContinuation cancellableContinuation) {
            this.a = cancellableContinuation;
        }

        public void a(s.d<T> dVar, Throwable th) {
            l.m.b.f.f(dVar, "call");
            l.m.b.f.f(th, "t");
            l.j.a aVar = this.a;
            Result.a aVar2 = Result.Companion;
            aVar.resumeWith(Result.m3constructorimpl(e.a(th)));
        }

        public void b(s.d<T> dVar, r<T> rVar) {
            l.m.b.f.f(dVar, "call");
            l.m.b.f.f(rVar, "response");
            if (rVar.d()) {
                l.j.a aVar = this.a;
                Object a = rVar.a();
                Result.a aVar2 = Result.Companion;
                aVar.resumeWith(Result.m3constructorimpl(a));
                return;
            }
            l.j.a aVar3 = this.a;
            HttpException httpException = new HttpException(rVar);
            Result.a aVar4 = Result.Companion;
            aVar3.resumeWith(Result.m3constructorimpl(e.a(httpException)));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: KotlinExtensions.kt */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_17_035.dex */
    public static final class c<T> implements f<T> {
        public final /* synthetic */ CancellableContinuation a;

        public c(CancellableContinuation cancellableContinuation) {
            this.a = cancellableContinuation;
        }

        public void a(s.d<T> dVar, Throwable th) {
            l.m.b.f.f(dVar, "call");
            l.m.b.f.f(th, "t");
            l.j.a aVar = this.a;
            Result.a aVar2 = Result.Companion;
            aVar.resumeWith(Result.m3constructorimpl(e.a(th)));
        }

        public void b(s.d<T> dVar, r<T> rVar) {
            l.m.b.f.f(dVar, "call");
            l.m.b.f.f(rVar, "response");
            l.j.a aVar = this.a;
            Result.a aVar2 = Result.Companion;
            aVar.resumeWith(Result.m3constructorimpl(rVar));
        }
    }

    /* compiled from: KotlinExtensions.kt */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_17_035.dex */
    public static final class d implements Runnable {
        public final /* synthetic */ l.j.a a;
        public final /* synthetic */ Exception b;

        public d(l.j.a aVar, Exception exc) {
            this.a = aVar;
            this.b = exc;
        }

        @Override // java.lang.Runnable
        public final void run() {
            l.j.a a = l.j.d.a_.a(this.a);
            Exception exc = this.b;
            Result.a aVar = Result.Companion;
            a.resumeWith(Result.m3constructorimpl(e.a(exc)));
        }
    }

    public static final <T> Object a(final s.d<T> dVar, l.j.a<? super T> aVar) {
        CancellableContinuation cancellableContinuationImpl = new CancellableContinuationImpl(l.j.d.a_.a(aVar), 1);
        CancellableContinuation cancellableContinuation = cancellableContinuationImpl;
        cancellableContinuation.invokeOnCancellation(new Function1<Throwable, h>() { // from class: retrofit2.KotlinExtensions$await$$inlined$suspendCancellableCoroutine$lambda$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ h invoke(Throwable th) {
                invoke2(th);
                return h.a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th) {
                dVar.cancel();
            }
        });
        dVar.a(new a(cancellableContinuation));
        Object result = cancellableContinuationImpl.getResult();
        if (result == l.j.d.b.b()) {
            l.j.e.a.e.b(aVar);
        }
        return result;
    }

    public static final <T> Object b(final s.d<T> dVar, l.j.a<? super T> aVar) {
        CancellableContinuation cancellableContinuationImpl = new CancellableContinuationImpl(l.j.d.a_.a(aVar), 1);
        CancellableContinuation cancellableContinuation = cancellableContinuationImpl;
        cancellableContinuation.invokeOnCancellation(new Function1<Throwable, h>() { // from class: retrofit2.KotlinExtensions$await$$inlined$suspendCancellableCoroutine$lambda$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ h invoke(Throwable th) {
                invoke2(th);
                return h.a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th) {
                dVar.cancel();
            }
        });
        dVar.a(new b(cancellableContinuation));
        Object result = cancellableContinuationImpl.getResult();
        if (result == l.j.d.b.b()) {
            l.j.e.a.e.b(aVar);
        }
        return result;
    }

    public static final <T> Object c(final s.d<T> dVar, l.j.a<? super r<T>> aVar) {
        CancellableContinuation cancellableContinuationImpl = new CancellableContinuationImpl(l.j.d.a_.a(aVar), 1);
        CancellableContinuation cancellableContinuation = cancellableContinuationImpl;
        cancellableContinuation.invokeOnCancellation(new Function1<Throwable, h>() { // from class: retrofit2.KotlinExtensions$awaitResponse$$inlined$suspendCancellableCoroutine$lambda$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ h invoke(Throwable th) {
                invoke2(th);
                return h.a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th) {
                dVar.cancel();
            }
        });
        dVar.a(new c(cancellableContinuation));
        Object result = cancellableContinuationImpl.getResult();
        if (result == l.j.d.b.b()) {
            l.j.e.a.e.b(aVar);
        }
        return result;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object d(java.lang.Exception r4, l.j.a<?> r5) {
        /*
            boolean r0 = r5 instanceof retrofit2.KotlinExtensions$suspendAndThrow$1
            if (r0 == 0) goto L13
            r0 = r5
            retrofit2.KotlinExtensions$suspendAndThrow$1 r0 = (retrofit2.KotlinExtensions$suspendAndThrow$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            retrofit2.KotlinExtensions$suspendAndThrow$1 r0 = new retrofit2.KotlinExtensions$suspendAndThrow$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = l.j.d.b.b()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r4 = r0.L$0
            java.lang.Exception r4 = (java.lang.Exception) r4
            l.e.b(r5)
            goto L5c
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            l.e.b(r5)
            r0.L$0 = r4
            r0.label = r3
            kotlinx.coroutines.CoroutineDispatcher r5 = kotlinx.coroutines.Dispatchers.getDefault()
            l.j.c r2 = r0.getContext()
            retrofit2.KotlinExtensions$d r3 = new retrofit2.KotlinExtensions$d
            r3.<init>(r0, r4)
            r5.dispatch(r2, r3)
            java.lang.Object r4 = l.j.d.b.b()
            java.lang.Object r5 = l.j.d.b.b()
            if (r4 != r5) goto L59
            l.j.e.a.e.b(r0)
        L59:
            if (r4 != r1) goto L5c
            return r1
        L5c:
            l.h r4 = l.h.a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.KotlinExtensions.d(java.lang.Exception, l.j.a):java.lang.Object");
    }
}

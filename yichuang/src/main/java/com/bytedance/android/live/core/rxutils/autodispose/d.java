package com.bytedance.android.live.core.rxutils.autodispose;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.rxutils.autodispose.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.parallel.ParallelFlowable;
import java.util.concurrent.Callable;

/* compiled from: AutoDispose.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class d {
    public static <T> f<T> a(FragmentActivity fragmentActivity) {
        FragmentActivity fragmentActivity2 = (FragmentActivity) ZeusTransformUtils.wrapperContextForParams(fragmentActivity, FragmentActivity.class, "com.byted.broadcast.lite");
        if (fragmentActivity2 == null) {
            return a($$Lambda$17BvTptutfDq6VImbwSF4G7wRFY.INSTANCE);
        }
        return a(a.a(fragmentActivity2, Lifecycle.Event.ON_DESTROY));
    }

    public static <T> f<T> a(Fragment fragment) {
        if (fragment == null) {
            return a($$Lambda$17BvTptutfDq6VImbwSF4G7wRFY.INSTANCE);
        }
        return a(a.a(fragment, Lifecycle.Event.ON_DESTROY));
    }

    public static <T> f<T> a(LifecycleOwner lifecycleOwner) {
        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
        if (lifecycleOwner2 == null) {
            return a($$Lambda$17BvTptutfDq6VImbwSF4G7wRFY.INSTANCE);
        }
        return a(a.a(lifecycleOwner2, Lifecycle.Event.ON_DESTROY));
    }

    public static <T> f<T> a(View view) {
        if (view == null) {
            return a($$Lambda$17BvTptutfDq6VImbwSF4G7wRFY.INSTANCE);
        }
        return a(com.bytedance.android.live.core.rxutils.autodispose.a_.c.a(view));
    }

    public static <T> f<T> a(ab abVar) {
        final ab abVar2 = (ab) ZeusTransformUtils.wrapperContextForParams(abVar, ab.class, "com.byted.broadcast.lite");
        n.a(abVar2, "provider == null");
        return a((CompletableSource) Completable.defer(new Callable() { // from class: com.bytedance.android.live.core.rxutils.autodispose.-$$Lambda$d$CLUwtZeN5RkQwfBmKDVjurLXQoI
            @Override // java.util.concurrent.Callable
            public final Object call() {
                CompletableSource c2;
                c2 = d.c(ab.this);
                return c2;
            }
        }), (com.bytedance.android.live.core.rxutils.b) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ CompletableSource c(ab abVar) throws Exception {
        try {
            return ((ab) ZeusTransformUtils.wrapperContextForParams(abVar, ab.class, "com.byted.broadcast.lite")).requestScope();
        } catch (z e) {
            Consumer<? super z> b2 = l.b();
            if (b2 != null) {
                b2.accept(e);
                return Completable.complete();
            }
            return Completable.error(e);
        }
    }

    public static <T> f<T> a(ab abVar, com.bytedance.android.live.core.rxutils.b<T> bVar) {
        final ab abVar2 = (ab) ZeusTransformUtils.wrapperContextForParams(abVar, ab.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.core.rxutils.b bVar2 = (com.bytedance.android.live.core.rxutils.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.live.core.rxutils.b_.class, "com.byted.broadcast.lite");
        n.a(abVar2, "provider == null");
        return a((CompletableSource) Completable.defer(new Callable() { // from class: com.bytedance.android.live.core.rxutils.autodispose.-$$Lambda$d$MurvZd8p15Ofu7didipqe9cBeNI
            @Override // java.util.concurrent.Callable
            public final Object call() {
                CompletableSource b2;
                b2 = d.b(ab.this);
                return b2;
            }
        }), bVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ CompletableSource b(ab abVar) throws Exception {
        try {
            return ((ab) ZeusTransformUtils.wrapperContextForParams(abVar, ab.class, "com.byted.broadcast.lite")).requestScope();
        } catch (z e) {
            Consumer<? super z> b2 = l.b();
            if (b2 != null) {
                b2.accept(e);
                return Completable.complete();
            }
            return Completable.error(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: AutoDispose.java */
    /* renamed from: com.bytedance.android.live.core.rxutils.autodispose.d$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class AnonymousClass1<T> implements f<T> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ CompletableSource f3426a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.bytedance.android.live.core.rxutils.b f3427b;

        AnonymousClass1(CompletableSource completableSource, com.bytedance.android.live.core.rxutils.b bVar) {
            CompletableSource completableSource2 = (CompletableSource) ZeusTransformUtils.wrapperContextForParams(completableSource, CompletableSource.class, "com.byted.broadcast.lite");
            com.bytedance.android.live.core.rxutils.b bVar2 = (com.bytedance.android.live.core.rxutils.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.live.core.rxutils.b_.class, "com.byted.broadcast.lite");
            this.f3426a = completableSource2;
            this.f3427b = bVar2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void a(ParallelFlowable parallelFlowable, CompletableSource completableSource, org.a.c[] cVarArr) {
            new k(parallelFlowable, (CompletableSource) ZeusTransformUtils.wrapperContextForParams(completableSource, CompletableSource.class, "com.byted.broadcast.lite")).subscribe(cVarArr);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public aa<T> apply(final ParallelFlowable<T> parallelFlowable) {
            final CompletableSource completableSource = this.f3426a;
            return new aa() { // from class: com.bytedance.android.live.core.rxutils.autodispose.-$$Lambda$d$1$ypXqR6w1krTDxTxx30musmfhDL8
                public final void subscribe(org.a.c[] cVarArr) {
                    d.AnonymousClass1.a(parallelFlowable, completableSource, cVarArr);
                }
            };
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public t apply(final Completable completable) {
            com.bytedance.android.live.core.rxutils.b bVar = this.f3427b;
            if (bVar != null) {
                completable = completable.compose(bVar);
            }
            return new t() { // from class: com.bytedance.android.live.core.rxutils.autodispose.d.1.1
            };
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public v<T> apply(final Flowable<T> flowable) {
            com.bytedance.android.live.core.rxutils.b bVar = this.f3427b;
            if (bVar != null) {
                flowable = flowable.compose(bVar);
            }
            return new v<T>() { // from class: com.bytedance.android.live.core.rxutils.autodispose.d.1.2
                @Override // com.bytedance.android.live.core.rxutils.autodispose.v
                public Disposable a(Consumer<? super T> consumer) {
                    return new h(flowable, AnonymousClass1.this.f3426a).subscribe((Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, "com.byted.broadcast.lite"));
                }

                @Override // com.bytedance.android.live.core.rxutils.autodispose.v
                public Disposable a(Consumer<? super T> consumer, Consumer<? super Throwable> consumer2) {
                    return new h(flowable, AnonymousClass1.this.f3426a).subscribe((Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer2, Consumer.class, "com.byted.broadcast.lite"));
                }
            };
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public x<T> apply(final Maybe<T> maybe) {
            com.bytedance.android.live.core.rxutils.b bVar = this.f3427b;
            if (bVar != null) {
                maybe = maybe.compose(bVar);
            }
            return new x<T>() { // from class: com.bytedance.android.live.core.rxutils.autodispose.d.1.3
                @Override // com.bytedance.android.live.core.rxutils.autodispose.x
                public Disposable a(Consumer<? super T> consumer) {
                    return new i(maybe, AnonymousClass1.this.f3426a).subscribe((Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, "com.byted.broadcast.lite"));
                }

                @Override // com.bytedance.android.live.core.rxutils.autodispose.x
                public Disposable a(Consumer<? super T> consumer, Consumer<? super Throwable> consumer2) {
                    return new i(maybe, AnonymousClass1.this.f3426a).subscribe((Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer2, Consumer.class, "com.byted.broadcast.lite"));
                }
            };
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public y<T> apply(final Observable<T> observable) {
            com.bytedance.android.live.core.rxutils.b bVar = this.f3427b;
            if (bVar != null) {
                observable = observable.compose(bVar);
            }
            return new y<T>() { // from class: com.bytedance.android.live.core.rxutils.autodispose.d.1.4
                @Override // com.bytedance.android.live.core.rxutils.autodispose.y
                public Disposable a() {
                    return new j(observable, AnonymousClass1.this.f3426a).subscribe();
                }

                @Override // com.bytedance.android.live.core.rxutils.autodispose.y
                public Disposable a(Consumer<? super T> consumer) {
                    return new j(observable, AnonymousClass1.this.f3426a).subscribe((Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, "com.byted.broadcast.lite"));
                }

                @Override // com.bytedance.android.live.core.rxutils.autodispose.y
                public Disposable a(Consumer<? super T> consumer, Consumer<? super Throwable> consumer2) {
                    return new j(observable, AnonymousClass1.this.f3426a).subscribe((Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer2, Consumer.class, "com.byted.broadcast.lite"));
                }

                @Override // com.bytedance.android.live.core.rxutils.autodispose.y
                public Disposable a(Consumer<? super T> consumer, Consumer<? super Throwable> consumer2, Action action) {
                    return new j(observable, AnonymousClass1.this.f3426a).subscribe((Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer2, Consumer.class, "com.byted.broadcast.lite"), (Action) ZeusTransformUtils.wrapperContextForParams(action, Action.class, "com.byted.broadcast.lite"));
                }

                @Override // com.bytedance.android.live.core.rxutils.autodispose.y
                public void a(Observer<? super T> observer) {
                    new j(observable, AnonymousClass1.this.f3426a).subscribe((Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, "com.byted.broadcast.lite"));
                }
            };
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ac<T> apply(final Single<T> single) {
            com.bytedance.android.live.core.rxutils.b bVar = this.f3427b;
            if (bVar != null) {
                single = single.compose(bVar);
            }
            return new ac<T>() { // from class: com.bytedance.android.live.core.rxutils.autodispose.d.1.5
                @Override // com.bytedance.android.live.core.rxutils.autodispose.ac
                public Disposable a() {
                    return new m(single, AnonymousClass1.this.f3426a).subscribe();
                }

                @Override // com.bytedance.android.live.core.rxutils.autodispose.ac
                public Disposable a(Consumer<? super T> consumer) {
                    return new m(single, AnonymousClass1.this.f3426a).subscribe((Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, "com.byted.broadcast.lite"));
                }

                @Override // com.bytedance.android.live.core.rxutils.autodispose.ac
                public Disposable a(Consumer<? super T> consumer, Consumer<? super Throwable> consumer2) {
                    return new m(single, AnonymousClass1.this.f3426a).subscribe((Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer2, Consumer.class, "com.byted.broadcast.lite"));
                }
            };
        }
    }

    public static <T> f<T> a(CompletableSource completableSource, com.bytedance.android.live.core.rxutils.b<T> bVar) {
        CompletableSource completableSource2 = (CompletableSource) ZeusTransformUtils.wrapperContextForParams(completableSource, CompletableSource.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.core.rxutils.b bVar2 = (com.bytedance.android.live.core.rxutils.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.live.core.rxutils.b_.class, "com.byted.broadcast.lite");
        n.a(completableSource2, "scope == null");
        return new AnonymousClass1(completableSource2, bVar2);
    }
}

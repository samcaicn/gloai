package com.bytedance.android.livesdk.d.mvvm;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: ViewModels.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00032\b\u0012\u0004\u0012\u0002H\u00010\u0004BU\b\u0017\u0012\u0006\u0010\u0005\u001a\u00028\u0000\u0012D\b\u0002\u0010\u0006\u001a>\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0007j\b\u0012\u0004\u0012\u00028\u0000`\f¢\u0006\u0002\u0010\rBa\b\u0002\u0012\u0006\u0010\u0005\u001a\u00028\u0000\u0012B\u0010\u0006\u001a>\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0007j\b\u0012\u0004\u0012\u00028\u0000`\f\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f¢\u0006\u0002\u0010\u0010J\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003J\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u001aJ\t\u0010\u001b\u001a\u00020\u001cH\u0096\u0001J\u0013\u0010\u001d\u001a\u00020\u001c2\b\b\u0001\u0010\u001e\u001a\u00020\u001fH\u0096\u0001J\u0015\u0010 \u001a\u00020\u001c2\u0006\u0010!\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0016J\u0013\u0010\"\u001a\u00020\u001c2\b\b\u0001\u0010\u001e\u001a\u00020#H\u0096\u0001J\u0018\u0010$\u001a\u00020\u001c2\u000e\u0010%\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u0004H\u0014RJ\u0010\u0006\u001a>\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0007j\b\u0012\u0004\u0012\u00028\u0000`\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00028\u0000@VX\u0096\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006&"}, d2 = {"Lcom/bytedance/android/livesdk/arch/mvvm/PropertyOwner;", "T", "", "Lcom/bytedance/android/livesdk/arch/mvvm/MutableProperty;", "Lio/reactivex/Observer;", "initialValue", "onChange", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "curValue", "newValue", "Lcom/bytedance/android/livesdk/arch/mvvm/PropertyChangeCallback;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "subject", "Lio/reactivex/subjects/PublishSubject;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Lio/reactivex/subjects/PublishSubject;)V", "input", "value", "getValue", "()Ljava/lang/Object;", "setValue", "(Ljava/lang/Object;)V", "Ljava/lang/Object;", "asMutable", "asReadonly", "Lcom/bytedance/android/livesdk/arch/mvvm/Property;", "onComplete", "", "onError", "p0", "", "onNext", "t", "onSubscribe", "Lio/reactivex/disposables/Disposable;", "subscribeActual", "observer", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.d.a_.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PropertyOwner<T> extends MutableProperty<T> implements Observer<T> {
    private T a;
    private final Function2<T, T, T> b;
    private final PublishSubject<T> c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ViewModels.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u0002H\u00012\u0006\u0010\u0004\u001a\u0002H\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "T", "", "<anonymous parameter 0>", "newValue", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.d.a_.f$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class AnonymousClass1 extends m implements Function2<T, T, T> {
        public static final AnonymousClass1 a = new AnonymousClass1();

        AnonymousClass1() {
            super(2);
        }

        public final T invoke(T t, T t2) {
            l.d(t, "<anonymous parameter 0>");
            l.d(t2, "newValue");
            return t2;
        }
    }

    public void onComplete() {
        this.c.onComplete();
    }

    public void onError(Throwable p0) {
        l.d(p0, "p0");
        this.c.onError(p0);
    }

    public void onSubscribe(Disposable p0) {
        Disposable disposable = (Disposable) ZeusTransformUtils.wrapperContextForParams(p0, Disposable.class, "com.byted.broadcast.lite");
        l.d(disposable, "p0");
        this.c.onSubscribe(disposable);
    }

    private PropertyOwner(T t, Function2<? super T, ? super T, ? extends T> function2, PublishSubject<T> publishSubject) {
        this.b = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite");
        this.c = publishSubject;
        this.a = t;
    }

    public /* synthetic */ PropertyOwner(Object obj, Function2 function2, int i, g gVar) {
        this(obj, (i & 2) != 0 ? (Function2) ZeusTransformUtils.preCheckCast(AnonymousClass1.a, Function2.class, "com.byted.broadcast.lite") : (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite"));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PropertyOwner(T r3, kotlin.jvm.functions.Function2<? super T, ? super T, ? extends T> r4) {
        /*
            r2 = this;
            java.lang.Class<kotlin.jvm.functions.Function2> r0 = kotlin.jvm.functions.Function2.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            java.lang.String r0 = "initialValue"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "onChange"
            kotlin.jvm.internal.l.d(r4, r0)
            io.reactivex.subjects.PublishSubject r0 = io.reactivex.subjects.PublishSubject.create()
            java.lang.String r1 = "PublishSubject.create()"
            kotlin.jvm.internal.l.b(r0, r1)
            r2.<init>(r3, r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.d.mvvm.PropertyOwner.<init>(java.lang.Object, kotlin.jvm.functions.Function2):void");
    }

    @Override // com.bytedance.android.livesdk.d.mvvm.Property
    public T a() {
        return this.a;
    }

    public void a(T t) {
        l.d(t, "input");
        T t2 = (T) this.b.invoke(this.a, t);
        if (t2 != null) {
            this.a = t2;
            this.c.onNext(t2);
        }
    }

    public void onNext(T t) {
        l.d(t, "t");
        a(t);
    }

    public void subscribeActual(Observer<? super T> observer) {
        Observer observer2 = (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, "com.byted.broadcast.lite");
        l.d(observer2, "observer");
        this.c.subscribe(observer2);
    }

    public final Property<T> b() {
        return (Property) ZeusTransformUtils.preCheckCast(this, Property.class, "com.byted.broadcast.lite");
    }
}

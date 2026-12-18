package com.bytedance.android.livesdk.chatroom.indicator.shortterm.framework;

import android.content.Context;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.rxutils.k;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.sti.framework.IIconModel;
import com.bytedance.android.livesdkapi.sti.framework.IShortTermIconFramework;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.c.d;
import kotlin.collections.s;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.x;

/* compiled from: ShortTermIconFramework.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0010H\u0002J+\u0010\u0016\u001a\u00020\r\"\f\b\u0000\u0010\u0017*\u0006\u0012\u0002\b\u00030\u00182\u0006\u0010\u0019\u001a\u0002H\u00172\u0006\u0010\u001a\u001a\u00020\u0010H\u0016¢\u0006\u0002\u0010\u001bJ$\u0010\u0016\u001a\u00020\r\"\f\b\u0000\u0010\u0017*\u0006\u0012\u0002\b\u00030\u00182\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u0002H\u00170\u001dH\u0016J2\u0010\u0016\u001a\u00020\r\"\f\b\u0000\u0010\u0017*\u0006\u0012\u0002\b\u00030\u00182\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u0002H\u00170\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H\u00170\fH\u0016J\u001c\u0010\u001f\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00102\n\u0010\u0019\u001a\u0006\u0012\u0002\b\u00030\u0018H\u0003J\b\u0010 \u001a\u00020\rH\u0014J\b\u0010!\u001a\u00020\rH\u0016J\b\u0010\"\u001a\u00020\rH\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u0010\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00110\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/framework/ShortTermIconFramework;", "Lcom/bytedance/android/livesdkapi/sti/framework/IShortTermIconFramework;", "Landroidx/lifecycle/ViewModel;", "context", "Landroid/content/Context;", "dataContext", "Lcom/bytedance/android/livesdk/chatroom/RoomContext;", "(Landroid/content/Context;Lcom/bytedance/android/livesdk/chatroom/RoomContext;)V", "cd", "Lio/reactivex/disposables/CompositeDisposable;", "deferredLoaders", "", "Lkotlin/Function0;", "", "iconServices", "", "", "Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/framework/IconServiceImpl;", "isCleared", "", "canLoad", "modelId", "load", "M", "Lcom/bytedance/android/livesdkapi/sti/framework/IIconModel;", "model", "uniqueId", "(Lcom/bytedance/android/livesdkapi/sti/framework/IIconModel;Ljava/lang/Object;)V", "modelClass", "Ljava/lang/Class;", "factory", "loadModel", "onCleared", "onPause", "onResume", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.indicator.shortterm.a.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ShortTermIconFramework extends ViewModel implements IShortTermIconFramework {
    private final Map<Object, IconServiceImpl<?>> a;
    private boolean b;
    private final CompositeDisposable c;
    private final List<Function0<ab>> d;
    private final Context e;
    private final RoomContext f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ShortTermIconFramework.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.indicator.shortterm.a.f$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c extends m implements Function0<ab> {
        final /* synthetic */ ShortTermIconFramework a;
        final /* synthetic */ Object b;
        final /* synthetic */ IIconModel c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(ShortTermIconFramework shortTermIconFramework, Object obj, IIconModel iIconModel) {
            super(0);
            IIconModel iIconModel2 = (IIconModel) ZeusTransformUtils.wrapperContextForParams(iIconModel, IIconModel.class, "com.byted.broadcast.lite");
            this.a = shortTermIconFramework;
            this.b = obj;
            this.c = iIconModel2;
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            if (this.a.a(this.b)) {
                IconServiceImpl iconServiceImpl = new IconServiceImpl(this.c);
                this.a.a.put(this.b, iconServiceImpl);
                iconServiceImpl.getC().subscribe((Action) ZeusTransformUtils.preCheckCast(new Action() { // from class: com.bytedance.android.livesdk.chatroom.indicator.shortterm.a.f.c_.1
                    public final void run() {
                        c.this.a.a.remove(c.this.b);
                    }
                }, Action.class, "com.byted.broadcast.lite"));
                iconServiceImpl.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.e, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.a.f);
            }
        }
    }

    public ShortTermIconFramework(Context context, RoomContext roomContext) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(roomContext, "dataContext");
        this.e = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.f = roomContext;
        this.a = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        this.c = new CompositeDisposable();
        this.d = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean a(Object obj) {
        return (this.b || this.a.containsKey(obj)) ? false : true;
    }

    private final void a(Object obj, IIconModel<?> iIconModel) {
        Function0<ab> function0 = (Function0) ZeusTransformUtils.preCheckCast(new c(this, obj, (IIconModel) ZeusTransformUtils.wrapperContextForParams(iIconModel, IIconModel.class, "com.byted.broadcast.lite")), Function0.class, "com.byted.broadcast.lite");
        if (this.f.j().d()) {
            function0.invoke();
            return;
        }
        boolean isEmpty = this.d.isEmpty();
        this.d.add(function0);
        if (isEmpty) {
            Observable take = Observable.merge((ObservableSource) ZeusTransformUtils.preCheckCast(this.f.j().e().toObservable(), ObservableSource.class, "com.byted.broadcast.lite"), (ObservableSource) ZeusTransformUtils.preCheckCast(Observable.timer(5L, TimeUnit.SECONDS), ObservableSource.class, "com.byted.broadcast.lite")).take(1L);
            l.b(take, "Observable.merge(\n      …                ).take(1)");
            this.c.add(k.b(take).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(), Consumer.class, "com.byted.broadcast.lite")));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ShortTermIconFramework.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.indicator.shortterm.a.f$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T> implements Consumer<Object> {
        b() {
        }

        public final void accept(Object obj) {
            Iterator<T> it = ((Iterable) ZeusTransformUtils.preCheckCast(ShortTermIconFramework.this.d, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((Function0) ZeusTransformUtils.preCheckCast(it.next(), Function0.class, "com.byted.broadcast.lite")).invoke();
            }
            ShortTermIconFramework.this.d.clear();
        }
    }

    public <M extends IIconModel<?>> void load(M model, Object uniqueId) {
        IIconModel<?> iIconModel = (IIconModel) ZeusTransformUtils.wrapperContextForParams(model, IIconModel.class, "com.byted.broadcast.lite");
        l.d(iIconModel, "model");
        l.d(uniqueId, "uniqueId");
        a(uniqueId, iIconModel);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <M extends IIconModel<?>> void load(Class<M> modelClass, Function0<? extends M> factory) {
        Function0 function0 = (Function0) ZeusTransformUtils.wrapperContextForParams(factory, Function0.class, "com.byted.broadcast.lite");
        l.d(modelClass, "modelClass");
        l.d(function0, "factory");
        if (a(modelClass)) {
            load((ShortTermIconFramework) ZeusTransformUtils.preCheckCast(function0.invoke(), IIconModel.class, "com.byted.broadcast.lite"), (Object) modelClass);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [M] */
    /* compiled from: ShortTermIconFramework.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u0001H\u0001H\u0001\"\f\b\u0000\u0010\u0001*\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "M", "kotlin.jvm.PlatformType", "Lcom/bytedance/android/livesdkapi/sti/framework/IIconModel;", "invoke", "()Lcom/bytedance/android/livesdkapi/sti/framework/IIconModel;"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.indicator.shortterm.a.f$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final /* synthetic */ class a<M> extends j implements Function0<M> {
        a(Class cls) {
            super(0, cls);
        }

        public final String getName() {
            return "newInstance";
        }

        public final d getOwner() {
            return x.b(Class.class);
        }

        public final String getSignature() {
            return "newInstance()Ljava/lang/Object;";
        }

        /* JADX WARN: Incorrect return type in method signature: ()TM; */
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final IIconModel invoke() {
            return (IIconModel) ZeusTransformUtils.preCheckCast(((Class) ZeusTransformUtils.preCheckCast(this.receiver, Class.class, "com.byted.broadcast.lite")).newInstance(), IIconModel.class, "com.byted.broadcast.lite");
        }
    }

    public <M extends IIconModel<?>> void load(Class<M> modelClass) {
        l.d(modelClass, "modelClass");
        load(modelClass, (Function0) ZeusTransformUtils.preCheckCast(new a(modelClass), Function0.class, "com.byted.broadcast.lite"));
    }

    public void onCleared() {
        this.b = true;
        this.c.dispose();
        this.d.clear();
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(s.d(this.a.values()), Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((IconServiceImpl) ZeusTransformUtils.preCheckCast(it.next(), IconServiceImpl.class, "com.byted.broadcast.lite")).dispose();
        }
    }

    public void onResume() {
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(s.d(this.a.values()), Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((IconServiceImpl) ZeusTransformUtils.preCheckCast(it.next(), IconServiceImpl.class, "com.byted.broadcast.lite")).c();
        }
    }

    public void onPause() {
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(s.d(this.a.values()), Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((IconServiceImpl) ZeusTransformUtils.preCheckCast(it.next(), IconServiceImpl.class, "com.byted.broadcast.lite")).d();
        }
    }
}

package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import androidx.lifecycle.ViewModel;
import com.bytedance.android.livehostapi.business.IHostShare;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarBubbleManager;
import com.bytedance.android.livesdk.d.mvvm.Property;
import com.bytedance.android.livesdk.d.mvvm.PropertyOwner;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Predicate;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.w;

/* compiled from: ToolbarBubbleManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\u0018\u0000 /*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0002./B\u0005¢\u0006\u0002\u0010\u0004J3\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00028\u00002\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 H\u0016¢\u0006\u0002\u0010\"J\u0010\u0010#\u001a\u00020!2\u0006\u0010$\u001a\u00020\u0019H\u0016J\u0016\u0010%\u001a\u00020\f2\f\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0002J\u0012\u0010'\u001a\u00020\f2\b\u0010&\u001a\u0004\u0018\u00010\u001bH\u0016J\u0010\u0010(\u001a\u00020!2\u0006\u0010)\u001a\u00020\u0010H\u0016J\u0016\u0010*\u001a\u00020!2\f\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0002J\b\u0010+\u001a\u00020!H\u0014J\b\u0010,\u001a\u00020!H\u0016J\u0010\u0010-\u001a\u00020!2\u0006\u0010)\u001a\u00020\u0010H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\rR2\u0010\u000e\u001a&\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u00100\u0010 \u0011*\u0012\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u00100\u0010\u0018\u00010\u00120\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b0\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarBubbleManager;", "CMD", "Landroidx/lifecycle/ViewModel;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarBubbleManager;", "()V", "cd", "Lio/reactivex/disposables/CompositeDisposable;", "currentBubble", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarBubbleManager$BubbleInfo;", "getCurrentBubble", "()Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarBubbleManager$BubbleInfo;", "isCleared", "", "()Z", "lockSet", "", "", "kotlin.jvm.PlatformType", "", "logger", "Lcom/bytedance/android/livesdk/log/ContextTraceLogger;", "queue", "Ljava/util/ArrayDeque;", "strategies", "", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarBubbleStrategy;", "addBubble", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarBubbleManager$IBubbleInfo;", IHostShare.ShareType.COMMAND, "bubble", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarBubble;", "onClickButtonArea", "Lkotlin/Function0;", "", "(Ljava/lang/Object;Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarBubble;Lkotlin/jvm/functions/Function0;)Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarBubbleManager$IBubbleInfo;", "addStrategy", "strategy", "checkCanShowBubble", "info", "dismissBubble", "lock", "holder", "observeBubbleState", "onCleared", "tryStartNextBubble", "unlock", "BubbleInfo", "Companion", "liveroom-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ac, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ToolbarBubbleManager<CMD> extends ViewModel implements IToolbarBubbleManager<CMD> {
    public static final b a = new b(null);
    private final CompositeDisposable b = new CompositeDisposable();
    private final ArrayDeque<a<CMD>> c = new ArrayDeque<>();
    private final List<IToolbarBubbleStrategy> d = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
    private final Set<Object> e = Collections.newSetFromMap((Map) ZeusTransformUtils.preCheckCast(new WeakHashMap(), Map.class, "com.byted.broadcast.lite"));
    private final com.bytedance.android.livesdk.u.b f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ToolbarBubbleManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "CMD", "state", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarBubbleManager$BubbleInfo$State;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ac$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d<T> implements Consumer<a.EnumC0087a> {
        final /* synthetic */ a b;
        final /* synthetic */ w.a c;

        d(a aVar, w.a aVar2) {
            this.b = aVar;
            this.c = aVar2;
        }

        public /* synthetic */ void accept(Object obj) {
            a((a.EnumC0087a) ZeusTransformUtils.preCheckCast(obj, a.EnumC0087a.class, "com.byted.broadcast.lite"));
        }

        public final void a(a.EnumC0087a enumC0087a) {
            ToolbarBubbleManager.this.f.a(this.b.getA() + ' ' + ((a.EnumC0087a) ZeusTransformUtils.preCheckCast(this.b.b().a(), a.EnumC0087a.class, "com.byted.broadcast.lite")));
            if (enumC0087a == null) {
                return;
            }
            int i = ae.a[enumC0087a.ordinal()];
            if (i == 1) {
                ToolbarBubbleManager.this.c.remove(this.b);
                if (this.c.a) {
                    Iterator<T> it = ((Iterable) ZeusTransformUtils.preCheckCast(ToolbarBubbleManager.this.d, Iterable.class, "com.byted.broadcast.lite")).iterator();
                    while (it.hasNext()) {
                        ((IToolbarBubbleStrategy) ZeusTransformUtils.preCheckCast(it.next(), IToolbarBubbleStrategy.class, "com.byted.broadcast.lite")).c((IToolbarBubbleManager.a) ZeusTransformUtils.preCheckCast(this.b, IToolbarBubbleManager.a.class, "com.byted.broadcast.lite"));
                    }
                }
                ToolbarBubbleManager.this.a();
                return;
            }
            if (i == 2) {
                Observable timer = Observable.timer(10L, TimeUnit.SECONDS);
                kotlin.jvm.internal.l.b(timer, "Observable.timer(SHOW_TIMEOUT, TimeUnit.SECONDS)");
                com.bytedance.android.live.core.rxutils.k.a(com.bytedance.android.live.core.rxutils.k.b(timer).takeUntil((ObservableSource) ZeusTransformUtils.preCheckCast(this.b.b().filter((Predicate) ZeusTransformUtils.preCheckCast(new Predicate<a.EnumC0087a>() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ac.d.1
                    public /* synthetic */ boolean test(Object obj) {
                        return a((a.EnumC0087a) ZeusTransformUtils.preCheckCast(obj, a.EnumC0087a.class, "com.byted.broadcast.lite"));
                    }

                    public final boolean a(a.EnumC0087a enumC0087a2) {
                        kotlin.jvm.internal.l.d(enumC0087a2, "it");
                        return enumC0087a2.a(a.EnumC0087a.SHOWING);
                    }
                }, Predicate.class, "com.byted.broadcast.lite")), ObservableSource.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Long>() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ac.d.2
                    public /* synthetic */ void accept(Object obj) {
                        a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
                    }

                    public final void a(Long l) {
                        d.this.b.a(a.EnumC0087a.DISMISSED);
                    }
                }, Consumer.class, "com.byted.broadcast.lite")), ToolbarBubbleManager.this.b);
            } else {
                if (i != 3) {
                    return;
                }
                this.c.a = true;
                Iterator<T> it2 = ((Iterable) ZeusTransformUtils.preCheckCast(ToolbarBubbleManager.this.d, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it2.hasNext()) {
                    ((IToolbarBubbleStrategy) ZeusTransformUtils.preCheckCast(it2.next(), IToolbarBubbleStrategy.class, "com.byted.broadcast.lite")).b((IToolbarBubbleManager.a) ZeusTransformUtils.preCheckCast(this.b, IToolbarBubbleManager.a.class, "com.byted.broadcast.lite"));
                }
            }
        }
    }

    /* compiled from: ToolbarBubbleManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0012\u0010\u0003\u001a\u00060\u0004j\u0002`\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarBubbleManager$Companion;", "", "()V", "SHOW_TIMEOUT", "", "Lcom/bytedance/android/livesdk/utils/TimeSpanSec;", "TAG", "", "liveroom-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ac$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public ToolbarBubbleManager() {
        com.bytedance.android.livesdk.u.b bVar = new com.bytedance.android.livesdk.u.b("ToolbarBubbleManager", '[' + com.bytedance.android.live.core.utils.ad.a(this) + ']');
        this.f = bVar;
        bVar.a("created");
    }

    private final a<CMD> c() {
        return (a) ZeusTransformUtils.preCheckCast(this.c.peekFirst(), a.class, "com.byted.broadcast.lite");
    }

    public final boolean b() {
        return this.b.isDisposed();
    }

    private final boolean a(a<CMD> aVar) {
        boolean z;
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(this.d, Iterable.class, "com.byted.broadcast.lite");
        String str = "";
        if (!ZeusTransformUtils.instanceOf(iterable, Collection.class) || !((Collection) ZeusTransformUtils.preCheckCast(iterable, Collection.class, "com.byted.broadcast.lite")).isEmpty()) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                IToolbarBubbleStrategy iToolbarBubbleStrategy = (IToolbarBubbleStrategy) ZeusTransformUtils.preCheckCast(it.next(), IToolbarBubbleStrategy.class, "com.byted.broadcast.lite");
                boolean z2 = !iToolbarBubbleStrategy.a((IToolbarBubbleManager.a) ZeusTransformUtils.preCheckCast(aVar, IToolbarBubbleManager.a.class, "com.byted.broadcast.lite"));
                if (z2) {
                    str = "strategy " + iToolbarBubbleStrategy;
                }
                if (z2) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        int size = this.e.size();
        boolean z3 = !z && size == 0;
        if (!z3) {
            this.f.a("cannot show bubble, blockSource=" + str + ", lockCount=" + size);
        }
        return z3;
    }

    public void onCleared() {
        this.b.dispose();
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.c, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((a) ZeusTransformUtils.preCheckCast(it.next(), a.class, "com.byted.broadcast.lite")).a(a.EnumC0087a.DISMISSED);
        }
        this.c.clear();
        Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(this.d, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it2.hasNext()) {
            ((IToolbarBubbleStrategy) ZeusTransformUtils.preCheckCast(it2.next(), IToolbarBubbleStrategy.class, "com.byted.broadcast.lite")).b((IToolbarBubbleManager<?>) ZeusTransformUtils.preCheckCast(this, IToolbarBubbleManager.class, "com.byted.broadcast.lite"));
        }
        this.d.clear();
        this.e.clear();
        this.f.a("onCleared");
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarBubbleManager
    public IToolbarBubbleManager.a a(CMD cmd, IToolbarBubble<CMD> iToolbarBubble, Function0<kotlin.ab> function0) {
        IToolbarBubble iToolbarBubble2 = (IToolbarBubble) ZeusTransformUtils.wrapperContextForParams(iToolbarBubble, IToolbarBubble.class, "com.byted.broadcast.lite");
        Function0 function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(iToolbarBubble2, "bubble");
        kotlin.jvm.internal.l.d(function02, "onClickButtonArea");
        if (b()) {
            return null;
        }
        w.d dVar = new w.d();
        dVar.a = (a) ZeusTransformUtils.preCheckCast((Object) null, a.class, "com.byted.broadcast.lite");
        dVar.a = new a(cmd, iToolbarBubble2, (IToolbarBubbleCallback) ZeusTransformUtils.preCheckCast(new c(dVar, function02), IToolbarBubbleCallback.class, "com.byted.broadcast.lite"));
        this.f.a("addBubble: " + ((a) ZeusTransformUtils.preCheckCast(dVar.a, a.class, "com.byted.broadcast.lite")));
        b((a) ZeusTransformUtils.preCheckCast(dVar.a, a.class, "com.byted.broadcast.lite"));
        this.c.add((a) ZeusTransformUtils.preCheckCast(dVar.a, a.class, "com.byted.broadcast.lite"));
        a();
        return (IToolbarBubbleManager.a) ZeusTransformUtils.preCheckCast((a) ZeusTransformUtils.preCheckCast(dVar.a, a.class, "com.byted.broadcast.lite"), IToolbarBubbleManager.a.class, "com.byted.broadcast.lite");
    }

    /* compiled from: ToolbarBubbleManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarBubbleManager$addBubble$callback$1", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarBubbleCallback;", "markDismissed", "", "markShowing", "onClickButtonArea", "liveroom-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ac$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements IToolbarBubbleCallback {
        final /* synthetic */ w.d a;
        final /* synthetic */ Function0 b;

        c(w.d dVar, Function0 function0) {
            Function0 function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
            this.a = dVar;
            this.b = function02;
        }

        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarBubbleCallback
        public void a() {
            a aVar = (a) ZeusTransformUtils.preCheckCast(this.a.a, a.class, "com.byted.broadcast.lite");
            if (aVar == null) {
                kotlin.jvm.internal.l.a();
            }
            aVar.a(a.EnumC0087a.SHOWING);
        }

        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarBubbleCallback
        public void b() {
            a aVar = (a) ZeusTransformUtils.preCheckCast(this.a.a, a.class, "com.byted.broadcast.lite");
            if (aVar == null) {
                kotlin.jvm.internal.l.a();
            }
            aVar.a(a.EnumC0087a.DISMISSED);
        }

        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarBubbleCallback
        public void c() {
            this.b.invoke();
        }
    }

    private final void b(a<CMD> aVar) {
        w.a aVar2 = new w.a();
        aVar2.a = false;
        com.bytedance.android.live.core.rxutils.k.a(aVar.b().subscribe((Consumer) ZeusTransformUtils.preCheckCast(new d(aVar, aVar2), Consumer.class, "com.byted.broadcast.lite")), this.b);
    }

    public void a(IToolbarBubbleStrategy iToolbarBubbleStrategy) {
        IToolbarBubbleStrategy iToolbarBubbleStrategy2 = (IToolbarBubbleStrategy) ZeusTransformUtils.wrapperContextForParams(iToolbarBubbleStrategy, IToolbarBubbleStrategy.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(iToolbarBubbleStrategy2, "strategy");
        if (b()) {
            return;
        }
        this.d.add(iToolbarBubbleStrategy2);
        iToolbarBubbleStrategy2.a((IToolbarBubbleManager<?>) ZeusTransformUtils.preCheckCast(this, IToolbarBubbleManager.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarBubbleManager
    public void a() {
        a<CMD> c2;
        if (!b() && (c2 = c()) != null && ((a.EnumC0087a) ZeusTransformUtils.preCheckCast(c2.b().a(), a.EnumC0087a.class, "com.byted.broadcast.lite")) == a.EnumC0087a.PENDING && a(c2)) {
            c2.a(a.EnumC0087a.SHOW_REQUESTED);
        }
    }

    /* compiled from: ToolbarBubbleManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002:\u0001\u0019B#\u0012\u0006\u0010\u0003\u001a\u00028\u0001\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bJ\b\u0010\u0018\u001a\u00020\u0012H\u0016R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0003\u001a\u00028\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\fR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarBubbleManager$BubbleInfo;", "CMD", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarBubbleManager$IBubbleInfo;", IHostShare.ShareType.COMMAND, "bubble", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarBubble;", "callback", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarBubbleCallback;", "(Ljava/lang/Object;Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarBubble;Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarBubbleCallback;)V", "_curState", "Lcom/bytedance/android/livesdk/arch/mvvm/PropertyOwner;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarBubbleManager$BubbleInfo$State;", "Ljava/lang/Object;", "curState", "Lcom/bytedance/android/livesdk/arch/mvvm/Property;", "getCurState", "()Lcom/bytedance/android/livesdk/arch/mvvm/Property;", "objectName", "", "getObjectName", "()Ljava/lang/String;", "moveToState", "", "target", "toString", "State", "liveroom-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ac$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a<CMD> implements IToolbarBubbleManager.a {
        private final String a;
        private final PropertyOwner<EnumC0087a> b;
        private final Property<EnumC0087a> c;
        private final CMD d;
        private final IToolbarBubble<CMD> e;
        private final IToolbarBubbleCallback f;

        public a(CMD cmd, IToolbarBubble<CMD> iToolbarBubble, IToolbarBubbleCallback iToolbarBubbleCallback) {
            IToolbarBubble<CMD> iToolbarBubble2 = (IToolbarBubble) ZeusTransformUtils.wrapperContextForParams(iToolbarBubble, IToolbarBubble.class, "com.byted.broadcast.lite");
            IToolbarBubbleCallback iToolbarBubbleCallback2 = (IToolbarBubbleCallback) ZeusTransformUtils.wrapperContextForParams(iToolbarBubbleCallback, IToolbarBubbleCallback.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(iToolbarBubble2, "bubble");
            kotlin.jvm.internal.l.d(iToolbarBubbleCallback2, "callback");
            this.d = cmd;
            this.e = iToolbarBubble2;
            this.f = iToolbarBubbleCallback2;
            this.a = "BubbleInfo@" + com.bytedance.android.live.core.utils.ad.a(this);
            PropertyOwner<EnumC0087a> propertyOwner = new PropertyOwner<>(EnumC0087a.PENDING, null, 2, null);
            this.b = propertyOwner;
            this.c = propertyOwner.b();
        }

        /* compiled from: ToolbarBubbleManager.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarBubbleManager$BubbleInfo$State;", "", "level", "", "(Ljava/lang/String;II)V", "getLevel", "()I", "isAtLeast", "", "target", "PENDING", "SHOW_REQUESTED", "SHOWING", "DISMISSED", "liveroom-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ac$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public enum EnumC0087a {
            PENDING(0),
            SHOW_REQUESTED(1),
            SHOWING(2),
            DISMISSED(3);

            private final int f;

            public static EnumC0087a valueOf(String str) {
                return (EnumC0087a) ZeusTransformUtils.preCheckCast(Enum.valueOf(EnumC0087a.class, str), EnumC0087a.class, "com.byted.broadcast.lite");
            }

            EnumC0087a(int i) {
                this.f = i;
            }

            public final boolean a(EnumC0087a enumC0087a) {
                kotlin.jvm.internal.l.d(enumC0087a, "target");
                return this.f >= enumC0087a.f;
            }
        }

        /* renamed from: a, reason: from getter */
        public final String getA() {
            return this.a;
        }

        public String toString() {
            return this.a + "(state=" + ((EnumC0087a) ZeusTransformUtils.preCheckCast(this.b.a(), EnumC0087a.class, "com.byted.broadcast.lite")) + ", command=" + this.d + ", bubble=" + this.e + ')';
        }

        public final Property<EnumC0087a> b() {
            return this.c;
        }

        public final boolean a(EnumC0087a enumC0087a) {
            kotlin.jvm.internal.l.d(enumC0087a, "target");
            if (((EnumC0087a) ZeusTransformUtils.preCheckCast(this.b.a(), EnumC0087a.class, "com.byted.broadcast.lite")).a(enumC0087a)) {
                return false;
            }
            this.b.a(enumC0087a);
            int i = ad.a[enumC0087a.ordinal()];
            if (i == 1) {
                this.e.a(this.d, this.f);
            } else if (i == 2) {
                this.e.a();
            }
            return true;
        }
    }
}

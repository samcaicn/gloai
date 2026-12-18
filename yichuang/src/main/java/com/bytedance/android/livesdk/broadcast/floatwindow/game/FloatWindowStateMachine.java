package com.bytedance.android.livesdk.broadcast.floatwindow.game;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.IFloatWindow;
import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: FloatWindowStateMachine.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 X2\u00020\u0001:\u0002XYB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u00107\u001a\u0002082\u0006\u00109\u001a\u00020*J\u0006\u0010:\u001a\u00020;J*\u0010<\u001a\u00020;2\b\u0010=\u001a\u0004\u0018\u00010>2\b\u0010?\u001a\u0004\u0018\u00010>2\u0006\u0010@\u001a\u00020\u00182\u0006\u0010A\u001a\u00020\u0018J \u0010<\u001a\u00020;2\b\u0010?\u001a\u0004\u0018\u00010>2\u0006\u0010@\u001a\u00020\u00182\u0006\u0010A\u001a\u00020\u0018J\u0006\u0010B\u001a\u000208J\u0006\u0010C\u001a\u00020;J\u0006\u0010D\u001a\u00020;J\u001c\u0010E\u001a\u00020;2\n\b\u0002\u0010F\u001a\u0004\u0018\u00010>2\b\b\u0002\u0010G\u001a\u000208J\u000e\u0010H\u001a\u00020;2\u0006\u0010I\u001a\u00020JJ\u0016\u0010K\u001a\u00020;2\u0006\u0010L\u001a\u00020.2\u0006\u0010F\u001a\u00020/J\u0006\u0010M\u001a\u00020.J\u000e\u0010N\u001a\u00020;2\u0006\u0010O\u001a\u00020PJ*\u0010Q\u001a\u00020;2\n\u0010#\u001a\u00060\u0006R\u00020\u00002\n\b\u0002\u0010R\u001a\u0004\u0018\u00010P2\b\b\u0002\u0010G\u001a\u000208H\u0002J\u000e\u0010S\u001a\u00020;2\u0006\u0010L\u001a\u00020.J \u0010T\u001a\u00020;2\u0006\u0010U\u001a\u0002082\u0006\u0010V\u001a\u00020\u00182\u0006\u0010W\u001a\u00020\u0018H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0015\u0010\u0005\u001a\u00060\u0006R\u00020\u0000¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\t\u001a\u00060\u0006R\u00020\u0000¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0011\u001a\u00060\u0006R\u00020\u0000¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\bR\u0015\u0010\u0013\u001a\u00060\u0006R\u00020\u0000¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\bR\u0015\u0010\u0015\u001a\u00060\u0006R\u00020\u0000¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\bR\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001b\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u001f\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001aR\u0015\u0010!\u001a\u00060\u0006R\u00020\u0000¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\bR,\u0010$\u001a\u00060\u0006R\u00020\u00002\n\u0010#\u001a\u00060\u0006R\u00020\u0000@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\b\"\u0004\b&\u0010'R\u0014\u0010(\u001a\b\u0012\u0004\u0012\u00020*0)X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R-\u0010,\u001a\u001e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020/0-j\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020/`0¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0011\u00103\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b4\u0010\u001aR\u0014\u00105\u001a\u00020\u0018X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\u001a¨\u0006Z"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/FloatWindowStateMachine;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "destroyState", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/FloatWindowStateMachine$State;", "getDestroyState", "()Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/FloatWindowStateMachine$State;", "draggingState", "getDraggingState", "exitSnappedTime", "", "getExitSnappedTime", "()J", "setExitSnappedTime", "(J)V", "floatingState", "getFloatingState", "hiddenState", "getHiddenState", "initState", "getInitState", "initialX", "", "getInitialX", "()I", "initialY", "getInitialY", "mainHandler", "Landroid/os/Handler;", "snapZoneX", "getSnapZoneX", "snappedState", "getSnappedState", "newState", "state", "getState", "setState", "(Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/FloatWindowStateMachine$State;)V", "stateListeners", "", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/IStateListener;", "windowDistance", "windowMap", "Ljava/util/LinkedHashMap;", "", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/IFloatWindow;", "Lkotlin/collections/LinkedHashMap;", "getWindowMap", "()Ljava/util/LinkedHashMap;", "windowMargin", "getWindowMargin", "windowOffsetY", "getWindowOffsetY", "addStateListener", "", "l", "alignAllWindow", "", "alignWindowPos", "lead", "Lcom/bytedance/android/livesdk/floatwindow/LiveFloatWindow;", "follow", "offsetX", "offsetY", "canEnterSnapZone", "detachAllWindow", "dismissAllWindow", "ensureWindowEdgeMargin", "window", "async", "reAttachAllWindow", "activity", "Landroid/app/Activity;", "registerWindow", "tag", "topShowing", "transform", "cmd", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/Command;", "transitionToState", "pendingCmd", "unRegisterWindow", "updateWindowPos", "isCtrlWindowTouched", "x", "y", "Companion", "State", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class FloatWindowStateMachine {
    public static final a a = new a(null);
    private final Handler b;
    private final int c;
    private final int d;
    private final int e;
    private final int f;
    private final int g;
    private final List<IStateListener> h;
    private final LinkedHashMap<String, IFloatWindow> i;
    private b j;
    private final b k;
    private final b l;
    private final b m;
    private final b n;
    private long o;
    private final b p;
    private final b q;
    private final Context r;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FloatWindowStateMachine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.b$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class j extends m implements Function0<ab> {
        final /* synthetic */ b b;
        final /* synthetic */ Command c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(b bVar, Command command) {
            super(0);
            this.b = bVar;
            this.c = command;
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            this.b.a(this.c);
            FloatWindowStateMachine.this.a(this.b);
            Command b = FloatWindowStateMachine.this.getJ().getB();
            if (b != null) {
                FloatWindowStateMachine.this.a(b);
                FloatWindowStateMachine.this.getJ().a((Command) ZeusTransformUtils.preCheckCast((Object) null, Command.class, "com.byted.broadcast.lite"));
            }
        }
    }

    /* compiled from: FloatWindowStateMachine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0014\u001a\u00020\u0015*\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0010X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0010X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/FloatWindowStateMachine$Companion;", "", "()V", "ALPHA_OPAQUE", "", "ALPHA_TRANSPARENT", "AUTO_FLOAT_FACTOR", "", "DELAY_HIDE_MSG_WINDOW", "", "ENSURE_WINDOW_EDGE_DELAY", "INITIAL_DELAY_SNAP_CTRL_WINDOW", "SWITCH_CTRL_MENU_TIME", "TAG", "", "WINDOW_EDGE_MARGIN_BOTTOM", "", "WINDOW_EDGE_MARGIN_LEFT", "WINDOW_EDGE_MARGIN_RIGHT", "WINDOW_EDGE_MARGIN_TOP", "isWindowShowing", "", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/FloatWindowStateMachine;", "windowTag", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final boolean a(FloatWindowStateMachine floatWindowStateMachine, String str) {
            l.d(floatWindowStateMachine, "$this$isWindowShowing");
            l.d(str, "windowTag");
            IFloatWindow iFloatWindow = (IFloatWindow) ZeusTransformUtils.preCheckCast(floatWindowStateMachine.e().get(str), IFloatWindow.class, "com.byted.broadcast.lite");
            if (iFloatWindow != null) {
                return iFloatWindow.h();
            }
            return false;
        }
    }

    public FloatWindowStateMachine(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        Context wrapperContext = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.r = wrapperContext;
        this.b = new Handler(Looper.getMainLooper());
        int b2 = ay.b(10);
        this.c = b2;
        this.d = ay.b(10) + UIUtils.getStatusBarHeight(wrapperContext);
        this.e = b2;
        this.f = ay.b(8);
        this.h = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        this.i = new LinkedHashMap<>();
        this.j = new b(this, "default");
        this.k = (b) ZeusTransformUtils.preCheckCast(new h("initState"), b.class, "com.byted.broadcast.lite");
        this.l = (b) ZeusTransformUtils.preCheckCast(new g("hiddenState"), b.class, "com.byted.broadcast.lite");
        this.m = (b) ZeusTransformUtils.preCheckCast(new f("floatingState"), b.class, "com.byted.broadcast.lite");
        this.n = (b) ZeusTransformUtils.preCheckCast(new c("destroyState"), b.class, "com.byted.broadcast.lite");
        this.p = (b) ZeusTransformUtils.preCheckCast(new i("snappedState"), b.class, "com.byted.broadcast.lite");
        this.q = (b) ZeusTransformUtils.preCheckCast(new d("draggingState"), b.class, "com.byted.broadcast.lite");
    }

    /* renamed from: a, reason: from getter */
    public final int getC() {
        return this.c;
    }

    /* renamed from: b, reason: from getter */
    public final int getD() {
        return this.d;
    }

    /* renamed from: c, reason: from getter */
    public final int getE() {
        return this.e;
    }

    /* renamed from: d, reason: from getter */
    public final int getG() {
        return this.g;
    }

    public final LinkedHashMap<String, IFloatWindow> e() {
        return this.i;
    }

    public final void a(String str, IFloatWindow iFloatWindow) {
        IFloatWindow iFloatWindow2 = (IFloatWindow) ZeusTransformUtils.wrapperContextForParams(iFloatWindow, IFloatWindow.class, "com.byted.broadcast.lite");
        l.d(str, "tag");
        l.d(iFloatWindow2, "window");
        if (this.i.containsKey(str)) {
            return;
        }
        ((Map) ZeusTransformUtils.preCheckCast(this.i, Map.class, "com.byted.broadcast.lite")).put(str, iFloatWindow2);
        iFloatWindow2.A_();
    }

    public final void a(String str) {
        l.d(str, "tag");
        IFloatWindow iFloatWindow = (IFloatWindow) ZeusTransformUtils.preCheckCast(this.i.remove(str), IFloatWindow.class, "com.byted.broadcast.lite");
        if (iFloatWindow != null) {
            com.bytedance.android.livesdk.floatwindow.f b2 = iFloatWindow.b();
            if (b2 != null) {
                b2.c();
            }
            iFloatWindow.i();
            if (ZeusTransformUtils.instanceOf(iFloatWindow, IStateListener.class)) {
                this.h.remove(iFloatWindow);
            }
        }
    }

    public final void f() {
        Iterator it = ((Map) ZeusTransformUtils.preCheckCast(this.i, Map.class, "com.byted.broadcast.lite")).entrySet().iterator();
        while (it.hasNext()) {
            ((IFloatWindow) ZeusTransformUtils.preCheckCast(((Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite")).getValue(), IFloatWindow.class, "com.byted.broadcast.lite")).i();
        }
        this.i.clear();
    }

    public final void g() {
        Iterator it = ((Map) ZeusTransformUtils.preCheckCast(this.i, Map.class, "com.byted.broadcast.lite")).entrySet().iterator();
        while (it.hasNext()) {
            ((IFloatWindow) ZeusTransformUtils.preCheckCast(((Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite")).getValue(), IFloatWindow.class, "com.byted.broadcast.lite")).g();
        }
    }

    public final void a(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        l.d(activity2, "activity");
        Iterator it = ((Map) ZeusTransformUtils.preCheckCast(this.i, Map.class, "com.byted.broadcast.lite")).entrySet().iterator();
        while (it.hasNext()) {
            ((IFloatWindow) ZeusTransformUtils.preCheckCast(((Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite")).getValue(), IFloatWindow.class, "com.byted.broadcast.lite")).a(activity2);
        }
    }

    public final boolean a(IStateListener iStateListener) {
        IStateListener iStateListener2 = (IStateListener) ZeusTransformUtils.wrapperContextForParams(iStateListener, IStateListener.class, "com.byted.broadcast.lite");
        l.d(iStateListener2, "l");
        return this.h.add(iStateListener2);
    }

    /* renamed from: h, reason: from getter */
    public final b getJ() {
        return this.j;
    }

    public final void a(b bVar) {
        l.d(bVar, "newState");
        if (l.a(this.j, bVar)) {
            return;
        }
        b bVar2 = this.j;
        bVar2.b(bVar2, bVar);
        this.j = bVar;
        bVar.a(bVar2, bVar);
    }

    /* compiled from: FloatWindowStateMachine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0096\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J \u0010\r\u001a\u00020\u000e2\n\u0010\u000f\u001a\u00060\u0000R\u00020\u00102\n\u0010\u0011\u001a\u00060\u0000R\u00020\u0010H\u0016J \u0010\u0012\u001a\u00020\u000e2\n\u0010\u0011\u001a\u00060\u0000R\u00020\u00102\n\u0010\u0013\u001a\u00060\u0000R\u00020\u0010H\u0016J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/FloatWindowStateMachine$State;", "", "name", "", "(Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/FloatWindowStateMachine;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "pendingCmd", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/Command;", "getPendingCmd", "()Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/Command;", "setPendingCmd", "(Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/Command;)V", "enterState", "", "oldState", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/FloatWindowStateMachine;", "currentState", "exitState", "newState", "handleCommand", "", "cmd", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public class b {
        final /* synthetic */ FloatWindowStateMachine a;
        private Command b;
        private final String c;

        public b(FloatWindowStateMachine floatWindowStateMachine, String str) {
            l.d(str, "name");
            this.a = floatWindowStateMachine;
            this.c = str;
        }

        /* renamed from: b, reason: from getter */
        public final String getC() {
            return this.c;
        }

        /* renamed from: a, reason: from getter */
        public final Command getB() {
            return this.b;
        }

        public final void a(Command command) {
            this.b = command;
        }

        public void a(b bVar, b bVar2) {
            l.d(bVar, "oldState");
            l.d(bVar2, "currentState");
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.a.h, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((IStateListener) ZeusTransformUtils.preCheckCast(it.next(), IStateListener.class, "com.byted.broadcast.lite")).a(bVar, bVar2);
            }
        }

        public void b(b bVar, b bVar2) {
            l.d(bVar, "currentState");
            l.d(bVar2, "newState");
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.a.h, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((IStateListener) ZeusTransformUtils.preCheckCast(it.next(), IStateListener.class, "com.byted.broadcast.lite")).b(bVar, bVar2);
            }
        }

        public boolean b(Command command) {
            l.d(command, "cmd");
            int i = com.bytedance.android.livesdk.broadcast.floatwindow.game.c.a[command.ordinal()];
            if (i == 1) {
                FloatWindowStateMachine floatWindowStateMachine = this.a;
                FloatWindowStateMachine.a(floatWindowStateMachine, floatWindowStateMachine.getK(), null, false, 6, null);
            } else if (i == 2) {
                FloatWindowStateMachine floatWindowStateMachine2 = this.a;
                FloatWindowStateMachine.a(floatWindowStateMachine2, floatWindowStateMachine2.getL(), null, false, 6, null);
            } else if (i == 3) {
                FloatWindowStateMachine floatWindowStateMachine3 = this.a;
                FloatWindowStateMachine.a(floatWindowStateMachine3, floatWindowStateMachine3.getN(), null, false, 6, null);
            } else if (i == 4) {
                FloatWindowStateMachine floatWindowStateMachine4 = this.a;
                FloatWindowStateMachine.a(floatWindowStateMachine4, floatWindowStateMachine4.getM(), null, false, 6, null);
            } else {
                if (i != 5) {
                    return false;
                }
                FloatWindowStateMachine floatWindowStateMachine5 = this.a;
                FloatWindowStateMachine.a(floatWindowStateMachine5, floatWindowStateMachine5.getP(), null, false, 6, null);
            }
            return true;
        }
    }

    /* compiled from: FloatWindowStateMachine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00060\u0001R\u00020\u0002J \u0010\b\u001a\u00020\t2\n\u0010\n\u001a\u00060\u0001R\u00020\u00022\n\u0010\u000b\u001a\u00060\u0001R\u00020\u0002H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0003\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"com/bytedance/android/livesdk/broadcast/floatwindow/game/FloatWindowStateMachine$initState$1", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/FloatWindowStateMachine$State;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/FloatWindowStateMachine;", "isInit", "", "()Z", "setInit", "(Z)V", "enterState", "", "oldState", "currentState", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.b$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class h extends b {
        private boolean c;

        h(String str) {
            super(FloatWindowStateMachine.this, str);
        }

        @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.FloatWindowStateMachine.b
        public void a(b bVar, b bVar2) {
            l.d(bVar, "oldState");
            l.d(bVar2, "currentState");
            super.a(bVar, bVar2);
            if (this.c) {
                return;
            }
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(FloatWindowStateMachine.this.h, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((IStateListener) ZeusTransformUtils.preCheckCast(it.next(), IStateListener.class, "com.byted.broadcast.lite")).D_();
            }
            Iterator it2 = ((Map) ZeusTransformUtils.preCheckCast(FloatWindowStateMachine.this.e(), Map.class, "com.byted.broadcast.lite")).entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, "com.byted.broadcast.lite");
                FloatWindowStateMachine floatWindowStateMachine = FloatWindowStateMachine.this;
                IFloatWindow iFloatWindow = (IFloatWindow) ZeusTransformUtils.preCheckCast(floatWindowStateMachine.e().get("control_view"), IFloatWindow.class, "com.byted.broadcast.lite");
                floatWindowStateMachine.a(iFloatWindow != null ? iFloatWindow.b() : null, ((IFloatWindow) ZeusTransformUtils.preCheckCast(entry.getValue(), IFloatWindow.class, "com.byted.broadcast.lite")).b(), FloatWindowStateMachine.this.p(), FloatWindowStateMachine.this.getG());
                ((IFloatWindow) ZeusTransformUtils.preCheckCast(entry.getValue(), IFloatWindow.class, "com.byted.broadcast.lite")).f();
            }
            this.c = true;
        }
    }

    /* renamed from: i, reason: from getter */
    public final b getK() {
        return this.k;
    }

    /* compiled from: FloatWindowStateMachine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00060\u0001R\u00020\u0002J \u0010\u0003\u001a\u00020\u00042\n\u0010\u0005\u001a\u00060\u0001R\u00020\u00022\n\u0010\u0006\u001a\u00060\u0001R\u00020\u0002H\u0016J \u0010\u0007\u001a\u00020\u00042\n\u0010\u0006\u001a\u00060\u0001R\u00020\u00022\n\u0010\b\u001a\u00060\u0001R\u00020\u0002H\u0016J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"}, d2 = {"com/bytedance/android/livesdk/broadcast/floatwindow/game/FloatWindowStateMachine$hiddenState$1", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/FloatWindowStateMachine$State;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/FloatWindowStateMachine;", "enterState", "", "oldState", "currentState", "exitState", "newState", "handleCommand", "", "cmd", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/Command;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.b$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g extends b {
        g(String str) {
            super(FloatWindowStateMachine.this, str);
        }

        @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.FloatWindowStateMachine.b
        public void a(b bVar, b bVar2) {
            l.d(bVar, "oldState");
            l.d(bVar2, "currentState");
            super.a(bVar, bVar2);
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(FloatWindowStateMachine.this.h, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((IStateListener) ZeusTransformUtils.preCheckCast(it.next(), IStateListener.class, "com.byted.broadcast.lite")).C_();
            }
        }

        @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.FloatWindowStateMachine.b
        public void b(b bVar, b bVar2) {
            IFloatWindow iFloatWindow;
            l.d(bVar, "currentState");
            l.d(bVar2, "newState");
            super.b(bVar, bVar2);
            if (!l.a(bVar2, FloatWindowStateMachine.this.getM()) || (iFloatWindow = (IFloatWindow) ZeusTransformUtils.preCheckCast(FloatWindowStateMachine.this.e().get("control_view"), IFloatWindow.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            iFloatWindow.B_();
        }

        @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.FloatWindowStateMachine.b
        public boolean b(Command command) {
            l.d(command, "cmd");
            if (com.bytedance.android.livesdk.broadcast.floatwindow.game.d.a[command.ordinal()] != 1) {
                return super.b(command);
            }
            return true;
        }
    }

    /* renamed from: j, reason: from getter */
    public final b getL() {
        return this.l;
    }

    /* compiled from: FloatWindowStateMachine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00060\u0001R\u00020\u0002J \u0010\u0003\u001a\u00020\u00042\n\u0010\u0005\u001a\u00060\u0001R\u00020\u00022\n\u0010\u0006\u001a\u00060\u0001R\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"com/bytedance/android/livesdk/broadcast/floatwindow/game/FloatWindowStateMachine$floatingState$1", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/FloatWindowStateMachine$State;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/FloatWindowStateMachine;", "enterState", "", "oldState", "currentState", "handleCommand", "", "cmd", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/Command;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.b$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f extends b {
        f(String str) {
            super(FloatWindowStateMachine.this, str);
        }

        @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.FloatWindowStateMachine.b
        public void a(b bVar, b bVar2) {
            l.d(bVar, "oldState");
            l.d(bVar2, "currentState");
            super.a(bVar, bVar2);
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(FloatWindowStateMachine.this.h, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((IStateListener) ZeusTransformUtils.preCheckCast(it.next(), IStateListener.class, "com.byted.broadcast.lite")).c();
            }
        }

        @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.FloatWindowStateMachine.b
        public boolean b(Command command) {
            l.d(command, "cmd");
            switch (com.bytedance.android.livesdk.broadcast.floatwindow.game.d.b[command.ordinal()]) {
                case 1:
                    Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(FloatWindowStateMachine.this.h, Iterable.class, "com.byted.broadcast.lite")).iterator();
                    while (it.hasNext()) {
                        ((IStateListener) ZeusTransformUtils.preCheckCast(it.next(), IStateListener.class, "com.byted.broadcast.lite")).a(command);
                    }
                    FloatWindowStateMachine floatWindowStateMachine = FloatWindowStateMachine.this;
                    FloatWindowStateMachine.a(floatWindowStateMachine, floatWindowStateMachine.getP(), null, false, 6, null);
                    return true;
                case 2:
                    Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(FloatWindowStateMachine.this.h, Iterable.class, "com.byted.broadcast.lite")).iterator();
                    while (it2.hasNext()) {
                        ((IStateListener) ZeusTransformUtils.preCheckCast(it2.next(), IStateListener.class, "com.byted.broadcast.lite")).a(command);
                    }
                    return true;
                case 3:
                case 4:
                    FloatWindowStateMachine floatWindowStateMachine2 = FloatWindowStateMachine.this;
                    FloatWindowStateMachine.a(floatWindowStateMachine2, floatWindowStateMachine2.getQ(), null, false, 6, null);
                    Iterator it3 = ((Iterable) ZeusTransformUtils.preCheckCast(FloatWindowStateMachine.this.h, Iterable.class, "com.byted.broadcast.lite")).iterator();
                    while (it3.hasNext()) {
                        ((IStateListener) ZeusTransformUtils.preCheckCast(it3.next(), IStateListener.class, "com.byted.broadcast.lite")).a(command);
                    }
                    return true;
                case 5:
                    Iterator it4 = ((Iterable) ZeusTransformUtils.preCheckCast(FloatWindowStateMachine.this.h, Iterable.class, "com.byted.broadcast.lite")).iterator();
                    while (it4.hasNext()) {
                        ((IStateListener) ZeusTransformUtils.preCheckCast(it4.next(), IStateListener.class, "com.byted.broadcast.lite")).a(command);
                    }
                    return true;
                case 6:
                    Iterator it5 = ((Iterable) ZeusTransformUtils.preCheckCast(FloatWindowStateMachine.this.h, Iterable.class, "com.byted.broadcast.lite")).iterator();
                    while (it5.hasNext()) {
                        ((IStateListener) ZeusTransformUtils.preCheckCast(it5.next(), IStateListener.class, "com.byted.broadcast.lite")).a(command);
                    }
                    return true;
                case 7:
                    Iterator it6 = ((Iterable) ZeusTransformUtils.preCheckCast(FloatWindowStateMachine.this.h, Iterable.class, "com.byted.broadcast.lite")).iterator();
                    while (it6.hasNext()) {
                        ((IStateListener) ZeusTransformUtils.preCheckCast(it6.next(), IStateListener.class, "com.byted.broadcast.lite")).a(command);
                    }
                    return true;
                case 8:
                    FloatWindowStateMachine floatWindowStateMachine3 = FloatWindowStateMachine.this;
                    FloatWindowStateMachine.a(floatWindowStateMachine3, floatWindowStateMachine3.getP(), null, false, 6, null);
                    Iterator it7 = ((Iterable) ZeusTransformUtils.preCheckCast(FloatWindowStateMachine.this.h, Iterable.class, "com.byted.broadcast.lite")).iterator();
                    while (it7.hasNext()) {
                        ((IStateListener) ZeusTransformUtils.preCheckCast(it7.next(), IStateListener.class, "com.byted.broadcast.lite")).a(command);
                    }
                    return true;
                case DailyRankMessage.TYPE_CUSTOMIZED_HOUR_RANK /* 9 */:
                    Iterator it8 = ((Iterable) ZeusTransformUtils.preCheckCast(FloatWindowStateMachine.this.h, Iterable.class, "com.byted.broadcast.lite")).iterator();
                    while (it8.hasNext()) {
                        ((IStateListener) ZeusTransformUtils.preCheckCast(it8.next(), IStateListener.class, "com.byted.broadcast.lite")).a(command);
                    }
                    return true;
                case Prop.CNY_PROP_SEND_COUNT /* 10 */:
                    Iterator it9 = ((Iterable) ZeusTransformUtils.preCheckCast(FloatWindowStateMachine.this.h, Iterable.class, "com.byted.broadcast.lite")).iterator();
                    while (it9.hasNext()) {
                        ((IStateListener) ZeusTransformUtils.preCheckCast(it9.next(), IStateListener.class, "com.byted.broadcast.lite")).a(command);
                    }
                    return true;
                case 11:
                    Iterator it10 = ((Iterable) ZeusTransformUtils.preCheckCast(FloatWindowStateMachine.this.h, Iterable.class, "com.byted.broadcast.lite")).iterator();
                    while (it10.hasNext()) {
                        ((IStateListener) ZeusTransformUtils.preCheckCast(it10.next(), IStateListener.class, "com.byted.broadcast.lite")).a(command);
                    }
                    return true;
                default:
                    return super.b(command);
            }
        }
    }

    /* renamed from: k, reason: from getter */
    public final b getM() {
        return this.m;
    }

    /* compiled from: FloatWindowStateMachine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00060\u0001R\u00020\u0002J \u0010\u0003\u001a\u00020\u00042\n\u0010\u0005\u001a\u00060\u0001R\u00020\u00022\n\u0010\u0006\u001a\u00060\u0001R\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/broadcast/floatwindow/game/FloatWindowStateMachine$destroyState$1", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/FloatWindowStateMachine$State;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/FloatWindowStateMachine;", "enterState", "", "oldState", "currentState", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c extends b {
        c(String str) {
            super(FloatWindowStateMachine.this, str);
        }

        @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.FloatWindowStateMachine.b
        public void a(b bVar, b bVar2) {
            l.d(bVar, "oldState");
            l.d(bVar2, "currentState");
            super.a(bVar, bVar2);
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(FloatWindowStateMachine.this.h, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((IStateListener) ZeusTransformUtils.preCheckCast(it.next(), IStateListener.class, "com.byted.broadcast.lite")).e();
            }
        }
    }

    /* renamed from: l, reason: from getter */
    public final b getN() {
        return this.n;
    }

    public final void a(long j2) {
        this.o = j2;
    }

    /* renamed from: m, reason: from getter */
    public final long getO() {
        return this.o;
    }

    /* compiled from: FloatWindowStateMachine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00060\u0001R\u00020\u0002J \u0010\u0003\u001a\u00020\u00042\n\u0010\u0005\u001a\u00060\u0001R\u00020\u00022\n\u0010\u0006\u001a\u00060\u0001R\u00020\u0002H\u0016J \u0010\u0007\u001a\u00020\u00042\n\u0010\u0006\u001a\u00060\u0001R\u00020\u00022\n\u0010\b\u001a\u00060\u0001R\u00020\u0002H\u0016J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"}, d2 = {"com/bytedance/android/livesdk/broadcast/floatwindow/game/FloatWindowStateMachine$snappedState$1", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/FloatWindowStateMachine$State;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/FloatWindowStateMachine;", "enterState", "", "oldState", "currentState", "exitState", "newState", "handleCommand", "", "cmd", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/Command;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.b$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class i extends b {
        i(String str) {
            super(FloatWindowStateMachine.this, str);
        }

        @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.FloatWindowStateMachine.b
        public void a(b bVar, b bVar2) {
            l.d(bVar, "oldState");
            l.d(bVar2, "currentState");
            super.a(bVar, bVar2);
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(FloatWindowStateMachine.this.h, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((IStateListener) ZeusTransformUtils.preCheckCast(it.next(), IStateListener.class, "com.byted.broadcast.lite")).d();
            }
        }

        @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.FloatWindowStateMachine.b
        public void b(b bVar, b bVar2) {
            l.d(bVar, "currentState");
            l.d(bVar2, "newState");
            super.b(bVar, bVar2);
            FloatWindowStateMachine.this.a(SystemClock.uptimeMillis());
        }

        @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.FloatWindowStateMachine.b
        public boolean b(Command command) {
            l.d(command, "cmd");
            switch (com.bytedance.android.livesdk.broadcast.floatwindow.game.d.c[command.ordinal()]) {
                case 1:
                    Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(FloatWindowStateMachine.this.h, Iterable.class, "com.byted.broadcast.lite")).iterator();
                    while (it.hasNext()) {
                        ((IStateListener) ZeusTransformUtils.preCheckCast(it.next(), IStateListener.class, "com.byted.broadcast.lite")).a(command);
                    }
                    return true;
                case 2:
                    Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(FloatWindowStateMachine.this.h, Iterable.class, "com.byted.broadcast.lite")).iterator();
                    while (it2.hasNext()) {
                        ((IStateListener) ZeusTransformUtils.preCheckCast(it2.next(), IStateListener.class, "com.byted.broadcast.lite")).a(command);
                    }
                    FloatWindowStateMachine floatWindowStateMachine = FloatWindowStateMachine.this;
                    FloatWindowStateMachine.a(floatWindowStateMachine, floatWindowStateMachine.getQ(), null, false, 6, null);
                    return true;
                case 3:
                    Iterator it3 = ((Iterable) ZeusTransformUtils.preCheckCast(FloatWindowStateMachine.this.h, Iterable.class, "com.byted.broadcast.lite")).iterator();
                    while (it3.hasNext()) {
                        ((IStateListener) ZeusTransformUtils.preCheckCast(it3.next(), IStateListener.class, "com.byted.broadcast.lite")).a(command);
                    }
                    Object t = command.getT();
                    if (!ZeusTransformUtils.instanceOf(t, PosInfo.class)) {
                        t = null;
                    }
                    PosInfo posInfo = (PosInfo) ZeusTransformUtils.preCheckCast(t, PosInfo.class, "com.byted.broadcast.lite");
                    if (posInfo != null) {
                        FloatWindowStateMachine.this.a(posInfo.getA(), posInfo.getB(), posInfo.getC());
                    }
                    FloatWindowStateMachine floatWindowStateMachine2 = FloatWindowStateMachine.this;
                    FloatWindowStateMachine.a(floatWindowStateMachine2, floatWindowStateMachine2.getQ(), null, false, 2, null);
                    return true;
                case 4:
                    Iterator it4 = ((Iterable) ZeusTransformUtils.preCheckCast(FloatWindowStateMachine.this.h, Iterable.class, "com.byted.broadcast.lite")).iterator();
                    while (it4.hasNext()) {
                        ((IStateListener) ZeusTransformUtils.preCheckCast(it4.next(), IStateListener.class, "com.byted.broadcast.lite")).a(command);
                    }
                    return true;
                case 5:
                    Iterator it5 = ((Iterable) ZeusTransformUtils.preCheckCast(FloatWindowStateMachine.this.h, Iterable.class, "com.byted.broadcast.lite")).iterator();
                    while (it5.hasNext()) {
                        ((IStateListener) ZeusTransformUtils.preCheckCast(it5.next(), IStateListener.class, "com.byted.broadcast.lite")).a(command);
                    }
                    return true;
                case 6:
                    Iterator it6 = ((Iterable) ZeusTransformUtils.preCheckCast(FloatWindowStateMachine.this.h, Iterable.class, "com.byted.broadcast.lite")).iterator();
                    while (it6.hasNext()) {
                        ((IStateListener) ZeusTransformUtils.preCheckCast(it6.next(), IStateListener.class, "com.byted.broadcast.lite")).a(command);
                    }
                    FloatWindowStateMachine floatWindowStateMachine3 = FloatWindowStateMachine.this;
                    FloatWindowStateMachine.a(floatWindowStateMachine3, floatWindowStateMachine3.getM(), null, false, 6, null);
                    return true;
                case 7:
                    Iterator it7 = ((Iterable) ZeusTransformUtils.preCheckCast(FloatWindowStateMachine.this.h, Iterable.class, "com.byted.broadcast.lite")).iterator();
                    while (it7.hasNext()) {
                        ((IStateListener) ZeusTransformUtils.preCheckCast(it7.next(), IStateListener.class, "com.byted.broadcast.lite")).a(command);
                    }
                    return true;
                case 8:
                    Iterator it8 = ((Iterable) ZeusTransformUtils.preCheckCast(FloatWindowStateMachine.this.h, Iterable.class, "com.byted.broadcast.lite")).iterator();
                    while (it8.hasNext()) {
                        ((IStateListener) ZeusTransformUtils.preCheckCast(it8.next(), IStateListener.class, "com.byted.broadcast.lite")).a(command);
                    }
                    return true;
                case DailyRankMessage.TYPE_CUSTOMIZED_HOUR_RANK /* 9 */:
                    Iterator it9 = ((Iterable) ZeusTransformUtils.preCheckCast(FloatWindowStateMachine.this.h, Iterable.class, "com.byted.broadcast.lite")).iterator();
                    while (it9.hasNext()) {
                        ((IStateListener) ZeusTransformUtils.preCheckCast(it9.next(), IStateListener.class, "com.byted.broadcast.lite")).a(command);
                    }
                    return true;
                default:
                    return super.b(command);
            }
        }
    }

    /* renamed from: n, reason: from getter */
    public final b getP() {
        return this.p;
    }

    /* compiled from: FloatWindowStateMachine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00060\u0001R\u00020\u0002J \u0010\u0003\u001a\u00020\u00042\n\u0010\u0005\u001a\u00060\u0001R\u00020\u00022\n\u0010\u0006\u001a\u00060\u0001R\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\u0004H\u0002J\b\u0010\f\u001a\u00020\u0004H\u0002¨\u0006\r"}, d2 = {"com/bytedance/android/livesdk/broadcast/floatwindow/game/FloatWindowStateMachine$draggingState$1", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/FloatWindowStateMachine$State;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/FloatWindowStateMachine;", "enterState", "", "oldState", "currentState", "handleCommand", "", "cmd", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/Command;", "onDragEnd", "onDragStart", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.b$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d extends b {
        private final void d() {
        }

        d(String str) {
            super(FloatWindowStateMachine.this, str);
        }

        @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.FloatWindowStateMachine.b
        public void a(b bVar, b bVar2) {
            l.d(bVar, "oldState");
            l.d(bVar2, "currentState");
            super.a(bVar, bVar2);
            d();
        }

        @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.FloatWindowStateMachine.b
        public boolean b(Command command) {
            l.d(command, "cmd");
            switch (com.bytedance.android.livesdk.broadcast.floatwindow.game.d.d[command.ordinal()]) {
                case 1:
                    Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(FloatWindowStateMachine.this.h, Iterable.class, "com.byted.broadcast.lite")).iterator();
                    while (it.hasNext()) {
                        ((IStateListener) ZeusTransformUtils.preCheckCast(it.next(), IStateListener.class, "com.byted.broadcast.lite")).a(command);
                    }
                    FloatWindowStateMachine floatWindowStateMachine = FloatWindowStateMachine.this;
                    FloatWindowStateMachine.a(floatWindowStateMachine, floatWindowStateMachine.getP(), null, false, 6, null);
                    return true;
                case 2:
                    Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(FloatWindowStateMachine.this.h, Iterable.class, "com.byted.broadcast.lite")).iterator();
                    while (it2.hasNext()) {
                        ((IStateListener) ZeusTransformUtils.preCheckCast(it2.next(), IStateListener.class, "com.byted.broadcast.lite")).a(command);
                    }
                    d();
                    return true;
                case 3:
                    Iterator it3 = ((Iterable) ZeusTransformUtils.preCheckCast(FloatWindowStateMachine.this.h, Iterable.class, "com.byted.broadcast.lite")).iterator();
                    while (it3.hasNext()) {
                        ((IStateListener) ZeusTransformUtils.preCheckCast(it3.next(), IStateListener.class, "com.byted.broadcast.lite")).a(command);
                    }
                    Object t = command.getT();
                    if (!ZeusTransformUtils.instanceOf(t, PosInfo.class)) {
                        t = null;
                    }
                    PosInfo posInfo = (PosInfo) ZeusTransformUtils.preCheckCast(t, PosInfo.class, "com.byted.broadcast.lite");
                    if (posInfo == null) {
                        return true;
                    }
                    FloatWindowStateMachine.this.a(posInfo.getA(), posInfo.getB(), posInfo.getC());
                    return true;
                case 4:
                    Iterator it4 = ((Iterable) ZeusTransformUtils.preCheckCast(FloatWindowStateMachine.this.h, Iterable.class, "com.byted.broadcast.lite")).iterator();
                    while (it4.hasNext()) {
                        ((IStateListener) ZeusTransformUtils.preCheckCast(it4.next(), IStateListener.class, "com.byted.broadcast.lite")).a(command);
                    }
                    FloatWindowStateMachine floatWindowStateMachine2 = FloatWindowStateMachine.this;
                    FloatWindowStateMachine.a(floatWindowStateMachine2, floatWindowStateMachine2.getM(), command, false, 4, null);
                    return true;
                case 5:
                    Iterator it5 = ((Iterable) ZeusTransformUtils.preCheckCast(FloatWindowStateMachine.this.h, Iterable.class, "com.byted.broadcast.lite")).iterator();
                    while (it5.hasNext()) {
                        ((IStateListener) ZeusTransformUtils.preCheckCast(it5.next(), IStateListener.class, "com.byted.broadcast.lite")).a(command);
                    }
                    c();
                    return true;
                case 6:
                    Iterator it6 = ((Iterable) ZeusTransformUtils.preCheckCast(FloatWindowStateMachine.this.h, Iterable.class, "com.byted.broadcast.lite")).iterator();
                    while (it6.hasNext()) {
                        ((IStateListener) ZeusTransformUtils.preCheckCast(it6.next(), IStateListener.class, "com.byted.broadcast.lite")).a(command);
                    }
                    return true;
                default:
                    return super.b(command);
            }
        }

        private final void c() {
            if (FloatWindowStateMachine.this.r()) {
                FloatWindowStateMachine floatWindowStateMachine = FloatWindowStateMachine.this;
                FloatWindowStateMachine.a(floatWindowStateMachine, floatWindowStateMachine.getP(), null, false, 6, null);
            } else {
                FloatWindowStateMachine floatWindowStateMachine2 = FloatWindowStateMachine.this;
                FloatWindowStateMachine.a(floatWindowStateMachine2, floatWindowStateMachine2.getM(), null, false, 6, null);
            }
        }
    }

    /* renamed from: o, reason: from getter */
    public final b getQ() {
        return this.q;
    }

    public final void a(Command command) {
        l.d(command, "cmd");
        if (l.a(this.j, this.n)) {
            com.bytedance.android.live.core.b_.a.e("GameUiStateMachine", "stateMachine is destroy, cmd=" + command);
            return;
        }
        command.a(this.j);
        if (this.j.b(command)) {
            return;
        }
        Logger.e("GameUiStateMachine", "not handleCommand, state=" + this.j + ", cmd=" + command);
    }

    static /* synthetic */ void a(FloatWindowStateMachine floatWindowStateMachine, b bVar, Command command, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            command = (Command) ZeusTransformUtils.preCheckCast((Object) null, Command.class, "com.byted.broadcast.lite");
        }
        if ((i2 & 4) != 0) {
            z = true;
        }
        floatWindowStateMachine.a(bVar, command, z);
    }

    private final void a(b bVar, Command command, boolean z) {
        Function0 function0 = (Function0) ZeusTransformUtils.preCheckCast(new j(bVar, command), Function0.class, "com.byted.broadcast.lite");
        if (z) {
            this.b.post((Runnable) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.broadcast.floatwindow.game.e(function0), Runnable.class, "com.byted.broadcast.lite"));
        } else {
            function0.invoke();
        }
    }

    /* compiled from: FloatWindowStateMachine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.b$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e implements Runnable {
        final /* synthetic */ com.bytedance.android.livesdk.floatwindow.f b;

        e(com.bytedance.android.livesdk.floatwindow.f fVar) {
            this.b = fVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.bytedance.android.livesdk.floatwindow.f b;
            IFloatWindow iFloatWindow;
            com.bytedance.android.livesdk.floatwindow.f b2;
            com.bytedance.android.livesdk.floatwindow.e h;
            com.bytedance.android.livesdk.floatwindow.f b3;
            com.bytedance.android.livesdk.floatwindow.e h2;
            com.bytedance.android.livesdk.floatwindow.f b4;
            View e;
            boolean z;
            com.bytedance.android.livesdk.floatwindow.f fVar = this.b;
            int i = 0;
            if (fVar != null) {
                if (l.a(FloatWindowStateMachine.this.getJ(), FloatWindowStateMachine.this.getN())) {
                    return;
                }
                int screenWidth = UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(FloatWindowStateMachine.this.r, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
                int screenHeight = UIUtils.getScreenHeight((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(FloatWindowStateMachine.this.r, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
                int b5 = screenWidth - ay.b(16);
                View e2 = fVar.e();
                l.b(e2, "it.view");
                int width = b5 - e2.getWidth();
                com.bytedance.android.livesdk.floatwindow.e h3 = fVar.h();
                l.b(h3, "it.floatView");
                if (h3.f() > width) {
                    fVar.h().c(width);
                    z = true;
                } else {
                    z = false;
                }
                int b6 = screenHeight - ay.b(16);
                View e3 = fVar.e();
                l.b(e3, "it.view");
                int height = b6 - e3.getHeight();
                com.bytedance.android.livesdk.floatwindow.e h4 = fVar.h();
                l.b(h4, "it.floatView");
                if (h4.g() > height) {
                    fVar.h().d(height);
                    z = true;
                }
                if (z) {
                    FloatWindowStateMachine floatWindowStateMachine = FloatWindowStateMachine.this;
                    IFloatWindow iFloatWindow2 = (IFloatWindow) ZeusTransformUtils.preCheckCast(floatWindowStateMachine.e().get("control_view"), IFloatWindow.class, "com.byted.broadcast.lite");
                    floatWindowStateMachine.a(fVar, iFloatWindow2 != null ? iFloatWindow2.b() : null, -FloatWindowStateMachine.this.p(), -FloatWindowStateMachine.this.getG());
                }
            }
            IFloatWindow iFloatWindow3 = (IFloatWindow) ZeusTransformUtils.preCheckCast(FloatWindowStateMachine.this.e().get("control_view"), IFloatWindow.class, "com.byted.broadcast.lite");
            if (iFloatWindow3 == null || (b = iFloatWindow3.b()) == null || !b.d()) {
                return;
            }
            int screenWidth2 = UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(FloatWindowStateMachine.this.r, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            IFloatWindow iFloatWindow4 = (IFloatWindow) ZeusTransformUtils.preCheckCast(FloatWindowStateMachine.this.e().get("control_view"), IFloatWindow.class, "com.byted.broadcast.lite");
            int b7 = (screenWidth2 - ay.b(16)) - ((iFloatWindow4 == null || (b4 = iFloatWindow4.b()) == null || (e = b4.e()) == null) ? 0 : e.getWidth());
            IFloatWindow iFloatWindow5 = (IFloatWindow) ZeusTransformUtils.preCheckCast(FloatWindowStateMachine.this.e().get("control_view"), IFloatWindow.class, "com.byted.broadcast.lite");
            if (iFloatWindow5 != null && (b3 = iFloatWindow5.b()) != null && (h2 = b3.h()) != null) {
                i = h2.f();
            }
            if (i <= b7 || (iFloatWindow = (IFloatWindow) ZeusTransformUtils.preCheckCast(FloatWindowStateMachine.this.e().get("control_view"), IFloatWindow.class, "com.byted.broadcast.lite")) == null || (b2 = iFloatWindow.b()) == null || (h = b2.h()) == null) {
                return;
            }
            h.c(b7);
        }
    }

    public final void a(com.bytedance.android.livesdk.floatwindow.f fVar, boolean z) {
        Runnable runnable = (Runnable) ZeusTransformUtils.preCheckCast(new e(fVar), Runnable.class, "com.byted.broadcast.lite");
        if (z) {
            this.b.postDelayed(runnable, 50L);
        } else {
            runnable.run();
        }
    }

    public final int p() {
        IFloatWindow iFloatWindow = (IFloatWindow) ZeusTransformUtils.preCheckCast(this.i.get("control_view"), IFloatWindow.class, "com.byted.broadcast.lite");
        if (iFloatWindow != null) {
            return iFloatWindow.k() + this.f;
        }
        return 0;
    }

    public final void q() {
        Iterator it = ((Map) ZeusTransformUtils.preCheckCast(this.i, Map.class, "com.byted.broadcast.lite")).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            if (!TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(entry.getKey(), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("control_view", CharSequence.class, "com.byted.broadcast.lite")) && !TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(entry.getKey(), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("tray_view", CharSequence.class, "com.byted.broadcast.lite"))) {
                a(((IFloatWindow) ZeusTransformUtils.preCheckCast(entry.getValue(), IFloatWindow.class, "com.byted.broadcast.lite")).b(), p(), this.g);
            }
        }
    }

    public final void a(com.bytedance.android.livesdk.floatwindow.f fVar, int i2, int i3) {
        IFloatWindow iFloatWindow = (IFloatWindow) ZeusTransformUtils.preCheckCast(this.i.get("control_view"), IFloatWindow.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.floatwindow.f b2 = iFloatWindow != null ? iFloatWindow.b() : null;
        if (b2 == null || !b2.d() || fVar == null || !fVar.d()) {
            return;
        }
        com.bytedance.android.livesdk.floatwindow.e h2 = b2.h();
        l.b(h2, "lead.floatView");
        float f2 = h2.f();
        com.bytedance.android.livesdk.floatwindow.e h3 = b2.h();
        l.b(h3, "lead.floatView");
        float g2 = h3.g();
        fVar.h().c((int) (f2 + i2));
        fVar.h().d((int) (g2 + i3));
    }

    public final void a(com.bytedance.android.livesdk.floatwindow.f fVar, com.bytedance.android.livesdk.floatwindow.f fVar2, int i2, int i3) {
        if (fVar == null || !fVar.d() || fVar2 == null || !fVar2.d()) {
            return;
        }
        com.bytedance.android.livesdk.floatwindow.e h2 = fVar.h();
        l.b(h2, "lead.floatView");
        float f2 = h2.f();
        com.bytedance.android.livesdk.floatwindow.e h3 = fVar.h();
        l.b(h3, "lead.floatView");
        float g2 = h3.g();
        fVar2.h().c((int) (f2 + i2));
        fVar2.h().d((int) (g2 + i3));
    }

    public final boolean r() {
        com.bytedance.android.livesdk.floatwindow.f b2;
        com.bytedance.android.livesdk.floatwindow.e h2;
        IFloatWindow iFloatWindow = (IFloatWindow) ZeusTransformUtils.preCheckCast(this.i.get("control_view"), IFloatWindow.class, "com.byted.broadcast.lite");
        return ((iFloatWindow == null || (b2 = iFloatWindow.b()) == null || (h2 = b2.h()) == null) ? 0 : h2.f()) < this.e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z, int i2, int i3) {
        int i4;
        int i5;
        int i6;
        View e2;
        boolean z2;
        int p;
        int i7;
        View e3;
        View e4;
        com.bytedance.android.livesdk.floatwindow.f b2;
        View view = null;
        com.bytedance.android.livesdk.floatwindow.f fVar = (com.bytedance.android.livesdk.floatwindow.f) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.android.livesdk.floatwindow.f.class, "com.byted.broadcast.lite");
        ArrayList arrayList = new ArrayList();
        boolean z3 = true;
        if (z) {
            fVar = (com.bytedance.android.livesdk.floatwindow.f) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.floatwindow.g.b("control_view"), com.bytedance.android.livesdk.floatwindow.f.class, "com.byted.broadcast.lite");
            Iterator it = ((Map) ZeusTransformUtils.preCheckCast(this.i, Map.class, "com.byted.broadcast.lite")).entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                if (!TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(entry.getKey(), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("control_view", CharSequence.class, "com.byted.broadcast.lite")) && !TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(entry.getKey(), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("tray_view", CharSequence.class, "com.byted.broadcast.lite"))) {
                    arrayList.add(((IFloatWindow) ZeusTransformUtils.preCheckCast(entry.getValue(), IFloatWindow.class, "com.byted.broadcast.lite")).b());
                }
            }
        } else {
            Iterator it2 = ((Map) ZeusTransformUtils.preCheckCast(this.i, Map.class, "com.byted.broadcast.lite")).entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry2 = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, "com.byted.broadcast.lite");
                com.bytedance.android.livesdk.floatwindow.f b3 = ((IFloatWindow) ZeusTransformUtils.preCheckCast(entry2.getValue(), IFloatWindow.class, "com.byted.broadcast.lite")).b();
                if (b3 != null && b3.d() && !TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(entry2.getKey(), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("control_view", CharSequence.class, "com.byted.broadcast.lite")) && !TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(entry2.getKey(), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("tray_view", CharSequence.class, "com.byted.broadcast.lite"))) {
                    fVar = ((IFloatWindow) ZeusTransformUtils.preCheckCast(entry2.getValue(), IFloatWindow.class, "com.byted.broadcast.lite")).b();
                } else {
                    arrayList.add(((IFloatWindow) ZeusTransformUtils.preCheckCast(entry2.getValue(), IFloatWindow.class, "com.byted.broadcast.lite")).b());
                }
            }
        }
        if (fVar == null || fVar.h() == null || fVar.e() == null) {
            return;
        }
        IFloatWindow iFloatWindow = (IFloatWindow) ZeusTransformUtils.preCheckCast(this.i.get("control_view"), IFloatWindow.class, "com.byted.broadcast.lite");
        if (iFloatWindow != null && (b2 = iFloatWindow.b()) != null) {
            view = b2.e();
        }
        Iterator it3 = ((Map) ZeusTransformUtils.preCheckCast(this.i, Map.class, "com.byted.broadcast.lite")).entrySet().iterator();
        int i8 = 0;
        int i9 = 0;
        loop1: while (true) {
            i4 = 0;
            while (it3.hasNext()) {
                Map.Entry entry3 = (Map.Entry) ZeusTransformUtils.preCheckCast(it3.next(), Map.Entry.class, "com.byted.broadcast.lite");
                if (((IFloatWindow) ZeusTransformUtils.preCheckCast(entry3.getValue(), IFloatWindow.class, "com.byted.broadcast.lite")).h() && !TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(entry3.getKey(), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("control_view", CharSequence.class, "com.byted.broadcast.lite")) && !TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(entry3.getKey(), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("tray_view", CharSequence.class, "com.byted.broadcast.lite"))) {
                    com.bytedance.android.livesdk.floatwindow.f b4 = ((IFloatWindow) ZeusTransformUtils.preCheckCast(entry3.getValue(), IFloatWindow.class, "com.byted.broadcast.lite")).b();
                    i9 = (b4 == null || (e4 = b4.e()) == null) ? 0 : e4.getWidth();
                    com.bytedance.android.livesdk.floatwindow.f b5 = ((IFloatWindow) ZeusTransformUtils.preCheckCast(entry3.getValue(), IFloatWindow.class, "com.byted.broadcast.lite")).b();
                    if (b5 != null && (e3 = b5.e()) != null) {
                        i4 = e3.getHeight();
                    }
                }
            }
            break loop1;
        }
        if (z) {
            IFloatWindow iFloatWindow2 = (IFloatWindow) ZeusTransformUtils.preCheckCast(this.i.get("control_view"), IFloatWindow.class, "com.byted.broadcast.lite");
            if (iFloatWindow2 != null && iFloatWindow2.h()) {
                i6 = view != null ? view.getWidth() : i9 + 0;
            } else {
                IFloatWindow iFloatWindow3 = (IFloatWindow) ZeusTransformUtils.preCheckCast(this.i.get("control_view"), IFloatWindow.class, "com.byted.broadcast.lite");
                i6 = (iFloatWindow3 != null ? iFloatWindow3.k() : 0) + i9 + this.f;
            }
        } else {
            Iterator it4 = ((Map) ZeusTransformUtils.preCheckCast(this.i, Map.class, "com.byted.broadcast.lite")).entrySet().iterator();
            loop4: while (true) {
                i5 = 0;
                while (it4.hasNext()) {
                    Map.Entry entry4 = (Map.Entry) ZeusTransformUtils.preCheckCast(it4.next(), Map.Entry.class, "com.byted.broadcast.lite");
                    if (((IFloatWindow) ZeusTransformUtils.preCheckCast(entry4.getValue(), IFloatWindow.class, "com.byted.broadcast.lite")).h() && !TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(entry4.getKey(), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("control_view", CharSequence.class, "com.byted.broadcast.lite")) && !TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(entry4.getKey(), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("tray_view", CharSequence.class, "com.byted.broadcast.lite"))) {
                        com.bytedance.android.livesdk.floatwindow.f b6 = ((IFloatWindow) ZeusTransformUtils.preCheckCast(entry4.getValue(), IFloatWindow.class, "com.byted.broadcast.lite")).b();
                        if (b6 != null && (e2 = b6.e()) != null) {
                            i5 = e2.getWidth();
                        }
                    }
                }
                break loop4;
            }
            i6 = i5;
        }
        int max = Math.max(ay.b(com.bytedance.android.livesdk.broadcast.floatwindow.game.window.f.b), i4);
        int screenWidth = UIUtils.getScreenWidth(this.r);
        int screenHeight = UIUtils.getScreenHeight(this.r);
        int b7 = ay.b(10);
        int b8 = (screenHeight - ay.b(16)) - max;
        int b9 = (screenWidth - ay.b(16)) - i6;
        if (i2 < 0) {
            z2 = true;
        } else {
            i8 = i2;
            z2 = false;
        }
        int i10 = i3;
        if (i8 > b9) {
            z2 = true;
        } else {
            b9 = i8;
        }
        if (i10 < b7) {
            i10 = b7;
            z2 = true;
        }
        if (i10 <= b8) {
            z3 = z2;
            b8 = i10;
        }
        if (z3) {
            fVar.h().a(b9, b8);
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            com.bytedance.android.livesdk.floatwindow.f fVar2 = (com.bytedance.android.livesdk.floatwindow.f) ZeusTransformUtils.preCheckCast(it5.next(), com.bytedance.android.livesdk.floatwindow.f.class, "com.byted.broadcast.lite");
            if (fVar2 != null && fVar2.h() != null && fVar2.e() != null && fVar2.d()) {
                if (z) {
                    p = p() + b9;
                    i7 = this.g + b8;
                } else {
                    p = b9 - p();
                    i7 = b8 - this.g;
                }
                fVar2.h().a(p, i7);
            }
        }
    }
}

package com.bytedance.android.livesdk.broadcast.floatwindow.game.window;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.Command;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.FloatWindowStateMachine;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.IPublicScreenFloatWindow;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.msgwindow.FloatMsgViewCallback;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.msgwindow.LiveGameMsgView;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.u;

/* compiled from: LiveGameMsgFloatWindow.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010!\u001a\u00020\"H\u0002J\b\u0010#\u001a\u00020\"H\u0016J\b\u0010$\u001a\u00020\"H\u0002J\b\u0010%\u001a\u00020\u000eH\u0002J\b\u0010&\u001a\u00020\u000eH\u0016J\b\u0010'\u001a\u00020\"H\u0002J\u0018\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0014J\b\u0010+\u001a\u00020\u000eH\u0002J\u0010\u0010,\u001a\u00020\"2\u0006\u0010-\u001a\u00020.H\u0016J \u0010/\u001a\u00020\"2\n\u00100\u001a\u000601R\u00020\t2\n\u0010\u000b\u001a\u000601R\u00020\tH\u0016J \u00102\u001a\u00020\"2\n\u0010\u000b\u001a\u000601R\u00020\t2\n\u00103\u001a\u000601R\u00020\tH\u0016J\b\u00104\u001a\u00020\"H\u0002J\b\u00105\u001a\u00020\"H\u0016J\u0019\u00106\u001a\u00020\"2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0002\u00107J\b\u00108\u001a\u00020\"H\u0002J\u000e\u00109\u001a\u00020\"2\u0006\u0010:\u001a\u00020\u0011R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0014\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\u00020\f8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006;"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/LiveGameMsgFloatWindow;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/LiveGameBaseSideFloatWindow;", "appContext", "Landroid/content/Context;", "activity", "Landroid/app/Activity;", "adapter", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/IPublicScreenFloatWindow$IFloatWindowAdapter;", "stateMachine", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/FloatWindowStateMachine;", "(Landroid/content/Context;Landroid/app/Activity;Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/IPublicScreenFloatWindow$IFloatWindowAdapter;Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/FloatWindowStateMachine;)V", "currentState", "", "isMsgPanelEnabled", "", "()Z", "msgPanelState", "", "msgTimerSubscriber", "Lio/reactivex/disposables/Disposable;", "msgView", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/msgwindow/LiveGameMsgView;", "getMsgView", "()Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/msgwindow/LiveGameMsgView;", "msgWindow", "Lcom/bytedance/android/livesdk/floatwindow/LiveFloatWindow;", "getMsgWindow", "()Lcom/bytedance/android/livesdk/floatwindow/LiveFloatWindow;", "snap2FloatingAction", "Ljava/lang/Runnable;", "tag", "getTag", "()Ljava/lang/String;", "disableMsgPanel", "", "dismiss", "enableMsgPanel", "forceShowStateOnly", "getPanelEnable", "hideMsgWindow", "initFloatView", "Landroid/view/View;", "context", "isDynamicExtPanelShowingNow", "onCommandExecute", "cmd", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/Command;", "onEnterState", "oldState", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/FloatWindowStateMachine$State;", "onExitState", "newState", "onHeightChanged", "onInit", "showMsgWindowFully", "(Ljava/lang/Integer;)V", "startMsgTimer", "updateMsgPanelState", "msgState", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveGameMsgFloatWindow extends LiveGameBaseSideFloatWindow {
    private int a;
    private String b;
    private Disposable c;
    private Runnable d;

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.LiveGameBaseSideFloatWindow
    public String m() {
        return "msg_view";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveGameMsgFloatWindow.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.g$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c<T> implements Consumer<Long> {
        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            LiveGameMsgFloatWindow.this.getC().a(Command.CMD_HIDE_MSG_WINDOW);
            com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.aE;
            kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.LIVE_GAME_MSG_FIRST_SNAPPED");
            cVar.setValue(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveGameMsgFloatWindow.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "throwable", "", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.g$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d<T> implements Consumer<Throwable> {
        public static final d a = new d();

        d() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            kotlin.jvm.internal.l.d(th, "throwable");
            Logger.e(th.getMessage());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveGameMsgFloatWindow(Context context, Activity activity, IPublicScreenFloatWindow.a aVar, FloatWindowStateMachine floatWindowStateMachine) {
        super(floatWindowStateMachine);
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        IPublicScreenFloatWindow.a aVar2 = (IPublicScreenFloatWindow.a) ZeusTransformUtils.wrapperContextForParams(aVar, IPublicScreenFloatWindow.a.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "appContext");
        kotlin.jvm.internal.l.d(activity2, "activity");
        kotlin.jvm.internal.l.d(aVar2, "adapter");
        kotlin.jvm.internal.l.d(floatWindowStateMachine, "stateMachine");
        this.a = 2;
        this.b = "initState";
        a(context2, activity2, aVar2);
    }

    private final com.bytedance.android.livesdk.floatwindow.f p() {
        return getB();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean q() {
        com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.ax;
        kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.LIVE_GAME_MSG_ENABLED");
        return kotlin.jvm.internal.l.a((Boolean) ZeusTransformUtils.preCheckCast(cVar.getValue(), Boolean.class, "com.byted.broadcast.lite"), true);
    }

    public final LiveGameMsgView o() {
        View l = l();
        if (l != null) {
            return (LiveGameMsgView) ZeusTransformUtils.preCheckCast(l, LiveGameMsgView.class, "com.byted.broadcast.lite");
        }
        throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.broadcast.floatwindow.game.window.msgwindow.LiveGameMsgView");
    }

    /* compiled from: LiveGameMsgFloatWindow.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/livesdk/broadcast/floatwindow/game/window/LiveGameMsgFloatWindow$initFloatView$1", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/msgwindow/FloatMsgViewCallback;", "onMsgPanelHeightChanged", "", "onNewMsgArrived", "onPanelStateChanged", "state", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.g$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements FloatMsgViewCallback {
        a() {
        }

        @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.msgwindow.FloatMsgViewCallback
        public void a() {
            LiveGameMsgFloatWindow.this.getC().a(Command.CMD_NEW_COMMON_MSG);
        }

        @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.msgwindow.FloatMsgViewCallback
        public void a(int i) {
            LiveGameMsgFloatWindow.this.a(i);
        }

        @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.msgwindow.FloatMsgViewCallback
        public void b() {
            LiveGameMsgFloatWindow.this.x();
        }
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.LiveGameBaseSideFloatWindow
    public View a(Context context, IPublicScreenFloatWindow.a aVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        IPublicScreenFloatWindow.a aVar2 = (IPublicScreenFloatWindow.a) ZeusTransformUtils.wrapperContextForParams(aVar, IPublicScreenFloatWindow.a.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "context");
        kotlin.jvm.internal.l.d(aVar2, "adapter");
        return (View) ZeusTransformUtils.preCheckCast(new LiveGameMsgView(context2, aVar2, (FloatMsgViewCallback) ZeusTransformUtils.preCheckCast(new a(), FloatMsgViewCallback.class, "com.byted.broadcast.lite"), 2), View.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.LiveGameBaseSideFloatWindow, com.bytedance.android.livesdk.broadcast.floatwindow.game.window.IFloatWindow
    public void i() {
        o().a();
        super.i();
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.LiveGameBaseSideFloatWindow, com.bytedance.android.livesdk.broadcast.floatwindow.game.window.IFloatWindow
    public boolean j() {
        return q();
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.LiveGameBaseSideFloatWindow, com.bytedance.android.livesdk.broadcast.floatwindow.game.IFloatStateListenerAdapter, com.bytedance.android.livesdk.broadcast.floatwindow.game.IStateListener
    public void D_() {
        super.D_();
        t();
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.IFloatStateListenerAdapter, com.bytedance.android.livesdk.broadcast.floatwindow.game.IStateListener
    public void a(Command command) {
        String c2;
        kotlin.jvm.internal.l.d(command, "cmd");
        super.a(command);
        switch (h.a[command.ordinal()]) {
            case 1:
                FloatWindowStateMachine.b u = command.getU();
                c2 = u != null ? u.getC() : null;
                if (c2 != null && c2.hashCode() == -1611014101 && c2.equals("floatingState")) {
                    u();
                    return;
                }
                return;
            case 2:
                FloatWindowStateMachine.b u2 = command.getU();
                c2 = u2 != null ? u2.getC() : null;
                if (c2 != null && c2.hashCode() == -1611014101 && c2.equals("floatingState")) {
                    v();
                    return;
                }
                return;
            case 3:
                FloatWindowStateMachine.b u3 = command.getU();
                String c3 = u3 != null ? u3.getC() : null;
                if (c3 != null && c3.hashCode() == -1611014101 && c3.equals("floatingState")) {
                    if (!FloatWindowStateMachine.a.a(getC(), "control_view") && !s() && q()) {
                        a(this, null, 1, null);
                        return;
                    } else {
                        t();
                        getC().a((com.bytedance.android.livesdk.floatwindow.f) null, true);
                        return;
                    }
                }
                return;
            case 4:
                FloatWindowStateMachine.b u4 = command.getU();
                String c4 = u4 != null ? u4.getC() : null;
                if (c4 != null && c4.hashCode() == -1611014101 && c4.equals("floatingState") && q()) {
                    a(this, null, 1, null);
                    return;
                }
                return;
            case 5:
                FloatWindowStateMachine.b u5 = command.getU();
                String c5 = u5 != null ? u5.getC() : null;
                if (c5 != null && c5.hashCode() == -1611014101 && c5.equals("floatingState") && q()) {
                    a(this, null, 1, null);
                    return;
                }
                return;
            case 6:
                FloatWindowStateMachine.b u6 = command.getU();
                String c6 = u6 != null ? u6.getC() : null;
                if (c6 != null && c6.hashCode() == -576980340 && c6.equals("snappedState")) {
                    Disposable disposable = this.c;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    a(this, null, 1, null);
                    w();
                    return;
                }
                return;
            case 7:
                FloatWindowStateMachine.b u7 = command.getU();
                c2 = u7 != null ? u7.getC() : null;
                if (c2 != null && c2.hashCode() == -576980340 && c2.equals("snappedState")) {
                    t();
                    return;
                }
                return;
            case 8:
                if (h()) {
                    t();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.IFloatStateListenerAdapter, com.bytedance.android.livesdk.broadcast.floatwindow.game.IStateListener
    public void a(FloatWindowStateMachine.b bVar, FloatWindowStateMachine.b bVar2) {
        com.bytedance.android.livesdk.floatwindow.f p;
        kotlin.jvm.internal.l.d(bVar, "oldState");
        kotlin.jvm.internal.l.d(bVar2, "currentState");
        super.a(bVar, bVar2);
        this.b = bVar2.getC();
        String c2 = bVar2.getC();
        switch (c2.hashCode()) {
            case -1611014101:
                if (c2.equals("floatingState")) {
                    Runnable runnable = this.d;
                    if (runnable != null) {
                        runnable.run();
                    }
                    this.d = (Runnable) ZeusTransformUtils.preCheckCast((Object) null, Runnable.class, "com.byted.broadcast.lite");
                    String c3 = bVar.getC();
                    int hashCode = c3.hashCode();
                    if (hashCode == -854904569) {
                        if (c3.equals("hiddenState")) {
                            if (!s() && q()) {
                                a((Integer) 2);
                                return;
                            } else {
                                t();
                                return;
                            }
                        }
                        return;
                    }
                    if (hashCode == -576980340) {
                        if (c3.equals("snappedState") && !s() && q()) {
                            a(Integer.valueOf(this.a));
                            return;
                        }
                        return;
                    }
                    if (hashCode == -19206014 && c3.equals("draggingState")) {
                        long o = getC().getO();
                        if (bVar2.getB() != Command.CMD_CLICK_FLOAT_BALL || SystemClock.uptimeMillis() - o >= 200) {
                            return;
                        }
                        if (!s() && q()) {
                            a(Integer.valueOf(this.a));
                        }
                        bVar2.a((Command) ZeusTransformUtils.preCheckCast((Object) null, Command.class, "com.byted.broadcast.lite"));
                        return;
                    }
                    return;
                }
                return;
            case -1325719369:
                if (!c2.equals("destroyState") || (p = p()) == null) {
                    return;
                }
                p.c();
                return;
            case -854904569:
                if (c2.equals("hiddenState")) {
                    t();
                    return;
                }
                return;
            case -576980340:
                if (c2.equals("snappedState")) {
                    LiveGameMsgView o2 = o();
                    if (!r()) {
                        o2.setState(3);
                    }
                    com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.aE;
                    kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.LIVE_GAME_MSG_FIRST_SNAPPED");
                    Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(cVar.getValue(), Boolean.class, "com.byted.broadcast.lite");
                    kotlin.jvm.internal.l.b(bool, "isFirstMsgSnapped");
                    if (bool.booleanValue() && q()) {
                        com.bytedance.android.livesdk.floatwindow.f p2 = p();
                        if (p2 != null) {
                            p2.a();
                        }
                        w();
                        return;
                    }
                    t();
                    return;
                }
                return;
            case -268756639:
                if (c2.equals("initState")) {
                    getC().a(p(), getC().p(), getC().getG());
                    t();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.IFloatStateListenerAdapter, com.bytedance.android.livesdk.broadcast.floatwindow.game.IStateListener
    public void b(FloatWindowStateMachine.b bVar, FloatWindowStateMachine.b bVar2) {
        kotlin.jvm.internal.l.d(bVar, "currentState");
        kotlin.jvm.internal.l.d(bVar2, "newState");
        super.b(bVar, bVar2);
        String c2 = bVar.getC();
        if (c2.hashCode() == -576980340 && c2.equals("snappedState") && !s()) {
            this.d = (Runnable) ZeusTransformUtils.preCheckCast(new b(), Runnable.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LiveGameMsgFloatWindow.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.g$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (!LiveGameMsgFloatWindow.this.r()) {
                LiveGameMsgFloatWindow.this.o().setState(2);
            }
            if (LiveGameMsgFloatWindow.this.q()) {
                LiveGameMsgFloatWindow.a(LiveGameMsgFloatWindow.this, null, 1, null);
            } else {
                LiveGameMsgFloatWindow.this.getC().a((com.bytedance.android.livesdk.floatwindow.f) null, true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean r() {
        kotlin.jvm.internal.l.b(com.bytedance.android.livesdk.ao.b.ax, "LivePluginProperties.LIVE_GAME_MSG_ENABLED");
        return !kotlin.jvm.internal.l.a((Boolean) ZeusTransformUtils.preCheckCast(r0.getValue(), Boolean.class, "com.byted.broadcast.lite"), true);
    }

    private final boolean s() {
        return getC().e().containsKey("play_view");
    }

    private final void t() {
        com.bytedance.android.livesdk.floatwindow.f p = p();
        if (p != null) {
            p.b();
        }
    }

    static /* synthetic */ void a(LiveGameMsgFloatWindow liveGameMsgFloatWindow, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            num = (Integer) ZeusTransformUtils.preCheckCast((Object) null, Integer.class, "com.byted.broadcast.lite");
        }
        liveGameMsgFloatWindow.a(num);
    }

    private final void a(Integer num) {
        boolean z = num != null && num.intValue() == 4;
        if (q() || z) {
            if (num != null) {
                o().setState(num.intValue());
            }
            com.bytedance.android.livesdk.floatwindow.f p = p();
            if (p == null || p.d()) {
                return;
            }
            B_();
        }
    }

    private final void u() {
        com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.ax;
        kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.LIVE_GAME_MSG_ENABLED");
        cVar.setValue(true);
        o().setState(2);
    }

    private final void v() {
        com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.ax;
        kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.LIVE_GAME_MSG_ENABLED");
        cVar.setValue(false);
        o().setState(4);
    }

    public final void a(int i) {
        this.a = i;
        if (i == 1) {
            getC().a(p(), true);
        }
    }

    private final void w() {
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
        this.c = Observable.timer(5000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new c(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(d.a, Consumer.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x() {
        if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(this.b, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("floatingState", CharSequence.class, "com.byted.broadcast.lite")) && j() && h()) {
            getC().a(p(), true);
        }
    }
}

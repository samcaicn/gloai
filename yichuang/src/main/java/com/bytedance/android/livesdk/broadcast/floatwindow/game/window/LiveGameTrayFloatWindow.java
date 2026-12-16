package com.bytedance.android.livesdk.broadcast.floatwindow.game.window;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.Command;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.FloatWindowStateMachine;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.IFloatStateListenerAdapter;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.IStateListener;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.OrientationInfo;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.IFloatWindow;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: LiveGameTrayFloatWindow.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0010\u001a\u00020\u000eH\u0002J\n\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0014H\u0016J\b\u0010\u0016\u001a\u00020\u000eH\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\u0010\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u000eH\u0016J \u0010\u001d\u001a\u00020\u000e2\n\u0010\u001e\u001a\u00060\u001fR\u00020\t2\n\u0010 \u001a\u00060\u001fR\u00020\tH\u0016J \u0010!\u001a\u00020\u000e2\n\u0010 \u001a\u00060\u001fR\u00020\t2\n\u0010\"\u001a\u00060\u001fR\u00020\tH\u0016J\u0010\u0010#\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010$\u001a\u00020\u000eH\u0016J\u0010\u0010%\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010&\u001a\u00020\u000eH\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/LiveGameTrayFloatWindow;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/IFloatWindow;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/ITrayWindow;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/IFloatStateListenerAdapter;", "appContext", "Landroid/content/Context;", "activity", "Landroid/app/Activity;", "stateMachine", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/FloatWindowStateMachine;", "(Landroid/content/Context;Landroid/app/Activity;Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/FloatWindowStateMachine;)V", "tray", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/TrayView;", "detach", "", "dismiss", "enterSnapped", "getFloatWindow", "Lcom/bytedance/android/livesdk/floatwindow/LiveFloatWindow;", "getSnappedEdgeOffset", "", "getWidth", "hide", "isShowing", "", "onCommandExecute", "cmd", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/Command;", "onDestroyed", "onEnterState", "oldState", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/FloatWindowStateMachine$State;", "currentState", "onExitState", "newState", "onOrientationChanged", "onRegister", "reAttach", "show", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.k, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveGameTrayFloatWindow extends IFloatStateListenerAdapter implements IFloatWindow, ITrayWindow {
    private final TrayView a;
    private final FloatWindowStateMachine b;

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.IFloatWindow
    public com.bytedance.android.livesdk.floatwindow.f b() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.IFloatWindow
    public boolean h() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.IFloatWindow
    public boolean j() {
        return IFloatWindow.a.a(this);
    }

    public LiveGameTrayFloatWindow(Context context, Activity activity, FloatWindowStateMachine floatWindowStateMachine) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "appContext");
        kotlin.jvm.internal.l.d(activity2, "activity");
        kotlin.jvm.internal.l.d(floatWindowStateMachine, "stateMachine");
        this.b = floatWindowStateMachine;
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(context2), ZeusTransformUtils.mapRes(R.layout.ttlive_float_window_control_tray, "layout", "ttlive_float_window_control_tray"), (ViewGroup) null, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(inflate, "LayoutInflater.from(appC…indow_control_tray, null)");
        inflate.setClickable(false);
        this.a = new TrayView(activity2, inflate);
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.IFloatWindow
    public void A_() {
        this.b.a((IStateListener) ZeusTransformUtils.preCheckCast(this, IStateListener.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.IFloatWindow
    public void B_() {
        this.a.d();
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.IFloatWindow
    public void f() {
        this.a.c();
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.IFloatWindow
    public void g() {
        this.a.i();
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.IFloatWindow
    public void a(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(activity2, "activity");
        this.a.a(activity2);
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.IFloatWindow
    public void i() {
        this.a.k();
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.IFloatWindow
    public int k() {
        View l = this.a.l();
        if (l != null) {
            return l.getWidth();
        }
        return 0;
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.ITrayWindow
    public int a() {
        return this.a.b();
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.ITrayWindow
    public void b(Command command) {
        kotlin.jvm.internal.l.d(command, "cmd");
        Object t = command.getT();
        if (!ZeusTransformUtils.instanceOf(t, OrientationInfo.class)) {
            t = null;
        }
        OrientationInfo orientationInfo = (OrientationInfo) ZeusTransformUtils.preCheckCast(t, OrientationInfo.class, "com.byted.broadcast.lite");
        if (orientationInfo != null) {
            TrayView trayView = this.a;
            int[] iArr = new int[2];
            trayView.e().getLocationOnScreen(iArr);
            trayView.e().getLocationInWindow(new int[2]);
            if ((!orientationInfo.getA() || ((-iArr[0]) + orientationInfo.getB() != an.a(40.0f) && iArr[0] <= 0)) && (orientationInfo.getA() || iArr[0] >= 0)) {
                return;
            }
            this.a.b(orientationInfo.getB());
        }
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.IFloatStateListenerAdapter, com.bytedance.android.livesdk.broadcast.floatwindow.game.IStateListener
    public void a(FloatWindowStateMachine.b bVar, FloatWindowStateMachine.b bVar2) {
        View l;
        kotlin.jvm.internal.l.d(bVar, "oldState");
        kotlin.jvm.internal.l.d(bVar2, "currentState");
        super.a(bVar, bVar2);
        String c = bVar2.getC();
        switch (c.hashCode()) {
            case -1611014101:
                if (c.equals("floatingState")) {
                    String c2 = bVar.getC();
                    if (c2.hashCode() == -854904569 && c2.equals("hiddenState") && (l = this.a.l()) != null) {
                        l.post((Runnable) ZeusTransformUtils.preCheckCast(new a(), Runnable.class, "com.byted.broadcast.lite"));
                        return;
                    }
                    return;
                }
                return;
            case -1325719369:
                if (c.equals("destroyState")) {
                    this.a.k();
                    return;
                }
                return;
            case -854904569:
                if (c.equals("hiddenState")) {
                    this.a.c();
                    return;
                }
                return;
            case -576980340:
                if (c.equals("snappedState")) {
                    l();
                    return;
                }
                return;
            default:
                return;
        }
    }

    /* compiled from: LiveGameTrayFloatWindow.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.k$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.bytedance.android.livesdk.floatwindow.f b;
            View e;
            TrayView trayView = LiveGameTrayFloatWindow.this.a;
            IFloatWindow iFloatWindow = (IFloatWindow) ZeusTransformUtils.preCheckCast(LiveGameTrayFloatWindow.this.b.e().get("control_view"), IFloatWindow.class, "com.byted.broadcast.lite");
            trayView.a((iFloatWindow == null || (b = iFloatWindow.b()) == null || (e = b.e()) == null) ? 0 : e.getHeight());
        }
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.IFloatStateListenerAdapter, com.bytedance.android.livesdk.broadcast.floatwindow.game.IStateListener
    public void b(FloatWindowStateMachine.b bVar, FloatWindowStateMachine.b bVar2) {
        kotlin.jvm.internal.l.d(bVar, "currentState");
        kotlin.jvm.internal.l.d(bVar2, "newState");
        super.b(bVar, bVar2);
        String c = bVar.getC();
        if (c.hashCode() == -576980340 && c.equals("snappedState")) {
            this.a.c();
        }
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.IFloatStateListenerAdapter, com.bytedance.android.livesdk.broadcast.floatwindow.game.IStateListener
    public void a(Command command) {
        kotlin.jvm.internal.l.d(command, "cmd");
        super.a(command);
        if (l.a[command.ordinal()] != 1) {
            return;
        }
        b(command);
        l();
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.IFloatStateListenerAdapter, com.bytedance.android.livesdk.broadcast.floatwindow.game.IStateListener
    public void e() {
        this.a.k();
    }

    private final void l() {
        com.bytedance.android.livesdk.floatwindow.f b;
        IFloatWindow iFloatWindow = (IFloatWindow) ZeusTransformUtils.preCheckCast(this.b.e().get("control_view"), IFloatWindow.class, "com.byted.broadcast.lite");
        int g = (iFloatWindow == null || (b = iFloatWindow.b()) == null) ? 0 : b.g();
        TrayView trayView = this.a;
        trayView.d(g - trayView.getF());
        this.a.d();
    }
}

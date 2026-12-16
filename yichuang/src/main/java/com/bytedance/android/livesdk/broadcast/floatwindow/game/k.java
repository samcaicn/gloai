package com.bytedance.android.livesdk.broadcast.floatwindow.game;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.text.TextUtils;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowManager;
import com.bytedance.android.livesdk.broadcast.floatwindow.FloatWindowEvents;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.IPublicScreenFloatWindow;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.LiveGameControlFloatWindow;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.LiveGameMsgFloatWindow;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.LiveGameTrayFloatWindow;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.receiver.PluginBroadcastReceiver;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: PublicScreenFloatWindow.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class k implements IPublicScreenFloatWindow {
    private boolean a;
    private FloatWindowStateMachine b;
    private int c;
    private final Context d;
    private final IPublicScreenFloatWindow.a e;
    private final PluginBroadcastReceiver f;

    public k(Context context, IPublicScreenFloatWindow.a aVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        IPublicScreenFloatWindow.a aVar2 = (IPublicScreenFloatWindow.a) ZeusTransformUtils.wrapperContextForParams(aVar, IPublicScreenFloatWindow.a.class, "com.byted.broadcast.lite");
        this.a = false;
        this.c = 0;
        this.f = new PluginBroadcastReceiver() { // from class: com.bytedance.android.livesdk.broadcast.floatwindow.game.k.1
            public void onReceive(Context context3, Intent intent) {
                int i;
                Context context4 = (Context) ZeusTransformUtils.wrapperContextForParams(context3, Context.class, "com.byted.broadcast.lite");
                if (TextUtils.equals(intent.getAction(), "android.intent.action.CONFIGURATION_CHANGED")) {
                    int screenWidth = UIUtils.getScreenWidth(context4);
                    int screenHeight = UIUtils.getScreenHeight(context4);
                    WindowManager windowManager = (WindowManager) ZeusTransformUtils.preCheckCast(context4.getSystemService("window"), WindowManager.class, "com.byted.broadcast.lite");
                    Point point = new Point();
                    try {
                        windowManager.getDefaultDisplay().getSize(point);
                        screenWidth = point.x;
                        screenHeight = point.y;
                        i = windowManager.getDefaultDisplay().getRotation();
                    } catch (Exception e) {
                        e.printStackTrace();
                        i = 0;
                    }
                    boolean z = screenWidth > screenHeight;
                    boolean z2 = i == 1 || i == 3;
                    if (!z || !z2 || Build.VERSION.SDK_INT < 28) {
                        k.this.d();
                    } else {
                        k.this.e();
                    }
                }
            }
        };
        this.d = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.e = aVar2;
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.IPublicScreenFloatWindow
    public void b() {
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.e.c(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        b(activity);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.CONFIGURATION_CHANGED");
        ZeusTransformUtils.registerReceiver(this.d, this.f, intentFilter, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        this.c = 0;
        a(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.e.c(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        final View decorView = ZeusTransformUtils.getWindow(activity, "com.byted.broadcast.lite").getDecorView();
        decorView.post(new Runnable() { // from class: com.bytedance.android.livesdk.broadcast.floatwindow.game.-$$Lambda$k$w-pElX9opOWfvKIFMKmsbn3yZCo
            @Override // java.lang.Runnable
            public final void run() {
                k.this.a(decorView);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        if (view.getRootWindowInsets() != null) {
            DisplayCutout displayCutout = view.getRootWindowInsets().getDisplayCutout();
            this.c = displayCutout == null ? 0 : displayCutout.getSafeInsetTop();
        }
        Rect rect = new Rect();
        view.getWindowVisibleDisplayFrame(rect);
        if (rect.top == 0) {
            this.c = 0;
        }
        a(true);
    }

    private void a(boolean z) {
        Command command = Command.CMD_ORIENTATION_CHANGED;
        command.a(new OrientationInfo(z, this.c));
        a(command);
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.IPublicScreenFloatWindow
    public void c() {
        a(Command.CMD_TRANSITION_TO_DESTROY);
        ZeusTransformUtils.unregisterReceiver(this.d, this.f, "com.byted.broadcast.lite");
        FloatWindowStateMachine floatWindowStateMachine = this.b;
        if (floatWindowStateMachine != null) {
            floatWindowStateMachine.f();
        }
    }

    private void b(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (this.a) {
            return;
        }
        this.a = true;
        FloatWindowStateMachine floatWindowStateMachine = this.b;
        if (floatWindowStateMachine != null) {
            floatWindowStateMachine.f();
        }
        FloatWindowStateMachine floatWindowStateMachine2 = new FloatWindowStateMachine(this.d);
        this.b = floatWindowStateMachine2;
        floatWindowStateMachine2.a("tray_view", new LiveGameTrayFloatWindow(this.d, activity2, floatWindowStateMachine2));
        FloatWindowStateMachine floatWindowStateMachine3 = this.b;
        floatWindowStateMachine3.a("control_view", new LiveGameControlFloatWindow(this.d, activity2, this.e, floatWindowStateMachine3));
        FloatWindowStateMachine floatWindowStateMachine4 = this.b;
        floatWindowStateMachine4.a("msg_view", new LiveGameMsgFloatWindow(this.d, activity2, this.e, floatWindowStateMachine4));
        a(Command.CMD_TRANSITION_TO_INIT);
        a(Command.CMD_TRANSITION_TO_HIDDEN);
        a(Command.CMD_TRANSITION_TO_FLOATING);
        FloatWindowEvents.a.a(2);
    }

    private void a(Command command) {
        FloatWindowStateMachine floatWindowStateMachine = this.b;
        if (floatWindowStateMachine != null) {
            floatWindowStateMachine.a(command);
        }
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.FloatWindowLifeCycleManager.a
    public void a() {
        this.b.g();
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.FloatWindowLifeCycleManager.a
    public void a(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (this.e.a(activity2)) {
            this.b.a(activity2);
        }
    }
}

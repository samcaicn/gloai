package com.ss.android.videoshop.fullscreen;

import android.app.Activity;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Message;
import android.view.Window;
import android.view.WindowManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.ss.android.ugc.dex.maindexslimming.annotation.MainDexIgnore;
import com.ss.android.videoshop.api.f;
import com.ss.android.videoshop.api.h;
import com.ss.android.videoshop.context.VideoContext;
import com.ss.android.videoshop.log.VideoLogger;
import com.ss.android.videoshop.log.tracer.LogTracer;
import com.ss.android.videoshop.log.tracer.PathID;
import com.ss.android.videoshop.log.tracer.Trace;
import com.ss.android.videoshop.settings.PlaySettings;
import com.ss.android.videoshop.utils.GlobalHandler;
import com.ss.android.videoshop.utils.VideoCommonUtils;
import com.ss.android.videoshop.utils.VideoUIUtils;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: FullScreenOperator.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a implements WeakHandler.IHandler, b {
    public static boolean a = true;
    private boolean A;
    private boolean B;
    private int C;
    private h D;
    private final int b;
    private final int c;

    /* renamed from: d, reason: collision with root package name */
    private final int f402d;

    /* renamed from: e, reason: collision with root package name */
    private c f403e;

    /* renamed from: f, reason: collision with root package name */
    private WeakHandler f404f;

    /* renamed from: g, reason: collision with root package name */
    private PlaySettings f405g;
    private boolean h;
    private boolean i;
    private int j;
    private boolean k;
    private f l;
    private Context m;
    private int n;
    private boolean o;
    private int p;
    private boolean q;
    private boolean r;
    private int s;
    private int t;
    private int u;
    private boolean v;
    private int w;
    private boolean x;
    private VideoContext y;
    private boolean z;

    public a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.b = 1;
        this.c = 2;
        this.f402d = 3;
        this.f404f = new WeakHandler(this);
        this.j = 0;
        this.n = -1;
        this.p = -1;
        this.s = -1;
        this.u = 0;
        this.w = MediaPlayer.MEDIA_PLAYER_OPTION_LOADER_TYPE;
        this.x = true;
        this.z = false;
        this.A = false;
        this.C = -1;
        this.D = new com.ss.android.videoshop.api.stub.b();
        if (((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(VideoCommonUtils.safeCastActivity(context2), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite")) == null) {
            throw new RuntimeException("FullScreenOperator context must be activity");
        }
        this.m = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.o = r();
        VideoLogger.d("FullScreenOperator", "fixedOrientation:" + this.o);
        this.f403e = new c(context2);
    }

    public void a(VideoContext videoContext) {
        this.y = videoContext;
    }

    private boolean r() {
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(VideoCommonUtils.safeCastActivity(this.m), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
        if (activity == null) {
            return true;
        }
        try {
            ActivityInfo activityInfo = activity.getPackageManager().getActivityInfo(activity.getComponentName(), 0);
            if (activityInfo == null) {
                return true;
            }
            this.p = activityInfo.screenOrientation;
            return VideoUIUtils.isFixedOrientation(activityInfo.screenOrientation);
        } catch (Exception e2) {
            e2.printStackTrace();
            return true;
        }
    }

    public void handleMsg(Message message) {
        int i = message.what;
        if (i == 1) {
            int i2 = message.arg1;
            if (!i() || i2 == q() || i2 == -1 || i2 == 9) {
                f fVar = this.l;
                if (fVar != null) {
                    fVar.handleOtherSensorRotateAnyway(this.h, i2);
                    return;
                }
                return;
            }
            if (i2 == 1 && (!this.y.G() || (this.y.G() && this.r))) {
                if (j()) {
                    f fVar2 = this.l;
                    if ((fVar2 == null || !fVar2.a(false, i2, true)) && !this.k) {
                        a(true, false);
                        return;
                    }
                    return;
                }
                return;
            }
            if (j()) {
                if (d(i2)) {
                    e(i2);
                }
                e();
                return;
            } else {
                f fVar3 = this.l;
                if ((fVar3 == null || !fVar3.a(true, i2, true)) && !this.k) {
                    this.y.a(new Runnable() { // from class: com.ss.android.videoshop.fullscreen.a.1
                        @Override // java.lang.Runnable
                        public void run() {
                            a.this.d(true);
                        }
                    });
                    return;
                }
                return;
            }
        }
        if (i == 2 && this.j == 1) {
            VideoLogger.d("FullScreenOperator", "MSG_VIDEO_ENTERING_FULLSCREEN");
            g(((Boolean) ZeusTransformUtils.preCheckCast(message.obj, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
            this.j = 2;
            this.B = true;
        }
    }

    private boolean d(int i) {
        return (i == -1 || i == (a ? VideoUIUtils.getCurrentOrientation(this.m) : q())) ? false : true;
    }

    private int c(boolean z) {
        Activity activity;
        int requestedOrientation;
        int i;
        int i2;
        if (z) {
            if (this.y.G()) {
                int a2 = this.f403e.a();
                return (a2 == -1 && ((i2 = this.p) == 8 || i2 == 0)) ? i2 : (a2 == 8 || a2 == 0) ? a2 : this.p;
            }
            if (this.k) {
                if (!VideoUIUtils.isFixedOrientationPortrait(this.p) && VideoUIUtils.isFixedOrientationLandscape(this.p)) {
                    return this.p;
                }
                return 1;
            }
            int a3 = this.f403e.a();
            if (a3 == -1 && ((i = this.p) == 8 || i == 0)) {
                return i;
            }
            if (a3 == 9 && (activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(VideoCommonUtils.safeCastActivity(this.m), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite")) != null && ((requestedOrientation = activity.getRequestedOrientation()) == 8 || requestedOrientation == 0)) {
                return requestedOrientation;
            }
            return 8 == a3 ? 8 : 0;
        }
        if (this.y.G()) {
            return this.p;
        }
        if (!VideoUIUtils.isFixedOrientationPortrait(this.p) && VideoUIUtils.isFixedOrientationLandscape(this.p)) {
            return this.p;
        }
        return 1;
    }

    public void a() {
        if (this.j != 0) {
            return;
        }
        this.y.a(new Runnable() { // from class: com.ss.android.videoshop.fullscreen.a.2
            @Override // java.lang.Runnable
            public void run() {
                a.this.d(false);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(boolean z) {
        VideoLogger.d("FullScreenOperator", "enterfullscreen videoScreenState:" + this.j);
        if (this.j != 0) {
            return;
        }
        LogTracer.INS.addTrace(this.y.i(), Trace.createTrace("FOEnterFullScreen", PathID.ENTER_FULLSCREEN, 6));
        this.j = 1;
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(VideoCommonUtils.safeCastActivity(this.m), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
        if (activity != null) {
            this.v = com.ss.android.videoshop.utils.b.a(ZeusTransformUtils.getWindow(activity, "com.byted.broadcast.lite"));
            if (Build.VERSION.SDK_INT >= 28 && ZeusTransformUtils.getWindow(activity, "com.byted.broadcast.lite") != null && s()) {
                Window window = ZeusTransformUtils.getWindow(activity, "com.byted.broadcast.lite");
                WindowManager.LayoutParams attributes = window.getAttributes();
                this.u = attributes.layoutInDisplayCutoutMode;
                attributes.layoutInDisplayCutoutMode = 1;
                window.setAttributes(attributes);
                this.A = true;
            } else {
                this.A = false;
            }
        } else {
            this.v = false;
        }
        this.t = VideoUIUtils.getCurrentUiFlags(this.m);
        this.r = z;
        this.q = false;
        int c = c(true);
        this.s = c;
        f fVar = this.l;
        if (fVar != null) {
            fVar.a(true, c, z, false);
        }
        if (d(this.s)) {
            VideoLogger.d("FullScreenOperator", "enterfullscreen needRequestOrientation targetOrientation:" + com.ss.android.videoshop.utils.c.a(this.s) + " halfScreenUiFlags:" + this.t);
            e(this.s);
            this.f404f.sendMessageDelayed(Message.obtain(this.f404f, 2, Boolean.valueOf(z)), (long) this.w);
            this.B = false;
            return;
        }
        VideoLogger.d("FullScreenOperator", "enterfullscreen do not needRequestOrientation targetOrientation:" + com.ss.android.videoshop.utils.c.a(this.s) + " halfScreenUiFlags:" + this.t);
        com.ss.android.videoshop.mediaview.c j = this.y.j();
        if (j != null && j.isUseSurfaceView() && j.isPlaying()) {
            e(z);
            return;
        }
        f(z);
        if (p()) {
            return;
        }
        this.j = 2;
    }

    private void e(boolean z) {
        this.f404f.sendMessageDelayed(Message.obtain(this.f404f, 2, Boolean.valueOf(z)), this.w);
        this.B = false;
    }

    private void f(boolean z) {
        g(z);
    }

    private boolean s() {
        return Build.MODEL.equals("IN2010") || Build.MODEL.equals("IN2020") || Build.MODEL.equals("KB2000") || Build.MODEL.equals("SM-G9910") || Build.MODEL.equals("SM-G9980") || Build.MODEL.equals("SM-G9960");
    }

    public void b() {
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(VideoCommonUtils.safeCastActivity(this.m), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
        if (Build.VERSION.SDK_INT < 28 || activity == null || ZeusTransformUtils.getWindow(activity, "com.byted.broadcast.lite") == null || !s()) {
            return;
        }
        Window window = ZeusTransformUtils.getWindow(activity, "com.byted.broadcast.lite");
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.layoutInDisplayCutoutMode = this.u;
        window.setAttributes(attributes);
    }

    private void g(boolean z) {
        LogTracer.INS.addTrace(this.y.i(), Trace.createTrace("FOEnteringFullScreen", PathID.ENTER_FULLSCREEN));
        if (this.A) {
            GlobalHandler.getMainHandler().post(new Runnable() { // from class: com.ss.android.videoshop.fullscreen.a.3
                @Override // java.lang.Runnable
                public void run() {
                    a.this.e();
                }
            });
        } else {
            e();
        }
        f fVar = this.l;
        if (fVar != null) {
            fVar.b(true, this.s, z, false);
        }
        this.y.b(true);
    }

    public void c() {
        a(false, false);
    }

    private void a(final boolean z, final boolean z2) {
        VideoLogger.d("FullScreenOperator", "exitfullscreen videoScreenState:" + this.j);
        if (this.j != 2) {
            return;
        }
        final Trace createTrace = Trace.createTrace("FOExitFullScreen", PathID.EXIT_FULLSCREEN, 6);
        LogTracer.INS.addTrace(this.y.i(), createTrace);
        this.j = 3;
        int c = c(false);
        this.s = c;
        this.r = z;
        this.q = z2;
        f fVar = this.l;
        if (fVar != null) {
            fVar.a(false, c, z, z2);
        }
        e(this.s);
        Runnable runnable = new Runnable() { // from class: com.ss.android.videoshop.fullscreen.a.4
            @Override // java.lang.Runnable
            public void run() {
                if (a.this.o()) {
                    Trace trace = createTrace;
                    if (trace != null) {
                        trace.addData("portrait", "true");
                    }
                    if (a.this.l != null) {
                        a.this.l.b(false, a.this.s, z, z2);
                    }
                    if (a.this.p()) {
                        return;
                    }
                    a.this.f();
                    a.this.j = 0;
                    a.this.b();
                    return;
                }
                Trace trace2 = createTrace;
                if (trace2 != null) {
                    trace2.addData("portrait", "false");
                }
                if (a.this.l != null) {
                    a.this.l.b(false, a.this.s, z, z2);
                }
                a.this.f();
                a.this.j = 0;
                a.this.b();
                a.this.y.b(true);
            }
        };
        com.ss.android.videoshop.mediaview.c j = this.y.j();
        if (j != null && j.isUseSurfaceView()) {
            a(runnable);
        } else {
            b(runnable);
        }
    }

    private void a(Runnable runnable) {
        this.f404f.post((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite"));
    }

    private void b(Runnable runnable) {
        ((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite")).run();
    }

    public int d() {
        if (!this.x) {
            return -1;
        }
        if (j()) {
            return h(true);
        }
        if (k()) {
            return h(false);
        }
        return -1;
    }

    private int h(boolean z) {
        int c = c(z);
        if (d(c)) {
            e(c);
        }
        return c;
    }

    private void e(int i) {
        this.i = true;
        this.f404f.postDelayed(new Runnable() { // from class: com.ss.android.videoshop.fullscreen.a.5
            @Override // java.lang.Runnable
            public void run() {
                a.this.i = false;
            }
        }, 300L);
        try {
            ((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(VideoCommonUtils.safeCastActivity(this.m), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite")).setRequestedOrientation(i);
            VideoLogger.d("FullScreenOperator", "requestOrientation orientation:" + com.ss.android.videoshop.utils.c.a(i));
            PathID pathID = PathID.ENTER_FULLSCREEN;
            if (n()) {
                pathID = PathID.EXIT_FULLSCREEN;
            }
            Trace createTrace = Trace.createTrace("FORequestOrientation", pathID, 6);
            if (createTrace != null) {
                createTrace.addData("orientation", "" + i);
                LogTracer.INS.addTrace(this.y.i(), createTrace);
            }
        } catch (Throwable unused) {
        }
    }

    public void a(Configuration configuration) {
        boolean z;
        VideoLogger.d("FullScreenOperator", "onConfigurationChanged newConfig.orientation:" + configuration.orientation);
        PathID pathID = PathID.ENTER_FULLSCREEN;
        if (n()) {
            pathID = PathID.EXIT_FULLSCREEN;
        }
        Trace createTrace = Trace.createTrace("FOOnConfigurationChanged", pathID, 6);
        if (createTrace != null) {
            createTrace.addData("orientation", " " + configuration.orientation);
            LogTracer.INS.addTrace(this.y.i(), createTrace);
        }
        if (this.n != configuration.orientation) {
            this.n = configuration.orientation;
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(VideoCommonUtils.safeCastActivity(this.m), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
            if (activity != null) {
                int requestedOrientation = activity.getRequestedOrientation();
                int i = this.n;
                if (i == 1) {
                    if (requestedOrientation == 1) {
                        this.C = requestedOrientation;
                    } else {
                        this.C = -1;
                    }
                } else if (i != 2) {
                    this.C = -1;
                } else if (requestedOrientation == 0 || requestedOrientation == 8) {
                    this.C = requestedOrientation;
                } else {
                    this.C = -1;
                }
            }
            if (this.o && this.j == 1) {
                this.f404f.removeMessages(2);
                g(this.r);
                this.j = 2;
            }
            this.B = false;
            VideoLogger.d("FullScreenOperator", "onConfigurationChanged currentOrientation:" + this.C);
        }
    }

    public void e() {
        LogTracer.INS.addTrace(this.y.i(), Trace.createTrace("EnterFullScreenHideNavigation", PathID.ENTER_FULLSCREEN));
        PlaySettings playSettings = this.f405g;
        com.ss.android.videoshop.utils.b.a((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(VideoCommonUtils.safeCastActivity(this.m), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), playSettings != null ? playSettings.getFullscreenConfig() : null);
    }

    public void f() {
        Window window;
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(VideoCommonUtils.safeCastActivity(this.m), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
        if (activity == null || (window = ZeusTransformUtils.getWindow(activity, "com.byted.broadcast.lite")) == null) {
            return;
        }
        LogTracer.INS.addTrace(this.y.i(), Trace.createTrace("FOExitFullScreenMode", PathID.EXIT_FULLSCREEN));
        if (!this.v && com.ss.android.videoshop.utils.b.a(window)) {
            window.clearFlags(MainDexIgnore.IGNORE_METHODS_INSTANCE_PARAMETERS_RUNTIME_ANNOTATION);
        }
        if (Build.VERSION.SDK_INT >= 16) {
            window.getDecorView().setSystemUiVisibility(this.t);
        }
    }

    public void g() {
        if (this.h && this.o) {
            this.f403e.b(this);
            this.f403e.a(this);
            this.f403e.b();
        }
    }

    public void h() {
        if (!this.z) {
            this.f403e.c();
        }
        this.f403e.b(this);
    }

    public void a(boolean z) {
        WeakHandler weakHandler;
        this.h = z;
        VideoLogger.d("FullScreenOperator", "setRotateEnabled enabled:" + z);
        if (!z && (weakHandler = this.f404f) != null) {
            weakHandler.removeMessages(1);
        }
        if (!z) {
            h();
        } else {
            g();
        }
    }

    public void a(int i) {
        this.w = i;
    }

    public boolean i() {
        return this.h;
    }

    public boolean j() {
        return this.j == 2;
    }

    public boolean k() {
        return this.j == 0;
    }

    public boolean l() {
        int i = this.j;
        return i == 1 || i == 3;
    }

    public boolean m() {
        return this.j == 1;
    }

    public boolean n() {
        return this.j == 3;
    }

    public void b(int i) {
        this.j = i;
    }

    public void b(boolean z) {
        this.k = z;
    }

    public boolean o() {
        return this.k;
    }

    public boolean p() {
        PlaySettings playSettings = this.f405g;
        return playSettings != null && playSettings.isPortraitAnimationEnable();
    }

    public void a(PlaySettings playSettings) {
        this.f405g = playSettings;
    }

    public void a(f fVar) {
        this.l = (f) ZeusTransformUtils.wrapperContextForParams(fVar, f.class, "com.byted.broadcast.lite");
    }

    @Override // com.ss.android.videoshop.fullscreen.b
    public void c(int i) {
        h hVar;
        VideoLogger.d("FullScreenOperator", "onScreenOrientationChanged orientation:" + com.ss.android.videoshop.utils.c.a(i));
        if (!i() || this.i || (hVar = this.D) == null) {
            return;
        }
        VideoContext videoContext = this.y;
        int q = q();
        c cVar = this.f403e;
        hVar.a(videoContext, this, i, q, cVar == null || cVar.d());
    }

    public void a(int i, long j) {
        this.f404f.removeMessages(1);
        WeakHandler weakHandler = this.f404f;
        weakHandler.sendMessageDelayed(Message.obtain(weakHandler, 1, i, 0), j);
    }

    public int q() {
        if (this.C < 0 || this.n == 2 || this.B) {
            this.C = VideoUIUtils.getCurrentOrientation(this.m);
        }
        return this.C;
    }
}

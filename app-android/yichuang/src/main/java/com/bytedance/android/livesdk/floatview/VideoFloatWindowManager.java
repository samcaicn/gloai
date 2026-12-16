package com.bytedance.android.livesdk.floatview;

import android.animation.TimeInterpolator;
import android.app.Activity;
import android.app.Application;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.PowerManager;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.lifecycle.Observer;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.chatroom.event.y;
import com.bytedance.android.livesdk.floatwindow.DummyViewStateListener;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.utils.LiveProcessUtils;
import com.bytedance.android.livesdkapi.AppLifeCycleMonitor;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.u;

/* compiled from: VideoFloatWindowManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\r\u001a\u00020\u000eH\u0002J\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010J\b\u0010\u0011\u001a\u00020\u000eH\u0016J\b\u0010\u0012\u001a\u00020\u000eH\u0002J\u0006\u0010\u0013\u001a\u00020\bJ\u0006\u0010\u0014\u001a\u00020\bJ\b\u0010\u0015\u001a\u00020\u000eH\u0016J\b\u0010\u0016\u001a\u00020\u000eH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/livesdk/floatview/VideoFloatWindowManager;", "Lcom/bytedance/android/livesdk/floatview/IFloatWindowManager;", "()V", "TAG_VIDEO_FLOAT_VIEW", "", "height", "", "isInit", "", "mInterceptFloatPlay", "mRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "width", "createVideoWindow", "", "getVideoWindow", "Lcom/bytedance/android/livesdk/floatwindow/LiveFloatWindow;", "hideFloatWindow", "initVideoFloatWindow", "isScreenInteractive", "isScreenLocked", "reset", "showFloatWindow", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.floatview.l, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class VideoFloatWindowManager {
    public static final a a = new a(null);
    private static final VideoFloatWindowLifecycle f;
    private static final kotlin.g g;
    private static final float h;
    private static final float i;
    private final String b;
    private Room c;
    private boolean d;
    private boolean e;

    /* compiled from: VideoFloatWindowManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\u0006\u0010\u0016\u001a\u00020\u0015J\b\u0010\u0017\u001a\u00020\u0018H\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R!\u0010\u000b\u001a\u00020\f8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\r\u0010\u0002\u001a\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0012\u001a\u00020\u00138\u0002X\u0083\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/livesdk/floatview/VideoFloatWindowManager$Companion;", "", "()V", "MARGIN_BOTTOM_PORTRAIT", "", "getMARGIN_BOTTOM_PORTRAIT", "()F", "MARGIN_RIGHT", "getMARGIN_RIGHT", "TAG", "", "instance", "Lcom/bytedance/android/livesdk/floatview/VideoFloatWindowManager;", "instance$annotations", "getInstance", "()Lcom/bytedance/android/livesdk/floatview/VideoFloatWindowManager;", "instance$delegate", "Lkotlin/Lazy;", "lifecycleListener", "Lcom/bytedance/android/livesdk/floatview/VideoFloatWindowLifecycle;", "isAnchor", "", "isAppBackground", "registerLiveLifeCycleListener", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.floatview.l$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        public final VideoFloatWindowManager a() {
            kotlin.g gVar = VideoFloatWindowManager.g;
            a aVar = VideoFloatWindowManager.a;
            return (VideoFloatWindowManager) ZeusTransformUtils.preCheckCast(gVar.a(), VideoFloatWindowManager.class, "com.byted.broadcast.lite");
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: VideoFloatWindowManager.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "isAppEnterBackground", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.floatview.l$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class C0110a<T> implements Observer<Boolean> {
            public static final C0110a a = new C0110a();

            C0110a() {
            }

            public /* synthetic */ void onChanged(Object obj) {
                a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
            }

            public final void a(Boolean bool) {
                if (bool != null) {
                    VideoFloatWindowManager.f.appEnterBackground(bool.booleanValue(), false);
                }
            }
        }

        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void e() {
            VideoFloatWindowManager.f.appEnterBackground(AppLifeCycleMonitor.INSTANCE.isAppBackground(), true);
            AppLifeCycleMonitor.INSTANCE.addLifecycleCallback((Application.ActivityLifecycleCallbacks) ZeusTransformUtils.preCheckCast(VideoFloatWindowManager.f, Application.ActivityLifecycleCallbacks.class, "com.byted.broadcast.lite"));
            AppLifeCycleMonitor.INSTANCE.getAppEnterBackgroundOb().observeForever((Observer) ZeusTransformUtils.preCheckCast(C0110a.a, Observer.class, "com.byted.broadcast.lite"));
        }

        public final boolean b() {
            return VideoFloatWindowManager.f.getB();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean f() {
            Object obj;
            IService a = com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class);
            kotlin.jvm.internal.l.b(a, "ServiceManager.getServic…IRoomService::class.java)");
            Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
            if (currentRoom == null || (obj = currentRoom.getOwnerUserId()) == null) {
                obj = 0L;
            }
            return kotlin.jvm.internal.l.a(obj, ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b());
        }

        public final float c() {
            return VideoFloatWindowManager.h;
        }

        public final float d() {
            return VideoFloatWindowManager.i;
        }
    }

    private VideoFloatWindowManager() {
        this.b = "video_float_view";
    }

    public /* synthetic */ VideoFloatWindowManager(kotlin.jvm.internal.g gVar) {
        this();
    }

    /* compiled from: VideoFloatWindowManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\u0003H\u0016J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\u000f"}, d2 = {"com/bytedance/android/livesdk/floatview/VideoFloatWindowManager$Companion$lifecycleListener$1", "Lcom/bytedance/android/live/broadcast/api/ILiveLifecycleListener;", "onBackToDesktop", "", "context", "Landroid/content/Context;", "onCreate", "activity", "Landroid/app/Activity;", "onDesktopToBack", "onDestory", "onPause", "onResume", "onStart", "onStop", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.floatview.l$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements com.bytedance.android.live.broadcast.api.c {
        public void a(Activity activity) {
            kotlin.jvm.internal.l.d((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), "activity");
        }

        public void b(Activity activity) {
            kotlin.jvm.internal.l.d((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), "activity");
        }

        public void c(Activity activity) {
            kotlin.jvm.internal.l.d((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), "activity");
        }

        public void d(Activity activity) {
            kotlin.jvm.internal.l.d((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), "activity");
        }

        public void e(Activity activity) {
            kotlin.jvm.internal.l.d((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), "activity");
        }

        c() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:40:0x010c, code lost:
        
            if (kotlin.jvm.internal.l.a(r5.getLocalClassName(), r0) != false) goto L44;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void a(android.content.Context r11) {
            /*
                Method dump skipped, instructions count: 450
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.floatview.VideoFloatWindowManager.c.a(android.content.Context):void");
        }

        public void f(Activity activity) {
            kotlin.jvm.internal.l.d((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), "activity");
            VideoFloatWindowManager.a.a().b();
        }
    }

    static {
        Application application = (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(application, "GlobalContext.getApplication()");
        f = new VideoFloatWindowLifecycle((Context) ZeusTransformUtils.preCheckCast(application, Context.class, "com.byted.broadcast.lite"), (com.bytedance.android.live.broadcast.api.c) ZeusTransformUtils.preCheckCast(new c(), com.bytedance.android.live.broadcast.api.c.class, "com.byted.broadcast.lite"));
        g = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(b.a, Function0.class, "com.byted.broadcast.lite"));
        h = h;
        i = i;
    }

    /* compiled from: VideoFloatWindowManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/floatview/VideoFloatWindowManager;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.floatview.l$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b extends kotlin.jvm.internal.m implements Function0<VideoFloatWindowManager> {
        public static final b a = new b();

        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final VideoFloatWindowManager invoke() {
            VideoFloatWindowManager.a.e();
            return new VideoFloatWindowManager(null);
        }
    }

    public void a() {
        com.bytedance.android.livesdk.floatwindow.f e2;
        if (a.b() && VideoFloatWindowHelper.a.a((Context) ZeusTransformUtils.preCheckCast((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            j();
            if (this.c != null) {
                com.bytedance.android.livesdk.floatwindow.f e3 = e();
                if ((e3 == null || !e3.d()) && (e2 = e()) != null) {
                    e2.a();
                    e2.b();
                    com.bytedance.android.livesdk.floatwindow.e h2 = e2.h();
                    kotlin.jvm.internal.l.b(h2, "it.floatView");
                    View l = h2.l();
                    if (ZeusTransformUtils.instanceOf(l, IVideoFloatView.class)) {
                        ((IVideoFloatView) ZeusTransformUtils.preCheckCast(l, IVideoFloatView.class, "com.byted.broadcast.lite")).a(this.c);
                    }
                }
            }
        }
    }

    public void b() {
        if (LiveProcessUtils.isMainProcess((Context) ZeusTransformUtils.preCheckCast((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            VideoFloatWindowService.INSTANCE.stopService();
        } else {
            Boolean inLiveProcess = LiveProcessUtils.inLiveProcess((Context) ZeusTransformUtils.preCheckCast((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            kotlin.jvm.internal.l.b(inLiveProcess, "LiveProcessUtils.inLiveP…Context.getApplication())");
            if (inLiveProcess.booleanValue()) {
                VideoFloatWindowLiveProcessService.INSTANCE.stopService();
            }
        }
        com.bytedance.android.livesdk.floatwindow.f e2 = e();
        if (e2 != null) {
            com.bytedance.android.livesdk.floatwindow.e h2 = e2.h();
            View l = h2 != null ? h2.l() : null;
            if (!ZeusTransformUtils.instanceOf(l, IVideoFloatView.class)) {
                l = null;
            }
            IVideoFloatView iVideoFloatView = (IVideoFloatView) ZeusTransformUtils.preCheckCast(l, IVideoFloatView.class, "com.byted.broadcast.lite");
            if (iVideoFloatView != null) {
                iVideoFloatView.a();
            }
            if (e2.d()) {
                e2.b();
            }
            com.bytedance.android.livesdk.ak.a.a().a(new y(33));
            com.bytedance.android.livesdk.floatwindow.e h3 = e2.h();
            View l2 = h3 != null ? h3.l() : null;
            IVideoFloatView iVideoFloatView2 = (IVideoFloatView) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(l2, IVideoFloatView.class) ? l2 : null, IVideoFloatView.class, "com.byted.broadcast.lite");
            if (iVideoFloatView2 != null) {
                iVideoFloatView2.b();
            }
        }
    }

    public final boolean c() {
        try {
            Object systemService = ((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite")).getSystemService("keyguard");
            if (systemService == null) {
                throw new u("null cannot be cast to non-null type android.app.KeyguardManager");
            }
            KeyguardManager keyguardManager = (KeyguardManager) ZeusTransformUtils.preCheckCast(systemService, KeyguardManager.class, "com.byted.broadcast.lite");
            return keyguardManager != null && keyguardManager.inKeyguardRestrictedInputMode();
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public final boolean d() {
        try {
            Object systemService = ((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite")).getSystemService("power");
            if (systemService == null) {
                throw new u("null cannot be cast to non-null type android.os.PowerManager");
            }
            PowerManager powerManager = (PowerManager) ZeusTransformUtils.preCheckCast(systemService, PowerManager.class, "com.byted.broadcast.lite");
            return (Build.VERSION.SDK_INT >= 20 && powerManager.isInteractive()) || powerManager.isScreenOn();
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    private final void j() {
        com.bytedance.android.livesdk.floatwindow.f e2;
        if (this.d) {
            return;
        }
        this.d = true;
        com.bytedance.android.livesdk.floatwindow.f e3 = e();
        if (e3 != null && e3.d() && (e2 = e()) != null) {
            e2.c();
        }
        k();
    }

    private final void k() {
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(AppLifeCycleMonitor.INSTANCE.getTopActivity(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
        if (activity != null) {
            VideoFloatWindowView videoFloatWindowView = new VideoFloatWindowView((Context) ZeusTransformUtils.preCheckCast(activity, Context.class, "com.byted.broadcast.lite"), 0);
            videoFloatWindowView.setFloatViewListener((IFloatViewListener) ZeusTransformUtils.preCheckCast(new d(), IFloatViewListener.class, "com.byted.broadcast.lite"));
            com.bytedance.android.livesdk.floatwindow.g.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).a((View) ZeusTransformUtils.preCheckCast(videoFloatWindowView, View.class, "com.byted.broadcast.lite")).a(0).b(0).a(this.b).c(2).a((int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), h), (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), h)).a(300L, (TimeInterpolator) ZeusTransformUtils.preCheckCast(new AccelerateDecelerateInterpolator(), TimeInterpolator.class, "com.byted.broadcast.lite")).b(true).a(true).a((com.bytedance.android.livesdk.floatwindow.d) ZeusTransformUtils.preCheckCast(new e(), com.bytedance.android.livesdk.floatwindow.d.class, "com.byted.broadcast.lite")).a(activity);
        }
    }

    /* compiled from: VideoFloatWindowManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\t\u001a\u00020\u0003H\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016J\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016¨\u0006\u000f"}, d2 = {"com/bytedance/android/livesdk/floatview/VideoFloatWindowManager$createVideoWindow$1", "Lcom/bytedance/android/livesdk/floatview/IFloatViewListener;", "onAutoClose", "", "onClick", "onClose", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onReturnClick", "onShow", "onVideoChange", "width", "", "height", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.floatview.l$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements IFloatViewListener {
        @Override // com.bytedance.android.livesdk.floatview.IFloatViewListener
        public void a() {
        }

        @Override // com.bytedance.android.livesdk.floatview.IFloatViewListener
        public void b() {
        }

        d() {
        }

        @Override // com.bytedance.android.livesdk.floatview.IFloatViewListener
        public void c() {
            VideoFloatWindowManager.this.b();
        }

        @Override // com.bytedance.android.livesdk.floatview.IFloatViewListener
        public void d() {
            VideoFloatWindowManager.this.b();
        }

        @Override // com.bytedance.android.livesdk.floatview.IFloatViewListener
        public void a(Configuration configuration) {
            com.bytedance.android.livesdk.floatwindow.f e = VideoFloatWindowManager.this.e();
            if (e != null) {
                e.a(configuration);
            }
        }

        @Override // com.bytedance.android.livesdk.floatview.IFloatViewListener
        public void e() {
            VideoFloatUtil videoFloatUtil = VideoFloatUtil.a;
            Application application = (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(application, "GlobalContext.getApplication()");
            Context context = (Context) ZeusTransformUtils.preCheckCast(application, Context.class, "com.byted.broadcast.lite");
            Application application2 = (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(application2, "GlobalContext.getApplication()");
            String packageName = application2.getPackageName();
            kotlin.jvm.internal.l.b(packageName, "GlobalContext.getApplication().packageName");
            videoFloatUtil.c(context, packageName);
        }

        @Override // com.bytedance.android.livesdk.floatview.IFloatViewListener
        public void a(int i, int i2) {
            boolean z;
            com.bytedance.android.livesdk.floatwindow.f e = VideoFloatWindowManager.this.e();
            if (e != null) {
                e.h().c(i, i2);
                if (!e.d()) {
                    int screenWidth = UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
                    int screenHeight = UIUtils.getScreenHeight((Context) ZeusTransformUtils.preCheckCast((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
                    e.h().a((Math.min(screenWidth, screenHeight) - i) - ((int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), VideoFloatWindowManager.a.c())), (Math.max(screenWidth, screenHeight) - i2) - ((int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), VideoFloatWindowManager.a.d())));
                } else {
                    com.bytedance.android.livesdk.floatwindow.e h = e.h();
                    kotlin.jvm.internal.l.b(h, "it.floatView");
                    int f = h.f();
                    com.bytedance.android.livesdk.floatwindow.e h2 = e.h();
                    kotlin.jvm.internal.l.b(h2, "it.floatView");
                    int g = h2.g();
                    int dip2Px = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), VideoFloatWindowManager.a.c());
                    int screenWidth2 = UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
                    int screenHeight2 = UIUtils.getScreenHeight((Context) ZeusTransformUtils.preCheckCast((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
                    boolean z2 = true;
                    if (f < dip2Px) {
                        f = dip2Px;
                        z = true;
                    } else {
                        z = false;
                    }
                    if (f > (screenWidth2 - i) - dip2Px) {
                        f = (screenWidth2 - dip2Px) - i;
                        z = true;
                    }
                    if (g < 0) {
                        g = 0;
                        z = true;
                    }
                    int i3 = screenHeight2 - i2;
                    if (g > i3) {
                        g = i3;
                    } else {
                        z2 = z;
                    }
                    if (z2) {
                        e.h().a(f, g);
                    }
                }
                e.a();
            }
        }
    }

    /* compiled from: VideoFloatWindowManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\u0003H\u0016¨\u0006\r"}, d2 = {"com/bytedance/android/livesdk/floatview/VideoFloatWindowManager$createVideoWindow$2", "Lcom/bytedance/android/livesdk/floatwindow/DummyViewStateListener;", "onBackToDestop", "", "onClick", "onHide", "onMoveEnd", "onMoveStart", "onPosUpdate", "x", "", "y", "onShow", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.floatview.l$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e extends DummyViewStateListener {
        @Override // com.bytedance.android.livesdk.floatwindow.DummyViewStateListener, com.bytedance.android.livesdk.floatwindow.d
        public void a() {
        }

        @Override // com.bytedance.android.livesdk.floatwindow.DummyViewStateListener, com.bytedance.android.livesdk.floatwindow.d
        public void a(int i, int i2) {
        }

        @Override // com.bytedance.android.livesdk.floatwindow.DummyViewStateListener, com.bytedance.android.livesdk.floatwindow.d
        public void d() {
        }

        @Override // com.bytedance.android.livesdk.floatwindow.DummyViewStateListener, com.bytedance.android.livesdk.floatwindow.d
        public void e() {
        }

        e() {
        }

        @Override // com.bytedance.android.livesdk.floatwindow.DummyViewStateListener, com.bytedance.android.livesdk.floatwindow.d
        public void b() {
            VideoFloatWindowLogger.a.a().g();
        }

        @Override // com.bytedance.android.livesdk.floatwindow.DummyViewStateListener, com.bytedance.android.livesdk.floatwindow.d
        public void c() {
            String str;
            VideoFloatWindowLogger.a(VideoFloatWindowLogger.a.a(), "out", "", null, null, 12, null);
            VideoFloatWindowManager.this.b();
            VideoFloatUtil videoFloatUtil = VideoFloatUtil.a;
            Application application = (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(application, "GlobalContext.getApplication()");
            Context context = (Context) ZeusTransformUtils.preCheckCast(application, Context.class, "com.byted.broadcast.lite");
            Application application2 = (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite");
            if (application2 == null || (str = application2.getPackageName()) == null) {
                str = "";
            }
            videoFloatUtil.c(context, str);
        }
    }

    public final com.bytedance.android.livesdk.floatwindow.f e() {
        return (com.bytedance.android.livesdk.floatwindow.f) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.floatwindow.g.b(this.b), com.bytedance.android.livesdk.floatwindow.f.class, "com.byted.broadcast.lite");
    }
}

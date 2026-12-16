package com.ss.android.videoshop.context;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Message;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.ss.android.socialbase.downloader.constants.DBDefinition;
import com.ss.android.videoshop.api.IVideoContext;
import com.ss.android.videoshop.api.IVideoEngineFactory;
import com.ss.android.videoshop.api.IVideoPlayListener;
import com.ss.android.videoshop.api.VideoShop;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.api.f;
import com.ss.android.videoshop.api.g;
import com.ss.android.videoshop.b.k;
import com.ss.android.videoshop.b.m;
import com.ss.android.videoshop.b.s;
import com.ss.android.videoshop.command.IVideoLayerCommand;
import com.ss.android.videoshop.controller.IVideoController;
import com.ss.android.videoshop.d.a.b;
import com.ss.android.videoshop.d.a.c;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.android.videoshop.log.VideoLogger;
import com.ss.android.videoshop.log.tracer.LogTracer;
import com.ss.android.videoshop.log.tracer.PathID;
import com.ss.android.videoshop.log.tracer.Trace;
import com.ss.android.videoshop.mediaview.TextureVideoView;
import com.ss.android.videoshop.mediaview.VideoFrameCallback;
import com.ss.android.videoshop.settings.PlaySettings;
import com.ss.android.videoshop.utils.VideoCommonUtils;
import com.ss.android.videoshop.utils.VideoUIUtils;
import com.ss.android.videoshop.widget.VideoViewAnimator;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttm.player.PlaybackParams;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineInfos;
import com.ss.ttvideoengine.utils.Error;
import com.volcengine.zeus.receiver.PluginBroadcastReceiver;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class VideoContext extends IVideoPlayListener.Stub implements KeyEvent.Callback, LifecycleObserver, WeakHandler.IHandler, IVideoContext, f {
    public static int a = 400;
    public static int b = 50;
    public static final Map<Resolution, String> c = new ConcurrentHashMap();
    private boolean A;
    private TreeSet<Integer> B;
    private c C;
    private com.ss.android.videoshop.c.a D;
    private boolean E;
    private com.ss.android.videoshop.c.b F;
    private boolean G;
    private Set<Integer> H;
    private final KeyEvent.DispatcherState I;

    /* renamed from: d, reason: collision with root package name */
    private com.ss.android.videoshop.fullscreen.a f330d;

    /* renamed from: e, reason: collision with root package name */
    private Context f331e;

    /* renamed from: f, reason: collision with root package name */
    private com.ss.android.videoshop.mediaview.c f332f;

    /* renamed from: g, reason: collision with root package name */
    private com.ss.android.videoshop.mediaview.d f333g;
    private FrameLayout h;
    private ViewGroup i;
    private HelperView j;
    private List<com.ss.android.videoshop.mediaview.c> k;
    private Map<Lifecycle, b> l;
    private List<IVideoPlayListener> m;
    private com.ss.android.videoshop.d.a.b n;
    private com.ss.android.videoshop.d.a.c o;
    private WeakHandler p;
    private int q;
    private int r;
    private int s;
    private int t;
    private ValueAnimator u;
    private int[] v;
    private PlaySettings w;
    private long x;
    private d y;
    private Window.Callback z;

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.b
    public void onFullScreen(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, boolean z, int i, boolean z2, boolean z3) {
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.b
    public boolean onInterceptFullScreen(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, boolean z, int i, boolean z2) {
        return false;
    }

    @Override // android.view.KeyEvent.Callback
    public boolean onKeyMultiple(int i, int i2, KeyEvent keyEvent) {
        return false;
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.b
    public void onPreFullScreen(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, IVideoContext iVideoContext, boolean z, int i, boolean z2, boolean z3) {
    }

    private VideoContext(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.p = new WeakHandler(this);
        this.v = new int[2];
        this.A = false;
        this.C = new c();
        this.E = false;
        this.F = null;
        this.G = false;
        this.H = new TreeSet();
        this.I = new KeyEvent.DispatcherState();
        this.f331e = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        com.ss.android.videoshop.fullscreen.a aVar = new com.ss.android.videoshop.fullscreen.a(context2);
        this.f330d = aVar;
        aVar.a(a);
        this.f330d.a((f) this);
        this.f330d.a(this);
        this.l = new ConcurrentHashMap();
        this.m = new CopyOnWriteArrayList();
        K();
        try {
            ((LifecycleOwner) ZeusTransformUtils.preCheckCast(context2, LifecycleOwner.class, "com.byted.broadcast.lite")).getLifecycle().addObserver(this);
        } catch (Exception unused) {
        }
        this.B = new TreeSet<>();
        this.k = new ArrayList();
        this.C.a(this);
        if (Build.VERSION.SDK_INT >= 21) {
            this.F = com.ss.android.videoshop.c.b.a();
            this.D = new com.ss.android.videoshop.c.a(context2, this);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoContext
    public Context getContext() {
        return this.f331e;
    }

    public IVideoController a(PlayEntity playEntity) {
        return this.C.a(playEntity);
    }

    public TextureVideoView b(PlayEntity playEntity) {
        return this.C.b(playEntity);
    }

    public void a() {
        this.C.a();
    }

    public void a(IVideoPlayListener iVideoPlayListener) {
        IVideoPlayListener iVideoPlayListener2 = (IVideoPlayListener) ZeusTransformUtils.wrapperContextForParams(iVideoPlayListener, IVideoPlayListener.class, "com.byted.broadcast.lite");
        if (iVideoPlayListener2 == null || this.m.contains(iVideoPlayListener2)) {
            return;
        }
        this.m.add(iVideoPlayListener2);
    }

    public void b(IVideoPlayListener iVideoPlayListener) {
        IVideoPlayListener iVideoPlayListener2 = (IVideoPlayListener) ZeusTransformUtils.wrapperContextForParams(iVideoPlayListener, IVideoPlayListener.class, "com.byted.broadcast.lite");
        if (iVideoPlayListener2 != null) {
            this.m.remove(iVideoPlayListener2);
        }
    }

    private void I() {
        ViewGroup viewGroup;
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(VideoCommonUtils.safeCastActivity(this.f331e), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
        if (activity == null || (viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(activity.findViewById(R.id.content), ViewGroup.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        View a2 = a(viewGroup);
        if (a2 == null) {
            HelperView helperView = this.j;
            if (helperView == null) {
                HelperView helperView2 = new HelperView(this.f331e);
                this.j = helperView2;
                helperView2.setVideoContext(this);
                this.j.setId(ZeusTransformUtils.mapRes(com.byted.broadcast.lite.R.id.videoshop_helper_view, "id", "videoshop_helper_view"));
            } else {
                VideoUIUtils.ensureDetachFromParent(helperView);
            }
            viewGroup.addView(this.j, new ViewGroup.LayoutParams(1, 1));
            return;
        }
        if (ZeusTransformUtils.instanceOf(a2, HelperView.class)) {
            this.j = (HelperView) ZeusTransformUtils.preCheckCast(a2, HelperView.class, "com.byted.broadcast.lite");
            return;
        }
        VideoLogger.e("VideoContext", "find helpview is illegal type: " + a2.getClass().getSimpleName());
        VideoUIUtils.ensureDetachFromParent(this.j);
        VideoUIUtils.ensureDetachFromParent(a2);
        HelperView helperView3 = new HelperView(this.f331e);
        this.j = helperView3;
        helperView3.setVideoContext(this);
        this.j.setId(ZeusTransformUtils.mapRes(com.byted.broadcast.lite.R.id.videoshop_helper_view, "id", "videoshop_helper_view"));
        viewGroup.addView(this.j, new ViewGroup.LayoutParams(1, 1));
    }

    private View a(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return null;
        }
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt != null && ZeusTransformUtils.mapRes(com.byted.broadcast.lite.R.id.videoshop_helper_view, "id", "videoshop_helper_view") == childAt.getId() && ZeusTransformUtils.instanceOf(childAt, HelperView.class)) {
                return childAt;
            }
        }
        return null;
    }

    private ViewGroup b(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        FrameLayout frameLayout = this.h;
        if (frameLayout != null) {
            return frameLayout;
        }
        if (this.i == null) {
            Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(VideoCommonUtils.safeCastActivity(context2), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
            if (activity == null) {
                return null;
            }
            this.i = (ViewGroup) ZeusTransformUtils.preCheckCast(activity.findViewById(R.id.content), ViewGroup.class, "com.byted.broadcast.lite");
        }
        ViewGroup viewGroup = this.i;
        View findViewById = viewGroup != null ? viewGroup.findViewById(ZeusTransformUtils.mapRes(com.byted.broadcast.lite.R.id.videoshop_fullscreen_view, "id", "videoshop_fullscreen_view")) : null;
        if (ZeusTransformUtils.instanceOf(findViewById, FrameLayout.class)) {
            FrameLayout frameLayout2 = (FrameLayout) ZeusTransformUtils.preCheckCast(findViewById, FrameLayout.class, "com.byted.broadcast.lite");
            this.h = frameLayout2;
            return frameLayout2;
        }
        FrameLayout frameLayout3 = new FrameLayout(context2);
        this.h = frameLayout3;
        frameLayout3.setId(ZeusTransformUtils.mapRes(com.byted.broadcast.lite.R.id.videoshop_fullscreen_view, "id", "videoshop_fullscreen_view"));
        return this.h;
    }

    private void J() {
        if (this.i != null) {
            View childAt = this.i.getChildAt(r0.getChildCount() - 1);
            FrameLayout frameLayout = this.h;
            if (childAt == frameLayout || frameLayout == null) {
                return;
            }
            UIUtils.detachFromParent(frameLayout);
            this.i.addView(this.h, new ViewGroup.LayoutParams(-1, -1));
        }
    }

    public boolean b() {
        PlayEntity i = i();
        return i != null && i.isMusic();
    }

    public void c() {
        if (b()) {
            return;
        }
        this.f330d.a();
    }

    public void d() {
        if (b()) {
            return;
        }
        this.f330d.c();
    }

    @Override // com.ss.android.videoshop.api.IVideoContext
    public boolean isFullScreen() {
        return this.f330d.j();
    }

    @Override // com.ss.android.videoshop.api.IVideoContext
    public boolean isHalfScreen() {
        return this.f330d.k();
    }

    @Override // com.ss.android.videoshop.api.IVideoContext
    public boolean isFullScreening() {
        return this.f330d.l();
    }

    @Override // com.ss.android.videoshop.api.IVideoContext
    public boolean isEnteringFullScreen() {
        return this.f330d.m();
    }

    @Override // com.ss.android.videoshop.api.IVideoContext
    public boolean isExitingFullScreen() {
        return this.f330d.n();
    }

    public int e() {
        return this.f330d.d();
    }

    public void f() {
        this.f330d.g();
    }

    public void g() {
        this.f330d.h();
    }

    public void a(boolean z) {
        this.f330d.a(z);
    }

    public void a(PlaybackParams playbackParams) {
        com.ss.android.videoshop.mediaview.c cVar = this.f332f;
        if (cVar != null) {
            cVar.setPlayBackParams(playbackParams);
        }
    }

    public PlaybackParams h() {
        com.ss.android.videoshop.mediaview.c cVar = this.f332f;
        if (cVar != null) {
            return cVar.getPlayBackParams();
        }
        return null;
    }

    public void a(com.ss.android.videoshop.mediaview.c cVar) {
        if (cVar != null) {
            this.k.remove(cVar);
        }
    }

    public void b(com.ss.android.videoshop.mediaview.c cVar) {
        k();
        this.f332f = cVar;
        this.k.remove(cVar);
        if (cVar != null) {
            StringBuilder sb = new StringBuilder();
            sb.append("setLayerHostMediaLayout parent hash:");
            sb.append(cVar.getParent() != null ? cVar.getParent().hashCode() : -1);
            sb.append(" entity vid:");
            sb.append(cVar.getPlayEntity() != null ? cVar.getPlayEntity().getVideoId() : null);
            VideoLogger.v("VideoContext", sb.toString());
        }
        if (this.f333g != null || cVar == null) {
            return;
        }
        this.f333g = cVar.getParentView();
        VideoLogger.d("VideoContext", "setLayerHostMediaLayout set simpleMediaView:" + this.f333g);
    }

    public void a(com.ss.android.videoshop.mediaview.d dVar) {
        this.f333g = dVar;
        StringBuilder sb = new StringBuilder();
        sb.append("setSimpleMediaView hash:");
        sb.append(dVar != null ? Integer.valueOf(dVar.hashCode()) : null);
        VideoLogger.v("VideoContext", sb.toString());
    }

    public void b(com.ss.android.videoshop.mediaview.d dVar) {
        com.ss.android.videoshop.mediaview.c cVar;
        if (dVar != null && this.f333g != dVar && (cVar = this.f332f) != null) {
            ViewParent parent = cVar.getParent();
            if (ZeusTransformUtils.instanceOf(parent, com.ss.android.videoshop.mediaview.d.class)) {
                ((com.ss.android.videoshop.mediaview.d) ZeusTransformUtils.preCheckCast(parent, com.ss.android.videoshop.mediaview.d.class, "com.byted.broadcast.lite")).e();
                dVar.a(this.f332f);
                VideoLogger.v("VideoContext", "updateSimpleMediaView change simplemediaview");
                if (!q()) {
                    UIUtils.setViewVisibility(dVar, 0);
                }
            }
        }
        this.f333g = dVar;
        StringBuilder sb = new StringBuilder();
        sb.append("updateSimpleMediaView hash:");
        sb.append(dVar != null ? Integer.valueOf(dVar.hashCode()) : null);
        VideoLogger.v("VideoContext", sb.toString());
    }

    public void c(com.ss.android.videoshop.mediaview.d dVar) {
        if (dVar == null || dVar.getObservedLifecycle() != H()) {
            return;
        }
        com.ss.android.videoshop.mediaview.d dVar2 = this.f333g;
        if (dVar2 == null || dVar2.g()) {
            if (c(dVar.getPlayEntity())) {
                b(dVar);
                this.p.removeCallbacksAndMessages((Object) null);
                this.p.sendMessage(this.p.obtainMessage(101, dVar));
                VideoLogger.v("VideoContext", "send MSG_DISPATCH_ATTACH simpleMediaView:" + dVar.hashCode());
                return;
            }
            if (isHalfScreen() && a((View) dVar)) {
                VideoLogger.v("VideoContext", "send 0 MSG_DISPATCH_DETACH simpleMediaView:" + dVar.hashCode());
                this.p.sendMessage(this.p.obtainMessage(100, dVar));
            }
        }
    }

    public void d(com.ss.android.videoshop.mediaview.d dVar) {
        if (dVar == null || !dVar.g()) {
            return;
        }
        if (isHalfScreen() || isExitingFullScreen()) {
            if ((a((View) dVar) && c(dVar.getPlayEntity())) || !dVar.l()) {
                VideoLogger.v("VideoContext", "send 200 MSG_DISPATCH_DETACH simpleMediaView:" + dVar.hashCode());
                this.p.sendMessage(this.p.obtainMessage(100, dVar));
                return;
            }
            this.p.sendMessage(this.p.obtainMessage(102, dVar));
        }
    }

    public void handleMsg(Message message) {
        if (message.what == 100) {
            com.ss.android.videoshop.mediaview.d dVar = (com.ss.android.videoshop.mediaview.d) ZeusTransformUtils.preCheckCast(message.obj, com.ss.android.videoshop.mediaview.d.class, "com.byted.broadcast.lite");
            VideoLogger.v("VideoContext", "MSG_DISPATCH_DETACH simpleMediaView:" + dVar.hashCode());
            com.ss.android.videoshop.api.a attachListener = dVar.getAttachListener();
            if (attachListener != null) {
                attachListener.b(dVar);
                return;
            }
            return;
        }
        if (message.what == 101) {
            com.ss.android.videoshop.mediaview.d dVar2 = (com.ss.android.videoshop.mediaview.d) ZeusTransformUtils.preCheckCast(message.obj, com.ss.android.videoshop.mediaview.d.class, "com.byted.broadcast.lite");
            VideoLogger.v("VideoContext", "MSG_DISPATCH_ATTACH simpleMediaView:" + dVar2.hashCode());
            com.ss.android.videoshop.api.a attachListener2 = dVar2.getAttachListener();
            if (attachListener2 != null) {
                attachListener2.a(dVar2);
                return;
            }
            return;
        }
        if (message.what == 102) {
            this.C.c(((com.ss.android.videoshop.mediaview.d) ZeusTransformUtils.preCheckCast(message.obj, com.ss.android.videoshop.mediaview.d.class, "com.byted.broadcast.lite")).getPlayEntity());
        }
    }

    public boolean a(View view) {
        return view != null && this.f333g == view;
    }

    public boolean c(PlayEntity playEntity) {
        com.ss.android.videoshop.mediaview.c cVar = this.f332f;
        return (cVar == null || playEntity == null || !playEntity.equals(cVar.getPlayEntity())) ? false : true;
    }

    public PlayEntity i() {
        com.ss.android.videoshop.mediaview.c cVar = this.f332f;
        if (cVar != null) {
            return cVar.getPlayEntity();
        }
        return null;
    }

    public com.ss.android.videoshop.mediaview.c j() {
        return this.f332f;
    }

    public void a(Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        com.ss.android.videoshop.mediaview.c cVar = this.f332f;
        if (cVar != null) {
            cVar.a(runnable2);
        } else {
            runnable2.run();
        }
    }

    public void b(boolean z) {
        com.ss.android.videoshop.mediaview.c cVar = this.f332f;
        if (cVar == null || !cVar.isUseSurfaceView()) {
            return;
        }
        VideoLogger.d("VideoContext", "dismiss surface capture view. post = " + z);
        if (z) {
            this.f332f.postDelayed(new Runnable() { // from class: com.ss.android.videoshop.context.VideoContext.1
                @Override // java.lang.Runnable
                public void run() {
                    if (VideoContext.this.f332f != null) {
                        VideoContext.this.f332f.dismissCaptureFrameView();
                    }
                }
            }, b);
        } else {
            this.f332f.dismissCaptureFrameView();
        }
    }

    public void k() {
        com.ss.android.videoshop.mediaview.c cVar = this.f332f;
        if (cVar == null || !cVar.isUseSurfaceView()) {
            return;
        }
        this.f332f.dismissVideoViewDelay();
    }

    public void l() {
        com.ss.android.videoshop.mediaview.c cVar = this.f332f;
        if (cVar != null) {
            cVar.release();
        }
    }

    public void m() {
        com.ss.android.videoshop.mediaview.c cVar = this.f332f;
        if (cVar != null) {
            cVar.play();
        }
    }

    public void c(boolean z) {
        com.ss.android.videoshop.mediaview.c cVar = this.f332f;
        if (cVar != null) {
            cVar.setMute(z);
        }
    }

    public void d(boolean z) {
        com.ss.android.videoshop.mediaview.c cVar = this.f332f;
        if (cVar != null) {
            cVar.setLoop(z);
        }
    }

    public void e(boolean z) {
        com.ss.android.videoshop.mediaview.c cVar = this.f332f;
        if (cVar != null) {
            cVar.setAsyncPosition(z);
        }
    }

    public void f(boolean z) {
        com.ss.android.videoshop.mediaview.c cVar = this.f332f;
        if (cVar != null) {
            cVar.setAsyncRelease(z);
        }
    }

    public boolean n() {
        com.ss.android.videoshop.mediaview.c cVar = this.f332f;
        boolean d2 = cVar != null ? cVar.d() : false;
        if (!d2) {
            Iterator<Map.Entry<Lifecycle, b>> it = this.l.entrySet().iterator();
            while (it.hasNext()) {
                b bVar = (b) ZeusTransformUtils.preCheckCast(((Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite")).getValue(), b.class, "com.byted.broadcast.lite");
                if (bVar != null) {
                    d2 = d2 || bVar.a(this);
                }
            }
        }
        return d2;
    }

    public boolean o() {
        com.ss.android.videoshop.mediaview.c cVar = this.f332f;
        if (cVar != null) {
            return cVar.isPlaying();
        }
        return false;
    }

    public boolean p() {
        com.ss.android.videoshop.mediaview.c cVar = this.f332f;
        return cVar != null && cVar.c();
    }

    public boolean q() {
        com.ss.android.videoshop.mediaview.c cVar = this.f332f;
        return cVar == null || cVar.isReleased();
    }

    public boolean r() {
        com.ss.android.videoshop.mediaview.c cVar = this.f332f;
        return cVar != null && cVar.isPlayed();
    }

    public boolean s() {
        com.ss.android.videoshop.mediaview.c cVar = this.f332f;
        return cVar != null && cVar.isPlayCompleted();
    }

    public int t() {
        com.ss.android.videoshop.mediaview.c cVar = this.f332f;
        if (cVar == null) {
            return 0;
        }
        return cVar.getDuration();
    }

    public int g(boolean z) {
        com.ss.android.videoshop.mediaview.c cVar = this.f332f;
        if (cVar == null) {
            return 0;
        }
        return cVar.getCurrentPosition(z);
    }

    public int u() {
        com.ss.android.videoshop.mediaview.c cVar = this.f332f;
        if (cVar == null) {
            return 0;
        }
        return cVar.getWatchedDuration();
    }

    public VideoStateInquirer v() {
        com.ss.android.videoshop.mediaview.c cVar = this.f332f;
        if (cVar != null) {
            return cVar.getVideoStateInquirer();
        }
        return null;
    }

    public void w() {
        com.ss.android.videoshop.mediaview.c cVar = this.f332f;
        if (cVar != null) {
            cVar.pause();
        }
    }

    public boolean x() {
        com.ss.android.videoshop.mediaview.c cVar = this.f332f;
        if (cVar != null) {
            return cVar.isPaused();
        }
        return false;
    }

    public void a(long j) {
        com.ss.android.videoshop.mediaview.c cVar = this.f332f;
        if (cVar != null) {
            cVar.seekTo(j);
        }
    }

    public void h(boolean z) {
        this.f330d.b(z);
    }

    public void a(PlaySettings playSettings) {
        this.w = playSettings;
        this.f330d.a(playSettings);
    }

    public boolean y() {
        PlaySettings playSettings = this.w;
        return playSettings != null && playSettings.isPortraitAnimationEnable();
    }

    public int z() {
        PlaySettings playSettings = this.w;
        if (playSettings != null) {
            return playSettings.getPortraitAnimationInterval();
        }
        return -1;
    }

    public void i(boolean z) {
        com.ss.android.videoshop.mediaview.c cVar = this.f332f;
        if (cVar != null) {
            cVar.setTryToInterceptPlay(z);
        }
    }

    public boolean a(k kVar) {
        k kVar2 = (k) ZeusTransformUtils.wrapperContextForParams(kVar, k.class, "com.byted.broadcast.lite");
        com.ss.android.videoshop.mediaview.c cVar = this.f332f;
        if (cVar == null || cVar.isReleased()) {
            return false;
        }
        return this.f332f.a(kVar2);
    }

    @Deprecated
    public Bitmap A() {
        com.ss.android.videoshop.mediaview.c cVar = this.f332f;
        if (cVar != null) {
            return cVar.getVideoFrame();
        }
        return null;
    }

    @Override // com.ss.android.videoshop.api.IVideoContext
    @Deprecated
    public Bitmap getVideoFrame(Bitmap bitmap) {
        com.ss.android.videoshop.mediaview.c cVar = this.f332f;
        if (cVar != null) {
            return cVar.getVideoFrame(bitmap);
        }
        return null;
    }

    @Override // com.ss.android.videoshop.api.IVideoContext
    @Deprecated
    public Bitmap getVideoFrame(int i, int i2) {
        com.ss.android.videoshop.mediaview.c cVar = this.f332f;
        if (cVar != null) {
            return cVar.getVideoFrame(i, i2);
        }
        return null;
    }

    @Override // com.ss.android.videoshop.api.IVideoContext
    @Deprecated
    public Bitmap getVideoFrameMax(int i, int i2, boolean z) {
        com.ss.android.videoshop.mediaview.c cVar = this.f332f;
        if (cVar != null) {
            return cVar.getVideoFrameMax(i, i2, z);
        }
        return null;
    }

    @Override // com.ss.android.videoshop.api.IVideoContext
    public void getVideoFrame(VideoFrameCallback videoFrameCallback) {
        VideoFrameCallback videoFrameCallback2 = (VideoFrameCallback) ZeusTransformUtils.wrapperContextForParams(videoFrameCallback, VideoFrameCallback.class, "com.byted.broadcast.lite");
        com.ss.android.videoshop.mediaview.c cVar = this.f332f;
        if (cVar != null) {
            cVar.getVideoFrame(videoFrameCallback2);
        } else {
            videoFrameCallback2.onVideoFrameReceive(null);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoContext
    public void getVideoFrame(VideoFrameCallback videoFrameCallback, Bitmap bitmap) {
        VideoFrameCallback videoFrameCallback2 = (VideoFrameCallback) ZeusTransformUtils.wrapperContextForParams(videoFrameCallback, VideoFrameCallback.class, "com.byted.broadcast.lite");
        com.ss.android.videoshop.mediaview.c cVar = this.f332f;
        if (cVar != null) {
            cVar.getVideoFrame(videoFrameCallback2, bitmap);
        } else {
            videoFrameCallback2.onVideoFrameReceive(null);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoContext
    public void getVideoFrame(VideoFrameCallback videoFrameCallback, int i, int i2) {
        VideoFrameCallback videoFrameCallback2 = (VideoFrameCallback) ZeusTransformUtils.wrapperContextForParams(videoFrameCallback, VideoFrameCallback.class, "com.byted.broadcast.lite");
        com.ss.android.videoshop.mediaview.c cVar = this.f332f;
        if (cVar != null) {
            cVar.getVideoFrame(videoFrameCallback2, i, i2);
        } else {
            videoFrameCallback2.onVideoFrameReceive(null);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoContext
    public void getVideoFrameMax(VideoFrameCallback videoFrameCallback, int i, int i2, boolean z) {
        VideoFrameCallback videoFrameCallback2 = (VideoFrameCallback) ZeusTransformUtils.wrapperContextForParams(videoFrameCallback, VideoFrameCallback.class, "com.byted.broadcast.lite");
        com.ss.android.videoshop.mediaview.c cVar = this.f332f;
        if (cVar != null) {
            cVar.getVideoFrameMax(videoFrameCallback2, i, i2, z);
        } else {
            videoFrameCallback2.onVideoFrameReceive(null);
        }
    }

    public void a(IVideoEngineFactory iVideoEngineFactory) {
        IVideoEngineFactory iVideoEngineFactory2 = (IVideoEngineFactory) ZeusTransformUtils.wrapperContextForParams(iVideoEngineFactory, IVideoEngineFactory.class, "com.byted.broadcast.lite");
        com.ss.android.videoshop.mediaview.c cVar = this.f332f;
        if (cVar != null) {
            cVar.setVideoEngineFactory(iVideoEngineFactory2);
        }
    }

    public void j(boolean z) {
        com.ss.android.videoshop.mediaview.c cVar = this.f332f;
        if (cVar != null) {
            cVar.setReleaseEngineEnabled(z);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoContext
    public TTVideoEngine getVideoEngine() {
        com.ss.android.videoshop.mediaview.c cVar = this.f332f;
        if (cVar != null) {
            return cVar.getVideoEngine();
        }
        return null;
    }

    public void a(int i) {
        com.ss.android.videoshop.mediaview.c cVar = this.f332f;
        if (cVar != null) {
            cVar.setStartTime(i);
        }
    }

    public boolean B() {
        PlaySettings playSettings = this.w;
        return playSettings != null && com.ss.android.videoshop.d.a.a.a(playSettings.getAudioFocusFlags());
    }

    public boolean C() {
        PlaySettings playSettings = this.w;
        return playSettings != null && com.ss.android.videoshop.d.a.a.b(playSettings.getAudioFocusFlags());
    }

    public boolean D() {
        PlaySettings playSettings = this.w;
        return playSettings != null && com.ss.android.videoshop.d.a.a.c(playSettings.getAudioFocusFlags());
    }

    public void a(int i, VideoViewAnimator videoViewAnimator) {
        com.ss.android.videoshop.mediaview.c cVar = this.f332f;
        if (cVar != null) {
            cVar.setTextureLayout(i, videoViewAnimator);
        }
    }

    public void k(boolean z) {
        com.ss.android.videoshop.mediaview.c cVar = this.f332f;
        if (cVar != null) {
            cVar.setZoomingEnabled(z);
        }
    }

    public void b(int i) {
        com.ss.android.videoshop.mediaview.c cVar = this.f332f;
        if (cVar != null) {
            cVar.setRenderMode(i);
        }
    }

    public void l(boolean z) {
        com.ss.android.videoshop.mediaview.c cVar = this.f332f;
        if (cVar != null) {
            cVar.setUseBlackCover(z);
        }
    }

    public void m(boolean z) {
        com.ss.android.videoshop.mediaview.c cVar = this.f332f;
        if (cVar != null) {
            cVar.setHideHostWhenRelease(z);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoPlayListener
    public boolean onExecCommand(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, IVideoLayerCommand iVideoLayerCommand) {
        boolean z;
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        IVideoLayerCommand iVideoLayerCommand2 = (IVideoLayerCommand) ZeusTransformUtils.wrapperContextForParams(iVideoLayerCommand, IVideoLayerCommand.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.m.iterator();
        while (true) {
            while (it.hasNext()) {
                z = z || ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onExecCommand(videoStateInquirer2, playEntity, iVideoLayerCommand2);
            }
            return z;
        }
    }

    @Override // com.ss.android.videoshop.api.f
    public void a(boolean z, int i, boolean z2, boolean z3) {
        com.ss.android.videoshop.mediaview.c cVar = this.f332f;
        if (cVar == null) {
            return;
        }
        Iterator<IVideoPlayListener> it = this.m.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onPreFullScreen(cVar.getVideoStateInquirer(), cVar.getPlayEntity(), this, z, i, z2, z3);
        }
    }

    public void a(int i, boolean z) {
        I();
        if (this.j != null) {
            if (z) {
                this.H.add(Integer.valueOf(i));
            } else {
                this.H.remove(Integer.valueOf(i));
            }
            this.j.setKeepScreenOn(!this.H.isEmpty());
        }
    }

    public void E() {
        if (this.n != null) {
            PlaySettings playSettings = this.w;
            this.n.a(playSettings != null ? playSettings.getAudioFocusDurationHint() : 1);
        }
    }

    public void F() {
        com.ss.android.videoshop.d.a.b bVar = this.n;
        if (bVar != null) {
            bVar.a(false);
        }
    }

    @Override // com.ss.android.videoshop.api.f
    public void b(boolean z, int i, boolean z2, boolean z3) {
        com.ss.android.videoshop.mediaview.d dVar;
        if (this.f332f == null) {
            return;
        }
        Trace createTrace = Trace.createTrace("OnFullScreen", PathID.ENTER_FULLSCREEN, 6);
        if (createTrace != null) {
            createTrace.addData(DBDefinition.SEGMENT_INFO, "full:" + z + " targetOrientation:" + i + " gravity:" + z2);
            LogTracer.INS.addTrace(i(), createTrace);
        }
        VideoLogger.d("VideoContext", "onFullScreen " + z + " gravity:" + z2);
        int z4 = z();
        if (z) {
            ViewParent parent = this.f332f.getParent();
            if (ZeusTransformUtils.instanceOf(parent, com.ss.android.videoshop.mediaview.d.class) && ((dVar = this.f333g) == null || parent != dVar)) {
                this.f333g = (com.ss.android.videoshop.mediaview.d) ZeusTransformUtils.preCheckCast(parent, com.ss.android.videoshop.mediaview.d.class, "com.byted.broadcast.lite");
                StringBuilder sb = new StringBuilder();
                sb.append("onFullScreen SimpleMediaView hash:");
                com.ss.android.videoshop.mediaview.d dVar2 = this.f333g;
                sb.append(dVar2 != null ? Integer.valueOf(dVar2.hashCode()) : "null simpleMediaView");
                VideoLogger.d("VideoContext", sb.toString());
            }
            b(this.f331e);
            J();
            L();
            if (y() && z4 > 0 && i == 1) {
                this.t = this.f332f.getWidth();
                this.s = this.f332f.getHeight();
                this.f332f.getLocationOnScreen(this.v);
                VideoLogger.d("VideoContext", "onFullScreen startBounds:" + this.v);
                com.ss.android.videoshop.mediaview.d dVar3 = this.f333g;
                if (dVar3 != null) {
                    dVar3.e();
                    I();
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(this.t, this.s);
                marginLayoutParams.topMargin = this.v[1];
                this.h.addView(this.f332f, marginLayoutParams);
                K();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.u = ofFloat;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.ss.android.videoshop.context.VideoContext.2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        com.ss.android.videoshop.mediaview.c cVar = VideoContext.this.f332f;
                        if (cVar == null) {
                            return;
                        }
                        float floatValue = ((Float) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Float.class, "com.byted.broadcast.lite")).floatValue();
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(cVar.getLayoutParams(), ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
                        float f2 = 1.0f - floatValue;
                        marginLayoutParams2.leftMargin = (int) (VideoContext.this.v[0] * f2);
                        marginLayoutParams2.topMargin = (int) (f2 * VideoContext.this.v[1]);
                        marginLayoutParams2.width = (int) (VideoContext.this.t + ((VideoContext.this.q - VideoContext.this.t) * floatValue));
                        marginLayoutParams2.height = (int) (VideoContext.this.s + (floatValue * (VideoContext.this.r - VideoContext.this.s)));
                        cVar.setLayoutParams(marginLayoutParams2);
                        VideoLogger.d("VideoContext", "onFullScreen onAnimationUpdate:" + marginLayoutParams2);
                    }
                });
                this.u.addListener(new AnimatorListenerAdapter() { // from class: com.ss.android.videoshop.context.VideoContext.3
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2;
                        com.ss.android.videoshop.mediaview.c cVar = VideoContext.this.f332f;
                        if (cVar != null && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(cVar.getLayoutParams(), ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite")) != null) {
                            marginLayoutParams2.width = -1;
                            marginLayoutParams2.height = -1;
                            marginLayoutParams2.topMargin = 0;
                            marginLayoutParams2.leftMargin = 0;
                            cVar.setLayoutParams(marginLayoutParams2);
                        }
                        VideoContext.this.f330d.b(2);
                        VideoContext.this.a(new com.ss.android.videoshop.b.d(MediaPlayer.MEDIA_PLAYER_OPTION_TIME_BAR_PERCENTAGE));
                        VideoLogger.d("VideoContext", "onFullScreen onAnimationEnd:");
                    }
                });
                this.u.setDuration(z4);
                TimeInterpolator portraitAnimationInterpolator = this.w.getPortraitAnimationInterpolator();
                if (portraitAnimationInterpolator != null) {
                    this.u.setInterpolator(portraitAnimationInterpolator);
                }
                this.u.start();
            } else {
                if (this.f333g != null) {
                    c(this.f332f);
                    this.f333g.e();
                    I();
                }
                VideoLogger.d("VideoContext", "detachFromParent fullscreen: true");
                c(this.f332f);
                b((View) this.f332f);
                this.h.addView(this.f332f, new ViewGroup.LayoutParams(-1, -1));
                VideoLogger.d("VideoContext", "fullScreenRoot addView:" + this.h);
            }
        } else {
            M();
            K();
            if (this.f330d.p() && z4 > 0 && (this.f330d.o() || this.A)) {
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.u = ofFloat2;
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.ss.android.videoshop.context.VideoContext.4
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        com.ss.android.videoshop.mediaview.c cVar = VideoContext.this.f332f;
                        if (cVar == null) {
                            return;
                        }
                        float floatValue = ((Float) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Float.class, "com.byted.broadcast.lite")).floatValue();
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(cVar.getLayoutParams(), ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
                        marginLayoutParams2.leftMargin = (int) (VideoContext.this.v[0] * floatValue);
                        marginLayoutParams2.topMargin = (int) (VideoContext.this.v[1] * floatValue);
                        float f2 = 1.0f - floatValue;
                        marginLayoutParams2.width = (int) (VideoContext.this.t + ((VideoContext.this.q - VideoContext.this.t) * f2));
                        marginLayoutParams2.height = (int) (VideoContext.this.s + (f2 * (VideoContext.this.r - VideoContext.this.s)));
                        cVar.setLayoutParams(marginLayoutParams2);
                    }
                });
                this.u.addListener(new AnimatorListenerAdapter() { // from class: com.ss.android.videoshop.context.VideoContext.5
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        UIUtils.detachFromParent(VideoContext.this.f332f);
                        if (VideoContext.this.f333g != null) {
                            VideoContext.this.f333g.a(VideoContext.this.f332f);
                        }
                        VideoContext.this.f330d.f();
                        VideoContext.this.f330d.b(0);
                        VideoContext.this.a(new com.ss.android.videoshop.b.d(MediaPlayer.MEDIA_PLAYER_OPTION_TIME_BAR_PERCENTAGE));
                        VideoLogger.d("VideoContext", "exitFullScreen onAnimationEnd:");
                        if (VideoContext.this.f332f != null) {
                            VideoContext.this.f332f.post(new Runnable() { // from class: com.ss.android.videoshop.context.VideoContext.5.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    VideoContext.this.f330d.b();
                                }
                            });
                        }
                        VideoContext.this.b(true);
                    }
                });
                this.u.setDuration(z4);
                TimeInterpolator portraitAnimationInterpolator2 = this.w.getPortraitAnimationInterpolator();
                if (portraitAnimationInterpolator2 != null) {
                    this.u.setInterpolator(portraitAnimationInterpolator2);
                }
                this.u.start();
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("detachFromParent fullscreen: false, parent:");
                com.ss.android.videoshop.mediaview.c cVar = this.f332f;
                sb2.append(cVar != null ? cVar.getParent() : "null");
                VideoLogger.d("VideoContext", sb2.toString());
                c(this.f332f);
                b((View) this.f332f);
                com.ss.android.videoshop.mediaview.d dVar4 = this.f333g;
                if (dVar4 != null) {
                    dVar4.a(this.f332f);
                    VideoLogger.d("VideoContext", "simpleMediaView attachLayerHostLayout");
                }
                this.f330d.b(0);
                this.f330d.b();
            }
        }
        this.x = System.currentTimeMillis();
        this.f332f.onFullScreen(z, this.f330d.o());
        Iterator<IVideoPlayListener> it = this.m.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onFullScreen(this.f332f.getVideoStateInquirer(), this.f332f.getPlayEntity(), z, i, z2, z3);
        }
        Iterator<Map.Entry<Lifecycle, b>> it2 = this.l.entrySet().iterator();
        while (it2.hasNext()) {
            b bVar = (b) ZeusTransformUtils.preCheckCast(((Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, "com.byted.broadcast.lite")).getValue(), b.class, "com.byted.broadcast.lite");
            if (bVar != null) {
                bVar.a(z, i, z2);
            }
        }
    }

    private void K() {
        if (this.r <= 0 || this.q <= 0) {
            this.q = VideoUIUtils.getScreenWidth(this.f331e);
            this.r = VideoUIUtils.getScreenHeight(this.f331e);
        }
    }

    public void n(boolean z) {
        this.A = z;
    }

    public boolean G() {
        return this.A;
    }

    public void c(com.ss.android.videoshop.mediaview.c cVar) {
        if (cVar == null || !cVar.isUseSurfaceView()) {
            return;
        }
        cVar.clearSurfaceIfSurfaceViewDetach();
    }

    private void L() {
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(VideoCommonUtils.safeCastActivity(this.f331e), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
        if (activity == null) {
            return;
        }
        Window.Callback callback = ZeusTransformUtils.getWindow(activity, "com.byted.broadcast.lite").getCallback();
        if (callback == null) {
            callback = activity;
        }
        d dVar = this.y;
        if (dVar == null || callback != dVar.a()) {
            this.z = callback;
            this.y = new d(this, callback) { // from class: com.ss.android.videoshop.context.VideoContext.6
                final /* synthetic */ VideoContext a;

                /* JADX WARN: Illegal instructions before constructor call */
                {
                    /*
                        r2 = this;
                        java.lang.Class<android.view.Window$Callback> r0 = android.view.Window.Callback.class
                        java.lang.String r1 = "com.byted.broadcast.lite"
                        java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                        android.view.Window$Callback r4 = (android.view.Window.Callback) r4
                        r2.a = r3
                        r2.<init>(r4)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.videoshop.context.VideoContext.AnonymousClass6.<init>(com.ss.android.videoshop.context.VideoContext, android.view.Window$Callback):void");
                }

                @Override // com.ss.android.videoshop.context.d, android.view.Window.Callback
                public boolean dispatchKeyEvent(KeyEvent keyEvent) {
                    if (!this.a.isFullScreen() || ((keyEvent.getKeyCode() != 4 && (this.a.B.isEmpty() || !this.a.B.contains(Integer.valueOf(keyEvent.getKeyCode())))) || !this.a.a(keyEvent))) {
                        return super.dispatchKeyEvent(keyEvent);
                    }
                    return true;
                }
            };
        }
        if (this.y != null) {
            ZeusTransformUtils.getWindow(activity, "com.byted.broadcast.lite").setCallback(this.y);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(KeyEvent keyEvent) {
        return keyEvent.dispatch(this, this.I, this);
    }

    private void M() {
        d dVar;
        Activity activity;
        if (this.z == null || (dVar = this.y) == null || dVar.a() != this.z || (activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(VideoCommonUtils.safeCastActivity(this.f331e), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        ZeusTransformUtils.getWindow(activity, "com.byted.broadcast.lite").setCallback(this.z);
    }

    @Override // android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4) {
            keyEvent.startTracking();
            return true;
        }
        com.ss.android.videoshop.mediaview.c cVar = this.f332f;
        if (cVar != null) {
            return cVar.a(new com.ss.android.videoshop.b.d(MediaPlayer.MEDIA_PLAYER_OPTION_GET_PLAY_STARTED_TIME, Integer.valueOf(i)));
        }
        return false;
    }

    @Override // android.view.KeyEvent.Callback
    public boolean onKeyLongPress(int i, KeyEvent keyEvent) {
        com.ss.android.videoshop.mediaview.c cVar = this.f332f;
        if (cVar == null) {
            return false;
        }
        cVar.a(new com.ss.android.videoshop.b.d(MediaPlayer.MEDIA_PLAYER_OPTION_BUFFERING_END_IGNORE_VIDEO, Integer.valueOf(i)));
        return false;
    }

    @Override // android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (!isFullScreen()) {
            return false;
        }
        if (i == 4 && keyEvent.isTracking() && !keyEvent.isCanceled()) {
            return n();
        }
        com.ss.android.videoshop.mediaview.c cVar = this.f332f;
        if (cVar != null) {
            return cVar.a(new com.ss.android.videoshop.b.d(MediaPlayer.MEDIA_PLAYER_OPTION_START_PLAY_BUFFER_THRES, Integer.valueOf(i)));
        }
        return false;
    }

    private void b(View view) {
        if (view == null || view.getParent() == null) {
            return;
        }
        ViewParent parent = view.getParent();
        if (ZeusTransformUtils.instanceOf(parent, ViewGroup.class)) {
            try {
                try {
                    ((ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, "com.byted.broadcast.lite")).removeView(view);
                } catch (Exception unused) {
                    for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
                        VideoLogger.d("VideoContext", "class:" + stackTraceElement.getClassName() + ", method:" + stackTraceElement.getMethodName() + ", file:" + stackTraceElement.getFileName() + ", lineNum:" + stackTraceElement.getLineNumber());
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.b
    public void handleOtherSensorRotateAnyway(boolean z, int i) {
        Iterator<IVideoPlayListener> it = this.m.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).handleOtherSensorRotateAnyway(z, i);
        }
    }

    @Override // com.ss.android.videoshop.api.f
    public boolean a(boolean z, int i, boolean z2) {
        Iterator<Map.Entry<Lifecycle, b>> it = this.l.entrySet().iterator();
        while (it.hasNext()) {
            b bVar = (b) ZeusTransformUtils.preCheckCast(((Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite")).getValue(), b.class, "com.byted.broadcast.lite");
            if (bVar != null && bVar.b(z, i, z2)) {
                return true;
            }
        }
        com.ss.android.videoshop.mediaview.c cVar = this.f332f;
        if (cVar == null) {
            return false;
        }
        Iterator<IVideoPlayListener> it2 = this.m.iterator();
        while (it2.hasNext()) {
            if (((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it2.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onInterceptFullScreen(cVar.getVideoStateInquirer(), cVar.getPlayEntity(), z, i, z2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(Configuration configuration) {
        if (this.G) {
            return;
        }
        this.f330d.a(configuration);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o(boolean z) {
        Iterator<Map.Entry<Lifecycle, b>> it = this.l.entrySet().iterator();
        while (it.hasNext()) {
            b bVar = (b) ZeusTransformUtils.preCheckCast(((Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite")).getValue(), b.class, "com.byted.broadcast.lite");
            if (bVar != null) {
                bVar.c(this, z);
            }
        }
        a(new s(z));
    }

    public Lifecycle H() {
        com.ss.android.videoshop.mediaview.c cVar = this.f332f;
        if (cVar != null) {
            return cVar.getObservedLifecycle();
        }
        return null;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public void onLifeCycleOnCreate(LifecycleOwner lifecycleOwner) {
        VideoLogger.v("VideoContext", "onLifeCycleOnCreate owner:" + ((LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite")).getClass().getSimpleName());
        I();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onLifeCycleOnStart(LifecycleOwner lifecycleOwner) {
        VideoLogger.v("VideoContext", "onLifeCycleOnStart owner:" + ((LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite")).getClass().getSimpleName());
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onLifeCycleOnResume(LifecycleOwner lifecycleOwner) {
        VideoLogger.v("VideoContext", "onLifeCycleOnResume owner:" + ((LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite")).getClass().getSimpleName());
        I();
        if (isFullScreen()) {
            this.f330d.e();
        }
        a.KEEPER.a(this);
        if (this.E) {
            if (this.F == null || !VideoShop.isHeadsetButtonEnable()) {
                return;
            }
            this.F.a(this);
            return;
        }
        if (this.D == null || !VideoShop.isHeadsetButtonEnable()) {
            return;
        }
        this.D.d();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onLifeCycleOnPause(LifecycleOwner lifecycleOwner) {
        VideoLogger.v("VideoContext", "onLifeCycleOnPause owner:" + ((LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite")).getClass().getSimpleName());
        if (this.E) {
            if (this.F == null || !VideoShop.isHeadsetButtonEnable()) {
                return;
            }
            this.F.b(this);
            return;
        }
        if (this.D == null || !VideoShop.isHeadsetButtonEnable()) {
            return;
        }
        this.D.c();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onLifeCycleOnStop(LifecycleOwner lifecycleOwner) {
        VideoLogger.v("VideoContext", "onLifeCycleOnStop owner:" + ((LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite")).getClass().getSimpleName());
        a();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onLifeCycleOnDestroy(LifecycleOwner lifecycleOwner) {
        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
        VideoLogger.v("VideoContext", "onLifeCycleOnDestroy owner:" + lifecycleOwner2.getClass().getSimpleName());
        Lifecycle lifecycle = lifecycleOwner2.getLifecycle();
        a.a(a.KEEPER, this.f331e, this);
        a();
        lifecycle.removeObserver(this);
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.e
    public void onProgressUpdate(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, int i2) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.m.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onProgressUpdate(videoStateInquirer2, playEntity, i, i2);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.e
    public void onVideoSizeChanged(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, int i2) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.m.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onVideoSizeChanged(videoStateInquirer2, playEntity, i, i2);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.e
    public void onEngineInitPlay(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        com.ss.android.videoshop.d.a.c cVar = this.o;
        if (cVar != null) {
            cVar.a();
        }
        I();
        f();
        if (isFullScreen()) {
            I();
        }
        if (this.E) {
            if (this.F != null && VideoShop.isHeadsetButtonEnable()) {
                this.F.a(this);
            }
        } else if (this.D != null && VideoShop.isHeadsetButtonEnable()) {
            this.D.a();
        }
        Iterator<IVideoPlayListener> it = this.m.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onEngineInitPlay(videoStateInquirer2, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.e
    public void onFirstPlayStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.m.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onFirstPlayStart(videoStateInquirer2, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.e
    public void onEnginePlayStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        if (!B() || !playEntity.getPlaySettings().isMute()) {
            E();
        }
        Iterator<IVideoPlayListener> it = this.m.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onEnginePlayStart(videoStateInquirer2, playEntity, i);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.e
    public void onFetchVideoModel(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, boolean z) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.m.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onFetchVideoModel(videoStateInquirer2, playEntity, z);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.e
    public void onPrepare(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.m.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onPrepare(videoStateInquirer2, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.e
    public void onPrepared(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.m.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onPrepared(videoStateInquirer2, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.e
    public void onPreRenderStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.m.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onPreRenderStart(videoStateInquirer2, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.e
    public void onRenderStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        if (isFullScreen()) {
            I();
        }
        Iterator<IVideoPlayListener> it = this.m.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onRenderStart(videoStateInquirer2, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.e
    public void onVideoPlay(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        if (!this.E && this.D != null && VideoShop.isHeadsetButtonEnable()) {
            this.D.e();
        }
        Iterator<IVideoPlayListener> it = this.m.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onVideoPlay(videoStateInquirer2, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.e
    public void onVideoPause(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        if (D()) {
            F();
        }
        if (!this.E && this.D != null && VideoShop.isHeadsetButtonEnable()) {
            this.D.f();
        }
        Iterator<IVideoPlayListener> it = this.m.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onVideoPause(videoStateInquirer2, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.e
    public void onPlaybackStateChanged(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.m.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onPlaybackStateChanged(videoStateInquirer2, playEntity, i);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.e
    public void onLoadStateChanged(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.m.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onLoadStateChanged(videoStateInquirer2, playEntity, i);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.e
    public void onBufferStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.m.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onBufferStart(videoStateInquirer2, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.e
    public void onBufferCount(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.m.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onBufferCount(videoStateInquirer2, playEntity, i);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.e
    public void onBufferingUpdate(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.m.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onBufferingUpdate(videoStateInquirer2, playEntity, i);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.e
    public void onBufferEnd(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.m.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onBufferEnd(videoStateInquirer2, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.e
    public void onStreamChanged(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.m.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onStreamChanged(videoStateInquirer2, playEntity, i);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.e
    public void onVideoPreCompleted(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.m.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onVideoPreCompleted(videoStateInquirer2, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.e
    public void onVideoCompleted(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        if (C()) {
            F();
        }
        Iterator<IVideoPlayListener> it = this.m.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onVideoCompleted(videoStateInquirer2, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.e
    public void onVideoPreRelease(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        g();
        F();
        com.ss.android.videoshop.d.a.c cVar = this.o;
        if (cVar != null) {
            cVar.b();
        }
        Iterator<IVideoPlayListener> it = this.m.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onVideoPreRelease(videoStateInquirer2, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.e
    public void onVideoReleased(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        if (this.E) {
            if (this.F != null && VideoShop.isHeadsetButtonEnable()) {
                this.F.b(this);
            }
        } else if (this.D != null && VideoShop.isHeadsetButtonEnable()) {
            this.D.b();
            this.D.f();
        }
        Iterator<IVideoPlayListener> it = this.m.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onVideoReleased(videoStateInquirer2, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.e
    public void onError(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, Error error) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Error error2 = (Error) ZeusTransformUtils.wrapperContextForParams(error, Error.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.m.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onError(videoStateInquirer2, playEntity, error2);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.e
    public void onResolutionChanged(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, Resolution resolution, boolean z) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Resolution resolution2 = (Resolution) ZeusTransformUtils.wrapperContextForParams(resolution, Resolution.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.m.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onResolutionChanged(videoStateInquirer2, playEntity, resolution2, z);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.e
    public void onResolutionChangedByQuality(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, String str, boolean z, boolean z2) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.m.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onResolutionChangedByQuality(videoStateInquirer2, playEntity, str, z, z2);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.e
    public void onVideoStatusException(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.m.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onVideoStatusException(videoStateInquirer2, playEntity, i);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.e
    public void onPreVideoSeek(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, long j) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.m.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onPreVideoSeek(videoStateInquirer2, playEntity, j);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.e
    public void onVideoSeekStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, long j) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.m.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onVideoSeekStart(videoStateInquirer2, playEntity, j);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.e
    public void onVideoSeekComplete(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, boolean z) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.m.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onVideoSeekComplete(videoStateInquirer2, playEntity, z);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.e
    public void onRenderSeekComplete(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, boolean z) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.m.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onRenderSeekComplete(videoStateInquirer2, playEntity, z);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.e
    public void onVideoReplay(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.m.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onVideoReplay(videoStateInquirer2, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.e
    public void onVideoRetry(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.m.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onVideoRetry(videoStateInquirer2, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.e
    public void onVideoStreamBitrateChanged(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, Resolution resolution, int i) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Resolution resolution2 = (Resolution) ZeusTransformUtils.wrapperContextForParams(resolution, Resolution.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.m.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onVideoStreamBitrateChanged(videoStateInquirer2, playEntity, resolution2, i);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.e
    public void onVideoEngineInfos(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, VideoEngineInfos videoEngineInfos) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        VideoEngineInfos videoEngineInfos2 = (VideoEngineInfos) ZeusTransformUtils.wrapperContextForParams(videoEngineInfos, VideoEngineInfos.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.m.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onVideoEngineInfos(videoStateInquirer2, playEntity, videoEngineInfos2);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.c
    public void onBarrageMaskCallback(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, String str) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.m.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onBarrageMaskCallback(videoStateInquirer2, playEntity, i, str);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.c
    public void onExternalSubtitlesCallback(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, String str) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.m.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onExternalSubtitlesCallback(videoStateInquirer2, playEntity, i, str);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.c
    public void onSubSwitchCompletedCallback(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, int i2) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.m.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onSubSwitchCompletedCallback(videoStateInquirer2, playEntity, i, i2);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.c
    public void onExternalSubtitlesPathInfoCallback(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, String str, Error error) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Error error2 = (Error) ZeusTransformUtils.wrapperContextForParams(error, Error.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.m.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onExternalSubtitlesPathInfoCallback(videoStateInquirer2, playEntity, str, error2);
        }
    }

    public static VideoContext a(Context context) {
        return a.KEEPER.a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public enum a implements b.a, c.a {
        KEEPER;

        private VideoContext c;

        /* renamed from: d, reason: collision with root package name */
        private com.ss.android.videoshop.d.a.b f334d;

        /* renamed from: e, reason: collision with root package name */
        private com.ss.android.videoshop.d.a.c f335e;

        /* renamed from: f, reason: collision with root package name */
        private NetworkUtils.NetworkType f336f;

        /* renamed from: g, reason: collision with root package name */
        private boolean f337g;
        private Map<Context, VideoContext> b = new HashMap();
        private final PluginBroadcastReceiver h = new PluginBroadcastReceiver() { // from class: com.ss.android.videoshop.context.VideoContext.a.1
            public void onReceive(Context context, Intent intent) {
                boolean z;
                Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
                NetworkUtils.NetworkType networkType = NetworkUtils.getNetworkType(context2);
                if (a.this.f336f != networkType) {
                    a.this.f336f = networkType;
                    z = true;
                } else {
                    z = false;
                }
                if (!z || a.this.c == null) {
                    return;
                }
                VideoLogger.d("VideoContextKeeper", "onNetWorkChanged networkType:" + networkType);
                a.this.c.a(new m(networkType));
                Iterator it = a.this.c.l.entrySet().iterator();
                while (it.hasNext()) {
                    b bVar = (b) ZeusTransformUtils.preCheckCast(((Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite")).getValue(), b.class, "com.byted.broadcast.lite");
                    if (bVar != null) {
                        bVar.a(networkType, a.this.c, context2, intent);
                    }
                }
            }
        };

        @Override // com.ss.android.videoshop.d.a.c.a
        public void a() {
        }

        static /* synthetic */ void a(a aVar, Context context, VideoContext videoContext) {
            aVar.a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), videoContext);
        }

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
        }

        a() {
            if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(VideoShop.getAppContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null) {
                d();
            }
            c();
        }

        private void c() {
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(VideoShop.getAppContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            if (context != null) {
                try {
                    ZeusTransformUtils.registerReceiver(context, this.h, intentFilter, "com.byted.broadcast.lite");
                    this.f337g = true;
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }

        @Deprecated
        public VideoContext a(Context context) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(VideoShop.getAppContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null && context2 != null) {
                VideoShop.setAppContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            }
            if (!this.f337g) {
                c();
            }
            Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(VideoCommonUtils.safeCastActivity(context2), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
            if (ZeusTransformUtils.instanceOf(activity, LifecycleOwner.class)) {
                if (this.b.containsKey(activity)) {
                    return (VideoContext) ZeusTransformUtils.preCheckCast(this.b.get(activity), VideoContext.class, "com.byted.broadcast.lite");
                }
                LifecycleOwner lifecycleOwner = (LifecycleOwner) ZeusTransformUtils.preCheckCast(activity, LifecycleOwner.class, "com.byted.broadcast.lite");
                VideoContext videoContext = new VideoContext(activity);
                if (lifecycleOwner.getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED) {
                    this.b.put(activity, videoContext);
                }
                return videoContext;
            }
            if (VideoShop.isDebug()) {
                StringBuilder sb = new StringBuilder();
                sb.append("context:");
                if (context2 != null) {
                    sb.append(context2.getClass().getName());
                } else {
                    sb.append("null");
                }
                sb.append(", activity:");
                if (activity != null) {
                    sb.append(activity.getClass().getName());
                } else {
                    sb.append("null");
                }
                sb.append(", context must be LifecycleOwner");
                VideoLogger.stackTrace("VideoContextKeeper", new RuntimeException(sb.toString()).getStackTrace());
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(VideoContext videoContext) {
            d();
            if (videoContext != null) {
                videoContext.n = this.f334d;
                videoContext.o = this.f335e;
                videoContext.i(true);
                this.c = videoContext;
            }
        }

        private void d() {
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(VideoShop.getAppContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            if (context != null) {
                if (this.f334d == null) {
                    this.f334d = new com.ss.android.videoshop.d.a.b(context, this);
                }
                if (this.f335e == null) {
                    this.f335e = new com.ss.android.videoshop.d.a.c(context, this);
                }
            }
        }

        private void a(Context context, VideoContext videoContext) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            if (videoContext != null) {
                videoContext.n = null;
                videoContext.o = null;
                if (videoContext == this.c) {
                    this.c = null;
                }
            }
            this.b.remove(context2);
            e();
        }

        private void e() {
            Iterator<Context> it = this.b.keySet().iterator();
            while (it.hasNext()) {
                Context context = (Context) ZeusTransformUtils.preCheckCast(it.next(), Context.class, "com.byted.broadcast.lite");
                if (ZeusTransformUtils.instanceOf(context, LifecycleOwner.class) && ((LifecycleOwner) ZeusTransformUtils.preCheckCast(context, LifecycleOwner.class, "com.byted.broadcast.lite")).getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
                    it.remove();
                }
            }
        }

        @Override // com.ss.android.videoshop.d.a.b.a
        public void a(boolean z) {
            if (this.c != null) {
                VideoLogger.d("VideoContextKeeper", "onAudioFocusLoss");
                Iterator it = this.c.l.entrySet().iterator();
                while (it.hasNext()) {
                    b bVar = (b) ZeusTransformUtils.preCheckCast(((Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite")).getValue(), b.class, "com.byted.broadcast.lite");
                    if (bVar != null) {
                        bVar.a(this.c, z);
                    }
                }
            }
        }

        @Override // com.ss.android.videoshop.d.a.b.a
        public void b(boolean z) {
            if (this.c != null) {
                VideoLogger.d("VideoContextKeeper", "onAudioFocusGain");
                Iterator it = this.c.l.entrySet().iterator();
                while (it.hasNext()) {
                    b bVar = (b) ZeusTransformUtils.preCheckCast(((Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite")).getValue(), b.class, "com.byted.broadcast.lite");
                    if (bVar != null) {
                        bVar.b(this.c, z);
                    }
                }
            }
        }

        @Override // com.ss.android.videoshop.d.a.c.a
        public void b() {
            if (this.c != null) {
                VideoLogger.d("VideoContextKeeper", "onScreenOff");
                Iterator it = this.c.l.entrySet().iterator();
                while (it.hasNext()) {
                    g gVar = (g) ZeusTransformUtils.preCheckCast(((Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite")).getValue(), g.class, "com.byted.broadcast.lite");
                    if (gVar != null) {
                        gVar.b(this.c);
                    }
                }
            }
        }

        @Override // com.ss.android.videoshop.d.a.c.a
        public void c(boolean z) {
            if (this.c != null) {
                VideoLogger.d("VideoContextKeeper", "onScreenUserPresent");
                Iterator it = this.c.l.entrySet().iterator();
                while (it.hasNext()) {
                    g gVar = (g) ZeusTransformUtils.preCheckCast(((Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite")).getValue(), g.class, "com.byted.broadcast.lite");
                    if (gVar != null) {
                        gVar.c(this.c);
                    }
                }
            }
        }
    }
}

package com.ss.android.videoshop.mediaview;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Rect;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.RelativeLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.byted.broadcast.lite.R;
import com.bytedance.common.utility.reflect.ReflectUtils;
import com.ss.android.socialbase.downloader.constants.DBDefinition;
import com.ss.android.videoshop.api.IPlayUrlConstructor;
import com.ss.android.videoshop.api.IVideoEngineFactory;
import com.ss.android.videoshop.api.IVideoPlayConfiger;
import com.ss.android.videoshop.api.IVideoPlayListener;
import com.ss.android.videoshop.api.VideoShop;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.context.VideoContext;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.android.videoshop.log.VideoLogger;
import com.ss.android.videoshop.log.tracer.LogTracer;
import com.ss.android.videoshop.log.tracer.PathID;
import com.ss.android.videoshop.log.tracer.Trace;
import com.ss.android.videoshop.settings.ISurfaceViewConfiger;
import com.ss.android.videoshop.settings.PlaySettings;
import com.ss.android.videoshop.utils.VideoCommonUtils;
import com.ss.android.videoshop.utils.VideoUIUtils;
import com.ss.android.videoshop.widget.VideoViewAnimator;
import com.ss.ttm.player.PlaybackParams;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.net.TTVNetClient;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: SimpleMediaView.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class d extends RelativeLayout {
    public static boolean a = false;
    private com.ss.android.videoshop.widget.b A;
    private a B;
    private PlaybackParams C;
    private boolean D;
    private boolean E;
    private boolean F;
    private float G;
    private boolean H;
    private boolean I;
    private com.ss.android.videoshop.e.a.e J;
    private boolean K;
    private ViewTreeObserver.OnScrollChangedListener L;
    private PlayEntity b;
    private PlaySettings c;

    /* renamed from: d, reason: collision with root package name */
    private c f420d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f421e;

    /* renamed from: f, reason: collision with root package name */
    private VideoContext f422f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f423g;
    private com.ss.android.videoshop.api.a h;
    private boolean i;
    private Lifecycle j;
    private IVideoPlayConfiger k;
    private ISurfaceViewConfiger l;
    private TTVNetClient m;
    private IPlayUrlConstructor n;
    private ViewTreeObserver o;
    private IVideoEngineFactory p;
    private boolean q;
    private boolean r;
    private boolean s;
    private boolean t;
    private Rect u;
    private boolean v;
    private int w;
    private float x;
    private int y;
    private int z;

    public d(Context context) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), null);
    }

    public d(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public d(android.content.Context r3, android.util.AttributeSet r4, int r5) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            r2.<init>(r3, r4, r5)
            com.ss.android.videoshop.settings.PlaySettings r5 = com.ss.android.videoshop.settings.PlaySettings.getDefaultSettings()
            r2.c = r5
            com.ss.android.videoshop.api.stub.a r5 = new com.ss.android.videoshop.api.stub.a
            r5.<init>()
            r2.h = r5
            r5 = 1
            r2.q = r5
            r2.r = r5
            r5 = 0
            r2.t = r5
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r2.u = r0
            r2.v = r5
            r0 = 0
            r2.G = r0
            r2.H = r5
            r2.I = r5
            r2.K = r5
            com.ss.android.videoshop.mediaview.d$1 r5 = new com.ss.android.videoshop.mediaview.d$1
            r5.<init>()
            r2.L = r5
            r2.a(r3, r4)
            r2.a(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.videoshop.mediaview.d.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private void a(Context context, AttributeSet attributeSet) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        AttributeSet attributeSet2 = (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite");
        if (attributeSet2 != null) {
            TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet2, R.styleable.SimpleMediaView);
            this.G = obtainStyledAttributes.getDimension(ZeusTransformUtils.mapRes(R.styleable.SimpleMediaView_radius, "styleable", "SimpleMediaView_radius"), 0.0f);
            obtainStyledAttributes.recycle();
        }
    }

    public void a(Context context) {
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(VideoCommonUtils.safeCastActivity((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
        long id = Looper.getMainLooper().getThread().getId();
        long id2 = Thread.currentThread().getId();
        if (activity == null || this.F || id != id2) {
            return;
        }
        if (ZeusTransformUtils.instanceOf(activity, LifecycleOwner.class)) {
            this.j = ((LifecycleOwner) ZeusTransformUtils.preCheckCast(activity, LifecycleOwner.class, "com.byted.broadcast.lite")).getLifecycle();
        }
        w();
        if (Build.VERSION.SDK_INT >= 21) {
            this.B = new a();
        } else {
            this.A = new com.ss.android.videoshop.widget.b();
            setWillNotDraw(false);
        }
        setRadius(this.G);
        this.F = true;
    }

    public void setCanPlayBackground(boolean z) {
        this.t = z;
    }

    public void setLayerEventListener(com.ss.android.videoshop.e.a.e eVar) {
        com.ss.android.videoshop.e.a.e eVar2 = (com.ss.android.videoshop.e.a.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.ss.android.videoshop.e.a.e.class, "com.byted.broadcast.lite");
        this.J = eVar2;
        c cVar = this.f420d;
        if (cVar != null) {
            cVar.setLayerEventListener(eVar2);
        }
    }

    public com.ss.android.videoshop.e.a.e getLayerEventListener() {
        return this.J;
    }

    public void setEnablePortraitFullScreen(boolean z) {
        this.f422f.n(z);
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (view == this) {
            this.i = a((View) this);
            VideoLogger.v("SimpleMediaView", "onVisibilityChanged:" + this.i);
        }
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int width = getWidth();
        int height = getHeight();
        if (Build.VERSION.SDK_INT < 21 && this.x > 0.0f) {
            this.A.a(width, height);
        }
        if (this.y == width && this.z == height) {
            return;
        }
        this.y = width;
        this.z = height;
        VideoLogger.d("SimpleMediaView", "smv_size_layout:" + width + "*" + height);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        if (Build.VERSION.SDK_INT < 21 && this.x > 0.0f) {
            this.A.a(canvas);
            super.draw(canvas);
            canvas.restore();
            return;
        }
        super.draw(canvas);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(View view) {
        if (view == null || !view.isShown()) {
            return false;
        }
        this.u.setEmpty();
        return view.getGlobalVisibleRect(this.u);
    }

    private void p() {
        ViewTreeObserver viewTreeObserver = this.o;
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            this.o.removeOnScrollChangedListener(this.L);
            return;
        }
        ViewTreeObserver viewTreeObserver2 = getViewTreeObserver();
        if (viewTreeObserver2 != null) {
            viewTreeObserver2.removeOnScrollChangedListener(this.L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        PlayEntity playEntity;
        super.onAttachedToWindow();
        VideoLogger.v("SimpleMediaView", "onAttachedToWindow hash:" + hashCode() + " class:" + getClass().getSimpleName());
        this.f423g = VideoUIUtils.isInListView(this) || VideoUIUtils.isInRecyclerView(this);
        a();
        c cVar = this.f420d;
        if (cVar != null && (playEntity = this.b) != null && playEntity.equals(cVar.playEntity) && this.f420d.playEntity != this.b && !l()) {
            this.b = this.f420d.playEntity;
        }
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        this.o = viewTreeObserver;
        viewTreeObserver.addOnScrollChangedListener(this.L);
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        VideoLogger.v("SimpleMediaView", "onFinishTemporaryDetach hash:" + hashCode() + " class:" + getClass().getSimpleName());
        a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        VideoLogger.v("SimpleMediaView", "onDetachedFromWindow hash:" + hashCode() + " class:" + getClass().getSimpleName());
        b();
        p();
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        VideoLogger.v("SimpleMediaView", "onStartTemporaryDetach hash:" + hashCode() + " class:" + getClass().getSimpleName());
        b();
    }

    public void a() {
        c();
    }

    public void b() {
        d();
    }

    public void c() {
        this.f421e = true;
        q();
    }

    public void d() {
        this.f421e = false;
        q();
    }

    private void q() {
        if (this.f421e) {
            r();
        } else {
            s();
        }
    }

    private void r() {
        VideoContext videoContext;
        if (this.f423g && (videoContext = this.f422f) != null) {
            videoContext.c(this);
        }
        VideoLogger.v("SimpleMediaView", "attachView simplemediaview hash:" + hashCode() + " scrollVisible:" + this.i);
    }

    private void s() {
        StringBuilder sb = new StringBuilder();
        sb.append(">>>>>>> detachView called hash:");
        sb.append(hashCode());
        sb.append(" vid:");
        PlayEntity playEntity = this.b;
        sb.append(playEntity != null ? playEntity.getVideoId() : "null");
        VideoLogger.v("SimpleMediaView", sb.toString());
        VideoContext videoContext = this.f422f;
        if (videoContext != null && this.f423g) {
            videoContext.d(this);
        }
        VideoLogger.v("SimpleMediaView", "<<<<<<<< detachView end hash:" + hashCode());
    }

    private void b(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 != null && this.f420d == null) {
            if (this.v && !VideoShop.onlyHDRUseSurfaceView) {
                if (Build.VERSION.SDK_INT < 24) {
                    this.w = 2;
                } else {
                    this.w = 1;
                }
            } else {
                this.w = 0;
            }
            this.f420d = new c(context2);
            if (!VideoShop.onlyHDRUseSurfaceView) {
                this.f420d.setVideoViewType(this.w);
            }
            this.f420d.initVideoViewIfNeeded();
            this.f420d.setUseActiveLayers(this.H);
            this.f420d.setDeactiveLayerWhenRelease(this.I);
            addView(this.f420d, new ViewGroup.LayoutParams(-1, -1));
            this.f420d.setUseActiveLayers(this.H);
            this.f420d.setDeactiveLayerWhenRelease(this.I);
            this.f420d.setParentView(this);
            this.f420d.observeLifeCycle(this.j);
        }
    }

    public void setUseActiveLayers(boolean z) {
        this.H = z;
        c cVar = this.f420d;
        if (cVar != null) {
            cVar.setUseActiveLayers(z);
        }
    }

    public void setDeactiveLayerWhenRelease(boolean z) {
        this.I = z;
        c cVar = this.f420d;
        if (cVar != null) {
            cVar.setDeactiveLayerWhenRelease(z);
        }
    }

    public void setVideoMethodOpt(boolean z) {
        this.K = z;
        c cVar = this.f420d;
        if (cVar != null) {
            cVar.setVideoMethodOpt(z);
        }
    }

    public void e() {
        if (this.f420d != null) {
            removeAllViews();
            this.f420d.setParentView(null);
            this.f420d = null;
        }
    }

    public void a(c cVar) {
        if (cVar != null) {
            e();
            b((View) cVar);
            boolean b = b(cVar);
            this.f420d = cVar;
            if (cVar.playBackParams != this.C) {
                this.C = cVar.playBackParams;
            }
            this.H = cVar.getUseActiveLayers();
            this.I = cVar.getDeactiveLayerWhenRelease();
            this.J = cVar.getLayerEventListener();
            this.j = cVar.getObservedLifecycle();
            try {
                addView(cVar, new ViewGroup.LayoutParams(-1, -1));
                this.f420d.setParentView(this);
            } catch (Exception e2) {
                StringBuilder sb = new StringBuilder();
                sb.append("removeAgain:");
                sb.append(b);
                sb.append("\n");
                for (ViewParent parent = cVar.getParent(); parent != null; parent = parent.getParent()) {
                    sb.append(parent.toString());
                    sb.append("\n");
                }
                throw new RuntimeException(sb.toString(), e2);
            }
        }
    }

    private static void b(View view) {
        if (view == null || view.getParent() == null) {
            return;
        }
        ViewParent parent = view.getParent();
        if (ZeusTransformUtils.instanceOf(parent, ViewGroup.class)) {
            try {
                ((ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, "com.byted.broadcast.lite")).removeView(view);
            } catch (Exception e2) {
                if (Build.VERSION.SDK_INT < 21) {
                    StringBuilder sb = new StringBuilder();
                    while (parent != null) {
                        sb.append(parent.toString());
                        sb.append("\n");
                        parent = parent.getParent();
                    }
                    throw new RuntimeException(sb.toString(), e2);
                }
            }
        }
    }

    private boolean b(c cVar) {
        try {
            ViewParent parent = cVar.getParent();
            if (!ZeusTransformUtils.instanceOf(parent, ViewGroup.class) || Build.VERSION.SDK_INT >= 21) {
                return false;
            }
            ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, "com.byted.broadcast.lite");
            if (!a(viewGroup, cVar)) {
                return false;
            }
            viewGroup.endViewTransition(cVar);
            return true;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    private boolean a(ViewGroup viewGroup, View view) {
        Object invokeMethod = ReflectUtils.invokeMethod(ViewGroup.class, "isViewTransitioning", new Class[]{View.class}, new Object[]{view}, new Object[]{viewGroup});
        if (ZeusTransformUtils.instanceOf(invokeMethod, Boolean.class)) {
            return ((Boolean) ZeusTransformUtils.preCheckCast(invokeMethod, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        }
        return false;
    }

    public void setPortrait(boolean z) {
        VideoContext videoContext = this.f422f;
        if (videoContext != null) {
            videoContext.h(z);
        }
    }

    public int getVideoViewMarginTop() {
        c cVar = this.f420d;
        if (cVar != null) {
            return cVar.getVideoViewMarginTop();
        }
        return -1;
    }

    public void setUseSurfaceView(boolean z) {
        this.v = z;
    }

    public void setVideoEngineFactory(IVideoEngineFactory iVideoEngineFactory) {
        IVideoEngineFactory iVideoEngineFactory2 = (IVideoEngineFactory) ZeusTransformUtils.wrapperContextForParams(iVideoEngineFactory, IVideoEngineFactory.class, "com.byted.broadcast.lite");
        this.p = iVideoEngineFactory2;
        c cVar = this.f420d;
        if (cVar != null) {
            cVar.setVideoEngineFactory(iVideoEngineFactory2);
            return;
        }
        VideoContext videoContext = this.f422f;
        if (videoContext == null || !videoContext.a((View) this)) {
            return;
        }
        this.f422f.a(iVideoEngineFactory2);
    }

    public void setPlayEntity(PlayEntity playEntity) {
        a(playEntity, false);
    }

    public void a(PlayEntity playEntity, boolean z) {
        c j;
        this.b = playEntity;
        if (playEntity != null) {
            this.c = playEntity.getPlaySettings();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("setPlayEntity this.hash:");
        sb.append(hashCode());
        sb.append(" vid:");
        sb.append(playEntity != null ? playEntity.getVideoId() : "null");
        VideoLogger.d("SimpleMediaView", sb.toString());
        if (z) {
            c cVar = this.f420d;
            if (cVar != null) {
                cVar.setPlayEntity(playEntity);
                return;
            }
            VideoContext videoContext = this.f422f;
            if (videoContext == null || !videoContext.a((View) this) || (j = this.f422f.j()) == null) {
                return;
            }
            j.setPlayEntity(playEntity);
        }
    }

    public PlayEntity getPlayEntity() {
        return this.b;
    }

    public void f() {
        if (this.b == null) {
            VideoLogger.e("SimpleMediaView", "setPlayEntity first before play");
            return;
        }
        if (this.f420d != null) {
            u();
            return;
        }
        VideoContext videoContext = this.f422f;
        if (videoContext != null && videoContext.a((View) this)) {
            c j = this.f422f.j();
            if (j != null) {
                j.setPlayEntity(this.b);
                this.f422f.m();
                return;
            }
            return;
        }
        t();
    }

    private void t() {
        b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        u();
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        VideoLogger.d("SimpleMediaView", "setLayoutParams:" + layoutParams.width + "*" + layoutParams.height);
        Trace createTrace = Trace.createTrace("SMVSetLayoutParams", PathID.TEXTURE_SIZE, 3);
        if (createTrace != null) {
            createTrace.addData(DBDefinition.SEGMENT_INFO, "width:" + layoutParams.width + "  height:" + layoutParams.height);
            LogTracer.INS.addTrace(this.f422f.i(), createTrace);
        }
        if (a) {
            VideoLogger.stackTrace("SimpleMediaView", Thread.currentThread().getStackTrace());
        }
    }

    private void u() {
        VideoContext videoContext = this.f422f;
        if (videoContext != null) {
            videoContext.a(this);
        }
        v();
        this.f420d.setCanPlayBackground(this.t);
        this.f420d.play();
    }

    private void v() {
        this.f420d.setPlayEntity(this.b);
        this.f420d.observeLifeCycle(this.j);
        IVideoPlayConfiger iVideoPlayConfiger = this.k;
        if (iVideoPlayConfiger != null) {
            this.f420d.setVideoPlayConfiger(iVideoPlayConfiger);
        }
        ISurfaceViewConfiger iSurfaceViewConfiger = this.l;
        if (iSurfaceViewConfiger != null) {
            this.f420d.setSurfaceViewConfiger(iSurfaceViewConfiger);
        }
        this.f420d.setUseActiveLayers(this.H);
        this.f420d.setDeactiveLayerWhenRelease(this.I);
        this.f420d.setVideoMethodOpt(this.K);
        this.f420d.setUseBlackCover(this.q);
        this.f420d.setHideHostWhenRelease(this.r);
        this.f420d.setVideoEngineFactory(this.p);
        this.f420d.setPlayUrlConstructor(this.n);
        this.f420d.setTtvNetClient(this.m);
        this.f420d.setTryToInterceptPlay(this.s);
        this.f420d.setPlayBackParams(this.C);
        this.f420d.setAsyncPosition(this.D);
        this.f420d.setAsyncRelease(this.E);
        this.f420d.setLayerEventListener(this.J);
    }

    public void setUseBlackCover(boolean z) {
        this.q = z;
        c cVar = this.f420d;
        if (cVar != null) {
            cVar.setUseBlackCover(z);
            return;
        }
        VideoContext videoContext = this.f422f;
        if (videoContext == null || !videoContext.a((View) this)) {
            return;
        }
        this.f422f.l(z);
    }

    public void setHideHostWhenRelease(boolean z) {
        this.r = z;
        c cVar = this.f420d;
        if (cVar != null) {
            cVar.setHideHostWhenRelease(z);
            return;
        }
        VideoContext videoContext = this.f422f;
        if (videoContext == null || !videoContext.a((View) this)) {
            return;
        }
        this.f422f.m(z);
    }

    public boolean g() {
        return this.f423g;
    }

    public boolean h() {
        c cVar = this.f420d;
        if (cVar != null) {
            return cVar.isPlaying();
        }
        VideoContext videoContext = this.f422f;
        if (videoContext == null || !videoContext.a((View) this)) {
            return false;
        }
        return this.f422f.o();
    }

    private void w() {
        if (this.f422f == null) {
            this.f422f = VideoContext.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        }
    }

    public void i() {
        c cVar = this.f420d;
        if (cVar != null) {
            cVar.pause();
            return;
        }
        VideoContext videoContext = this.f422f;
        if (videoContext == null || !videoContext.a((View) this)) {
            return;
        }
        this.f422f.w();
    }

    public int getDuration() {
        c cVar = this.f420d;
        if (cVar != null) {
            return cVar.getDuration();
        }
        VideoContext videoContext = this.f422f;
        if (videoContext == null || !videoContext.a((View) this)) {
            return 0;
        }
        return this.f422f.t();
    }

    public int getCurrentPosition() {
        return a(this.D);
    }

    public int a(boolean z) {
        c cVar = this.f420d;
        if (cVar != null) {
            return cVar.getCurrentPosition(z);
        }
        VideoContext videoContext = this.f422f;
        if (videoContext == null || !videoContext.a((View) this)) {
            return 0;
        }
        return this.f422f.g(z);
    }

    public void setMute(boolean z) {
        this.c.setMute(z);
        c cVar = this.f420d;
        if (cVar != null) {
            cVar.setMute(z);
            return;
        }
        VideoContext videoContext = this.f422f;
        if (videoContext == null || !videoContext.a((View) this)) {
            return;
        }
        this.f422f.c(z);
    }

    public void setLoop(boolean z) {
        this.c.setLoop(z);
        c cVar = this.f420d;
        if (cVar != null) {
            cVar.setLoop(z);
            return;
        }
        VideoContext videoContext = this.f422f;
        if (videoContext == null || !videoContext.a((View) this)) {
            return;
        }
        this.f422f.d(z);
    }

    public void setAsyncPosition(boolean z) {
        this.D = z;
        c cVar = this.f420d;
        if (cVar != null) {
            cVar.setAsyncPosition(z);
            return;
        }
        VideoContext videoContext = this.f422f;
        if (videoContext == null || !videoContext.a((View) this)) {
            return;
        }
        this.f422f.e(z);
    }

    public void setAsyncRelease(boolean z) {
        this.E = z;
        c cVar = this.f420d;
        if (cVar != null) {
            cVar.setAsyncRelease(z);
            return;
        }
        VideoContext videoContext = this.f422f;
        if (videoContext == null || !videoContext.a((View) this)) {
            return;
        }
        this.f422f.f(z);
    }

    public void setPlayBackParams(PlaybackParams playbackParams) {
        this.C = playbackParams;
        c cVar = this.f420d;
        if (cVar != null) {
            cVar.setPlayBackParams(playbackParams);
            return;
        }
        VideoContext videoContext = this.f422f;
        if (videoContext == null || !videoContext.a((View) this)) {
            return;
        }
        this.f422f.a(playbackParams);
    }

    public void setStartTime(int i) {
        c cVar = this.f420d;
        if (cVar != null) {
            cVar.setStartTime(i);
            return;
        }
        VideoContext videoContext = this.f422f;
        if (videoContext == null || !videoContext.a((View) this)) {
            return;
        }
        this.f422f.a(i);
    }

    public PlaybackParams getPlayBackParams() {
        c cVar = this.f420d;
        if (cVar != null) {
            return cVar.getPlayBackParams();
        }
        VideoContext videoContext = this.f422f;
        if (videoContext != null && videoContext.a((View) this)) {
            return this.f422f.h();
        }
        return this.C;
    }

    public int getWatchedDuration() {
        c cVar = this.f420d;
        if (cVar != null) {
            return cVar.getWatchedDuration();
        }
        VideoContext videoContext = this.f422f;
        if (videoContext == null || !videoContext.a((View) this)) {
            return 0;
        }
        return this.f422f.u();
    }

    public boolean j() {
        c cVar = this.f420d;
        if (cVar != null) {
            return cVar.isPaused();
        }
        VideoContext videoContext = this.f422f;
        if (videoContext == null || !videoContext.a((View) this)) {
            return false;
        }
        return this.f422f.x();
    }

    public void k() {
        c cVar = this.f420d;
        if (cVar != null && cVar.getParent() == this) {
            this.f420d.release();
            return;
        }
        VideoContext videoContext = this.f422f;
        if (videoContext == null || !videoContext.a((View) this)) {
            return;
        }
        this.f422f.l();
    }

    public boolean l() {
        c cVar = this.f420d;
        if (cVar != null) {
            return cVar.isReleased();
        }
        VideoContext videoContext = this.f422f;
        if (videoContext == null || !videoContext.a((View) this)) {
            return true;
        }
        return this.f422f.q();
    }

    public void a(long j) {
        c cVar = this.f420d;
        if (cVar != null) {
            cVar.seekTo(j);
            return;
        }
        VideoContext videoContext = this.f422f;
        if (videoContext == null || !videoContext.a((View) this)) {
            return;
        }
        this.f422f.a(j);
    }

    public VideoStateInquirer getVideoStateInquirer() {
        c cVar = this.f420d;
        if (cVar != null) {
            return cVar.getVideoStateInquirer();
        }
        VideoContext videoContext = this.f422f;
        if (videoContext == null || !videoContext.a((View) this)) {
            return null;
        }
        return this.f422f.v();
    }

    public void setTtvNetClient(TTVNetClient tTVNetClient) {
        TTVNetClient tTVNetClient2 = (TTVNetClient) ZeusTransformUtils.wrapperContextForParams(tTVNetClient, TTVNetClient.class, "com.byted.broadcast.lite");
        this.m = tTVNetClient2;
        c cVar = this.f420d;
        if (cVar != null) {
            cVar.setTtvNetClient(tTVNetClient2);
        }
    }

    public void setReleaseEngineEnabled(boolean z) {
        c cVar = this.f420d;
        if (cVar != null) {
            cVar.setReleaseEngineEnabled(z);
            return;
        }
        VideoContext videoContext = this.f422f;
        if (videoContext == null || !videoContext.a((View) this)) {
            return;
        }
        this.f422f.j(z);
    }

    public TTVideoEngine getVideoEngine() {
        c cVar = this.f420d;
        if (cVar != null) {
            return cVar.getVideoEngine();
        }
        VideoContext videoContext = this.f422f;
        if (videoContext == null || !videoContext.a((View) this)) {
            return null;
        }
        return this.f422f.getVideoEngine();
    }

    public boolean m() {
        VideoContext videoContext = this.f422f;
        return videoContext != null && videoContext.a((View) this) && this.f422f.isFullScreen();
    }

    public void setTextureLayout(int i) {
        a(i, (VideoViewAnimator) null);
    }

    public void a(int i, VideoViewAnimator videoViewAnimator) {
        this.c.setTextureLayout(i);
        c cVar = this.f420d;
        if (cVar != null) {
            cVar.setTextureLayout(i, videoViewAnimator);
            return;
        }
        VideoContext videoContext = this.f422f;
        if (videoContext == null || !videoContext.a((View) this)) {
            return;
        }
        this.f422f.a(i, videoViewAnimator);
    }

    public void setZoomingEnabled(boolean z) {
        c cVar = this.f420d;
        if (cVar != null) {
            cVar.setZoomingEnabled(z);
            return;
        }
        VideoContext videoContext = this.f422f;
        if (videoContext == null || !videoContext.a((View) this)) {
            return;
        }
        this.f422f.k(z);
    }

    public void setRenderMode(int i) {
        this.c.setRenderMode(i);
        c cVar = this.f420d;
        if (cVar != null) {
            cVar.setRenderMode(i);
            return;
        }
        VideoContext videoContext = this.f422f;
        if (videoContext == null || !videoContext.a((View) this)) {
            return;
        }
        this.f422f.b(i);
    }

    public void setVideoPlayConfiger(IVideoPlayConfiger iVideoPlayConfiger) {
        IVideoPlayConfiger iVideoPlayConfiger2 = (IVideoPlayConfiger) ZeusTransformUtils.wrapperContextForParams(iVideoPlayConfiger, IVideoPlayConfiger.class, "com.byted.broadcast.lite");
        this.k = iVideoPlayConfiger2;
        c cVar = this.f420d;
        if (cVar != null) {
            cVar.setVideoPlayConfiger(iVideoPlayConfiger2);
        }
    }

    public void setSurfaceViewConfiger(ISurfaceViewConfiger iSurfaceViewConfiger) {
        this.l = (ISurfaceViewConfiger) ZeusTransformUtils.wrapperContextForParams(iSurfaceViewConfiger, ISurfaceViewConfiger.class, "com.byted.broadcast.lite");
        c cVar = this.f420d;
        if (cVar != null) {
            cVar.setVideoPlayConfiger(this.k);
        }
    }

    public IVideoPlayConfiger getVideoPlayConfiger() {
        return this.k;
    }

    public void setPlayUrlConstructor(IPlayUrlConstructor iPlayUrlConstructor) {
        IPlayUrlConstructor iPlayUrlConstructor2 = (IPlayUrlConstructor) ZeusTransformUtils.wrapperContextForParams(iPlayUrlConstructor, IPlayUrlConstructor.class, "com.byted.broadcast.lite");
        this.n = iPlayUrlConstructor2;
        c cVar = this.f420d;
        if (cVar != null) {
            cVar.setPlayUrlConstructor(iPlayUrlConstructor2);
        }
    }

    public void n() {
        c cVar = this.f420d;
        if (cVar != null) {
            cVar.a();
        }
    }

    public void o() {
        c cVar = this.f420d;
        if (cVar != null) {
            cVar.b();
            return;
        }
        VideoContext videoContext = this.f422f;
        if (videoContext == null || !videoContext.a((View) this)) {
            return;
        }
        this.f422f.d();
    }

    public com.ss.android.videoshop.api.a getAttachListener() {
        return this.h;
    }

    public void setAttachListener(com.ss.android.videoshop.api.a aVar) {
        this.h = (com.ss.android.videoshop.api.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.ss.android.videoshop.api.a.class, "com.byted.broadcast.lite");
    }

    public Lifecycle getObservedLifecycle() {
        return this.j;
    }

    public void a(IVideoPlayListener iVideoPlayListener) {
        IVideoPlayListener iVideoPlayListener2 = (IVideoPlayListener) ZeusTransformUtils.wrapperContextForParams(iVideoPlayListener, IVideoPlayListener.class, "com.byted.broadcast.lite");
        VideoContext videoContext = this.f422f;
        if (videoContext != null) {
            videoContext.a(iVideoPlayListener2);
        }
    }

    public c getLayerHostMediaLayout() {
        c cVar = this.f420d;
        if (cVar != null) {
            return cVar;
        }
        VideoContext videoContext = this.f422f;
        if (videoContext == null || !videoContext.a((View) this)) {
            return null;
        }
        return this.f422f.j();
    }

    public void setTryToInterceptPlay(boolean z) {
        this.s = z;
        c cVar = this.f420d;
        if (cVar != null) {
            cVar.setTryToInterceptPlay(z);
            return;
        }
        VideoContext videoContext = this.f422f;
        if (videoContext == null || !videoContext.a((View) this)) {
            return;
        }
        this.f422f.i(z);
    }

    @Deprecated
    public Bitmap getVideoFrame() {
        c cVar = this.f420d;
        if (cVar != null) {
            return cVar.getVideoFrame();
        }
        VideoContext videoContext = this.f422f;
        if (videoContext == null || !videoContext.a((View) this)) {
            return null;
        }
        return this.f422f.A();
    }

    public float getRadius() {
        return this.x;
    }

    public void setRadius(float f2) {
        if (f2 <= 0.0f || this.x == f2) {
            return;
        }
        this.x = f2;
        if (Build.VERSION.SDK_INT < 21) {
            this.A.a(f2);
        } else {
            if (!getClipToOutline()) {
                setOutlineProvider(this.B);
                setClipToOutline(true);
            }
            this.B.a(f2);
        }
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SimpleMediaView.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class a extends ViewOutlineProvider {
        private float a;

        private a() {
        }

        void a(float f2) {
            this.a = f2;
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), Math.min((Math.min(view.getWidth(), view.getHeight()) / 2) + 1, this.a));
        }
    }
}

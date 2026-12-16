package com.ss.android.videoshop.mediaview;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.PixelCopy;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.videoshop.api.IVideoContext;
import com.ss.android.videoshop.api.IVideoPlayListener;
import com.ss.android.videoshop.api.VideoShop;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.b.i;
import com.ss.android.videoshop.b.j;
import com.ss.android.videoshop.b.k;
import com.ss.android.videoshop.b.l;
import com.ss.android.videoshop.b.n;
import com.ss.android.videoshop.b.o;
import com.ss.android.videoshop.b.p;
import com.ss.android.videoshop.b.q;
import com.ss.android.videoshop.b.r;
import com.ss.android.videoshop.context.VideoContext;
import com.ss.android.videoshop.controller.IVideoController;
import com.ss.android.videoshop.controller.VideoSnapshotInfo;
import com.ss.android.videoshop.e.a.c;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.android.videoshop.log.VideoLogger;
import com.ss.android.videoshop.log.VideoTraceState;
import com.ss.android.videoshop.log.VideoTracer;
import com.ss.android.videoshop.log.tracer.LogTracer;
import com.ss.android.videoshop.log.tracer.PathID;
import com.ss.android.videoshop.log.tracer.Trace;
import com.ss.android.videoshop.mediaview.VideoPatchLayout;
import com.ss.android.videoshop.utils.VideoCommonUtils;
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttm.player.PlaybackParams;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.VideoEngineInfos;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;
import com.ss.ttvideoengine.utils.Error;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: LayerHostMediaLayout.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class c extends VideoPatchLayout implements c.a {
    private com.ss.android.videoshop.e.a.c a;
    private RelativeLayout b;
    private RelativeLayout c;

    /* renamed from: d, reason: collision with root package name */
    private o f416d;

    /* renamed from: e, reason: collision with root package name */
    private final com.ss.android.videoshop.b.c f417e;

    /* renamed from: f, reason: collision with root package name */
    private d f418f;

    /* renamed from: g, reason: collision with root package name */
    private List<VideoPatchLayout> f419g;
    private boolean h;
    private VideoContext i;

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.b
    public void onPreFullScreen(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, IVideoContext iVideoContext, boolean z, int i, boolean z2, boolean z3) {
    }

    static /* synthetic */ List a(c cVar, List list) {
        List<VideoPatchLayout> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        cVar.f419g = list2;
        return list2;
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout
    public /* synthetic */ IVideoContext getVideoContext(Context context) {
        return a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
    }

    public c(Context context) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
        this.f416d = new o();
        this.f417e = new com.ss.android.videoshop.b.c(0);
        this.h = true;
    }

    public void setParentView(d dVar) {
        this.f418f = dVar;
    }

    public d getParentView() {
        d dVar = this.f418f;
        if (dVar != null && dVar == getParent()) {
            return this.f418f;
        }
        if (ZeusTransformUtils.instanceOf(getParent(), d.class)) {
            this.f418f = (d) ZeusTransformUtils.preCheckCast(getParent(), d.class, "com.byted.broadcast.lite");
        }
        return this.f418f;
    }

    public com.ss.android.videoshop.e.a.c getLayerHost() {
        return this.a;
    }

    public VideoContext a(Context context) {
        return VideoContext.a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout
    public void initView(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        super.initView(context2);
        this.i = a(context2);
        RelativeLayout relativeLayout = new RelativeLayout(context2);
        this.b = relativeLayout;
        addView(relativeLayout, new FrameLayout.LayoutParams(-1, -1));
        RelativeLayout relativeLayout2 = new RelativeLayout(context2);
        this.c = relativeLayout2;
        addView(relativeLayout2, new FrameLayout.LayoutParams(-1, -1));
        com.ss.android.videoshop.e.a.c cVar = new com.ss.android.videoshop.e.a.c();
        this.a = cVar;
        cVar.a(this);
        this.b.setOnTouchListener(new View.OnTouchListener() { // from class: com.ss.android.videoshop.mediaview.c.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (c.this.videoController == null || !c.this.videoController.isVideoPlayCompleted()) {
                    if (!c.this.a.a(new q(motionEvent))) {
                        int action = motionEvent.getAction();
                        if (action == 0) {
                            c.this.f();
                            if (!c.this.e()) {
                                c.this.g();
                            }
                        } else if (action == 1) {
                            c.this.g();
                        }
                    }
                    return c.this.e();
                }
                return c.this.e();
            }
        });
        UIUtils.setViewVisibility(this.b, 8);
        this.b.setOnHierarchyChangeListener(new ViewGroup.OnHierarchyChangeListener() { // from class: com.ss.android.videoshop.mediaview.c.2
            @Override // android.view.ViewGroup.OnHierarchyChangeListener
            public void onChildViewAdded(View view, View view2) {
                if (view == c.this.b) {
                    if (c.this.f419g == null) {
                        c.a(c.this, (List) new ArrayList());
                    }
                    Iterator it = c.this.a(view2).iterator();
                    while (it.hasNext()) {
                        VideoPatchLayout videoPatchLayout = (VideoPatchLayout) ZeusTransformUtils.preCheckCast(it.next(), VideoPatchLayout.class, "com.byted.broadcast.lite");
                        if (!c.this.f419g.contains(videoPatchLayout)) {
                            c.this.f419g.add(videoPatchLayout);
                        }
                    }
                }
            }

            @Override // android.view.ViewGroup.OnHierarchyChangeListener
            public void onChildViewRemoved(View view, View view2) {
                if (view == c.this.b) {
                    if (c.this.f419g == null) {
                        c.a(c.this, (List) new ArrayList());
                    }
                    Iterator it = c.this.a(view2).iterator();
                    while (it.hasNext()) {
                        c.this.f419g.remove((VideoPatchLayout) ZeusTransformUtils.preCheckCast(it.next(), VideoPatchLayout.class, "com.byted.broadcast.lite"));
                    }
                }
            }
        });
    }

    public void setUseActiveLayers(boolean z) {
        com.ss.android.videoshop.e.a.c cVar = this.a;
        if (cVar != null) {
            cVar.a(z);
        }
    }

    public boolean getUseActiveLayers() {
        com.ss.android.videoshop.e.a.c cVar = this.a;
        return cVar != null && cVar.b();
    }

    public void setDeactiveLayerWhenRelease(boolean z) {
        com.ss.android.videoshop.e.a.c cVar = this.a;
        if (cVar != null) {
            cVar.b(z);
        }
    }

    public boolean getDeactiveLayerWhenRelease() {
        com.ss.android.videoshop.e.a.c cVar = this.a;
        return cVar != null && cVar.c();
    }

    public com.ss.android.videoshop.e.a.e getLayerEventListener() {
        com.ss.android.videoshop.e.a.c cVar = this.a;
        if (cVar != null) {
            return cVar.d();
        }
        return null;
    }

    public void setLayerEventListener(com.ss.android.videoshop.e.a.e eVar) {
        com.ss.android.videoshop.e.a.e eVar2 = (com.ss.android.videoshop.e.a.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.ss.android.videoshop.e.a.e.class, "com.byted.broadcast.lite");
        com.ss.android.videoshop.e.a.c cVar = this.a;
        if (cVar != null) {
            cVar.a(eVar2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<VideoPatchLayout> a(View view) {
        ArrayList arrayList = new ArrayList();
        a(view, arrayList);
        return arrayList;
    }

    public void setLayerRootOnTouchListener(View.OnTouchListener onTouchListener) {
        View.OnTouchListener onTouchListener2 = (View.OnTouchListener) ZeusTransformUtils.wrapperContextForParams(onTouchListener, View.OnTouchListener.class, "com.byted.broadcast.lite");
        RelativeLayout relativeLayout = this.b;
        if (relativeLayout == null || onTouchListener2 == null) {
            return;
        }
        relativeLayout.setOnTouchListener(onTouchListener2);
    }

    private void a(View view, List<VideoPatchLayout> list) {
        List<VideoPatchLayout> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(view, ViewGroup.class)) {
            ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, "com.byted.broadcast.lite");
            if (viewGroup.getChildCount() > 0) {
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if (ZeusTransformUtils.instanceOf(childAt, VideoPatchLayout.class)) {
                        if (!list2.contains(childAt)) {
                            list2.add((VideoPatchLayout) ZeusTransformUtils.preCheckCast(childAt, VideoPatchLayout.class, "com.byted.broadcast.lite"));
                        }
                    } else if (ZeusTransformUtils.instanceOf(childAt, ViewGroup.class)) {
                        a(childAt, list2);
                    }
                }
            }
        }
    }

    public void setHideHostWhenRelease(boolean z) {
        this.h = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean e() {
        VideoContext videoContext = this.i;
        return videoContext != null && videoContext.isFullScreen();
    }

    public PlayEntity getBindPlayEntity() {
        d dVar = this.f418f;
        if (dVar != null) {
            return dVar.getPlayEntity();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        this.a.a(new com.ss.android.videoshop.b.d(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_EFFECT_THRESHOLD));
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout
    public void play() {
        if (this.playEntity == null) {
            VideoLogger.e("LayerHostMediaLayout", "playEntity can't be null when play");
            return;
        }
        VideoTracer.INS.trace(this.playEntity, VideoTraceState.LAYER_HOST_PLAY, null, null, getVideoStateInquirer());
        this.shouldPlay = true;
        if (!this.i.c(this.playEntity)) {
            VideoCommonUtils.setBusinessInfo(this.i.i(), "release_reason", "play_next");
            this.i.l();
        }
        releaseLastVideo();
        VideoTracer.INS.trace(this.playEntity, VideoTraceState.LAYER_HOST_RELEASE_LAST, null, null, getVideoStateInquirer());
        if (!this.videoController.isPlayed()) {
            setTextureLayout(this.playSettings.getTextureLayout());
        }
        setRenderMode(this.playSettings.getRenderMode());
        if (VideoShop.onlyHDRUseSurfaceView) {
            initVideoViewIfNeeded();
        }
        this.i.b(this);
        this.i.a(this.playEntity.getPlaySettings());
        UIUtils.setViewVisibility(this, 0);
        UIUtils.setViewVisibility(this.b, 0);
        UIUtils.setViewVisibility(this.mVideoViewContainer.getVideoContainer(), 0);
        playInternal();
        UIUtils.setViewVisibility(this.b, 0);
        UIUtils.setViewVisibility(this.mVideoViewContainer.getVideoContainer(), 0);
        this.i.h(this.playEntity.isPortrait());
        this.i.a(this.playEntity.isRotateToFullScreenEnable());
        this.i.e();
    }

    public void setCanPlayBackground(boolean z) {
        this.canPlayBackground = z;
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout
    public void release() {
        VideoContext videoContext;
        if (!isExecutingActionsEmpty()) {
            h();
        }
        if (isUseSurfaceView() && (videoContext = this.i) != null && !videoContext.isFullScreen()) {
            dismissVideoViewDelay();
            clearBlackBackgroundIfUseSurfaceView();
        }
        super.release();
    }

    public void a() {
        VideoContext videoContext = this.i;
        if (videoContext != null) {
            videoContext.c();
        }
    }

    public void b() {
        VideoContext videoContext = this.i;
        if (videoContext != null) {
            videoContext.d();
        }
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout
    public void releaseLastVideo() {
        super.releaseLastVideo();
        IVideoController a = this.i.a(this.playEntity);
        if (a != null) {
            this.videoController = a;
            if (this.playEntity != null) {
                VideoLogger.d("LayerHostMediaLayout", "1 retrieve prepared controller vid:" + this.playEntity.getVideoId() + " title:" + this.playEntity.getTitle());
            }
            if (isUseSurfaceView()) {
                updateVideoSize(this.videoController.getCurrentVideoInfo());
            } else {
                TextureVideoView b = this.i.b(this.playEntity);
                if (ZeusTransformUtils.instanceOf(this.mVideoViewContainer, TextureContainerLayout.class) && b != null) {
                    TextureContainerLayout textureContainerLayout = (TextureContainerLayout) ZeusTransformUtils.preCheckCast(this.mVideoViewContainer, TextureContainerLayout.class, "com.byted.broadcast.lite");
                    textureContainerLayout.switchTextureVideoView(b);
                    this.mVideoView = textureContainerLayout.getTextureVideoView();
                    this.mVideoView.setSurfaceCallback(this);
                    updateVideoSize(this.videoController.getCurrentVideoInfo());
                }
            }
            LogTracer.INS.addTrace(this.playEntity, Trace.createTrace("RetrieveVC", PathID.PLAY, 6));
            this.videoController.setPlayEntity(this.playEntity);
        }
    }

    public RelativeLayout getLayerRoot() {
        return this.b;
    }

    public List<VideoPatchLayout> getVideoPatchLayouts() {
        return this.f419g;
    }

    public boolean c() {
        List<VideoPatchLayout> list = this.f419g;
        if (list != null) {
            Iterator<VideoPatchLayout> it = list.iterator();
            boolean z = false;
            while (it.hasNext()) {
                z = z || ((VideoPatchLayout) ZeusTransformUtils.preCheckCast(it.next(), VideoPatchLayout.class, "com.byted.broadcast.lite")).isPlaying();
                if (z) {
                    return true;
                }
            }
        }
        return false;
    }

    public void setKeepPosition(boolean z) {
        this.playSettings.setKeepPosition(z);
    }

    public VideoPatchLayout getPlayingVideoPatch() {
        List<VideoPatchLayout> list = this.f419g;
        if (list == null) {
            return null;
        }
        Iterator<VideoPatchLayout> it = list.iterator();
        while (it.hasNext()) {
            VideoPatchLayout videoPatchLayout = (VideoPatchLayout) ZeusTransformUtils.preCheckCast(it.next(), VideoPatchLayout.class, "com.byted.broadcast.lite");
            if (videoPatchLayout.isPlaying()) {
                return videoPatchLayout;
            }
        }
        return null;
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout
    public void pause() {
        super.pause();
        this.i.a(hashCode(), false);
    }

    private PlaybackParams getPlaybackParams() {
        VideoStateInquirer videoStateInquirer = getVideoStateInquirer();
        PlaybackParams playbackParams = videoStateInquirer != null ? videoStateInquirer.getPlaybackParams() : null;
        return playbackParams == null ? new PlaybackParams() : playbackParams;
    }

    public boolean a(k kVar) {
        k kVar2 = (k) ZeusTransformUtils.wrapperContextForParams(kVar, k.class, "com.byted.broadcast.lite");
        if (kVar2 != null) {
            return this.a.a(kVar2);
        }
        return false;
    }

    public boolean d() {
        return this.a.a(new com.ss.android.videoshop.b.d(MediaPlayer.MEDIA_PLAYER_OPTION_GET_PLAY_PREPARED_TIME));
    }

    public void a(Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        if (!this.i.q() && isUseSurfaceView()) {
            a(new VideoPatchLayout.CaptureSurfaceFrameCallback(this, runnable2) { // from class: com.ss.android.videoshop.mediaview.c.3
                final /* synthetic */ Runnable a;
                final /* synthetic */ c b;

                {
                    Runnable runnable3 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable2, Runnable.class, "com.byted.broadcast.lite");
                    this.b = this;
                    this.a = runnable3;
                }

                @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout.CaptureSurfaceFrameCallback
                public void captureFinish() {
                    this.a.run();
                }
            });
        } else {
            runnable2.run();
        }
    }

    private void a(VideoPatchLayout.CaptureSurfaceFrameCallback captureSurfaceFrameCallback) {
        VideoPatchLayout.CaptureSurfaceFrameCallback captureSurfaceFrameCallback2 = (VideoPatchLayout.CaptureSurfaceFrameCallback) ZeusTransformUtils.wrapperContextForParams(captureSurfaceFrameCallback, VideoPatchLayout.CaptureSurfaceFrameCallback.class, "com.byted.broadcast.lite");
        if (Build.VERSION.SDK_INT >= 24) {
            if (this.mVideoView.getSurface() == null || !this.mVideoView.getSurface().isValid()) {
                if (captureSurfaceFrameCallback2 != null) {
                    captureSurfaceFrameCallback2.captureFinish();
                    return;
                }
                return;
            }
            Pair<Integer, Integer> a = a(this.mVideoView == null ? 0 : this.mVideoView.getWidth(), this.mVideoView != null ? this.mVideoView.getHeight() : 0);
            if (((Integer) ZeusTransformUtils.preCheckCast(a.first, Integer.class, "com.byted.broadcast.lite")).intValue() == 0 || ((Integer) ZeusTransformUtils.preCheckCast(a.second, Integer.class, "com.byted.broadcast.lite")).intValue() == 0) {
                if (captureSurfaceFrameCallback2 != null) {
                    captureSurfaceFrameCallback2.captureFinish();
                    return;
                }
                return;
            }
            Bitmap createBitmap = Bitmap.createBitmap(((Integer) ZeusTransformUtils.preCheckCast(a.first, Integer.class, "com.byted.broadcast.lite")).intValue(), ((Integer) ZeusTransformUtils.preCheckCast(a.second, Integer.class, "com.byted.broadcast.lite")).intValue(), Bitmap.Config.ARGB_8888);
            VideoLogger.d("LayerHostMediaLayout", "capture surface view bitmap size = 【" + a.first + " * " + a.second + "】");
            PixelCopy.request(this.mVideoView.getSurface(), createBitmap, new PixelCopy.OnPixelCopyFinishedListener(this, createBitmap, captureSurfaceFrameCallback2) { // from class: com.ss.android.videoshop.mediaview.c.4
                final /* synthetic */ Bitmap a;
                final /* synthetic */ VideoPatchLayout.CaptureSurfaceFrameCallback b;
                final /* synthetic */ c c;

                {
                    VideoPatchLayout.CaptureSurfaceFrameCallback captureSurfaceFrameCallback3 = (VideoPatchLayout.CaptureSurfaceFrameCallback) ZeusTransformUtils.wrapperContextForParams(captureSurfaceFrameCallback2, VideoPatchLayout.CaptureSurfaceFrameCallback.class, "com.byted.broadcast.lite");
                    this.c = this;
                    this.b = captureSurfaceFrameCallback3;
                }

                @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                public void onPixelCopyFinished(int i) {
                    VideoLogger.d("LayerHostMediaLayout", "display surface capture view mVideoViewContainer = " + this.c.mVideoViewContainer);
                    this.c.mVideoViewContainer.displayCaptureFrame(this.a);
                    VideoPatchLayout.CaptureSurfaceFrameCallback captureSurfaceFrameCallback3 = this.b;
                    if (captureSurfaceFrameCallback3 != null) {
                        captureSurfaceFrameCallback3.captureFinish();
                    }
                }
            }, getHandler());
            return;
        }
        this.mVideoViewContainer.displayCaptureFrame(this.videoController.captureVideoCurrentFrame());
        if (captureSurfaceFrameCallback2 != null) {
            captureSurfaceFrameCallback2.captureFinish();
        }
    }

    private Pair<Integer, Integer> a(int i, int i2) {
        if (i == 0 || i2 == 0) {
            return new Pair<>(0, 0);
        }
        int i3 = MediaPlayer.MEDIA_PLAYER_OPTION_SET_SESSIONID;
        int i4 = i > i2 ? MediaPlayer.MEDIA_PLAYER_OPTION_SET_SESSIONID : MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_HW_ERR_REASON;
        if (i > i2) {
            i3 = MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_HW_ERR_REASON;
        }
        while (i > i4) {
            i >>= 1;
            i2 >>= 1;
        }
        while (i2 > i3) {
            i >>= 1;
            i2 >>= 1;
        }
        return new Pair<>(Integer.valueOf(i), Integer.valueOf(i2));
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout
    public void setMute(boolean z) {
        super.setMute(z);
        if (z) {
            if (this.i.B()) {
                this.i.F();
                return;
            }
            return;
        }
        boolean z2 = true;
        if ((this.i.C() && this.i.s()) || (this.i.D() && this.i.x())) {
            z2 = false;
        }
        if (z2) {
            this.i.E();
        }
    }

    public ViewGroup getLayerRootContainer() {
        return this.b;
    }

    @Override // com.ss.android.videoshop.e.a.c.a
    public ViewGroup getLayerMainContainer() {
        return this.b;
    }

    public ViewGroup getLayerForePlayContainer() {
        return this.c;
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout
    public void registerVideoPlayListener(IVideoPlayListener iVideoPlayListener) {
        IVideoPlayListener iVideoPlayListener2 = (IVideoPlayListener) ZeusTransformUtils.wrapperContextForParams(iVideoPlayListener, IVideoPlayListener.class, "com.byted.broadcast.lite");
        VideoContext videoContext = this.i;
        if (videoContext != null) {
            videoContext.a(iVideoPlayListener2);
        }
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout
    public void unregisterVideoPlayListener(IVideoPlayListener iVideoPlayListener) {
        IVideoPlayListener iVideoPlayListener2 = (IVideoPlayListener) ZeusTransformUtils.wrapperContextForParams(iVideoPlayListener, IVideoPlayListener.class, "com.byted.broadcast.lite");
        VideoContext videoContext = this.i;
        if (videoContext != null) {
            videoContext.b(iVideoPlayListener2);
        }
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.e
    public void onProgressUpdate(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, int i2) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        super.onProgressUpdate(videoStateInquirer2, this.playEntity, i, i2);
        this.f416d.b(i2);
        this.f416d.a(i);
        this.a.a(this.f416d);
        VideoContext videoContext = this.i;
        if (videoContext == null || !videoContext.c(playEntity)) {
            return;
        }
        this.i.onProgressUpdate(videoStateInquirer2, playEntity, i, i2);
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.e
    public void onVideoSizeChanged(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, int i2) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        super.onVideoSizeChanged(videoStateInquirer2, this.playEntity, i, i2);
        VideoContext videoContext = this.i;
        if (videoContext == null || !videoContext.c(playEntity)) {
            return;
        }
        this.i.onVideoSizeChanged(videoStateInquirer2, playEntity, i, i2);
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.e
    public void onEngineInitPlay(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        super.onEngineInitPlay(videoStateInquirer2, playEntity);
        this.a.a(new com.ss.android.videoshop.b.d(100));
        VideoContext videoContext = this.i;
        if (videoContext == null || !videoContext.c(playEntity)) {
            return;
        }
        this.i.onEngineInitPlay(videoStateInquirer2, playEntity);
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.e
    public void onPrepare(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        this.a.a(new com.ss.android.videoshop.b.d(110));
        VideoContext videoContext = this.i;
        if (videoContext == null || !videoContext.c(playEntity)) {
            return;
        }
        this.i.onPrepare(videoStateInquirer2, playEntity);
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.e
    public void onPrepared(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        this.a.a(new com.ss.android.videoshop.b.d(111));
        VideoContext videoContext = this.i;
        if (videoContext == null || !videoContext.c(playEntity)) {
            return;
        }
        this.i.onPrepared(videoStateInquirer2, playEntity);
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.e
    public void onFirstPlayStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        super.onFirstPlayStart(videoStateInquirer2, playEntity);
        this.a.a(new com.ss.android.videoshop.b.d(122));
        VideoContext videoContext = this.i;
        if (videoContext == null || !videoContext.c(playEntity)) {
            return;
        }
        this.i.onFirstPlayStart(videoStateInquirer2, playEntity);
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.e
    public void onEnginePlayStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        super.onEnginePlayStart(videoStateInquirer2, playEntity, i);
        this.i.a(hashCode(), true);
        this.a.a(new com.ss.android.videoshop.b.d(104, Integer.valueOf(i)));
        VideoContext videoContext = this.i;
        if (videoContext != null && videoContext.c(playEntity)) {
            this.i.onEnginePlayStart(videoStateInquirer2, playEntity, i);
        }
        if (i == 1 || i == 6 || i == 4 || i == 5) {
            onFirstPlayStart(videoStateInquirer2, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.e
    public void onFetchVideoModel(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, boolean z) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        super.onFetchVideoModel(videoStateInquirer2, playEntity, z);
        this.a.a(new com.ss.android.videoshop.b.d(118));
        VideoContext videoContext = this.i;
        if (videoContext == null || !videoContext.c(playEntity)) {
            return;
        }
        this.i.onFetchVideoModel(videoStateInquirer2, playEntity, z);
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.e
    public void onPreRenderStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        super.onPreRenderStart(videoStateInquirer2, playEntity);
        VideoContext videoContext = this.i;
        if (videoContext == null || !videoContext.c(playEntity)) {
            return;
        }
        this.i.onPreRenderStart(videoStateInquirer2, playEntity);
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.e
    public void onRenderStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        super.onRenderStart(videoStateInquirer2, playEntity);
        this.a.a(new com.ss.android.videoshop.b.d(112));
        VideoContext videoContext = this.i;
        if (videoContext == null || !videoContext.c(playEntity)) {
            return;
        }
        this.i.onRenderStart(videoStateInquirer2, playEntity);
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.e
    public void onFrameDraw(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, Map map) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        super.onFrameDraw(videoStateInquirer2, playEntity, i, map2);
        this.a.a(new com.ss.android.videoshop.b.d(215, Integer.valueOf(i)));
        VideoContext videoContext = this.i;
        if (videoContext == null || !videoContext.c(playEntity)) {
            return;
        }
        this.i.onFrameDraw(videoStateInquirer2, playEntity, i, map2);
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.e
    public void onVideoPlay(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        this.a.a(new com.ss.android.videoshop.b.d(105));
        VideoContext videoContext = this.i;
        if (videoContext == null || !videoContext.c(playEntity)) {
            return;
        }
        this.i.onVideoPlay(videoStateInquirer2, playEntity);
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.e
    public void onVideoPause(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        this.a.a(new com.ss.android.videoshop.b.d(AVMDLDataLoader.KeyIsQuickGetCacheSize));
        VideoContext videoContext = this.i;
        if (videoContext == null || !videoContext.c(playEntity)) {
            return;
        }
        this.i.onVideoPause(videoStateInquirer2, playEntity);
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.e
    public void onPlaybackStateChanged(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        super.onPlaybackStateChanged(videoStateInquirer2, playEntity, i);
        VideoContext videoContext = this.i;
        if (videoContext == null || !videoContext.c(playEntity)) {
            return;
        }
        this.i.onPlaybackStateChanged(videoStateInquirer2, playEntity, i);
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.e
    public void onLoadStateChanged(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        super.onLoadStateChanged(videoStateInquirer2, playEntity, i);
        if (i == 3) {
            this.a.a(new com.ss.android.videoshop.b.d(116));
        }
        VideoContext videoContext = this.i;
        if (videoContext == null || !videoContext.c(playEntity)) {
            return;
        }
        this.i.onLoadStateChanged(videoStateInquirer2, playEntity, i);
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.e
    public void onBufferStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        this.a.a(new com.ss.android.videoshop.b.d(AVMDLDataLoader.KeyIsSetLiveListener));
        VideoContext videoContext = this.i;
        if (videoContext == null || !videoContext.c(playEntity)) {
            return;
        }
        this.i.onBufferStart(videoStateInquirer2, playEntity);
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.e
    public void onBufferCount(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        this.a.a(new com.ss.android.videoshop.b.d(121, Integer.valueOf(i)));
        VideoContext videoContext = this.i;
        if (videoContext == null || !videoContext.c(playEntity)) {
            return;
        }
        this.i.onBufferCount(videoStateInquirer2, playEntity, i);
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.e
    public void onBufferingUpdate(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        this.f417e.a(i);
        this.a.a(this.f417e);
        VideoContext videoContext = this.i;
        if (videoContext == null || !videoContext.c(playEntity)) {
            return;
        }
        this.i.onBufferingUpdate(videoStateInquirer2, playEntity, i);
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.e
    public void onBufferEnd(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        this.a.a(new com.ss.android.videoshop.b.d(109));
        VideoContext videoContext = this.i;
        if (videoContext == null || !videoContext.c(playEntity)) {
            return;
        }
        this.i.onBufferEnd(videoStateInquirer2, playEntity);
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.e
    public void onStreamChanged(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        this.a.a(new com.ss.android.videoshop.b.d(117, Integer.valueOf(i)));
        VideoContext videoContext = this.i;
        if (videoContext == null || !videoContext.c(playEntity)) {
            return;
        }
        this.i.onStreamChanged(videoStateInquirer2, playEntity, i);
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.e
    public void onVideoPreCompleted(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        VideoContext videoContext = this.i;
        if (videoContext == null || !videoContext.c(playEntity)) {
            return;
        }
        this.i.onVideoPreCompleted(videoStateInquirer2, playEntity);
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.e
    public void onVideoCompleted(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        super.onVideoCompleted(videoStateInquirer2, playEntity);
        if (videoStateInquirer2 == null || !videoStateInquirer2.isLoop()) {
            this.i.a(hashCode(), false);
        }
        this.a.a(new com.ss.android.videoshop.b.d(102));
        if (this.playSettings.isLoop()) {
            this.a.a(new com.ss.android.videoshop.b.d(114));
        }
        VideoContext videoContext = this.i;
        if (videoContext == null || !videoContext.c(playEntity)) {
            return;
        }
        this.i.onVideoCompleted(videoStateInquirer2, playEntity);
    }

    private void h() {
        if (this.h) {
            UIUtils.setViewVisibility(this.b, 8);
            UIUtils.setViewVisibility(this.mVideoViewContainer.getVideoContainer(), 8);
            UIUtils.setViewVisibility(this.c, 0);
        }
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.e
    public void onVideoPreRelease(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        h();
        super.onVideoPreRelease(videoStateInquirer2, playEntity);
        this.i.a(hashCode(), false);
        this.a.a(new n(playEntity));
        VideoContext videoContext = this.i;
        if (videoContext != null) {
            videoContext.onVideoPreRelease(videoStateInquirer2, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.e
    public void onVideoReleased(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        super.onVideoReleased(videoStateInquirer2, playEntity);
        this.a.a(new com.ss.android.videoshop.b.d(101));
        VideoContext videoContext = this.i;
        if (videoContext != null) {
            videoContext.onVideoReleased(videoStateInquirer2, playEntity);
            this.i.a(this);
        }
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.e
    public void onError(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, Error error) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Error error2 = (Error) ZeusTransformUtils.wrapperContextForParams(error, Error.class, "com.byted.broadcast.lite");
        super.onError(videoStateInquirer2, playEntity, error2);
        this.i.a(hashCode(), false);
        this.a.a(new com.ss.android.videoshop.b.d(113, error2));
        VideoContext videoContext = this.i;
        if (videoContext == null || !videoContext.c(playEntity)) {
            return;
        }
        this.i.onError(videoStateInquirer2, playEntity, error2);
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.e
    public void onResolutionChanged(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, Resolution resolution, boolean z) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Resolution resolution2 = (Resolution) ZeusTransformUtils.wrapperContextForParams(resolution, Resolution.class, "com.byted.broadcast.lite");
        this.a.a(new com.ss.android.videoshop.b.f(MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_SHORT_SEEK, resolution2, z));
        VideoContext videoContext = this.i;
        if (videoContext == null || !videoContext.c(playEntity)) {
            return;
        }
        this.i.onResolutionChanged(videoStateInquirer2, playEntity, resolution2, z);
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.e
    public void onResolutionChangedByQuality(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, String str, boolean z, boolean z2) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        this.a.a(new com.ss.android.videoshop.b.e(str, z, z2));
        VideoContext videoContext = this.i;
        if (videoContext == null || !videoContext.c(playEntity)) {
            return;
        }
        this.i.onResolutionChangedByQuality(videoStateInquirer2, playEntity, str, z, z2);
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.b
    public void onFullScreen(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, boolean z, int i, boolean z2, boolean z3) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        VideoContext videoContext = this.i;
        if (videoContext == null || !videoContext.c(playEntity)) {
            return;
        }
        this.i.onFullScreen(videoStateInquirer2, playEntity, z, i, z2, z3);
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.e
    public void onVideoStatusException(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        VideoContext videoContext = this.i;
        if (videoContext == null || !videoContext.c(playEntity)) {
            return;
        }
        this.i.onVideoStatusException(videoStateInquirer2, playEntity, i);
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.e
    public void onPreVideoSeek(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, long j) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        super.onPreVideoSeek(videoStateInquirer2, playEntity, j);
        VideoContext videoContext = this.i;
        if (videoContext == null || !videoContext.c(playEntity)) {
            return;
        }
        this.i.onPreVideoSeek(videoStateInquirer2, playEntity, j);
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.e
    public void onVideoSeekStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, long j) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        super.onVideoSeekStart(videoStateInquirer2, playEntity, j);
        this.a.a(new com.ss.android.videoshop.b.d(207, Long.valueOf(j)));
        VideoContext videoContext = this.i;
        if (videoContext == null || !videoContext.c(playEntity)) {
            return;
        }
        this.i.onVideoSeekStart(videoStateInquirer2, playEntity, j);
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.e
    public void onVideoSeekComplete(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, boolean z) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        p pVar = new p();
        pVar.a(videoStateInquirer2.getCurrentPosition());
        pVar.a(z);
        pVar.b(videoStateInquirer2.getDuration());
        this.a.a(pVar);
        VideoContext videoContext = this.i;
        if (videoContext == null || !videoContext.c(playEntity)) {
            return;
        }
        this.i.onVideoSeekComplete(videoStateInquirer2, playEntity, z);
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.e
    public void onRenderSeekComplete(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, boolean z) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        super.onRenderSeekComplete(videoStateInquirer2, playEntity, z);
        VideoContext videoContext = this.i;
        if (videoContext == null || !videoContext.c(playEntity)) {
            return;
        }
        this.i.onRenderSeekComplete(videoStateInquirer2, playEntity, z);
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.e
    public void onVideoReplay(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        super.onVideoReplay(videoStateInquirer2, playEntity);
        this.a.a(new com.ss.android.videoshop.b.d(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CHECK_INFO));
        VideoContext videoContext = this.i;
        if (videoContext == null || !videoContext.c(playEntity)) {
            return;
        }
        this.i.onVideoReplay(videoStateInquirer2, playEntity);
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.e
    public void onVideoRetry(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        super.onVideoRetry(videoStateInquirer2, playEntity);
        this.a.a(new com.ss.android.videoshop.b.d(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CHECK_INFO));
        VideoContext videoContext = this.i;
        if (videoContext == null || !videoContext.c(playEntity)) {
            return;
        }
        this.i.onVideoRetry(videoStateInquirer2, playEntity);
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.e
    public void onVideoStreamBitrateChanged(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, Resolution resolution, int i) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Resolution resolution2 = (Resolution) ZeusTransformUtils.wrapperContextForParams(resolution, Resolution.class, "com.byted.broadcast.lite");
        super.onVideoStreamBitrateChanged(videoStateInquirer2, playEntity, resolution2, i);
        this.a.a(new com.ss.android.videoshop.b.a(resolution2, i));
        VideoContext videoContext = this.i;
        if (videoContext == null || !videoContext.c(playEntity)) {
            return;
        }
        this.i.onVideoStreamBitrateChanged(videoStateInquirer2, playEntity, resolution2, i);
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout
    public void onFullScreen(boolean z, boolean z2) {
        super.onFullScreen(z, z2);
        this.a.a(new j(z, z2));
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.IVideoPlayConfiger
    public boolean interceptPlayWhenVideoInfoReady(VideoRef videoRef) {
        VideoRef videoRef2 = (VideoRef) ZeusTransformUtils.wrapperContextForParams(videoRef, VideoRef.class, "com.byted.broadcast.lite");
        return this.a.a(new r(videoRef2)) || super.interceptPlayWhenVideoInfoReady(videoRef2);
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.IVideoPlayConfiger
    public boolean interceptPlay(NetworkUtils.NetworkType networkType) {
        return this.a.a(new l(networkType)) || super.interceptPlay(networkType);
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.e
    public void onVideoEngineInfos(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, VideoEngineInfos videoEngineInfos) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        VideoEngineInfos videoEngineInfos2 = (VideoEngineInfos) ZeusTransformUtils.wrapperContextForParams(videoEngineInfos, VideoEngineInfos.class, "com.byted.broadcast.lite");
        super.onVideoEngineInfos(videoStateInquirer2, playEntity, videoEngineInfos2);
        VideoContext videoContext = this.i;
        if (videoContext == null || !videoContext.c(playEntity)) {
            return;
        }
        this.i.onVideoEngineInfos(videoStateInquirer2, playEntity, videoEngineInfos2);
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.c
    public void onBarrageMaskCallback(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, String str) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        super.onBarrageMaskCallback(videoStateInquirer2, playEntity, i, str);
        com.ss.android.videoshop.b.b bVar = new com.ss.android.videoshop.b.b();
        bVar.a(i);
        bVar.a(str);
        this.a.a(bVar);
        VideoContext videoContext = this.i;
        if (videoContext == null || !videoContext.c(playEntity)) {
            return;
        }
        this.i.onBarrageMaskCallback(videoStateInquirer2, playEntity, i, str);
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.c
    public void onExternalSubtitlesCallback(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, String str) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        super.onExternalSubtitlesCallback(videoStateInquirer2, playEntity, i, str);
        com.ss.android.videoshop.b.g gVar = new com.ss.android.videoshop.b.g();
        gVar.a(i);
        gVar.a(str);
        this.a.a(gVar);
        VideoContext videoContext = this.i;
        if (videoContext == null || !videoContext.c(playEntity)) {
            return;
        }
        this.i.onExternalSubtitlesCallback(videoStateInquirer2, playEntity, i, str);
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.c
    public void onSubSwitchCompletedCallback(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, int i2) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        super.onSubSwitchCompletedCallback(videoStateInquirer2, playEntity, i, i2);
        this.a.a(new i(i, i2));
        VideoContext videoContext = this.i;
        if (videoContext == null || !videoContext.c(playEntity)) {
            return;
        }
        this.i.onSubSwitchCompletedCallback(videoStateInquirer2, playEntity, i, i2);
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.c
    public void onExternalSubtitlesPathInfoCallback(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, String str, Error error) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Error error2 = (Error) ZeusTransformUtils.wrapperContextForParams(error, Error.class, "com.byted.broadcast.lite");
        super.onExternalSubtitlesPathInfoCallback(videoStateInquirer2, playEntity, str, error2);
        this.a.a(new com.ss.android.videoshop.b.h(str, error2));
        VideoContext videoContext = this.i;
        if (videoContext == null || !videoContext.c(playEntity)) {
            return;
        }
        this.i.onExternalSubtitlesPathInfoCallback(videoStateInquirer2, playEntity, str, error2);
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout
    public VideoSnapshotInfo fetchVideoSnapshotInfo() {
        VideoSnapshotInfo fetchVideoSnapshotInfo = super.fetchVideoSnapshotInfo();
        if (fetchVideoSnapshotInfo != null) {
            fetchVideoSnapshotInfo.setHideHostWhenRelease(this.h);
        }
        return fetchVideoSnapshotInfo;
    }

    public int getVideoWidth() {
        IVideoView videoView = this.mVideoViewContainer.getVideoView();
        if (videoView != null) {
            return videoView.getWidth();
        }
        return 0;
    }

    public int getVideoHeight() {
        IVideoView videoView = this.mVideoViewContainer.getVideoView();
        if (videoView != null) {
            return videoView.getHeight();
        }
        return 0;
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout
    public void resumeVideoSnapshotInfo(VideoSnapshotInfo videoSnapshotInfo) {
        if (videoSnapshotInfo != null) {
            this.h = videoSnapshotInfo.isHideHostWhenRelease();
        }
        this.i.b(this);
        super.resumeVideoSnapshotInfo(videoSnapshotInfo);
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.IVideoPlayConfigerV2
    public VideoInfo selectVideoInfoToPlayV2(VideoStateInquirer videoStateInquirer, VideoModel videoModel, PlayEntity playEntity) {
        VideoInfo selectVideoInfoToPlayV2 = super.selectVideoInfoToPlayV2((VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite"), (VideoModel) ZeusTransformUtils.wrapperContextForParams(videoModel, VideoModel.class, "com.byted.broadcast.lite"), playEntity);
        this.a.a(new com.ss.android.videoshop.b.d(MediaPlayer.MEDIA_PLAYER_OPTION_START_DIRECTLLY_AFTER_PREPARED, selectVideoInfoToPlayV2));
        return selectVideoInfoToPlayV2;
    }
}

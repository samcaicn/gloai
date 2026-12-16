package com.ss.android.videoshop.mediaview;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.videoshop.api.IPlayUrlConstructor;
import com.ss.android.videoshop.api.IVideoContext;
import com.ss.android.videoshop.api.IVideoEngineFactory;
import com.ss.android.videoshop.api.IVideoPlayConfiger;
import com.ss.android.videoshop.api.IVideoPlayConfigerV2;
import com.ss.android.videoshop.api.IVideoPlayListener;
import com.ss.android.videoshop.api.VideoShop;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.command.IVideoLayerCommand;
import com.ss.android.videoshop.controller.IVideoController;
import com.ss.android.videoshop.controller.VideoControllerFactory;
import com.ss.android.videoshop.controller.VideoSnapshotInfo;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.android.videoshop.log.VideoLogger;
import com.ss.android.videoshop.log.VideoTraceState;
import com.ss.android.videoshop.log.VideoTracer;
import com.ss.android.videoshop.log.tracer.LogTracer;
import com.ss.android.videoshop.log.tracer.PathID;
import com.ss.android.videoshop.log.tracer.Trace;
import com.ss.android.videoshop.mediaview.IVideoView;
import com.ss.android.videoshop.settings.ISurfaceViewConfiger;
import com.ss.android.videoshop.settings.PlaySettings;
import com.ss.android.videoshop.utils.GlobalHandler;
import com.ss.android.videoshop.utils.VideoClarityUtils;
import com.ss.android.videoshop.utils.VideoCommonUtils;
import com.ss.android.videoshop.widget.VideoViewAnimator;
import com.ss.ttm.player.PlaybackParams;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineInfos;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;
import com.ss.ttvideoengine.net.TTVNetClient;
import com.ss.ttvideoengine.utils.Error;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class VideoPatchLayout extends FrameLayout implements IVideoPlayConfigerV2, IVideoPlayListener, IVideoView.ISurfaceCallback {
    private static final String TAG = "VideoPatchLayout";
    public static boolean sDismissSurfaceViewUseDelay = true;
    protected boolean asyncPosition;
    protected boolean asyncRelease;
    protected View blackCoverView;
    protected boolean canPlayBackground;
    private boolean dismissCaptureViewWhenSurfaceCreated;
    private boolean isPlayNeedSurfaceValid;
    private Handler mSurfaceViewHandler;
    protected boolean mVideoMethodOpt;
    protected IVideoView mVideoView;
    protected IVideoViewContainer mVideoViewContainer;
    private final g mVideoViewFactory;
    private int mVideoViewType;
    private Lifecycle observedLifecycle;
    protected com.ss.android.videoshop.utils.a pendingActionManager;
    protected PlaybackParams playBackParams;
    protected PlayEntity playEntity;
    private Runnable playRunnable;
    protected PlaySettings playSettings;
    private IPlayUrlConstructor playUrlConstructor;
    protected int resolution;
    protected boolean shouldPlay;
    protected ISurfaceViewConfiger surfaceViewConfiger;
    private boolean tryToInterceptPlay;
    private TTVNetClient ttvNetClient;
    private boolean useBlackCover;
    protected IVideoContext videoContext;
    protected IVideoController videoController;
    private VideoControllerFactory videoControllerFactory;
    protected IVideoEngineFactory videoEngineFactory;
    protected IVideoPlayConfiger videoPlayConfiger;
    private List<IVideoPlayListener> videoPlayListeners;
    private long videoStopTimeStamp;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface CaptureSurfaceFrameCallback {
        void captureFinish();
    }

    public IVideoContext getVideoContext(Context context) {
        return null;
    }

    @Override // com.ss.android.videoshop.api.b
    public void handleOtherSensorRotateAnyway(boolean z, int i) {
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayConfiger
    public boolean interceptPlayWhenVideoInfoReady(VideoRef videoRef) {
        return false;
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener
    public boolean onExecCommand(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, IVideoLayerCommand iVideoLayerCommand) {
        return false;
    }

    public void onFullScreen(boolean z, boolean z2) {
    }

    @Override // com.ss.android.videoshop.api.b
    public boolean onInterceptFullScreen(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, boolean z, int i, boolean z2) {
        return false;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public VideoPatchLayout(android.content.Context r3) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            r2.<init>(r3)
            com.ss.android.videoshop.mediaview.g r0 = new com.ss.android.videoshop.mediaview.g
            r0.<init>()
            r2.mVideoViewFactory = r0
            r0 = 0
            r2.canPlayBackground = r0
            com.ss.android.videoshop.settings.PlaySettings r1 = com.ss.android.videoshop.settings.PlaySettings.getDefaultSettings()
            r2.playSettings = r1
            r2.mVideoViewType = r0
            java.util.concurrent.CopyOnWriteArrayList r1 = new java.util.concurrent.CopyOnWriteArrayList
            r1.<init>()
            r2.videoPlayListeners = r1
            r1 = 1
            r2.useBlackCover = r1
            r2.shouldPlay = r1
            r2.isPlayNeedSurfaceValid = r1
            r2.mVideoMethodOpt = r0
            r2.dismissCaptureViewWhenSurfaceCreated = r0
            com.ss.android.videoshop.mediaview.VideoPatchLayout$7 r0 = new com.ss.android.videoshop.mediaview.VideoPatchLayout$7
            r0.<init>()
            r2.playRunnable = r0
            r2.initView(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.videoshop.mediaview.VideoPatchLayout.<init>(android.content.Context):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public VideoPatchLayout(android.content.Context r3, android.util.AttributeSet r4) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            r2.<init>(r3, r4)
            com.ss.android.videoshop.mediaview.g r4 = new com.ss.android.videoshop.mediaview.g
            r4.<init>()
            r2.mVideoViewFactory = r4
            r4 = 0
            r2.canPlayBackground = r4
            com.ss.android.videoshop.settings.PlaySettings r0 = com.ss.android.videoshop.settings.PlaySettings.getDefaultSettings()
            r2.playSettings = r0
            r2.mVideoViewType = r4
            java.util.concurrent.CopyOnWriteArrayList r0 = new java.util.concurrent.CopyOnWriteArrayList
            r0.<init>()
            r2.videoPlayListeners = r0
            r0 = 1
            r2.useBlackCover = r0
            r2.shouldPlay = r0
            r2.isPlayNeedSurfaceValid = r0
            r2.mVideoMethodOpt = r4
            r2.dismissCaptureViewWhenSurfaceCreated = r4
            com.ss.android.videoshop.mediaview.VideoPatchLayout$7 r4 = new com.ss.android.videoshop.mediaview.VideoPatchLayout$7
            r4.<init>()
            r2.playRunnable = r4
            r2.initView(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.videoshop.mediaview.VideoPatchLayout.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public VideoPatchLayout(android.content.Context r3, android.util.AttributeSet r4, int r5) {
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
            com.ss.android.videoshop.mediaview.g r4 = new com.ss.android.videoshop.mediaview.g
            r4.<init>()
            r2.mVideoViewFactory = r4
            r4 = 0
            r2.canPlayBackground = r4
            com.ss.android.videoshop.settings.PlaySettings r5 = com.ss.android.videoshop.settings.PlaySettings.getDefaultSettings()
            r2.playSettings = r5
            r2.mVideoViewType = r4
            java.util.concurrent.CopyOnWriteArrayList r5 = new java.util.concurrent.CopyOnWriteArrayList
            r5.<init>()
            r2.videoPlayListeners = r5
            r5 = 1
            r2.useBlackCover = r5
            r2.shouldPlay = r5
            r2.isPlayNeedSurfaceValid = r5
            r2.mVideoMethodOpt = r4
            r2.dismissCaptureViewWhenSurfaceCreated = r4
            com.ss.android.videoshop.mediaview.VideoPatchLayout$7 r4 = new com.ss.android.videoshop.mediaview.VideoPatchLayout$7
            r4.<init>()
            r2.playRunnable = r4
            r2.initView(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.videoshop.mediaview.VideoPatchLayout.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public void initView(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.pendingActionManager = new com.ss.android.videoshop.utils.a();
        this.videoContext = getVideoContext(context2);
        this.videoControllerFactory = new VideoControllerFactory();
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(VideoCommonUtils.safeCastActivity(context2), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(activity, LifecycleOwner.class)) {
            this.observedLifecycle = ((LifecycleOwner) ZeusTransformUtils.preCheckCast(activity, LifecycleOwner.class, "com.byted.broadcast.lite")).getLifecycle();
        }
    }

    public void setVideoContext(IVideoContext iVideoContext) {
        this.videoContext = (IVideoContext) ZeusTransformUtils.wrapperContextForParams(iVideoContext, IVideoContext.class, "com.byted.broadcast.lite");
    }

    public IVideoContext getVideoContext() {
        return this.videoContext;
    }

    public void setVideoContext(Function1<Context, IVideoContext> function1) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        if (function12 != null) {
            this.videoContext = (IVideoContext) ZeusTransformUtils.preCheckCast(function12.invoke((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), IVideoContext.class, "com.byted.broadcast.lite");
        }
    }

    public void initVideoViewIfNeeded() {
        boolean z;
        PlaySettings playSettings;
        if (this.mVideoView == null) {
            z = false;
        } else {
            if (isCorrectVideoView() || !VideoShop.onlyHDRUseSurfaceView) {
                return;
            }
            detachAllVideoView();
            z = true;
        }
        this.mVideoViewFactory.a(this.mVideoViewType);
        this.mVideoViewContainer = this.mVideoViewFactory.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        setTextureLayout(this.playSettings.getTextureLayout());
        if (ZeusTransformUtils.instanceOf(this.mVideoViewContainer, TextureContainerLayout.class)) {
            ((TextureContainerLayout) ZeusTransformUtils.preCheckCast(this.mVideoViewContainer, TextureContainerLayout.class, "com.byted.broadcast.lite")).setBackgroundColor(this.playSettings.getBackgroundColor());
        }
        IVideoView videoView = this.mVideoViewContainer.getVideoView();
        this.mVideoView = videoView;
        videoView.setSurfaceCallback(this);
        this.blackCoverView = this.mVideoViewContainer.getBlackCoverView();
        if (!isUseBlackCover()) {
            this.blackCoverView.setVisibility(8);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        addView(this.mVideoViewContainer.getVideoContainer(), 0, layoutParams);
        UIUtils.setViewVisibility(this.mVideoViewContainer.getVideoContainer(), 8);
        if (!z || (playSettings = this.playSettings) == null) {
            return;
        }
        this.mVideoViewContainer.setTextureLayout(playSettings.getTextureLayout());
    }

    private boolean isCorrectVideoView() {
        if (this.mVideoView == null) {
            return true;
        }
        if (this.surfaceViewConfiger == null) {
            this.surfaceViewConfiger = new ISurfaceViewConfiger() { // from class: com.ss.android.videoshop.mediaview.VideoPatchLayout.1
                @Override // com.ss.android.videoshop.settings.ISurfaceViewConfiger
                public boolean shouldUseSurfaceView(PlayEntity playEntity) {
                    return false;
                }
            };
        }
        boolean instanceOf = ZeusTransformUtils.instanceOf(this.mVideoView, SurfaceView.class);
        boolean shouldUseSurfaceView = this.surfaceViewConfiger.shouldUseSurfaceView(this.playEntity);
        if (instanceOf == shouldUseSurfaceView) {
            return true;
        }
        setUseSurfaceView(shouldUseSurfaceView);
        return false;
    }

    private void detachAllVideoView() {
        this.mVideoView.setSurfaceCallback(null);
        detachViewFromParent(this.mVideoViewContainer.getVideoContainer());
        try {
            removeView(this.mVideoViewContainer.getVideoContainer());
        } catch (Exception unused) {
        }
    }

    public void setUseSurfaceView(boolean z) {
        if (z) {
            if (Build.VERSION.SDK_INT < 24) {
                this.mVideoViewType = 2;
            } else {
                this.mVideoViewType = 1;
            }
        } else {
            this.mVideoViewType = 0;
        }
        IVideoController iVideoController = this.videoController;
        if (iVideoController != null) {
            iVideoController.setVideoViewType(this.mVideoViewType);
        }
    }

    public boolean isUseBlackCover() {
        return this.useBlackCover;
    }

    public void setUseBlackCover(boolean z) {
        this.useBlackCover = z;
        if (z) {
            return;
        }
        UIUtils.setViewVisibility(this.blackCoverView, 8);
    }

    private IVideoController newVideoController(IVideoContext iVideoContext) {
        return this.videoControllerFactory.newVideoController((IVideoContext) ZeusTransformUtils.wrapperContextForParams(iVideoContext, IVideoContext.class, "com.byted.broadcast.lite"));
    }

    public Surface getSurface() {
        IVideoView iVideoView = this.mVideoView;
        if (iVideoView != null) {
            return iVideoView.getSurface();
        }
        return null;
    }

    public SurfaceHolder getSurfaceHolder() {
        IVideoView iVideoView = this.mVideoView;
        if (iVideoView != null) {
            return iVideoView.getSurfaceHolder();
        }
        return null;
    }

    @Override // com.ss.android.videoshop.mediaview.IVideoView.ISurfaceCallback
    public void onSurfaceCreated() {
        if (this.videoController != null) {
            if (this.playEntity != null) {
                VideoLogger.d(TAG, "onSurfaceCreated setSurface vid:" + this.playEntity.getVideoId() + " title:" + this.playEntity.getTitle() + "hash:" + this.videoController.hashCode() + " VideoViewType = " + this.mVideoViewType);
            }
            if (this.playSettings.isSurfaceDelay() && this.mVideoViewType == 0) {
                Surface surface = getSurface();
                if (surface != null && surface.isValid()) {
                    this.videoController.setSurface(surface);
                }
            } else {
                int i = this.mVideoViewType;
                if (i == 0 || i == 2) {
                    this.videoController.setSurface(getSurface());
                }
                if (this.mVideoViewType == 1 && this.videoController.isPrepared() && !this.videoController.isRenderStarted()) {
                    this.videoController.setSurfaceHolder(getSurfaceHolder());
                }
                this.pendingActionManager.a();
            }
        }
        VideoTracer.INS.trace(this.playEntity, VideoTraceState.SURFACE_AVAILABLE, "VideoViewType = " + this.mVideoViewType, null, getVideoStateInquirer());
        if (this.dismissCaptureViewWhenSurfaceCreated && isUseSurfaceView()) {
            GlobalHandler.getMainHandler().post(new Runnable() { // from class: com.ss.android.videoshop.mediaview.VideoPatchLayout.2
                @Override // java.lang.Runnable
                public void run() {
                    VideoPatchLayout.this.dismissCaptureFrameView();
                }
            });
            this.dismissCaptureViewWhenSurfaceCreated = false;
        }
    }

    @Override // com.ss.android.videoshop.mediaview.IVideoView.ISurfaceCallback
    public void onSurfaceChanged() {
        VideoLogger.d(TAG, "onSurfaceChanged setSurface vid:" + this.playEntity.getVideoId() + " title:" + this.playEntity.getTitle() + "hash:" + this.videoController.hashCode() + " VideoViewType = " + this.mVideoViewType);
        IVideoController iVideoController = this.videoController;
        if (iVideoController == null || this.mVideoViewType != 2) {
            return;
        }
        iVideoController.setSurface(getSurface());
    }

    @Override // com.ss.android.videoshop.mediaview.IVideoView.ISurfaceCallback
    public void onSurfaceDestroyed() {
        VideoLogger.d(TAG, "onSurfaceDestroyed setSurface vid:" + this.playEntity.getVideoId() + " title:" + this.playEntity.getTitle() + "hash:" + this.videoController.hashCode() + " VideoViewType = " + this.mVideoViewType);
        IVideoController iVideoController = this.videoController;
        if (iVideoController == null || this.mVideoViewType != 2) {
            return;
        }
        iVideoController.setSurface(null);
    }

    public void dismissCaptureFrameView() {
        VideoLogger.d(TAG, "dismiss surface capture view mVideoViewContainer = " + this.mVideoViewContainer);
        this.mVideoViewContainer.dismissCaptureFrame();
    }

    public void clearSurfaceIfSurfaceViewDetach() {
        if (this.videoController == null || getSurface() == null || !getSurface().isValid()) {
            return;
        }
        this.videoController.clearSurfaceIfUseSurfaceView();
    }

    public void dismissCaptureViewWhenSurfaceCreated() {
        if (getSurface().isValid()) {
            dismissCaptureFrameView();
        } else {
            this.dismissCaptureViewWhenSurfaceCreated = true;
        }
    }

    public void dismissVideoView() {
        IVideoView iVideoView = this.mVideoView;
        if (iVideoView == null || !UIUtils.isViewVisible(iVideoView.getView())) {
            return;
        }
        UIUtils.setViewVisibility(this.mVideoView.getView(), 8);
    }

    public void dismissVideoViewDelay() {
        if (!sDismissSurfaceViewUseDelay) {
            dismissVideoView();
            return;
        }
        if (this.mSurfaceViewHandler == null) {
            this.mSurfaceViewHandler = new Handler(Looper.getMainLooper()) { // from class: com.ss.android.videoshop.mediaview.VideoPatchLayout.3
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    super.handleMessage(message);
                    VideoPatchLayout.this.dismissVideoView();
                }
            };
        }
        this.mSurfaceViewHandler.sendEmptyMessageDelayed(0, 500L);
    }

    public float getTextureScaleX() {
        if (this.mVideoViewType == 0) {
            IVideoView iVideoView = this.mVideoView;
            if (iVideoView != null) {
                return iVideoView.getView().getScaleX();
            }
            return 0.0f;
        }
        IVideoViewContainer iVideoViewContainer = this.mVideoViewContainer;
        if (iVideoViewContainer != null) {
            return iVideoViewContainer.getVideoContainer().getScaleX();
        }
        return 0.0f;
    }

    public float getTextureScaleY() {
        if (this.mVideoViewType == 0) {
            IVideoView iVideoView = this.mVideoView;
            if (iVideoView != null) {
                return iVideoView.getView().getScaleY();
            }
            return 0.0f;
        }
        IVideoViewContainer iVideoViewContainer = this.mVideoViewContainer;
        if (iVideoViewContainer != null) {
            return iVideoViewContainer.getVideoContainer().getScaleY();
        }
        return 0.0f;
    }

    public int getTextureViewWidth() {
        if (this.mVideoViewType == 0) {
            IVideoView iVideoView = this.mVideoView;
            if (iVideoView != null) {
                return iVideoView.getWidth();
            }
            return 0;
        }
        IVideoViewContainer iVideoViewContainer = this.mVideoViewContainer;
        if (iVideoViewContainer != null) {
            return iVideoViewContainer.getVideoContainer().getWidth();
        }
        return 0;
    }

    public int getTextureViewHeight() {
        if (this.mVideoViewType == 0) {
            IVideoView iVideoView = this.mVideoView;
            if (iVideoView != null) {
                return iVideoView.getHeight();
            }
            return 0;
        }
        IVideoViewContainer iVideoViewContainer = this.mVideoViewContainer;
        if (iVideoViewContainer != null) {
            return iVideoViewContainer.getVideoContainer().getHeight();
        }
        return 0;
    }

    public RectF getTextureRealRectF() {
        if (this.mVideoViewType == 0) {
            if (this.mVideoView != null) {
                return new RectF(((TextureVideoView) ZeusTransformUtils.preCheckCast(this.mVideoView, TextureVideoView.class, "com.byted.broadcast.lite")).getViewRect());
            }
            return null;
        }
        IVideoViewContainer iVideoViewContainer = this.mVideoViewContainer;
        if (iVideoViewContainer != null) {
            return ((e) ZeusTransformUtils.preCheckCast(iVideoViewContainer, e.class, "com.byted.broadcast.lite")).getViewRect();
        }
        return null;
    }

    public void setTextureCropStrategy(com.ss.android.videoshop.widget.a aVar) {
        IVideoViewContainer iVideoViewContainer = this.mVideoViewContainer;
        if (iVideoViewContainer != null) {
            iVideoViewContainer.setCropStrategy(aVar);
        }
    }

    @Deprecated
    public Bitmap getVideoFrame() {
        IVideoView iVideoView = this.mVideoView;
        if (iVideoView != null) {
            return iVideoView.getBitmap();
        }
        return null;
    }

    @Deprecated
    public Bitmap getVideoFrame(Bitmap bitmap) {
        IVideoView iVideoView = this.mVideoView;
        if (iVideoView != null) {
            return iVideoView.getBitmap(bitmap);
        }
        return null;
    }

    @Deprecated
    public Bitmap getVideoFrame(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return getVideoFrame();
        }
        IVideoView iVideoView = this.mVideoView;
        if (iVideoView != null) {
            return iVideoView.getBitmap(i, i2);
        }
        return null;
    }

    @Deprecated
    public Bitmap getVideoFrameMax(int i, int i2, boolean z) {
        if (i <= 0 || i2 <= 0) {
            return getVideoFrame();
        }
        IVideoView iVideoView = this.mVideoView;
        if (iVideoView == null) {
            return null;
        }
        int width = iVideoView.getWidth();
        int height = this.mVideoView.getHeight();
        if (height == 0 || !z) {
            return getVideoFrame(i, i2);
        }
        float f2 = width / height;
        int i3 = (int) (i2 * f2);
        if (i3 <= i) {
            return getVideoFrame(i3, i2);
        }
        return getVideoFrame(i, (int) (i / f2));
    }

    public void getVideoFrame(VideoFrameCallback videoFrameCallback) {
        VideoFrameCallback videoFrameCallback2 = (VideoFrameCallback) ZeusTransformUtils.wrapperContextForParams(videoFrameCallback, VideoFrameCallback.class, "com.byted.broadcast.lite");
        IVideoView iVideoView = this.mVideoView;
        if (iVideoView == null) {
            videoFrameCallback2.onVideoFrameReceive(null);
            return;
        }
        if (ZeusTransformUtils.instanceOf(iVideoView, SurfaceView.class)) {
            if (Build.VERSION.SDK_INT < 24) {
                if (videoFrameCallback2 != null) {
                    videoFrameCallback2.onVideoFrameReceive(this.videoController.captureVideoCurrentFrame());
                    return;
                }
                return;
            } else if (this.mVideoView.getSurface() == null || !this.mVideoView.getSurface().isValid()) {
                if (videoFrameCallback2 != null) {
                    videoFrameCallback2.onVideoFrameReceive(null);
                    return;
                }
                return;
            } else if (this.mVideoView.getView().getWidth() > 0 && this.mVideoView.getView().getWidth() > 0) {
                Bitmap createBitmap = Bitmap.createBitmap(this.mVideoView.getWidth(), this.mVideoView.getWidth(), Bitmap.Config.ARGB_8888);
                PixelCopy.request(this.mVideoView.getSurface(), createBitmap, new PixelCopy.OnPixelCopyFinishedListener(this, videoFrameCallback2, createBitmap) { // from class: com.ss.android.videoshop.mediaview.VideoPatchLayout.4
                    final /* synthetic */ VideoFrameCallback a;
                    final /* synthetic */ Bitmap b;
                    final /* synthetic */ VideoPatchLayout c;

                    {
                        VideoFrameCallback videoFrameCallback3 = (VideoFrameCallback) ZeusTransformUtils.wrapperContextForParams(videoFrameCallback2, VideoFrameCallback.class, "com.byted.broadcast.lite");
                        this.c = this;
                        this.a = videoFrameCallback3;
                        this.b = createBitmap;
                    }

                    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                    public void onPixelCopyFinished(int i) {
                        VideoFrameCallback videoFrameCallback3 = this.a;
                        if (videoFrameCallback3 != null) {
                            videoFrameCallback3.onVideoFrameReceive(this.b);
                        }
                    }
                }, getHandler());
                return;
            } else {
                videoFrameCallback2.onVideoFrameReceive(null);
                return;
            }
        }
        videoFrameCallback2.onVideoFrameReceive(((TextureView) ZeusTransformUtils.preCheckCast(this.mVideoView, TextureView.class, "com.byted.broadcast.lite")).getBitmap());
    }

    public void getVideoFrame(VideoFrameCallback videoFrameCallback, Bitmap bitmap) {
        VideoFrameCallback videoFrameCallback2 = (VideoFrameCallback) ZeusTransformUtils.wrapperContextForParams(videoFrameCallback, VideoFrameCallback.class, "com.byted.broadcast.lite");
        IVideoView iVideoView = this.mVideoView;
        if (iVideoView == null) {
            videoFrameCallback2.onVideoFrameReceive(null);
            return;
        }
        if (ZeusTransformUtils.instanceOf(iVideoView, SurfaceView.class)) {
            if (Build.VERSION.SDK_INT < 24) {
                if (videoFrameCallback2 != null) {
                    videoFrameCallback2.onVideoFrameReceive(this.videoController.captureVideoCurrentFrame());
                    return;
                }
                return;
            } else if (this.mVideoView.getSurface() != null && this.mVideoView.getSurface().isValid()) {
                PixelCopy.request(this.mVideoView.getSurface(), bitmap, new PixelCopy.OnPixelCopyFinishedListener(this, videoFrameCallback2, bitmap) { // from class: com.ss.android.videoshop.mediaview.VideoPatchLayout.5
                    final /* synthetic */ VideoFrameCallback a;
                    final /* synthetic */ Bitmap b;
                    final /* synthetic */ VideoPatchLayout c;

                    {
                        VideoFrameCallback videoFrameCallback3 = (VideoFrameCallback) ZeusTransformUtils.wrapperContextForParams(videoFrameCallback2, VideoFrameCallback.class, "com.byted.broadcast.lite");
                        this.c = this;
                        this.a = videoFrameCallback3;
                        this.b = bitmap;
                    }

                    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                    public void onPixelCopyFinished(int i) {
                        VideoFrameCallback videoFrameCallback3 = this.a;
                        if (videoFrameCallback3 != null) {
                            videoFrameCallback3.onVideoFrameReceive(this.b);
                        }
                    }
                }, getHandler());
                return;
            } else {
                if (videoFrameCallback2 != null) {
                    videoFrameCallback2.onVideoFrameReceive(null);
                    return;
                }
                return;
            }
        }
        videoFrameCallback2.onVideoFrameReceive(((TextureView) ZeusTransformUtils.preCheckCast(this.mVideoView, TextureView.class, "com.byted.broadcast.lite")).getBitmap(bitmap));
    }

    public void getVideoFrame(VideoFrameCallback videoFrameCallback, int i, int i2) {
        VideoFrameCallback videoFrameCallback2 = (VideoFrameCallback) ZeusTransformUtils.wrapperContextForParams(videoFrameCallback, VideoFrameCallback.class, "com.byted.broadcast.lite");
        IVideoView iVideoView = this.mVideoView;
        if (iVideoView == null) {
            getVideoFrame(videoFrameCallback2);
            return;
        }
        if (ZeusTransformUtils.instanceOf(iVideoView, SurfaceView.class)) {
            if (Build.VERSION.SDK_INT < 24) {
                if (videoFrameCallback2 != null) {
                    videoFrameCallback2.onVideoFrameReceive(this.videoController.captureVideoCurrentFrame());
                    return;
                }
                return;
            } else if (this.mVideoView.getSurface() != null && this.mVideoView.getSurface().isValid()) {
                Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                PixelCopy.request(this.mVideoView.getSurface(), createBitmap, new PixelCopy.OnPixelCopyFinishedListener(this, videoFrameCallback2, createBitmap) { // from class: com.ss.android.videoshop.mediaview.VideoPatchLayout.6
                    final /* synthetic */ VideoFrameCallback a;
                    final /* synthetic */ Bitmap b;
                    final /* synthetic */ VideoPatchLayout c;

                    {
                        VideoFrameCallback videoFrameCallback3 = (VideoFrameCallback) ZeusTransformUtils.wrapperContextForParams(videoFrameCallback2, VideoFrameCallback.class, "com.byted.broadcast.lite");
                        this.c = this;
                        this.a = videoFrameCallback3;
                        this.b = createBitmap;
                    }

                    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                    public void onPixelCopyFinished(int i3) {
                        VideoFrameCallback videoFrameCallback3 = this.a;
                        if (videoFrameCallback3 != null) {
                            videoFrameCallback3.onVideoFrameReceive(this.b);
                        }
                    }
                }, getHandler());
                return;
            } else {
                if (videoFrameCallback2 != null) {
                    videoFrameCallback2.onVideoFrameReceive(null);
                    return;
                }
                return;
            }
        }
        videoFrameCallback2.onVideoFrameReceive(((TextureView) ZeusTransformUtils.preCheckCast(this.mVideoView, TextureView.class, "com.byted.broadcast.lite")).getBitmap(i, i2));
    }

    public void getVideoFrameMax(VideoFrameCallback videoFrameCallback, int i, int i2, boolean z) {
        VideoFrameCallback videoFrameCallback2 = (VideoFrameCallback) ZeusTransformUtils.wrapperContextForParams(videoFrameCallback, VideoFrameCallback.class, "com.byted.broadcast.lite");
        if (i <= 0 || i2 <= 0) {
            getVideoFrame(videoFrameCallback2);
            return;
        }
        IVideoView iVideoView = this.mVideoView;
        if (iVideoView != null) {
            int width = iVideoView.getWidth();
            int height = this.mVideoView.getHeight();
            if (height == 0 || !z) {
                getVideoFrame(videoFrameCallback2, i, i2);
                return;
            }
            float f2 = width / height;
            int i3 = (int) (i2 * f2);
            if (i3 <= i) {
                getVideoFrame(videoFrameCallback2, i3, i2);
                return;
            } else {
                getVideoFrame(videoFrameCallback2, i, (int) (i / f2));
                return;
            }
        }
        videoFrameCallback2.onVideoFrameReceive(null);
    }

    public void setVideoEngineFactory(IVideoEngineFactory iVideoEngineFactory) {
        this.videoEngineFactory = (IVideoEngineFactory) ZeusTransformUtils.wrapperContextForParams(iVideoEngineFactory, IVideoEngineFactory.class, "com.byted.broadcast.lite");
    }

    public void setVideoEngine(TTVideoEngine tTVideoEngine) {
        TTVideoEngine tTVideoEngine2 = (TTVideoEngine) ZeusTransformUtils.wrapperContextForParams(tTVideoEngine, TTVideoEngine.class, "com.byted.broadcast.lite");
        if (this.videoController == null) {
            IVideoController newVideoController = newVideoController(this.videoContext);
            this.videoController = newVideoController;
            newVideoController.setVideoViewType(this.mVideoViewType);
        }
        this.videoController.setVideoEngine(tTVideoEngine2);
    }

    public void setReleaseEngineEnabled(boolean z) {
        if (this.videoController == null) {
            IVideoController newVideoController = newVideoController(this.videoContext);
            this.videoController = newVideoController;
            newVideoController.setVideoViewType(this.mVideoViewType);
        }
        this.videoController.setReleaseEngineEnabled(z);
    }

    public TTVideoEngine getVideoEngine() {
        IVideoController iVideoController = this.videoController;
        if (iVideoController != null) {
            return iVideoController.getVideoEngine();
        }
        return null;
    }

    public void setPlayEntity(PlayEntity playEntity) {
        this.playEntity = playEntity;
        if (playEntity != null) {
            this.playSettings = playEntity.getPlaySettings();
        }
        this.shouldPlay = false;
    }

    public VideoSnapshotInfo fetchVideoSnapshotInfo() {
        IVideoViewContainer iVideoViewContainer;
        IVideoController iVideoController = this.videoController;
        if (iVideoController == null) {
            return null;
        }
        VideoSnapshotInfo fetchVideoSnapshotInfo = iVideoController.fetchVideoSnapshotInfo();
        if (fetchVideoSnapshotInfo == null || (iVideoViewContainer = this.mVideoViewContainer) == null || iVideoViewContainer.getVideoView() == null) {
            return fetchVideoSnapshotInfo;
        }
        fetchVideoSnapshotInfo.setVideoHeight(this.mVideoViewContainer.getVideoHeight());
        fetchVideoSnapshotInfo.setVideoWidth(this.mVideoViewContainer.getVideoWidth());
        return fetchVideoSnapshotInfo;
    }

    public void resumeProgressUpdate() {
        if (this.videoController == null) {
            this.videoController = newVideoController(this.videoContext);
        }
        if (this.videoController.isPlaying()) {
            this.videoController.resumeProgressUpdate();
        }
    }

    public void resumeVideoSnapshotInfo(VideoSnapshotInfo videoSnapshotInfo) {
        if (videoSnapshotInfo == null) {
            return;
        }
        if (this.videoController == null) {
            IVideoController newVideoController = newVideoController(this.videoContext);
            this.videoController = newVideoController;
            newVideoController.setVideoViewType(this.mVideoViewType);
        }
        IVideoViewContainer iVideoViewContainer = this.mVideoViewContainer;
        if (iVideoViewContainer != null && iVideoViewContainer.getVideoView() != null) {
            this.mVideoViewContainer.setVideoSize(videoSnapshotInfo.getVideoWidth(), videoSnapshotInfo.getVideoHeight());
        }
        this.videoController.setVideoPlayListener(this);
        this.videoController.resumeVideoSnapshotInfo(videoSnapshotInfo);
    }

    public PlaySettings getPlaySettings() {
        return this.playSettings;
    }

    public PlayEntity getPlayEntity() {
        return this.playEntity;
    }

    public void play() {
        if (this.playEntity == null) {
            VideoLogger.e(TAG, "playEntity can't be null when play");
            return;
        }
        this.shouldPlay = true;
        initVideoViewIfNeeded();
        releaseLastVideo();
        playInternal();
    }

    public void setBlackBackgroundIfUseSurfaceView() {
        if (isUseSurfaceView()) {
            setBackgroundColor(-16777216);
        }
    }

    public void clearBlackBackgroundIfUseSurfaceView() {
        if (isUseSurfaceView()) {
            setBackgroundColor(0);
        }
    }

    public void releaseLastVideo() {
        IVideoController iVideoController = this.videoController;
        if (iVideoController == null) {
            IVideoController newVideoController = newVideoController(this.videoContext);
            this.videoController = newVideoController;
            newVideoController.setVideoViewType(this.mVideoViewType);
            return;
        }
        PlayEntity playEntity = iVideoController.getPlayEntity();
        if (playEntity == null || playEntity.equals(this.playEntity)) {
            return;
        }
        VideoCommonUtils.setBusinessInfo(playEntity, "release_reason", "play_next");
        this.videoController.release();
        if (isUseSurfaceView() && !this.videoController.isPlayed() && UIUtils.isViewVisible(this.mVideoView.getView())) {
            dismissVideoView();
        }
    }

    private boolean isActivityFinishing() {
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(VideoCommonUtils.safeCastActivity((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
        return activity != null && activity.isFinishing();
    }

    public void playInternal() {
        if (!isActivityFinishing() || this.canPlayBackground) {
            VideoTracer.INS.trace(this.playEntity, VideoTraceState.VIDEO_PATCH_PLAY_INTERNAL, null, null, getVideoStateInquirer());
            if (this.playSettings != null) {
                if (this.mVideoViewType == 0) {
                    ((TextureVideoView) ZeusTransformUtils.preCheckCast(this.mVideoView, TextureVideoView.class, "com.byted.broadcast.lite")).setReuseSurfaceTexture(this.playSettings.isReuseTexture());
                }
                setMute(this.playSettings.isMute());
                this.isPlayNeedSurfaceValid = this.playSettings.isPlayNeedSurfaceValid();
            }
            setControllerParams();
            if (this.playEntity.isMusic()) {
                UIUtils.setViewVisibility(this.mVideoView.getView(), 8);
                doPlay();
                return;
            }
            setBlackBackgroundIfUseSurfaceView();
            UIUtils.setViewVisibility(this, 0);
            Handler handler = this.mSurfaceViewHandler;
            if (handler != null) {
                handler.removeMessages(0);
            }
            UIUtils.setViewVisibility(this.mVideoView.getView(), 0);
            UIUtils.setViewVisibility(this.mVideoViewContainer.getVideoContainer(), 0);
            dismissCaptureFrameView();
            if ((this.playSettings.isSurfaceDelay() && this.mVideoViewType == 0) || !this.isPlayNeedSurfaceValid) {
                if (isUseSurfaceView()) {
                    this.videoController.setSurfaceHolder(getSurfaceHolder());
                } else {
                    Surface surface = getSurface();
                    if (surface != null && surface.isValid()) {
                        this.videoController.setSurface(getSurface());
                    }
                }
                doPlay();
                return;
            }
            execAction(this.playRunnable);
        }
    }

    public void setPlayNeedSurfaceValid(boolean z) {
        this.isPlayNeedSurfaceValid = z;
    }

    private void setControllerParams() {
        IVideoEngineFactory iVideoEngineFactory = this.videoEngineFactory;
        if (iVideoEngineFactory != null) {
            this.videoController.setVideoEngineFactory(iVideoEngineFactory);
        }
        TTVNetClient tTVNetClient = this.ttvNetClient;
        if (tTVNetClient != null) {
            this.videoController.setTtvNetClient(tTVNetClient);
        }
        this.videoController.setTryToInterceptPlay(this.tryToInterceptPlay);
        this.videoController.setLoop(this.playSettings.isLoop());
        this.videoController.setVideoPlayListener(this);
        this.videoController.setRenderMode(this.playSettings.getRenderMode());
        this.videoController.setPlayEntity(this.playEntity);
        this.videoController.setPlaybackParams(this.playBackParams);
        this.videoController.setVideoPlayConfiger(this);
        this.videoController.setPlayUrlConstructor(this.playUrlConstructor);
        this.videoController.setAsyncPosition(this.asyncPosition);
        this.videoController.setAsyncRelease(this.asyncRelease);
        this.videoController.setVideoMethodOpt(this.mVideoMethodOpt);
        this.videoController.setRememberVideoPosition(this.playSettings.isKeepPosition());
        IVideoView iVideoView = this.mVideoView;
        if (iVideoView != null) {
            iVideoView.setPlayEntity(this.playEntity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doPlay() {
        VideoTracer.INS.trace(this.playEntity, VideoTraceState.VIDEO_PATCH_DO_PLAY, null, null, getVideoStateInquirer());
        this.videoController.play();
        if (this.shouldPlay) {
            return;
        }
        pause();
    }

    public boolean isShouldPlay() {
        IVideoController iVideoController = this.videoController;
        return (iVideoController != null && iVideoController.isShouldPlay()) || this.shouldPlay;
    }

    public boolean isPlaying() {
        IVideoController iVideoController = this.videoController;
        return iVideoController != null && iVideoController.isPlaying();
    }

    public boolean isStarted() {
        IVideoController iVideoController = this.videoController;
        return iVideoController != null && iVideoController.isStarted();
    }

    public boolean isPaused() {
        IVideoController iVideoController = this.videoController;
        return iVideoController != null && iVideoController.isPaused();
    }

    public boolean isPlayCompleted() {
        IVideoController iVideoController = this.videoController;
        return iVideoController != null && iVideoController.isVideoPlayCompleted();
    }

    public boolean isReleased() {
        IVideoController iVideoController = this.videoController;
        return iVideoController == null || iVideoController.isReleased();
    }

    public boolean isPlayed() {
        IVideoController iVideoController = this.videoController;
        return iVideoController != null && iVideoController.isPlayed();
    }

    public int getDuration() {
        IVideoController iVideoController = this.videoController;
        if (iVideoController == null) {
            return 0;
        }
        return iVideoController.getDuration();
    }

    public int getCurrentPosition() {
        return getCurrentPosition(this.asyncPosition);
    }

    public int getCurrentPosition(boolean z) {
        IVideoController iVideoController = this.videoController;
        if (iVideoController == null) {
            return 0;
        }
        return iVideoController.getCurrentPosition(z);
    }

    public int getWatchedDuration() {
        IVideoController iVideoController = this.videoController;
        if (iVideoController == null) {
            return 0;
        }
        return iVideoController.getWatchedDuration();
    }

    public void pause() {
        VideoLogger.d(TAG, "pause");
        this.shouldPlay = false;
        this.pendingActionManager.b();
        IVideoController iVideoController = this.videoController;
        if (iVideoController != null) {
            iVideoController.pause();
        }
    }

    public void release() {
        this.shouldPlay = false;
        IVideoController iVideoController = this.videoController;
        if (iVideoController != null) {
            iVideoController.release();
        }
        this.pendingActionManager.b();
    }

    public void setVideoSize(int i, int i2) {
        IVideoViewContainer iVideoViewContainer;
        if (i <= 0 || i2 <= 0 || (iVideoViewContainer = this.mVideoViewContainer) == null) {
            return;
        }
        iVideoViewContainer.setVideoSize(i, i2);
    }

    public void setMute(boolean z) {
        this.playSettings.setMute(z);
        IVideoController iVideoController = this.videoController;
        if (iVideoController != null) {
            iVideoController.setMute(z);
        }
    }

    public void setLoop(boolean z) {
        this.playSettings.setLoop(z);
        IVideoController iVideoController = this.videoController;
        if (iVideoController != null) {
            iVideoController.setLoop(z);
        }
    }

    public void setAsyncPosition(boolean z) {
        this.asyncPosition = z;
        IVideoController iVideoController = this.videoController;
        if (iVideoController != null) {
            iVideoController.setAsyncPosition(z);
        }
    }

    public void setAsyncRelease(boolean z) {
        this.asyncRelease = z;
        IVideoController iVideoController = this.videoController;
        if (iVideoController != null) {
            iVideoController.setAsyncRelease(z);
        }
    }

    public boolean isMute() {
        return this.playSettings.isMute();
    }

    public boolean isLoop() {
        return this.playSettings.isLoop();
    }

    public void setResolution(Resolution resolution, boolean z) {
        Resolution resolution2 = (Resolution) ZeusTransformUtils.wrapperContextForParams(resolution, Resolution.class, "com.byted.broadcast.lite");
        IVideoController iVideoController = this.videoController;
        if (iVideoController != null) {
            iVideoController.setResolution(resolution2, z);
        }
    }

    public void setVideoPlayConfiger(IVideoPlayConfiger iVideoPlayConfiger) {
        this.videoPlayConfiger = (IVideoPlayConfiger) ZeusTransformUtils.wrapperContextForParams(iVideoPlayConfiger, IVideoPlayConfiger.class, "com.byted.broadcast.lite");
        IVideoController iVideoController = this.videoController;
        if (iVideoController != null) {
            iVideoController.setVideoPlayConfiger(this);
        }
    }

    public void setSurfaceViewConfiger(ISurfaceViewConfiger iSurfaceViewConfiger) {
        this.surfaceViewConfiger = (ISurfaceViewConfiger) ZeusTransformUtils.wrapperContextForParams(iSurfaceViewConfiger, ISurfaceViewConfiger.class, "com.byted.broadcast.lite");
    }

    public IVideoPlayConfiger getVideoPlayConfiger() {
        return this.videoPlayConfiger;
    }

    public void setPlayUrlConstructor(IPlayUrlConstructor iPlayUrlConstructor) {
        IPlayUrlConstructor iPlayUrlConstructor2 = (IPlayUrlConstructor) ZeusTransformUtils.wrapperContextForParams(iPlayUrlConstructor, IPlayUrlConstructor.class, "com.byted.broadcast.lite");
        this.playUrlConstructor = iPlayUrlConstructor2;
        IVideoController iVideoController = this.videoController;
        if (iVideoController != null) {
            iVideoController.setPlayUrlConstructor(iPlayUrlConstructor2);
        }
    }

    public void setTextureLayout(int i) {
        setTextureLayout(i, null);
    }

    public void setTextureLayout(int i, VideoViewAnimator videoViewAnimator) {
        PlaySettings playSettings = this.playSettings;
        if (playSettings != null) {
            playSettings.setTextureLayout(i);
        }
        IVideoViewContainer iVideoViewContainer = this.mVideoViewContainer;
        if (iVideoViewContainer != null) {
            iVideoViewContainer.setTextureLayout(i, videoViewAnimator);
        }
    }

    public boolean isZoomingEnabled() {
        IVideoViewContainer iVideoViewContainer = this.mVideoViewContainer;
        return iVideoViewContainer != null && iVideoViewContainer.isZoomingEnabled();
    }

    public void setZoomingEnabled(boolean z) {
        IVideoViewContainer iVideoViewContainer = this.mVideoViewContainer;
        if (iVideoViewContainer != null) {
            iVideoViewContainer.setZoomingEnabled(z);
        }
    }

    public void setOptimizeBlackSide(boolean z) {
        IVideoViewContainer iVideoViewContainer = this.mVideoViewContainer;
        if (iVideoViewContainer != null) {
            iVideoViewContainer.setOptimizeBlackSide(z);
        }
    }

    public void setOptimizeNormalFillScreen(boolean z) {
        IVideoViewContainer iVideoViewContainer = this.mVideoViewContainer;
        if (iVideoViewContainer != null) {
            iVideoViewContainer.setOptimizeNormalFillScreen(z);
        }
    }

    public void setRenderMode(int i) {
        this.playSettings.setRenderMode(i);
        IVideoController iVideoController = this.videoController;
        if (iVideoController != null) {
            iVideoController.setRenderMode(i);
        }
    }

    public IVideoViewContainer getTextureContainer() {
        return this.mVideoViewContainer;
    }

    public int getTextureLayout() {
        return this.mVideoViewContainer.getTextureLayout();
    }

    public void setVolume(float f2, float f3) {
        IVideoController iVideoController = this.videoController;
        if (iVideoController != null) {
            iVideoController.setVolume(f2, f3);
        }
    }

    public void seekTo(long j) {
        IVideoController iVideoController;
        if (j < 0 || (iVideoController = this.videoController) == null) {
            return;
        }
        iVideoController.seekTo(j);
    }

    public void setPlayBackParams(PlaybackParams playbackParams) {
        this.playBackParams = playbackParams;
        IVideoController iVideoController = this.videoController;
        if (iVideoController != null) {
            iVideoController.setPlaybackParams(playbackParams);
        }
    }

    public PlaybackParams getPlayBackParams() {
        IVideoController iVideoController = this.videoController;
        return iVideoController != null ? iVideoController.getPlaybackParams() : this.playBackParams;
    }

    public void execAction(Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        if (runnable2 == null) {
            return;
        }
        Surface surface = getSurface();
        if (surface != null && surface.isValid()) {
            runnable2.run();
        } else {
            this.pendingActionManager.a(runnable2);
        }
    }

    public boolean isExecutingActionsEmpty() {
        return this.pendingActionManager.c();
    }

    public VideoStateInquirer getVideoStateInquirer() {
        IVideoController iVideoController = this.videoController;
        if (iVideoController != null) {
            return iVideoController.getVideoStateInquirer();
        }
        return null;
    }

    public void setTtvNetClient(TTVNetClient tTVNetClient) {
        TTVNetClient tTVNetClient2 = (TTVNetClient) ZeusTransformUtils.wrapperContextForParams(tTVNetClient, TTVNetClient.class, "com.byted.broadcast.lite");
        this.ttvNetClient = tTVNetClient2;
        IVideoController iVideoController = this.videoController;
        if (iVideoController != null) {
            iVideoController.setTtvNetClient(tTVNetClient2);
        }
    }

    public void setVideoMethodOpt(boolean z) {
        this.mVideoMethodOpt = z;
    }

    public void setStartTime(int i) {
        IVideoController iVideoController = this.videoController;
        if (iVideoController != null) {
            iVideoController.setStartTime(i);
        }
    }

    public void registerVideoPlayListener(IVideoPlayListener iVideoPlayListener) {
        IVideoPlayListener iVideoPlayListener2 = (IVideoPlayListener) ZeusTransformUtils.wrapperContextForParams(iVideoPlayListener, IVideoPlayListener.class, "com.byted.broadcast.lite");
        if (iVideoPlayListener2 == null || this.videoPlayListeners.contains(iVideoPlayListener2)) {
            return;
        }
        this.videoPlayListeners.add(iVideoPlayListener2);
    }

    public void unregisterVideoPlayListener(IVideoPlayListener iVideoPlayListener) {
        IVideoPlayListener iVideoPlayListener2 = (IVideoPlayListener) ZeusTransformUtils.wrapperContextForParams(iVideoPlayListener, IVideoPlayListener.class, "com.byted.broadcast.lite");
        if (iVideoPlayListener2 != null) {
            this.videoPlayListeners.remove(iVideoPlayListener2);
        }
    }

    public void observeLifeCycle(Lifecycle lifecycle) {
        if (lifecycle != null) {
            this.observedLifecycle = lifecycle;
        }
    }

    public Lifecycle getObservedLifecycle() {
        return this.observedLifecycle;
    }

    @Override // com.ss.android.videoshop.api.e
    public void onProgressUpdate(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, int i2) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onProgressUpdate(videoStateInquirer2, playEntity, i, i2);
        }
    }

    @Override // com.ss.android.videoshop.api.e
    public void onVideoSizeChanged(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, int i2) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        if (this.mVideoViewContainer.getVideoWidth() * this.mVideoViewContainer.getVideoHeight() == 0) {
            this.mVideoViewContainer.setVideoSize(i, i2);
        }
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onVideoSizeChanged(videoStateInquirer2, playEntity, i, i2);
        }
    }

    @Override // com.ss.android.videoshop.api.e
    public void onEngineInitPlay(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        LogTracer.INS.addTrace(this.playEntity, Trace.createTrace("OnEngineInitPlay", PathID.PLAY, 6));
        if (this.useBlackCover) {
            UIUtils.setViewVisibility(this.blackCoverView, 0);
        }
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onEngineInitPlay(videoStateInquirer2, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.api.e
    public void onFirstPlayStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onFirstPlayStart(videoStateInquirer2, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.api.e
    public void onEnginePlayStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        LogTracer.INS.addTrace(this.playEntity, Trace.createTrace("OnEnginePlayStart", PathID.PLAY, 6));
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onEnginePlayStart(videoStateInquirer2, playEntity, i);
        }
    }

    @Override // com.ss.android.videoshop.api.e
    public void onFetchVideoModel(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, boolean z) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onFetchVideoModel(videoStateInquirer2, playEntity, z);
        }
    }

    @Override // com.ss.android.videoshop.api.e
    public void onPrepare(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onPrepare(videoStateInquirer2, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.api.e
    public void onPrepared(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onPrepared(videoStateInquirer2, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.api.e
    public void onPreRenderStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onPreRenderStart(videoStateInquirer2, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.api.e
    public void onRenderStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        UIUtils.setViewVisibility(this.blackCoverView, 8);
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onRenderStart(videoStateInquirer2, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.api.e
    public void onFrameDraw(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, Map map) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onFrameDraw(videoStateInquirer2, playEntity, i, map2);
        }
    }

    @Override // com.ss.android.videoshop.api.e
    public void onVideoPlay(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onVideoPlay(videoStateInquirer2, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.api.e
    public void onVideoPause(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onVideoPause(videoStateInquirer2, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.api.e
    public void onPlaybackStateChanged(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        if (i == 0 || i == 2) {
            this.videoStopTimeStamp = System.currentTimeMillis();
        }
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onPlaybackStateChanged(videoStateInquirer2, playEntity, i);
        }
    }

    @Override // com.ss.android.videoshop.api.e
    public void onLoadStateChanged(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onLoadStateChanged(videoStateInquirer2, playEntity, i);
        }
    }

    @Override // com.ss.android.videoshop.api.e
    public void onBufferStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onBufferStart(videoStateInquirer2, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.api.e
    public void onBufferCount(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onBufferCount(videoStateInquirer2, playEntity, i);
        }
    }

    @Override // com.ss.android.videoshop.api.e
    public void onBufferingUpdate(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onBufferingUpdate(videoStateInquirer2, playEntity, i);
        }
    }

    @Override // com.ss.android.videoshop.api.e
    public void onBufferEnd(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onBufferEnd(videoStateInquirer2, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.api.e
    public void onStreamChanged(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onStreamChanged(videoStateInquirer2, playEntity, i);
        }
    }

    @Override // com.ss.android.videoshop.api.e
    public void onVideoPreCompleted(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onVideoPreCompleted(videoStateInquirer2, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.api.e
    public void onVideoCompleted(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onVideoCompleted(videoStateInquirer2, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.api.e
    public void onVideoPreRelease(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        this.playBackParams = null;
        IVideoView iVideoView = this.mVideoView;
        if (iVideoView != null) {
            iVideoView.setPlayEntity(null);
        }
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onVideoPreRelease(videoStateInquirer2, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.api.e
    public void onVideoReleased(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        if (this.useBlackCover) {
            UIUtils.setViewVisibility(this.blackCoverView, 0);
        }
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onVideoReleased(videoStateInquirer2, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.api.e
    public void onError(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, Error error) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Error error2 = (Error) ZeusTransformUtils.wrapperContextForParams(error, Error.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onError(videoStateInquirer2, playEntity, error2);
        }
    }

    @Override // com.ss.android.videoshop.api.e
    public void onResolutionChanged(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, Resolution resolution, boolean z) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Resolution resolution2 = (Resolution) ZeusTransformUtils.wrapperContextForParams(resolution, Resolution.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onResolutionChanged(videoStateInquirer2, playEntity, resolution2, z);
        }
    }

    @Override // com.ss.android.videoshop.api.e
    public void onResolutionChangedByQuality(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, String str, boolean z, boolean z2) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onResolutionChangedByQuality(videoStateInquirer2, playEntity, str, z, z2);
        }
    }

    @Override // com.ss.android.videoshop.api.b
    public void onPreFullScreen(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, IVideoContext iVideoContext, boolean z, int i, boolean z2, boolean z3) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        IVideoContext iVideoContext2 = (IVideoContext) ZeusTransformUtils.wrapperContextForParams(iVideoContext, IVideoContext.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onPreFullScreen(videoStateInquirer2, playEntity, iVideoContext2, z, i, z2, z3);
        }
    }

    @Override // com.ss.android.videoshop.api.e
    public void onVideoStatusException(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onVideoStatusException(videoStateInquirer2, playEntity, i);
        }
    }

    @Override // com.ss.android.videoshop.api.e
    public void onPreVideoSeek(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, long j) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onPreVideoSeek(videoStateInquirer2, playEntity, j);
        }
    }

    @Override // com.ss.android.videoshop.api.e
    public void onVideoSeekStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, long j) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onVideoSeekStart(videoStateInquirer2, playEntity, j);
        }
    }

    @Override // com.ss.android.videoshop.api.e
    public void onVideoSeekComplete(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, boolean z) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onVideoSeekComplete(videoStateInquirer2, playEntity, z);
        }
    }

    @Override // com.ss.android.videoshop.api.e
    public void onRenderSeekComplete(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, boolean z) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onVideoSeekComplete(videoStateInquirer2, playEntity, z);
        }
    }

    @Override // com.ss.android.videoshop.api.e
    public void onVideoReplay(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        LogTracer.INS.addTrace(this.playEntity, Trace.createTrace("OnVideoReplay", PathID.PLAY, 6));
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onVideoReplay(videoStateInquirer2, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.api.e
    public void onVideoRetry(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        LogTracer.INS.addTrace(this.playEntity, Trace.createTrace("OnVideoRetry", PathID.PLAY, 6));
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onVideoRetry(videoStateInquirer2, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.api.e
    public void onVideoStreamBitrateChanged(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, Resolution resolution, int i) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Resolution resolution2 = (Resolution) ZeusTransformUtils.wrapperContextForParams(resolution, Resolution.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onVideoStreamBitrateChanged(videoStateInquirer2, playEntity, resolution2, i);
        }
    }

    @Override // com.ss.android.videoshop.api.e
    public void onVideoEngineInfos(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, VideoEngineInfos videoEngineInfos) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        VideoEngineInfos videoEngineInfos2 = (VideoEngineInfos) ZeusTransformUtils.wrapperContextForParams(videoEngineInfos, VideoEngineInfos.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onVideoEngineInfos(videoStateInquirer2, playEntity, videoEngineInfos2);
        }
    }

    @Override // com.ss.android.videoshop.api.c
    public void onBarrageMaskCallback(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, String str) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onBarrageMaskCallback(videoStateInquirer2, playEntity, i, str);
        }
    }

    @Override // com.ss.android.videoshop.api.c
    public void onExternalSubtitlesCallback(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, String str) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onExternalSubtitlesCallback(videoStateInquirer2, playEntity, i, str);
        }
    }

    @Override // com.ss.android.videoshop.api.c
    public void onSubSwitchCompletedCallback(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, int i2) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onSubSwitchCompletedCallback(videoStateInquirer2, playEntity, i, i2);
        }
    }

    @Override // com.ss.android.videoshop.api.c
    public void onExternalSubtitlesPathInfoCallback(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, String str, Error error) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Error error2 = (Error) ZeusTransformUtils.wrapperContextForParams(error, Error.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onExternalSubtitlesPathInfoCallback(videoStateInquirer2, playEntity, str, error2);
        }
    }

    @Override // com.ss.android.videoshop.api.b
    public void onFullScreen(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, boolean z, int i, boolean z2, boolean z3) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            ((IVideoPlayListener) ZeusTransformUtils.preCheckCast(it.next(), IVideoPlayListener.class, "com.byted.broadcast.lite")).onFullScreen(videoStateInquirer2, playEntity, z, i, z2, z3);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayConfiger
    public VideoInfo selectVideoInfoToPlay(VideoRef videoRef) {
        VideoInfo videoInfo;
        VideoRef videoRef2 = (VideoRef) ZeusTransformUtils.wrapperContextForParams(videoRef, VideoRef.class, "com.byted.broadcast.lite");
        IVideoPlayConfiger iVideoPlayConfiger = this.videoPlayConfiger;
        if (iVideoPlayConfiger != null) {
            videoInfo = iVideoPlayConfiger.selectVideoInfoToPlay(videoRef2);
        } else {
            videoInfo = VideoClarityUtils.getVideoInfo(videoRef2, Resolution.Standard.getIndex());
        }
        updateVideoSize(videoInfo);
        return videoInfo;
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayConfiger
    public VideoInfo selectVideoInfoToPlay(VideoModel videoModel) {
        VideoInfo videoInfo;
        VideoModel videoModel2 = (VideoModel) ZeusTransformUtils.wrapperContextForParams(videoModel, VideoModel.class, "com.byted.broadcast.lite");
        LogTracer.INS.addTrace(this.playEntity, Trace.createTrace("SelectVideoInfoToPlay", PathID.PLAY, 6));
        VideoRef videoRef = videoModel2 != null ? videoModel2.getVideoRef() : null;
        IVideoPlayConfiger iVideoPlayConfiger = this.videoPlayConfiger;
        if (iVideoPlayConfiger != null) {
            videoInfo = iVideoPlayConfiger.selectVideoInfoToPlay(videoModel2);
        } else {
            videoInfo = VideoClarityUtils.getVideoInfo(videoRef, Resolution.Standard.getIndex());
        }
        updateVideoSize(videoInfo);
        return videoInfo;
    }

    public void updateVideoSize(VideoInfo videoInfo) {
        VideoInfo videoInfo2 = (VideoInfo) ZeusTransformUtils.wrapperContextForParams(videoInfo, VideoInfo.class, "com.byted.broadcast.lite");
        if (videoInfo2 == null || videoInfo2.getResolution() == Resolution.Auto) {
            return;
        }
        LogTracer.INS.addTrace(this.playEntity, Trace.createTrace("UpdateVideoSize", PathID.PLAY, 6));
        int valueInt = videoInfo2.getValueInt(1);
        int valueInt2 = videoInfo2.getValueInt(2);
        VideoLogger.d(TAG, "selectVideoInfoToPlay width:" + valueInt + " height:" + valueInt2);
        this.mVideoViewContainer.setVideoSize(valueInt, valueInt2);
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayConfiger
    public boolean interceptPlay(NetworkUtils.NetworkType networkType) {
        IVideoPlayConfiger iVideoPlayConfiger = this.videoPlayConfiger;
        if (iVideoPlayConfiger != null) {
            return iVideoPlayConfiger.interceptPlay(networkType);
        }
        return false;
    }

    public void setTryToInterceptPlay(boolean z) {
        this.tryToInterceptPlay = z;
        IVideoController iVideoController = this.videoController;
        if (iVideoController != null) {
            iVideoController.setTryToInterceptPlay(z);
        }
    }

    public long getVideoStopTimeStamp() {
        return this.videoStopTimeStamp;
    }

    @Override // com.ss.android.videoshop.api.e
    public void onUpdateVideoSize(VideoInfo videoInfo) {
        VideoInfo videoInfo2 = (VideoInfo) ZeusTransformUtils.wrapperContextForParams(videoInfo, VideoInfo.class, "com.byted.broadcast.lite");
        if (videoInfo2 != null) {
            LogTracer.INS.addTrace(this.playEntity, Trace.createTrace("OnUpdateVideoSize", PathID.PLAY, 6));
            int valueInt = videoInfo2.getValueInt(1);
            int valueInt2 = videoInfo2.getValueInt(2);
            VideoLogger.d(TAG, "onUpdateVideoSize width:" + valueInt + " height:" + valueInt2);
            this.mVideoViewContainer.setVideoSize(valueInt, valueInt2);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayConfigerV2
    public VideoInfo selectVideoInfoToPlayV2(VideoStateInquirer videoStateInquirer, VideoModel videoModel, PlayEntity playEntity) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        VideoModel videoModel2 = (VideoModel) ZeusTransformUtils.wrapperContextForParams(videoModel, VideoModel.class, "com.byted.broadcast.lite");
        if (!ZeusTransformUtils.instanceOf(this.videoPlayConfiger, IVideoPlayConfigerV2.class)) {
            return null;
        }
        LogTracer.INS.addTrace(playEntity, Trace.createTrace("SelectVideoInfoToPlayV2", PathID.PLAY, 6));
        VideoInfo selectVideoInfoToPlayV2 = ((IVideoPlayConfigerV2) ZeusTransformUtils.preCheckCast(this.videoPlayConfiger, IVideoPlayConfigerV2.class, "com.byted.broadcast.lite")).selectVideoInfoToPlayV2(videoStateInquirer2, videoModel2, playEntity);
        updateVideoSize(selectVideoInfoToPlayV2);
        return selectVideoInfoToPlayV2;
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayConfigerV2
    public void onVideoInfoSelected(VideoInfo videoInfo, VideoStateInquirer videoStateInquirer, VideoModel videoModel, PlayEntity playEntity) {
        VideoInfo videoInfo2 = (VideoInfo) ZeusTransformUtils.wrapperContextForParams(videoInfo, VideoInfo.class, "com.byted.broadcast.lite");
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        VideoModel videoModel2 = (VideoModel) ZeusTransformUtils.wrapperContextForParams(videoModel, VideoModel.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(this.videoPlayConfiger, IVideoPlayConfigerV2.class)) {
            LogTracer.INS.addTrace(playEntity, Trace.createTrace("OnVideoInfoSelected", PathID.PLAY, 3));
            ((IVideoPlayConfigerV2) ZeusTransformUtils.preCheckCast(this.videoPlayConfiger, IVideoPlayConfigerV2.class, "com.byted.broadcast.lite")).onVideoInfoSelected(videoInfo2, videoStateInquirer2, videoModel2, playEntity);
        }
    }

    public void applyPreTextureAlpha() {
        IVideoViewContainer iVideoViewContainer = this.mVideoViewContainer;
        if (iVideoViewContainer != null) {
            iVideoViewContainer.applyPreTextureAlpha();
        }
    }

    public void applyOptTextureAlpha() {
        IVideoViewContainer iVideoViewContainer = this.mVideoViewContainer;
        if (iVideoViewContainer != null) {
            iVideoViewContainer.applyOptTextureAlpha();
        }
    }

    public boolean isUseSurfaceView() {
        int i = this.mVideoViewType;
        return i == 1 || i == 2;
    }

    public int getVideoViewType() {
        return this.mVideoViewType;
    }

    public void setVideoViewType(int i) {
        this.mVideoViewType = i;
    }

    public int getVideoViewMarginTop() {
        IVideoViewContainer iVideoViewContainer = this.mVideoViewContainer;
        if (iVideoViewContainer != null) {
            return iVideoViewContainer.getVideoViewMarginTop();
        }
        return -1;
    }

    public void updateVideoViewLayout(int i, int i2, int i3, int i4, int i5) {
        IVideoViewContainer iVideoViewContainer = this.mVideoViewContainer;
        if (iVideoViewContainer != null) {
            IVideoView videoView = iVideoViewContainer.getVideoView();
            if (ZeusTransformUtils.instanceOf(videoView, f.class)) {
                ViewGroup.LayoutParams layoutParams = this.mVideoViewContainer.getLayoutParams();
                if (ZeusTransformUtils.instanceOf(layoutParams, FrameLayout.LayoutParams.class)) {
                    updateMarginLayoutParams((FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite"), i, i2, i3, i4, i5);
                    return;
                }
                return;
            }
            if (ZeusTransformUtils.instanceOf(videoView, TextureVideoView.class)) {
                ViewGroup.LayoutParams layoutParams2 = ((TextureVideoView) ZeusTransformUtils.preCheckCast(videoView, TextureVideoView.class, "com.byted.broadcast.lite")).getLayoutParams();
                if (ZeusTransformUtils.instanceOf(layoutParams2, FrameLayout.LayoutParams.class)) {
                    updateMarginLayoutParams((FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite"), i, i2, i3, i4, i5);
                }
            }
        }
    }

    private void updateMarginLayoutParams(FrameLayout.LayoutParams layoutParams, int i, int i2, int i3, int i4, int i5) {
        VideoLogger.d(TAG, "updateMarginLayoutParams. left=" + i + ", top=" + i2 + ", right=" + i3 + ", bottom=" + i4 + ", gravity=" + i5);
        if (i >= 0) {
            layoutParams.leftMargin = i;
        }
        if (i2 >= 0) {
            layoutParams.topMargin = i2;
        }
        if (i3 >= 0) {
            layoutParams.rightMargin = i3;
        }
        if (i4 >= 0) {
            layoutParams.bottomMargin = i4;
        }
        if (i5 >= 0) {
            layoutParams.gravity = i5;
        }
    }

    public boolean isVideoShouldUseSurfaceView(PlayEntity playEntity) {
        if (VideoShop.onlyHDRUseSurfaceView) {
            ISurfaceViewConfiger iSurfaceViewConfiger = this.surfaceViewConfiger;
            if (iSurfaceViewConfiger != null) {
                return iSurfaceViewConfiger.shouldUseSurfaceView(playEntity);
            }
            return false;
        }
        return isUseSurfaceView();
    }
}

package com.ss.android.videoshop.controller;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Message;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.ss.android.socialbase.downloader.setting.DownloadSettingKeys;
import com.ss.android.videoshop.api.IPlayUrlConstructor;
import com.ss.android.videoshop.api.IVideoContext;
import com.ss.android.videoshop.api.IVideoEngineFactory;
import com.ss.android.videoshop.api.IVideoPlayConfiger;
import com.ss.android.videoshop.api.IVideoPlayConfigerV2;
import com.ss.android.videoshop.api.IVideoPlayListener;
import com.ss.android.videoshop.api.VideoShop;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.api.stub.SimpleVideoEngineFactory;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.android.videoshop.log.VideoLogger;
import com.ss.android.videoshop.log.VideoTraceState;
import com.ss.android.videoshop.log.VideoTracer;
import com.ss.android.videoshop.log.tracer.LogTracer;
import com.ss.android.videoshop.log.tracer.PathID;
import com.ss.android.videoshop.log.tracer.Trace;
import com.ss.android.videoshop.settings.PlaySettings;
import com.ss.android.videoshop.utils.VideoClarityUtils;
import com.ss.android.videoshop.utils.VideoCommonUtils;
import com.ss.texturerender.VideoSurface;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttm.player.PlaybackParams;
import com.ss.ttvideoengine.ABRListener;
import com.ss.ttvideoengine.DataSource;
import com.ss.ttvideoengine.MaskInfoListener;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.SeekCompletionListener;
import com.ss.ttvideoengine.StreamInfoListener;
import com.ss.ttvideoengine.SubInfoSimpleCallBack;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineInfoListener;
import com.ss.ttvideoengine.VideoEngineInfos;
import com.ss.ttvideoengine.VideoEngineSimpleCallback;
import com.ss.ttvideoengine.VideoInfoListener;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;
import com.ss.ttvideoengine.net.TTVNetClient;
import com.ss.ttvideoengine.utils.Error;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* compiled from: VideoController.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class j extends VideoEngineSimpleCallback implements c {
    private boolean A;
    private long B;
    private SparseArray<VideoInfo> C;
    private List<VideoInfo> D;
    private int E;
    private boolean F;
    private boolean G;
    private Error H;
    private boolean I;
    private int J;
    private boolean K;
    private boolean L;
    private boolean M;
    private boolean N;
    private boolean O;
    private boolean P;
    private int Q;
    private boolean R;
    private String S;
    private a T;
    private PlaybackParams U;
    private VideoModel V;
    private Map<String, VideoEngineInfos> W;
    private boolean X;
    private Resolution Y;
    private com.ss.android.videoshop.utils.a Z;
    private Surface a;
    private b aa;
    private com.ss.android.videoshop.controller.b.a ab;
    private long ac;
    private boolean ad;
    private int ae;
    private boolean af;
    private Runnable ag;
    private WeakHandler.IHandler ah;
    private WeakHandler ai;
    private SeekCompletionListener aj;
    private SurfaceHolder b;
    private TTVideoEngine c;

    /* renamed from: d, reason: collision with root package name */
    private PlayEntity f376d;

    /* renamed from: e, reason: collision with root package name */
    private int f377e;

    /* renamed from: f, reason: collision with root package name */
    private int f378f;

    /* renamed from: g, reason: collision with root package name */
    private TTVNetClient f379g;
    private boolean h;
    private int i;
    private boolean j;
    private boolean k;
    private boolean l;
    private boolean m;
    private IVideoPlayListener n;
    private IVideoPlayConfiger o;
    private boolean p;
    private com.ss.android.videoshop.api.stub.d q;
    private IVideoEngineFactory r;
    private Resolution s;
    private Resolution t;
    private int u;
    private int v;
    private int w;
    private int x;
    private IVideoContext y;
    private boolean z;

    private int c(boolean z) {
        return z ? 2 : 4;
    }

    static /* synthetic */ boolean a(j jVar) {
        return ((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, "com.byted.broadcast.lite")).ad;
    }

    static /* synthetic */ boolean a(j jVar, int i) {
        return ((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, "com.byted.broadcast.lite")).b(i);
    }

    static /* synthetic */ TTVideoEngine b(j jVar) {
        return ((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, "com.byted.broadcast.lite")).c;
    }

    static /* synthetic */ PlayEntity c(j jVar) {
        return ((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, "com.byted.broadcast.lite")).f376d;
    }

    static /* synthetic */ void d(j jVar) {
        ((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, "com.byted.broadcast.lite")).d();
    }

    static /* synthetic */ PlaySettings e(j jVar) {
        return ((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, "com.byted.broadcast.lite")).i();
    }

    static /* synthetic */ IVideoPlayListener f(j jVar) {
        return ((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, "com.byted.broadcast.lite")).n;
    }

    static /* synthetic */ com.ss.android.videoshop.api.stub.d g(j jVar) {
        return ((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, "com.byted.broadcast.lite")).q;
    }

    static /* synthetic */ boolean h(j jVar) {
        return ((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, "com.byted.broadcast.lite")).p;
    }

    static /* synthetic */ boolean i(j jVar) {
        return ((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, "com.byted.broadcast.lite")).z;
    }

    static /* synthetic */ WeakHandler j(j jVar) {
        return ((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, "com.byted.broadcast.lite")).ai;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VideoController.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class a implements DataSource {
        public IPlayUrlConstructor a;
        public PlayEntity b;

        private a() {
        }
    }

    public j() {
        this.f378f = 0;
        this.i = 0;
        this.A = true;
        this.I = false;
        this.J = 0;
        this.K = true;
        this.L = true;
        this.S = "";
        this.T = new a();
        this.W = new HashMap();
        this.aa = new b(this);
        this.ab = new com.ss.android.videoshop.controller.b.a(this);
        this.ac = -1L;
        this.ad = false;
        this.ae = 0;
        this.af = false;
        this.ag = new Runnable(this) { // from class: com.ss.android.videoshop.controller.j.1
            final /* synthetic */ j a;

            {
                this.a = (j) ZeusTransformUtils.wrapperContextForParams(this, j.class, "com.byted.broadcast.lite");
            }

            @Override // java.lang.Runnable
            public void run() {
                if (j.a(this.a)) {
                    VideoLogger.d("VideoController", "playRunnable videoEngine:" + j.b(this.a) + ", vid:" + j.c(this.a).getVideoId() + ", hashCode:" + this.a.hashCode() + ", title:" + j.c(this.a).getTitle());
                } else {
                    VideoLogger.d("VideoController", "playRunnable videoEngine:" + j.b(this.a) + ", vid:" + j.c(this.a).getVideoId() + ", hashCode:" + this.a.hashCode() + ", thread:" + Thread.currentThread() + " title:" + j.c(this.a).getTitle());
                }
                j.d(this.a);
            }
        };
        this.ah = new WeakHandler.IHandler(this) { // from class: com.ss.android.videoshop.controller.j.2
            final /* synthetic */ j a;

            {
                this.a = (j) ZeusTransformUtils.wrapperContextForParams(this, j.class, "com.byted.broadcast.lite");
            }

            public void handleMsg(Message message) {
                if (AnonymousClass4.a[com.ss.android.videoshop.controller.a.a(message.what).ordinal()] != 1) {
                    return;
                }
                PlaySettings e2 = j.e(this.a);
                int progressUpdateInterval = (e2 == null || e2.getProgressUpdateInterval() <= 0) ? MediaPlayer.MEDIA_PLAYER_OPTION_SET_MDL_PROTOCOL_HANDLE : e2.getProgressUpdateInterval();
                if (j.b(this.a) != null) {
                    boolean z = message.obj != null && ((Boolean) ZeusTransformUtils.preCheckCast(message.obj, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
                    int currentPosition = this.a.getCurrentPosition();
                    int duration = j.b(this.a).getDuration();
                    if (currentPosition >= duration) {
                        currentPosition = duration;
                    }
                    if (duration > 0 && ((!z || currentPosition < progressUpdateInterval) && j.f(this.a) != null && !j.a(this.a, currentPosition))) {
                        j.f(this.a).onProgressUpdate(j.g(this.a), j.c(this.a), currentPosition, duration);
                    }
                    if (!j.h(this.a) && currentPosition > 0 && j.c(this.a) != null && !TextUtils.isEmpty(j.c(this.a).getVideoId())) {
                        com.ss.android.videoshop.f.a.a(j.c(this.a).getVideoId(), currentPosition, j.i(this.a));
                    }
                }
                if (this.a.isVideoPlayCompleted() || !this.a.isPlaying()) {
                    return;
                }
                j.j(this.a).sendMessageDelayed(j.j(this.a).obtainMessage(com.ss.android.videoshop.controller.a.UPDATE_PROGRESS.a()), progressUpdateInterval);
            }
        };
        this.ai = new WeakHandler(this.ah);
        this.aj = new SeekCompletionListener(this) { // from class: com.ss.android.videoshop.controller.j.3
            final /* synthetic */ j a;

            {
                this.a = (j) ZeusTransformUtils.wrapperContextForParams(this, j.class, "com.byted.broadcast.lite");
            }
        };
        a();
    }

    public j(IVideoContext iVideoContext) {
        IVideoContext iVideoContext2 = (IVideoContext) ZeusTransformUtils.wrapperContextForParams(iVideoContext, IVideoContext.class, "com.byted.broadcast.lite");
        this.f378f = 0;
        this.i = 0;
        this.A = true;
        this.I = false;
        this.J = 0;
        this.K = true;
        this.L = true;
        this.S = "";
        this.T = new a();
        this.W = new HashMap();
        this.aa = new b(this);
        this.ab = new com.ss.android.videoshop.controller.b.a(this);
        this.ac = -1L;
        this.ad = false;
        this.ae = 0;
        this.af = false;
        this.ag = new Runnable(this) { // from class: com.ss.android.videoshop.controller.j.1
            final /* synthetic */ j a;

            {
                this.a = (j) ZeusTransformUtils.wrapperContextForParams(this, j.class, "com.byted.broadcast.lite");
            }

            @Override // java.lang.Runnable
            public void run() {
                if (j.a(this.a)) {
                    VideoLogger.d("VideoController", "playRunnable videoEngine:" + j.b(this.a) + ", vid:" + j.c(this.a).getVideoId() + ", hashCode:" + this.a.hashCode() + ", title:" + j.c(this.a).getTitle());
                } else {
                    VideoLogger.d("VideoController", "playRunnable videoEngine:" + j.b(this.a) + ", vid:" + j.c(this.a).getVideoId() + ", hashCode:" + this.a.hashCode() + ", thread:" + Thread.currentThread() + " title:" + j.c(this.a).getTitle());
                }
                j.d(this.a);
            }
        };
        this.ah = new WeakHandler.IHandler(this) { // from class: com.ss.android.videoshop.controller.j.2
            final /* synthetic */ j a;

            {
                this.a = (j) ZeusTransformUtils.wrapperContextForParams(this, j.class, "com.byted.broadcast.lite");
            }

            public void handleMsg(Message message) {
                if (AnonymousClass4.a[com.ss.android.videoshop.controller.a.a(message.what).ordinal()] != 1) {
                    return;
                }
                PlaySettings e2 = j.e(this.a);
                int progressUpdateInterval = (e2 == null || e2.getProgressUpdateInterval() <= 0) ? MediaPlayer.MEDIA_PLAYER_OPTION_SET_MDL_PROTOCOL_HANDLE : e2.getProgressUpdateInterval();
                if (j.b(this.a) != null) {
                    boolean z = message.obj != null && ((Boolean) ZeusTransformUtils.preCheckCast(message.obj, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
                    int currentPosition = this.a.getCurrentPosition();
                    int duration = j.b(this.a).getDuration();
                    if (currentPosition >= duration) {
                        currentPosition = duration;
                    }
                    if (duration > 0 && ((!z || currentPosition < progressUpdateInterval) && j.f(this.a) != null && !j.a(this.a, currentPosition))) {
                        j.f(this.a).onProgressUpdate(j.g(this.a), j.c(this.a), currentPosition, duration);
                    }
                    if (!j.h(this.a) && currentPosition > 0 && j.c(this.a) != null && !TextUtils.isEmpty(j.c(this.a).getVideoId())) {
                        com.ss.android.videoshop.f.a.a(j.c(this.a).getVideoId(), currentPosition, j.i(this.a));
                    }
                }
                if (this.a.isVideoPlayCompleted() || !this.a.isPlaying()) {
                    return;
                }
                j.j(this.a).sendMessageDelayed(j.j(this.a).obtainMessage(com.ss.android.videoshop.controller.a.UPDATE_PROGRESS.a()), progressUpdateInterval);
            }
        };
        this.ai = new WeakHandler(this.ah);
        this.aj = new SeekCompletionListener(this) { // from class: com.ss.android.videoshop.controller.j.3
            final /* synthetic */ j a;

            {
                this.a = (j) ZeusTransformUtils.wrapperContextForParams(this, j.class, "com.byted.broadcast.lite");
            }
        };
        this.y = iVideoContext2;
        a();
    }

    private void a() {
        this.q = new com.ss.android.videoshop.api.stub.d(this, this.y);
        this.r = new SimpleVideoEngineFactory();
        this.o = new com.ss.android.videoshop.api.stub.c();
        this.Z = new com.ss.android.videoshop.utils.a();
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void play() {
        boolean z;
        IVideoPlayListener iVideoPlayListener;
        IVideoPlayConfiger iVideoPlayConfiger;
        VideoModel videoModel;
        if (this.f376d == null) {
            VideoLogger.e("VideoController", "playEntity can't be null when play");
            return;
        }
        if (this.ad) {
            VideoLogger.d("VideoController", "play videoEngine:" + this.c + ", vid:" + this.f376d.getVideoId() + ", hashCode:" + hashCode() + ", title:" + this.f376d.getTitle());
        } else {
            VideoLogger.d("VideoController", "play videoEngine:" + this.c + ", vid:" + this.f376d.getVideoId() + ", hashCode:" + hashCode() + ", thread:" + Thread.currentThread() + " title:" + this.f376d.getTitle());
        }
        VideoTracer.INS.trace(this.f376d, VideoTraceState.CONTROLLER_PLAY, null, null, this.q);
        this.J = 0;
        b();
        if (this.c == null) {
            a(false);
            z = true;
        } else {
            z = false;
        }
        Trace createTrace = Trace.createTrace("VCPlay", PathID.PLAY, 6);
        if (createTrace != null) {
            LogTracer.INS.addTrace(this.f376d, createTrace);
        }
        if (z) {
            if (createTrace != null) {
                createTrace.addData(DownloadSettingKeys.AhPlans.KEY_AH_PLAN_TYPE, "init");
            }
            boolean a2 = a(0);
            IVideoPlayListener iVideoPlayListener2 = this.n;
            if (iVideoPlayListener2 != null) {
                iVideoPlayListener2.onEngineInitPlay(this.q, this.f376d);
            }
            if (!a2) {
                d();
            } else {
                VideoTracer.INS.trace(this.f376d, VideoTraceState.CONTROLLER_INTERCEPT_INIT_PLAY, null, null, this.q);
            }
        } else if (this.N) {
            VideoLogger.d("VideoController", "prepareCalled play:" + this.f376d.getVideoId() + " title:" + this.f376d.getTitle());
            if (!this.M) {
                boolean interceptPlayWhenVideoInfoReady = (!this.F || (iVideoPlayConfiger = this.o) == null || (videoModel = this.V) == null) ? false : iVideoPlayConfiger.interceptPlayWhenVideoInfoReady(videoModel.getVideoRef());
                IVideoPlayListener iVideoPlayListener3 = this.n;
                if (iVideoPlayListener3 != null) {
                    iVideoPlayListener3.onFetchVideoModel(this.q, this.f376d, interceptPlayWhenVideoInfoReady);
                    this.n.onEngineInitPlay(this.q, this.f376d);
                }
                if (interceptPlayWhenVideoInfoReady) {
                    this.M = true;
                    VideoTracer.INS.trace(this.f376d, VideoTraceState.CONTROLLER_INTERCEPT_PREPARE_PLAY, null, null, this.q);
                    return;
                }
            }
            if (this.O) {
                if (createTrace != null) {
                    createTrace.addData(DownloadSettingKeys.AhPlans.KEY_AH_PLAN_TYPE, "prepared");
                }
                VideoLogger.d("VideoController", "prepared play:" + this.f376d.getVideoId() + " title:" + this.f376d.getTitle());
                this.P = false;
                d();
                if (!this.M && (iVideoPlayListener = this.n) != null) {
                    iVideoPlayListener.onPrepared(this.q, this.f376d);
                }
            } else {
                if (createTrace != null) {
                    createTrace.addData(DownloadSettingKeys.AhPlans.KEY_AH_PLAN_TYPE, "preparing");
                }
                this.P = true;
                VideoLogger.d("VideoController", "preparing play:" + this.f376d.getVideoId() + " title:" + this.f376d.getTitle());
                IVideoPlayListener iVideoPlayListener4 = this.n;
                if (iVideoPlayListener4 != null) {
                    if (this.G) {
                        iVideoPlayListener4.onVideoRetry(this.q, this.f376d);
                    } else if (isVideoPlayCompleted()) {
                        this.n.onVideoReplay(this.q, this.f376d);
                    }
                }
                this.Q = 5;
                IVideoPlayListener iVideoPlayListener5 = this.n;
                if (iVideoPlayListener5 != null) {
                    iVideoPlayListener5.onEnginePlayStart(this.q, this.f376d, 5);
                }
                this.ag.run();
            }
        } else {
            if (createTrace != null) {
                createTrace.addData(DownloadSettingKeys.AhPlans.KEY_AH_PLAN_TYPE, "paused");
            }
            VideoLogger.d("VideoController", "pause play:" + this.f376d.getVideoId() + " title:" + this.f376d.getTitle());
            d();
        }
        this.M = true;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void prepare() {
        boolean z;
        if (this.f376d == null) {
            VideoLogger.e("VideoController", "playEntity can't be null when prepare");
            return;
        }
        if (this.M || this.N) {
            return;
        }
        if (this.ad) {
            VideoLogger.d("VideoController", "prepare videoEngine:" + this.c + ", vid:" + this.f376d.getVideoId() + ", hashCode:" + hashCode() + ", title:" + this.f376d.getTitle());
        } else {
            VideoLogger.d("VideoController", "prepare videoEngine:" + this.c + ", vid:" + this.f376d.getVideoId() + ", hashCode:" + hashCode() + ", thread:" + Thread.currentThread() + " title:" + this.f376d.getTitle());
        }
        VideoTracer.INS.trace(this.f376d, VideoTraceState.CONTROLLER_PREPARE, null, null, this.q);
        b();
        if (this.c == null) {
            a(true);
            z = true;
        } else {
            z = false;
        }
        if (z) {
            a(1);
        }
        c();
        int i = this.f377e;
        if (i == 0) {
            this.c.setSurface(this.a);
        } else if (i == 2) {
            this.c.setSurfaceSync(this.a);
        } else {
            this.c.setSurfaceHolder((SurfaceHolder) null);
        }
        this.ac = -1L;
        this.G = false;
        if (this.c != null) {
            LogTracer.INS.addTrace(this.f376d, Trace.createTrace("VCPrepare", PathID.PLAY, 6));
            this.N = true;
            this.c.prepare();
            VideoTracer.INS.trace(this.f376d, VideoTraceState.CONTROLLER_ENGINE_PREPARE, null, null, this.q);
        }
    }

    private void b() {
        Error error;
        if (this.G) {
            if (this.c != null && (error = this.H) != null && error.internalCode != 10408 && this.H.internalCode != 50401) {
                LogTracer.INS.addTrace(this.f376d, Trace.createTrace("VCErrRelease", PathID.PLAY));
                if (!(ZeusTransformUtils.instanceOf(this.r, com.ss.android.videoshop.api.d.class) ? com.ss.android.videoshop.controller.a.c.a(this.c, ((com.ss.android.videoshop.api.d) ZeusTransformUtils.preCheckCast(this.r, com.ss.android.videoshop.api.d.class, "com.byted.broadcast.lite")).a(this.f376d), this.q, this.f376d) : false)) {
                    if (this.m) {
                        this.c.releaseAsync();
                    } else {
                        this.c.release();
                    }
                }
                a(this.c);
                this.c = null;
                VideoTracer.INS.trace(this.f376d, VideoTraceState.CONTROLLER_RELEASE_ENGINE_WHEN_ERR, null, this.H, this.q);
            }
            this.H = null;
        }
    }

    private void a(boolean z) {
        this.u = 0;
        this.v = 0;
        this.w = 0;
        this.x = 0;
        this.p = false;
        this.G = false;
        this.X = false;
        this.Y = null;
        this.s = null;
        this.E = 0;
        this.W.clear();
        this.O = false;
        b(z);
    }

    private boolean a(int i) {
        Trace createTrace = Trace.createTrace("VCSetEngineSource", PathID.PLAY, 6);
        LogTracer.INS.addTrace(this.f376d, createTrace);
        String str = i == 1 ? "try_prepare" : "try_play";
        TTVideoEngine.setForceUseLitePlayer(this.h);
        boolean z = false;
        if (this.f376d.getDirectUrlUseDataLoader() != null) {
            VideoLogger.d("VideoController", str + "_direct_url_use_data_loader");
            if (createTrace != null) {
                createTrace.addData("source", "DirectUrlUseDataLoader");
            }
            Resolution resolution = this.s;
            if (resolution != null) {
                setResolution(resolution, false);
            } else {
                a(this.f376d.getDefinition(), false);
            }
            this.c.setDirectUrlUseDataLoader(this.f376d.getDirectUrlUseDataLoader(), this.f376d.getPreloadTaskKey());
        } else if (this.f376d.getVideoModel() != null) {
            if (createTrace != null) {
                createTrace.addData("source", "VideoModel");
            }
            VideoLogger.d("VideoController", str + "_cache_video_model vid:" + this.f376d.getVideoId() + " title:" + this.f376d.getTitle());
            this.c.setVideoModel(this.f376d.getVideoModel());
            z = a(this.f376d.getVideoModel());
        } else if (!TextUtils.isEmpty(this.f376d.getLocalUrl())) {
            if (createTrace != null) {
                createTrace.addData("source", "LocalUrl");
            }
            VideoLogger.d("VideoController", str + "_local_url:" + this.f376d.getLocalUrl());
            Resolution resolution2 = this.s;
            if (resolution2 != null) {
                setResolution(resolution2, false);
            } else {
                a(this.f376d.getDefinition(), false);
            }
            this.c.setLocalURL(this.f376d.getLocalUrl());
        } else if (!TextUtils.isEmpty(this.f376d.getVideoUrl())) {
            if (createTrace != null) {
                createTrace.addData("source", "VideoUrl");
            }
            VideoLogger.d("VideoController", str + "_direct_url:" + this.f376d.getVideoUrl());
            Resolution resolution3 = this.s;
            if (resolution3 != null) {
                setResolution(resolution3, false);
            } else {
                a(this.f376d.getDefinition(), false);
            }
            this.c.setDirectURL(this.f376d.getVideoUrl());
            if (this.f376d.getCustomHeaders() != null) {
                Iterator<Map.Entry<String, String>> it = this.f376d.getCustomHeaders().entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                    this.c.setCustomHeader((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite"));
                }
            }
        } else if (this.f376d.getLocalVideoSource() != null) {
            if (createTrace != null) {
                createTrace.addData("source", "LocalSource");
            }
            VideoLogger.d("VideoController", str + "_local_source");
            Resolution resolution4 = this.s;
            if (resolution4 != null) {
                setResolution(resolution4, false);
            } else {
                a(this.f376d.getDefinition(), false);
            }
            com.ss.android.videoshop.entity.a localVideoSource = this.f376d.getLocalVideoSource();
            this.c.setDataSource(localVideoSource.a(), localVideoSource.b(), localVideoSource.c());
        } else if (!TextUtils.isEmpty(this.f376d.getMusicUrl())) {
            if (createTrace != null) {
                createTrace.addData("source", "MusicUrl");
            }
            VideoLogger.d("VideoController", str + "_music_url:" + this.f376d.getMusicUrl());
            Resolution resolution5 = this.s;
            if (resolution5 != null) {
                setResolution(resolution5, false);
            } else {
                a(this.f376d.getDefinition(), false);
            }
            this.c.setDirectURL(this.f376d.getMusicUrl());
        } else if (!TextUtils.isEmpty(this.f376d.getMusicPath())) {
            if (createTrace != null) {
                createTrace.addData("source", "MusicPath");
            }
            VideoLogger.d("VideoController", str + "_music_path:" + this.f376d.getMusicPath());
            Resolution resolution6 = this.s;
            if (resolution6 != null) {
                setResolution(resolution6, false);
            } else {
                a(this.f376d.getDefinition(), false);
            }
            this.c.setLocalURL(this.f376d.getMusicPath());
        } else {
            if (createTrace != null) {
                createTrace.addData("source", "vid");
            }
            VideoLogger.d("VideoController", str + "_vid:" + this.f376d.getVideoId() + " title:" + this.f376d.getTitle());
            this.c.setVideoID(this.f376d.getVideoId());
            Resolution resolution7 = this.s;
            if (resolution7 != null) {
                setResolution(resolution7, false);
            } else {
                a(this.f376d.getDefinition(), false);
            }
        }
        long j = this.ac;
        long j2 = 0;
        if (j > 0) {
            a(j);
        } else {
            if (this.A) {
                Long a2 = com.ss.android.videoshop.f.a.a(this.f376d.getVideoId(), this.z);
                if (a2 != null) {
                    j2 = a2.longValue();
                }
            } else {
                j2 = this.f376d.getStartPosition();
            }
            a(j2);
        }
        return z;
    }

    private void c() {
        LogTracer.INS.addTrace(this.f376d, Trace.createTrace("VCSetEngineParams", PathID.PLAY));
        if (this.ad) {
            VideoLogger.d("VideoController", "videoEngine setPlayAPIVersion. videoEngine:" + this.c + ", vid:" + this.f376d.getVideoId() + ", hashCode:" + hashCode());
        } else {
            VideoLogger.d("VideoController", "videoEngine setPlayAPIVersion. videoEngine:" + this.c + ", vid:" + this.f376d.getVideoId() + ", hashCode:" + hashCode() + ", thread:" + Thread.currentThread());
        }
        if (this.f376d.getPlayApiVersion() == 2) {
            this.c.setPlayAPIVersion(2, this.f376d.getPlayAuthToken());
        } else if (!TextUtils.isEmpty(this.f376d.getAuthorization())) {
            this.c.setPlayAPIVersion(1, this.f376d.getAuthorization());
        } else {
            this.c.setPlayAPIVersion(0, "");
        }
        if (TextUtils.isEmpty(this.f376d.getTag())) {
            this.c.setTag("");
        } else {
            this.c.setTag(this.f376d.getTag());
        }
        if (TextUtils.isEmpty(this.f376d.getSubTag())) {
            this.c.setSubTag("");
        } else {
            this.c.setSubTag(this.f376d.getSubTag());
        }
        if (this.f376d.getDataSource() != null) {
            this.c.setDataSource(this.f376d.getDataSource());
        } else {
            this.c.setDataSource(this.T);
        }
        if (!TextUtils.isEmpty(this.f376d.getEnCodedKey())) {
            this.c.setEncodedKey(this.f376d.getEnCodedKey());
        } else {
            this.c.setEncodedKey("");
        }
        if (!TextUtils.isEmpty(this.f376d.getDecryptionKey())) {
            this.c.setDecryptionKey(this.f376d.getDecryptionKey());
        } else {
            this.c.setDecryptionKey("");
        }
        PlaybackParams playbackParams = this.U;
        if (playbackParams != null) {
            this.c.setPlaybackParams(playbackParams);
        }
    }

    private void d() {
        VideoTracer.INS.trace(this.f376d, VideoTraceState.CONTROLLER_SET_PARAMS_AND_PLAY, null, null, this.q);
        c();
        IVideoPlayListener iVideoPlayListener = this.n;
        if (iVideoPlayListener != null && !this.P) {
            if (this.G) {
                iVideoPlayListener.onVideoRetry(this.q, this.f376d);
            } else if (isVideoPlayCompleted()) {
                this.n.onVideoReplay(this.q, this.f376d);
            }
        }
        e();
        this.ac = -1L;
        this.G = false;
        h();
    }

    private void e() {
        int i = this.f377e;
        if (i == 0) {
            this.c.setSurface(this.a);
        } else if (i == 2) {
            this.c.setSurfaceSync(this.a);
        } else {
            this.c.setSurfaceHolder(this.b);
        }
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void clearSurfaceIfUseSurfaceView() {
        TTVideoEngine tTVideoEngine = this.c;
        if (tTVideoEngine != null) {
            tTVideoEngine.setSurfaceSync((Surface) null);
        }
    }

    private void f() {
        int i = this.f377e;
        if (i == 0 || i == 2) {
            this.c.setSurface((Surface) null);
        } else {
            this.c.setSurfaceHolder((SurfaceHolder) null);
        }
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public Object getEngineLongOptionValue(int i) {
        TTVideoEngine tTVideoEngine = this.c;
        if (tTVideoEngine == null) {
            return null;
        }
        try {
            return Long.valueOf(tTVideoEngine.getLongOption(i));
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setEngineOption(int i, Object obj) {
        TTVideoEngine tTVideoEngine = this.c;
        if (tTVideoEngine != null) {
            if (ZeusTransformUtils.instanceOf(obj, Integer.class)) {
                tTVideoEngine.setIntOption(i, ((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, "com.byted.broadcast.lite")).intValue());
            } else if (ZeusTransformUtils.instanceOf(obj, Long.class)) {
                tTVideoEngine.setLongOption(i, ((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite")).longValue());
            } else if (ZeusTransformUtils.instanceOf(obj, String.class)) {
                tTVideoEngine.setStringOption(i, (String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
            }
        }
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public int getPlayStartType() {
        return this.Q;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public String getCurrentQualityDesc() {
        TTVideoEngine tTVideoEngine;
        TTVideoEngine tTVideoEngine2 = this.c;
        if (tTVideoEngine2 != null && !TextUtils.isEmpty(tTVideoEngine2.getCurrentQualityDesc())) {
            return this.c.getCurrentQualityDesc();
        }
        if (TextUtils.isEmpty(this.S) && (tTVideoEngine = this.c) != null && tTVideoEngine.getCurrentResolution() != null && this.V != null) {
            this.S = (String) ZeusTransformUtils.preCheckCast(com.ss.android.videoshop.g.a.a.get(this.c.getCurrentResolution()), String.class, "com.byted.broadcast.lite");
        }
        return this.S;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public boolean isCurrentAutoQuality() {
        return this.R;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public List<String> supportedQualityInfos() {
        String[] supportedQualityInfos;
        TTVideoEngine tTVideoEngine = this.c;
        if (tTVideoEngine != null && (supportedQualityInfos = tTVideoEngine.supportedQualityInfos()) != null && supportedQualityInfos.length > 0 && (supportedQualityInfos.length != 1 || !TextUtils.isEmpty(supportedQualityInfos[0]))) {
            return Arrays.asList(supportedQualityInfos);
        }
        ArrayList arrayList = new ArrayList();
        VideoModel videoModel = this.V;
        if (videoModel != null && videoModel.getVideoInfoList() != null) {
            Iterator it = this.V.getVideoInfoList().iterator();
            while (it.hasNext()) {
                VideoInfo videoInfo = (VideoInfo) ZeusTransformUtils.preCheckCast(it.next(), VideoInfo.class, "com.byted.broadcast.lite");
                if (videoInfo != null) {
                    String valueStr = videoInfo.getValueStr(32);
                    if (!TextUtils.isEmpty(valueStr)) {
                        arrayList.add(valueStr);
                    } else {
                        String str = (String) ZeusTransformUtils.preCheckCast(com.ss.android.videoshop.g.a.a.get(videoInfo.getResolution()), String.class, "com.byted.broadcast.lite");
                        if (!TextUtils.isEmpty(str) && !arrayList.contains(str)) {
                            arrayList.add(str);
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void configResolutionByQuality(boolean z, String str, boolean z2, boolean z3, String str2) {
        if (this.c != null) {
            if (!z2 || isDashSource() || b(this.V)) {
                boolean z4 = (this.R == z2 && (TextUtils.isEmpty(str) || str.equals(getCurrentQualityDesc()))) ? false : true;
                if (!z && this.n != null && ((z3 || !TextUtils.isEmpty(str)) && z4)) {
                    this.n.onResolutionChangedByQuality(this.q, this.f376d, str, z2, z3);
                }
                this.R = z2;
                if (z2) {
                    VideoLogger.d("VideoController", "setResolution Auto");
                    this.c.setIntOption(29, 1);
                    return;
                }
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                List<String> g2 = g();
                if (g2 == null || g2.size() == 0 || (g2.size() == 1 && TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(g2.get(0), CharSequence.class, "com.byted.broadcast.lite")))) {
                    Iterator<Map.Entry<Resolution, String>> it = com.ss.android.videoshop.g.a.a.entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                        if (entry != null && str.equals(entry.getValue())) {
                            Resolution resolution = (Resolution) ZeusTransformUtils.preCheckCast(entry.getKey(), Resolution.class, "com.byted.broadcast.lite");
                            if (resolution != null) {
                                this.S = str;
                                this.c.configResolution(resolution);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                this.S = str;
                HashMap hashMap = new HashMap();
                hashMap.put(32, str);
                VideoLogger.d("VideoController", "configResolutionByQuality:" + str);
                this.c.configParams(getTargetResolutionByQuality(str), hashMap);
            }
        }
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public Resolution getTargetResolutionByQuality(String str) {
        if (TextUtils.isEmpty(str)) {
            return Resolution.Standard;
        }
        Iterator<Map.Entry<Resolution, String>> it = com.ss.android.videoshop.g.a.a.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            if (entry != null && str.equals(entry.getValue())) {
                return (Resolution) ZeusTransformUtils.preCheckCast(entry.getKey(), Resolution.class, "com.byted.broadcast.lite");
            }
        }
        return Resolution.Standard;
    }

    private List<String> g() {
        String[] supportedQualityInfos;
        TTVideoEngine tTVideoEngine = this.c;
        if (tTVideoEngine != null && (supportedQualityInfos = tTVideoEngine.supportedQualityInfos()) != null && supportedQualityInfos.length > 0 && (supportedQualityInfos.length != 1 || !TextUtils.isEmpty(supportedQualityInfos[0]))) {
            return Arrays.asList(supportedQualityInfos);
        }
        ArrayList arrayList = new ArrayList();
        VideoModel videoModel = this.V;
        if (videoModel != null && videoModel.getVideoInfoList() != null) {
            Iterator it = this.V.getVideoInfoList().iterator();
            while (it.hasNext()) {
                VideoInfo videoInfo = (VideoInfo) ZeusTransformUtils.preCheckCast(it.next(), VideoInfo.class, "com.byted.broadcast.lite");
                if (videoInfo != null) {
                    String valueStr = videoInfo.getValueStr(32);
                    if (!TextUtils.isEmpty(valueStr)) {
                        arrayList.add(valueStr);
                    }
                }
            }
        }
        return arrayList;
    }

    private void a(long j) {
        if (j > 0) {
            if (this.O) {
                VideoLogger.d("VideoController", "updateStartPlayPosition videoEngine.seekTo:" + j + " vid:" + this.f376d.getVideoId());
                seekTo(j);
            } else {
                VideoLogger.d("VideoController", "videoEngine.setStartTime:" + j + " vid:" + this.f376d.getVideoId());
                this.c.setStartTime((int) j);
            }
            this.B = j;
            return;
        }
        this.B = 0L;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public boolean isShouldPlay() {
        TTVideoEngine tTVideoEngine = this.c;
        return tTVideoEngine != null && tTVideoEngine.isShouldPlay();
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public boolean isPlaying() {
        TTVideoEngine tTVideoEngine = this.c;
        return tTVideoEngine != null && tTVideoEngine.getPlaybackState() == 1;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public boolean isPaused() {
        TTVideoEngine tTVideoEngine = this.c;
        return tTVideoEngine != null && tTVideoEngine.getPlaybackState() == 2;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public boolean isStarted() {
        TTVideoEngine tTVideoEngine = this.c;
        if (tTVideoEngine != null) {
            return tTVideoEngine.isStarted();
        }
        return false;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public boolean isError() {
        TTVideoEngine tTVideoEngine = this.c;
        return tTVideoEngine != null && tTVideoEngine.getPlaybackState() == 3;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public VideoModel getVideoModel() {
        return this.V;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public boolean isVideoPlayCompleted() {
        return this.c != null && this.p;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public boolean isSystemPlayer() {
        TTVideoEngine tTVideoEngine = this.c;
        return tTVideoEngine != null && tTVideoEngine.isSystemPlayer();
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public boolean isReleased() {
        return this.c == null;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public boolean isPlayed() {
        return this.M;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public int getDuration() {
        TTVideoEngine tTVideoEngine = this.c;
        if (tTVideoEngine != null) {
            return tTVideoEngine.getDuration();
        }
        return 0;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public int getCurrentPosition() {
        return getCurrentPosition(this.l);
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public int getCurrentPosition(boolean z) {
        if (z && this.l) {
            TTVideoEngine tTVideoEngine = this.c;
            if (tTVideoEngine != null) {
                return tTVideoEngine.getCurrentPlaybackTimeAsync();
            }
            return 0;
        }
        TTVideoEngine tTVideoEngine2 = this.c;
        if (tTVideoEngine2 != null) {
            return tTVideoEngine2.getCurrentPlaybackTime();
        }
        return 0;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public float getVolume() {
        TTVideoEngine tTVideoEngine = this.c;
        if (tTVideoEngine != null) {
            return tTVideoEngine.getVolume();
        }
        return 0.0f;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public float getMaxVolume() {
        TTVideoEngine tTVideoEngine = this.c;
        if (tTVideoEngine != null) {
            return tTVideoEngine.getMaxVolume();
        }
        return 0.0f;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setVolume(float f2, float f3) {
        if (this.c != null) {
            VideoLogger.d("VideoController", "setVolume left:" + f2 + " right:" + f3);
            this.c.setVolume(f2, f3);
            if (this.ad) {
                return;
            }
            VideoTracer.INS.updateVolume(this.f376d, getMaxVolume(), f2);
        }
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setAsyncPosition(boolean z) {
        this.l = z;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setAsyncRelease(boolean z) {
        this.m = z;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setVideoMethodOpt(boolean z) {
        this.ad = z;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setPlaybackParams(PlaybackParams playbackParams) {
        this.U = playbackParams;
        TTVideoEngine tTVideoEngine = this.c;
        if (tTVideoEngine == null || playbackParams == null) {
            return;
        }
        tTVideoEngine.setPlaybackParams(playbackParams);
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public PlaybackParams getPlaybackParams() {
        return this.U;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void pause() {
        StringBuilder sb = new StringBuilder();
        sb.append("pause_video vid:");
        PlayEntity playEntity = this.f376d;
        sb.append(playEntity != null ? playEntity.getVideoId() : "entity null");
        sb.append(" hashCode:");
        sb.append(hashCode());
        sb.append(" title:");
        PlayEntity playEntity2 = this.f376d;
        sb.append(playEntity2 != null ? playEntity2.getTitle() : "entity null");
        VideoLogger.d("VideoController", sb.toString());
        VideoTracer.INS.trace(this.f376d, VideoTraceState.CONTROLLER_PAUSE, null, null, this.q);
        LogTracer.INS.addTrace(this.f376d, Trace.createTrace("VCPause", PathID.PLAY, 6));
        TTVideoEngine tTVideoEngine = this.c;
        if (tTVideoEngine != null) {
            tTVideoEngine.pause();
        }
        j();
        this.Z.b();
    }

    private void b(boolean z) {
        TTVideoEngine tTVideoEngine;
        boolean instanceOf = ZeusTransformUtils.instanceOf(this.r, com.ss.android.videoshop.api.d.class);
        if (this.c != null) {
            f();
            if (!(instanceOf ? com.ss.android.videoshop.controller.a.c.a(this.c, ((com.ss.android.videoshop.api.d) ZeusTransformUtils.preCheckCast(this.r, com.ss.android.videoshop.api.d.class, "com.byted.broadcast.lite")).a(this.f376d), this.q, this.f376d, false) : false)) {
                if (this.m) {
                    this.c.releaseAsync();
                } else {
                    this.c.release();
                }
            }
            a(this.c);
        }
        LogTracer.INS.addTrace(this.f376d, Trace.createTrace("CreateEngine", PathID.PLAY));
        if (instanceOf) {
            com.ss.android.videoshop.api.d dVar = (com.ss.android.videoshop.api.d) ZeusTransformUtils.preCheckCast(this.r, com.ss.android.videoshop.api.d.class, "com.byted.broadcast.lite");
            com.ss.android.videoshop.controller.a.a a2 = dVar.a(this.f376d) != -1 ? com.ss.android.videoshop.controller.a.c.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(VideoShop.getAppContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), dVar.a(), dVar.b(), dVar.a(this.f376d), this.q, this.f376d) : null;
            if (a2 == null) {
                this.af = false;
                tTVideoEngine = new TTVideoEngine((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(VideoShop.getAppContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), dVar.a(), dVar.b());
            } else {
                TTVideoEngine tTVideoEngine2 = a2.a;
                this.af = a2.f346d == 2;
                tTVideoEngine = tTVideoEngine2;
            }
            this.c = ((com.ss.android.videoshop.api.d) ZeusTransformUtils.preCheckCast(this.r, com.ss.android.videoshop.api.d.class, "com.byted.broadcast.lite")).a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(VideoShop.getAppContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), tTVideoEngine, this.f376d, this.y);
        } else {
            this.c = this.r.newVideoEngine((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(VideoShop.getAppContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.f378f, this.f376d, this.y);
        }
        TTVideoEngine tTVideoEngine3 = this.c;
        Objects.requireNonNull(tTVideoEngine3, "video engine can't be null");
        TTVNetClient tTVNetClient = this.f379g;
        if (tTVNetClient != null) {
            tTVideoEngine3.setNetworkClient(tTVNetClient);
        }
        this.c.setVideoEngineSimpleCallback(this);
        this.c.setMaskInfoListener(this.aa);
        this.c.setSubInfoCallBack(this.ab);
        this.c.setVideoInfoListener(this);
        this.c.setStreamInfoListener(this);
        this.c.setVideoEngineInfoListener(this);
        VideoTracer.INS.trace(this.f376d, VideoTraceState.CONTROLLER_CREATE_ENGINE, null, null, this.q);
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void cleanVideoEngine() {
        TTVideoEngine tTVideoEngine = this.c;
        if (tTVideoEngine != null) {
            tTVideoEngine.setNetworkClient((TTVNetClient) null);
            this.c.setVideoEngineSimpleCallback((VideoEngineSimpleCallback) null);
            this.c.setVideoInfoListener((VideoInfoListener) null);
            this.c.setMaskInfoListener((MaskInfoListener) null);
            this.c.setSubInfoCallBack((SubInfoSimpleCallBack) null);
        }
        TTVideoEngine tTVideoEngine2 = this.c;
        if (tTVideoEngine2 != null) {
            TTVNetClient tTVNetClient = this.f379g;
            if (tTVNetClient != null) {
                tTVideoEngine2.setNetworkClient(tTVNetClient);
            }
            this.c.setVideoEngineSimpleCallback(this);
            this.c.setVideoInfoListener(this);
        }
        this.c = null;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setVideoEngine(TTVideoEngine tTVideoEngine) {
        TTVideoEngine tTVideoEngine2 = (TTVideoEngine) ZeusTransformUtils.wrapperContextForParams(tTVideoEngine, TTVideoEngine.class, "com.byted.broadcast.lite");
        TTVideoEngine tTVideoEngine3 = this.c;
        if (tTVideoEngine3 != null) {
            tTVideoEngine3.setNetworkClient((TTVNetClient) null);
            this.c.setVideoEngineSimpleCallback((VideoEngineSimpleCallback) null);
            this.c.setVideoInfoListener((VideoInfoListener) null);
            this.c.setMaskInfoListener((MaskInfoListener) null);
            this.c.setSubInfoCallBack((SubInfoSimpleCallBack) null);
        }
        this.c = tTVideoEngine2;
        if (tTVideoEngine2 != null) {
            TTVNetClient tTVNetClient = this.f379g;
            if (tTVNetClient != null) {
                tTVideoEngine2.setNetworkClient(tTVNetClient);
            }
            this.c.setVideoEngineSimpleCallback(this);
            this.c.setVideoInfoListener(this);
            this.c.setMaskInfoListener(this.aa);
            this.c.setSubInfoCallBack(this.ab);
        }
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public TTVideoEngine getVideoEngine() {
        return this.c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VideoController.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class b implements MaskInfoListener {
        private WeakReference<j> a;

        public b(j jVar) {
            this.a = new WeakReference<>((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, "com.byted.broadcast.lite"));
        }
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public VideoSnapshotInfo fetchVideoSnapshotInfo() {
        Resolution resolution;
        VideoSnapshotInfo videoSnapshotInfo = new VideoSnapshotInfo();
        videoSnapshotInfo.setVideoEngine(this.c);
        videoSnapshotInfo.setPlayCompleted(this.p);
        videoSnapshotInfo.setPlayEntity(this.f376d);
        videoSnapshotInfo.setCurrentResolution(this.s);
        videoSnapshotInfo.setResolutionCount(this.E);
        videoSnapshotInfo.setPlaybackParams(this.U);
        videoSnapshotInfo.setVideoInfos(this.C);
        SparseArray<VideoInfo> sparseArray = this.C;
        videoSnapshotInfo.setCurrentVideoInfo((sparseArray == null || (resolution = this.s) == null) ? null : (VideoInfo) ZeusTransformUtils.preCheckCast(sparseArray.get(resolution.getIndex()), VideoInfo.class, "com.byted.broadcast.lite"));
        videoSnapshotInfo.setLoop(this.k);
        videoSnapshotInfo.setAsyncRelease(this.m);
        return videoSnapshotInfo;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void resumeVideoSnapshotInfo(VideoSnapshotInfo videoSnapshotInfo) {
        if (videoSnapshotInfo == null) {
            return;
        }
        setVideoEngine(videoSnapshotInfo.getVideoEngine());
        this.p = videoSnapshotInfo.isPlayCompleted();
        this.f376d = videoSnapshotInfo.getPlayEntity();
        this.s = videoSnapshotInfo.getCurrentResolution();
        this.E = videoSnapshotInfo.getResolutionCount();
        this.U = videoSnapshotInfo.getPlaybackParams();
        this.C = videoSnapshotInfo.getVideoInfos();
        this.k = videoSnapshotInfo.isLoop();
        this.m = videoSnapshotInfo.isAsyncRelease();
        this.T.b = this.f376d;
    }

    private void h() {
        String str;
        IVideoPlayConfiger iVideoPlayConfiger;
        if (this.c != null) {
            try {
                if (this.F && ((this.C != null || this.D != null) && (iVideoPlayConfiger = this.o) != null && iVideoPlayConfiger.interceptPlay(NetworkUtils.getNetworkTypeFast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(VideoShop.getAppContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))))) {
                    VideoLogger.d("VideoController", "intercept play");
                    VideoTracer.INS.trace(this.f376d, VideoTraceState.CONTROLLER_INTERCEPT_DO_PLAY, null, null, this.q);
                    return;
                }
                if (isVideoPlayCompleted()) {
                    this.Q = 3;
                    str = "replay";
                } else if (isPaused()) {
                    this.Q = 2;
                    str = "pause2play";
                } else if (this.P) {
                    this.Q = 5;
                    str = "preparing2play";
                } else if (this.O) {
                    this.Q = 4;
                    str = "prepared2play";
                } else if (this.af) {
                    this.Q = 6;
                    str = "stop2play";
                } else {
                    this.Q = 1;
                    str = "release2play";
                }
                VideoLogger.d("VideoController", "doPlay mute:" + this.j);
                this.c.setIsMute(this.j);
                setRenderMode(this.i);
                this.c.setLooping(this.k);
                this.p = false;
                if (!this.ad) {
                    VideoLogger.d("VideoController", "play volume:" + this.c.getVolume() + " max volume:" + this.c.getMaxVolume());
                }
                if (this.N) {
                    this.c.setIntOption(100, 1);
                }
                Trace createTrace = Trace.createTrace("EnginePlay", PathID.PLAY, 6);
                if (createTrace != null) {
                    createTrace.addData(DownloadSettingKeys.AhPlans.KEY_AH_PLAN_TYPE, str);
                    LogTracer.INS.addTrace(this.f376d, createTrace);
                }
                this.c.play();
                IVideoPlayListener iVideoPlayListener = this.n;
                if (iVideoPlayListener != null && !this.P) {
                    iVideoPlayListener.onEnginePlayStart(this.q, this.f376d, this.Q);
                }
                VideoTracer.INS.trace(this.f376d, VideoTraceState.CONTROLLER_DO_ENGINE_PLAY, null, null, this.q);
            } catch (Exception e2) {
                Logger.throwException(e2);
            }
        }
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setRenderMode(int i) {
        this.i = i;
        TTVideoEngine tTVideoEngine = this.c;
        if (tTVideoEngine != null) {
            tTVideoEngine.setIntOption(4, i);
        }
    }

    /* compiled from: VideoController.java */
    /* renamed from: com.ss.android.videoshop.controller.j$4, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[com.ss.android.videoshop.controller.a.values().length];
            a = iArr;
            try {
                iArr[com.ss.android.videoshop.controller.a.UPDATE_PROGRESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    private boolean b(int i) {
        boolean z = false;
        if (i <= 0) {
            return false;
        }
        PlaySettings i2 = i();
        int progressUpdateFilterInterval = (i2 == null || i2.getProgressUpdateFilterInterval() <= 0) ? 0 : i2.getProgressUpdateFilterInterval();
        if (progressUpdateFilterInterval <= 0) {
            return false;
        }
        int i3 = i - (i % progressUpdateFilterInterval);
        int i4 = progressUpdateFilterInterval + i3;
        int i5 = this.ae;
        if (i5 >= i3 && i5 < i4) {
            z = true;
        }
        this.ae = i;
        return z;
    }

    private PlaySettings i() {
        PlayEntity playEntity = this.f376d;
        if (playEntity != null) {
            return playEntity.getPlaySettings();
        }
        return null;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void resumeProgressUpdate() {
        WeakHandler weakHandler = this.ai;
        if (weakHandler != null) {
            weakHandler.sendEmptyMessage(com.ss.android.videoshop.controller.a.UPDATE_PROGRESS.a());
        }
    }

    private void j() {
        WeakHandler weakHandler = this.ai;
        if (weakHandler != null) {
            weakHandler.removeMessages(com.ss.android.videoshop.controller.a.UPDATE_PROGRESS.a());
        }
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void seekTo(long j) {
        String str;
        IVideoPlayListener iVideoPlayListener = this.n;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onPreVideoSeek(this.q, this.f376d, j);
        }
        TTVideoEngine tTVideoEngine = this.c;
        if (tTVideoEngine != null) {
            this.I = j >= ((long) tTVideoEngine.getDuration());
        }
        StringBuilder sb = new StringBuilder();
        sb.append("seek:");
        if (this.I) {
            str = "end";
        } else {
            str = "" + j;
        }
        sb.append(str);
        VideoLogger.d("VideoController", sb.toString());
        if (this.c == null) {
            return;
        }
        VideoTracer.INS.trace(this.f376d, VideoTraceState.CONTROLLER_SEEK, null, null, this.q);
        LogTracer.INS.addTrace(this.f376d, Trace.createTrace("VCSeekTo", PathID.SEEK, 6));
        this.K = false;
        j();
        this.c.seekTo((int) j, this.aj);
        IVideoPlayListener iVideoPlayListener2 = this.n;
        if (iVideoPlayListener2 != null) {
            iVideoPlayListener2.onVideoSeekStart(this.q, this.f376d, j);
        }
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void release() {
        PlayEntity playEntity;
        if (isReleased()) {
            return;
        }
        this.Z.b();
        VideoLogger.d("VideoController", "releaseEngineEnabled:" + this.L + ", asyncRelease:" + this.m + ", vid:" + this.f376d.getVideoId() + " title:" + this.f376d.getTitle());
        VideoTracer.INS.trace(this.f376d, VideoTraceState.CONTROLLER_RELEASE, null, null, this.q);
        TTVideoEngine tTVideoEngine = this.c;
        if (tTVideoEngine != null) {
            int intOption = tTVideoEngine.getIntOption(83) + this.c.getIntOption(84);
            this.v = this.c.getWatchedDuration() - this.u;
            this.x = intOption - this.w;
        }
        IVideoPlayListener iVideoPlayListener = this.n;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onVideoPreRelease(this.q, this.f376d);
        }
        j();
        if (!this.p) {
            long currentPosition = getCurrentPosition();
            if (currentPosition > 0 && (playEntity = this.f376d) != null && !TextUtils.isEmpty(playEntity.getVideoId())) {
                com.ss.android.videoshop.f.a.a(this.f376d.getVideoId(), currentPosition, this.z);
                VideoLogger.d("VideoController", "Release Vid:" + this.f376d.getVideoId() + " Push Pos:" + currentPosition);
            }
        }
        this.O = false;
        this.p = false;
        this.s = null;
        this.u = 0;
        this.v = 0;
        this.w = 0;
        this.x = 0;
        this.ac = -1L;
        this.C = null;
        this.D = null;
        this.G = false;
        this.H = null;
        this.Y = null;
        boolean z = this.X;
        this.X = false;
        this.V = null;
        this.E = 0;
        this.U = null;
        this.W.clear();
        this.M = false;
        this.N = false;
        this.P = false;
        this.S = "";
        TTVideoEngine tTVideoEngine2 = this.c;
        if (tTVideoEngine2 != null && this.L) {
            f();
            if (!(ZeusTransformUtils.instanceOf(this.r, com.ss.android.videoshop.api.d.class) ? com.ss.android.videoshop.controller.a.c.a(tTVideoEngine2, ((com.ss.android.videoshop.api.d) ZeusTransformUtils.preCheckCast(this.r, com.ss.android.videoshop.api.d.class, "com.byted.broadcast.lite")).a(this.f376d), this.q, this.f376d, z) : false)) {
                if (this.m) {
                    tTVideoEngine2.releaseAsync();
                } else {
                    tTVideoEngine2.release();
                }
            }
            a(tTVideoEngine2);
        }
        this.c = null;
        IVideoPlayListener iVideoPlayListener2 = this.n;
        if (iVideoPlayListener2 != null) {
            iVideoPlayListener2.onVideoReleased(this.q, this.f376d);
        }
        Trace createTrace = Trace.createTrace("VCRelease", PathID.PLAY, 6);
        if (createTrace != null) {
            Object businessInfo = VideoCommonUtils.getBusinessInfo(this.f376d, "release_reason");
            if (ZeusTransformUtils.instanceOf(businessInfo, String.class)) {
                createTrace.addData("reason", (String) ZeusTransformUtils.preCheckCast(businessInfo, String.class, "com.byted.broadcast.lite"));
            }
            LogTracer.INS.addTrace(this.f376d, createTrace);
        }
        VideoLogger.reportVideoTrace(LogTracer.INS.getTracesJson(this.f376d));
    }

    private void a(TTVideoEngine tTVideoEngine) {
        TTVideoEngine tTVideoEngine2 = (TTVideoEngine) ZeusTransformUtils.wrapperContextForParams(tTVideoEngine, TTVideoEngine.class, "com.byted.broadcast.lite");
        if (tTVideoEngine2 != null) {
            tTVideoEngine2.setVideoEngineSimpleCallback((VideoEngineSimpleCallback) null);
            tTVideoEngine2.setVideoInfoListener((VideoInfoListener) null);
            tTVideoEngine2.setStreamInfoListener((StreamInfoListener) null);
            tTVideoEngine2.setVideoEngineInfoListener((VideoEngineInfoListener) null);
            tTVideoEngine2.setABRListener((ABRListener) null);
            tTVideoEngine2.setMaskInfoListener((MaskInfoListener) null);
            tTVideoEngine2.setSubInfoCallBack((SubInfoSimpleCallBack) null);
        }
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public boolean isReleaseEngineEnabled() {
        return this.L;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setReleaseEngineEnabled(boolean z) {
        this.L = z;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setSurface(Surface surface) {
        if (this.a != surface) {
            this.a = surface;
            TTVideoEngine tTVideoEngine = this.c;
            if (tTVideoEngine != null) {
                int i = this.f377e;
                if (i == 0) {
                    tTVideoEngine.setSurface(surface);
                } else if (i == 2) {
                    tTVideoEngine.setSurfaceSync(surface);
                }
            }
        }
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setVideoViewType(int i) {
        this.f377e = i;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setSurfaceHolder(SurfaceHolder surfaceHolder) {
        SurfaceHolder surfaceHolder2 = (SurfaceHolder) ZeusTransformUtils.wrapperContextForParams(surfaceHolder, SurfaceHolder.class, "com.byted.broadcast.lite");
        if (this.b != surfaceHolder2) {
            this.b = surfaceHolder2;
            TTVideoEngine tTVideoEngine = this.c;
            if (tTVideoEngine != null) {
                if (this.N && !this.M) {
                    tTVideoEngine.setSurfaceHolderSync(surfaceHolder2);
                    VideoSurface textureSurface = this.c.getTextureSurface();
                    if (textureSurface != null) {
                        textureSurface.setIntOption(25, 1);
                        return;
                    }
                    return;
                }
                tTVideoEngine.setSurfaceHolder(surfaceHolder2);
            }
        }
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setPlayerType(int i) {
        this.f378f = i;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setMute(boolean z) {
        this.j = z;
        if (this.c != null) {
            VideoLogger.d("VideoController", "setMute:" + z);
            this.c.setIsMute(z);
        }
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setLoop(boolean z) {
        this.k = z;
        TTVideoEngine tTVideoEngine = this.c;
        if (tTVideoEngine != null) {
            tTVideoEngine.setLooping(z);
        }
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public boolean isLoop() {
        return this.k;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setTtvNetClient(TTVNetClient tTVNetClient) {
        this.f379g = (TTVNetClient) ZeusTransformUtils.wrapperContextForParams(tTVNetClient, TTVNetClient.class, "com.byted.broadcast.lite");
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setForceUseLitePlayer(boolean z) {
        this.h = z;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setShouldMarkPushTime(boolean z) {
        this.z = z;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setPlayEntity(PlayEntity playEntity) {
        this.f376d = playEntity;
        this.T.b = playEntity;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public PlayEntity getPlayEntity() {
        return this.f376d;
    }

    private String a(VideoInfo videoInfo) {
        VideoInfo videoInfo2 = (VideoInfo) ZeusTransformUtils.wrapperContextForParams(videoInfo, VideoInfo.class, "com.byted.broadcast.lite");
        if (videoInfo2 == null) {
            return null;
        }
        return videoInfo2.getValueStr(8) + ", size:" + videoInfo2.getValueInt(1) + "*" + videoInfo2.getValueInt(2) + ", definition:" + videoInfo2.getValueStr(7);
    }

    public boolean a(VideoModel videoModel) {
        IVideoPlayConfiger iVideoPlayConfiger;
        PlayEntity playEntity;
        VideoModel videoModel2 = (VideoModel) ZeusTransformUtils.wrapperContextForParams(videoModel, VideoModel.class, "com.byted.broadcast.lite");
        boolean z = false;
        if (videoModel2 == null) {
            return false;
        }
        LogTracer.INS.addTrace(this.f376d, Trace.createTrace("VCOnFetchedVideoInfo", PathID.PLAY, 6));
        this.V = videoModel2;
        VideoRef videoRef = videoModel2.getVideoRef();
        this.C = VideoClarityUtils.getSupportVideoInfos(videoRef);
        this.D = b(videoRef);
        IVideoPlayConfiger iVideoPlayConfiger2 = this.o;
        if (iVideoPlayConfiger2 != null) {
            VideoInfo videoInfo = null;
            if (ZeusTransformUtils.instanceOf(iVideoPlayConfiger2, IVideoPlayConfigerV2.class)) {
                IVideoPlayConfigerV2 iVideoPlayConfigerV2 = (IVideoPlayConfigerV2) ZeusTransformUtils.preCheckCast(this.o, IVideoPlayConfigerV2.class, "com.byted.broadcast.lite");
                videoInfo = iVideoPlayConfigerV2.selectVideoInfoToPlayV2(this.q, videoModel2, this.f376d);
                iVideoPlayConfigerV2.onVideoInfoSelected(videoInfo, this.q, videoModel2, this.f376d);
            }
            if (videoInfo == null) {
                videoInfo = this.o.selectVideoInfoToPlay(videoModel2);
            }
            if (videoInfo == null) {
                videoInfo = this.o.selectVideoInfoToPlay(videoRef);
            }
            if (videoInfo != null) {
                VideoLogger.d("VideoController", "get_video_info:" + a(videoInfo));
                if (c(videoModel2) && videoInfo.getResolution() == Resolution.Auto) {
                    Resolution resolution = Resolution.Auto;
                    this.s = resolution;
                    this.R = true;
                    setResolution(resolution, false);
                    a(videoRef);
                } else {
                    String valueStr = videoInfo.getValueStr(7);
                    this.S = videoInfo.getValueStr(32);
                    this.R = false;
                    this.s = VideoClarityUtils.DefinitionToResolution(valueStr);
                    PlayEntity playEntity2 = this.f376d;
                    if (playEntity2 != null && playEntity2.isUseQualityToChooseVideoInfo() && TextUtils.isEmpty(this.S)) {
                        this.S = (String) ZeusTransformUtils.preCheckCast(com.ss.android.videoshop.g.a.a.get(this.s), String.class, "com.byted.broadcast.lite");
                    }
                    if (!TextUtils.isEmpty(this.S) && (playEntity = this.f376d) != null && playEntity.isUseQualityToChooseVideoInfo()) {
                        configResolutionByQuality(true, this.S, false, false, "");
                        a(valueStr, false, false);
                    } else {
                        a(valueStr, false);
                    }
                }
            } else {
                a(videoRef);
            }
            if (VideoShop.isDebug()) {
                VideoLogger.d("VideoController", "VideoInfos:" + a(this.C));
                VideoLogger.d("VideoController", "Selected VideoInfo:" + a(videoModel2, videoInfo));
            }
        }
        c(videoRef);
        if (this.F && (iVideoPlayConfiger = this.o) != null) {
            z = iVideoPlayConfiger.interceptPlayWhenVideoInfoReady(videoRef);
        }
        IVideoPlayListener iVideoPlayListener = this.n;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onFetchVideoModel(this.q, this.f376d, z);
        }
        return z;
    }

    private String a(VideoModel videoModel, VideoInfo videoInfo) {
        VideoModel videoModel2 = (VideoModel) ZeusTransformUtils.wrapperContextForParams(videoModel, VideoModel.class, "com.byted.broadcast.lite");
        VideoInfo videoInfo2 = (VideoInfo) ZeusTransformUtils.wrapperContextForParams(videoInfo, VideoInfo.class, "com.byted.broadcast.lite");
        if (videoInfo2 == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        if (c(videoModel2) && videoInfo2.getResolution() == Resolution.Auto) {
            sb.append("[res:Auto]");
        } else {
            sb.append("[");
            String valueStr = videoInfo2.getValueStr(7);
            String valueStr2 = videoInfo2.getValueStr(32);
            int valueInt = videoInfo2.getValueInt(3);
            sb.append("(res:");
            sb.append(valueStr);
            sb.append("),");
            sb.append("(quality:");
            sb.append(valueStr2);
            sb.append("),");
            sb.append("(br:");
            sb.append(valueInt);
            sb.append(")]");
        }
        return sb.toString();
    }

    private String a(SparseArray<VideoInfo> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            VideoInfo videoInfo = (VideoInfo) ZeusTransformUtils.preCheckCast(sparseArray.valueAt(i), VideoInfo.class, "com.byted.broadcast.lite");
            if (videoInfo != null) {
                sb.append("[");
                String valueStr = videoInfo.getValueStr(7);
                String valueStr2 = videoInfo.getValueStr(32);
                int valueInt = videoInfo.getValueInt(3);
                sb.append("(res:");
                sb.append(valueStr);
                sb.append("),");
                sb.append("(quality:");
                sb.append(valueStr2);
                sb.append("),");
                sb.append("(br:");
                sb.append(valueInt);
                sb.append(")],");
            }
        }
        if (sb.length() >= 1) {
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb.toString();
    }

    private void a(VideoRef videoRef) {
        VideoRef videoRef2 = (VideoRef) ZeusTransformUtils.wrapperContextForParams(videoRef, VideoRef.class, "com.byted.broadcast.lite");
        if (this.n == null || videoRef2 == null) {
            return;
        }
        for (Resolution resolution : Resolution.getAllResolutions()) {
            VideoInfo videoInfo = videoRef2.getVideoInfo(resolution, (Map) null);
            if (videoInfo != null) {
                int valueInt = videoInfo.getValueInt(1);
                if (videoInfo.getValueInt(2) > 0 && valueInt > 0) {
                    this.n.onUpdateVideoSize(videoInfo);
                    return;
                }
            }
        }
    }

    private List<VideoInfo> b(VideoRef videoRef) {
        VideoRef videoRef2 = (VideoRef) ZeusTransformUtils.wrapperContextForParams(videoRef, VideoRef.class, "com.byted.broadcast.lite");
        ArrayList arrayList = new ArrayList();
        if (videoRef2 != null && videoRef2.getVideoInfoList() != null) {
            Iterator it = videoRef2.getVideoInfoList().iterator();
            while (it.hasNext()) {
                VideoInfo videoInfo = (VideoInfo) ZeusTransformUtils.preCheckCast(it.next(), VideoInfo.class, "com.byted.broadcast.lite");
                if (!TextUtils.isEmpty(videoInfo.getValueStr(7))) {
                    arrayList.add(videoInfo);
                }
            }
        }
        return arrayList;
    }

    private void c(VideoRef videoRef) {
        SparseArray<VideoInfo> supportVideoInfos = VideoClarityUtils.getSupportVideoInfos((VideoRef) ZeusTransformUtils.wrapperContextForParams(videoRef, VideoRef.class, "com.byted.broadcast.lite"));
        int i = 0;
        for (int size = supportVideoInfos.size() - 1; size >= 0; size--) {
            if (((VideoInfo) ZeusTransformUtils.preCheckCast(supportVideoInfos.valueAt(size), VideoInfo.class, "com.byted.broadcast.lite")) != null) {
                i++;
            }
        }
        this.E = i;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setResolution(int i, boolean z) {
        Resolution resolution;
        Resolution[] values = Resolution.values();
        int length = values.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                resolution = null;
                break;
            }
            resolution = values[i2];
            if (i == resolution.getIndex()) {
                break;
            } else {
                i2++;
            }
        }
        setResolution(resolution, z);
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setStartTime(int i) {
        TTVideoEngine tTVideoEngine = this.c;
        if (tTVideoEngine != null) {
            tTVideoEngine.setStartTime(i);
        }
    }

    private void a(String str, boolean z) {
        a(str, z, true);
    }

    private void a(String str, boolean z, boolean z2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        a(VideoClarityUtils.DefinitionToResolution(str), z, z2);
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setResolution(Resolution resolution, boolean z) {
        a((Resolution) ZeusTransformUtils.wrapperContextForParams(resolution, Resolution.class, "com.byted.broadcast.lite"), z, true);
    }

    private void a(Resolution resolution, boolean z, boolean z2) {
        boolean z3;
        Resolution resolution2;
        Resolution resolution3 = (Resolution) ZeusTransformUtils.wrapperContextForParams(resolution, Resolution.class, "com.byted.broadcast.lite");
        if (resolution3 == null) {
            return;
        }
        if (this.s != resolution3) {
            Trace createTrace = Trace.createTrace("SetResolution", PathID.PLAY, 6);
            if (createTrace != null) {
                createTrace.addData("resolution", resolution3.toString());
                LogTracer.INS.addTrace(this.f376d, createTrace);
            }
            z3 = true;
        } else {
            z3 = false;
        }
        this.t = resolution3;
        if (this.s == null) {
            this.s = resolution3;
        }
        if (resolution3 == Resolution.Auto) {
            this.s = Resolution.Auto;
        } else if (this.s == Resolution.Auto && (resolution2 = this.t) == this.Y) {
            this.s = resolution2;
        }
        IVideoPlayListener iVideoPlayListener = this.n;
        if (iVideoPlayListener != null && z3) {
            iVideoPlayListener.onResolutionChanged(this.q, this.f376d, resolution3, z);
        }
        if (this.c != null) {
            if (resolution3 == Resolution.Auto && z2) {
                VideoLogger.d("VideoController", "setResolution Auto");
                this.c.setIntOption(29, 1);
            } else if (z2) {
                StringBuilder sb = new StringBuilder();
                sb.append("setResolution:");
                sb.append(resolution3);
                sb.append(" title:");
                PlayEntity playEntity = this.f376d;
                sb.append(playEntity == null ? "entity null" : playEntity.getTitle());
                VideoLogger.d("VideoController", sb.toString());
                this.c.configResolution(resolution3);
            }
            this.R = resolution3 == Resolution.Auto;
            if (!this.N || this.X) {
                return;
            }
            this.s = resolution3;
        }
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setVideoPlayListener(IVideoPlayListener iVideoPlayListener) {
        this.n = (IVideoPlayListener) ZeusTransformUtils.wrapperContextForParams(iVideoPlayListener, IVideoPlayListener.class, "com.byted.broadcast.lite");
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setVideoEngineFactory(IVideoEngineFactory iVideoEngineFactory) {
        IVideoEngineFactory iVideoEngineFactory2 = (IVideoEngineFactory) ZeusTransformUtils.wrapperContextForParams(iVideoEngineFactory, IVideoEngineFactory.class, "com.byted.broadcast.lite");
        if (iVideoEngineFactory2 != null) {
            this.r = iVideoEngineFactory2;
        }
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public VideoStateInquirer getVideoStateInquirer() {
        return this.q;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setVideoPlayConfiger(IVideoPlayConfiger iVideoPlayConfiger) {
        this.o = (IVideoPlayConfiger) ZeusTransformUtils.wrapperContextForParams(iVideoPlayConfiger, IVideoPlayConfiger.class, "com.byted.broadcast.lite");
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public int getWatchedDuration() {
        TTVideoEngine tTVideoEngine = this.c;
        if (tTVideoEngine != null) {
            return tTVideoEngine.getWatchedDuration();
        }
        return 0;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public int getWatchedDurationForLastLoop() {
        if (this.c != null) {
            return this.v;
        }
        return 0;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public int getEarDurationForLastLoop() {
        if (this.c != null) {
            return this.x;
        }
        return 0;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setRememberVideoPosition(boolean z) {
        this.A = z;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public long getStartPlayPosition() {
        return this.B;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public SparseArray<VideoInfo> getVideoInfos() {
        return this.C;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public List<VideoInfo> getAllVideoInfoList() {
        return this.D;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public VideoInfo getCurrentVideoInfo() {
        TTVideoEngine tTVideoEngine = this.c;
        if (tTVideoEngine != null && !TextUtils.isEmpty(tTVideoEngine.getCurrentQualityDesc()) && this.D != null) {
            String currentQualityDesc = this.c.getCurrentQualityDesc();
            Iterator<VideoInfo> it = this.D.iterator();
            while (it.hasNext()) {
                VideoInfo videoInfo = (VideoInfo) ZeusTransformUtils.preCheckCast(it.next(), VideoInfo.class, "com.byted.broadcast.lite");
                if (currentQualityDesc.equals(videoInfo.getValueStr(32))) {
                    return videoInfo;
                }
            }
        }
        Resolution resolution = getResolution();
        if (resolution == Resolution.Auto) {
            resolution = getAutoResolution();
        }
        if (this.C == null || resolution == null) {
            return null;
        }
        for (int i = 0; i < this.C.size(); i++) {
            VideoInfo videoInfo2 = (VideoInfo) ZeusTransformUtils.preCheckCast(this.C.valueAt(i), VideoInfo.class, "com.byted.broadcast.lite");
            if (videoInfo2 != null && videoInfo2.getResolution() == resolution && videoInfo2.getMediatype() == VideoRef.TYPE_VIDEO) {
                return videoInfo2;
            }
        }
        for (int i2 = 0; i2 < this.C.size(); i2++) {
            VideoInfo videoInfo3 = (VideoInfo) ZeusTransformUtils.preCheckCast(this.C.valueAt(i2), VideoInfo.class, "com.byted.broadcast.lite");
            if (videoInfo3 != null && videoInfo3.getResolution() == resolution) {
                return videoInfo3;
            }
        }
        return null;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public Resolution getResolution() {
        return this.s;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public Resolution getAutoResolution() {
        Resolution currentResolution;
        TTVideoEngine tTVideoEngine = this.c;
        if (tTVideoEngine != null && (currentResolution = tTVideoEngine.getCurrentResolution()) != null && this.Y != currentResolution) {
            this.Y = currentResolution;
        }
        return this.Y;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public int getResolutionCount() {
        return this.E;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public boolean isTryToInterceptPlay() {
        return this.F;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setTryToInterceptPlay(boolean z) {
        this.F = z;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setPlayUrlConstructor(IPlayUrlConstructor iPlayUrlConstructor) {
        IPlayUrlConstructor iPlayUrlConstructor2 = (IPlayUrlConstructor) ZeusTransformUtils.wrapperContextForParams(iPlayUrlConstructor, IPlayUrlConstructor.class, "com.byted.broadcast.lite");
        if (iPlayUrlConstructor2 != null) {
            this.T.a = iPlayUrlConstructor2;
        }
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public VideoEngineInfos getVideoEngineInfos(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (VideoEngineInfos) ZeusTransformUtils.preCheckCast(this.W.get(str), VideoEngineInfos.class, "com.byted.broadcast.lite");
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public boolean isRenderStarted() {
        return this.X;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public boolean isDashSource() {
        TTVideoEngine tTVideoEngine = this.c;
        return tTVideoEngine != null && tTVideoEngine.isDashSource();
    }

    public boolean b(VideoModel videoModel) {
        VideoModel videoModel2 = (VideoModel) ZeusTransformUtils.wrapperContextForParams(videoModel, VideoModel.class, "com.byted.broadcast.lite");
        if (videoModel2 == null) {
            return false;
        }
        if (videoModel2.isDashSource()) {
            return true;
        }
        if (videoModel2.isMp4Source()) {
            return ((c(false) >> 2) & 1) == 1 && videoModel2.isSupportBash();
        }
        return false;
    }

    private boolean c(VideoModel videoModel) {
        return isDashSource() || b((VideoModel) ZeusTransformUtils.wrapperContextForParams(videoModel, VideoModel.class, "com.byted.broadcast.lite"));
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public boolean isSupportRealAbr() {
        return c(this.V);
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void openTextureRenderSR(boolean z) {
        TTVideoEngine tTVideoEngine = this.c;
        if (tTVideoEngine != null) {
            tTVideoEngine.openTextureSR(true, z);
        }
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public boolean isPlayUsedSR() {
        TTVideoEngine tTVideoEngine = this.c;
        if (tTVideoEngine != null) {
            return tTVideoEngine.isplaybackUsedSR();
        }
        return false;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public boolean isLoading() {
        TTVideoEngine tTVideoEngine = this.c;
        return tTVideoEngine != null && tTVideoEngine.getLoadState() == 2;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public Bitmap captureVideoCurrentFrame() {
        TTVideoEngine tTVideoEngine;
        if (isReleased() || (tTVideoEngine = this.c) == null) {
            return null;
        }
        return tTVideoEngine.saveFrame();
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public boolean isPrepared() {
        return this.O;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public boolean isUseSurfaceView() {
        int i = this.f377e;
        return i == 1 || i == 2;
    }
}

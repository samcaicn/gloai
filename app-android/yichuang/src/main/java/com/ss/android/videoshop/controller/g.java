package com.ss.android.videoshop.controller;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.ss.android.socialbase.downloader.constants.DBDefinition;
import com.ss.android.videoshop.api.IPlayUrlConstructor;
import com.ss.android.videoshop.api.IVideoContext;
import com.ss.android.videoshop.api.IVideoEngineFactory;
import com.ss.android.videoshop.api.IVideoPlayConfiger;
import com.ss.android.videoshop.api.IVideoPlayConfigerV2;
import com.ss.android.videoshop.api.IVideoPlayListener;
import com.ss.android.videoshop.api.VideoShop;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.api.stub.SimpleVideoEngineFactory;
import com.ss.android.videoshop.controller.e;
import com.ss.android.videoshop.controller.k;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.android.videoshop.log.VideoLogger;
import com.ss.android.videoshop.log.VideoTraceState;
import com.ss.android.videoshop.log.VideoTracer;
import com.ss.android.videoshop.settings.PlaySettings;
import com.ss.android.videoshop.utils.GlobalHandler;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttm.player.PlaybackParams;
import com.ss.ttvideoengine.DataSource;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineInfos;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;
import com.ss.ttvideoengine.net.TTVNetClient;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: RefactorVideoController.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class g implements IVideoController, f {
    private int A;
    private boolean B;
    private boolean C;
    private PlaybackParams D;
    private int E;
    private a F;
    private k G;
    private final WeakHandler.IHandler H;
    private final WeakHandler I;
    private WeakHandler.IHandler J;
    private final WeakHandler K;
    private IVideoContext a;
    private PlayEntity b;
    private VideoStateInquirer c;

    /* renamed from: d, reason: collision with root package name */
    private IVideoPlayListener f370d;

    /* renamed from: e, reason: collision with root package name */
    private IVideoPlayConfiger f371e;

    /* renamed from: f, reason: collision with root package name */
    private TTVNetClient f372f;

    /* renamed from: g, reason: collision with root package name */
    private IVideoEngineFactory f373g;
    private com.ss.android.videoshop.controller.d.b h;
    private com.ss.android.videoshop.controller.d.a i;
    private com.ss.android.videoshop.controller.c.b j;
    private d k;
    private i l;
    private Surface m;
    private SurfaceHolder n;
    private int o;
    private int p;
    private boolean q;
    private int r;
    private boolean s;
    private boolean t;
    private boolean u;
    private boolean v;
    private boolean w;
    private boolean x;
    private boolean y;
    private boolean z;

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void cleanVideoEngine() {
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setVideoMethodOpt(boolean z) {
    }

    static /* synthetic */ void a(g gVar, int i, Map map) {
        gVar.a(i, (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: RefactorVideoController.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    private static class a implements DataSource {
        public IPlayUrlConstructor a;
        public PlayEntity b;

        private a() {
        }
    }

    public g() {
        this(null);
    }

    public g(IVideoContext iVideoContext) {
        IVideoContext iVideoContext2 = (IVideoContext) ZeusTransformUtils.wrapperContextForParams(iVideoContext, IVideoContext.class, "com.byted.broadcast.lite");
        this.p = 0;
        this.r = 0;
        this.x = true;
        this.z = false;
        this.A = 0;
        this.B = true;
        this.C = true;
        this.E = 0;
        this.F = new a();
        WeakHandler.IHandler iHandler = new WeakHandler.IHandler() { // from class: com.ss.android.videoshop.controller.g.1
            public void handleMsg(Message message) {
                if (AnonymousClass3.a[com.ss.android.videoshop.controller.a.a(message.what).ordinal()] != 1) {
                    return;
                }
                PlaySettings playSettings = g.this.b != null ? g.this.b.getPlaySettings() : null;
                int progressUpdateInterval = (playSettings == null || playSettings.getProgressUpdateInterval() <= 0) ? MediaPlayer.MEDIA_PLAYER_OPTION_SET_MDL_PROTOCOL_HANDLE : playSettings.getProgressUpdateInterval();
                if (!g.this.h.o()) {
                    boolean z = message.obj != null && ((Boolean) ZeusTransformUtils.preCheckCast(message.obj, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
                    int currentPosition = g.this.getCurrentPosition();
                    int h = g.this.i.h();
                    if (currentPosition >= h) {
                        currentPosition = h;
                    }
                    if (h > 0 && ((!z || currentPosition < progressUpdateInterval) && g.this.f370d != null && !g.this.a(currentPosition))) {
                        g.this.f370d.onProgressUpdate(g.this.c, g.this.b, currentPosition, h);
                    }
                    if (!g.this.h.n() && currentPosition > 0 && g.this.b != null && !TextUtils.isEmpty(g.this.b.getVideoId())) {
                        com.ss.android.videoshop.f.a.a(g.this.b.getVideoId(), currentPosition, g.this.w);
                    }
                }
                if (g.this.h.n() || !g.this.h.l()) {
                    return;
                }
                g.this.I.sendMessageDelayed(g.this.I.obtainMessage(com.ss.android.videoshop.controller.a.UPDATE_PROGRESS.a()), progressUpdateInterval);
            }
        };
        this.H = iHandler;
        this.I = new WeakHandler(iHandler);
        this.J = new WeakHandler.IHandler() { // from class: com.ss.android.videoshop.controller.g.2
            public void handleMsg(Message message) {
                switch (message.what) {
                    case 1001:
                        g.a(g.this, message.arg1, ZeusTransformUtils.instanceOf(message.obj, Map.class) ? (Map) ZeusTransformUtils.preCheckCast(message.obj, Map.class, "com.byted.broadcast.lite") : null);
                        return;
                    case 1002:
                        g.this.a(message.getData());
                        return;
                    case 1003:
                        g.this.o();
                        return;
                    case 1004:
                        g.this.b(message.getData());
                        return;
                    case 1005:
                        g.this.c(message.getData());
                        return;
                    default:
                        return;
                }
            }
        };
        Handler weakHandler = new WeakHandler(GlobalHandler.getMainHandler().getLooper(), this.J);
        this.K = weakHandler;
        this.a = iVideoContext2;
        i iVar = new i();
        this.l = iVar;
        iVar.a(this);
        this.c = new h(iVideoContext2, this);
        this.h = new com.ss.android.videoshop.controller.d.b();
        this.i = new com.ss.android.videoshop.controller.d.a();
        this.j = new com.ss.android.videoshop.controller.c.b();
        d dVar = new d();
        this.k = dVar;
        dVar.a(this);
        this.k.a(weakHandler);
        this.c = new com.ss.android.videoshop.api.stub.d(this, iVideoContext2);
        this.f373g = new SimpleVideoEngineFactory();
        this.f371e = new com.ss.android.videoshop.api.stub.c();
    }

    public com.ss.android.videoshop.controller.d.b i() {
        return this.h;
    }

    public com.ss.android.videoshop.controller.d.a j() {
        return this.i;
    }

    public com.ss.android.videoshop.controller.c.c k() {
        return this.j.b();
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setPlayEntity(PlayEntity playEntity) {
        this.b = playEntity;
        this.F.b = playEntity;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void play() {
        if (this.b == null) {
            VideoLogger.e("RefactorVideoController", "playEntity can't be null when play");
            return;
        }
        VideoLogger.d("RefactorVideoController", "play videoEngine:" + this.l.e() + ", vid:" + this.b.getVideoId() + ", hashCode:" + hashCode() + ", title:" + this.b.getTitle());
        if (this.h.b()) {
            this.f370d.onVideoRetry(this.c, this.b);
            l();
        }
        this.A = 0;
        if (this.l.a()) {
            return;
        }
        if (this.h.g()) {
            if (this.h.n()) {
                this.f370d.onVideoReplay(this.c, this.b);
            }
            g();
            return;
        }
        if (this.h.h()) {
            IVideoPlayListener iVideoPlayListener = this.f370d;
            if (iVideoPlayListener != null) {
                iVideoPlayListener.onFetchVideoModel(this.c, this.b, false);
                this.f370d.onEngineInitPlay(this.c, this.b);
            }
            if (this.h.i()) {
                VideoLogger.d("RefactorVideoController", "prepared play:" + this.b.getVideoId() + " title:" + this.b.getTitle());
                this.l.c();
                IVideoPlayListener iVideoPlayListener2 = this.f370d;
                if (iVideoPlayListener2 != null) {
                    iVideoPlayListener2.onPrepared(this.c, this.b);
                    return;
                }
                return;
            }
            VideoLogger.d("RefactorVideoController", "preparing play:" + this.b.getVideoId() + " title:" + this.b.getTitle());
            if (this.f370d != null) {
                if (this.h.q()) {
                    this.f370d.onVideoRetry(this.c, this.b);
                } else if (isVideoPlayCompleted()) {
                    this.f370d.onVideoReplay(this.c, this.b);
                }
            }
            this.l.c();
            return;
        }
        g();
    }

    private void l() {
        this.l.a(this.v, true);
        this.k.a();
        this.i.a();
        this.h.a();
        this.j.a();
        this.G = null;
    }

    @Override // com.ss.android.videoshop.controller.f
    public void a() {
        TTVideoEngine newVideoEngine;
        if (ZeusTransformUtils.instanceOf(this.f373g, com.ss.android.videoshop.api.d.class)) {
            com.ss.android.videoshop.api.d dVar = (com.ss.android.videoshop.api.d) ZeusTransformUtils.preCheckCast(this.f373g, com.ss.android.videoshop.api.d.class, "com.byted.broadcast.lite");
            newVideoEngine = new TTVideoEngine((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(VideoShop.getAppContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), dVar.a(), dVar.b());
            ((com.ss.android.videoshop.api.d) ZeusTransformUtils.preCheckCast(this.f373g, com.ss.android.videoshop.api.d.class, "com.byted.broadcast.lite")).a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(VideoShop.getAppContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), newVideoEngine, this.b, this.a);
        } else {
            newVideoEngine = this.f373g.newVideoEngine((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(VideoShop.getAppContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.p, this.b, this.a);
        }
        a(newVideoEngine);
    }

    private void a(TTVideoEngine tTVideoEngine) {
        TTVideoEngine tTVideoEngine2 = (TTVideoEngine) ZeusTransformUtils.wrapperContextForParams(tTVideoEngine, TTVideoEngine.class, "com.byted.broadcast.lite");
        this.l.a(tTVideoEngine2);
        this.k.a(tTVideoEngine2);
        this.i.a(tTVideoEngine2);
        this.h.a(tTVideoEngine2);
    }

    @Override // com.ss.android.videoshop.controller.f
    public k b() {
        k.a aVar = new k.a();
        if (this.b.getDirectUrlUseDataLoader() != null) {
            aVar.a(5).a(new Pair<>(this.b.getDirectUrlUseDataLoader(), this.b.getPreloadTaskKey()));
        } else if (this.b.getVideoModel() != null) {
            aVar.a(2).a(this.b.getVideoModel());
        } else if (!TextUtils.isEmpty(this.b.getLocalUrl())) {
            aVar.a(3).b(this.b.getLocalUrl());
        } else if (!TextUtils.isEmpty(this.b.getVideoUrl())) {
            aVar.a(4).c(this.b.getVideoUrl());
        } else if (!TextUtils.isEmpty(this.b.getMusicUrl())) {
            aVar.a(4).c(this.b.getMusicUrl());
        } else if (!TextUtils.isEmpty(this.b.getMusicPath())) {
            aVar.a(3).b(this.b.getMusicPath());
        } else if (this.b.getLocalVideoSource() != null) {
            aVar.a(6).a(this.b.getLocalVideoSource());
        }
        aVar.a(this.b.getVideoId()).d(this.b.getTitle());
        k a2 = aVar.a();
        this.G = a2;
        return a2;
    }

    @Override // com.ss.android.videoshop.controller.f
    public e a(boolean z) {
        this.i.a(this.x, this.w, this.b);
        return new e.a().a(this.b).a(this.t).b(this.s).a(this.D).a(this.r).a(this.f372f).a(this.b.getDataSource() != null ? this.b.getDataSource() : this.F).a(this.m).b(this.i.b()).a(z ? null : this.n).a();
    }

    @Override // com.ss.android.videoshop.controller.f
    public void e() {
        IVideoPlayListener iVideoPlayListener = this.f370d;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onEngineInitPlay(this.c, this.b);
        }
    }

    @Override // com.ss.android.videoshop.controller.f
    public void f() {
        if (this.h.h()) {
            if (this.m != null && (c() == 0 || c() == 2)) {
                setSurface(this.m);
            } else {
                SurfaceHolder surfaceHolder = this.n;
                if (surfaceHolder != null) {
                    setSurfaceHolder(surfaceHolder);
                }
            }
            this.l.a(100, (Object) 1);
        }
    }

    @Override // com.ss.android.videoshop.controller.f
    public void g() {
        IVideoPlayConfiger iVideoPlayConfiger;
        b(1);
        if (this.y && ((k().b() != null || k().c() != null) && (iVideoPlayConfiger = this.f371e) != null && iVideoPlayConfiger.interceptPlay(NetworkUtils.getNetworkTypeFast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(VideoShop.getAppContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))))) {
            VideoLogger.d("RefactorVideoController", "intercept play");
            VideoTracer.INS.trace(this.b, VideoTraceState.CONTROLLER_INTERCEPT_DO_PLAY, null, null, this.c);
            return;
        }
        this.l.h();
        IVideoPlayListener iVideoPlayListener = this.f370d;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onEnginePlayStart(this.c, this.b, getPlayStartType());
        }
        this.A = 0;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void prepare() {
        if (this.b == null) {
            VideoLogger.e("RefactorVideoController", "playEntity can't be null when prepare");
            return;
        }
        if (this.h.i() || this.h.h()) {
            return;
        }
        VideoLogger.d("RefactorVideoController", "prepare videoEngine:" + this.l.e() + ", vid:" + this.b.getVideoId() + ", hashCode:" + hashCode() + ", thread:" + Thread.currentThread() + " title:" + this.b.getTitle());
        l();
        this.l.b();
    }

    @Override // com.ss.android.videoshop.controller.f
    public void h() {
        b(2);
        this.l.j();
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void pause() {
        this.l.i();
        n();
    }

    @Override // com.ss.android.videoshop.controller.f
    public boolean a(VideoModel videoModel) {
        IVideoPlayConfiger iVideoPlayConfiger;
        VideoModel videoModel2 = (VideoModel) ZeusTransformUtils.wrapperContextForParams(videoModel, VideoModel.class, "com.byted.broadcast.lite");
        this.j.a(videoModel2);
        VideoInfo b = b(videoModel2);
        if (b == null) {
            m();
        }
        a(b);
        boolean z = false;
        if (this.y && (iVideoPlayConfiger = this.f371e) != null) {
            z = iVideoPlayConfiger.interceptPlayWhenVideoInfoReady(videoModel2.getVideoRef());
        }
        IVideoPlayListener iVideoPlayListener = this.f370d;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onFetchVideoModel(this.c, this.b, z);
        }
        if (VideoShop.isDebug()) {
            VideoLogger.d("RefactorVideoController", "Selected VideoInfo:" + com.ss.android.videoshop.controller.c.d.a(videoModel2, b));
        }
        return z;
    }

    private VideoInfo b(VideoModel videoModel) {
        VideoModel videoModel2 = (VideoModel) ZeusTransformUtils.wrapperContextForParams(videoModel, VideoModel.class, "com.byted.broadcast.lite");
        VideoInfo videoInfo = null;
        if (this.f371e == null) {
            return null;
        }
        VideoRef videoRef = videoModel2.getVideoRef();
        if (ZeusTransformUtils.instanceOf(this.f371e, IVideoPlayConfigerV2.class)) {
            IVideoPlayConfigerV2 iVideoPlayConfigerV2 = (IVideoPlayConfigerV2) ZeusTransformUtils.preCheckCast(this.f371e, IVideoPlayConfigerV2.class, "com.byted.broadcast.lite");
            videoInfo = iVideoPlayConfigerV2.selectVideoInfoToPlayV2(this.c, videoModel2, this.b);
            iVideoPlayConfigerV2.onVideoInfoSelected(videoInfo, this.c, videoModel2, this.b);
        }
        if (videoInfo == null) {
            videoInfo = this.f371e.selectVideoInfoToPlay(videoModel2);
        }
        return videoInfo == null ? this.f371e.selectVideoInfoToPlay(videoRef) : videoInfo;
    }

    private void m() {
        List videoInfoList = getVideoModel().getVideoInfoList();
        if (this.f370d == null || videoInfoList == null) {
            return;
        }
        Iterator it = videoInfoList.iterator();
        while (it.hasNext()) {
            VideoInfo videoInfo = (VideoInfo) ZeusTransformUtils.preCheckCast(it.next(), VideoInfo.class, "com.byted.broadcast.lite");
            if (videoInfo != null) {
                int valueInt = videoInfo.getValueInt(1);
                if (videoInfo.getValueInt(2) > 0 && valueInt > 0) {
                    this.f370d.onUpdateVideoSize(videoInfo);
                    return;
                }
            }
        }
    }

    public void a(VideoInfo videoInfo) {
        PlayEntity playEntity;
        VideoInfo videoInfo2 = (VideoInfo) ZeusTransformUtils.wrapperContextForParams(videoInfo, VideoInfo.class, "com.byted.broadcast.lite");
        VideoLogger.d("RefactorVideoController", "get_video_info:" + com.ss.android.videoshop.controller.c.d.a(videoInfo2));
        if (videoInfo2 == null) {
            return;
        }
        if (com.ss.android.videoshop.controller.c.d.a(k().a()) && videoInfo2.getResolution() == Resolution.Auto) {
            this.i.a(Resolution.Auto);
            setResolution(this.i.d(), false);
            return;
        }
        this.i.a(false);
        this.i.a(videoInfo2.getResolution());
        this.i.a(videoInfo2.getValueStr(32));
        PlayEntity playEntity2 = this.b;
        if (playEntity2 != null && playEntity2.isUseQualityToChooseVideoInfo() && TextUtils.isEmpty(this.i.e()) && this.i.d() != null) {
            this.i.a((String) ZeusTransformUtils.preCheckCast(com.ss.android.videoshop.g.a.a.get(this.i.d()), String.class, "com.byted.broadcast.lite"));
        }
        if (!TextUtils.isEmpty(this.i.e()) && (playEntity = this.b) != null && playEntity.isUseQualityToChooseVideoInfo()) {
            configResolutionByQuality(true, this.i.e(), false, false, "");
        } else {
            setResolution(this.i.d(), false);
        }
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setResolution(Resolution resolution, boolean z) {
        Resolution resolution2 = (Resolution) ZeusTransformUtils.wrapperContextForParams(resolution, Resolution.class, "com.byted.broadcast.lite");
        if (resolution2 == null) {
            return;
        }
        boolean z2 = this.i.d() != resolution2;
        this.i.a(resolution2);
        IVideoPlayListener iVideoPlayListener = this.f370d;
        if (iVideoPlayListener != null && z2) {
            iVideoPlayListener.onResolutionChanged(this.c, this.b, resolution2, z);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("setResolution:");
        sb.append(resolution2);
        sb.append(" title:");
        PlayEntity playEntity = this.b;
        sb.append(playEntity == null ? "entity null" : playEntity.getTitle());
        VideoLogger.d("RefactorVideoController", sb.toString());
        if (resolution2 == Resolution.Auto) {
            this.l.k();
        } else {
            this.l.a(resolution2);
        }
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void configResolutionByQuality(boolean z, String str, boolean z2, boolean z3, String str2) {
        if (!z2 || isDashSource() || com.ss.android.videoshop.controller.c.d.b(k().a())) {
            boolean z4 = false;
            boolean c = this.i.c();
            String currentQualityDesc = getCurrentQualityDesc();
            if (c != z2 || (!TextUtils.isEmpty(str) && !str.equals(currentQualityDesc))) {
                z4 = true;
            }
            if (!z && this.f370d != null && ((z3 || !TextUtils.isEmpty(str)) && z4)) {
                this.f370d.onResolutionChangedByQuality(this.c, this.b, str, z2, z3);
            }
            this.i.a(z2);
            if (z2) {
                VideoLogger.d("RefactorVideoController", "setResolution Auto");
                this.l.k();
            } else {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                com.ss.android.videoshop.controller.c.c b = this.j.b();
                Resolution a2 = b.a(str);
                this.i.a(str);
                if (b.g()) {
                    this.l.a(a2);
                } else {
                    this.l.a(str, a2);
                }
            }
        }
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void seekTo(long j) {
        String str;
        IVideoPlayListener iVideoPlayListener = this.f370d;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onPreVideoSeek(this.c, this.b, j);
        }
        this.z = j >= ((long) this.i.h());
        StringBuilder sb = new StringBuilder();
        sb.append("seek:");
        if (this.z) {
            str = "end";
        } else {
            str = "" + j;
        }
        sb.append(str);
        VideoLogger.d("RefactorVideoController", sb.toString());
        this.B = false;
        n();
        this.l.a((int) j);
        IVideoPlayListener iVideoPlayListener2 = this.f370d;
        if (iVideoPlayListener2 != null) {
            iVideoPlayListener2.onVideoSeekStart(this.c, this.b, j);
        }
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void release() {
        PlayEntity playEntity;
        if (isReleased()) {
            return;
        }
        VideoLogger.d("RefactorVideoController", "releaseEngineEnabled:" + this.C + ", asyncRelease:" + this.v + ", vid:" + this.b.getVideoId() + " title:" + this.b.getTitle());
        b(8);
        IVideoPlayListener iVideoPlayListener = this.f370d;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onVideoPreRelease(this.c, this.b);
        }
        n();
        if (!this.h.n()) {
            long currentPosition = getCurrentPosition();
            if (currentPosition > 0 && (playEntity = this.b) != null && !TextUtils.isEmpty(playEntity.getVideoId())) {
                com.ss.android.videoshop.f.a.a(this.b.getVideoId(), currentPosition, this.w);
                VideoLogger.d("RefactorVideoController", "Release Vid:" + this.b.getVideoId() + " Push Pos:" + currentPosition);
            }
        }
        this.l.a(this.v, this.C);
        this.h.a();
        this.i.a();
        this.k.a();
        this.j.a();
        IVideoPlayListener iVideoPlayListener2 = this.f370d;
        if (iVideoPlayListener2 != null) {
            iVideoPlayListener2.onVideoReleased(this.c, this.b);
        }
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setVolume(float f2, float f3) {
        this.l.a(f2, f3);
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setVideoViewType(int i) {
        this.o = i;
    }

    @Override // com.ss.android.videoshop.controller.f
    public int c() {
        return this.o;
    }

    @Override // com.ss.android.videoshop.controller.f
    public boolean d() {
        return this.h.h() && !this.h.g();
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setSurface(Surface surface) {
        this.m = surface;
        this.l.a(surface);
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setSurfaceHolder(SurfaceHolder surfaceHolder) {
        SurfaceHolder surfaceHolder2 = (SurfaceHolder) ZeusTransformUtils.wrapperContextForParams(surfaceHolder, SurfaceHolder.class, "com.byted.broadcast.lite");
        this.n = surfaceHolder2;
        this.l.a(surfaceHolder2);
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setMute(boolean z) {
        this.s = z;
        this.l.a(z);
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setStartTime(int i) {
        this.l.a(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(int i) {
        boolean z = false;
        if (i <= 0) {
            return false;
        }
        PlayEntity playEntity = this.b;
        PlaySettings playSettings = playEntity != null ? playEntity.getPlaySettings() : null;
        int progressUpdateFilterInterval = (playSettings == null || playSettings.getProgressUpdateFilterInterval() <= 0) ? 0 : playSettings.getProgressUpdateFilterInterval();
        if (progressUpdateFilterInterval <= 0) {
            return false;
        }
        int i2 = i - (i % progressUpdateFilterInterval);
        int i3 = progressUpdateFilterInterval + i2;
        int i4 = this.E;
        if (i4 >= i2 && i4 < i3) {
            z = true;
        }
        this.E = i;
        return z;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public PlayEntity getPlayEntity() {
        return this.b;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public boolean isRenderStarted() {
        return this.h.k();
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public boolean isLoop() {
        return this.i.n();
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setLoop(boolean z) {
        this.t = z;
        this.l.c(z);
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public Resolution getResolution() {
        if (this.i.c()) {
            return Resolution.Auto;
        }
        return this.i.k();
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public Resolution getAutoResolution() {
        if (this.h.o()) {
            return this.i.d();
        }
        return this.i.k();
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public int getResolutionCount() {
        return k().d();
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public boolean isDashSource() {
        return this.i.o();
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public VideoModel getVideoModel() {
        return k().a();
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setAsyncPosition(boolean z) {
        this.u = z;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setAsyncRelease(boolean z) {
        this.v = z;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setPlaybackParams(PlaybackParams playbackParams) {
        this.D = playbackParams;
        this.l.a(playbackParams);
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public PlaybackParams getPlaybackParams() {
        return this.D;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setVideoEngine(TTVideoEngine tTVideoEngine) {
        TTVideoEngine tTVideoEngine2 = (TTVideoEngine) ZeusTransformUtils.wrapperContextForParams(tTVideoEngine, TTVideoEngine.class, "com.byted.broadcast.lite");
        this.k.a();
        this.l.a(tTVideoEngine2);
        this.k.a(tTVideoEngine2);
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public TTVideoEngine getVideoEngine() {
        return this.l.e();
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setRenderMode(int i) {
        this.r = i;
        this.l.b(i);
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public boolean isReleaseEngineEnabled() {
        return this.C;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setReleaseEngineEnabled(boolean z) {
        this.C = z;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setPlayerType(int i) {
        this.p = i;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setTtvNetClient(TTVNetClient tTVNetClient) {
        this.f372f = (TTVNetClient) ZeusTransformUtils.wrapperContextForParams(tTVNetClient, TTVNetClient.class, "com.byted.broadcast.lite");
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setForceUseLitePlayer(boolean z) {
        this.q = z;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setShouldMarkPushTime(boolean z) {
        this.w = z;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setVideoPlayListener(IVideoPlayListener iVideoPlayListener) {
        this.f370d = (IVideoPlayListener) ZeusTransformUtils.wrapperContextForParams(iVideoPlayListener, IVideoPlayListener.class, "com.byted.broadcast.lite");
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setVideoEngineFactory(IVideoEngineFactory iVideoEngineFactory) {
        IVideoEngineFactory iVideoEngineFactory2 = (IVideoEngineFactory) ZeusTransformUtils.wrapperContextForParams(iVideoEngineFactory, IVideoEngineFactory.class, "com.byted.broadcast.lite");
        if (iVideoEngineFactory2 != null) {
            this.f373g = iVideoEngineFactory2;
        }
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public VideoStateInquirer getVideoStateInquirer() {
        return this.c;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setVideoPlayConfiger(IVideoPlayConfiger iVideoPlayConfiger) {
        this.f371e = (IVideoPlayConfiger) ZeusTransformUtils.wrapperContextForParams(iVideoPlayConfiger, IVideoPlayConfiger.class, "com.byted.broadcast.lite");
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setRememberVideoPosition(boolean z) {
        this.x = z;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public long getStartPlayPosition() {
        return this.i.b();
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public SparseArray<VideoInfo> getVideoInfos() {
        return k().b();
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public List<VideoInfo> getAllVideoInfoList() {
        return k().c();
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public VideoInfo getCurrentVideoInfo() {
        List<VideoInfo> c = k().c();
        if (c == null) {
            return null;
        }
        String currentQualityDesc = getCurrentQualityDesc();
        if (!TextUtils.isEmpty(currentQualityDesc)) {
            Iterator<VideoInfo> it = c.iterator();
            while (it.hasNext()) {
                VideoInfo videoInfo = (VideoInfo) ZeusTransformUtils.preCheckCast(it.next(), VideoInfo.class, "com.byted.broadcast.lite");
                if (currentQualityDesc.equals(videoInfo.getValueStr(32))) {
                    return videoInfo;
                }
            }
        }
        Resolution autoResolution = getAutoResolution();
        if (autoResolution == null) {
            return null;
        }
        Iterator<VideoInfo> it2 = c.iterator();
        while (it2.hasNext()) {
            VideoInfo videoInfo2 = (VideoInfo) ZeusTransformUtils.preCheckCast(it2.next(), VideoInfo.class, "com.byted.broadcast.lite");
            if (videoInfo2 != null && videoInfo2.getResolution() == autoResolution) {
                return videoInfo2;
            }
        }
        return null;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public boolean isTryToInterceptPlay() {
        return this.y;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setTryToInterceptPlay(boolean z) {
        this.y = z;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setPlayUrlConstructor(IPlayUrlConstructor iPlayUrlConstructor) {
        IPlayUrlConstructor iPlayUrlConstructor2 = (IPlayUrlConstructor) ZeusTransformUtils.wrapperContextForParams(iPlayUrlConstructor, IPlayUrlConstructor.class, "com.byted.broadcast.lite");
        if (iPlayUrlConstructor2 != null) {
            this.F.a = iPlayUrlConstructor2;
        }
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public VideoEngineInfos getVideoEngineInfos(String str) {
        com.ss.android.videoshop.controller.c.a d2;
        if (TextUtils.isEmpty(str) || (d2 = this.j.d()) == null || d2.a() == null) {
            return null;
        }
        return (VideoEngineInfos) ZeusTransformUtils.preCheckCast(d2.a().get(str), VideoEngineInfos.class, "com.byted.broadcast.lite");
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setEngineOption(int i, Object obj) {
        this.l.a(i, obj);
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public Resolution getTargetResolutionByQuality(String str) {
        return this.j.b().a(str);
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void setResolution(int i, boolean z) {
        for (Resolution resolution : Resolution.values()) {
            if (i == resolution.getIndex()) {
                setResolution(resolution, z);
                return;
            }
        }
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public Bitmap captureVideoCurrentFrame() {
        return this.i.t();
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void clearSurfaceIfUseSurfaceView() {
        this.l.f();
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public boolean isUseSurfaceView() {
        int i = this.o;
        return i == 1 || i == 2;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public Object getEngineLongOptionValue(int i) {
        return this.i.b(i);
    }

    /* compiled from: RefactorVideoController.java */
    /* renamed from: com.ss.android.videoshop.controller.g$3, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static /* synthetic */ class AnonymousClass3 {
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

    @Override // com.ss.android.videoshop.controller.IVideoController
    public VideoSnapshotInfo fetchVideoSnapshotInfo() {
        VideoSnapshotInfo videoSnapshotInfo = new VideoSnapshotInfo();
        videoSnapshotInfo.setVideoEngine(this.l.e());
        videoSnapshotInfo.setPlayCompleted(this.h.n());
        videoSnapshotInfo.setPlayEntity(this.b);
        videoSnapshotInfo.setCurrentResolution(this.i.d());
        videoSnapshotInfo.setResolutionCount(this.j.b().d());
        videoSnapshotInfo.setPlaybackParams(this.D);
        videoSnapshotInfo.setVideoInfos(this.j.b().b());
        videoSnapshotInfo.setCurrentVideoInfo(getCurrentVideoInfo());
        videoSnapshotInfo.setLoop(this.i.n());
        videoSnapshotInfo.setAsyncRelease(this.v);
        return videoSnapshotInfo;
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void resumeVideoSnapshotInfo(VideoSnapshotInfo videoSnapshotInfo) {
        if (videoSnapshotInfo == null) {
            return;
        }
        setVideoEngine(videoSnapshotInfo.getVideoEngine());
        this.b = videoSnapshotInfo.getPlayEntity();
        this.i.a(videoSnapshotInfo.getCurrentResolution());
        this.D = videoSnapshotInfo.getPlaybackParams();
        this.t = videoSnapshotInfo.isLoop();
        this.v = videoSnapshotInfo.isAsyncRelease();
        this.F.b = this.b;
        this.h.a(videoSnapshotInfo);
        this.j.a(videoSnapshotInfo);
    }

    private void n() {
        WeakHandler weakHandler = this.I;
        if (weakHandler != null) {
            weakHandler.removeMessages(com.ss.android.videoshop.controller.a.UPDATE_PROGRESS.a());
        }
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void resumeProgressUpdate() {
        WeakHandler weakHandler = this.I;
        if (weakHandler != null) {
            weakHandler.sendEmptyMessage(com.ss.android.videoshop.controller.a.UPDATE_PROGRESS.a());
        }
    }

    private void a(int i, Map map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        IVideoPlayListener iVideoPlayListener = this.f370d;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onFrameDraw(this.c, this.b, i, map2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Bundle bundle) {
        if (this.f370d == null || bundle == null) {
            return;
        }
        this.f370d.onBarrageMaskCallback(this.c, this.b, bundle.getInt("pts", 0), bundle.getString(DBDefinition.SEGMENT_INFO, ""));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        if (this.f370d != null) {
            this.f370d.onExternalSubtitlesPathInfoCallback(this.c, this.b, this.j.c() != null ? this.j.c().a() : null, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Bundle bundle) {
        if (this.f370d == null || bundle == null) {
            return;
        }
        this.f370d.onExternalSubtitlesCallback(this.c, this.b, bundle.getInt("pts", 0), bundle.getString(DBDefinition.SEGMENT_INFO, ""));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(Bundle bundle) {
        if (this.f370d == null || bundle == null) {
            return;
        }
        this.f370d.onSubSwitchCompletedCallback(this.c, this.b, bundle.getInt("success", 0), bundle.getInt("subId", 0));
    }

    private void b(int i) {
        a(i, (Object) null);
    }

    private void a(int i, Object obj) {
        this.h.a(i, obj);
        this.i.a(i);
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public int getPlayStartType() {
        return this.h.d();
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public String getCurrentQualityDesc() {
        return this.i.f();
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public boolean isCurrentAutoQuality() {
        return this.i.c();
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public List<String> supportedQualityInfos() {
        return this.i.a(this.j.b().c());
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public void openTextureRenderSR(boolean z) {
        this.l.b(z);
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public boolean isLoading() {
        return this.h.p();
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public boolean isPrepared() {
        return this.h.i();
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public boolean isShouldPlay() {
        return this.h.e();
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public boolean isPlaying() {
        return this.h.l();
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public boolean isPaused() {
        return this.h.m();
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public boolean isStarted() {
        return this.h.f();
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public boolean isError() {
        return this.h.q();
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public boolean isVideoPlayCompleted() {
        return this.h.n();
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public boolean isReleased() {
        return this.h.o();
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public boolean isPlayed() {
        return this.h.r();
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public boolean isPlayUsedSR() {
        return this.i.s();
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public boolean isSystemPlayer() {
        return this.i.g();
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public int getDuration() {
        return this.i.h();
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public int getCurrentPosition() {
        return getCurrentPosition(this.u);
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public int getCurrentPosition(boolean z) {
        if (z && this.u) {
            return this.i.m();
        }
        return this.i.l();
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public float getVolume() {
        return this.i.p();
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public float getMaxVolume() {
        return this.i.q();
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public int getWatchedDuration() {
        return this.i.r();
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public int getWatchedDurationForLastLoop() {
        return this.i.i();
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public int getEarDurationForLastLoop() {
        return this.i.j();
    }

    @Override // com.ss.android.videoshop.controller.IVideoController
    public boolean isSupportRealAbr() {
        return this.j.b().f() || isDashSource();
    }
}

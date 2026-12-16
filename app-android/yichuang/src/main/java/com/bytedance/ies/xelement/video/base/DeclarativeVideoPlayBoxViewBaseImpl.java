package com.bytedance.ies.xelement.video.base;

import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.livesdkapi.roomplayer.PlayerMonitorEvent;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate;
import com.bytedance.ies.xelement.LynxVideoManagerLite;
import com.bytedance.ies.xelement.video.base.b.a;
import com.ss.android.videoshop.api.IPlayUrlConstructor;
import com.ss.android.videoshop.api.IVideoPlayListener;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.android.videoshop.settings.PlaySettings;
import com.ss.ttvideoengine.utils.Error;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.ak;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.n;
import kotlin.o;
import kotlin.p;
import kotlin.t;
import kotlin.u;

/* compiled from: DeclarativeVideoPlayBoxViewBaseImpl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b$\b\u0017\u0018\u0000 l2\u00020\u00012\u00020\u0002:\u0001lB\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010/\u001a\u00020$H\u0002J\u0010\u00100\u001a\u00020\u00072\u0006\u00101\u001a\u00020\u0007H\u0002J\u0012\u00102\u001a\u00020$2\b\u00103\u001a\u0004\u0018\u000104H\u0016J\b\u00105\u001a\u00020\rH\u0016J\b\u00106\u001a\u00020$H\u0002J\b\u00107\u001a\u00020$H\u0002J\b\u00108\u001a\u00020$H\u0002J\b\u00109\u001a\u00020$H\u0002J$\u0010:\u001a\u00020$2\u0006\u0010;\u001a\u00020\u00132\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020!0 H\u0002J\b\u0010<\u001a\u00020$H\u0007J\u0010\u0010=\u001a\u00020$2\u0006\u0010>\u001a\u00020?H\u0007J\u0010\u0010@\u001a\u00020$2\u0006\u0010>\u001a\u00020?H\u0007J\b\u0010A\u001a\u00020$H\u0016J\u0014\u0010B\u001a\u0004\u0018\u00010!2\b\u0010C\u001a\u0004\u0018\u00010\u0013H\u0002J\b\u0010D\u001a\u00020$H\u0016J\b\u0010E\u001a\u00020$H\u0016J\b\u0010F\u001a\u00020$H\u0016J\u0018\u0010G\u001a\u00020$2\u000e\u0010H\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010IH\u0016J\b\u0010J\u001a\u00020$H\u0002J\b\u0010K\u001a\u00020$H\u0016J\u0018\u0010L\u001a\u00020$2\u0006\u0010M\u001a\u00020\r2\u0006\u0010N\u001a\u00020\u0007H\u0016J\u0010\u0010O\u001a\u00020$2\u0006\u0010P\u001a\u00020\u0007H\u0016J\u0010\u0010Q\u001a\u00020$2\u0006\u0010R\u001a\u00020\u0007H\u0016J\u0012\u0010S\u001a\u00020$2\b\u0010T\u001a\u0004\u0018\u00010\nH\u0016J\u0010\u0010U\u001a\u00020$2\u0006\u0010V\u001a\u00020\u0007H\u0016J\u0010\u0010W\u001a\u00020$2\u0006\u0010X\u001a\u00020\rH\u0016J\u0010\u0010Y\u001a\u00020$2\u0006\u0010Z\u001a\u00020\u0007H\u0016J\u0010\u0010[\u001a\u00020$2\u0006\u0010\\\u001a\u00020\u0007H\u0016J\u0010\u0010]\u001a\u00020$2\u0006\u0010^\u001a\u00020\u0013H\u0016J\u0010\u0010_\u001a\u00020$2\u0006\u0010`\u001a\u00020\u0013H\u0016J\u0010\u0010a\u001a\u00020$2\u0006\u0010b\u001a\u00020\u0007H\u0016J\u0010\u0010c\u001a\u00020$2\u0006\u0010d\u001a\u00020\rH\u0016J\u0010\u0010e\u001a\u00020$2\u0006\u0010f\u001a\u00020\u0007H\u0016J\u0010\u0010g\u001a\u00020$2\u0006\u0010C\u001a\u00020\u0013H\u0016Jc\u0010h\u001a\u00020$2Y\u0010i\u001aU\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020!0 ¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\"\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020$\u0018\u00010\u001cH\u0016J\u0010\u0010j\u001a\u00020$2\u0006\u0010k\u001a\u00020.H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000Ra\u0010\u001b\u001aU\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020!0 ¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\"\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020$\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006m"}, d2 = {"Lcom/bytedance/ies/xelement/video/base/DeclarativeVideoPlayBoxViewBaseImpl;", "Lcom/bytedance/ies/xelement/DeclarativeVideoPlayBoxViewDelegate;", "Landroidx/lifecycle/LifecycleObserver;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "mAutoLifecycle", "", "mAutoPlay", "mBorderRadius", "", "mDeviceChangeAware", "mInitTime", "", "mLoop", "mMuted", "mNeedReRender", "mNeedVideoReRender", "mObjectFit", "", "mPlayIcon", "Landroid/widget/ImageView;", "mPoster", "mPosterView", "Lcom/bytedance/ies/xelement/video/base/view/RemoteImageView;", "mPreload", "mRate", "mReporter", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "state", "", "", "data", "viewBox", "", "mShouldContinuePlay", "mTextureLayout", "mUri", "Landroid/net/Uri;", "mVid", "mVideoContainer", "Lcom/ss/android/videoshop/mediaview/SimpleMediaView;", "mVideoUrl", "mVolume", "", "adjustAudio", "detect", "changed", "draw", "canvas", "Landroid/graphics/Canvas;", "getDuration", "hidePoster", "initLifecycle", "initPoster", "initVideoContainer", "notifyStateChange", "newState", "onHostDestroy", "onHostPause", ILiveRoomPlayFragment.EXTRA_ENTER_LIVE_MODULE, "Landroidx/lifecycle/LifecycleOwner;", "onHostResume", "onPropsUpdateOnce", "parseSrc", "src", "pause", "performZoom", "performZoomOut", "playReal", "playCB", "Lkotlin/Function0;", "renderOnceWithParams", "requestLayout", "seek", "position", "play", "setAutoLifecycle", "autoLifecycle", "setAutoPlay", "autoPlay", "setBorderRadius", "borderRadius", "setDeviceChangeAware", "deviceChangeAware", "setInitTime", "initTime", "setLoop", "loop", "setMuted", "muted", "setObjectFit", "objectFit", "setPoster", "poster", "setPreload", "preload", "setRate", "rate", "setSinglePlayer", "singlePlayer", "setSrc", "setStateChangeReporter", "reporter", "setVolume", "volume", "Companion", "x-element-video-base_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class DeclarativeVideoPlayBoxViewBaseImpl extends DeclarativeVideoPlayBoxViewDelegate implements LifecycleObserver {
    private static final int SAMPLE_FREQUENCY = 166;
    private static final String TAG = "DeclarativeVideoPlayBoxViewBaseImpl";
    private HashMap _$_findViewCache;
    private boolean mAutoLifecycle;
    private boolean mAutoPlay;
    private float[] mBorderRadius;
    private boolean mDeviceChangeAware;
    private int mInitTime;
    private boolean mLoop;
    private boolean mMuted;
    private boolean mNeedReRender;
    private boolean mNeedVideoReRender;
    private String mObjectFit;
    private ImageView mPlayIcon;
    private String mPoster;
    private a mPosterView;
    private boolean mPreload;
    private int mRate;
    private Function3<? super String, ? super Map<String, ? extends Object>, ? super DeclarativeVideoPlayBoxViewDelegate, ab> mReporter;
    private boolean mShouldContinuePlay;
    private int mTextureLayout;
    private Uri mUri;
    private String mVid;
    private final com.ss.android.videoshop.mediaview.d mVideoContainer;
    private String mVideoUrl;
    private float mVolume;

    @Override // com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate
    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate
    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this._$_findViewCache.get(Integer.valueOf(i)), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate
    public void setSinglePlayer(boolean singlePlayer) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DeclarativeVideoPlayBoxViewBaseImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/bytedance/ies/xelement/video/base/DeclarativeVideoPlayBoxViewBaseImpl$initPoster$1$1"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b implements View.OnClickListener {
        b() {
        }

        /* compiled from: DeclarativeVideoPlayBoxViewBaseImpl.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "invoke", "com/bytedance/ies/xelement/video/base/DeclarativeVideoPlayBoxViewBaseImpl$initPoster$1$1$1"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.ies.xelement.video.base.DeclarativeVideoPlayBoxViewBaseImpl$b$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        static final class AnonymousClass1 extends m implements Function0<ab> {
            AnonymousClass1() {
                super(0);
            }

            public /* synthetic */ Object invoke() {
                a();
                return ab.a;
            }

            public final void a() {
                DeclarativeVideoPlayBoxViewBaseImpl.this.adjustAudio();
            }
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            DeclarativeVideoPlayBoxViewBaseImpl.this.hidePoster();
            DeclarativeVideoPlayBoxViewBaseImpl.this.playReal((Function0) ZeusTransformUtils.preCheckCast(new AnonymousClass1(), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DeclarativeVideoPlayBoxViewBaseImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/bytedance/ies/xelement/video/base/DeclarativeVideoPlayBoxViewBaseImpl$initPoster$2$1"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c implements View.OnClickListener {
        c() {
        }

        /* compiled from: DeclarativeVideoPlayBoxViewBaseImpl.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "invoke", "com/bytedance/ies/xelement/video/base/DeclarativeVideoPlayBoxViewBaseImpl$initPoster$2$1$1"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.ies.xelement.video.base.DeclarativeVideoPlayBoxViewBaseImpl$c$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        static final class AnonymousClass1 extends m implements Function0<ab> {
            AnonymousClass1() {
                super(0);
            }

            public /* synthetic */ Object invoke() {
                a();
                return ab.a;
            }

            public final void a() {
                DeclarativeVideoPlayBoxViewBaseImpl.this.adjustAudio();
            }
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            DeclarativeVideoPlayBoxViewBaseImpl.this.hidePoster();
            DeclarativeVideoPlayBoxViewBaseImpl.this.playReal((Function0) ZeusTransformUtils.preCheckCast(new AnonymousClass1(), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DeclarativeVideoPlayBoxViewBaseImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class e extends m implements Function0<ab> {
        e() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            DeclarativeVideoPlayBoxViewBaseImpl.this.adjustAudio();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public DeclarativeVideoPlayBoxViewBaseImpl(android.content.Context r9) {
        /*
            r8 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r9 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r9, r0, r1)
            android.content.Context r9 = (android.content.Context) r9
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r9, r0)
            r4 = 0
            r5 = 0
            r6 = 6
            r7 = 0
            r2 = r8
            r3 = r9
            r2.<init>(r3, r4, r5, r6, r7)
            java.lang.String r0 = ""
            r8.mVideoUrl = r0
            r8.mVid = r0
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
            r8.mVolume = r2
            r2 = 166(0xa6, float:2.33E-43)
            r8.mRate = r2
            r8.mPoster = r0
            java.lang.String r0 = "contain"
            r8.mObjectFit = r0
            com.ss.android.videoshop.mediaview.d r0 = new com.ss.android.videoshop.mediaview.d
            r0.<init>(r9)
            r8.mVideoContainer = r0
            java.lang.Class<android.view.View> r9 = android.view.View.class
            java.lang.Object r9 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r9, r1)
            android.view.View r9 = (android.view.View) r9
            r0 = -1
            r8.addView(r9, r0, r0)
            r8.initPoster()
            r8.initLifecycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.video.base.DeclarativeVideoPlayBoxViewBaseImpl.<init>(android.content.Context):void");
    }

    public static final /* synthetic */ void access$notifyStateChange(DeclarativeVideoPlayBoxViewBaseImpl declarativeVideoPlayBoxViewBaseImpl, String str, Map map) {
        declarativeVideoPlayBoxViewBaseImpl.notifyStateChange(str, (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    private final void initLifecycle() {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!ZeusTransformUtils.instanceOf(context, ContextWrapper.class)) {
            context = null;
        }
        ContextWrapper contextWrapper = (ContextWrapper) ZeusTransformUtils.preCheckCast(context, ContextWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Context context2 = contextWrapper != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(contextWrapper.getBaseContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null;
        LifecycleOwner lifecycleOwner = (LifecycleOwner) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(context2, LifecycleOwner.class) ? context2 : null, LifecycleOwner.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (lifecycleOwner != null) {
            lifecycleOwner.getLifecycle().addObserver((LifecycleObserver) ZeusTransformUtils.preCheckCast(this, LifecycleObserver.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    private final void initVideoContainer() {
        int i;
        String str = this.mObjectFit;
        int hashCode = str.hashCode();
        if (hashCode != 94852023) {
            if (hashCode == 951526612 && str.equals(LynxVideoManagerLite.CONTAIN)) {
                i = 0;
            }
            i = 1;
        } else {
            if (str.equals(LynxVideoManagerLite.COVER)) {
                i = 2;
            }
            i = 1;
        }
        this.mTextureLayout = i;
        this.mVideoContainer.a((IVideoPlayListener) ZeusTransformUtils.preCheckCast(new d(), IVideoPlayListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* compiled from: DeclarativeVideoPlayBoxViewBaseImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J&\u0010\n\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J<\u0010\r\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000fH\u0016J,\u0010\u0013\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\tH\u0016J\u001c\u0010\u0016\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u001c\u0010\u0017\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u001c\u0010\u0018\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u001c\u0010\u0019\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\u001a"}, d2 = {"com/bytedance/ies/xelement/video/base/DeclarativeVideoPlayBoxViewBaseImpl$initVideoContainer$1", "Lcom/ss/android/videoshop/api/IVideoPlayListener$Stub;", "onBufferingUpdate", "", "videoStateInquirer", "Lcom/ss/android/videoshop/api/VideoStateInquirer;", "entity", "Lcom/ss/android/videoshop/entity/PlayEntity;", "percent", "", LynxVideoManagerLite.EVENT_ON_ERROR, PlayerMonitorEvent.LEVEL_ERROR, "Lcom/ss/ttvideoengine/utils/Error;", "onFullScreen", "fullscreen", "", "targetOrientation", "gravity", "backBtn", "onProgressUpdate", "current", Api.KEY_DURATION, "onRenderStart", "onVideoCompleted", "onVideoPause", "onVideoPlay", "x-element-video-base_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class d extends IVideoPlayListener.Stub {
        d() {
        }

        public void onProgressUpdate(VideoStateInquirer videoStateInquirer, PlayEntity entity, int current, int duration) {
            super.onProgressUpdate((VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), entity, current, duration);
            DeclarativeVideoPlayBoxViewBaseImpl declarativeVideoPlayBoxViewBaseImpl = DeclarativeVideoPlayBoxViewBaseImpl.this;
            DeclarativeVideoPlayBoxViewBaseImpl.access$notifyStateChange(declarativeVideoPlayBoxViewBaseImpl, LynxVideoManagerLite.EVENT_ON_PROGRESS_CHANGE, (Map) ZeusTransformUtils.preCheckCast(ak.c(new n[]{t.a("progress", Integer.valueOf(declarativeVideoPlayBoxViewBaseImpl.mVideoContainer.getCurrentPosition()))}), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            com.bytedance.ies.xelement.video.base.a.b.a(DeclarativeVideoPlayBoxViewBaseImpl.TAG, "onProgressUpdate");
        }

        public void onRenderStart(VideoStateInquirer videoStateInquirer, PlayEntity entity) {
            super.onRenderStart((VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), entity);
            DeclarativeVideoPlayBoxViewBaseImpl.this.hidePoster();
            DeclarativeVideoPlayBoxViewBaseImpl.access$notifyStateChange(DeclarativeVideoPlayBoxViewBaseImpl.this, LynxVideoManagerLite.EVENT_ON_FIRST_FRAME, (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            com.bytedance.ies.xelement.video.base.a.b.a(DeclarativeVideoPlayBoxViewBaseImpl.TAG, "onRenderStart");
        }

        public void onVideoPlay(VideoStateInquirer videoStateInquirer, PlayEntity entity) {
            super.onVideoPlay((VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), entity);
            DeclarativeVideoPlayBoxViewBaseImpl.access$notifyStateChange(DeclarativeVideoPlayBoxViewBaseImpl.this, LynxVideoManagerLite.EVENT_ON_PLAY, (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            com.bytedance.ies.xelement.video.base.a.b.a(DeclarativeVideoPlayBoxViewBaseImpl.TAG, "onVideoPlay");
        }

        public void onVideoPause(VideoStateInquirer videoStateInquirer, PlayEntity entity) {
            super.onVideoPause((VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), entity);
            DeclarativeVideoPlayBoxViewBaseImpl.access$notifyStateChange(DeclarativeVideoPlayBoxViewBaseImpl.this, LynxVideoManagerLite.EVENT_ON_PAUSE, (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            com.bytedance.ies.xelement.video.base.a.b.a(DeclarativeVideoPlayBoxViewBaseImpl.TAG, "onVideoPause");
        }

        public void onBufferingUpdate(VideoStateInquirer videoStateInquirer, PlayEntity entity, int percent) {
            super.onBufferingUpdate((VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), entity, percent);
            DeclarativeVideoPlayBoxViewBaseImpl.access$notifyStateChange(DeclarativeVideoPlayBoxViewBaseImpl.this, LynxVideoManagerLite.EVENT_ON_BUFFER, (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            com.bytedance.ies.xelement.video.base.a.b.a(DeclarativeVideoPlayBoxViewBaseImpl.TAG, "onBufferingUpdate");
        }

        public void onVideoCompleted(VideoStateInquirer videoStateInquirer, PlayEntity entity) {
            if (DeclarativeVideoPlayBoxViewBaseImpl.this.mLoop) {
                DeclarativeVideoPlayBoxViewBaseImpl.this.adjustAudio();
                DeclarativeVideoPlayBoxViewBaseImpl.this.mVideoContainer.f();
            }
            DeclarativeVideoPlayBoxViewBaseImpl.access$notifyStateChange(DeclarativeVideoPlayBoxViewBaseImpl.this, LynxVideoManagerLite.EVENT_ON_PLAY_COMPLETED, (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            com.bytedance.ies.xelement.video.base.a.b.a(DeclarativeVideoPlayBoxViewBaseImpl.TAG, "onVideoCompleted");
        }

        public void onError(VideoStateInquirer videoStateInquirer, PlayEntity entity, Error error) {
            super.onError((VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), entity, (Error) ZeusTransformUtils.wrapperContextForParams(error, Error.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            DeclarativeVideoPlayBoxViewBaseImpl.access$notifyStateChange(DeclarativeVideoPlayBoxViewBaseImpl.this, LynxVideoManagerLite.EVENT_ON_ERROR, (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            com.bytedance.ies.xelement.video.base.a.b.a(DeclarativeVideoPlayBoxViewBaseImpl.TAG, LynxVideoManagerLite.EVENT_ON_ERROR);
        }

        public void onFullScreen(VideoStateInquirer videoStateInquirer, PlayEntity entity, boolean fullscreen, int targetOrientation, boolean gravity, boolean backBtn) {
            super.onFullScreen((VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), entity, fullscreen, targetOrientation, gravity, backBtn);
            DeclarativeVideoPlayBoxViewBaseImpl.access$notifyStateChange(DeclarativeVideoPlayBoxViewBaseImpl.this, LynxVideoManagerLite.EVENT_ON_ZOOM_CHANGE, (Map) ZeusTransformUtils.preCheckCast(ak.c(new n[]{t.a("fullscreen", Integer.valueOf(fullscreen ? 1 : 0))}), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            com.bytedance.ies.xelement.video.base.a.b.a(DeclarativeVideoPlayBoxViewBaseImpl.TAG, "onFullScreen");
        }
    }

    private final void initPoster() {
        a aVar = new a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        addView((View) ZeusTransformUtils.preCheckCast(aVar, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), -1, -1);
        aVar.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new b(), View.OnClickListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        aVar.setVisibility(8);
        this.mPosterView = aVar;
        ImageView imageView = new ImageView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        addView((View) ZeusTransformUtils.preCheckCast(imageView, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), -2, -2);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams == null) {
            throw new u("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        }
        ((RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, RelativeLayout.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).addRule(13);
        imageView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new c(), View.OnClickListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        imageView.setVisibility(8);
        this.mPlayIcon = imageView;
    }

    private final boolean detect(boolean changed) {
        if (changed) {
            this.mNeedReRender = true;
        }
        return changed;
    }

    @Override // com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate
    public void setSrc(String src) {
        l.d(src, "src");
        Object parseSrc = parseSrc(src);
        if (parseSrc == null || !ZeusTransformUtils.instanceOf(parseSrc, Uri.class)) {
            return;
        }
        if (detect(!l.a(this.mUri, parseSrc))) {
            this.mNeedVideoReRender = true;
        }
        this.mUri = (Uri) ZeusTransformUtils.preCheckCast(parseSrc, Uri.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String queryParameter = ((Uri) ZeusTransformUtils.preCheckCast(parseSrc, Uri.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getQueryParameter("play_url");
        if (queryParameter == null) {
            queryParameter = "";
        }
        this.mVideoUrl = queryParameter;
        String queryParameter2 = ((Uri) ZeusTransformUtils.preCheckCast(parseSrc, Uri.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getQueryParameter(ILiveRoomPlayFragment.EXTRA_ENTER_VIDEO_ID);
        this.mVid = queryParameter2 != null ? queryParameter2 : "";
    }

    @Override // com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate
    public void setStateChangeReporter(Function3<? super String, ? super Map<String, ? extends Object>, ? super DeclarativeVideoPlayBoxViewDelegate, ab> reporter) {
        this.mReporter = (Function3) ZeusTransformUtils.wrapperContextForParams(reporter, Function3.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final Object parseSrc(String src) {
        if (src == null) {
            return null;
        }
        try {
            o.a aVar = o.a;
            if (kotlin.e.n.b(src, "video://", false, 2, (Object) null)) {
                return Uri.parse(src);
            }
            return null;
        } catch (Throwable th) {
            o.a aVar2 = o.a;
            Object f2 = o.f(p.a(th));
            return (Void) ZeusTransformUtils.preCheckCast(o.b(f2) ? null : f2, Void.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    @Override // com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate
    public void setAutoPlay(boolean autoPlay) {
        this.mAutoPlay = autoPlay;
    }

    @Override // com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate
    public void setPreload(boolean preload) {
        this.mPreload = preload;
    }

    @Override // com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate
    public void setInitTime(int initTime) {
        detect(this.mInitTime != initTime);
        this.mInitTime = initTime;
    }

    @Override // com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate
    public void setLoop(boolean loop) {
        this.mLoop = loop;
    }

    @Override // com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate
    public void setMuted(boolean muted) {
        detect(this.mMuted != muted);
        this.mMuted = muted;
    }

    @Override // com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate
    public void setVolume(float volume) {
        detect(this.mVolume != volume);
        this.mVolume = volume;
    }

    @Override // com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate
    public void setRate(int rate) {
        this.mRate = rate;
    }

    @Override // com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate
    public void setAutoLifecycle(boolean autoLifecycle) {
        this.mAutoLifecycle = autoLifecycle;
    }

    @Override // com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate
    public void setPoster(String poster) {
        l.d(poster, "poster");
        detect(!l.a(this.mPoster, poster));
        this.mPoster = poster;
    }

    @Override // com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate
    public void setObjectFit(String objectFit) {
        l.d(objectFit, "objectFit");
        this.mObjectFit = objectFit;
    }

    @Override // com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate
    public void setDeviceChangeAware(boolean deviceChangeAware) {
        this.mDeviceChangeAware = deviceChangeAware;
    }

    @Override // com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate
    public void onPropsUpdateOnce() {
        if (this.mNeedReRender) {
            renderOnceWithParams();
        }
    }

    private final void renderOnceWithParams() {
        ImageView.ScaleType scaleType;
        if (this.mNeedVideoReRender) {
            this.mVideoContainer.k();
            requestLayout();
            initVideoContainer();
            String str = this.mPoster;
            a aVar = this.mPosterView;
            if (!((aVar != null ? aVar.getTag() : null) == null && !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.mPoster, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)))) {
                str = null;
            }
            if (str != null) {
                a aVar2 = this.mPosterView;
                if (aVar2 != null) {
                    aVar2.setVisibility(0);
                    String str2 = this.mObjectFit;
                    int hashCode = str2.hashCode();
                    if (hashCode != 94852023) {
                        if (hashCode == 951526612 && str2.equals(LynxVideoManagerLite.CONTAIN)) {
                            scaleType = ImageView.ScaleType.FIT_CENTER;
                            aVar2.setScaleType(scaleType);
                            com.bytedance.ies.xelement.video.base.a.a.a(aVar2, this.mPoster);
                            aVar2.setTag(this.mPoster);
                        }
                        scaleType = ImageView.ScaleType.FIT_XY;
                        aVar2.setScaleType(scaleType);
                        com.bytedance.ies.xelement.video.base.a.a.a(aVar2, this.mPoster);
                        aVar2.setTag(this.mPoster);
                    } else {
                        if (str2.equals(LynxVideoManagerLite.COVER)) {
                            scaleType = ImageView.ScaleType.CENTER_CROP;
                            aVar2.setScaleType(scaleType);
                            com.bytedance.ies.xelement.video.base.a.a.a(aVar2, this.mPoster);
                            aVar2.setTag(this.mPoster);
                        }
                        scaleType = ImageView.ScaleType.FIT_XY;
                        aVar2.setScaleType(scaleType);
                        com.bytedance.ies.xelement.video.base.a.a.a(aVar2, this.mPoster);
                        aVar2.setTag(this.mPoster);
                    }
                }
                ImageView imageView = this.mPlayIcon;
                if (imageView != null) {
                    imageView.setVisibility(0);
                }
            }
            if (this.mAutoPlay) {
                hidePoster();
                playReal((Function0) ZeusTransformUtils.preCheckCast(new e(), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        } else {
            adjustAudio();
        }
        this.mNeedReRender = false;
        this.mNeedVideoReRender = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hidePoster() {
        a aVar = this.mPosterView;
        if (aVar != null) {
            aVar.setVisibility(8);
        }
        ImageView imageView = this.mPlayIcon;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    @Override // com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate
    public void pause() {
        if (this.mVideoContainer.h()) {
            this.mVideoContainer.i();
        }
    }

    @Override // com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate
    public void performZoom() {
        if (this.mVideoContainer.m()) {
            return;
        }
        this.mVideoContainer.n();
    }

    @Override // com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate
    public void performZoomOut() {
        if (this.mVideoContainer.m()) {
            this.mVideoContainer.o();
        }
    }

    @Override // com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate
    public void playReal(Function0<ab> playCB) {
        Function0 function0 = (Function0) ZeusTransformUtils.wrapperContextForParams(playCB, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        PlayEntity playEntity = new PlayEntity();
        if (com.bytedance.ies.xelement.e.a(this.mVid)) {
            playEntity.setVideoId(this.mVid);
        } else if (com.bytedance.ies.xelement.e.a(this.mVideoUrl)) {
            playEntity.setVideoUrl(this.mVideoUrl);
        }
        playEntity.setPlaySettings(new PlaySettings.Builder().textureLayout(this.mTextureLayout).build());
        com.ss.android.videoshop.mediaview.d dVar = this.mVideoContainer;
        dVar.setPlayUrlConstructor((IPlayUrlConstructor) ZeusTransformUtils.preCheckCast(new com.ss.android.videoshop.a.a(), IPlayUrlConstructor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        dVar.setPlayEntity(playEntity);
        adjustAudio();
        dVar.f();
        if (function0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void adjustAudio() {
        this.mVideoContainer.setMute(this.mMuted);
    }

    @Override // com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate
    public void seek(int position, boolean play) {
        this.mInitTime = position;
        this.mVideoContainer.a(position);
        if (play) {
            DeclarativeVideoPlayBoxViewDelegate.playReal$default(this, null, 1, null);
        } else {
            postDelayed((Runnable) ZeusTransformUtils.preCheckCast(new f(), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 500L);
        }
    }

    /* compiled from: DeclarativeVideoPlayBoxViewBaseImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            DeclarativeVideoPlayBoxViewBaseImpl.this.mVideoContainer.i();
        }
    }

    @Override // com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate
    public int getDuration() {
        return this.mVideoContainer.getDuration();
    }

    @Override // com.bytedance.ies.xelement.DeclarativeVideoPlayBoxViewDelegate
    public void setBorderRadius(float[] borderRadius) {
        detect(!l.a(this.mBorderRadius, borderRadius));
        this.mBorderRadius = borderRadius;
        invalidate();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        if (canvas != null) {
            float[] fArr = this.mBorderRadius;
            if (fArr == null) {
            } else {
                canvas.save();
                Path path = new Path();
                path.addRoundRect(new RectF(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom()), fArr, Path.Direction.CW);
                canvas.clipPath(path);
                super.draw(canvas);
                canvas.restore();
                return;
            }
        }
        super.draw(canvas);
    }

    private final void notifyStateChange(String newState, Map<String, ? extends Object> data) {
        Map map = (Map) ZeusTransformUtils.wrapperContextForParams(data, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Function3<? super String, ? super Map<String, ? extends Object>, ? super DeclarativeVideoPlayBoxViewDelegate, ab> function3 = this.mReporter;
        if (function3 != null) {
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onHostResume(LifecycleOwner source) {
        l.d((LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(source, LifecycleOwner.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), ILiveRoomPlayFragment.EXTRA_ENTER_LIVE_MODULE);
        com.ss.android.videoshop.mediaview.d dVar = this.mVideoContainer;
        if (dVar.j() && this.mAutoLifecycle && this.mShouldContinuePlay) {
            dVar.f();
            this.mShouldContinuePlay = false;
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onHostPause(LifecycleOwner source) {
        l.d((LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(source, LifecycleOwner.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), ILiveRoomPlayFragment.EXTRA_ENTER_LIVE_MODULE);
        com.ss.android.videoshop.mediaview.d dVar = this.mVideoContainer;
        if (dVar != null && dVar.h() && this.mAutoLifecycle) {
            this.mShouldContinuePlay = true;
            dVar.i();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onHostDestroy() {
        Lifecycle lifecycle;
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!ZeusTransformUtils.instanceOf(context, ContextWrapper.class)) {
            context = null;
        }
        ContextWrapper contextWrapper = (ContextWrapper) ZeusTransformUtils.preCheckCast(context, ContextWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Context context2 = contextWrapper != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(contextWrapper.getBaseContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null;
        LifecycleOwner lifecycleOwner = (LifecycleOwner) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(context2, LifecycleOwner.class) ? context2 : null, LifecycleOwner.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver((LifecycleObserver) ZeusTransformUtils.preCheckCast(this, LifecycleObserver.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        this.mVideoContainer.k();
    }

    @Override // android.widget.RelativeLayout, android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
    }
}

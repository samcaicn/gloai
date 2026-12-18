package com.bytedance.android.livesdk.preview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.liveinteract.api.data.a_.a_.a;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.android.livesdkapi.roomplayer.EnterFromMerge;
import com.bytedance.android.livesdkapi.roomplayer.EnterMethod;
import com.bytedance.android.livesdkapi.roomplayer.ILivePurePreviewView;
import com.bytedance.android.livesdkapi.roomplayer.IPreviewStateListener;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LiveMetricsParams;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.livesdkapi.roomplayer.PlayerMonitorEvent;
import com.bytedance.android.livesdkapi.roomplayer.PreviewRoomData;
import com.bytedance.android.livesdkapi.roomplayer.RoomErrorKt;
import com.bytedance.android.livesdkapi.service.ICheckRoomStatusCallback;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.ak;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.n;
import kotlin.t;
import kotlin.u;

/* compiled from: LivePurePreviewView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0018\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B/\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\u0010\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020(H\u0016J\u0018\u0010.\u001a\u00020,2\u0006\u0010/\u001a\u00020\f2\u0006\u00100\u001a\u00020\fH\u0002J\b\u00101\u001a\u00020,H\u0002J\u0010\u00102\u001a\u00020,2\u0006\u00103\u001a\u00020\u000fH\u0016J\u0010\u00104\u001a\u00020,2\u0006\u00105\u001a\u00020\fH\u0016J\b\u00106\u001a\u00020,H\u0002J\b\u00107\u001a\u00020!H\u0002J\u0010\u00108\u001a\u00020\u000f2\u0006\u00109\u001a\u00020\fH\u0016J\b\u0010:\u001a\u00020,H\u0002J\b\u0010;\u001a\u00020,H\u0002J\b\u0010<\u001a\u00020,H\u0002J\u001a\u0010=\u001a\u00020,2\u0006\u0010>\u001a\u00020\f2\b\u0010?\u001a\u0004\u0018\u00010@H\u0016J\b\u0010A\u001a\u00020,H\u0016J\u0012\u0010B\u001a\u00020,2\b\u0010C\u001a\u0004\u0018\u00010DH\u0016J\b\u0010E\u001a\u00020,H\u0016J'\u0010F\u001a\u00020,2\u000e\u0010G\u001a\n\u0012\u0004\u0012\u00020I\u0018\u00010H2\b\u0010J\u001a\u0004\u0018\u00010KH\u0016¢\u0006\u0002\u0010LJ\u0010\u0010M\u001a\u00020,2\u0006\u0010N\u001a\u00020OH\u0002J\b\u0010P\u001a\u00020,H\u0016J\b\u0010Q\u001a\u00020,H\u0002J\b\u0010R\u001a\u00020,H\u0016J\u0010\u0010S\u001a\u00020,2\u0006\u0010T\u001a\u00020IH\u0016R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010*X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006U"}, d2 = {"Lcom/bytedance/android/livesdk/preview/LivePurePreviewView;", "Landroid/widget/FrameLayout;", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePurePreviewView;", "Lcom/bytedance/android/livesdk/preview/IPreviewLinkCallback;", "Lcom/bytedance/android/live/liveinteract/api/data/sei/utils/IBaseLiveSeiHelpForHost$Callback;", "context", "Landroid/content/Context;", Api.COL_PARAM, "Lcom/bytedance/android/livesdkapi/roomplayer/LiveMetricsParams;", "attr", "Landroid/util/AttributeSet;", "defStyle", "", "(Landroid/content/Context;Lcom/bytedance/android/livesdkapi/roomplayer/LiveMetricsParams;Landroid/util/AttributeSet;I)V", "isPresenting", "", "()Z", "setPresenting", "(Z)V", "isSelfEvent", "mIsLiveStateChange", "mLiveAlive", "mPlayerView", "Lcom/bytedance/android/livesdkapi/roomplayer/LivePlayerView;", "mPlayerViewContainer", "Landroid/view/ViewGroup;", "mPreviewData", "Lcom/bytedance/android/livesdkapi/roomplayer/PreviewRoomData;", "getMPreviewData", "()Lcom/bytedance/android/livesdkapi/roomplayer/PreviewRoomData;", "setMPreviewData", "(Lcom/bytedance/android/livesdkapi/roomplayer/PreviewRoomData;)V", "mQueryInterval", "", "mSaveHeight", "mSaveWidth", "mStartCheckTime", "mStartPlayTime", "mStartShowTime", "previewStateListener", "Lcom/bytedance/android/livesdkapi/roomplayer/IPreviewStateListener;", "seiHelper", "Lcom/bytedance/android/live/liveinteract/api/utils/LiveSeiHelper;", "addStateListener", "", "listener", "adjustLiveContainerSize", "width", "height", "bindData", "changeMuteState", "mute", "changeStateByVersion", "version", "checkLiveAlive", "getDurationTime", "isVersionSupported", "ver", "logLiveDuration", "logLiveShow", "logLiveStreamPlay", "onLinkUserCount", "linkCount", "seiLayout", "", "onOnlineListChangeBySei", "onSeiUpdated", "sei", "Lcom/bytedance/android/livesdkapi/model/SeiAppData;", "onShow", "onTalkStateUpdated", "ids", "", "", "isTalking", "", "([Ljava/lang/String;[Z)V", "registerPlayerEvent", "owner", "Landroidx/lifecycle/LifecycleOwner;", "release", "startCheckLiveState", "stop", IPerformanceManager.MODULE_STREAM, "jsonData", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.preview.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LivePurePreviewView extends FrameLayout implements a.a, ILivePurePreviewView {
    private boolean a;
    private long b;
    private long c;
    private final ViewGroup d;
    private LivePlayerView e;
    private PreviewRoomData f;
    private com.bytedance.android.live.liveinteract.api.c_.f g;
    private long h;
    private long i;
    private boolean j;
    private int k;
    private int l;
    private boolean m;
    private boolean n;
    private IPreviewStateListener o;
    private final LiveMetricsParams p;

    public LivePurePreviewView(Context context, LiveMetricsParams liveMetricsParams) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), liveMetricsParams, null, 0, 12, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
    }

    public boolean isVersionSupported(int ver) {
        return false;
    }

    public void onSeiUpdated(SeiAppData sei) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePurePreviewView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "size", "Lkotlin/Pair;", "", "onChanged"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.g$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b<T> implements Observer<n<? extends Integer, ? extends Integer>> {
        b() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((n) ZeusTransformUtils.preCheckCast(obj, n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(n<Integer, Integer> nVar) {
            if (nVar != null) {
                LivePurePreviewView.this.k = ((Number) ZeusTransformUtils.preCheckCast(nVar.a(), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
                LivePurePreviewView.this.l = ((Number) ZeusTransformUtils.preCheckCast(nVar.b(), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
                LivePurePreviewView.this.a(((Number) ZeusTransformUtils.preCheckCast(nVar.a(), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue(), ((Number) ZeusTransformUtils.preCheckCast(nVar.b(), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePurePreviewView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "playing", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.g$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c<T> implements Observer<Boolean> {
        c() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Boolean bool) {
            if (!l.a(bool, true)) {
                return;
            }
            LivePurePreviewView.this.c = System.currentTimeMillis();
            IPreviewStateListener iPreviewStateListener = LivePurePreviewView.this.o;
            if (iPreviewStateListener != null) {
                iPreviewStateListener.onStateChange(1);
            }
            LivePurePreviewView.this.f();
            if (LivePurePreviewView.this.getN()) {
                LivePurePreviewView.d(LivePurePreviewView.this).getClient().unmute();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePurePreviewView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "complete", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.g$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class d<T> implements Observer<Boolean> {
        d() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Boolean bool) {
            if (!l.a(bool, true)) {
                return;
            }
            LivePurePreviewView.this.m = true;
            LivePurePreviewView.this.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePurePreviewView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", PlayerMonitorEvent.LEVEL_ERROR, "", "onChanged"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.g$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class e<T> implements Observer<String> {
        e() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(String str) {
            IPreviewStateListener iPreviewStateListener = LivePurePreviewView.this.o;
            if (iPreviewStateListener != null) {
                iPreviewStateListener.onPlayError(str);
            }
        }
    }

    /* compiled from: LivePurePreviewView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "owner", "Landroidx/lifecycle/LifecycleOwner;", "invoke", "com/bytedance/android/livesdk/preview/LivePurePreviewView$stream$1$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.g$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class f extends m implements Function1<LifecycleOwner, ab> {
        f() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((LifecycleOwner) ZeusTransformUtils.preCheckCast(obj, LifecycleOwner.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return ab.a;
        }

        public final void a(LifecycleOwner lifecycleOwner) {
            LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.d(lifecycleOwner2, "owner");
            LivePurePreviewView.a(LivePurePreviewView.this, lifecycleOwner2);
        }
    }

    public static final /* synthetic */ void a(LivePurePreviewView livePurePreviewView, LifecycleOwner lifecycleOwner) {
        livePurePreviewView.a((LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static final /* synthetic */ LivePlayerView d(LivePurePreviewView livePurePreviewView) {
        LivePlayerView livePlayerView = livePurePreviewView.e;
        if (livePlayerView == null) {
            l.c("mPlayerView");
        }
        return livePlayerView;
    }

    public /* synthetic */ LivePurePreviewView(Context context, LiveMetricsParams liveMetricsParams, AttributeSet attributeSet, int i, int i2, kotlin.jvm.internal.g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (i2 & 2) != 0 ? new LiveMetricsParams(EnterFromMerge.HOMEPAGE_HOT, EnterMethod.LIVE_CELL) : liveMetricsParams, (i2 & 4) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (i2 & 8) != 0 ? 0 : i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LivePurePreviewView(android.content.Context r3, com.bytedance.android.livesdkapi.roomplayer.LiveMetricsParams r4, android.util.AttributeSet r5, int r6) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            android.util.AttributeSet r5 = (android.util.AttributeSet) r5
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "params"
            kotlin.jvm.internal.l.d(r4, r0)
            r2.<init>(r3, r5, r6)
            r2.p = r4
            android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r3)
            int r4 = com.byted.broadcast.lite.R.layout.ttlive_pure_preview_live_cover
            java.lang.String r5 = "layout"
            java.lang.String r6 = "ttlive_pure_preview_live_cover"
            int r4 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r4, r5, r6)
            java.lang.Class<android.view.ViewGroup> r5 = android.view.ViewGroup.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r5, r1)
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            com.volcengine.zeus.transform.ZeusTransformUtils.inflate(r3, r4, r5, r1)
            r3 = 1
            r2.a = r3
            android.view.View r3 = r2.getRootView()
            java.lang.String r4 = "rootView"
            kotlin.jvm.internal.l.b(r3, r4)
            int r4 = com.byted.broadcast.lite.R.id.player_view_container
            java.lang.String r5 = "id"
            java.lang.String r6 = "player_view_container"
            int r4 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r4, r5, r6)
            android.view.View r3 = r3.findViewById(r4)
            java.lang.Class<android.widget.LinearLayout> r4 = android.widget.LinearLayout.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            android.widget.LinearLayout r3 = (android.widget.LinearLayout) r3
            java.lang.String r4 = "rootView.player_view_container"
            kotlin.jvm.internal.l.b(r3, r4)
            java.lang.Class<android.view.ViewGroup> r4 = android.view.ViewGroup.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
            r2.d = r3
            r3 = 5000(0x1388, double:2.4703E-320)
            r2.i = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.preview.LivePurePreviewView.<init>(android.content.Context, com.bytedance.android.livesdkapi.roomplayer.LiveMetricsParams, android.util.AttributeSet, int):void");
    }

    /* renamed from: getMPreviewData, reason: from getter */
    public final PreviewRoomData getF() {
        return this.f;
    }

    public final void setMPreviewData(PreviewRoomData previewRoomData) {
        this.f = previewRoomData;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getN() {
        return this.n;
    }

    public final void setPresenting(boolean z) {
        this.n = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        if (System.currentTimeMillis() - this.h < this.i) {
            return;
        }
        this.h = System.currentTimeMillis();
        d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        if (this.f != null) {
            if (!this.a) {
                LivePlayerView livePlayerView = this.e;
                if (livePlayerView == null) {
                    l.c("mPlayerView");
                }
                livePlayerView.setVisibility(8);
            }
            d();
        }
    }

    /* compiled from: LivePurePreviewView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007¸\u0006\u0000"}, d2 = {"com/bytedance/android/livesdk/preview/LivePurePreviewView$checkLiveAlive$1$1", "Lcom/bytedance/android/livesdkapi/service/ICheckRoomStatusCallback;", "onFailed", "", "onSuccess", "alive", "", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.g$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a implements ICheckRoomStatusCallback {
        @Override // com.bytedance.android.livesdkapi.service.ICheckRoomStatusCallback
        public void onFailed() {
        }

        a() {
        }

        @Override // com.bytedance.android.livesdkapi.service.ICheckRoomStatusCallback
        public void onSuccess(boolean z) {
            if (z != LivePurePreviewView.this.a) {
                LivePurePreviewView.this.a = z;
                if (LivePurePreviewView.this.m && !z) {
                    LivePurePreviewView.this.m = false;
                }
                LivePurePreviewView.this.c();
            }
            if (z) {
                return;
            }
            LivePurePreviewView.d(LivePurePreviewView.this).getClient().stopAndRelease((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LivePurePreviewView.this.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            LivePurePreviewView.d(LivePurePreviewView.this).setVisibility(8);
            PreviewRoomData f = LivePurePreviewView.this.getF();
            if (f != null) {
                com.bytedance.android.live.base.b_.a aVar = new com.bytedance.android.live.base.b_.a();
                aVar.b = glide.ownerOpenId;
                aVar.a = glide.id;
                aVar.c = true;
                LivePurePreviewView.this.j = true;
            }
            IPreviewStateListener iPreviewStateListener = LivePurePreviewView.this.o;
            if (iPreviewStateListener != null) {
                iPreviewStateListener.onStateChange(2);
            }
        }
    }

    private final void d() {
        com.bytedance.android.livesdk.al.e k;
        PreviewRoomData previewRoomData = this.f;
        if (previewRoomData == null || (k = com.bytedance.android.livesdk.al.h.k()) == null) {
            return;
        }
        k.a(previewRoomData.id, "preview_status_check", (ICheckRoomStatusCallback) ZeusTransformUtils.preCheckCast(new a(), ICheckRoomStatusCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return;
        }
        LivePlayerView livePlayerView = this.e;
        if (livePlayerView == null) {
            l.c("mPlayerView");
        }
        ViewGroup.LayoutParams layoutParams = livePlayerView.getLayoutParams();
        if (layoutParams == null) {
            throw new u("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        float screenWidth = UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) / UIUtils.getScreenHeight((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        if (i > i2) {
            layoutParams.width = UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            layoutParams.height = (int) (layoutParams.width * (i2 / i));
        } else if (screenWidth >= 0.6666667f) {
            layoutParams.height = UIUtils.getScreenHeight((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            layoutParams.width = (int) ((layoutParams.height * i) / i2);
        } else {
            layoutParams.width = UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            layoutParams.height = UIUtils.getScreenHeight((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        LivePlayerView livePlayerView2 = this.e;
        if (livePlayerView2 == null) {
            l.c("mPlayerView");
        }
        View selfView = livePlayerView2.getRenderView().getSelfView();
        if (selfView != null) {
            selfView.setTranslationX(0.0f);
        }
        LivePlayerView livePlayerView3 = this.e;
        if (livePlayerView3 == null) {
            l.c("mPlayerView");
        }
        ViewGroup.LayoutParams layoutParams2 = livePlayerView3.getRenderView().getLayoutParams();
        if (layoutParams2 == null) {
            throw new u("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        }
        ((FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, FrameLayout.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).gravity = 17;
        LivePlayerView livePlayerView4 = this.e;
        if (livePlayerView4 == null) {
            l.c("mPlayerView");
        }
        livePlayerView4.setLayoutParams(layoutParams);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePurePreviewView
    public void stream(String jsonData) {
        l.d(jsonData, "jsonData");
        PreviewRoomData previewRoomData = (PreviewRoomData) ZeusTransformUtils.preCheckCast(GsonHelper.get().fromJson(jsonData, PreviewRoomData.class), PreviewRoomData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.f = previewRoomData;
        if (previewRoomData != null) {
            previewRoomData.init();
        }
        PreviewRoomData previewRoomData2 = this.f;
        if (previewRoomData2 != null) {
            this.g = new com.bytedance.android.live.liveinteract.api.c_.f((a.a) ZeusTransformUtils.preCheckCast(this, a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.b(context, "context");
            this.e = new LivePlayerView(context, null, 0, previewRoomData2.id, null, null, false, RoomErrorKt.ERROR_CODE_PING_KICK_OUT, null);
            this.d.removeAllViews();
            ViewGroup viewGroup = this.d;
            LivePlayerView livePlayerView = this.e;
            if (livePlayerView == null) {
                l.c("mPlayerView");
            }
            viewGroup.addView((View) ZeusTransformUtils.preCheckCast(livePlayerView, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            c();
            d();
            if (this.a) {
                LiveRequest.Builder mute = new LiveRequest.Builder().streamType(LiveMode.VIDEO).preview(true).mute(true);
                StreamUrl streamUrl = previewRoomData2.streamUrl;
                l.b(streamUrl, "it.streamUrl");
                String multiStreamData = streamUrl.getMultiStreamData();
                l.b(multiStreamData, "it.streamUrl.multiStreamData");
                LiveRequest.Builder streamData = mute.streamData(multiStreamData);
                StreamUrl streamUrl2 = previewRoomData2.streamUrl;
                l.b(streamUrl2, "it.streamUrl");
                String multiStreamDefaultQualitySdkKey = streamUrl2.getMultiStreamDefaultQualitySdkKey();
                l.b(multiStreamDefaultQualitySdkKey, "it.streamUrl.multiStreamDefaultQualitySdkKey");
                LiveRequest build = streamData.resolution(multiStreamDefaultQualitySdkKey).build();
                LivePlayerView livePlayerView2 = this.e;
                if (livePlayerView2 == null) {
                    l.c("mPlayerView");
                }
                livePlayerView2.getClient().stream(build, (Function1) ZeusTransformUtils.preCheckCast(new f(), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                LivePlayerView livePlayerView3 = this.e;
                if (livePlayerView3 == null) {
                    l.c("mPlayerView");
                }
                livePlayerView3.setScaleType(2);
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePurePreviewView
    public void addStateListener(IPreviewStateListener listener) {
        IPreviewStateListener iPreviewStateListener = (IPreviewStateListener) ZeusTransformUtils.wrapperContextForParams(listener, IPreviewStateListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iPreviewStateListener, "listener");
        this.o = iPreviewStateListener;
    }

    private final void a(LifecycleOwner lifecycleOwner) {
        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LivePlayerView livePlayerView = this.e;
        if (livePlayerView == null) {
            l.c("mPlayerView");
        }
        IRoomEventHub eventHub = livePlayerView.getClient().getEventHub();
        eventHub.getVideoSizeChanged().observe(lifecycleOwner2, (Observer) ZeusTransformUtils.preCheckCast(new b(), Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        eventHub.getPlaying().observe(lifecycleOwner2, (Observer) ZeusTransformUtils.preCheckCast(new c(), Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        eventHub.getPlayComplete().observe(lifecycleOwner2, (Observer) ZeusTransformUtils.preCheckCast(new d(), Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        eventHub.getPlayerMediaError().observe(lifecycleOwner2, (Observer) ZeusTransformUtils.preCheckCast(new e(), Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePurePreviewView
    public void onShow() {
        if (this.f != null) {
            this.n = true;
            LivePlayerView livePlayerView = this.e;
            if (livePlayerView == null) {
                l.c("mPlayerView");
            }
            livePlayerView.setVisibility(0);
            LivePlayerView livePlayerView2 = this.e;
            if (livePlayerView2 == null) {
                l.c("mPlayerView");
            }
            livePlayerView2.getClient().unmute();
            this.b = System.currentTimeMillis();
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePurePreviewView
    public void stop() {
        LivePlayerView livePlayerView = this.e;
        if (livePlayerView == null) {
            l.c("mPlayerView");
        }
        livePlayerView.getClient().stop();
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePurePreviewView
    public void changeMuteState(boolean mute) {
        if (mute) {
            LivePlayerView livePlayerView = this.e;
            if (livePlayerView == null) {
                l.c("mPlayerView");
            }
            livePlayerView.getClient().mute();
            return;
        }
        LivePlayerView livePlayerView2 = this.e;
        if (livePlayerView2 == null) {
            l.c("mPlayerView");
        }
        livePlayerView2.getClient().unmute();
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePurePreviewView
    public void release() {
        this.n = false;
        if (this.f != null) {
            LivePlayerView livePlayerView = this.e;
            if (livePlayerView == null) {
                l.c("mPlayerView");
            }
            livePlayerView.getClient().stopAndRelease((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            e();
        }
    }

    private final void e() {
        PreviewRoomData previewRoomData = this.f;
        if (previewRoomData != null) {
            com.bytedance.android.livesdk.log.h.a().a("livesdk_live_window_duration_v2", ak.a(new n[]{t.a("enter_from_merge", this.p.getEnterFromMerge().lowerName()), t.a("enter_method", this.p.getEnterMethod().lowerName()), t.a("anchor_id", previewRoomData.ownerOpenId), t.a(IPerformanceManager.Params.room_id, Long.valueOf(previewRoomData.id)), t.a(IPerformanceManager.Params.room_type, "normal"), t.a("action_type", "draw"), t.a(Api.KEY_DURATION, String.valueOf(getDurationTime()))}), LiveShareLog.class, new s());
        }
    }

    private final long getDurationTime() {
        long currentTimeMillis = System.currentTimeMillis() - this.b;
        if (currentTimeMillis < 0) {
            return 0L;
        }
        return currentTimeMillis;
    }
}

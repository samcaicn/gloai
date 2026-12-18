package com.bytedance.android.livesdk.provider.outer;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.api.outer.ILiveStatusListenerWrapper;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.data.a_.a_.a;
import com.bytedance.android.livesdk.preview.audio.AudioLivePreviewManager;
import com.bytedance.android.livesdk.preview.video.VideoTalkPreviewManager;
import com.bytedance.android.livesdk.utils.aj;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.SeiRegion;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerScene;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerConfig;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.livesdkapi.roomplayer.PlayerMonitorEvent;
import com.bytedance.android.livesdkapi.service.ICheckRoomStatusCallback;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.n;
import kotlin.u;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: PreviewerView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0018\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B/\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u0010\u00102\u001a\u0002032\u0006\u0010\u0013\u001a\u00020\u000bH\u0002J\u0018\u00104\u001a\u0002032\u0006\u00105\u001a\u00020\u000b2\u0006\u00106\u001a\u00020\u000bH\u0002J\u0010\u00107\u001a\u0002032\u0006\u00108\u001a\u00020\u0007H\u0002J\b\u00109\u001a\u000203H\u0002J\u0010\u0010:\u001a\u0002032\u0006\u0010;\u001a\u00020\u0007H\u0002J\u0010\u0010<\u001a\u0002032\u0006\u0010=\u001a\u00020\u000bH\u0016J\b\u0010>\u001a\u000203H\u0002J\u0010\u0010?\u001a\u00020\u00072\u0006\u0010@\u001a\u00020\u000bH\u0016J\u001a\u0010A\u001a\u0002032\u0006\u0010\u0013\u001a\u00020\u000b2\b\u0010B\u001a\u0004\u0018\u00010CH\u0016J\b\u0010D\u001a\u000203H\u0016J\u0012\u0010E\u001a\u0002032\b\u0010F\u001a\u0004\u0018\u00010GH\u0016J\u0006\u0010H\u001a\u000203J'\u0010I\u001a\u0002032\u000e\u0010J\u001a\n\u0012\u0004\u0012\u00020L\u0018\u00010K2\b\u0010M\u001a\u0004\u0018\u00010NH\u0016¢\u0006\u0002\u0010OJ\u0010\u0010P\u001a\u0002032\u0006\u0010Q\u001a\u00020RH\u0002J\u0010\u0010S\u001a\u0002032\b\b\u0002\u0010T\u001a\u00020\u0007J\u000e\u0010U\u001a\u0002032\u0006\u0010V\u001a\u00020\u0007J\u000e\u0010W\u001a\u0002032\u0006\u0010X\u001a\u00020\u0007J\b\u0010Y\u001a\u000203H\u0002J\u0018\u0010Z\u001a\u0002032\u0006\u0010[\u001a\u00020)2\b\b\u0002\u0010\\u001a\u00020\u0007R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010.\u001a\u0004\u0018\u00010/X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00100\u001a\u0004\u0018\u000101X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006]"}, d2 = {"Lcom/bytedance/android/livesdk/provider/outer/PreviewerView;", "Landroid/widget/FrameLayout;", "Lcom/bytedance/android/livesdk/preview/IPreviewLinkCallback;", "Lcom/bytedance/android/live/liveinteract/api/data/sei/utils/IBaseLiveSeiHelpForHost$Callback;", "context", "Landroid/content/Context;", "isFullMode", "", "attr", "Landroid/util/AttributeSet;", "defStyle", "", "(Landroid/content/Context;ZLandroid/util/AttributeSet;I)V", "failedCount", "isInLinkMode", "isPresenting", "lastList", "", "Lcom/bytedance/android/livesdkapi/model/SeiRegion;", "linkCount", "liveStatusListener", "Lcom/bytedance/android/live/base/api/outer/ILiveStatusListenerWrapper;", "getLiveStatusListener", "()Lcom/bytedance/android/live/base/api/outer/ILiveStatusListenerWrapper;", "setLiveStatusListener", "(Lcom/bytedance/android/live/base/api/outer/ILiveStatusListenerWrapper;)V", "mAudioLiveManager", "Lcom/bytedance/android/livesdk/preview/audio/AudioLivePreviewManager;", "mCoverView", "Lcom/bytedance/android/live/core/widget/HSImageView;", "mHadBindBackground", "mIsMute", "mLiveAlive", "mMaxCount", "mPlayerView", "Lcom/bytedance/android/livesdkapi/roomplayer/LivePlayerView;", "mPlayerViewContainer", "Landroid/view/ViewGroup;", "mQueryInterval", "", "mRoomStruct", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "mRootView", "mSaveHeight", "mSaveWidth", "mStartCheckTime", "mVideoTalkPreviewManager", "Lcom/bytedance/android/livesdk/preview/video/VideoTalkPreviewManager;", "seiHelper", "Lcom/bytedance/android/live/liveinteract/api/utils/LiveSeiHelper;", "adjustLinkMode", "", "adjustLiveContainerSize", "width", "height", "adjustTextureViewLink", "isLink", "bindBackground", "bindData", "isFromCheckLive", "changeStateByVersion", "version", "checkLiveAlive", "isVersionSupported", "ver", "onLinkUserCount", "seiLayout", "", "onOnlineListChangeBySei", "onSeiUpdated", "sei", "Lcom/bytedance/android/livesdkapi/model/SeiAppData;", "onShow", "onTalkStateUpdated", "ids", "", "", "isTalking", "", "([Ljava/lang/String;[Z)V", "registerPlayerEvent", "owner", "Landroidx/lifecycle/LifecycleOwner;", "release", "isForSmoothEnter", "setMute", "isMute", "setShouldDestroy", "shouldDestroy", "startCheckLiveState", IPerformanceManager.MODULE_STREAM, "room", "keepSurface", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.provider.outer.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class PreviewerView extends FrameLayout implements a.a {
    private ILiveStatusListenerWrapper a;
    private ViewGroup b;
    private ViewGroup c;
    private LivePlayerView d;
    private HSImageView e;
    private AudioLivePreviewManager f;
    private VideoTalkPreviewManager g;
    private boolean h;
    private com.bytedance.android.live.liveinteract.api.c_.f i;
    private Room j;
    private boolean k;
    private boolean l;
    private long m;
    private long n;
    private int o;
    private int p;
    private boolean q;
    private boolean r;
    private int s;
    private final int t;
    private List<? extends SeiRegion> u;
    private int v;
    private final boolean w;

    public PreviewerView(Context context, boolean z) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), z, null, 0, 12, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PreviewerView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "size", "Lkotlin/Pair;", "", "onChanged"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.provider.outer.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b<T> implements Observer<n<? extends Integer, ? extends Integer>> {
        b() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((n) ZeusTransformUtils.preCheckCast(obj, n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(n<Integer, Integer> nVar) {
            if (nVar != null) {
                PreviewerView.this.o = ((Number) ZeusTransformUtils.preCheckCast(nVar.a(), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
                PreviewerView.this.p = ((Number) ZeusTransformUtils.preCheckCast(nVar.b(), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
                ILiveStatusListenerWrapper a = PreviewerView.this.getA();
                if (a != null) {
                    a.onVideoSizeChanged(((Number) ZeusTransformUtils.preCheckCast(nVar.a(), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue(), ((Number) ZeusTransformUtils.preCheckCast(nVar.b(), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue());
                }
                PreviewerView.this.a(((Number) ZeusTransformUtils.preCheckCast(nVar.a(), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue(), ((Number) ZeusTransformUtils.preCheckCast(nVar.b(), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PreviewerView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "data", "", "onChanged"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.provider.outer.d$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c<T> implements Observer<String> {
        c() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(String str) {
            if (str != null) {
                com.bytedance.android.live.liveinteract.api.c_.f fVar = PreviewerView.this.i;
                if (fVar != null) {
                    fVar.a(str);
                }
                if (((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).length() > 0) {
                    try {
                        if (!new JSONObject(str).has("app_data") && PreviewerView.this.v > 0) {
                            PreviewerView.this.v = 0;
                            PreviewerView previewerView = PreviewerView.this;
                            previewerView.a(previewerView.v, new int[]{0, 0, 0});
                        }
                    } catch (JSONException unused) {
                    }
                }
                VideoTalkPreviewManager videoTalkPreviewManager = PreviewerView.this.g;
                if (videoTalkPreviewManager != null) {
                    videoTalkPreviewManager.a(str);
                }
                AudioLivePreviewManager audioLivePreviewManager = PreviewerView.this.f;
                if (audioLivePreviewManager != null) {
                    audioLivePreviewManager.a(str);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PreviewerView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "prepared", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.provider.outer.d$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class d<T> implements Observer<Boolean> {
        d() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Boolean bool) {
            LivePlayerView livePlayerView;
            if (!l.a(bool, true)) {
                return;
            }
            if (PreviewerView.this.l && (livePlayerView = PreviewerView.this.d) != null) {
                livePlayerView.setVisibility(0);
            }
            ILiveStatusListenerWrapper a = PreviewerView.this.getA();
            if (a != null) {
                a.onPrepare();
            }
            PreviewerView previewerView = PreviewerView.this;
            previewerView.setMute(previewerView.q);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PreviewerView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "complete", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.provider.outer.d$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class e<T> implements Observer<Boolean> {
        e() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Boolean bool) {
            if (!(!l.a(bool, true)) && PreviewerView.this.s < PreviewerView.this.t) {
                PreviewerView.this.c();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PreviewerView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "first", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.provider.outer.d$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class f<T> implements Observer<Boolean> {
        f() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Boolean bool) {
            ILiveStatusListenerWrapper a;
            if ((!l.a(bool, true)) || (a = PreviewerView.this.getA()) == null) {
                return;
            }
            a.onFirstFrame();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PreviewerView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", PlayerMonitorEvent.LEVEL_ERROR, "", "onChanged"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.provider.outer.d$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class g<T> implements Observer<String> {
        g() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(String str) {
            ILiveStatusListenerWrapper a;
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if ((charSequence == null || charSequence.length() == 0) || (a = PreviewerView.this.getA()) == null) {
                return;
            }
            a.onError(com.bytedance.android.livesdk.provider.outer.b.b(str, "ILiveView:playerMediaError", "play_error"));
        }
    }

    /* compiled from: PreviewerView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroidx/lifecycle/LifecycleOwner;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.provider.outer.d$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class h extends m implements Function1<LifecycleOwner, ab> {
        h() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((LifecycleOwner) ZeusTransformUtils.preCheckCast(obj, LifecycleOwner.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return ab.a;
        }

        public final void a(LifecycleOwner lifecycleOwner) {
            LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.d(lifecycleOwner2, "it");
            PreviewerView.a(PreviewerView.this, lifecycleOwner2);
        }
    }

    public static final /* synthetic */ void a(PreviewerView previewerView, LifecycleOwner lifecycleOwner) {
        previewerView.a((LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public /* synthetic */ PreviewerView(Context context, boolean z, AttributeSet attributeSet, int i, int i2, kotlin.jvm.internal.g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (i2 & 2) != 0 ? true : z, (i2 & 4) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (i2 & 8) != 0 ? 0 : i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PreviewerView(android.content.Context r5, boolean r6, android.util.AttributeSet r7, int r8) {
        /*
            r4 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            android.content.Context r5 = (android.content.Context) r5
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r7, r0, r1)
            android.util.AttributeSet r7 = (android.util.AttributeSet) r7
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r5, r0)
            r4.<init>(r5, r7, r8)
            r4.w = r6
            r7 = 1
            r4.k = r7
            r2 = 5000(0x1388, double:2.4703E-320)
            r4.n = r2
            r4.q = r7
            r7 = 5
            r4.t = r7
            android.view.LayoutInflater r7 = android.view.LayoutInflater.from(r5)
            int r8 = com.byted.broadcast.lite.R.layout.ttlive_preview_live_cover_base
            java.lang.String r0 = "layout"
            java.lang.String r2 = "ttlive_preview_live_cover_base"
            int r8 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r8, r0, r2)
            java.lang.Class<android.view.ViewGroup> r0 = android.view.ViewGroup.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r0, r1)
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            com.volcengine.zeus.transform.ZeusTransformUtils.inflate(r7, r8, r0, r1)
            android.view.View r7 = r4.getRootView()
            java.lang.String r8 = "rootView"
            kotlin.jvm.internal.l.b(r7, r8)
            int r0 = com.byted.broadcast.lite.R.id.view_rootview
            java.lang.String r2 = "id"
            java.lang.String r3 = "view_rootview"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r2, r3)
            android.view.View r7 = r7.findViewById(r0)
            java.lang.Class<android.widget.FrameLayout> r0 = android.widget.FrameLayout.class
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r7, r0, r1)
            android.widget.FrameLayout r7 = (android.widget.FrameLayout) r7
            java.lang.String r0 = "rootView.view_rootview"
            kotlin.jvm.internal.l.b(r7, r0)
            java.lang.Class<android.view.ViewGroup> r0 = android.view.ViewGroup.class
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r7, r0, r1)
            android.view.ViewGroup r7 = (android.view.ViewGroup) r7
            r4.b = r7
            android.view.View r7 = r4.getRootView()
            kotlin.jvm.internal.l.b(r7, r8)
            int r0 = com.byted.broadcast.lite.R.id.player_view_container
            java.lang.String r3 = "player_view_container"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r2, r3)
            android.view.View r7 = r7.findViewById(r0)
            java.lang.Class<android.widget.FrameLayout> r0 = android.widget.FrameLayout.class
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r7, r0, r1)
            android.widget.FrameLayout r7 = (android.widget.FrameLayout) r7
            java.lang.String r0 = "rootView.player_view_container"
            kotlin.jvm.internal.l.b(r7, r0)
            java.lang.Class<android.view.ViewGroup> r0 = android.view.ViewGroup.class
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r7, r0, r1)
            android.view.ViewGroup r7 = (android.view.ViewGroup) r7
            r4.c = r7
            if (r6 == 0) goto Lda
            android.view.View r6 = r4.getRootView()
            kotlin.jvm.internal.l.b(r6, r8)
            int r7 = com.byted.broadcast.lite.R.id.riv_cover
            java.lang.String r8 = "riv_cover"
            int r7 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r7, r2, r8)
            android.view.View r6 = r6.findViewById(r7)
            java.lang.Class<com.bytedance.android.live.core.widget.HSImageView> r7 = com.bytedance.android.live.core.widget.HSImageView.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, r7, r1)
            com.bytedance.android.live.core.widget.HSImageView r6 = (com.bytedance.android.live.core.widget.HSImageView) r6
            r4.e = r6
            com.bytedance.android.livesdk.preview.audio.c r6 = new com.bytedance.android.livesdk.preview.audio.c
            android.view.ViewGroup r7 = r4.b
            java.lang.Class<android.view.View> r8 = android.view.View.class
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r7, r8, r1)
            android.view.View r7 = (android.view.View) r7
            r6.<init>(r7)
            r4.f = r6
            com.bytedance.android.livesdk.preview.a.e r6 = new com.bytedance.android.livesdk.preview.a.e
            android.view.ViewGroup r7 = r4.b
            java.lang.Class<android.view.View> r8 = android.view.View.class
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r7, r8, r1)
            android.view.View r7 = (android.view.View) r7
            r6.<init>(r5, r7)
            r4.g = r6
        Lda:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.provider.outer.PreviewerView.<init>(android.content.Context, boolean, android.util.AttributeSet, int):void");
    }

    /* renamed from: getLiveStatusListener, reason: from getter */
    public final ILiveStatusListenerWrapper getA() {
        return this.a;
    }

    public final void setLiveStatusListener(ILiveStatusListenerWrapper iLiveStatusListenerWrapper) {
        this.a = (ILiveStatusListenerWrapper) ZeusTransformUtils.wrapperContextForParams(iLiveStatusListenerWrapper, ILiveStatusListenerWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final void a(Room room, boolean z) {
        l.d(room, "room");
        this.j = room;
        if (room != null) {
            this.i = new com.bytedance.android.live.liveinteract.api.c_.f((a.a) ZeusTransformUtils.preCheckCast(this, a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.b(context, "context");
            this.d = new LivePlayerView(context, new LivePlayerConfig(ILivePlayerScene.INSTANCE.scene("smooth_preview"), String.valueOf(room.getId()), null, false, null, false, false, IRenderView.RenderViewType.KEEP_TEXTURE_RENDER_VIEW, false, 0, false, 1916, null));
            this.c.removeAllViews();
            this.c.addView((View) ZeusTransformUtils.preCheckCast(this.d, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            b(false);
            e();
            if (this.k) {
                LiveRequest.Builder builder = new LiveRequest.Builder();
                LiveMode streamType = room.getStreamType();
                l.b(streamType, "room.streamType");
                LiveRequest build = builder.streamType(streamType).preview(true).mute(true).build();
                build.setLegacyPullUrl(room.buildPullUrl());
                build.setLegacySdkParams(room.getSdkParams());
                LivePlayerView livePlayerView = this.d;
                if (livePlayerView == null) {
                    l.a();
                }
                livePlayerView.getClient().stream(build, (Function1) ZeusTransformUtils.preCheckCast(new h(), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                LivePlayerView livePlayerView2 = this.d;
                if (livePlayerView2 == null) {
                    l.a();
                }
                livePlayerView2.setScaleType(2);
                b(0);
                AudioLivePreviewManager audioLivePreviewManager = this.f;
                if (audioLivePreviewManager != null) {
                    audioLivePreviewManager.b();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        if (System.currentTimeMillis() - this.m < this.n) {
            return;
        }
        this.m = System.currentTimeMillis();
        e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(boolean z) {
        Room room = this.j;
        if (room != null) {
            AudioLivePreviewManager audioLivePreviewManager = this.f;
            if (audioLivePreviewManager != null) {
                if (room == null) {
                    l.a();
                }
                audioLivePreviewManager.a(room, this.k);
            }
            VideoTalkPreviewManager videoTalkPreviewManager = this.g;
            if (videoTalkPreviewManager != null) {
                Room room2 = this.j;
                if (room2 == null) {
                    l.a();
                }
                videoTalkPreviewManager.a(room2, this.k);
            }
            d();
            b(0);
            if (z) {
                return;
            }
            e();
        }
    }

    private final void d() {
        if (this.e == null || this.j == null || !this.w) {
            return;
        }
        VideoTalkPreviewManager videoTalkPreviewManager = this.g;
        if (videoTalkPreviewManager != null) {
            if (videoTalkPreviewManager == null) {
                l.a();
            }
            if (videoTalkPreviewManager.getF()) {
                return;
            }
        }
        if (this.r) {
            return;
        }
        this.r = true;
        Room room = this.j;
        if (room == null) {
            l.a();
        }
        ImageModel imageModel = room.background;
        if (imageModel != null) {
            com.bytedance.android.livesdk.chatroom.utils.l.a(this.e, new ImageModel(imageModel.getUri(), imageModel.getUrls()), (com.facebook.imagepipeline.k.d) ZeusTransformUtils.preCheckCast(new aj(5, 0.0f, null), com.facebook.imagepipeline.k.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return;
        }
        float b2 = an.b() / an.a();
        Room room2 = this.j;
        if (room2 == null) {
            l.a();
        }
        if (room2.getCover() != null) {
            HSImageView hSImageView = this.e;
            Room room3 = this.j;
            if (room3 == null) {
                l.a();
            }
            com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView, room3.getCover(), (com.facebook.imagepipeline.k.d) ZeusTransformUtils.preCheckCast(new aj(2, b2, null), com.facebook.imagepipeline.k.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("res://");
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.b(context, "context");
        sb.append(context.getPackageName());
        sb.append("/");
        sb.append(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_live_default_bg, "drawable", "ttlive_ic_live_default_bg"));
        com.bytedance.android.livesdk.chatroom.utils.l.a(this.e, sb.toString(), (com.facebook.imagepipeline.k.d) ZeusTransformUtils.preCheckCast(new aj(5, b2, null), com.facebook.imagepipeline.k.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    private final void e() {
        com.bytedance.android.livesdk.al.e k;
        if (this.j == null || (k = com.bytedance.android.livesdk.al.h.k()) == null) {
            return;
        }
        Room room = this.j;
        if (room == null) {
            l.a();
        }
        k.a(room.getId(), "preview_status_check", (ICheckRoomStatusCallback) ZeusTransformUtils.preCheckCast(new a(), ICheckRoomStatusCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* compiled from: PreviewerView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/provider/outer/PreviewerView$checkLiveAlive$1", "Lcom/bytedance/android/livesdkapi/service/ICheckRoomStatusCallback;", "onFailed", "", "onSuccess", "alive", "", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.provider.outer.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a implements ICheckRoomStatusCallback {
        a() {
        }

        @Override // com.bytedance.android.livesdkapi.service.ICheckRoomStatusCallback
        public void onSuccess(boolean alive) {
            ILivePlayerClient client;
            if (alive != PreviewerView.this.k) {
                PreviewerView.this.k = alive;
                PreviewerView.this.b(true);
            }
            ILiveStatusListenerWrapper a = PreviewerView.this.getA();
            if (a != null) {
                a.onLiveStatusChange(alive);
            }
            if (!alive) {
                LivePlayerView livePlayerView = PreviewerView.this.d;
                if (livePlayerView != null && (client = livePlayerView.getClient()) != null) {
                    client.stopAndRelease((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(PreviewerView.this.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
                LivePlayerView livePlayerView2 = PreviewerView.this.d;
                if (livePlayerView2 != null) {
                    livePlayerView2.setVisibility(8);
                }
            }
            PreviewerView.this.s = 0;
        }

        @Override // com.bytedance.android.livesdkapi.service.ICheckRoomStatusCallback
        public void onFailed() {
            PreviewerView.this.s++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i, int i2) {
        LivePlayerView livePlayerView;
        if (!this.h && i > 0 && i2 > 0 && (livePlayerView = this.d) != null) {
            if (livePlayerView == null) {
                l.a();
            }
            ViewGroup.LayoutParams layoutParams = livePlayerView.getLayoutParams();
            if (layoutParams == null) {
                throw new u("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.MarginLayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            int screenWidth = this.w ? UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) : this.c.getWidth();
            int screenHeight = this.w ? UIUtils.getScreenHeight((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) : this.c.getHeight();
            float f2 = screenWidth / screenHeight;
            if (i > i2) {
                marginLayoutParams.width = screenWidth;
                marginLayoutParams.height = (int) ((marginLayoutParams.width * i2) / i);
                marginLayoutParams.topMargin = ay.b(124.0f);
                LivePlayerView livePlayerView2 = this.d;
                if (livePlayerView2 == null) {
                    l.a();
                }
                livePlayerView2.getRenderView().setScaleType(0);
            } else if (f2 >= 0.6666667f) {
                marginLayoutParams.height = screenHeight;
                marginLayoutParams.width = (int) ((marginLayoutParams.height * i) / i2);
                marginLayoutParams.topMargin = 0;
                LivePlayerView livePlayerView3 = this.d;
                if (livePlayerView3 == null) {
                    l.a();
                }
                livePlayerView3.setScaleType(2);
            } else {
                marginLayoutParams.width = screenWidth;
                marginLayoutParams.height = -1;
                marginLayoutParams.topMargin = 0;
                LivePlayerView livePlayerView4 = this.d;
                if (livePlayerView4 == null) {
                    l.a();
                }
                livePlayerView4.setScaleType(2);
            }
            if (!this.w) {
                marginLayoutParams.topMargin = 0;
            }
            LivePlayerView livePlayerView5 = this.d;
            if (livePlayerView5 == null) {
                l.a();
            }
            livePlayerView5.getRenderView().setVideoSize(i, i2);
            LivePlayerView livePlayerView6 = this.d;
            if (livePlayerView6 == null) {
                l.a();
            }
            View selfView = livePlayerView6.getRenderView().getSelfView();
            if (selfView != null) {
                selfView.setTranslationX(0.0f);
            }
            LivePlayerView livePlayerView7 = this.d;
            if (livePlayerView7 == null) {
                l.a();
            }
            ViewGroup.LayoutParams layoutParams2 = livePlayerView7.getRenderView().getLayoutParams();
            if (layoutParams2 == null) {
                throw new u("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            }
            ((FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, FrameLayout.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).gravity = 17;
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(!ZeusTransformUtils.instanceOf(marginLayoutParams, FrameLayout.LayoutParams.class) ? null : marginLayoutParams, FrameLayout.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (layoutParams3 != null) {
                layoutParams3.gravity = 1;
            }
            LivePlayerView livePlayerView8 = this.d;
            if (livePlayerView8 == null) {
                l.a();
            }
            livePlayerView8.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(marginLayoutParams, ViewGroup.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    private final void b(int i) {
        LivePlayerView livePlayerView = this.d;
        if (livePlayerView != null) {
            if (livePlayerView == null) {
                l.a();
            }
            ViewGroup.LayoutParams layoutParams = livePlayerView.getLayoutParams();
            if (layoutParams == null) {
                throw new u("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.MarginLayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (i == 0) {
                this.h = false;
                marginLayoutParams.topMargin = 0;
            } else if (i == 1) {
                this.h = true;
                marginLayoutParams.topMargin = this.p < this.o ? ay.b(124.0f) : 0;
            } else if (i == 2) {
                this.h = true;
                marginLayoutParams.topMargin = this.p < this.o ? ay.b(124.0f) : 0;
            }
            if (!this.w) {
                marginLayoutParams.topMargin = 0;
            }
            LivePlayerView livePlayerView2 = this.d;
            if (livePlayerView2 == null) {
                l.a();
            }
            livePlayerView2.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(marginLayoutParams, ViewGroup.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    private final void a(LifecycleOwner lifecycleOwner) {
        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LivePlayerView livePlayerView = this.d;
        if (livePlayerView != null) {
            if (livePlayerView == null) {
                l.a();
            }
            IRoomEventHub eventHub = livePlayerView.getClient().getEventHub();
            eventHub.getVideoSizeChanged().observe(lifecycleOwner2, (Observer) ZeusTransformUtils.preCheckCast(new b(), Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            eventHub.getSeiUpdate().observe(lifecycleOwner2, (Observer) ZeusTransformUtils.preCheckCast(new c(), Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            eventHub.getPlayPrepared().observe(lifecycleOwner2, (Observer) ZeusTransformUtils.preCheckCast(new d(), Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            eventHub.getPlayComplete().observe(lifecycleOwner2, (Observer) ZeusTransformUtils.preCheckCast(new e(), Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            eventHub.getFirstFrame().observe(lifecycleOwner2, (Observer) ZeusTransformUtils.preCheckCast(new f(), Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            eventHub.getPlayerMediaError().observe(lifecycleOwner2, (Observer) ZeusTransformUtils.preCheckCast(new g(), Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    public final void a() {
        this.l = true;
        LivePlayerView livePlayerView = this.d;
        if (livePlayerView != null) {
            livePlayerView.setVisibility(0);
        }
        this.h = false;
    }

    public final void a(boolean z) {
        LivePlayerView livePlayerView;
        ILivePlayerClient client;
        this.l = false;
        if (this.j != null) {
            if (!z && (livePlayerView = this.d) != null && (client = livePlayerView.getClient()) != null) {
                client.stopAndRelease((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            AudioLivePreviewManager audioLivePreviewManager = this.f;
            if (audioLivePreviewManager != null) {
                audioLivePreviewManager.a();
            }
        }
    }

    public final void setShouldDestroy(boolean shouldDestroy) {
        ILivePlayerClient client;
        LivePlayerView livePlayerView = this.d;
        if (livePlayerView == null || (client = livePlayerView.getClient()) == null) {
            return;
        }
        client.setShouldDestroy(shouldDestroy);
    }

    public final void setMute(boolean isMute) {
        ILivePlayerClient client;
        ILivePlayerClient client2;
        this.q = isMute;
        if (isMute) {
            LivePlayerView livePlayerView = this.d;
            if (livePlayerView == null || (client2 = livePlayerView.getClient()) == null) {
                return;
            }
            client2.mute();
            return;
        }
        LivePlayerView livePlayerView2 = this.d;
        if (livePlayerView2 == null || (client = livePlayerView2.getClient()) == null) {
            return;
        }
        client.unmute();
    }

    public void a(int i, int[] iArr) {
        if (iArr != null) {
            if (!(iArr.length >= 3)) {
                iArr = null;
            }
            if (iArr != null) {
                b(i);
            }
        }
    }

    public boolean isVersionSupported(int ver) {
        a(ver);
        return ay.a(Integer.valueOf(ver), new Object[]{1, 3, 5});
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x00bb, code lost:
    
        if (r0 != true) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onSeiUpdated(com.bytedance.android.livesdkapi.model.SeiAppData r9) {
        /*
            Method dump skipped, instructions count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.provider.outer.PreviewerView.onSeiUpdated(com.bytedance.android.livesdkapi.model.SeiAppData):void");
    }

    private final void c(boolean z) {
        LivePlayerView livePlayerView = this.d;
        if (livePlayerView != null) {
            if (livePlayerView == null) {
                l.a();
            }
            ViewGroup.LayoutParams layoutParams = livePlayerView.getRenderView().getLayoutParams();
            if (!ZeusTransformUtils.instanceOf(layoutParams, FrameLayout.LayoutParams.class)) {
                layoutParams = null;
            }
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, FrameLayout.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (layoutParams2 != null) {
                layoutParams2.gravity = z ? 85 : 17;
                LivePlayerView livePlayerView2 = this.d;
                if (livePlayerView2 == null) {
                    l.a();
                }
                livePlayerView2.getRenderView().setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }
    }

    public void a(String[] strArr, boolean[] zArr) {
        VideoTalkPreviewManager videoTalkPreviewManager = this.g;
        if (videoTalkPreviewManager != null) {
            videoTalkPreviewManager.a(strArr, zArr);
        }
        AudioLivePreviewManager audioLivePreviewManager = this.f;
        if (audioLivePreviewManager != null) {
            audioLivePreviewManager.a(strArr, zArr);
        }
    }

    public void a(int i) {
        VideoTalkPreviewManager videoTalkPreviewManager = this.g;
        if (videoTalkPreviewManager != null) {
            videoTalkPreviewManager.a(i);
        }
        AudioLivePreviewManager audioLivePreviewManager = this.f;
        if (audioLivePreviewManager != null) {
            audioLivePreviewManager.a(i);
        }
    }

    public void b() {
        AudioLivePreviewManager audioLivePreviewManager = this.f;
        if (audioLivePreviewManager != null) {
            audioLivePreviewManager.c();
        }
        VideoTalkPreviewManager videoTalkPreviewManager = this.g;
        if (videoTalkPreviewManager != null) {
            videoTalkPreviewManager.d();
        }
    }
}

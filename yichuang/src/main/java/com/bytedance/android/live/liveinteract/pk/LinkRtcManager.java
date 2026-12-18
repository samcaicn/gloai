package com.bytedance.android.live.liveinteract.pk;

import android.text.TextUtils;
import android.view.SurfaceView;
import androidx.lifecycle.Observer;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.linkpk.c;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.LinkCrossRoomWidget;
import com.bytedance.android.live.liveinteract.pk.PkControlWidget;
import com.bytedance.android.live.liveinteract.plantform.base.IInteractAnchorService;
import com.bytedance.android.live.liveinteract.plantform.base.g;
import com.bytedance.android.live.liveinteract.plantform.core.AnchorRtcManager;
import com.bytedance.android.live.liveinteract.plantform.core.BaseRtcListener;
import com.bytedance.android.live.liveinteract.plantform.core.IRtcConfigInvocation;
import com.bytedance.android.live.liveinteract.plantform.core.IRtcListener;
import com.bytedance.android.live.pushstream.event.RtcExtraDataEvent;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra;
import com.bytedance.ies.sdk.widgets.LiveWidget;
import com.ss.avframework.livestreamv2.c_.b_;
import com.ss.avframework.livestreamv2.c_.b_.e_.a;
import com.ss.bytertc.engine.e_;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: LinkRtcManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 Z2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001ZB'\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\b\u0010:\u001a\u00020;H\u0002J\u0006\u0010<\u001a\u00020;J\u0006\u0010=\u001a\u00020;J\b\u0010>\u001a\u00020;H\u0002J\u0006\u0010?\u001a\u00020;J\u0012\u0010@\u001a\u00020;2\b\u0010A\u001a\u0004\u0018\u00010\u0002H\u0016J\u0006\u0010B\u001a\u00020;J\u0016\u0010C\u001a\u00020;2\u0006\u0010D\u001a\u00020 2\u0006\u0010E\u001a\u00020\nJ\u0006\u0010F\u001a\u00020;J\u0010\u0010G\u001a\u00020;2\b\u0010D\u001a\u0004\u0018\u00010 J\u0015\u0010H\u001a\u00020;2\b\u0010I\u001a\u0004\u0018\u00010J¢\u0006\u0002\u0010KJ\u0006\u0010L\u001a\u00020;J\u000e\u0010M\u001a\u00020;2\u0006\u0010I\u001a\u00020JJ\u000e\u0010N\u001a\u00020;2\u0006\u0010O\u001a\u00020JJ\u0012\u0010P\u001a\u00020;2\n\b\u0002\u0010Q\u001a\u0004\u0018\u000109J\b\u0010R\u001a\u00020;H\u0002J\b\u0010S\u001a\u00020;H\u0002J\b\u0010T\u001a\u00020;H\u0002J\u0012\u0010U\u001a\u00020;2\b\u0010D\u001a\u0004\u0018\u00010 H\u0002J\u0010\u0010V\u001a\u00020;2\u0006\u0010W\u001a\u00020XH\u0002J\b\u0010Y\u001a\u00020\nH\u0002R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u000e\u0010\u001e\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\"\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0010\u0010(\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u000e\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010/\u001a\u0004\u0018\u000100X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u000e\u00105\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00106\u001a\u0004\u0018\u000107X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00108\u001a\u0004\u0018\u000109X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006["}, d2 = {"Lcom/bytedance/android/live/liveinteract/pk/LinkRtcManager;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "mRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "mDataHolder", "Lcom/bytedance/android/live/linkpk/LinkCrossRoomDataHolder;", "mDataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "mIsAnchor", "", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;Lcom/bytedance/android/live/linkpk/LinkCrossRoomDataHolder;Lcom/bytedance/ies/sdk/widgets/DataCenter;Z)V", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "mConfirmReceiveReplySeiSubscribe", "Lio/reactivex/disposables/Disposable;", "getMDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "setMDataCenter", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "getMDataHolder", "()Lcom/bytedance/android/live/linkpk/LinkCrossRoomDataHolder;", "setMDataHolder", "(Lcom/bytedance/android/live/linkpk/LinkCrossRoomDataHolder;)V", "mFirstFrameTimer", "mHasReceiveReplySei", "getMIsAnchor", "()Z", "setMIsAnchor", "(Z)V", "mIsReceiveAgreeReply", "mLiveVideoClientFactory", "Lcom/bytedance/android/livesdk/chatroom/interact/LiveVideoClientFactory;", "mPkStartTimer", "mPkStreamMixer", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/mixer/PkStreamMixer;", "getMPkStreamMixer", "()Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/mixer/PkStreamMixer;", "setMPkStreamMixer", "(Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/mixer/PkStreamMixer;)V", "mReplySeiTimer", "getMRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "setMRoom", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "mRtcListener", "Lcom/bytedance/android/live/liveinteract/plantform/core/IRtcListener;", "mRtcManager", "Lcom/bytedance/android/live/liveinteract/plantform/core/AnchorRtcManager;", "getMRtcManager", "()Lcom/bytedance/android/live/liveinteract/plantform/core/AnchorRtcManager;", "setMRtcManager", "(Lcom/bytedance/android/live/liveinteract/plantform/core/AnchorRtcManager;)V", "mRtcPushStream", "mSurfaceView", "Landroid/view/SurfaceView;", "mTurnOffEnginCallback", "Lcom/bytedance/android/live/liveinteract/pk/PkControlWidget$TurnOffEngineCallback;", "addReceiveReplySei", "", "addSurfaceView", "clearStatus", "observeInviterReceiveReply", "onCancelInviteSuccess", "onChanged", "kvData", "onDestroy", "onInviteSuccess", "liveVideoClientFactory", "rtcPushStream", "onReceiveCancel", "onReceiveInvite", "onReceiveReply", "replyStatus", "", "(Ljava/lang/Integer;)V", "onReplyFailed", "onReplyPersonally", "onReplySuccess", "replyStats", "onTurnOffEngine", "turnOffEngineCallback", "startFirstFrameTimeDown", "startPKStartTimeDown", "startReplySeiTimer", "startRtcAdvance", "unloadPkWidgetAndStopRtc", "reqSrc", "", "useHighQuality", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.pk.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LinkRtcManager implements Observer<com.bytedance.ies.sdk.widgets.d> {
    public static final a a = new a(null);
    private com.bytedance.android.livesdk.chatroom.g_.e b;
    private boolean c;
    private AnchorRtcManager d;
    private SurfaceView e;
    private Disposable f;
    private Disposable g;
    private PkControlWidget.a h;
    private com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.e_.b i;
    private Disposable j;
    private boolean k;
    private Disposable l;
    private boolean m;
    private final CompositeDisposable n;
    private final IRtcListener o;
    private Room p;
    private com.bytedance.android.live.linkpk.c q;
    private com.bytedance.ies.sdk.widgets.a r;
    private boolean s;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinkRtcManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.pk.f$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T> implements Consumer<Long> {
        final /* synthetic */ JSONObject b;

        b(JSONObject jSONObject) {
            this.b = jSONObject;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            AnchorRtcManager d = LinkRtcManager.this.getD();
            if (d != null) {
                d.a("pk_rtc_sei_key", this.b);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinkRtcManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "event", "Lcom/bytedance/android/live/pushstream/event/RtcExtraDataEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.pk.f$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d<T> implements Consumer<RtcExtraDataEvent> {
        d() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((RtcExtraDataEvent) ZeusTransformUtils.preCheckCast(obj, RtcExtraDataEvent.class, "com.byted.broadcast.lite"));
        }

        public final void a(RtcExtraDataEvent rtcExtraDataEvent) {
            if (LinkRtcManager.this.getQ().i || LinkRtcManager.this.k) {
                return;
            }
            String data = rtcExtraDataEvent.getData();
            StringBuilder sb = new StringBuilder();
            sb.append("receive sei");
            sb.append((Object) (data != null ? data : ""));
            sb.append(",");
            sb.append(LinkRtcManager.this.getQ().c);
            com.bytedance.android.live.core.b_.a.c("LinkRtcManager", sb.toString());
            JSONObject jSONObject = new JSONObject(data);
            if (jSONObject.has("pk_rtc_sei_key")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("pk_rtc_sei_key");
                kotlin.jvm.internal.l.b(jSONObject2, "seiObject.getJSONObject(\"pk_rtc_sei_key\")");
                jSONObject2.getLong("ts");
                long j = jSONObject2.getLong("channel_id");
                int i = jSONObject2.getInt("status");
                if (LinkRtcManager.this.getQ().c == j && i == 1) {
                    LinkRtcManager.this.k = true;
                    Disposable disposable = LinkRtcManager.this.l;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    LinkRtcManager.this.getQ().bg = true;
                    com.bytedance.android.live.liveinteract.plantform.base.g s = g.CC.s();
                    if (s == null) {
                        com.bytedance.android.live.core.b_.a.e("PK_Link_OPT", "service is null");
                    }
                    if (s != null) {
                        if (!s.f(4)) {
                            s.b(4);
                            com.bytedance.android.live.core.b_.a.e("PK_Link_OPT", "not in link_mode");
                        }
                        LiveWidget g = s.g(4);
                        if (!ZeusTransformUtils.instanceOf(g, LinkCrossRoomWidget.class)) {
                            g = null;
                        }
                        LinkCrossRoomWidget linkCrossRoomWidget = (LinkCrossRoomWidget) ZeusTransformUtils.preCheckCast(g, LinkCrossRoomWidget.class, "com.byted.broadcast.lite");
                        if (linkCrossRoomWidget != null) {
                            linkCrossRoomWidget.m();
                        }
                        com.bytedance.android.live.core.b_.a.c("LinkRtcManager", "pkBizOptOpenBattle by sei");
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinkRtcManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "e", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.pk.f$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e<T> implements Consumer<Throwable> {
        public static final e a = new e();

        e() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            th.printStackTrace();
            StringBuilder sb = new StringBuilder();
            sb.append("parse rtc sei error");
            String message = th.getMessage();
            if (message == null) {
                message = "";
            }
            sb.append((Object) message);
            com.bytedance.android.live.core.b_.a.e("LinkRtcManager", sb.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinkRtcManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.pk.f$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class h<T> implements Consumer<Long> {
        h() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            LinkRtcManager.this.a("first_frame_timeout");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinkRtcManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.pk.f$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class i<T> implements Consumer<Throwable> {
        i() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            LinkRtcManager.this.a("first_frame_timeout");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinkRtcManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.pk.f$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class j<T> implements Consumer<Long> {
        j() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            LinkRtcManager.this.a("business_link_timeout");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinkRtcManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.pk.f$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class k<T> implements Consumer<Throwable> {
        k() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            LinkRtcManager.this.a("business_link_timeout");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinkRtcManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.pk.f$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class l<T> implements Consumer<Long> {
        l() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            LinkRtcManager.this.a("reply_sei_timeout");
            Disposable disposable = LinkRtcManager.this.g;
            if (disposable != null) {
                disposable.dispose();
            }
            Disposable disposable2 = LinkRtcManager.this.f;
            if (disposable2 != null) {
                disposable2.dispose();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinkRtcManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.pk.f$m */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class m<T> implements Consumer<Throwable> {
        m() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            LinkRtcManager.this.a("reply_sei_timeout");
            Disposable disposable = LinkRtcManager.this.g;
            if (disposable != null) {
                disposable.dispose();
            }
            Disposable disposable2 = LinkRtcManager.this.f;
            if (disposable2 != null) {
                disposable2.dispose();
            }
        }
    }

    public LinkRtcManager(Room room, com.bytedance.android.live.linkpk.c cVar, com.bytedance.ies.sdk.widgets.a aVar, boolean z) {
        kotlin.jvm.internal.l.d(room, "mRoom");
        kotlin.jvm.internal.l.d(cVar, "mDataHolder");
        this.p = room;
        this.q = cVar;
        this.r = aVar;
        this.s = z;
        this.n = new CompositeDisposable();
        com.bytedance.android.live.linkpk.c.h().a("data_pk_state", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        m();
        this.o = (IRtcListener) ZeusTransformUtils.preCheckCast(new c(), IRtcListener.class, "com.byted.broadcast.lite");
    }

    public static final /* synthetic */ void a(LinkRtcManager linkRtcManager, PkControlWidget.a aVar) {
        linkRtcManager.h = (PkControlWidget.a) ZeusTransformUtils.wrapperContextForParams(aVar, PkControlWidget.a.class, "com.byted.broadcast.lite");
    }

    public static final /* synthetic */ void a(LinkRtcManager linkRtcManager, com.bytedance.android.livesdk.chatroom.g_.e eVar) {
        linkRtcManager.b((com.bytedance.android.livesdk.chatroom.g_.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.bytedance.android.livesdk.chatroom.g_.e.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: i, reason: from getter */
    public final Room getP() {
        return this.p;
    }

    /* renamed from: j, reason: from getter */
    public final com.bytedance.android.live.linkpk.c getQ() {
        return this.q;
    }

    /* renamed from: k, reason: from getter */
    public final com.bytedance.ies.sdk.widgets.a getR() {
        return this.r;
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: a, reason: from getter */
    public final AnchorRtcManager getD() {
        return this.d;
    }

    public final void a(com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.e_.b bVar) {
        this.i = bVar;
    }

    /* renamed from: b, reason: from getter */
    public final com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.e_.b getI() {
        return this.i;
    }

    /* compiled from: LinkRtcManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/liveinteract/pk/LinkRtcManager$Companion;", "", "()V", "TAG", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.pk.f$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* compiled from: LinkRtcManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000Q\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0018\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\bH\u0016J\b\u0010\t\u001a\u00020\u0003H\u0016J,\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J,\u0010\u0012\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\u0018\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005H\u0016J \u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\bH\u0016J\b\u0010\u0017\u001a\u00020\u0003H\u0016J1\u0010\u0018\u001a\u00020\u00032\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0002\u0010\u001fJ\u0010\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\fH\u0016J\u001a\u0010\"\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010#\u001a\u00020\u0005H\u0016J\u0012\u0010$\u001a\u00020\u00032\b\u0010%\u001a\u0004\u0018\u00010&H\u0016¨\u0006'"}, d2 = {"com/bytedance/android/live/liveinteract/pk/LinkRtcManager$mRtcListener$1", "Lcom/bytedance/android/live/liveinteract/plantform/core/BaseRtcListener;", "onEndFailed", "", "code", "", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onEndSuccess", "onFirstRemoteVideoFrame", "linkId", "", "surfaceView", "Landroid/view/SurfaceView;", "width", "", "height", "onFirstRemoteVideoFrameRender", "onPushStreamQuality", "videoBitrate", "audioBitrate", "onStartFailed", "onStartSuccess", "onTalkStateUpdated", "ids", "", "talkStates", "", "talkVolumes", "", "([Ljava/lang/String;[Z[I)V", "onUserJoined", "interactId", "onUserLeaved", "reason", "updateConfig", "config", "Lcom/ss/avframework/livestreamv2/core/interact/model/InteractConfig;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.pk.f$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c extends BaseRtcListener {
        @Override // com.bytedance.android.live.liveinteract.plantform.core.BaseRtcListener, com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
        public void onFirstRemoteVideoFrame(String linkId, SurfaceView surfaceView, int width, int height) {
        }

        @Override // com.bytedance.android.live.liveinteract.plantform.core.BaseRtcListener, com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
        public void onUserJoined(String interactId) {
            kotlin.jvm.internal.l.d(interactId, "interactId");
        }

        c() {
        }

        @Override // com.bytedance.android.live.liveinteract.plantform.core.BaseRtcListener, com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
        public void onStartSuccess() {
            AnchorRtcManager d = LinkRtcManager.this.getD();
            if (d != null) {
                d.b();
            }
            if (LinkRtcManager.this.getQ().i && LinkRtcManager.this.m && LinkRtcManager.this.getQ().bg) {
                LinkRtcManager.this.p();
            }
        }

        @Override // com.bytedance.android.live.liveinteract.plantform.core.BaseRtcListener, com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
        public void onEndSuccess() {
            com.bytedance.ies.sdk.widgets.a r;
            if (LinkRtcManager.this.h != null) {
                PkControlWidget.a aVar = LinkRtcManager.this.h;
                if (aVar != null) {
                    aVar.a();
                }
                LinkRtcManager.a(LinkRtcManager.this, (PkControlWidget.a) ZeusTransformUtils.preCheckCast((Object) null, PkControlWidget.a.class, "com.byted.broadcast.lite"));
            } else {
                com.bytedance.android.live.liveinteract.plantform.base.g s = g.CC.s();
                if (s != null && s.f(4) && (r = LinkRtcManager.this.getR()) != null) {
                    r.a("cmd_pk_state_change", new com.bytedance.android.livesdk.chatroom.event.u(1));
                }
            }
            LinkRtcManager.this.c();
        }

        @Override // com.bytedance.android.live.liveinteract.plantform.core.BaseRtcListener, com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
        public void onFirstRemoteVideoFrameRender(String linkId, SurfaceView surfaceView, int width, int height) {
            if (!(LinkRtcManager.this.getQ().i && LinkRtcManager.this.getQ().bk) && (LinkRtcManager.this.getQ().i || !LinkRtcManager.this.getQ().bj)) {
                return;
            }
            Disposable disposable = LinkRtcManager.this.f;
            if (disposable != null) {
                disposable.dispose();
            }
            LinkRtcManager.this.e = surfaceView;
            LinkRtcManager.this.e();
            com.bytedance.android.live.liveinteract.plantform.base.g s = g.CC.s();
            if (s == null || !s.f(4)) {
                return;
            }
            LiveWidget g = s.g(4);
            if (!ZeusTransformUtils.instanceOf(g, LinkCrossRoomWidget.class)) {
                g = null;
            }
            LinkCrossRoomWidget linkCrossRoomWidget = (LinkCrossRoomWidget) ZeusTransformUtils.preCheckCast(g, LinkCrossRoomWidget.class, "com.byted.broadcast.lite");
            if (linkCrossRoomWidget != null) {
                LinkRtcManager.this.getQ().bi = true;
                linkCrossRoomWidget.l();
            }
        }

        @Override // com.bytedance.android.live.liveinteract.plantform.core.BaseRtcListener, com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
        public void onStartFailed(long code, Exception exception) {
            AnchorRtcManager d;
            if (LinkRtcManager.this.getQ().i) {
                if (!LinkRtcManager.this.getQ().bk) {
                    if (LinkRtcManager.this.b == null || (d = LinkRtcManager.this.getD()) == null) {
                        return;
                    }
                    d.a(LinkRtcManager.this.b, (IRtcConfigInvocation) ZeusTransformUtils.preCheckCast(this, IRtcConfigInvocation.class, "com.byted.broadcast.lite"), false, false);
                    return;
                }
                LinkRtcManager.this.a("rtc_start_error");
                return;
            }
            if (LinkRtcManager.this.getQ().bj) {
                LinkRtcManager.this.a("rtc_start_error");
                return;
            }
            AnchorRtcManager d2 = LinkRtcManager.this.getD();
            if (d2 != null) {
                d2.a(LinkRtcManager.this.b, (IRtcConfigInvocation) ZeusTransformUtils.preCheckCast(this, IRtcConfigInvocation.class, "com.byted.broadcast.lite"), false, false);
            }
        }

        @Override // com.bytedance.android.live.liveinteract.plantform.core.BaseRtcListener, com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
        public void onEndFailed(long code, Exception exception) {
            PkControlWidget.a aVar = LinkRtcManager.this.h;
            if (aVar != null) {
                aVar.a((int) code, exception != null ? exception.getMessage() : null);
            }
            LinkRtcManager.a(LinkRtcManager.this, (PkControlWidget.a) ZeusTransformUtils.preCheckCast((Object) null, PkControlWidget.a.class, "com.byted.broadcast.lite"));
        }

        @Override // com.bytedance.android.live.liveinteract.plantform.core.BaseRtcListener, com.bytedance.android.live.liveinteract.plantform.core.IRtcConfigInvocation
        public void updateConfig(com.ss.avframework.livestreamv2.c_.b_.e_.b bVar) {
            a.l lVar = LinkRtcManager.this.l() ? a.l.e : a.l.d;
            LinkRtcManager.this.a(new com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.e_.b(lVar));
            if (bVar != null) {
                bVar.a((b.g) ZeusTransformUtils.preCheckCast(LinkRtcManager.this.getI(), b.g.class, "com.byted.broadcast.lite"));
            }
            if (bVar != null) {
                bVar.i("#1F212C");
            }
            if (bVar != null) {
                StreamUrl streamUrl = LinkRtcManager.this.getP().getStreamUrl();
                kotlin.jvm.internal.l.b(streamUrl, "mRoom.streamUrl");
                bVar.h(streamUrl.getRtmpPushUrl());
            }
            if (bVar != null) {
                bVar.a(a.e.a);
            }
            if (bVar != null) {
                bVar.a(lVar);
            }
            if (bVar != null) {
                bVar.a(a.d.a);
            }
            if (bVar != null) {
                bVar.a(e.d.a);
            }
            if (bVar != null) {
                bVar.d(2);
            }
            if (bVar != null) {
                bVar.a(a.h.b);
            }
            if (bVar != null) {
                bVar.g(LinkRtcManager.this.getQ().L);
            }
            if (bVar != null) {
                bVar.a(300);
            }
            IService a = com.bytedance.android.live.m.e.a(IHostContext.class);
            kotlin.jvm.internal.l.b(a, "ServiceManager.getServic…IHostContext::class.java)");
            if (((IHostContext) ZeusTransformUtils.preCheckCast(a, IHostContext.class, "com.byted.broadcast.lite")).isBoe() && bVar != null) {
                bVar.a(e.d.b);
            }
            SettingKey<Boolean> settingKey = LiveConfigSettingKeys.LIVE_ENABLE_CONTROL_CLIENT_MIX_STREAM;
            kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LI…CONTROL_CLIENT_MIX_STREAM");
            Object value = settingKey.getValue();
            kotlin.jvm.internal.l.b(value, "LiveConfigSettingKeys.LI…L_CLIENT_MIX_STREAM.value");
            if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                SettingKey<Boolean> settingKey2 = LiveConfigSettingKeys.LIVE_CONTROL_CLIENT_MIX_STREAM;
                kotlin.jvm.internal.l.b(settingKey2, "LiveConfigSettingKeys.LI…CONTROL_CLIENT_MIX_STREAM");
                Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), Boolean.class, "com.byted.broadcast.lite");
                if (bVar != null) {
                    bVar.d(false);
                }
                if (bVar != null) {
                    kotlin.jvm.internal.l.b(bool, "isClientMixStream");
                    bVar.a(bool.booleanValue() ? a.g.c : a.g.b);
                }
            }
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.e_.b i = LinkRtcManager.this.getI();
            if (i != null) {
                i.a((com.ss.avframework.livestreamv2.c_.b_.e_.a) ZeusTransformUtils.preCheckCast(bVar, com.ss.avframework.livestreamv2.c_.b_.e_.a.class, "com.byted.broadcast.lite"));
            }
        }

        @Override // com.bytedance.android.live.liveinteract.plantform.core.BaseRtcListener, com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
        public void onTalkStateUpdated(String[] ids, boolean[] talkStates, int[] talkVolumes) {
            int length = ids != null ? ids.length : 0;
            String str = com.bytedance.android.live.linkpk.c.h().o;
            String str2 = str != null ? str.toString() : null;
            for (int i = 0; i < length; i++) {
                if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(ids != null ? ids[i] : null, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite")) && talkStates != null && talkStates[i] && LinkRtcManager.this.b != null && ZeusTransformUtils.instanceOf(LinkRtcManager.this.b, com.bytedance.android.livesdk.chatroom.g_.d.class)) {
                    com.bytedance.android.livesdk.chatroom.g_.e eVar = LinkRtcManager.this.b;
                    if (eVar == null) {
                        throw new kotlin.u("null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.interact.LiveVideoClient");
                    }
                    ((com.bytedance.android.livesdk.chatroom.g_.d) ZeusTransformUtils.preCheckCast(eVar, com.bytedance.android.livesdk.chatroom.g_.d.class, "com.byted.broadcast.lite")).c();
                }
            }
        }

        @Override // com.bytedance.android.live.liveinteract.plantform.core.BaseRtcListener, com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
        public void onUserLeaved(String linkId, long reason) {
            com.bytedance.android.live.liveinteract.plantform.base.g s = g.CC.s();
            if (s == null || !s.f(4)) {
                return;
            }
            LiveWidget g = s.g(4);
            if (!ZeusTransformUtils.instanceOf(g, LinkCrossRoomWidget.class)) {
                g = null;
            }
            LinkCrossRoomWidget linkCrossRoomWidget = (LinkCrossRoomWidget) ZeusTransformUtils.preCheckCast(g, LinkCrossRoomWidget.class, "com.byted.broadcast.lite");
            if (linkCrossRoomWidget != null) {
                linkCrossRoomWidget.e(linkId);
            }
        }

        @Override // com.bytedance.android.live.liveinteract.plantform.core.BaseRtcListener, com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
        public void onPushStreamQuality(long videoBitrate, long audioBitrate) {
            com.bytedance.android.live.liveinteract.plantform.base.g s = g.CC.s();
            if (s == null || !s.f(4)) {
                return;
            }
            LiveWidget g = s.g(4);
            if (!ZeusTransformUtils.instanceOf(g, LinkCrossRoomWidget.class)) {
                g = null;
            }
            LinkCrossRoomWidget linkCrossRoomWidget = (LinkCrossRoomWidget) ZeusTransformUtils.preCheckCast(g, LinkCrossRoomWidget.class, "com.byted.broadcast.lite");
            if (linkCrossRoomWidget != null) {
                linkCrossRoomWidget.a(videoBitrate, audioBitrate);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean l() {
        StreamUrlExtra streamUrlExtraSafely = this.p.getStreamUrlExtraSafely();
        kotlin.jvm.internal.l.b(streamUrlExtraSafely, "mRoom.streamUrlExtraSafely");
        return streamUrlExtraSafely.getAnchorInteractProfile() > 0;
    }

    public final void a(com.bytedance.android.livesdk.chatroom.g_.e eVar, boolean z) {
        com.bytedance.android.livesdk.chatroom.g_.e eVar2 = (com.bytedance.android.livesdk.chatroom.g_.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.bytedance.android.livesdk.chatroom.g_.e.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(eVar2, "liveVideoClientFactory");
        this.c = z;
        this.q.bk = false;
        this.m = false;
        IInteractAnchorService a2 = IInteractAnchorService.a.a();
        if (a2 != null && a2.b()) {
            IInteractAnchorService a3 = IInteractAnchorService.a.a();
            if (a3 != null) {
                a3.a((com.bytedance.android.live.liveinteract.api.b) ZeusTransformUtils.preCheckCast(new f(this, eVar2), com.bytedance.android.live.liveinteract.api.b.class, "com.byted.broadcast.lite"));
            }
            IInteractAnchorService a4 = IInteractAnchorService.a.a();
            if (a4 != null) {
                a4.d();
                return;
            }
            return;
        }
        b(eVar2);
    }

    /* compiled from: LinkRtcManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/live/liveinteract/pk/LinkRtcManager$onInviteSuccess$1", "Lcom/bytedance/android/live/liveinteract/api/HandleInteractCallback;", "onFailed", "", "stateType", "", "onSuccess", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.pk.f$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f implements com.bytedance.android.live.liveinteract.api.b {
        final /* synthetic */ LinkRtcManager a;
        final /* synthetic */ com.bytedance.android.livesdk.chatroom.g_.e b;

        public void a(int i) {
        }

        f(LinkRtcManager linkRtcManager, com.bytedance.android.livesdk.chatroom.g_.e eVar) {
            com.bytedance.android.livesdk.chatroom.g_.e eVar2 = (com.bytedance.android.livesdk.chatroom.g_.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.bytedance.android.livesdk.chatroom.g_.e.class, "com.byted.broadcast.lite");
            this.a = linkRtcManager;
            this.b = eVar2;
        }

        public void a() {
            LinkRtcManager.a(this.a, this.b);
        }
    }

    public final void a(com.bytedance.android.livesdk.chatroom.g_.e eVar) {
        com.bytedance.android.livesdk.chatroom.g_.e eVar2 = (com.bytedance.android.livesdk.chatroom.g_.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.bytedance.android.livesdk.chatroom.g_.e.class, "com.byted.broadcast.lite");
        this.k = false;
        this.q.bj = false;
        IInteractAnchorService a2 = IInteractAnchorService.a.a();
        if (a2 != null && a2.b()) {
            IInteractAnchorService a3 = IInteractAnchorService.a.a();
            if (a3 != null) {
                a3.a((com.bytedance.android.live.liveinteract.api.b) ZeusTransformUtils.preCheckCast(new g(this, eVar2), com.bytedance.android.live.liveinteract.api.b.class, "com.byted.broadcast.lite"));
            }
            IInteractAnchorService a4 = IInteractAnchorService.a.a();
            if (a4 != null) {
                a4.d();
                return;
            }
            return;
        }
        b(eVar2);
    }

    /* compiled from: LinkRtcManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/live/liveinteract/pk/LinkRtcManager$onReceiveInvite$1", "Lcom/bytedance/android/live/liveinteract/api/HandleInteractCallback;", "onFailed", "", "stateType", "", "onSuccess", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.pk.f$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g implements com.bytedance.android.live.liveinteract.api.b {
        final /* synthetic */ LinkRtcManager a;
        final /* synthetic */ com.bytedance.android.livesdk.chatroom.g_.e b;

        public void a(int i) {
        }

        g(LinkRtcManager linkRtcManager, com.bytedance.android.livesdk.chatroom.g_.e eVar) {
            com.bytedance.android.livesdk.chatroom.g_.e eVar2 = (com.bytedance.android.livesdk.chatroom.g_.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.bytedance.android.livesdk.chatroom.g_.e.class, "com.byted.broadcast.lite");
            this.a = linkRtcManager;
            this.b = eVar2;
        }

        public void a() {
            LinkRtcManager.a(this.a, this.b);
        }
    }

    private final void b(com.bytedance.android.livesdk.chatroom.g_.e eVar) {
        com.bytedance.android.livesdk.chatroom.g_.e eVar2 = (com.bytedance.android.livesdk.chatroom.g_.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.bytedance.android.livesdk.chatroom.g_.e.class, "com.byted.broadcast.lite");
        AnchorRtcManager anchorRtcManager = new AnchorRtcManager(this.p, (com.bytedance.android.live.linkpk.a) ZeusTransformUtils.preCheckCast(this.q, com.bytedance.android.live.linkpk.a.class, "com.byted.broadcast.lite"), null, this.s);
        this.d = anchorRtcManager;
        if (anchorRtcManager != null) {
            anchorRtcManager.a(this.o);
        }
        this.b = eVar2;
        this.e = (SurfaceView) ZeusTransformUtils.preCheckCast((Object) null, SurfaceView.class, "com.byted.broadcast.lite");
        AnchorRtcManager anchorRtcManager2 = this.d;
        if (anchorRtcManager2 != null) {
            anchorRtcManager2.a(eVar2, (IRtcConfigInvocation) ZeusTransformUtils.preCheckCast(this.o, IRtcConfigInvocation.class, "com.byted.broadcast.lite"), false, false);
        }
    }

    private final void m() {
        com.bytedance.android.live.core.b_.a.c("LinkRtcManager", "observeInviterReceiveReplySEI");
        Disposable subscribe = com.bytedance.android.livesdk.ak.a.a().a(RtcExtraDataEvent.class).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new d(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(e.a, Consumer.class, "com.byted.broadcast.lite"));
        if (subscribe != null) {
            this.n.add(subscribe);
        }
    }

    public final void c() {
        com.bytedance.android.live.liveinteract.plantform.base.g s = g.CC.s();
        if (s != null) {
            s.c(4);
        }
        this.q.g();
        this.e = (SurfaceView) ZeusTransformUtils.preCheckCast((Object) null, SurfaceView.class, "com.byted.broadcast.lite");
        this.d = (AnchorRtcManager) ZeusTransformUtils.preCheckCast((Object) null, AnchorRtcManager.class, "com.byted.broadcast.lite");
        Disposable disposable = this.j;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    private final void n() {
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
        }
        kotlin.jvm.internal.l.b(LiveConfigSettingKeys.LIVE_INTERACT_MAX_TIMEOUT, "LiveConfigSettingKeys.LIVE_INTERACT_MAX_TIMEOUT");
        this.f = Observable.timer(((Number) ZeusTransformUtils.preCheckCast(r0.getValue(), Number.class, "com.byted.broadcast.lite")).intValue(), TimeUnit.SECONDS).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new h(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new i(), Consumer.class, "com.byted.broadcast.lite"));
    }

    private final void o() {
        Disposable disposable = this.g;
        if (disposable != null) {
            disposable.dispose();
        }
        this.g = Observable.timer(15L, TimeUnit.SECONDS).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new j(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new k(), Consumer.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str) {
        com.bytedance.android.live.liveinteract.plantform.base.g s;
        if ((c.c.f.compareTo((Enum) ZeusTransformUtils.preCheckCast((c.c) ZeusTransformUtils.preCheckCast(this.q.b("data_link_state", c.c.a), c.c.class, "com.byted.broadcast.lite"), Enum.class, "com.byted.broadcast.lite")) <= 0) || (s = g.CC.s()) == null) {
            return;
        }
        if (s.f(4)) {
            LiveWidget g2 = s.g(4);
            if (!ZeusTransformUtils.instanceOf(g2, LinkCrossRoomWidget.class)) {
                g2 = null;
            }
            LinkCrossRoomWidget linkCrossRoomWidget = (LinkCrossRoomWidget) ZeusTransformUtils.preCheckCast(g2, LinkCrossRoomWidget.class, "com.byted.broadcast.lite");
            if (linkCrossRoomWidget != null) {
                linkCrossRoomWidget.b(str);
                return;
            }
            return;
        }
        AnchorRtcManager anchorRtcManager = this.d;
        if (anchorRtcManager != null) {
            anchorRtcManager.d();
        }
        this.q.g();
    }

    public final void d() {
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.g;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        AnchorRtcManager anchorRtcManager = this.d;
        if (anchorRtcManager != null) {
            anchorRtcManager.d();
        }
        AnchorRtcManager anchorRtcManager2 = this.d;
        if (anchorRtcManager2 != null) {
            anchorRtcManager2.b(this.o);
        }
        this.n.dispose();
        Disposable disposable3 = this.j;
        if (disposable3 != null) {
            disposable3.dispose();
        }
        com.bytedance.android.live.linkpk.c.h().c("data_pk_state", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
    }

    public final void a(int i2) {
        this.q.bj = true;
        if (i2 == 1) {
            n();
            o();
        }
        if (this.q.bf) {
            boolean z = this.q.bf;
            if (i2 == 1) {
                AnchorRtcManager anchorRtcManager = this.d;
                if (anchorRtcManager != null) {
                    anchorRtcManager.b(true);
                    return;
                }
                return;
            }
            AnchorRtcManager anchorRtcManager2 = this.d;
            if (anchorRtcManager2 != null) {
                anchorRtcManager2.d();
            }
        }
    }

    public final void e() {
        SurfaceView surfaceView = this.e;
        if (surfaceView != null) {
            if (com.bytedance.android.live.linkpk.c.h().c != 0) {
                g.CC.s().b(4);
            }
            com.bytedance.android.livesdk.chatroom.event.u uVar = new com.bytedance.android.livesdk.chatroom.event.u(2);
            uVar.b = surfaceView;
            com.bytedance.ies.sdk.widgets.a aVar = this.r;
            if (aVar != null) {
                aVar.a("cmd_pk_state_change", uVar);
            }
            com.bytedance.android.live.liveinteract.plantform.base.g s = g.CC.s();
            if (s != null && s.f(4)) {
                LiveWidget g2 = s.g(4);
                if (!ZeusTransformUtils.instanceOf(g2, LinkCrossRoomWidget.class)) {
                    g2 = null;
                }
                LinkCrossRoomWidget linkCrossRoomWidget = (LinkCrossRoomWidget) ZeusTransformUtils.preCheckCast(g2, LinkCrossRoomWidget.class, "com.byted.broadcast.lite");
                if (linkCrossRoomWidget != null) {
                    linkCrossRoomWidget.d();
                }
            }
            this.q.a("data_link_state", c.c.f);
            AnchorRtcManager anchorRtcManager = this.d;
            if (anchorRtcManager != null) {
                anchorRtcManager.c();
            }
        }
    }

    public final void a(PkControlWidget.a aVar) {
        this.h = (PkControlWidget.a) ZeusTransformUtils.wrapperContextForParams(aVar, PkControlWidget.a.class, "com.byted.broadcast.lite");
        AnchorRtcManager anchorRtcManager = this.d;
        if (anchorRtcManager != null && anchorRtcManager.getI()) {
            AnchorRtcManager anchorRtcManager2 = this.d;
            if (anchorRtcManager2 != null) {
                anchorRtcManager2.d();
                return;
            }
            return;
        }
        PkControlWidget.a aVar2 = this.h;
        if (aVar2 != null) {
            aVar2.a();
        }
        this.h = (PkControlWidget.a) ZeusTransformUtils.preCheckCast((Object) null, PkControlWidget.a.class, "com.byted.broadcast.lite");
    }

    public final void a(Integer num) {
        this.q.bk = true;
        if (num != null && num.intValue() == 1) {
            this.m = true;
            n();
            o();
            if (this.q.bg) {
                p();
            }
        }
        if (this.q.bf) {
            boolean z = this.q.bf;
            if (num != null && num.intValue() == 1) {
                AnchorRtcManager anchorRtcManager = this.d;
                if (anchorRtcManager != null) {
                    anchorRtcManager.b(true);
                }
                com.bytedance.android.live.liveinteract.plantform.base.g s = g.CC.s();
                if (s == null) {
                    com.bytedance.android.live.core.b_.a.e("PK_Link_OPT", "service is null");
                }
                if (s != null) {
                    if (!s.f(4)) {
                        s.b(4);
                        com.bytedance.android.live.core.b_.a.e("PK_Link_OPT", "not in link_mode");
                    }
                    if (this.q.bg || !s.f(4)) {
                        return;
                    }
                    if (!ZeusTransformUtils.instanceOf(s.g(4), LinkCrossRoomWidget.class)) {
                        com.bytedance.android.live.core.b_.a.e("PK_Link_OPT", "not is LinkCrossRoomWidget");
                    }
                    LiveWidget g2 = s.g(4);
                    if (!ZeusTransformUtils.instanceOf(g2, LinkCrossRoomWidget.class)) {
                        g2 = null;
                    }
                    LinkCrossRoomWidget linkCrossRoomWidget = (LinkCrossRoomWidget) ZeusTransformUtils.preCheckCast(g2, LinkCrossRoomWidget.class, "com.byted.broadcast.lite");
                    if (linkCrossRoomWidget != null) {
                        linkCrossRoomWidget.k();
                        return;
                    }
                    return;
                }
                return;
            }
            AnchorRtcManager anchorRtcManager2 = this.d;
            if (anchorRtcManager2 != null) {
                anchorRtcManager2.d();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("ts", System.currentTimeMillis());
        jSONObject.put("channel_id", this.q.c);
        jSONObject.put("status", 1);
        Disposable disposable = this.j;
        if (disposable != null) {
            disposable.dispose();
        }
        kotlin.jvm.internal.l.b(LiveConfigSettingKeys.LIVE_PK_REPLY_RTC_SEI_TIMER_REPEAT_INTERVAL, "LiveConfigSettingKeys.LI…SEI_TIMER_REPEAT_INTERVAL");
        this.j = com.bytedance.android.livesdk.utils.c.b.a(0L, ((Number) ZeusTransformUtils.preCheckCast(r3.getValue(), Number.class, "com.byted.broadcast.lite")).intValue(), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(jSONObject), Consumer.class, "com.byted.broadcast.lite"));
    }

    public final void f() {
        AnchorRtcManager anchorRtcManager = this.d;
        if (anchorRtcManager != null) {
            anchorRtcManager.d();
        }
    }

    public final void g() {
        AnchorRtcManager anchorRtcManager = this.d;
        if (anchorRtcManager != null) {
            anchorRtcManager.d();
        }
    }

    public final void b(int i2) {
        if (i2 == 1 && this.q.bg && !this.k) {
            q();
        }
    }

    private final void q() {
        Disposable disposable = this.l;
        if (disposable != null) {
            disposable.dispose();
        }
        SettingKey<Long> settingKey = LiveConfigSettingKeys.LIVE_PK_REPLY_RTC_SEI_TIME_DURATION;
        kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LI…PLY_RTC_SEI_TIME_DURATION");
        Object value = settingKey.getValue();
        kotlin.jvm.internal.l.b(value, "LiveConfigSettingKeys.LI…C_SEI_TIME_DURATION.value");
        this.l = Observable.timer(((Number) ZeusTransformUtils.preCheckCast(value, Number.class, "com.byted.broadcast.lite")).longValue(), TimeUnit.SECONDS).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new l(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new m(), Consumer.class, "com.byted.broadcast.lite"));
    }

    public final void h() {
        AnchorRtcManager anchorRtcManager = this.d;
        if (anchorRtcManager != null) {
            anchorRtcManager.d();
        }
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        String a2 = dVar != null ? dVar.a() : null;
        if (a2 != null) {
            if ((kotlin.jvm.internal.l.a(a2, "data_pk_state") ? a2 : null) == null || ((c.f) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.linkpk.c.h().b("data_pk_state", c.f.b), c.f.class, "com.byted.broadcast.lite")) != c.f.b) {
                return;
            }
            Disposable disposable = this.g;
            if (disposable != null) {
                disposable.dispose();
            }
            Disposable disposable2 = this.j;
            if (disposable2 != null) {
                disposable2.dispose();
            }
        }
    }
}

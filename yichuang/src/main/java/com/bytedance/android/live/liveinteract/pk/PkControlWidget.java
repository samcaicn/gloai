package com.bytedance.android.live.liveinteract.pk;

import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.rxutils.autodispose.ac;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.liveinteract.api.BaseLinkControlWidget;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.base.IPKService;
import com.bytedance.android.live.liveinteract.plantform.base.g;
import com.bytedance.android.live.liveinteract.plantform.core.AnchorRtcManager;
import com.bytedance.android.live.liveinteract.plantform.core.BaseLinkOutListener;
import com.bytedance.android.live.liveinteract.plantform.core.IFilter;
import com.bytedance.android.live.liveinteract.plantform.core.ILinkOutListener;
import com.bytedance.android.live.liveinteract.plantform.core.LinkOutManager;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.model.interact.PkCancelDialogInfo;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.ch;
import com.bytedance.android.livesdkapi.depend.model.live.BattleRivalTag;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.linker.BattleLinkerInviteMessageExtra;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerInviteContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerReplyContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkmicInfo;
import com.bytedance.ies.sdk.widgets.LiveWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.SingleConverter;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* compiled from: PkControlWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000©\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001 \u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001YB\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u00108\u001a\u00020\u00182\u0006\u00109\u001a\u00020:H\u0016J\b\u0010;\u001a\u00020\u0018H\u0002J\b\u0010<\u001a\u00020=H\u0016J\b\u0010>\u001a\u00020#H\u0016J\n\u0010?\u001a\u0004\u0018\u00010@H\u0016J\n\u0010A\u001a\u0004\u0018\u00010BH\u0016J(\u0010C\u001a\u00020=2\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020G2\u0006\u0010I\u001a\u00020\tH\u0016J\b\u0010J\u001a\u00020=H\u0016J\b\u0010K\u001a\u00020=H\u0016J\b\u0010L\u001a\u00020=H\u0016J\u0018\u0010M\u001a\u00020=2\b\u0010N\u001a\u0004\u0018\u0001032\u0006\u0010O\u001a\u000201J\u0017\u0010P\u001a\u00020=2\b\u0010Q\u001a\u0004\u0018\u00010RH\u0016¢\u0006\u0002\u0010SJ\u0010\u0010T\u001a\u00020=2\u0006\u0010Q\u001a\u00020RH\u0016J\u0012\u0010U\u001a\u00020=2\b\u0010V\u001a\u0004\u0018\u00010WH\u0016J\b\u0010X\u001a\u00020=H\u0016R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0004\n\u0002\u0010!R\u001a\u0010\"\u001a\u00020#X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010*\u001a\u00020+X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u0010\u00100\u001a\u0004\u0018\u000101X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u00102\u001a\u000203X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107¨\u0006Z"}, d2 = {"Lcom/bytedance/android/live/liveinteract/pk/PkControlWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveWidget;", "Lcom/bytedance/android/live/liveinteract/pk/IPKControlView;", "Lcom/bytedance/android/live/liveinteract/plantform/base/IPKService;", "Lcom/bytedance/android/live/liveinteract/plantform/core/IFilter;", "mCallback", "Lcom/bytedance/android/live/liveinteract/api/BaseLinkControlWidget$Callback;", "(Lcom/bytedance/android/live/liveinteract/api/BaseLinkControlWidget$Callback;)V", "jsbInvitePkCallback", "Lcom/bytedance/android/live/liveinteract/api/JsbInvitePkCallback;", "mDataHolder", "Lcom/bytedance/android/live/linkpk/LinkCrossRoomDataHolder;", "kotlin.jvm.PlatformType", "getMDataHolder", "()Lcom/bytedance/android/live/linkpk/LinkCrossRoomDataHolder;", "setMDataHolder", "(Lcom/bytedance/android/live/linkpk/LinkCrossRoomDataHolder;)V", "mDiposable", "Lio/reactivex/disposables/Disposable;", "getMDiposable", "()Lio/reactivex/disposables/Disposable;", "setMDiposable", "(Lio/reactivex/disposables/Disposable;)V", "mIsAnchor", "", "getMIsAnchor", "()Z", "setMIsAnchor", "(Z)V", "mLinkDialog", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/LinkDialog;", "mLinkListener", "com/bytedance/android/live/liveinteract/pk/PkControlWidget$mLinkListener$1", "Lcom/bytedance/android/live/liveinteract/pk/PkControlWidget$mLinkListener$1;", "mLinkManager", "Lcom/bytedance/android/live/liveinteract/plantform/core/LinkOutManager;", "getMLinkManager", "()Lcom/bytedance/android/live/liveinteract/plantform/core/LinkOutManager;", "setMLinkManager", "(Lcom/bytedance/android/live/liveinteract/plantform/core/LinkOutManager;)V", "mLinkRtcManager", "Lcom/bytedance/android/live/liveinteract/pk/LinkRtcManager;", "mPresenter", "Lcom/bytedance/android/live/liveinteract/pk/PkControlPresenter;", "getMPresenter", "()Lcom/bytedance/android/live/liveinteract/pk/PkControlPresenter;", "setMPresenter", "(Lcom/bytedance/android/live/liveinteract/pk/PkControlPresenter;)V", "mReplyMessage", "Lcom/bytedance/android/livesdk/message/model/LinkerMessage;", "mRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getMRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "setMRoom", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "accept", "message", "Lcom/bytedance/android/livesdk/message/model/BaseLiveMessage;", "canInvitePK", "dismissAnchorInteractDialog", "", "getLinkOutManager", "getPkStreamMixer", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/mixer/PkStreamMixer;", "getRtcManager", "Lcom/bytedance/android/live/liveinteract/plantform/core/AnchorRtcManager;", "invitePkbyJsb", "toRoomId", "", "secToUid", "", "toUserId", "callback", "loadPkWidget", "onCreate", "onDestroy", "onReceiveInvitation", "room", "linkerMessage", "onReceiveReply", "replyStatus", "", "(Ljava/lang/Integer;)V", "replyPersonally", "turnOffEngine", "turnOffEngineCallback", "Lcom/bytedance/android/live/liveinteract/pk/PkControlWidget$TurnOffEngineCallback;", "unloadPkWidget", "TurnOffEngineCallback", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PkControlWidget extends LiveWidget implements IPKControlView, IPKService, IFilter {
    public LinkOutManager a;
    public Disposable b;
    public Room c;
    public PkControlPresenter d;
    private com.bytedance.android.live.liveinteract.api.i f;
    private boolean g;
    private com.bytedance.android.live.linkpk.c h;
    private com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a i;
    private LinkRtcManager j;
    private ch k;
    private final b l;

    /* compiled from: PkControlWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\b\u0010\b\u001a\u00020\u0003H&¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/liveinteract/pk/PkControlWidget$TurnOffEngineCallback;", "", "onTurnOffFailed", "", "toInt", "", "message", "", "onTurnOffSuccess", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        void a();

        void a(int i, String str);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.j
    public /* synthetic */ void a(Throwable th) {
        com.bytedance.android.live.core.b_.a.a(6, j_(), th.getStackTrace());
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.j
    public /* synthetic */ String j_() {
        String name;
        name = getClass().getName();
        return name;
    }

    public PkControlWidget(BaseLinkControlWidget.a aVar) {
        BaseLinkControlWidget.a aVar2 = (BaseLinkControlWidget.a) ZeusTransformUtils.wrapperContextForParams(aVar, BaseLinkControlWidget.a.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(aVar2, "mCallback");
        this.h = com.bytedance.android.live.linkpk.c.h();
        this.l = new b(this, aVar2);
    }

    public static final /* synthetic */ void a(PkControlWidget pkControlWidget, com.bytedance.android.live.liveinteract.api.i iVar) {
        pkControlWidget.f = (com.bytedance.android.live.liveinteract.api.i) ZeusTransformUtils.wrapperContextForParams(iVar, com.bytedance.android.live.liveinteract.api.i.class, "com.byted.broadcast.lite");
    }

    public final LinkOutManager c() {
        LinkOutManager linkOutManager = this.a;
        if (linkOutManager == null) {
            kotlin.jvm.internal.l.c("mLinkManager");
        }
        return linkOutManager;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getG() {
        return this.g;
    }

    public final Room e() {
        Room room = this.c;
        if (room == null) {
            kotlin.jvm.internal.l.c("mRoom");
        }
        return room;
    }

    public final PkControlPresenter f() {
        PkControlPresenter pkControlPresenter = this.d;
        if (pkControlPresenter == null) {
            kotlin.jvm.internal.l.c("mPresenter");
        }
        return pkControlPresenter;
    }

    /* renamed from: g, reason: from getter */
    public final com.bytedance.android.live.linkpk.c getH() {
        return this.h;
    }

    /* compiled from: PkControlWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000K\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J0\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001a\u0010\u000f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J(\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u001a\u0010\u001b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J \u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006 "}, d2 = {"com/bytedance/android/live/liveinteract/pk/PkControlWidget$mLinkListener$1", "Lcom/bytedance/android/live/liveinteract/plantform/core/BaseLinkOutListener;", "onCancelInviteFailed", "", "throwable", "", "startTime", "", "onCancelInviteSuccess", "channelId", "toRoomId", "secToUserId", "", "cancelType", "", "onInviteFailed", "onInviteSuccess", "targetRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "inviteResult", "Lcom/bytedance/android/livesdk/chatroom/interact/model/LinkInviteResult;", "inviteType", "onReceiveCancel", "linkerMessage", "Lcom/bytedance/android/livesdk/message/model/LinkerMessage;", "onReceiveInvite", "onReceiveReply", "onReplyFailed", "onReplySuccess", "replyResult", "Lcom/bytedance/android/livesdk/chatroom/model/interact/LinkReplyResult;", "replyStats", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b extends BaseLinkOutListener {
        final /* synthetic */ PkControlWidget a;
        final /* synthetic */ BaseLinkControlWidget.a b;

        @Override // com.bytedance.android.live.liveinteract.plantform.core.BaseLinkOutListener, com.bytedance.android.live.liveinteract.plantform.core.ILinkOutListener
        public void a(Throwable th, long j) {
        }

        /* compiled from: PkControlWidget.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "latestBanRecordResponse", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/live/liveinteract/api/chatroom/model/LatestBanRecord;", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class a<T> implements Consumer<com.bytedance.android.live.network.response.d<com.bytedance.android.live.liveinteract.api.b.model.LatestBanRecord>> {
            final /* synthetic */ WeakReference a;

            a(WeakReference weakReference) {
                this.a = weakReference;
            }

            public /* synthetic */ void accept(Object obj) {
                a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
            }

            public final void a(com.bytedance.android.live.network.response.d<com.bytedance.android.live.liveinteract.api.b.model.LatestBanRecord> dVar) {
                kotlin.jvm.internal.l.d(dVar, "latestBanRecordResponse");
                com.bytedance.android.live.liveinteract.chatroom.chatroom.b.a.a((Context) ZeusTransformUtils.preCheckCast(this.a.get(), Context.class, "com.byted.broadcast.lite"), dVar, ZeusTransformUtils.mapRes(R.string.ttlive_pk_interact_ban_title, "string", "ttlive_pk_interact_ban_title"), ZeusTransformUtils.mapRes(R.string.ttlive_pk_ban_time_left_content, "string", "ttlive_pk_ban_time_left_content"), "pk");
            }
        }

        /* compiled from: PkControlWidget.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "throwable", "", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.liveinteract.pk.PkControlWidget$b$b, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class C0002b<T> implements Consumer<Throwable> {
            public static final C0002b a = new C0002b();

            C0002b() {
            }

            public final void a(Throwable th) {
            }

            public /* synthetic */ void accept(Object obj) {
                a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
            }
        }

        b(PkControlWidget pkControlWidget, BaseLinkControlWidget.a aVar) {
            BaseLinkControlWidget.a aVar2 = (BaseLinkControlWidget.a) ZeusTransformUtils.wrapperContextForParams(aVar, BaseLinkControlWidget.a.class, "com.byted.broadcast.lite");
            this.a = pkControlWidget;
            this.b = aVar2;
        }

        @Override // com.bytedance.android.live.liveinteract.plantform.core.BaseLinkOutListener, com.bytedance.android.live.liveinteract.plantform.core.ILinkOutListener
        public void a(Room room, com.bytedance.android.livesdk.chatroom.g_.a_.o oVar, int i, long j) {
            String id;
            ch chVar;
            kotlin.jvm.internal.l.d(room, "targetRoom");
            kotlin.jvm.internal.l.d(oVar, "inviteResult");
            com.bytedance.ies.sdk.widgets.a aVar = this.a.dataCenter;
            if (aVar != null) {
                aVar.a("data_pk_match_state", 1);
            }
            this.a.getH().i = true;
            com.bytedance.android.live.liveinteract.api.i iVar = this.a.f;
            if (iVar != null) {
                this.a.getH().am = room;
                iVar.a();
                PkControlWidget.a(this.a, (com.bytedance.android.live.liveinteract.api.i) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.android.live.liveinteract.api.i.class, "com.byted.broadcast.lite"));
            }
            com.bytedance.android.live.linkpk.c h = this.a.getH();
            com.bytedance.android.livesdk.ao.c<Integer> cVar = com.bytedance.android.livesdk.ao.b.bj;
            kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.LIVE_INTERACT_PK_DURATION");
            Integer value = cVar.getValue();
            kotlin.jvm.internal.l.b(value, "LivePluginProperties.LIV…NTERACT_PK_DURATION.value");
            h.j = ((Number) ZeusTransformUtils.preCheckCast(value, Number.class, "com.byted.broadcast.lite")).intValue();
            com.bytedance.android.live.linkpk.c h2 = this.a.getH();
            com.bytedance.android.livesdk.ao.c<String> cVar2 = com.bytedance.android.livesdk.ao.b.bp;
            kotlin.jvm.internal.l.b(cVar2, "LivePluginProperties.LIVE_INTERACT_PK_THEME");
            h2.l = (String) ZeusTransformUtils.preCheckCast(cVar2.getValue(), String.class, "com.byted.broadcast.lite");
            com.bytedance.android.live.linkpk.c h3 = this.a.getH();
            if (room.getOwner() == null) {
                id = room.getOwnerUserId();
            } else {
                User owner = room.getOwner();
                kotlin.jvm.internal.l.b(owner, "targetRoom.owner");
                id = owner.getId();
            }
            h3.e = id;
            this.a.getH().g = i;
            this.a.getH().n = oVar.b;
            this.a.getH().c = oVar.a;
            this.a.getH().av = room.getOwner();
            PkCancelDialogInfo pkCancelDialogInfo = this.a.getH().ao;
            if (pkCancelDialogInfo != null) {
                pkCancelDialogInfo.a((List<? extends BattleRivalTag>) oVar.f);
                pkCancelDialogInfo.b((List<? extends BattleRivalTag>) oVar.g);
                pkCancelDialogInfo.a(oVar.h);
                User owner2 = room.getOwner();
                if (owner2 != null) {
                    pkCancelDialogInfo.a(owner2.getAvatarThumb());
                    pkCancelDialogInfo.b(owner2.getNickName());
                }
            }
            if (oVar.d) {
                this.a.getH().bf = true;
                this.a.getH().L = oVar.e;
                this.a.getH().o = oVar.i;
                LinkRtcManager linkRtcManager = this.a.j;
                if (linkRtcManager != null) {
                    com.bytedance.android.livesdk.chatroom.g_.e a2 = this.b.a();
                    kotlin.jvm.internal.l.b(a2, "mCallback.liveVideoClientFactory");
                    linkRtcManager.a(a2, oVar.j);
                }
            } else {
                this.a.getH().bf = false;
            }
            ch chVar2 = this.a.k;
            if (chVar2 != null && chVar2.b == oVar.a) {
                SettingKey<Boolean> settingKey = LiveConfigSettingKeys.LIVE_PK_REPLY_MESSAGE_CACHE;
                kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LIVE_PK_REPLY_MESSAGE_CACHE");
                Object value2 = settingKey.getValue();
                kotlin.jvm.internal.l.b(value2, "LiveConfigSettingKeys.LI…REPLY_MESSAGE_CACHE.value");
                if (((Boolean) ZeusTransformUtils.preCheckCast(value2, Boolean.class, "com.byted.broadcast.lite")).booleanValue() && (chVar = this.a.k) != null) {
                    c(chVar);
                    this.a.k = (ch) ZeusTransformUtils.preCheckCast((Object) null, ch.class, "com.byted.broadcast.lite");
                }
            }
            Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
            map.put("event_name", "INVITE_BATTLE_SUCCEED");
            map.put("vendor", Integer.valueOf(oVar.b));
            map.put("channel_id", Long.valueOf(oVar.a));
            com.bytedance.android.livesdk.log.j.b().a("ttlive_pk", map);
            com.bytedance.android.livesdk.ao.c<String> cVar3 = com.bytedance.android.livesdk.ao.b.bp;
            kotlin.jvm.internal.l.b(cVar3, "LivePluginProperties.LIVE_INTERACT_PK_THEME");
            String str = (String) ZeusTransformUtils.preCheckCast(cVar3.getValue(), String.class, "com.byted.broadcast.lite");
            String str2 = this.a.getH().e;
            if (str2 == null) {
                str2 = "";
            }
            com.bytedance.android.live.liveinteract.api.c_.d.a(str, str2);
        }

        @Override // com.bytedance.android.live.liveinteract.plantform.core.BaseLinkOutListener, com.bytedance.android.live.liveinteract.plantform.core.ILinkOutListener
        public void b(Throwable th, long j) {
            if (this.a.isViewValid()) {
                com.bytedance.android.live.liveinteract.api.i iVar = this.a.f;
                if (iVar != null) {
                    iVar.a(th);
                    PkControlWidget.a(this.a, (com.bytedance.android.live.liveinteract.api.i) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.android.live.liveinteract.api.i.class, "com.byted.broadcast.lite"));
                }
                SettingKey<Boolean> settingKey = LiveSettingKeys.LIVE_PK_CHECKPERMISSION_BACK;
                kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.LIVE_PK_CHECKPERMISSION_BACK");
                Object value = settingKey.getValue();
                kotlin.jvm.internal.l.b(value, "LiveSettingKeys.LIVE_PK_CHECKPERMISSION_BACK.value");
                if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                    if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c_.b.class) && ((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite")).b() == 31012) {
                        ((ac) ZeusTransformUtils.preCheckCast(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).getLatestBanRecord(14).as((SingleConverter) ZeusTransformUtils.preCheckCast(this.a.autoDisposeWithTransformer(), SingleConverter.class, "com.byted.broadcast.lite")), ac.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new a(new WeakReference((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(C0002b.a, Consumer.class, "com.byted.broadcast.lite"));
                        return;
                    }
                    com.bytedance.android.live.core.utils.o.a(this.a.context, th);
                }
                Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
                map.put("event_name", "INVITE_BATTLE_FAILED");
                Room room = this.a.getH().am;
                map.put("target_room_id", room != null ? Long.valueOf(room.getId()) : "");
                com.bytedance.android.livesdk.log.j.b().b("ttlive_pk", map);
                this.a.getH().g();
            }
        }

        @Override // com.bytedance.android.live.liveinteract.plantform.core.BaseLinkOutListener, com.bytedance.android.live.liveinteract.plantform.core.ILinkOutListener
        public void a(long j, long j2, String str, int i, long j3) {
            kotlin.jvm.internal.l.d(str, "secToUserId");
            if (j == com.bytedance.android.live.linkpk.c.h().c) {
                com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.b.a();
                com.bytedance.android.live.linkpk.c.h().g();
                com.bytedance.ies.sdk.widgets.a aVar = this.a.dataCenter;
                if (aVar != null) {
                    aVar.a("data_pk_match_state", 0);
                }
            }
            LinkRtcManager linkRtcManager = this.a.j;
            if (linkRtcManager != null) {
                linkRtcManager.f();
            }
        }

        @Override // com.bytedance.android.live.liveinteract.plantform.core.BaseLinkOutListener, com.bytedance.android.live.liveinteract.plantform.core.ILinkOutListener
        public void a(ch chVar) {
            Room room;
            Room room2;
            kotlin.jvm.internal.l.d(chVar, "linkerMessage");
            if (chVar.c != 1 || !this.a.getG() || chVar.a() == null || chVar.a().inviteRoom == null) {
                return;
            }
            BattleLinkerInviteMessageExtra a2 = chVar.a();
            if (a2 != null) {
                com.bytedance.android.live.liveinteract.api.c_.d.b(a2.theme, chVar.toString());
            }
            int a3 = this.a.f().a(chVar);
            if (a3 > 0) {
                this.a.f().a(chVar, a3);
                return;
            }
            com.bytedance.android.live.linkpk.c h = this.a.getH();
            kotlin.jvm.internal.l.b(h, "mDataHolder");
            h.d(String.valueOf(chVar.getMessageId()));
            this.a.getH().n = chVar.d.vendor;
            this.a.getH().c = chVar.b;
            this.a.getH().e = chVar.d.fromUserId;
            BattleLinkerInviteMessageExtra a4 = chVar.a();
            if (a4 != null) {
                this.a.getH().j = a4.duration;
                this.a.getH().N = a4.matchType;
                this.a.getH().l = a4.theme;
                this.a.getH().g = a4.inviteType;
                this.a.getH().Q = a4.subType;
            }
            this.a.getH().f = chVar.d.fromRoomId;
            BattleLinkerInviteMessageExtra a5 = chVar.a();
            if (a5 != null && (room2 = a5.inviteRoom) != null) {
                this.a.getH().aq = room2;
                this.a.getH().av = room2.getOwner();
            }
            this.a.dataCenter.a("data_interact_debug_info", new com.bytedance.android.live.liveinteract.api.b.a.b(true, ""));
            LinkerInviteContent linkerInviteContent = chVar.d;
            if (linkerInviteContent != null && linkerInviteContent.rtcJoinChannel) {
                this.a.getH().bf = true;
                this.a.getH().o = chVar.d.toLinkmicIdStr;
                this.a.getH().L = chVar.d.toRtcExtInfo;
                LinkRtcManager linkRtcManager = this.a.j;
                if (linkRtcManager != null) {
                    linkRtcManager.a(this.b.a());
                }
            } else {
                this.a.getH().bf = false;
            }
            if (this.a.getH().N == 1) {
                com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d_.a.a().b();
                String str = chVar.d.fromUserId;
                this.a.c().a(chVar.b, this.a.e().getId(), 1, str != null ? str : "");
                return;
            }
            if (this.a.getH().N == 3) {
                String str2 = chVar.d.fromUserId;
                this.a.c().a(chVar.b, this.a.e().getId(), 1, str2 != null ? str2 : "");
                Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
                map.put("is_oncemore", IHostAction.IBeautyValueChangeService.GENDER_MALE);
                map.put("connection_type", "match_bell");
                com.bytedance.android.live.linkpk.c h2 = this.a.getH();
                kotlin.jvm.internal.l.b(h2, "mDataHolder");
                String i = h2.i();
                kotlin.jvm.internal.l.b(i, "mDataHolder.requestId");
                map.put("request_id", i);
                map.put("selection", "accept");
                LinkerInviteContent linkerInviteContent2 = chVar.d;
                map.put("right_user_id", String.valueOf(linkerInviteContent2 != null ? linkerInviteContent2.fromUserId : null));
                com.bytedance.android.livesdk.log.h a6 = com.bytedance.android.livesdk.log.h.a();
                com.bytedance.android.live.linkpk.c h3 = com.bytedance.android.live.linkpk.c.h();
                kotlin.jvm.internal.l.b(h3, "LinkCrossRoomDataHolder.inst()");
                a6.a("connection_invited", map, new Object[]{new com.bytedance.android.livesdk.log.model.i().a(300), h3.l(), Room.class});
                return;
            }
            BattleLinkerInviteMessageExtra a7 = chVar.a();
            if (a7 == null || (room = a7.inviteRoom) == null) {
                return;
            }
            this.a.a(room, chVar);
            this.a.getH().i = false;
        }

        @Override // com.bytedance.android.live.liveinteract.plantform.core.BaseLinkOutListener, com.bytedance.android.live.liveinteract.plantform.core.ILinkOutListener
        public void a(com.bytedance.android.livesdk.chatroom.model.interact.g gVar, int i, long j) {
            kotlin.jvm.internal.l.d(gVar, "replyResult");
            Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
            map.put("event_name", "REPLY_SUCCEED");
            map.put("content", 6);
            map.put("accesskey", gVar.a);
            map.put("link_mic_id", Integer.valueOf(gVar.b));
            map.put("channel_id", Long.valueOf(this.a.getH().c));
            map.put("rtc_ext_info", gVar.f);
            com.bytedance.android.livesdk.log.j.b().a("ttlive_pk", map);
            com.bytedance.android.live.liveinteract.api.c_.d.a(this.a.getH().l, String.valueOf(1), gVar.toString());
            boolean z = this.a.getH().bf;
            this.a.getH().bg = gVar.j;
            LinkRtcManager linkRtcManager = this.a.j;
            if (linkRtcManager != null) {
                linkRtcManager.b(i);
            }
            if (i == 1) {
                this.a.f().a();
            } else if (i != 4) {
                this.a.getH().g();
            }
        }

        @Override // com.bytedance.android.live.liveinteract.plantform.core.BaseLinkOutListener, com.bytedance.android.live.liveinteract.plantform.core.ILinkOutListener
        public void c(Throwable th, long j) {
            if (th != null) {
                this.a.a(th);
            }
            LinkRtcManager linkRtcManager = this.a.j;
            if (linkRtcManager != null) {
                linkRtcManager.g();
            }
        }

        @Override // com.bytedance.android.live.liveinteract.plantform.core.BaseLinkOutListener, com.bytedance.android.live.liveinteract.plantform.core.ILinkOutListener
        public void c(ch chVar) {
            LinkmicInfo linkmicInfo;
            String str;
            LinkmicInfo linkmicInfo2;
            LinkmicInfo linkmicInfo3;
            LinkmicInfo linkmicInfo4;
            LinkmicInfo linkmicInfo5;
            kotlin.jvm.internal.l.d(chVar, "linkerMessage");
            if (this.a.getG() && this.a.getH().e != null) {
                CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(this.a.getH().e, CharSequence.class, "com.byted.broadcast.lite");
                if (charSequence == null || charSequence.length() == 0) {
                    return;
                }
                if (this.a.getH().c == 0) {
                    String str2 = this.a.getH().e;
                    LinkerReplyContent linkerReplyContent = chVar.e;
                    if (kotlin.jvm.internal.l.a(str2, linkerReplyContent != null ? linkerReplyContent.toUserId : null)) {
                        this.a.k = chVar;
                        return;
                    }
                }
                if (this.a.getH().c != chVar.b) {
                    return;
                }
                boolean z = this.a.getH().bf;
                LinkerReplyContent linkerReplyContent2 = chVar.e;
                if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast((linkerReplyContent2 == null || (linkmicInfo5 = linkerReplyContent2.fromLinkmicInfo) == null) ? null : linkmicInfo5.mInteractIdStr, CharSequence.class, "com.byted.broadcast.lite"))) {
                    com.bytedance.android.live.linkpk.c h = this.a.getH();
                    LinkerReplyContent linkerReplyContent3 = chVar.e;
                    h.o = (linkerReplyContent3 == null || (linkmicInfo4 = linkerReplyContent3.fromLinkmicInfo) == null) ? null : String.valueOf(linkmicInfo4.mInteractId);
                } else {
                    com.bytedance.android.live.linkpk.c h2 = this.a.getH();
                    LinkerReplyContent linkerReplyContent4 = chVar.e;
                    h2.o = (linkerReplyContent4 == null || (linkmicInfo = linkerReplyContent4.fromLinkmicInfo) == null) ? null : linkmicInfo.mInteractIdStr;
                }
                this.a.getH().i = true;
                com.bytedance.android.live.linkpk.c h3 = this.a.getH();
                LinkerReplyContent linkerReplyContent5 = chVar.e;
                h3.bg = linkerReplyContent5 != null ? linkerReplyContent5.bizJoinChannel : false;
                if (chVar.e.replyStatus == 1 && (str = com.bytedance.android.live.linkpk.c.h().e) != null) {
                    CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
                    if (!(charSequence2 == null || charSequence2.length() == 0)) {
                        LinkerReplyContent linkerReplyContent6 = chVar.e;
                        if (linkerReplyContent6 != null && (linkmicInfo3 = linkerReplyContent6.fromLinkmicInfo) != null) {
                            this.a.getH().K = linkmicInfo3.mConfluenceType;
                        }
                        com.bytedance.android.live.linkpk.c h4 = this.a.getH();
                        LinkerReplyContent linkerReplyContent7 = chVar.e;
                        h4.L = (linkerReplyContent7 == null || (linkmicInfo2 = linkerReplyContent7.fromLinkmicInfo) == null) ? null : linkmicInfo2.mRtcInfo;
                    }
                }
                PkControlWidget pkControlWidget = this.a;
                LinkerReplyContent linkerReplyContent8 = chVar.e;
                pkControlWidget.a(linkerReplyContent8 != null ? Integer.valueOf(linkerReplyContent8.replyStatus) : null);
                com.bytedance.android.live.liveinteract.api.c_.d.c(this.a.getH().l, chVar.toString());
            }
        }

        @Override // com.bytedance.android.live.liveinteract.plantform.core.BaseLinkOutListener, com.bytedance.android.live.liveinteract.plantform.core.ILinkOutListener
        public void d(ch chVar) {
            LiveDialogFragment n;
            kotlin.jvm.internal.l.d(chVar, "linkerMessage");
            if (chVar.c != 1) {
                return;
            }
            if (this.a.getG()) {
                if (this.a.getH().c == 0) {
                    this.a.getH().c = chVar.b;
                    com.bytedance.android.live.liveinteract.plantform.base.g s = g.CC.s();
                    if (s != null) {
                        s.m();
                    }
                    this.a.getH().c = 0L;
                } else {
                    com.bytedance.android.live.liveinteract.plantform.base.g s2 = g.CC.s();
                    if (s2 != null) {
                        s2.m();
                    }
                }
                this.a.dataCenter.a("data_pk_match_state", 0);
            }
            if (!this.a.getG() || this.a.getH().c == 0) {
                return;
            }
            com.bytedance.android.live.liveinteract.plantform.base.g s3 = g.CC.s();
            if (s3 != null && (n = s3.n()) != null && n.isShowing()) {
                n.dismiss();
            }
            this.a.b();
            if (com.bytedance.android.live.linkpk.c.h().N == 1) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_refuse_random_clean, "string", "ttlive_interact_refuse_random_clean"), 1);
                com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d_.a.a().a(this.a.e().getId());
            } else {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_clean, "string", "ttlive_live_interact_clean"), 1);
            }
            this.a.getH().g();
            LinkRtcManager linkRtcManager = this.a.j;
            if (linkRtcManager != null) {
                linkRtcManager.h();
            }
        }
    }

    public void onCreate() {
        super.onCreate();
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        kotlin.jvm.internal.l.b(aVar, "dataCenter");
        com.bytedance.android.live.linkpk.c cVar = this.h;
        kotlin.jvm.internal.l.b(cVar, "mDataHolder");
        LinkOutManager linkOutManager = new LinkOutManager(aVar, (com.bytedance.android.live.linkpk.a) ZeusTransformUtils.preCheckCast(cVar, com.bytedance.android.live.linkpk.a.class, "com.byted.broadcast.lite"), (IFilter) ZeusTransformUtils.preCheckCast(this, IFilter.class, "com.byted.broadcast.lite"), 1, 4);
        this.a = linkOutManager;
        if (linkOutManager == null) {
            kotlin.jvm.internal.l.c("mLinkManager");
        }
        linkOutManager.a();
        LinkOutManager linkOutManager2 = this.a;
        if (linkOutManager2 == null) {
            kotlin.jvm.internal.l.c("mLinkManager");
        }
        linkOutManager2.a((ILinkOutListener) ZeusTransformUtils.preCheckCast(this.l, ILinkOutListener.class, "com.byted.broadcast.lite"));
        Object b2 = this.dataCenter.b("data_is_anchor", false);
        kotlin.jvm.internal.l.b(b2, "dataCenter.get(WidgetCon…nt.DATA_IS_ANCHOR, false)");
        this.g = ((Boolean) ZeusTransformUtils.preCheckCast(b2, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        Object b3 = this.dataCenter.b("data_room", new Room());
        kotlin.jvm.internal.l.b(b3, "dataCenter.get(WidgetConstant.DATA_ROOM, Room())");
        Room room = (Room) ZeusTransformUtils.preCheckCast(b3, Room.class, "com.byted.broadcast.lite");
        this.c = room;
        if (room == null) {
            kotlin.jvm.internal.l.c("mRoom");
        }
        PkControlPresenter pkControlPresenter = new PkControlPresenter(room);
        this.d = pkControlPresenter;
        if (pkControlPresenter == null) {
            kotlin.jvm.internal.l.c("mPresenter");
        }
        pkControlPresenter.a2((IPKControlView) ZeusTransformUtils.preCheckCast(this, IPKControlView.class, "com.byted.broadcast.lite"));
        Room room2 = this.c;
        if (room2 == null) {
            kotlin.jvm.internal.l.c("mRoom");
        }
        com.bytedance.android.live.linkpk.c cVar2 = this.h;
        kotlin.jvm.internal.l.b(cVar2, "mDataHolder");
        this.j = new LinkRtcManager(room2, cVar2, this.dataCenter, true);
        kotlin.n a2 = com.bytedance.live.datacontext.DataContexts.a((Function0) ZeusTransformUtils.preCheckCast(c.a, Function0.class, "com.byted.broadcast.lite"));
        ((PKServiceContext) ZeusTransformUtils.preCheckCast(a2.a(), PKServiceContext.class, "com.byted.broadcast.lite")).a().b(this);
        com.bytedance.live.datacontext.h.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(a2.a(), com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), "IPKService");
        this.b = (Disposable) ZeusTransformUtils.preCheckCast(a2.b(), Disposable.class, "com.byted.broadcast.lite");
    }

    /* compiled from: PkControlWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/liveinteract/pk/PKServiceContext;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final /* synthetic */ class c extends kotlin.jvm.internal.j implements Function0<PKServiceContext> {
        public static final c a = new c();

        c() {
            super(0);
        }

        public final String getName() {
            return "<init>";
        }

        public final kotlin.c.d getOwner() {
            return kotlin.jvm.internal.x.b(PKServiceContext.class);
        }

        public final String getSignature() {
            return "<init>()V";
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PKServiceContext invoke() {
            return new PKServiceContext();
        }
    }

    public void onDestroy() {
        super.onDestroy();
        PkControlPresenter pkControlPresenter = this.d;
        if (pkControlPresenter == null) {
            kotlin.jvm.internal.l.c("mPresenter");
        }
        pkControlPresenter.detachView();
        Disposable disposable = this.b;
        if (disposable == null) {
            kotlin.jvm.internal.l.c("mDiposable");
        }
        disposable.dispose();
        LinkOutManager linkOutManager = this.a;
        if (linkOutManager == null) {
            kotlin.jvm.internal.l.c("mLinkManager");
        }
        linkOutManager.b((ILinkOutListener) ZeusTransformUtils.preCheckCast(this.l, ILinkOutListener.class, "com.byted.broadcast.lite"));
        LinkOutManager linkOutManager2 = this.a;
        if (linkOutManager2 == null) {
            kotlin.jvm.internal.l.c("mLinkManager");
        }
        linkOutManager2.b();
        LinkRtcManager linkRtcManager = this.j;
        if (linkRtcManager != null) {
            linkRtcManager.d();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.pk.IPKControlView
    public void a() {
        com.bytedance.android.live.liveinteract.plantform.base.g s = g.CC.s();
        if (s != null) {
            s.b(4);
        }
    }

    public final void a(Room room, ch chVar) {
        kotlin.jvm.internal.l.d(chVar, "linkerMessage");
        if (room == null || chVar.b == 0) {
            return;
        }
        b();
        String str = com.bytedance.android.live.linkpk.c.h().l;
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d_.a.a().b();
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a a2 = com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a.a(this.dataCenter, (LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite")).a(room, chVar);
        this.i = a2;
        if (a2 != null) {
            Context context = this.context;
            if (context == null) {
                throw new kotlin.u("null cannot be cast to non-null type android.support.v4.app.FragmentActivity");
            }
            a2.show(((FragmentActivity) ZeusTransformUtils.preCheckCast(context, FragmentActivity.class, "com.byted.broadcast.lite")).getSupportFragmentManager(), "LinkDialog");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(java.lang.Integer r7) {
        /*
            r6 = this;
            boolean r0 = r6.isViewValid()
            if (r0 != 0) goto L7
            return
        L7:
            r6.b()
            com.bytedance.android.live.liveinteract.plantform.a.g r0 = com.bytedance.android.live.liveinteract.plantform.base.g.CC.s()
            java.lang.String r1 = "ILinkInternalService.getInstance()"
            kotlin.jvm.internal.l.b(r0, r1)
            com.bytedance.android.livesdk.LiveDialogFragment r0 = r0.n()
            if (r0 == 0) goto L22
            boolean r1 = r0.isShowing()
            if (r1 == 0) goto L22
            r0.dismiss()
        L22:
            r0 = 4
            r1 = 1
            if (r7 != 0) goto L27
            goto L6e
        L27:
            int r2 = r7.intValue()
            if (r2 != r1) goto L6e
            com.bytedance.android.live.linkpk.c r2 = com.bytedance.android.live.linkpk.c.h()
            java.lang.String r2 = r2.e
            if (r2 == 0) goto L6e
            java.lang.Class<java.lang.CharSequence> r3 = java.lang.CharSequence.class
            java.lang.String r4 = "com.byted.broadcast.lite"
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r3, r4)
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            if (r2 == 0) goto L4a
            int r2 = r2.length()
            if (r2 != 0) goto L48
            goto L4a
        L48:
            r2 = 0
            goto L4b
        L4a:
            r2 = 1
        L4b:
            if (r2 != 0) goto L6e
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a r1 = r6.i
            if (r1 == 0) goto L5a
            boolean r2 = r1.isVisible()
            if (r2 == 0) goto L5a
            r1.dismiss()
        L5a:
            com.bytedance.android.live.linkpk.c r1 = com.bytedance.android.live.linkpk.c.h()
            long r1 = r1.c
            r3 = 0
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto Lca
            com.bytedance.android.live.liveinteract.plantform.a.g r1 = com.bytedance.android.live.liveinteract.plantform.base.g.CC.s()
            r1.b(r0)
            goto Lca
        L6e:
            r2 = 2
            if (r7 != 0) goto L72
            goto L85
        L72:
            int r3 = r7.intValue()
            if (r3 != r2) goto L85
            com.bytedance.android.live.linkpk.c r2 = com.bytedance.android.live.linkpk.c.h()
            java.lang.String r2 = r2.e
            java.lang.String r2 = r2.toString()
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.b.a(r2)
        L85:
            com.bytedance.android.live.liveinteract.pk.i r2 = r6.d
            if (r2 != 0) goto L8e
            java.lang.String r3 = "mPresenter"
            kotlin.jvm.internal.l.c(r3)
        L8e:
            int r2 = r2.a(r7)
            com.bytedance.android.live.core.utils.au.a(r2, r1)
            com.bytedance.android.live.linkpk.c r2 = com.bytedance.android.live.linkpk.c.h()
            int r2 = r2.N
            if (r2 != r1) goto Lb2
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d_.a r0 = com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d_.a.a()
            com.bytedance.android.livesdkapi.depend.model.live.Room r1 = r6.c
            if (r1 != 0) goto Laa
            java.lang.String r2 = "mRoom"
            kotlin.jvm.internal.l.c(r2)
        Laa:
            long r1 = r1.getId()
            r0.a(r1)
            goto Lbd
        Lb2:
            com.bytedance.ies.sdk.widgets.a r1 = r6.dataCenter
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r2 = "data_pk_match_state"
            r1.a(r2, r0)
        Lbd:
            com.bytedance.android.live.linkpk.c r0 = r6.h
            boolean r0 = r0.bf
            if (r0 != 0) goto Lca
            com.bytedance.android.live.linkpk.c r0 = com.bytedance.android.live.linkpk.c.h()
            r0.g()
        Lca:
            com.bytedance.android.live.liveinteract.pk.f r0 = r6.j
            if (r0 == 0) goto Ld1
            r0.a(r7)
        Ld1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.pk.PkControlWidget.a(java.lang.Integer):void");
    }

    @Override // com.bytedance.android.live.liveinteract.pk.IPKControlView
    public void b() {
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a aVar = this.i;
        if (aVar == null || !aVar.isVisible()) {
            return;
        }
        aVar.dismiss();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.IPKService
    public LinkOutManager h() {
        LinkOutManager linkOutManager = this.a;
        if (linkOutManager == null) {
            kotlin.jvm.internal.l.c("mLinkManager");
        }
        return linkOutManager;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IFilter
    public boolean a(com.bytedance.android.livesdk.message.model.i iVar) {
        kotlin.jvm.internal.l.d(iVar, "message");
        return ZeusTransformUtils.instanceOf(iVar, ch.class) && ((ch) ZeusTransformUtils.preCheckCast(iVar, ch.class, "com.byted.broadcast.lite")).c == 1;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.IPKService
    public void a(a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        LinkRtcManager linkRtcManager = this.j;
        if (linkRtcManager != null) {
            linkRtcManager.a(aVar2);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.IPKService
    public void a(int i) {
        LinkRtcManager linkRtcManager = this.j;
        if (linkRtcManager != null) {
            linkRtcManager.a(i);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.IPKService
    public AnchorRtcManager i() {
        LinkRtcManager linkRtcManager = this.j;
        if (linkRtcManager != null) {
            return linkRtcManager.getD();
        }
        return null;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.IPKService
    public com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.e_.b j() {
        LinkRtcManager linkRtcManager = this.j;
        if (linkRtcManager != null) {
            return linkRtcManager.getI();
        }
        return null;
    }
}

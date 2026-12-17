package com.bytedance.android.live.liveinteract.multianchor;

import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.rxutils.autodispose.ac;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.b.model.LatestBanRecord;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.LinkBannedUtil;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.PkFeedbackDialog;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.m;
import com.bytedance.android.live.liveinteract.multianchor.manager.AnchorLinkUserCenter;
import com.bytedance.android.live.liveinteract.multianchor.presenter.IMultiAnchorControlView;
import com.bytedance.android.live.liveinteract.multianchor.presenter.MultiAnchorControlPresenter;
import com.bytedance.android.live.liveinteract.plantform.a.b;
import com.bytedance.android.live.liveinteract.plantform.a.g;
import com.bytedance.android.live.liveinteract.plantform.a.i;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.core.IFilter;
import com.bytedance.android.live.liveinteract.plantform.core.ILinkOutListener;
import com.bytedance.android.live.liveinteract.plantform.core.LinkOutManager;
import com.bytedance.android.livesdk.chatroom.g.a.o;
import com.bytedance.android.livesdk.chatroom.viewmodule.j;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.ch;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.linker.BattleLinkerInviteMessageExtra;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerReplyContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkmicInfo;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.sdk.widgets.LiveWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.SingleConverter;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.x;
import kotlin.n;

/* compiled from: MultiAnchorControlWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010?\u001a\u00020\n2\u0006\u0010@\u001a\u00020AH\u0016J\u0006\u0010B\u001a\u00020CJ\b\u0010D\u001a\u00020CH\u0002J\"\u0010E\u001a\u00020C2\b\u0010F\u001a\u0004\u0018\u00010G2\u0006\u0010H\u001a\u00020\n2\u0006\u0010I\u001a\u00020JH\u0016J\b\u0010K\u001a\u00020(H\u0016J\b\u0010L\u001a\u00020.H\u0016J\b\u0010M\u001a\u00020CH\u0016J\u0012\u0010N\u001a\u00020C2\b\u0010O\u001a\u0004\u0018\u00010PH\u0016J\u0010\u0010Q\u001a\u00020C2\u0006\u0010R\u001a\u00020:H\u0016J\u001a\u0010S\u001a\u00020C2\b\u0010O\u001a\u0004\u0018\u00010P2\u0006\u0010T\u001a\u00020UH\u0016J0\u0010V\u001a\u00020C2\u0006\u0010W\u001a\u00020U2\u0006\u0010X\u001a\u00020U2\u0006\u0010Y\u001a\u00020J2\u0006\u0010Z\u001a\u00020[2\u0006\u0010T\u001a\u00020UH\u0016J\b\u0010\\u001a\u00020CH\u0016J\b\u0010]\u001a\u00020CH\u0016J\b\u0010^\u001a\u00020CH\u0016J\u001a\u0010_\u001a\u00020C2\b\u0010O\u001a\u0004\u0018\u00010P2\u0006\u0010T\u001a\u00020UH\u0016J(\u0010`\u001a\u00020C2\u0006\u0010R\u001a\u00020:2\u0006\u0010a\u001a\u00020b2\u0006\u0010c\u001a\u00020[2\u0006\u0010T\u001a\u00020UH\u0016J\b\u0010d\u001a\u00020CH\u0016J\u0012\u0010e\u001a\u00020C2\b\u0010O\u001a\u0004\u0018\u00010PH\u0016J\u0010\u0010f\u001a\u00020C2\u0006\u0010g\u001a\u00020hH\u0016J\u0010\u0010i\u001a\u00020C2\u0006\u0010j\u001a\u00020kH\u0016J\u0010\u0010l\u001a\u00020C2\u0006\u0010j\u001a\u00020kH\u0016J\u0010\u0010m\u001a\u00020C2\u0006\u0010j\u001a\u00020kH\u0016J\u0010\u0010n\u001a\u00020C2\u0006\u0010j\u001a\u00020kH\u0016J\u001a\u0010o\u001a\u00020C2\b\u0010O\u001a\u0004\u0018\u00010P2\u0006\u0010T\u001a\u00020UH\u0016J \u0010p\u001a\u00020C2\u0006\u0010q\u001a\u00020r2\u0006\u0010s\u001a\u00020[2\u0006\u0010T\u001a\u00020UH\u0016J\u0010\u0010t\u001a\u00020C2\u0006\u0010u\u001a\u00020vH\u0016J\b\u0010w\u001a\u00020CH\u0016J\b\u0010x\u001a\u00020CH\u0016J\u0010\u0010y\u001a\u00020C2\u0006\u0010u\u001a\u00020vH\u0016R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0014\u001a\n \u0016*\u0004\u0018\u00010\u00150\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u001cX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010!\u001a\u0004\u0018\u00010\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001a\u0010'\u001a\u00020(X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001a\u0010-\u001a\u00020.X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001a\u00103\u001a\u000204X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001a\u00109\u001a\u00020:X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>¨\u0006z"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/MultiAnchorControlWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveWidget;", "Lcom/bytedance/android/live/liveinteract/plantform/core/ILinkOutListener;", "Lcom/bytedance/android/live/liveinteract/plantform/base/IMultiAnchorService;", "Lcom/bytedance/android/live/liveinteract/multianchor/presenter/IMultiAnchorControlView;", "Lcom/bytedance/android/live/liveinteract/plantform/core/IFilter;", "()V", "dialog", "Lcom/bytedance/android/livesdk/widget/CommonBottomDialog;", "isAnchor", "", "()Z", "setAnchor", "(Z)V", "mCallBack", "Lcom/bytedance/android/live/liveinteract/plantform/base/IAnchorUserInfoCenter$AnchorCallback;", "getMCallBack", "()Lcom/bytedance/android/live/liveinteract/plantform/base/IAnchorUserInfoCenter$AnchorCallback;", "setMCallBack", "(Lcom/bytedance/android/live/liveinteract/plantform/base/IAnchorUserInfoCenter$AnchorCallback;)V", "mDataHolder", "Lcom/bytedance/android/live/linkpk/LinkCrossRoomDataHolder;", "kotlin.jvm.PlatformType", "getMDataHolder", "()Lcom/bytedance/android/live/linkpk/LinkCrossRoomDataHolder;", "setMDataHolder", "(Lcom/bytedance/android/live/linkpk/LinkCrossRoomDataHolder;)V", "mDiposable", "Lio/reactivex/disposables/Disposable;", "getMDiposable", "()Lio/reactivex/disposables/Disposable;", "setMDiposable", "(Lio/reactivex/disposables/Disposable;)V", "mLinkDialog", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/LinkDialog;", "getMLinkDialog", "()Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/LinkDialog;", "setMLinkDialog", "(Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/LinkDialog;)V", "mLinkManager", "Lcom/bytedance/android/live/liveinteract/plantform/core/LinkOutManager;", "getMLinkManager", "()Lcom/bytedance/android/live/liveinteract/plantform/core/LinkOutManager;", "setMLinkManager", "(Lcom/bytedance/android/live/liveinteract/plantform/core/LinkOutManager;)V", "mLinkUserCenter", "Lcom/bytedance/android/live/liveinteract/multianchor/manager/AnchorLinkUserCenter;", "getMLinkUserCenter", "()Lcom/bytedance/android/live/liveinteract/multianchor/manager/AnchorLinkUserCenter;", "setMLinkUserCenter", "(Lcom/bytedance/android/live/liveinteract/multianchor/manager/AnchorLinkUserCenter;)V", "mPresenter", "Lcom/bytedance/android/live/liveinteract/multianchor/presenter/MultiAnchorControlPresenter;", "getMPresenter", "()Lcom/bytedance/android/live/liveinteract/multianchor/presenter/MultiAnchorControlPresenter;", "setMPresenter", "(Lcom/bytedance/android/live/liveinteract/multianchor/presenter/MultiAnchorControlPresenter;)V", "mRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getMRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "setMRoom", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "accept", "message", "Lcom/bytedance/android/livesdk/message/model/BaseLiveMessage;", "clickInteract", "", "dismissLinkDialog", "finishMultiAnchor", "runnable", "Ljava/lang/Runnable;", "dismissDialog", "reqSrc", "", "getLinkOutManager", "getLinkUserCenter", "loadMultiAnchorWidget", "onApplyFailed", "throwable", "", "onApplySuccess", "targetRoom", "onCancelInviteFailed", "startTime", "", "onCancelInviteSuccess", "channelId", "toRoomId", "secToUserId", "cancelType", "", "onCreate", "onDestroy", "onFinish", "onInviteFailed", "onInviteSuccess", "inviteResult", "Lcom/bytedance/android/livesdk/chatroom/interact/model/LinkInviteResult;", "inviteType", "onKickOut", "onPermitFailed", "onPermitSuccess", "permitData", "Lcom/bytedance/android/live/liveinteract/plantform/model/AnchorPermitData;", "onReceiveApply", "linkerMessage", "Lcom/bytedance/android/livesdk/message/model/LinkerMessage;", "onReceiveCancel", "onReceiveInvite", "onReceiveReply", "onReplyFailed", "onReplySuccess", "replyResult", "Lcom/bytedance/android/livesdk/chatroom/model/interact/LinkReplyResult;", "replyStats", "registLinkUserCallback", "callback", "Lcom/bytedance/android/live/liveinteract/plantform/base/IAnchorUserInfoCenter$Callback;", "switchToPK", "unloadMultiAnchorWidget", "unregistLinkUserCallback", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class MultiAnchorControlWidget extends LiveWidget implements IMultiAnchorControlView, i, k, m {

    /* renamed from: a, reason: collision with root package name */
    public t f5505a;

    /* renamed from: b, reason: collision with root package name */
    public Disposable f5506b;

    /* renamed from: c, reason: collision with root package name */
    public Room f5507c;
    public AnchorLinkUserCenter d;
    public MultiAnchorControlPresenter e;
    private boolean g;
    private com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a i;
    private com.bytedance.android.livesdk.widget.CommonBottomDialog j;
    private com.bytedance.android.live.linkpk.c h = com.bytedance.android.live.linkpk.c.h();
    private b.a k = (b.a) ZeusTransformUtils.preCheckCast(new a(), b.a.class, "com.byted.broadcast.lite");

    public void a(Room room) {
        l.d(room, "targetRoom");
    }

    public /* synthetic */ void a(Throwable th) {
        j.-CC.$default$a(this, th);
    }

    public void a(Throwable th, long j) {
    }

    public void d() {
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.presenter.IMultiAnchorControlView
    public void h() {
    }

    public /* synthetic */ String j_() {
        return j.-CC.$default$j_(this);
    }

    /* compiled from: MultiAnchorControlWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "latestBanRecordResponse", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/live/liveinteract/api/chatroom/model/LatestBanRecord;", "accept"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c<T> implements Consumer<com.bytedance.android.live.network.response.d<LatestBanRecord>> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ WeakReference f5510a;

        c(WeakReference weakReference) {
            this.f5510a = weakReference;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<LatestBanRecord> dVar) {
            l.d(dVar, "latestBanRecordResponse");
            LinkBannedUtil.f4580a.a((Context) ZeusTransformUtils.preCheckCast(this.f5510a.get(), Context.class, "com.byted.broadcast.lite"), dVar, ZeusTransformUtils.mapRes(R.string.ttlive_pk_interact_ban_title, "string", "ttlive_pk_interact_ban_title"), ZeusTransformUtils.mapRes(R.string.ttlive_interact_ban_time_left_content, "string", "ttlive_interact_ban_time_left_content"), PkFeedbackDialog.f4617b);
        }
    }

    /* compiled from: MultiAnchorControlWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "throwable", "", "accept"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class d<T> implements Consumer<Throwable> {

        /* renamed from: a, reason: collision with root package name */
        public static final d f5511a = new d();

        d() {
        }

        public final void a(Throwable th) {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    public final Room a() {
        Room room = this.f5507c;
        if (room == null) {
            l.c("mRoom");
        }
        return room;
    }

    /* compiled from: MultiAnchorControlWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000=\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0016J\u0018\u0010\u0007\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005H\u0016J\u001a\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u001e\u0010\u000e\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0018\u0010\u0011\u001a\u00020\u00032\u0010\u0010\u0004\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0012\u0018\u00010\u0005¨\u0006\u0013"}, d2 = {"com/bytedance/android/live/liveinteract/multianchor/MultiAnchorControlWidget$mCallBack$1", "Lcom/bytedance/android/live/liveinteract/plantform/base/IAnchorUserInfoCenter$AnchorCallback;", "onInviteeListChanged", "", "list", "", "Lcom/bytedance/android/live/base/model/user/User;", "onOnlineListChanged", "Lcom/bytedance/android/live/liveinteract/multianchor/model/AnchorLinkUser;", "onUserLeaved", "userId", "", "interactId", "", "onWaitingListChanged", "totalCount", "", "updateState", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a extends b.a {
        a() {
        }

        public void a(List<com.bytedance.android.live.liveinteract.multianchor.g.e> list) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            super.a(list2);
            if (list2 != null) {
                MultiAnchorControlWidget.this.dataCenter.a("DATA_ANCHOR_LINK_USERS", list2);
            }
        }

        public void a(List<com.bytedance.android.live.liveinteract.multianchor.g.e> list, int i) {
            User user;
            List<? extends Object> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            l.d(list2, "list");
            if (list2.size() == 1) {
                com.bytedance.android.live.liveinteract.multianchor.g.e eVar = (com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(list2.get(0), com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite");
                String id = (eVar == null || (user = eVar.f5656a) == null) ? null : user.getId();
                Room a2 = MultiAnchorControlWidget.this.a();
                if (l.a(id, a2 != null ? a2.getOwnerUserId() : null)) {
                    a_((List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite"));
                    return;
                }
            }
            a_(list2);
        }

        public void b(List<User> list) {
            List<? extends Object> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            super.b(list2);
            a_(list2);
        }

        public final void a_(List<? extends Object> list) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            com.bytedance.android.live.liveinteract.plantform.a.g s = g.-CC.s();
            if (s != null) {
                if (s.f(64)) {
                    s.h(2);
                } else if (!Lists.isEmpty(list2)) {
                    s.h(1);
                } else {
                    s.h(0);
                }
            }
        }
    }

    public void onCreate() {
        super.onCreate();
        Object b2 = this.dataCenter.b("data_is_anchor", false);
        l.b(b2, "dataCenter.get<Boolean>(…nt.DATA_IS_ANCHOR, false)");
        this.g = ((Boolean) ZeusTransformUtils.preCheckCast(b2, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        Object b3 = this.dataCenter.b("data_room", new Room());
        l.b(b3, "dataCenter.get<Room>(Wid…nstant.DATA_ROOM, Room())");
        this.f5507c = (Room) ZeusTransformUtils.preCheckCast(b3, Room.class, "com.byted.broadcast.lite");
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        l.b(aVar, "dataCenter");
        com.bytedance.android.live.linkpk.c cVar = this.h;
        l.b(cVar, "mDataHolder");
        t tVar = new t(aVar, (com.bytedance.android.live.linkpk.a) ZeusTransformUtils.preCheckCast(cVar, com.bytedance.android.live.linkpk.a.class, "com.byted.broadcast.lite"), (k) ZeusTransformUtils.preCheckCast(this, k.class, "com.byted.broadcast.lite"), 7, 64);
        this.f5505a = tVar;
        if (tVar == null) {
            l.c("mLinkManager");
        }
        tVar.a();
        t tVar2 = this.f5505a;
        if (tVar2 == null) {
            l.c("mLinkManager");
        }
        tVar2.a((m) ZeusTransformUtils.preCheckCast(this, m.class, "com.byted.broadcast.lite"));
        com.bytedance.ies.sdk.widgets.a aVar2 = this.dataCenter;
        l.b(aVar2, "dataCenter");
        AnchorLinkUserCenter anchorLinkUserCenter = new AnchorLinkUserCenter(aVar2);
        this.d = anchorLinkUserCenter;
        if (anchorLinkUserCenter == null) {
            l.c("mLinkUserCenter");
        }
        anchorLinkUserCenter.d();
        AnchorLinkUserCenter anchorLinkUserCenter2 = this.d;
        if (anchorLinkUserCenter2 == null) {
            l.c("mLinkUserCenter");
        }
        anchorLinkUserCenter2.a((b.b) ZeusTransformUtils.preCheckCast(this.k, b.b.class, "com.byted.broadcast.lite"));
        Room room = this.f5507c;
        if (room == null) {
            l.c("mRoom");
        }
        MultiAnchorControlPresenter multiAnchorControlPresenter = new MultiAnchorControlPresenter(room);
        this.e = multiAnchorControlPresenter;
        if (multiAnchorControlPresenter == null) {
            l.c("mPresenter");
        }
        multiAnchorControlPresenter.a((IMultiAnchorControlView) ZeusTransformUtils.preCheckCast(this, IMultiAnchorControlView.class, "com.byted.broadcast.lite"));
        n a2 = com.bytedance.live.datacontext.DataContexts.a((Function0) ZeusTransformUtils.preCheckCast(b.f5509a, Function0.class, "com.byted.broadcast.lite"));
        ((MultiAnchorServiceContext) ZeusTransformUtils.preCheckCast(a2.a(), MultiAnchorServiceContext.class, "com.byted.broadcast.lite")).a().b(this);
        com.bytedance.live.datacontext.h.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(a2.a(), com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), "IMultiAnchorService");
        this.f5506b = (Disposable) ZeusTransformUtils.preCheckCast(a2.b(), Disposable.class, "com.byted.broadcast.lite");
    }

    /* compiled from: MultiAnchorControlWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/liveinteract/multianchor/MultiAnchorServiceContext;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final /* synthetic */ class b extends kotlin.jvm.internal.j implements Function0<MultiAnchorServiceContext> {

        /* renamed from: a, reason: collision with root package name */
        public static final b f5509a = new b();

        b() {
            super(0);
        }

        public final String getName() {
            return "<init>";
        }

        public final kotlin.c.d getOwner() {
            return x.b(MultiAnchorServiceContext.class);
        }

        public final String getSignature() {
            return "<init>()V";
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final MultiAnchorServiceContext invoke() {
            return new MultiAnchorServiceContext();
        }
    }

    public final void b() {
        com.bytedance.android.livesdk.widget.CommonBottomDialog cVar;
        com.bytedance.android.livesdk.widget.CommonBottomDialog cVar2 = this.j;
        if (cVar2 != null && cVar2.isShowing() && (cVar = this.j) != null) {
            cVar.dismiss();
        }
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        l.b(context, "getContext()");
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        l.b(aVar, "dataCenter");
        com.bytedance.android.livesdk.widget.CommonBottomDialog cVar3 = (com.bytedance.android.livesdk.widget.CommonBottomDialog) ZeusTransformUtils.preCheckCast(new com.bytedance.android.live.liveinteract.multianchor.pk.e(context, aVar), com.bytedance.android.livesdk.widget.CommonBottomDialog.class, "com.byted.broadcast.lite");
        this.j = cVar3;
        if (cVar3 != null) {
            cVar3.show();
        }
    }

    public void onDestroy() {
        super.onDestroy();
        MultiAnchorControlPresenter multiAnchorControlPresenter = this.e;
        if (multiAnchorControlPresenter == null) {
            l.c("mPresenter");
        }
        multiAnchorControlPresenter.detachView();
        t tVar = this.f5505a;
        if (tVar == null) {
            l.c("mLinkManager");
        }
        tVar.b();
        AnchorLinkUserCenter anchorLinkUserCenter = this.d;
        if (anchorLinkUserCenter == null) {
            l.c("mLinkUserCenter");
        }
        if (anchorLinkUserCenter != null) {
            anchorLinkUserCenter.e();
        }
        Disposable disposable = this.f5506b;
        if (disposable == null) {
            l.c("mDiposable");
        }
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public void c() {
        com.bytedance.android.live.liveinteract.plantform.a.g s = g.-CC.s();
        LiveWidget g = s != null ? s.g(64) : null;
        MultiAnchorLinkWidget multiAnchorLinkWidget = (MultiAnchorLinkWidget) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(g, MultiAnchorLinkWidget.class) ? g : null, MultiAnchorLinkWidget.class, "com.byted.broadcast.lite");
        if (multiAnchorLinkWidget != null) {
            multiAnchorLinkWidget.h();
        }
    }

    public void a(Room room, o oVar, int i, long j) {
        User owner;
        l.d(room, "targetRoom");
        l.d(oVar, "inviteResult");
        if (this.h.f4368c > 0) {
            if (oVar.c == 2 && com.bytedance.android.live.linkpk.c.h().O != 1 && (owner = room.getOwner()) != null) {
                au.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_invite_old_version, "string", "ttlive_anchor_invite_old_version"), owner.getNickName()));
            }
            com.bytedance.android.live.linkpk.c cVar = this.h;
            User owner2 = room.getOwner();
            l.b(owner2, "targetRoom.owner");
            cVar.aZ = owner2.getId();
            com.bytedance.android.live.linkpk.c cVar2 = this.h;
            cVar2.aY = cVar2.f4368c;
        }
    }

    public void b(Throwable th, long j) {
        com.bytedance.android.live.base.c.b bVar = (com.bytedance.android.live.base.c.b) ZeusTransformUtils.preCheckCast(!ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c.b.class) ? null : th, com.bytedance.android.live.base.c.b.class, "com.byted.broadcast.lite");
        if (bVar != null) {
            SettingKey settingKey = LiveSettingKeys.LIVE_PK_CHECKPERMISSION_BACK;
            l.b(settingKey, "LiveSettingKeys.LIVE_PK_CHECKPERMISSION_BACK");
            Object value = settingKey.getValue();
            l.b(value, "LiveSettingKeys.LIVE_PK_CHECKPERMISSION_BACK.value");
            if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue() && ((com.bytedance.android.live.base.c.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c.b.class, "com.byted.broadcast.lite")).b() == 31012) {
                ((ac) ZeusTransformUtils.preCheckCast(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).getLatestBanRecord(14).as((SingleConverter) ZeusTransformUtils.preCheckCast(autoDisposeWithTransformer(), SingleConverter.class, "com.byted.broadcast.lite")), ac.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new c(new WeakReference((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(d.f5511a, Consumer.class, "com.byted.broadcast.lite"));
            } else {
                au.a(bVar.c());
            }
        }
    }

    public void c_(Throwable th) {
        if (!ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c.b.class)) {
            th = null;
        }
        com.bytedance.android.live.base.c.b bVar = (com.bytedance.android.live.base.c.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c.b.class, "com.byted.broadcast.lite");
        if (bVar != null) {
            au.a(bVar.c());
        }
    }

    public void a(ch chVar) {
        t e;
        FragmentManager supportFragmentManager;
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a aVar;
        t e2;
        t e3;
        t e4;
        l.d(chVar, "linkerMessage");
        if (this.g) {
            if ((chVar.c != 7 && chVar.c != 2) || chVar.d == null || chVar.a() == null || chVar.a().inviteRoom == null) {
                return;
            }
            IService a2 = com.bytedance.android.live.m.e.a(IBroadcastService.class);
            l.b(a2, "ServiceManager.getServic…dcastService::class.java)");
            if (((IBroadcastService) ZeusTransformUtils.preCheckCast(a2, IBroadcastService.class, "com.byted.broadcast.lite")).isPlayingGame()) {
                t e5 = e();
                if (e5 != null) {
                    long j = chVar.b;
                    Room room = this.f5507c;
                    if (room == null) {
                        l.c("mRoom");
                    }
                    e5.a(j, room.getId(), 2, chVar.d.secFromUserId);
                    return;
                }
                return;
            }
            com.bytedance.android.live.liveinteract.plantform.a.g s = g.-CC.s();
            if (s != null && s.f(32)) {
                IService a3 = com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class);
                l.b(a3, "ServiceManager.getServic…IRoomService::class.java)");
                Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a3, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
                if (currentRoom == null || (e4 = e()) == null) {
                    return;
                }
                long j2 = chVar.b;
                l.b(currentRoom, "it");
                e4.a(j2, currentRoom.getId(), 4, chVar.d.secFromUserId);
                return;
            }
            IService a4 = com.bytedance.android.live.m.e.a(IInteractService.class);
            l.b(a4, "ServiceManager.getServic…eractService::class.java)");
            com.bytedance.android.live.liveinteract.api.e interactAudienceService = ((IInteractService) ZeusTransformUtils.preCheckCast(a4, IInteractService.class, "com.byted.broadcast.lite")).getInteractAudienceService();
            l.b(interactAudienceService, "ServiceManager.getServic…).interactAudienceService");
            if (interactAudienceService.a()) {
                IService a5 = com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class);
                l.b(a5, "ServiceManager.getServic…IRoomService::class.java)");
                Room currentRoom2 = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a5, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
                if (currentRoom2 == null || (e3 = e()) == null) {
                    return;
                }
                long j3 = chVar.b;
                l.b(currentRoom2, "it");
                e3.a(j3, currentRoom2.getId(), 4, chVar.d.secFromUserId);
                return;
            }
            if ((this.h.aM || this.h.aN) && (!l.a(this.h.aQ.userId, chVar.d.fromUserId))) {
                IService a6 = com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class);
                l.b(a6, "ServiceManager.getServic…IRoomService::class.java)");
                Room currentRoom3 = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a6, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
                if (currentRoom3 == null || (e = e()) == null) {
                    return;
                }
                long j4 = chVar.b;
                l.b(currentRoom3, "it");
                e.a(j4, currentRoom3.getId(), 4, chVar.d.secFromUserId);
                return;
            }
            if (this.h.f4368c != 0 && this.h.f4368c != chVar.b) {
                IService a7 = com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class);
                l.b(a7, "ServiceManager.getServic…IRoomService::class.java)");
                Room currentRoom4 = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a7, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
                if (currentRoom4 == null || (e2 = e()) == null) {
                    return;
                }
                long j5 = chVar.b;
                l.b(currentRoom4, "it");
                e2.a(j5, currentRoom4.getId(), 4, chVar.d.secFromUserId);
                return;
            }
            this.h.n = chVar.d.vendor;
            com.bytedance.android.live.linkpk.c cVar = this.h;
            l.b(cVar, "mDataHolder");
            cVar.d(String.valueOf(chVar.getMessageId()));
            this.h.f4368c = chVar.b;
            IService a8 = com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class);
            l.b(a8, "ServiceManager.getServic…IRoomService::class.java)");
            Room currentRoom5 = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a8, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
            if (currentRoom5 != null) {
                com.bytedance.android.live.linkpk.c cVar2 = this.h;
                l.b(currentRoom5, "it");
                User owner = currentRoom5.getOwner();
                l.b(owner, "it.owner");
                cVar2.aD = owner.getId();
            }
            int i = chVar.a().inviteType;
            if (i == 1) {
                this.h.aE = "mutual_follow";
            } else if (i == 2) {
                this.h.aE = "recommend";
            } else if (i == 9) {
                this.h.aE = "campaign";
            }
            this.h.O = chVar.a().matchType;
            this.h.P = chVar.a().subType;
            if (this.h.O == 1) {
                this.h.aZ = chVar.d.fromUserId;
                this.h.aY = chVar.b;
                com.bytedance.android.live.liveinteract.multianchor.manager.a.a().b();
                com.bytedance.android.live.linkpk.c.h().aW = System.currentTimeMillis();
                t e6 = e();
                if (e6 != null) {
                    long j6 = chVar.b;
                    Room room2 = this.f5507c;
                    if (room2 == null) {
                        l.c("mRoom");
                    }
                    e6.a(j6, room2.getId(), 1, chVar.d.secFromUserId);
                    return;
                }
                return;
            }
            com.bytedance.android.live.liveinteract.plantform.a.g s2 = g.-CC.s();
            l.b(s2, "ILinkInternalService.getInstance()");
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a l = s2.l();
            this.i = l;
            if (l != null && l.isShowing()) {
                l.dismiss();
            }
            com.bytedance.android.live.liveinteract.multianchor.manager.a.a().b();
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a e7 = com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a.a(this.dataCenter, (LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite")).e();
            this.i = e7;
            com.bytedance.android.live.liveinteract.multianchor.d.c a9 = com.bytedance.android.live.liveinteract.multianchor.d.c.a((m.b) ZeusTransformUtils.preCheckCast(e7, m.b.class, "com.byted.broadcast.lite"), this.dataCenter, chVar);
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a aVar2 = this.i;
            if (aVar2 != null) {
                aVar2.b((b.AbstractC0119b) ZeusTransformUtils.preCheckCast(a9, b.AbstractC0119b.class, "com.byted.broadcast.lite"));
            }
            FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.b(this.context), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
            if (fragmentActivity == null || (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) == null || (aVar = this.i) == null) {
                return;
            }
            aVar.show(supportFragmentManager, "LinkDialog");
        }
    }

    public void b(ch chVar) {
        FragmentManager supportFragmentManager;
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a aVar;
        t e;
        l.d(chVar, "linkerMessage");
        if (this.g) {
            if ((chVar.c == 7 || chVar.c == 2) && chVar.d != null) {
                if (this.h.f4368c != 0 && this.h.f4368c != chVar.b) {
                    i a2 = i.f.a();
                    AnchorLinkUserCenter f = a2 != null ? a2.f() : null;
                    if (f == null) {
                        l.a();
                    }
                    Iterator<com.bytedance.android.live.liveinteract.multianchor.g.e> it = f.n().iterator();
                    while (it.hasNext()) {
                        com.bytedance.android.live.liveinteract.multianchor.g.e eVar = (com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite");
                        User a3 = eVar.a();
                        l.b(a3, "anchorLinkUser.user");
                        if (l.a(a3.getId(), chVar.d.fromUserId)) {
                            User a4 = eVar.a();
                            l.b(a4, "anchorLinkUser.user");
                            l.b(a4.getSecUid(), "anchorLinkUser.user.secUid");
                        }
                    }
                    IService a5 = com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class);
                    l.b(a5, "ServiceManager.getServic…IRoomService::class.java)");
                    Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a5, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
                    if (currentRoom != null && (e = e()) != null) {
                        long j = chVar.b;
                        l.b(currentRoom, "it");
                        long id = currentRoom.getId();
                        String str = chVar.d.fromUserId;
                        l.b(str, "linkerMessage.mInvite.fromUserId");
                        e.a(j, 2, id, str);
                    }
                }
                this.h.n = chVar.d.vendor;
                this.h.f4368c = chVar.b;
                IService a6 = com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class);
                l.b(a6, "ServiceManager.getServic…IRoomService::class.java)");
                Room currentRoom2 = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a6, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
                if (currentRoom2 != null) {
                    com.bytedance.android.live.linkpk.c cVar = this.h;
                    l.b(currentRoom2, "it");
                    User owner = currentRoom2.getOwner();
                    l.b(owner, "it.owner");
                    cVar.aD = owner.getId();
                }
                BattleLinkerInviteMessageExtra a7 = chVar.a();
                if (a7 != null) {
                    int i = a7.inviteType;
                    if (i == 1) {
                        this.h.aE = "mutual_follow";
                    } else if (i == 2) {
                        this.h.aE = "recommend";
                    } else if (i == 9) {
                        this.h.aE = "campaign";
                    }
                }
                com.bytedance.android.live.liveinteract.plantform.a.g s = g.-CC.s();
                l.b(s, "ILinkInternalService.getInstance()");
                com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a l = s.l();
                this.i = l;
                if (l != null && l.isShowing()) {
                    l.dismiss();
                }
                com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a e2 = com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a.a(this.dataCenter, (LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite")).e();
                this.i = e2;
                com.bytedance.android.live.liveinteract.multianchor.d.c a8 = com.bytedance.android.live.liveinteract.multianchor.d.c.a((m.b) ZeusTransformUtils.preCheckCast(e2, m.b.class, "com.byted.broadcast.lite"), this.dataCenter, chVar);
                com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a aVar2 = this.i;
                if (aVar2 != null) {
                    aVar2.b((b.AbstractC0119b) ZeusTransformUtils.preCheckCast(a8, b.AbstractC0119b.class, "com.byted.broadcast.lite"));
                }
                FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.b(this.context), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
                if (fragmentActivity == null || (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) == null || (aVar = this.i) == null) {
                    return;
                }
                aVar.show(supportFragmentManager, "LinkDialog");
            }
        }
    }

    public void c(ch chVar) {
        LinkmicInfo linkmicInfo;
        LinkmicInfo linkmicInfo2;
        LinkmicInfo linkmicInfo3;
        LinkmicInfo linkmicInfo4;
        LinkmicInfo linkmicInfo5;
        l.d(chVar, "linkerMessage");
        if (this.g) {
            if ((chVar.c == 7 || chVar.c == 2) && this.h.f4368c == chVar.b && chVar.e != null) {
                if (this.f5507c == null) {
                    l.c("mRoom");
                }
                if (!l.a(r2.getOwnerUserId(), chVar.e.fromUserId)) {
                    return;
                }
                if (chVar.e.replyStatus == 1) {
                    Room room = this.f5507c;
                    if (room == null) {
                        l.c("mRoom");
                    }
                    if (l.a(room.getOwnerUserId(), chVar.e.fromUserId)) {
                        LinkerReplyContent linkerReplyContent = chVar.e;
                        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast((linkerReplyContent == null || (linkmicInfo5 = linkerReplyContent.fromLinkmicInfo) == null) ? null : linkmicInfo5.mInteractIdStr, CharSequence.class, "com.byted.broadcast.lite"))) {
                            com.bytedance.android.live.linkpk.c cVar = this.h;
                            LinkerReplyContent linkerReplyContent2 = chVar.e;
                            cVar.o = (linkerReplyContent2 == null || (linkmicInfo4 = linkerReplyContent2.fromLinkmicInfo) == null) ? null : String.valueOf(linkmicInfo4.mInteractId);
                        } else {
                            com.bytedance.android.live.linkpk.c cVar2 = this.h;
                            LinkerReplyContent linkerReplyContent3 = chVar.e;
                            cVar2.o = (linkerReplyContent3 == null || (linkmicInfo = linkerReplyContent3.fromLinkmicInfo) == null) ? null : linkmicInfo.mInteractIdStr;
                        }
                        LinkerReplyContent linkerReplyContent4 = chVar.e;
                        if (linkerReplyContent4 != null && (linkmicInfo3 = linkerReplyContent4.fromLinkmicInfo) != null) {
                            this.h.K = linkmicInfo3.mConfluenceType;
                        }
                        com.bytedance.android.live.linkpk.c cVar3 = this.h;
                        LinkerReplyContent linkerReplyContent5 = chVar.e;
                        cVar3.L = (linkerReplyContent5 == null || (linkmicInfo2 = linkerReplyContent5.fromLinkmicInfo) == null) ? null : linkmicInfo2.mRtcInfo;
                    }
                }
                User user = (User) ZeusTransformUtils.preCheckCast((Object) null, User.class, "com.byted.broadcast.lite");
                User user2 = (User) ZeusTransformUtils.preCheckCast((Object) null, User.class, "com.byted.broadcast.lite");
                User user3 = (User) ZeusTransformUtils.preCheckCast((Object) null, User.class, "com.byted.broadcast.lite");
                User user4 = (User) ZeusTransformUtils.preCheckCast((Object) null, User.class, "com.byted.broadcast.lite");
                AnchorLinkUserCenter anchorLinkUserCenter = this.d;
                if (anchorLinkUserCenter == null) {
                    l.c("mLinkUserCenter");
                }
                Iterator<User> it = anchorLinkUserCenter.j().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    User user5 = (User) ZeusTransformUtils.preCheckCast(it.next(), User.class, "com.byted.broadcast.lite");
                    if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(user5.getId(), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(chVar.e.toUserId, CharSequence.class, "com.byted.broadcast.lite"))) {
                        user = user5;
                        break;
                    }
                }
                AnchorLinkUserCenter anchorLinkUserCenter2 = this.d;
                if (anchorLinkUserCenter2 == null) {
                    l.c("mLinkUserCenter");
                }
                Iterator<User> it2 = anchorLinkUserCenter2.m().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    User user6 = (User) ZeusTransformUtils.preCheckCast(it2.next(), User.class, "com.byted.broadcast.lite");
                    if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(user6.getId(), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(chVar.e.toUserId, CharSequence.class, "com.byted.broadcast.lite"))) {
                        user2 = user6;
                        break;
                    }
                }
                AnchorLinkUserCenter anchorLinkUserCenter3 = this.d;
                if (anchorLinkUserCenter3 == null) {
                    l.c("mLinkUserCenter");
                }
                Iterator<com.bytedance.android.live.liveinteract.multianchor.g.e> it3 = anchorLinkUserCenter3.n().iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    com.bytedance.android.live.liveinteract.multianchor.g.e eVar = (com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(it3.next(), com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite");
                    User a2 = eVar.a();
                    l.b(a2, "anchorLinkUser.user");
                    if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(a2.getId(), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(chVar.e.toUserId, CharSequence.class, "com.byted.broadcast.lite"))) {
                        user4 = eVar.a();
                        break;
                    }
                }
                AnchorLinkUserCenter anchorLinkUserCenter4 = this.d;
                if (anchorLinkUserCenter4 == null) {
                    l.c("mLinkUserCenter");
                }
                Iterator<com.bytedance.android.live.liveinteract.multianchor.g.e> it4 = anchorLinkUserCenter4.n().iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        break;
                    }
                    com.bytedance.android.live.liveinteract.multianchor.g.e eVar2 = (com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(it4.next(), com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite");
                    User a3 = eVar2.a();
                    l.b(a3, "anchorLinkUser.user");
                    if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(a3.getId(), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(chVar.e.fromUserId, CharSequence.class, "com.byted.broadcast.lite"))) {
                        user3 = eVar2.a();
                        break;
                    }
                }
                if (chVar.e.replyStatus == 1) {
                    if (chVar.a == 8) {
                        if (user2 != null) {
                            au.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_link_apply_agreed, "string", "ttlive_anchor_link_apply_agreed"), user2.getNickName()));
                        }
                        if (!TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(user2 != null ? user2.getId() : null, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(user4 != null ? user4.getId() : null, CharSequence.class, "com.byted.broadcast.lite")) && user4 != null) {
                            int mapRes = ZeusTransformUtils.mapRes(R.string.ttlive_anchor_link_others_apply_agreed, "string", "ttlive_anchor_link_others_apply_agreed");
                            Object[] objArr = new Object[2];
                            objArr[0] = user4.getNickName();
                            objArr[1] = user3 != null ? user3.getNickName() : null;
                            au.a(an.a(mapRes, objArr));
                        }
                    }
                    if (chVar.a == 5) {
                        if (user != null) {
                            au.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_link_invite_agreed, "string", "ttlive_anchor_link_invite_agreed"), user.getNickName()));
                        }
                        if (!TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(user != null ? user.getId() : null, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(user4 != null ? user4.getId() : null, CharSequence.class, "com.byted.broadcast.lite")) && user4 != null) {
                            int mapRes2 = ZeusTransformUtils.mapRes(R.string.ttlive_anchor_link_others_invite_agreed, "string", "ttlive_anchor_link_others_invite_agreed");
                            Object[] objArr2 = new Object[2];
                            objArr2[0] = user4.getNickName();
                            objArr2[1] = user3 != null ? user3.getNickName() : null;
                            au.a(an.a(mapRes2, objArr2));
                        }
                    }
                    com.bytedance.android.live.liveinteract.plantform.a.g s = g.-CC.s();
                    if (s != null) {
                        s.b(64);
                    }
                } else if (chVar.a == 5) {
                    if (user != null) {
                        au.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_link_invite_refused, "string", "ttlive_anchor_link_invite_refused"), user.getNickName()));
                    }
                } else if (chVar.a == 8 && user2 != null) {
                    au.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_link_apply_refused, "string", "ttlive_anchor_link_apply_refused")));
                }
                if (chVar.a == 5) {
                    if (user != null) {
                        AnchorLinkUserCenter anchorLinkUserCenter5 = this.d;
                        if (anchorLinkUserCenter5 == null) {
                            l.c("mLinkUserCenter");
                        }
                        anchorLinkUserCenter5.b(user);
                    }
                } else if (chVar.a == 8 && user2 != null) {
                    AnchorLinkUserCenter anchorLinkUserCenter6 = this.d;
                    if (anchorLinkUserCenter6 == null) {
                        l.c("mLinkUserCenter");
                    }
                    anchorLinkUserCenter6.d(user2);
                }
                if (chVar.e.replyStatus == 1) {
                    i();
                }
                i a4 = i.f.a();
                AnchorLinkUserCenter f = a4 != null ? a4.f() : null;
                if (!g.-CC.s().f(64)) {
                    Collection collection = (Collection) ZeusTransformUtils.preCheckCast(f != null ? f.j() : null, Collection.class, "com.byted.broadcast.lite");
                    if ((collection == null || collection.isEmpty()) && chVar.e.replyStatus != 1) {
                        this.h.g();
                        if (f != null) {
                            f.g();
                        }
                    }
                }
                if (f != null) {
                    f.a(4, "receive_reply");
                }
            }
        }
    }

    public void d(ch chVar) {
        l.d(chVar, "linkerMessage");
        if (chVar.c != 7) {
            return;
        }
        if (this.h.f4368c == 0 || this.h.f4368c == chVar.b) {
            if (!g.-CC.s().f(64)) {
                this.h.g();
            }
            int i = chVar.a;
            if (i == 9) {
                a((Runnable) null, false, "receive_link_message_9");
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_link_invite_be_cancled_toast, "string", "ttlive_anchor_link_invite_be_cancled_toast"), 1);
            } else if (i == 14) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_link_apply_be_cancled_toast, "string", "ttlive_anchor_link_apply_be_cancled_toast"), 1);
            }
            i();
        }
    }

    public void a(com.bytedance.android.livesdk.chatroom.model.interact.g gVar, int i, long j) {
        l.d(gVar, "replyResult");
        if (i == 4) {
            return;
        }
        if (i == 1) {
            com.bytedance.android.live.liveinteract.plantform.a.g s = g.-CC.s();
            if (s != null) {
                s.b(64);
            }
        } else {
            this.h.g();
            AnchorLinkUserCenter anchorLinkUserCenter = this.d;
            if (anchorLinkUserCenter == null) {
                l.c("mLinkUserCenter");
            }
            anchorLinkUserCenter.g();
        }
        if (i != 4) {
            i();
        }
    }

    public void a(com.bytedance.android.live.liveinteract.plantform.model.b bVar) {
        AnchorLinkUserCenter f;
        l.d(bVar, "permitData");
        i a2 = i.f.a();
        if (a2 == null || (f = a2.f()) == null) {
            return;
        }
        f.a(4, "permit_success");
    }

    public void c(Throwable th, long j) {
        this.h.g();
    }

    public void b(Throwable th) {
        AnchorLinkUserCenter f;
        i a2 = i.f.a();
        if (a2 == null || (f = a2.f()) == null) {
            return;
        }
        f.a(4, "permit_failed");
    }

    public void a(long j, long j2, String str, int i, long j3) {
        List<User> m;
        List<User> j4;
        l.d(str, "secToUserId");
        i a2 = i.f.a();
        AnchorLinkUserCenter f = a2 != null ? a2.f() : null;
        if (f != null && (j4 = f.j()) != null) {
            Iterator<User> it = j4.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                User user = (User) ZeusTransformUtils.preCheckCast(it.next(), User.class, "com.byted.broadcast.lite");
                if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(user.getSecUid(), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
                    f.b(user);
                    break;
                }
            }
        }
        if (f != null && (m = f.m()) != null) {
            Iterator<User> it2 = m.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                User user2 = (User) ZeusTransformUtils.preCheckCast(it2.next(), User.class, "com.byted.broadcast.lite");
                if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(user2.getSecUid(), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
                    f.d(user2);
                    break;
                }
            }
        }
        if (j == this.h.f4368c) {
            com.bytedance.android.live.liveinteract.plantform.a.g s = g.-CC.s();
            if (s == null) {
                l.a();
            }
            if (!s.f(64)) {
                Collection collection = (Collection) ZeusTransformUtils.preCheckCast(f != null ? f.j() : null, Collection.class, "com.byted.broadcast.lite");
                if (collection == null || collection.isEmpty()) {
                    this.h.g();
                    if (f != null) {
                        f.g();
                    }
                }
            }
        }
        if (f != null) {
            f.a(4, "cancel_success_callback");
        }
    }

    private final void i() {
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a l;
        com.bytedance.android.live.liveinteract.plantform.a.g s = g.-CC.s();
        if (s != null && (l = s.l()) != null && l.isShowing()) {
            l.dismiss();
        }
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a aVar = this.i;
        if (aVar == null || !aVar.isShowing()) {
            return;
        }
        aVar.dismiss();
    }

    public t e() {
        t tVar = this.f5505a;
        if (tVar == null) {
            l.c("mLinkManager");
        }
        return tVar;
    }

    public AnchorLinkUserCenter f() {
        AnchorLinkUserCenter anchorLinkUserCenter = this.d;
        if (anchorLinkUserCenter == null) {
            l.c("mLinkUserCenter");
        }
        return anchorLinkUserCenter;
    }

    public void a(Runnable runnable, boolean z, String str) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        l.d(str, "reqSrc");
        com.bytedance.android.live.liveinteract.plantform.a.g s = g.-CC.s();
        if (s != null) {
            if (s.f(64)) {
                LiveWidget g = s.g(64);
                if (!ZeusTransformUtils.instanceOf(g, MultiAnchorLinkWidget.class)) {
                    g = null;
                }
                MultiAnchorLinkWidget multiAnchorLinkWidget = (MultiAnchorLinkWidget) ZeusTransformUtils.preCheckCast(g, MultiAnchorLinkWidget.class, "com.byted.broadcast.lite");
                if (multiAnchorLinkWidget != null) {
                    multiAnchorLinkWidget.a(runnable2, str);
                }
            } else {
                MultiAnchorControlPresenter multiAnchorControlPresenter = this.e;
                if (multiAnchorControlPresenter == null) {
                    l.c("mPresenter");
                }
                multiAnchorControlPresenter.a(str);
            }
        }
        if (runnable2 == null) {
            this.h.g();
            AnchorLinkUserCenter anchorLinkUserCenter = this.d;
            if (anchorLinkUserCenter == null) {
                l.c("mLinkUserCenter");
            }
            anchorLinkUserCenter.g();
            i();
        }
        if (z) {
            i();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.presenter.IMultiAnchorControlView
    public void g() {
        com.bytedance.android.live.liveinteract.plantform.a.g s = g.-CC.s();
        if (s != null) {
            s.b(64);
        }
    }

    public boolean a(com.bytedance.android.livesdk.message.model.i iVar) {
        l.d(iVar, "message");
        if (ZeusTransformUtils.instanceOf(iVar, ch.class)) {
            return ((ch) ZeusTransformUtils.preCheckCast(iVar, ch.class, "com.byted.broadcast.lite")).c == 7 || ((ch) ZeusTransformUtils.preCheckCast(iVar, ch.class, "com.byted.broadcast.lite")).c == 2;
        }
        return false;
    }
}

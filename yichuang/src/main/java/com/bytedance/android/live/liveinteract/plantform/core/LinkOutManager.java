package com.bytedance.android.live.liveinteract.plantform.core;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAnchorApi;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.base.IPKService;
import com.bytedance.android.live.liveinteract.plantform.base.g;
import com.bytedance.android.live.saas.middleware.store.FileUtils;
import com.bytedance.android.livesdk.chatroom.g.a.o;
import com.bytedance.android.livesdk.chatroom.model.interact.PkCancelDialogInfo;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.ch;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.BattleRivalTag;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerReplyContent;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import io.reactivex.SingleTransformer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;

/* compiled from: LinkOutManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0002\u0010\u000bJ\u000e\u00100\u001a\u0002012\u0006\u00102\u001a\u00020#J6\u00103\u001a\u0002012\u0006\u00104\u001a\u00020\r2\u0006\u00105\u001a\u00020\r2\u0006\u00106\u001a\u00020\t2\u0006\u00107\u001a\u00020\u001e2\u0006\u00108\u001a\u00020\r2\u0006\u00109\u001a\u00020(J\u0006\u0010:\u001a\u000201J6\u0010;\u001a\u0002012\u0006\u00108\u001a\u00020\r2\u0006\u00105\u001a\u00020\r2\u0006\u0010<\u001a\u00020\u001e2\u0006\u00107\u001a\u00020\u001e2\u0006\u0010=\u001a\u00020\t2\u0006\u0010>\u001a\u00020\u001eJ\u0006\u0010?\u001a\u000201J\u000e\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020CJP\u0010D\u001a\u0002012\u0006\u00104\u001a\u00020\r2\u0006\u00105\u001a\u00020\r2\u0006\u0010E\u001a\u00020\t2\u0006\u0010F\u001a\u00020\t2\u0006\u00107\u001a\u00020\u001e2\u0006\u00109\u001a\u00020(2\b\u0010G\u001a\u0004\u0018\u00010\u001e2\u0006\u0010H\u001a\u00020\t2\u0006\u0010I\u001a\u00020\tJ(\u0010J\u001a\u0002012\u0006\u00108\u001a\u00020\r2\u0006\u00107\u001a\u00020\u001e2\b\u0010K\u001a\u0004\u0018\u00010\u001e2\u0006\u0010>\u001a\u00020\u001eJ\u0012\u0010L\u001a\u0002012\b\u0010B\u001a\u0004\u0018\u00010MH\u0016J&\u0010N\u001a\u0002012\u0006\u00108\u001a\u00020\r2\u0006\u0010O\u001a\u00020\t2\u0006\u00104\u001a\u00020\r2\u0006\u0010P\u001a\u00020\u001eJ\u000e\u0010Q\u001a\u0002012\u0006\u00102\u001a\u00020#J(\u0010R\u001a\u0002012\u0006\u00108\u001a\u00020\r2\u0006\u00104\u001a\u00020\r2\u0006\u0010S\u001a\u00020\t2\b\u0010T\u001a\u0004\u0018\u00010\u001eR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u001c\u001a\u001e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001dj\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f` X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010!\u001a\u0012\u0012\u0004\u0012\u00020#0\"j\b\u0012\u0004\u0012\u00020#`$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010'\u001a\n )*\u0004\u0018\u00010(0(X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010+\"\u0004\b/\u0010-¨\u0006U"}, d2 = {"Lcom/bytedance/android/live/liveinteract/plantform/core/LinkOutManager;", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "dataHolder", "Lcom/bytedance/android/live/linkpk/ILinkDataHolder;", FileUtils.FILTER, "Lcom/bytedance/android/live/liveinteract/plantform/core/IFilter;", "scene", "", "mode", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;Lcom/bytedance/android/live/linkpk/ILinkDataHolder;Lcom/bytedance/android/live/liveinteract/plantform/core/IFilter;II)V", "TIME_OUT", "", "getDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "setDataCenter", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "getDataHolder", "()Lcom/bytedance/android/live/linkpk/ILinkDataHolder;", "setDataHolder", "(Lcom/bytedance/android/live/linkpk/ILinkDataHolder;)V", "getFilter", "()Lcom/bytedance/android/live/liveinteract/plantform/core/IFilter;", "setFilter", "(Lcom/bytedance/android/live/liveinteract/plantform/core/IFilter;)V", "mCompositDispose", "Lio/reactivex/disposables/CompositeDisposable;", "mDisposableArray", "Ljava/util/HashMap;", "", "Lio/reactivex/disposables/Disposable;", "Lkotlin/collections/HashMap;", "mListeners", "Ljava/util/ArrayList;", "Lcom/bytedance/android/live/liveinteract/plantform/core/ILinkOutListener;", "Lkotlin/collections/ArrayList;", "mMessageManager", "Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;", "mRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "kotlin.jvm.PlatformType", "getMode", "()I", "setMode", "(I)V", "getScene", "setScene", "addListener", "", "listener", "apply", "roomId", "toRoomId", "applyType", "toOpenId", "channelId", "targetRoom", "attach", "cancelInvite", "toUserId", "cancelType", "reqSrc", "detach", "inInviteMessageAvailable", "", "message", "Lcom/bytedance/android/livesdk/message/model/LinkerMessage;", "invite", "inviteType", "matchType", FileUtils.PICTURE_THEME, "duration", "subType", "kickOut", "secToUserId", "onMessage", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "permit", "permitStatus", "applyOpenId", "removeListener", "reply", "replyStats", "inviveOpenId", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.plantform.d.t, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LinkOutManager implements com.ss.ugc.live.b.a.c.g {
    private com.ss.ugc.live.b.a.c.d a;
    private Room b;
    private CompositeDisposable c;
    private ArrayList<ILinkOutListener> d;
    private HashMap<String, Disposable> e;
    private long f;
    private com.bytedance.ies.sdk.widgets.a g;
    private com.bytedance.android.live.linkpk.a h;
    private IFilter i;
    private int j;
    private int k;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinkOutManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/live/liveinteract/plantform/model/AnchorApplyData;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.t$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a<T> implements Consumer<com.bytedance.android.live.network.response.d<com.bytedance.android.live.liveinteract.plantform.model.a>> {
        final /* synthetic */ long b;
        final /* synthetic */ Room c;
        final /* synthetic */ long d;
        final /* synthetic */ String e;

        a(long j, Room room, long j2, String str) {
            this.b = j;
            this.c = room;
            this.d = j2;
            this.e = str;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: LinkOutManager.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V", "com/bytedance/android/live/liveinteract/plantform/core/LinkOutManager$apply$1$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.t$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class C0005a<T> implements Consumer<Long> {
            C0005a() {
            }

            public /* synthetic */ void accept(Object obj) {
                a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
            }

            public final void a(Long l) {
                if (LinkOutManager.this.getH().e() == 0 || g.CC.s().f(64)) {
                    return;
                }
                LinkOutManager linkOutManager = LinkOutManager.this;
                long e = LinkOutManager.this.getH().e();
                long j = a.this.d;
                String ownerUserId = a.this.c.getOwnerUserId();
                kotlin.jvm.internal.l.b(ownerUserId, "targetRoom.getOwnerUserId()");
                linkOutManager.a(e, j, ownerUserId, a.this.e, 1, "invite_apply_timeout");
            }
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<com.bytedance.android.live.liveinteract.plantform.model.a> dVar) {
            com.bytedance.android.live.liveinteract.plantform.model.a aVar;
            if (dVar == null || (aVar = (com.bytedance.android.live.liveinteract.plantform.model.a) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.live.liveinteract.plantform.model.a.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            LinkOutManager.this.getH().a(aVar.a);
            LinkOutManager.this.getH().a(this.b);
            Iterator it = LinkOutManager.this.d.iterator();
            while (it.hasNext()) {
                ILinkOutListener iLinkOutListener = (ILinkOutListener) ZeusTransformUtils.preCheckCast(it.next(), ILinkOutListener.class, "com.byted.broadcast.lite");
                if (iLinkOutListener != null) {
                    iLinkOutListener.a(this.c);
                }
            }
            Disposable subscribe = Observable.timer(LinkOutManager.this.f, TimeUnit.SECONDS).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new C0005a(), Consumer.class, "com.byted.broadcast.lite"));
            LinkOutManager.this.c.add(subscribe);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinkOutManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/chatroom/interact/model/LinkInviteResult;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.t$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e<T> implements Consumer<com.bytedance.android.live.network.response.d<o>> {
        final /* synthetic */ Room b;
        final /* synthetic */ int c;
        final /* synthetic */ long d;
        final /* synthetic */ long e;
        final /* synthetic */ String f;

        e(Room room, int i, long j, long j2, String str) {
            this.b = room;
            this.c = i;
            this.d = j;
            this.e = j2;
            this.f = str;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: LinkOutManager.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V", "com/bytedance/android/live/liveinteract/plantform/core/LinkOutManager$invite$1$1$2"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.t$e$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a<T> implements Consumer<Long> {
            a() {
            }

            public /* synthetic */ void accept(Object obj) {
                a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
            }

            public final void a(Long l) {
                if (LinkOutManager.this.getH().e() != 0 && !g.CC.s().f(LinkOutManager.this.getK())) {
                    LinkOutManager linkOutManager = LinkOutManager.this;
                    long e = LinkOutManager.this.getH().e();
                    long j = e.this.e;
                    String ownerUserId = e.this.b.getOwnerUserId();
                    kotlin.jvm.internal.l.b(ownerUserId, "targetRoom.getOwnerUserId()");
                    linkOutManager.a(e, j, ownerUserId, e.this.f, 0, "invite_apply_timeout");
                    return;
                }
                if (LinkOutManager.this.getH().e() == 0 || !g.CC.s().f(LinkOutManager.this.getK()) || LinkOutManager.this.getJ() != 7 || ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).isUserInMultiAnchorLink(e.this.b.getOwnerUserId())) {
                    return;
                }
                LinkOutManager linkOutManager2 = LinkOutManager.this;
                long e2 = LinkOutManager.this.getH().e();
                long j2 = e.this.e;
                String ownerUserId2 = e.this.b.getOwnerUserId();
                kotlin.jvm.internal.l.b(ownerUserId2, "targetRoom.getOwnerUserId()");
                linkOutManager2.a(e2, j2, ownerUserId2, e.this.f, 0, "invite_apply_timeout");
            }
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<o> dVar) {
            o oVar;
            PkCancelDialogInfo pkCancelDialogInfo;
            if (dVar == null || (oVar = (o) ZeusTransformUtils.preCheckCast(dVar.data, o.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            LinkOutManager.this.getH().a(oVar.a);
            LinkOutManager.this.getH().a(oVar.b);
            com.bytedance.android.live.linkpk.c h = com.bytedance.android.live.linkpk.c.h();
            if (h != null && (pkCancelDialogInfo = h.ao) != null) {
                pkCancelDialogInfo.a((List<? extends BattleRivalTag>) oVar.f);
                pkCancelDialogInfo.b((List<? extends BattleRivalTag>) oVar.g);
                pkCancelDialogInfo.a(oVar.h);
                User owner = this.b.getOwner();
                if (owner != null) {
                    pkCancelDialogInfo.a(owner.getAvatarThumb());
                    pkCancelDialogInfo.b(owner.getNickName());
                }
            }
            Iterator it = LinkOutManager.this.d.iterator();
            while (it.hasNext()) {
                ILinkOutListener iLinkOutListener = (ILinkOutListener) ZeusTransformUtils.preCheckCast(it.next(), ILinkOutListener.class, "com.byted.broadcast.lite");
                if (iLinkOutListener != null) {
                    iLinkOutListener.a(this.b, oVar, this.c, this.d);
                }
            }
            Disposable subscribe = Observable.timer(LinkOutManager.this.f, TimeUnit.SECONDS).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(), Consumer.class, "com.byted.broadcast.lite"));
            LinkOutManager.this.c.add(subscribe);
        }
    }

    /* compiled from: LinkOutManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.t$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Consumer<Throwable> {
        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            Iterator it = LinkOutManager.this.d.iterator();
            while (it.hasNext()) {
                ILinkOutListener iLinkOutListener = (ILinkOutListener) ZeusTransformUtils.preCheckCast(it.next(), ILinkOutListener.class, "com.byted.broadcast.lite");
                if (iLinkOutListener != null) {
                    iLinkOutListener.c_(th);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinkOutManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.t$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c<T> implements Consumer<com.bytedance.android.live.network.response.d<Void>> {
        final /* synthetic */ String b;
        final /* synthetic */ long c;
        final /* synthetic */ long d;
        final /* synthetic */ String e;
        final /* synthetic */ int f;
        final /* synthetic */ long g;

        c(String str, long j, long j2, String str2, int i, long j3) {
            this.b = str;
            this.c = j;
            this.d = j2;
            this.e = str2;
            this.f = i;
            this.g = j3;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<Void> dVar) {
            Disposable disposable = (Disposable) ZeusTransformUtils.preCheckCast(LinkOutManager.this.e.get(this.b), Disposable.class, "com.byted.broadcast.lite");
            if (disposable != null) {
                disposable.dispose();
            }
            LinkOutManager.this.e.remove(this.b);
            Iterator it = LinkOutManager.this.d.iterator();
            while (it.hasNext()) {
                ((ILinkOutListener) ZeusTransformUtils.preCheckCast(it.next(), ILinkOutListener.class, "com.byted.broadcast.lite")).a(this.c, this.d, this.e, this.f, this.g);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinkOutManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.t$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d<T> implements Consumer<Throwable> {
        final /* synthetic */ String b;
        final /* synthetic */ long c;

        d(String str, long j) {
            this.b = str;
            this.c = j;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            Disposable disposable = (Disposable) ZeusTransformUtils.preCheckCast(LinkOutManager.this.e.get(this.b), Disposable.class, "com.byted.broadcast.lite");
            if (disposable != null) {
                disposable.dispose();
            }
            LinkOutManager.this.e.remove(this.b);
            Iterator it = LinkOutManager.this.d.iterator();
            while (it.hasNext()) {
                ((ILinkOutListener) ZeusTransformUtils.preCheckCast(it.next(), ILinkOutListener.class, "com.byted.broadcast.lite")).a(th, this.c);
            }
        }
    }

    /* compiled from: LinkOutManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.t$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f<T> implements Consumer<Throwable> {
        final /* synthetic */ long b;

        f(long j) {
            this.b = j;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            Iterator it = LinkOutManager.this.d.iterator();
            while (it.hasNext()) {
                ILinkOutListener iLinkOutListener = (ILinkOutListener) ZeusTransformUtils.preCheckCast(it.next(), ILinkOutListener.class, "com.byted.broadcast.lite");
                if (iLinkOutListener != null) {
                    iLinkOutListener.b(th, this.b);
                }
            }
        }
    }

    /* compiled from: LinkOutManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.t$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class g<T> implements Consumer<com.bytedance.android.live.network.response.d<Void>> {
        g() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<Void> dVar) {
            Iterator it = LinkOutManager.this.d.iterator();
            while (it.hasNext()) {
                ((ILinkOutListener) ZeusTransformUtils.preCheckCast(it.next(), ILinkOutListener.class, "com.byted.broadcast.lite")).d();
            }
        }
    }

    /* compiled from: LinkOutManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.t$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class h<T> implements Consumer<Throwable> {
        h() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            Iterator it = LinkOutManager.this.d.iterator();
            while (it.hasNext()) {
                ((ILinkOutListener) ZeusTransformUtils.preCheckCast(it.next(), ILinkOutListener.class, "com.byted.broadcast.lite")).d();
            }
        }
    }

    /* compiled from: LinkOutManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/live/liveinteract/plantform/model/AnchorPermitData;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.t$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class i<T> implements Consumer<com.bytedance.android.live.network.response.d<com.bytedance.android.live.liveinteract.plantform.model.b>> {
        final /* synthetic */ int b;

        i(int i) {
            this.b = i;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<com.bytedance.android.live.liveinteract.plantform.model.b> dVar) {
            com.bytedance.android.live.liveinteract.plantform.model.b bVar;
            if (dVar == null || (bVar = (com.bytedance.android.live.liveinteract.plantform.model.b) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.live.liveinteract.plantform.model.b.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            if (this.b == 1) {
                if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(bVar.m, CharSequence.class, "com.byted.broadcast.lite"))) {
                    LinkOutManager.this.getH().b(String.valueOf(bVar.b));
                } else {
                    LinkOutManager.this.getH().b(bVar.m);
                }
                LinkOutManager.this.getH().b(bVar.d);
                LinkOutManager.this.getH().c(bVar.f);
            }
            Iterator it = LinkOutManager.this.d.iterator();
            while (it.hasNext()) {
                ((ILinkOutListener) ZeusTransformUtils.preCheckCast(it.next(), ILinkOutListener.class, "com.byted.broadcast.lite")).a(bVar);
            }
        }
    }

    /* compiled from: LinkOutManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.t$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class j<T> implements Consumer<Throwable> {
        j() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            Iterator it = LinkOutManager.this.d.iterator();
            while (it.hasNext()) {
                ((ILinkOutListener) ZeusTransformUtils.preCheckCast(it.next(), ILinkOutListener.class, "com.byted.broadcast.lite")).b(th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinkOutManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/chatroom/model/interact/LinkReplyResult;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.t$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class k<T> implements Consumer<com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.chatroom.model.interact.g>> {
        final /* synthetic */ int b;
        final /* synthetic */ long c;

        k(int i, long j) {
            this.b = i;
            this.c = j;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.chatroom.model.interact.g> dVar) {
            com.bytedance.android.livesdk.chatroom.model.interact.g gVar;
            if (dVar == null || (gVar = (com.bytedance.android.livesdk.chatroom.model.interact.g) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.chatroom.model.interact.g.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            if (this.b == 1) {
                if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(gVar.g, CharSequence.class, "com.byted.broadcast.lite"))) {
                    LinkOutManager.this.getH().b(String.valueOf(gVar.b));
                } else {
                    LinkOutManager.this.getH().b(gVar.g);
                }
                LinkOutManager.this.getH().b(gVar.d);
                LinkOutManager.this.getH().c(gVar.f);
            }
            Iterator it = LinkOutManager.this.d.iterator();
            while (it.hasNext()) {
                ((ILinkOutListener) ZeusTransformUtils.preCheckCast(it.next(), ILinkOutListener.class, "com.byted.broadcast.lite")).a(gVar, this.b, this.c);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinkOutManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.t$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class l<T> implements Consumer<Throwable> {
        final /* synthetic */ long b;

        l(long j) {
            this.b = j;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            Iterator it = LinkOutManager.this.d.iterator();
            while (it.hasNext()) {
                ((ILinkOutListener) ZeusTransformUtils.preCheckCast(it.next(), ILinkOutListener.class, "com.byted.broadcast.lite")).c(th, this.b);
            }
        }
    }

    public LinkOutManager(com.bytedance.ies.sdk.widgets.a aVar, com.bytedance.android.live.linkpk.a aVar2, IFilter iFilter, int i2, int i3) {
        com.bytedance.android.live.linkpk.a aVar3 = (com.bytedance.android.live.linkpk.a) ZeusTransformUtils.wrapperContextForParams(aVar2, com.bytedance.android.live.linkpk.a.class, "com.byted.broadcast.lite");
        IFilter iFilter2 = (IFilter) ZeusTransformUtils.wrapperContextForParams(iFilter, IFilter.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(aVar, "dataCenter");
        kotlin.jvm.internal.l.d(aVar3, "dataHolder");
        kotlin.jvm.internal.l.d(iFilter2, FileUtils.FILTER);
        this.g = aVar;
        this.h = aVar3;
        this.i = iFilter2;
        this.j = i2;
        this.k = i3;
        this.a = (com.ss.ugc.live.b.a.c.d) ZeusTransformUtils.preCheckCast(aVar.e("data_message_manager"), com.ss.ugc.live.b.a.c.d.class, "com.byted.broadcast.lite");
        this.b = (Room) ZeusTransformUtils.preCheckCast(this.g.b("data_room", new Room()), Room.class, "com.byted.broadcast.lite");
        this.c = new CompositeDisposable();
        this.d = new ArrayList<>();
        this.e = new HashMap<>();
        this.f = 20L;
    }

    /* renamed from: c, reason: from getter */
    public final com.bytedance.android.live.linkpk.a getH() {
        return this.h;
    }

    /* renamed from: d, reason: from getter */
    public final int getJ() {
        return this.j;
    }

    /* renamed from: e, reason: from getter */
    public final int getK() {
        return this.k;
    }

    public final void a() {
        com.ss.ugc.live.b.a.c.d dVar = this.a;
        if (dVar != null) {
            dVar.a(MessageType.LINK_MIC.getIntType(), (com.ss.ugc.live.b.a.c.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c.g.class, "com.byted.broadcast.lite"));
        }
        com.ss.ugc.live.b.a.c.d dVar2 = this.a;
        if (dVar2 != null) {
            dVar2.a(MessageType.LINKER.getIntType(), (com.ss.ugc.live.b.a.c.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c.g.class, "com.byted.broadcast.lite"));
        }
    }

    public final void a(ILinkOutListener iLinkOutListener) {
        ILinkOutListener iLinkOutListener2 = (ILinkOutListener) ZeusTransformUtils.wrapperContextForParams(iLinkOutListener, ILinkOutListener.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(iLinkOutListener2, "listener");
        this.d.add(iLinkOutListener2);
    }

    public final void b(ILinkOutListener iLinkOutListener) {
        ILinkOutListener iLinkOutListener2 = (ILinkOutListener) ZeusTransformUtils.wrapperContextForParams(iLinkOutListener, ILinkOutListener.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(iLinkOutListener2, "listener");
        this.d.remove(iLinkOutListener2);
    }

    public final void b() {
        com.ss.ugc.live.b.a.c.d dVar = this.a;
        if (dVar != null) {
            dVar.a((com.ss.ugc.live.b.a.c.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c.g.class, "com.byted.broadcast.lite"));
        }
        if (this.c.isDisposed()) {
            return;
        }
        this.c.dispose();
    }

    public final void a(long j2, long j3, int i2, int i3, String str, Room room, String str2, int i4, int i5) {
        kotlin.jvm.internal.l.d(str, "toOpenId");
        kotlin.jvm.internal.l.d(room, "targetRoom");
        this.h.c(this.j);
        com.bytedance.android.live.linkpk.c.h().e = room.getOwnerUserId();
        long currentTimeMillis = System.currentTimeMillis();
        com.bytedance.android.live.liveinteract.api.c.c.a("server_invite", (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite"), this.h);
        this.c.add(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).invite(4, j3, j2, i2, i3, str, this.j, str2, i4, i5, 0L).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new e(room, i2, currentTimeMillis, j3, str), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new f(currentTimeMillis), Consumer.class, "com.byted.broadcast.lite")));
    }

    public final void a(long j2, long j3, int i2, String str, long j4, Room room) {
        kotlin.jvm.internal.l.d(str, "toOpenId");
        kotlin.jvm.internal.l.d(room, "targetRoom");
        this.h.c(this.j);
        com.bytedance.android.live.liveinteract.api.c.c.a("server_apply", (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite"), this.h);
        this.c.add(((LinkAnchorApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(LinkAnchorApi.class), LinkAnchorApi.class, "com.byted.broadcast.lite")).apply(j2, j3, str, i2, this.j, j4).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(j4, room, j3, str), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new b(), Consumer.class, "com.byted.broadcast.lite")));
    }

    public final void a(long j2, long j3, int i2, String str) {
        IPKService a2;
        com.bytedance.android.live.liveinteract.api.c.c.a("server_reply", (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite"), this.h);
        if (this.k == 4 && (a2 = IPKService.e.a()) != null) {
            a2.a(i2);
        }
        long currentTimeMillis = System.currentTimeMillis();
        this.c.add(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).reply(j2, j3, i2, str, this.j, 0L).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new k(i2, currentTimeMillis), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new l(currentTimeMillis), Consumer.class, "com.byted.broadcast.lite")));
    }

    public final void a(long j2, int i2, long j3, String str) {
        kotlin.jvm.internal.l.d(str, "applyOpenId");
        com.bytedance.android.live.liveinteract.api.c.c.a("server_permit", (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite"), this.h);
        this.c.add(((LinkAnchorApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(LinkAnchorApi.class), LinkAnchorApi.class, "com.byted.broadcast.lite")).permit(j2, i2, j3, str, this.j).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new i(i2), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new j(), Consumer.class, "com.byted.broadcast.lite")));
    }

    public final void a(long j2, String str, String str2, String str3) {
        kotlin.jvm.internal.l.d(str, "toOpenId");
        kotlin.jvm.internal.l.d(str3, "reqSrc");
        com.bytedance.android.live.liveinteract.api.c.c.a("server_kickout", (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite"), this.h);
        this.c.add(((LinkAnchorApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(LinkAnchorApi.class), LinkAnchorApi.class, "com.byted.broadcast.lite")).kickOut(j2, str, str2, this.j).compose((SingleTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), SingleTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new g(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new h(), Consumer.class, "com.byted.broadcast.lite")));
    }

    public final void a(long j2, long j3, String str, String str2, int i2, String str3) {
        kotlin.jvm.internal.l.d(str, "toUserId");
        kotlin.jvm.internal.l.d(str2, "toOpenId");
        kotlin.jvm.internal.l.d(str3, "reqSrc");
        com.bytedance.android.live.liveinteract.api.c.c.a("server_cancel_invite", (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite"), this.h);
        long currentTimeMillis = System.currentTimeMillis();
        this.c.add(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).cancel(j2, j3, str, str2, this.j, i2, str3).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new c(str, j2, j3, str2, i2, currentTimeMillis), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new d(str, currentTimeMillis), Consumer.class, "com.byted.broadcast.lite")));
    }

    public void onMessage(com.ss.ugc.live.b.a.a.b bVar) {
        String str;
        com.ss.ugc.live.b.a.a.b bVar2 = (com.ss.ugc.live.b.a.a.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a.b.class, "com.byted.broadcast.lite");
        if (bVar2 != null && ZeusTransformUtils.instanceOf(bVar2, ch.class) && this.i.a((com.bytedance.android.livesdk.message.model.i) ZeusTransformUtils.preCheckCast(bVar2, com.bytedance.android.livesdk.message.model.i.class, "com.byted.broadcast.lite"))) {
            this.h.c(this.j);
            int i2 = ((ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite")).a;
            if (i2 == 3) {
                com.bytedance.android.live.liveinteract.api.c.c.a("server_invite_message", (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite"), this.h);
                SettingKey<Boolean> settingKey = LiveConfigSettingKeys.LIVE_PK_INVITE_MSG_TIMEOUT_OPT_ENABLE;
                kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LI…TE_MSG_TIMEOUT_OPT_ENABLE");
                Object value = settingKey.getValue();
                kotlin.jvm.internal.l.b(value, "LiveConfigSettingKeys.LI…_TIMEOUT_OPT_ENABLE.value");
                if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue() && !a((ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite"))) {
                    com.bytedance.android.live.core.b.a.c("ttlive_link", "invite message unavailable, msgId:" + ((ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite")).baseMessage.messageId + ", timeStamp:" + ((ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite")).timestamp + ", createTime:" + ((ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite")).baseMessage.createTime);
                    return;
                }
                Iterator<ILinkOutListener> it = this.d.iterator();
                while (it.hasNext()) {
                    ((ILinkOutListener) ZeusTransformUtils.preCheckCast(it.next(), ILinkOutListener.class, "com.byted.broadcast.lite")).a((ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite"));
                }
                return;
            }
            if (i2 == 4) {
                com.bytedance.android.live.liveinteract.api.c.c.a("server_apply_message", (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite"), this.h);
                Iterator<ILinkOutListener> it2 = this.d.iterator();
                while (it2.hasNext()) {
                    ((ILinkOutListener) ZeusTransformUtils.preCheckCast(it2.next(), ILinkOutListener.class, "com.byted.broadcast.lite")).b((ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite"));
                }
                return;
            }
            if (i2 != 5 && i2 != 8) {
                if (i2 == 9 || i2 == 14) {
                    com.bytedance.android.live.liveinteract.api.c.c.a("server_cancel_message", (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite"), this.h);
                    Iterator<ILinkOutListener> it3 = this.d.iterator();
                    while (it3.hasNext()) {
                        ((ILinkOutListener) ZeusTransformUtils.preCheckCast(it3.next(), ILinkOutListener.class, "com.byted.broadcast.lite")).d((ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite"));
                    }
                    return;
                }
                return;
            }
            if (((ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite")).a == 5) {
                com.bytedance.android.live.liveinteract.api.c.c.a("server_reply_message", (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite"), this.h);
            } else {
                com.bytedance.android.live.liveinteract.api.c.c.a("server_permit_message", (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite"), this.h);
            }
            LinkerReplyContent linkerReplyContent = ((ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite")).e;
            if (linkerReplyContent != null && (str = linkerReplyContent.toUserId) != null) {
                Disposable disposable = (Disposable) ZeusTransformUtils.preCheckCast(this.e.get(str), Disposable.class, "com.byted.broadcast.lite");
                if (disposable != null) {
                    disposable.dispose();
                }
            }
            Iterator<ILinkOutListener> it4 = this.d.iterator();
            while (it4.hasNext()) {
                ((ILinkOutListener) ZeusTransformUtils.preCheckCast(it4.next(), ILinkOutListener.class, "com.byted.broadcast.lite")).c((ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite"));
            }
        }
    }

    public final boolean a(ch chVar) {
        kotlin.jvm.internal.l.d(chVar, "message");
        long j2 = 1000;
        long j3 = chVar.baseMessage.createTime / j2;
        SettingKey<Long> settingKey = LiveConfigSettingKeys.LIVE_PK_INVITE_TIMER_INTERVAL;
        kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LI…_PK_INVITE_TIMER_INTERVAL");
        Object value = settingKey.getValue();
        kotlin.jvm.internal.l.b(value, "LiveConfigSettingKeys.LI…VITE_TIMER_INTERVAL.value");
        long longValue = (j3 + ((Number) ZeusTransformUtils.preCheckCast(value, Number.class, "com.byted.broadcast.lite")).longValue()) - (chVar.timestamp / j2);
        SettingKey<Long> settingKey2 = LiveConfigSettingKeys.LIVE_PK_INVITE_MSG_AT_LEAST_AVAILABLE_TIME;
        kotlin.jvm.internal.l.b(settingKey2, "LiveConfigSettingKeys.LI…G_AT_LEAST_AVAILABLE_TIME");
        Object value2 = settingKey2.getValue();
        kotlin.jvm.internal.l.b(value2, "LiveConfigSettingKeys.LI…EAST_AVAILABLE_TIME.value");
        return longValue > ((Number) ZeusTransformUtils.preCheckCast(value2, Number.class, "com.byted.broadcast.lite")).longValue();
    }
}

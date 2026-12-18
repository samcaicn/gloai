package com.bytedance.android.live.liveinteract.chatroom.chatroom.list;

import android.app.Activity;
import android.content.Context;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.rxutils.autodispose.ac;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteListContract;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAnchorApi;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livehostapi.business.depend.share.IShareCallback;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livehostapi.business.depend.share.ShareScene;
import com.bytedance.android.livesdk.chatroom.g_.a_.o;
import com.bytedance.android.livesdk.log.model.j;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.l;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableConverter;
import io.reactivex.SingleConverter;
import io.reactivex.functions.Consumer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: BaseTalkInviteListPresenter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\bH\u0016J\b\u0010\r\u001a\u00020\bH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0018\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0011H\u0016J\u0010\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0018\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u001aH\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkInviteListPresenter;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkInviteListContract$Presenter;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "view", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkInviteListContract$View;", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkInviteListContract$View;)V", "fetchHotSoonInviteList", "", "fetchInviteList", "isAnchorOrAdmin", "", "fetchList", "fetchOnlineFriends", "getInviteeTypeString", "", "inviteeType", "", "inviteAudience", "userInfo", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "layout", "inviteFriend", "showShareDialog", "type", "activity", "Landroid/app/Activity;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteListPresenter, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class BaseTalkInviteListPresenter extends BaseTalkInviteListContract.a {
    private final Room room;

    /* JADX INFO: Access modifiers changed from: private */
    public final String getInviteeTypeString(int inviteeType) {
        return inviteeType != 1 ? inviteeType != 2 ? inviteeType != 3 ? "none" : "fans" : "mutual" : "audience";
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteListContract.a
    public void fetchHotSoonInviteList() {
    }

    /* compiled from: BaseTalkInviteListPresenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/live/liveinteract/plantform/model/PlayerInfoListData;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.j$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a<T> implements Consumer<com.bytedance.android.live.network.response.d<com.bytedance.android.live.liveinteract.plantform.model.i>> {
        a() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<com.bytedance.android.live.liveinteract.plantform.model.i> dVar) {
            BaseTalkInviteListContract.b access$getMView$p;
            com.bytedance.android.live.liveinteract.plantform.model.i iVar = (com.bytedance.android.live.liveinteract.plantform.model.i) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.live.liveinteract.plantform.model.i.class, "com.byted.broadcast.lite");
            if (iVar == null || (access$getMView$p = BaseTalkInviteListPresenter.access$getMView$p(BaseTalkInviteListPresenter.this)) == null) {
                return;
            }
            access$getMView$p.onInviteListUpdate(iVar);
        }
    }

    /* compiled from: BaseTalkInviteListPresenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.j$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b<T> implements Consumer<Throwable> {
        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            BaseTalkInviteListContract.b access$getMView$p = BaseTalkInviteListPresenter.access$getMView$p(BaseTalkInviteListPresenter.this);
            if (access$getMView$p != null) {
                l.b(th, "it");
                access$getMView$p.onFailed(th);
            }
        }
    }

    /* compiled from: BaseTalkInviteListPresenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/live/liveinteract/plantform/model/PlayerInfoListData;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.j$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c<T> implements Consumer<com.bytedance.android.live.network.response.d<com.bytedance.android.live.liveinteract.plantform.model.i>> {
        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<com.bytedance.android.live.liveinteract.plantform.model.i> dVar) {
            com.bytedance.android.live.liveinteract.plantform.model.i iVar;
            BaseTalkInviteListContract.b access$getMView$p;
            if (dVar == null || (iVar = (com.bytedance.android.live.liveinteract.plantform.model.i) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.live.liveinteract.plantform.model.i.class, "com.byted.broadcast.lite")) == null || (access$getMView$p = BaseTalkInviteListPresenter.access$getMView$p(BaseTalkInviteListPresenter.this)) == null) {
                return;
            }
            List<? extends com.bytedance.android.live.liveinteract.plantform.model.d> list = iVar.a;
            l.b(list, "it.mPlayerInfo");
            access$getMView$p.onFetchInviteSuccess(list);
        }
    }

    /* compiled from: BaseTalkInviteListPresenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.j$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class d<T> implements Consumer<Throwable> {
        d() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            BaseTalkInviteListContract.b access$getMView$p = BaseTalkInviteListPresenter.access$getMView$p(BaseTalkInviteListPresenter.this);
            l.b(th, "it");
            access$getMView$p.onFailed(th);
        }
    }

    /* compiled from: BaseTalkInviteListPresenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/model/AnchorFriendsBody;", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkInviteListPresenter$fetchOnlineFriends$1$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.j$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class e<T> implements Consumer<com.bytedance.android.live.network.response.d<com.bytedance.android.live.liveinteract.chatroom.chatroom.f_.b>> {
        e() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<com.bytedance.android.live.liveinteract.chatroom.chatroom.f_.b> dVar) {
            com.bytedance.android.live.liveinteract.chatroom.chatroom.f_.b bVar;
            BaseTalkInviteListContract.b access$getMView$p;
            if (dVar == null || (bVar = (com.bytedance.android.live.liveinteract.chatroom.chatroom.f_.b) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.live.liveinteract.chatroom.chatroom.f_.b.class, "com.byted.broadcast.lite")) == null || (access$getMView$p = BaseTalkInviteListPresenter.access$getMView$p(BaseTalkInviteListPresenter.this)) == null) {
                return;
            }
            access$getMView$p.onFetchOnlineFriendsSuccess(bVar);
        }
    }

    /* compiled from: BaseTalkInviteListPresenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkInviteListPresenter$fetchOnlineFriends$1$2"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.j$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class f<T> implements Consumer<Throwable> {
        f() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            BaseTalkInviteListContract.b access$getMView$p = BaseTalkInviteListPresenter.access$getMView$p(BaseTalkInviteListPresenter.this);
            l.b(th, "it");
            access$getMView$p.onFailed(th);
        }
    }

    /* compiled from: BaseTalkInviteListPresenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/chatroom/interact/model/LinkInviteResult;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.j$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class g<T> implements Consumer<com.bytedance.android.live.network.response.d<o>> {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.bytedance.android.live.liveinteract.plantform.model.d f4732b;

        g(com.bytedance.android.live.liveinteract.plantform.model.d dVar) {
            this.f4732b = dVar;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<o> dVar) {
            String inviteeTypeString = BaseTalkInviteListPresenter.this.getInviteeTypeString(this.f4732b.t);
            String arrays = Arrays.toString(this.f4732b.s);
            BaseTalkInviteListContract.b access$getMView$p = BaseTalkInviteListPresenter.access$getMView$p(BaseTalkInviteListPresenter.this);
            if (access$getMView$p != null) {
                User a2 = this.f4732b.a();
                l.b(a2, "userInfo.user");
                l.b(arrays, "recommendReason");
                access$getMView$p.onInviteFriendSuccess(a2, inviteeTypeString, arrays);
            }
        }
    }

    /* compiled from: BaseTalkInviteListPresenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.j$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class h<T> implements Consumer<Throwable> {
        h() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            BaseTalkInviteListContract.b access$getMView$p = BaseTalkInviteListPresenter.access$getMView$p(BaseTalkInviteListPresenter.this);
            l.b(access$getMView$p, "mView");
            com.bytedance.android.live.core.utils.o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(access$getMView$p.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), th);
        }
    }

    public static final /* synthetic */ BaseTalkInviteListContract.b access$getMView$p(BaseTalkInviteListPresenter baseTalkInviteListPresenter) {
        return (BaseTalkInviteListContract.b) ZeusTransformUtils.preCheckCast(baseTalkInviteListPresenter.mView, BaseTalkInviteListContract.b.class, "com.byted.broadcast.lite");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseTalkInviteListPresenter(Room room, BaseTalkInviteListContract.b bVar) {
        super(bVar);
        l.d(bVar, "view");
        this.room = room;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteListContract.a
    public void showShareDialog(int type, Activity activity) {
        com.bytedance.android.livesdk.user.f user;
        com.bytedance.android.live.base.model.user.h a2;
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        l.d(activity2, "activity");
        ShareParams.Builder buildUponRoom = ShareParams.buildUponRoom(this.room);
        com.bytedance.android.live.user.IUserService bVar = (com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite");
        if (bVar == null || (user = bVar.user()) == null || (a2 = user.a()) == null) {
            return;
        }
        l.b(a2, "ServiceManager.getServic…                ?: return");
        buildUponRoom.setUserId(a2.getId());
        buildUponRoom.setAnchor(true);
        buildUponRoom.setShareScene(ShareScene.LIVE);
        ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).share().a(activity2, buildUponRoom.build(), (IShareCallback) ZeusTransformUtils.preCheckCast(new i(type), IShareCallback.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: BaseTalkInviteListPresenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0016¨\u0006\u000e"}, d2 = {"com/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkInviteListPresenter$showShareDialog$1", "Lcom/bytedance/android/livehostapi/business/depend/share/IShareCallback;", "interceptReportAction", "", "shareParams", "Lcom/bytedance/android/livehostapi/business/depend/share/ShareParams;", "onFail", "", "throwable", "", "onSuccess", "platform", "", "shareType", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.j$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class i implements IShareCallback {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f4735b;

        public boolean interceptReportAction(ShareParams shareParams) {
            l.d(shareParams, "shareParams");
            return false;
        }

        public void onFail(Throwable throwable) {
            l.d(throwable, "throwable");
        }

        i(int i) {
            this.f4735b = i;
        }

        public void onSuccess(String platform, String shareType) {
            l.d(platform, "platform");
            l.d(shareType, "shareType");
            HashMap hashMap = new HashMap();
            if (BaseTalkInviteListPresenter.this.getTalkType() == 0) {
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("live_type", "voice_live");
            } else {
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("live_type", "video_live");
            }
            if (this.f4735b == 0) {
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("event_page", "apply_message_panel");
            } else {
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("event_page", "invite_connection_panel");
            }
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String a2 = l.a("from_room_id", com.bytedance.android.livesdk.log.h.a().a(s.class));
            kotlin.jvm.internal.l.b(a2, "Mob.getValue(\n          …                        )");
            map.put("from_room_id", a2);
            com.bytedance.android.livesdk.log.h.a().a("livesdk_share", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{j.a()});
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteListContract.a
    public void fetchInviteList(boolean isAnchorOrAdmin) {
        Room room = this.room;
        if (room != null) {
            ((ac) ZeusTransformUtils.preCheckCast(((LinkAnchorApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkAnchorApi.class), LinkAnchorApi.class, "com.byted.broadcast.lite")).getInviteList(room.getId(), isAnchorOrAdmin ? (byte) 3 : (byte) 2).as((SingleConverter) ZeusTransformUtils.preCheckCast(autoDisposeWithTransformer(), SingleConverter.class, "com.byted.broadcast.lite")), ac.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new a(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new b(), Consumer.class, "com.byted.broadcast.lite"));
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteListContract.a
    public void inviteAudience(com.bytedance.android.live.liveinteract.plantform.model.d dVar, int i2) {
        kotlin.jvm.internal.l.d(dVar, "userInfo");
        Room room = this.room;
        if (room != null) {
            LinkAudienceApi linkAudienceApi = (LinkAudienceApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkAudienceApi.class), LinkAudienceApi.class, "com.byted.broadcast.lite");
            long id = room.getId();
            User a2 = dVar.a();
            kotlin.jvm.internal.l.b(a2, "userInfo.user");
            ((y) ZeusTransformUtils.preCheckCast(linkAudienceApi.invite(id, a2.getSecUid(), i2).as((ObservableConverter) ZeusTransformUtils.preCheckCast(autoDisposeWithTransformer(), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new g(dVar), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new h(), Consumer.class, "com.byted.broadcast.lite"));
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteListContract.a
    public void inviteFriend(com.bytedance.android.live.liveinteract.plantform.model.d dVar) {
        kotlin.jvm.internal.l.d(dVar, "userInfo");
        BaseTalkInviteListContract.b bVar = (BaseTalkInviteListContract.b) ZeusTransformUtils.preCheckCast(this.mView, BaseTalkInviteListContract.b.class, "com.byted.broadcast.lite");
        if (bVar != null) {
            User a2 = dVar.a();
            kotlin.jvm.internal.l.b(a2, "userInfo.user");
            bVar.onInviteFriendSuccess(a2, "", "");
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteListContract.a
    public void fetchList() {
        Room room = this.room;
        if (room != null) {
            ((ac) ZeusTransformUtils.preCheckCast(((LinkAnchorApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkAnchorApi.class), LinkAnchorApi.class, "com.byted.broadcast.lite")).getAllList(room.getId(), room.getOwnerUserId(), 1, 1, false).as((SingleConverter) ZeusTransformUtils.preCheckCast(autoDisposeWithTransformer(), SingleConverter.class, "com.byted.broadcast.lite")), ac.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new c(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new d(), Consumer.class, "com.byted.broadcast.lite"));
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteListContract.a
    public void fetchOnlineFriends() {
        if (this.room != null) {
            ((y) ZeusTransformUtils.preCheckCast(((LinkAnchorApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkAnchorApi.class), LinkAnchorApi.class, "com.byted.broadcast.lite")).getAnchorFriends(10L).as((ObservableConverter) ZeusTransformUtils.preCheckCast(autoDisposeWithTransformer(), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new e(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new f(), Consumer.class, "com.byted.broadcast.lite"));
        }
    }
}

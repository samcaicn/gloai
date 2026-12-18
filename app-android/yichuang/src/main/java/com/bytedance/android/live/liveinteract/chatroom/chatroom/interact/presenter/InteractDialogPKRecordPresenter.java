package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.InteractDialogPkRecordContract;
import com.bytedance.android.live.liveinteract.plantform.a.j;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.core.BaseLinkOutListener;
import com.bytedance.android.live.liveinteract.plantform.core.ILinkOutListener;
import com.bytedance.android.live.liveinteract.plantform.core.LinkOutManager;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.livesdk.chatroom.g_.a_.i;
import com.bytedance.android.livesdk.chatroom.g_.a_.o;
import com.bytedance.android.livesdkapi.depend.model.live.BaseUserInfo;
import com.bytedance.android.livesdkapi.depend.model.live.BattleRecord;
import com.bytedance.android.livesdkapi.depend.model.live.BattleUserInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableConverter;
import io.reactivex.functions.Consumer;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: InteractDialogPKRecordPresenter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J \u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J \u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\nH\u0016J\b\u0010\u001a\u001a\u00020\u000eH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/presenter/InteractDialogPKRecordPresenter;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/contract/InteractDialogPkRecordContract$Presenter;", "view", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/contract/InteractDialogPkRecordContract$View;", "(Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/contract/InteractDialogPkRecordContract$View;)V", "baseLinkOutListener", "Lcom/bytedance/android/live/liveinteract/plantform/core/BaseLinkOutListener;", "mCount", "", "mHasMoreQueryResult", "", "mInvitation", "mOffset", "continueQueryPKRecords", "", "detach", "invite", "roomId", "", "inviteType", "battleRecord", "Lcom/bytedance/android/livesdkapi/depend/model/live/BattleRecord;", "queryPKRecords", "offset", "count", "isNew", "reset", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class InteractDialogPKRecordPresenter extends InteractDialogPkRecordContract.b {

    /* renamed from: a, reason: collision with root package name */
    private int f5052a;

    /* renamed from: b, reason: collision with root package name */
    private int f5053b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f5054c;
    private boolean d;
    private final e e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InteractDialogPKRecordPresenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/chatroom/interact/model/BattleRecordsResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.f$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b<T> implements Consumer<d<i>> {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f5057b;

        b(int i) {
            this.f5057b = i;
        }

        public /* synthetic */ void accept(Object obj) {
            a((d) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite"));
        }

        public final void a(d<i> dVar) {
            i iVar;
            InteractDialogPKRecordPresenter interactDialogPKRecordPresenter = InteractDialogPKRecordPresenter.this;
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast((dVar == null || (iVar = (i) ZeusTransformUtils.preCheckCast(dVar.data, i.class, "com.byted.broadcast.lite")) == null) ? null : iVar.c, CharSequence.class, "com.byted.broadcast.lite");
            interactDialogPKRecordPresenter.f5054c = charSequence == null || charSequence.length() == 0;
            InteractDialogPKRecordPresenter.this.f5052a += this.f5057b;
            InteractDialogPkRecordContract.c b2 = InteractDialogPKRecordPresenter.b(InteractDialogPKRecordPresenter.this);
            if (b2 != null) {
                b2.a((i) ZeusTransformUtils.preCheckCast(dVar.data, i.class, "com.byted.broadcast.lite"));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InteractDialogPKRecordPresenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "throwable", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.f$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c<T> implements Consumer<Throwable> {
        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            InteractDialogPKRecordPresenter.this.logThrowable(th);
            InteractDialogPkRecordContract.c b2 = InteractDialogPKRecordPresenter.b(InteractDialogPKRecordPresenter.this);
            if (b2 != null) {
                b2.a(th);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractDialogPKRecordPresenter(InteractDialogPkRecordContract.c cVar) {
        super(cVar);
        t h;
        l.d(cVar, "view");
        this.f5053b = 20;
        this.f5054c = true;
        e eVar = (e) ZeusTransformUtils.preCheckCast(new a(), e.class, "com.byted.broadcast.lite");
        this.e = eVar;
        j a2 = j.e.a();
        if (a2 == null || (h = a2.h()) == null) {
            return;
        }
        h.a((m) ZeusTransformUtils.preCheckCast(eVar, m.class, "com.byted.broadcast.lite"));
    }

    public static final /* synthetic */ InteractDialogPkRecordContract.c b(InteractDialogPKRecordPresenter interactDialogPKRecordPresenter) {
        return (InteractDialogPkRecordContract.c) ZeusTransformUtils.preCheckCast(interactDialogPKRecordPresenter.mView, InteractDialogPkRecordContract.c.class, "com.byted.broadcast.lite");
    }

    /* compiled from: InteractDialogPKRecordPresenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J(\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\u000f"}, d2 = {"com/bytedance/android/live/liveinteract/chatroom/chatroom/interact/presenter/InteractDialogPKRecordPresenter$baseLinkOutListener$1", "Lcom/bytedance/android/live/liveinteract/plantform/core/BaseLinkOutListener;", "onInviteFailed", "", "throwable", "", "startTime", "", "onInviteSuccess", "targetRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "inviteResult", "Lcom/bytedance/android/livesdk/chatroom/interact/model/LinkInviteResult;", "inviteType", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.f$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a extends e {
        a() {
        }

        public void a(Room room, o oVar, int i, long j) {
            l.d(room, "targetRoom");
            l.d(oVar, "inviteResult");
            InteractDialogPkRecordContract.c b2 = InteractDialogPKRecordPresenter.b(InteractDialogPKRecordPresenter.this);
            if (b2 != null) {
                b2.b();
            }
            InteractDialogPKRecordPresenter.this.d = false;
        }

        public void b(Throwable th, long j) {
            InteractDialogPKRecordPresenter.this.logThrowable(th);
            InteractDialogPkRecordContract.c b2 = InteractDialogPKRecordPresenter.b(InteractDialogPKRecordPresenter.this);
            if (b2 != null) {
                b2.b(th);
            }
            InteractDialogPKRecordPresenter.this.d = false;
        }
    }

    public void detach() {
        t h;
        super.detach();
        j a2 = j.e.a();
        if (a2 == null || (h = a2.h()) == null) {
            return;
        }
        h.b((m) ZeusTransformUtils.preCheckCast(this.e, m.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.InteractDialogPkRecordContract.b
    public void a(int i, int i2, boolean z) {
        if (z) {
            this.f5052a = 0;
            this.f5053b = i2;
            this.f5054c = true;
        }
        if (this.f5054c) {
            ((y) ZeusTransformUtils.preCheckCast(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).getBattleRecords(i, i2).as((ObservableConverter) ZeusTransformUtils.preCheckCast(autoDisposeWithTransformer(), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new b(i2), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new c(), Consumer.class, "com.byted.broadcast.lite"));
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.InteractDialogPkRecordContract.b
    public void a(long j, int i, BattleRecord battleRecord) {
        t h;
        String str;
        BaseUserInfo baseUserInfo;
        String str2;
        BaseUserInfo baseUserInfo2;
        l.d(battleRecord, "battleRecord");
        if (this.d) {
            return;
        }
        this.d = true;
        j a2 = j.e.a();
        if (a2 == null || (h = a2.h()) == null) {
            return;
        }
        long j2 = battleRecord.rivalLivingRoomId;
        String str3 = battleRecord.rivalOpenId;
        String str4 = "";
        String str5 = str3 != null ? str3 : "";
        Room room = battleRecord.rivalLivingRoom;
        if (room == null) {
            room = new Room();
            BattleUserInfo battleUserInfo = battleRecord.battleUserInfo;
            if (battleUserInfo == null || (baseUserInfo2 = battleUserInfo.userInfo) == null || (str = baseUserInfo2.userId) == null) {
                str = "";
            }
            room.setOwnerUserId(str);
            room.setId(battleRecord.rivalLivingRoomId);
            User user = new User();
            user.setSecUid(battleRecord.rivalOpenId);
            BattleUserInfo battleUserInfo2 = battleRecord.battleUserInfo;
            if (battleUserInfo2 != null && (baseUserInfo = battleUserInfo2.userInfo) != null && (str2 = baseUserInfo.userId) != null) {
                str4 = str2;
            }
            user.setId(str4);
            room.setOwner(user);
        }
        Room room2 = room;
        com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.bp;
        l.b(cVar, "LivePluginProperties.LIVE_INTERACT_PK_THEME");
        String str6 = (String) ZeusTransformUtils.preCheckCast(cVar.getValue(), String.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.ao.c cVar2 = com.bytedance.android.livesdk.ao.b.bj;
        l.b(cVar2, "LivePluginProperties.LIVE_INTERACT_PK_DURATION");
        Object value = cVar2.getValue();
        l.b(value, "LivePluginProperties.LIV…NTERACT_PK_DURATION.value");
        h.a(j, j2, i, 0, str5, room2, str6, ((Number) ZeusTransformUtils.preCheckCast(value, Number.class, "com.byted.broadcast.lite")).intValue(), 0);
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.InteractDialogPkRecordContract.b
    public void b() {
        a(this.f5052a, this.f5053b, false);
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.InteractDialogPkRecordContract.b
    public void a() {
        this.f5054c = true;
        this.f5052a = 0;
    }
}

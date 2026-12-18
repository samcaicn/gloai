package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.rxutils.autodispose.ac;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.api.LinkPKApi;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.InteractDialogPkPrecisionMatchContract;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.livesdk.chatroom.g_.a_.g;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.SingleConverter;
import io.reactivex.functions.Consumer;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: InteractDialogPkPrecisionMatchPresenter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J,\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0016¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/presenter/InteractDialogPkPrecisionMatchPresenter;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/contract/InteractDialogPkPrecisionMatchContract$Presenter;", "view", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/contract/InteractDialogPkPrecisionMatchContract$View;", "(Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/contract/InteractDialogPkPrecisionMatchContract$View;)V", "getPrecisionMatchSetting", "", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "updatePrecisionMatchSetting", "effectField", "", "map", "", "", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.k, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class InteractDialogPkPrecisionMatchPresenter extends InteractDialogPkPrecisionMatchContract.a {

    /* compiled from: InteractDialogPkPrecisionMatchPresenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/chatroom/interact/model/AnchorBattleSettings;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.k$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a<T> implements Consumer<d<com.bytedance.android.livesdk.chatroom.g_.a_.a>> {
        a() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((d) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite"));
        }

        public final void a(d<com.bytedance.android.livesdk.chatroom.g_.a_.a> dVar) {
            com.bytedance.android.livesdk.chatroom.g_.a_.a aVar;
            g gVar;
            InteractDialogPkPrecisionMatchContract.b a2;
            if (dVar == null || (aVar = (com.bytedance.android.livesdk.chatroom.g_.a_.a) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.chatroom.g_.a_.a.class, "com.byted.broadcast.lite")) == null || (gVar = aVar.b) == null || (a2 = InteractDialogPkPrecisionMatchPresenter.a(InteractDialogPkPrecisionMatchPresenter.this)) == null) {
                return;
            }
            a2.a(gVar);
        }
    }

    /* compiled from: InteractDialogPkPrecisionMatchPresenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.k$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b<T> implements Consumer<Throwable> {
        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            InteractDialogPkPrecisionMatchPresenter.this.logThrowable(th);
            InteractDialogPkPrecisionMatchContract.b a2 = InteractDialogPkPrecisionMatchPresenter.a(InteractDialogPkPrecisionMatchPresenter.this);
            if (a2 != null) {
                a2.a(th);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractDialogPkPrecisionMatchPresenter(InteractDialogPkPrecisionMatchContract.b bVar) {
        super(bVar);
        l.d(bVar, "view");
    }

    public static final /* synthetic */ InteractDialogPkPrecisionMatchContract.b a(InteractDialogPkPrecisionMatchPresenter interactDialogPkPrecisionMatchPresenter) {
        return (InteractDialogPkPrecisionMatchContract.b) ZeusTransformUtils.preCheckCast(interactDialogPkPrecisionMatchPresenter.mView, InteractDialogPkPrecisionMatchContract.b.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.InteractDialogPkPrecisionMatchContract.a
    public void a(Room room) {
        l.d(room, "room");
        LinkPKApi linkPKApi = (LinkPKApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkPKApi.class), LinkPKApi.class, "com.byted.broadcast.lite");
        long id = room.getId();
        User owner = room.getOwner();
        l.b(owner, "room.owner");
        String secUid = owner.getSecUid();
        User owner2 = room.getOwner();
        l.b(owner2, "room.owner");
        ((ac) ZeusTransformUtils.preCheckCast(linkPKApi.getAnchorBattleSetting(id, secUid, owner2.getId(), 1).as((SingleConverter) ZeusTransformUtils.preCheckCast(autoDisposeWithTransformer(), SingleConverter.class, "com.byted.broadcast.lite")), ac.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new a(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new b(), Consumer.class, "com.byted.broadcast.lite"));
    }
}

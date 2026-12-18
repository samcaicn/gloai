package com.bytedance.android.live.liveinteract.chatroom.chatroom.list;

import com.bytedance.android.live.core.rxutils.autodispose.ac;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteSearchContract;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAnchorApi;
import com.bytedance.android.live.liveinteract.plantform.model.i;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.SingleConverter;
import io.reactivex.functions.Consumer;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: BaseTalkInviteSearchPresenter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b&\u0018\u00002\u00020\u0001B\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkInviteSearchPresenter;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkInviteSearchContract$Presenter;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "view", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkInviteSearchContract$View;", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkInviteSearchContract$View;)V", "search", "", "input", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteSearchPresenter, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class BaseTalkInviteSearchPresenter extends BaseTalkInviteSearchContract.a {
    private final Room room;

    /* compiled from: BaseTalkInviteSearchPresenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/live/liveinteract/plantform/model/PlayerInfoListData;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.m$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a<T> implements Consumer<d<i>> {
        a() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((d) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite"));
        }

        public final void a(d<i> dVar) {
            i iVar;
            BaseTalkInviteSearchContract.b access$getMView$p = BaseTalkInviteSearchPresenter.access$getMView$p(BaseTalkInviteSearchPresenter.this);
            if (access$getMView$p != null) {
                access$getMView$p.onSearchSuccess((dVar == null || (iVar = (i) ZeusTransformUtils.preCheckCast(dVar.data, i.class, "com.byted.broadcast.lite")) == null) ? null : iVar.a);
            }
        }
    }

    /* compiled from: BaseTalkInviteSearchPresenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.m$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b<T> implements Consumer<Throwable> {
        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            BaseTalkInviteSearchContract.b access$getMView$p = BaseTalkInviteSearchPresenter.access$getMView$p(BaseTalkInviteSearchPresenter.this);
            if (access$getMView$p != null) {
                access$getMView$p.onSearchFailed(th);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseTalkInviteSearchPresenter(Room room, BaseTalkInviteSearchContract.b bVar) {
        super(bVar);
        l.d(bVar, "view");
        this.room = room;
    }

    public static final /* synthetic */ BaseTalkInviteSearchContract.b access$getMView$p(BaseTalkInviteSearchPresenter baseTalkInviteSearchPresenter) {
        return (BaseTalkInviteSearchContract.b) ZeusTransformUtils.preCheckCast(baseTalkInviteSearchPresenter.mView, BaseTalkInviteSearchContract.b.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteSearchContract.a
    public void search(String input) {
        l.d(input, "input");
        LinkAnchorApi linkAnchorApi = (LinkAnchorApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkAnchorApi.class), LinkAnchorApi.class, "com.byted.broadcast.lite");
        Room room = this.room;
        ((ac) ZeusTransformUtils.preCheckCast(linkAnchorApi.searchInvite(room != null ? room.getId() : 0L, input).as((SingleConverter) ZeusTransformUtils.preCheckCast(autoDisposeWithTransformer(), SingleConverter.class, "com.byted.broadcast.lite")), ac.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new a(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new b(), Consumer.class, "com.byted.broadcast.lite"));
    }
}

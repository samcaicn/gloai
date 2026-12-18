package com.bytedance.android.live.liveinteract.multianchor.presenter;

import androidx.lifecycle.Observer;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.DataCenterCommonFields;
import com.bytedance.android.live.core.utils.l;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.livesdk.chatroom.presenter.n;
import com.bytedance.android.livesdk.chatroom.viewmodule.j;
import com.bytedance.android.livesdk.message.model.ch;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerEnterContent;
import com.bytedance.ies.sdk.widgets.d;
import com.ss.ugc.live.b.a.c_.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableConverter;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.m;

/* compiled from: MultiAnchorControlPresenter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\b\u0012\u0004\u0012\u00020\u00050\u0004B\r\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0012\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\u001c\u001a\u00020\u001aH\u0016J\u000e\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001fJ\u0012\u0010 \u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010!\u001a\u00020\u001a2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\b\u0010$\u001a\u00020\u001aH\u0002R\"\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\b¨\u0006%"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/presenter/MultiAnchorControlPresenter;", "Lcom/bytedance/android/livesdk/chatroom/presenter/WidgetPresenter;", "Lcom/bytedance/android/live/liveinteract/multianchor/presenter/IMultiAnchorControlView;", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "mRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "dataHolder", "Lcom/bytedance/android/live/linkpk/LinkCrossRoomDataHolder;", "kotlin.jvm.PlatformType", "getDataHolder", "()Lcom/bytedance/android/live/linkpk/LinkCrossRoomDataHolder;", "setDataHolder", "(Lcom/bytedance/android/live/linkpk/LinkCrossRoomDataHolder;)V", "mIsAnchor", "", "getMIsAnchor", "()Z", "mIsAnchor$delegate", "Lkotlin/Lazy;", "getMRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "setMRoom", "attachView", "", "t", "detachView", "finish", "reqSrc", "", "onChanged", "onMessage", "message", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "onRoomSync", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.multianchor.h.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class MultiAnchorControlPresenter extends n<IMultiAnchorControlView> implements Observer<d>, g {

    /* renamed from: a, reason: collision with root package name */
    private com.bytedance.android.live.linkpk.c f5684a;

    /* renamed from: b, reason: collision with root package name */
    private final kotlin.g f5685b;
    private Room e;

    private final boolean a() {
        return ((Boolean) ZeusTransformUtils.preCheckCast(this.f5685b.a(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }

    /* compiled from: MultiAnchorControlPresenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.h.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a<T> implements Consumer<com.bytedance.android.live.network.response.d<Void>> {
        a() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<Void> dVar) {
            IMultiAnchorControlView iMultiAnchorControlView = (IMultiAnchorControlView) ZeusTransformUtils.preCheckCast(MultiAnchorControlPresenter.this.getViewInterface(), IMultiAnchorControlView.class, "com.byted.broadcast.lite");
            if (iMultiAnchorControlView != null) {
                iMultiAnchorControlView.h();
            }
        }
    }

    /* compiled from: MultiAnchorControlPresenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.h.e$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b<T> implements Consumer<Throwable> {
        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            IMultiAnchorControlView iMultiAnchorControlView = (IMultiAnchorControlView) ZeusTransformUtils.preCheckCast(MultiAnchorControlPresenter.this.getViewInterface(), IMultiAnchorControlView.class, "com.byted.broadcast.lite");
            if (iMultiAnchorControlView != null) {
                iMultiAnchorControlView.h();
            }
        }
    }

    /* compiled from: MultiAnchorControlPresenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.h.e$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c extends m implements Function0<Boolean> {
        c() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            return Boolean.valueOf(a());
        }

        public final boolean a() {
            DataCenterCommonFields a2;
            com.bytedance.ies.sdk.widgets.a aVar = MultiAnchorControlPresenter.this.c;
            if (aVar == null || (a2 = l.a(aVar)) == null) {
                return false;
            }
            return a2.getIsAnchor();
        }
    }

    public MultiAnchorControlPresenter(Room room) {
        kotlin.jvm.internal.l.d(room, "mRoom");
        this.e = room;
        this.f5684a = com.bytedance.android.live.linkpk.c.h();
        this.f5685b = h.a((Function0) ZeusTransformUtils.preCheckCast(new c(), Function0.class, "com.byted.broadcast.lite"));
    }

    public /* synthetic */ void a(j jVar) {
        a((IMultiAnchorControlView) ZeusTransformUtils.preCheckCast((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, "com.byted.broadcast.lite"), IMultiAnchorControlView.class, "com.byted.broadcast.lite"));
    }

    public /* synthetic */ void attachView(com.bytedance.ies.a.a aVar) {
        a((IMultiAnchorControlView) ZeusTransformUtils.preCheckCast((com.bytedance.ies.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.ies.a.a.class, "com.byted.broadcast.lite"), IMultiAnchorControlView.class, "com.byted.broadcast.lite"));
    }

    @Override // androidx.lifecycle.Observer
    public /* synthetic */ void onChanged(d dVar) {
        a((d) ZeusTransformUtils.preCheckCast(dVar, d.class, "com.byted.broadcast.lite"));
    }

    public void a(IMultiAnchorControlView iMultiAnchorControlView) {
        super.a((j) ZeusTransformUtils.preCheckCast((IMultiAnchorControlView) ZeusTransformUtils.wrapperContextForParams(iMultiAnchorControlView, IMultiAnchorControlView.class, "com.byted.broadcast.lite"), j.class, "com.byted.broadcast.lite"));
        com.bytedance.ies.sdk.widgets.a aVar = this.c;
        if (aVar != null) {
            aVar.a("data_interact_update_room_done", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        }
        com.ss.ugc.live.b.a.c_.d dVar = this.d;
        if (dVar != null) {
            dVar.a(MessageType.LINKER.getIntType(), (g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"));
        }
        c();
    }

    public void detachView() {
        super.detachView();
        com.bytedance.ies.sdk.widgets.a aVar = this.c;
        if (aVar != null) {
            aVar.a((Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        }
    }

    private final void c() {
        Long l;
        Map map = this.e.linkMap;
        if (map == null || !map.containsKey(String.valueOf(7)) || (l = (Long) ZeusTransformUtils.preCheckCast(map.get(String.valueOf(7)), Long.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        long longValue = ((Number) ZeusTransformUtils.preCheckCast(l, Number.class, "com.byted.broadcast.lite")).longValue();
        com.bytedance.android.live.core.b_.a.c("ttlive_anchor_link", "loadMultiAnchorWidget, channelId=" + longValue);
        com.bytedance.android.live.linkpk.c.h().f4368c = longValue;
        ((IMultiAnchorControlView) ZeusTransformUtils.preCheckCast(getViewInterface(), IMultiAnchorControlView.class, "com.byted.broadcast.lite")).g();
    }

    public final void a(String str) {
        kotlin.jvm.internal.l.d(str, "reqSrc");
        ((y) ZeusTransformUtils.preCheckCast(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).finishV3(this.f5684a.f4368c, 0, 7, str).as((ObservableConverter) ZeusTransformUtils.preCheckCast(r(), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new a(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new b(), Consumer.class, "com.byted.broadcast.lite"));
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        List list;
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(bVar2, ch.class) && ((ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite")).c == 7 && ((ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite")).a == 6 && !a()) {
            com.bytedance.android.live.linkpk.c.h().f4368c = ((ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite")).b;
            IMultiAnchorControlView iMultiAnchorControlView = (IMultiAnchorControlView) ZeusTransformUtils.preCheckCast(getViewInterface(), IMultiAnchorControlView.class, "com.byted.broadcast.lite");
            if (iMultiAnchorControlView != null) {
                iMultiAnchorControlView.g();
            }
            LinkerEnterContent linkerEnterContent = ((ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite")).h;
            Integer valueOf = (linkerEnterContent == null || (list = linkerEnterContent.mLinkUsers) == null) ? null : Integer.valueOf(list.size());
            HashMap hashMap = new HashMap();
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("connection_type", "anchor");
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("anchor_connect_status", String.valueOf(valueOf));
            com.bytedance.android.livesdk.log.h a2 = com.bytedance.android.livesdk.log.h.a();
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            com.bytedance.android.live.linkpk.c h = com.bytedance.android.live.linkpk.c.h();
            kotlin.jvm.internal.l.b(h, "LinkCrossRoomDataHolder.inst()");
            a2.a("livesdk_connection_transform", map, new Object[]{h.l(), Room.class});
        }
    }

    public void a(d dVar) {
        Room room;
        String a2 = dVar != null ? dVar.a() : null;
        if (a2 != null && a2.hashCode() == 826318596 && a2.equals("data_interact_update_room_done") && (room = (Room) ZeusTransformUtils.preCheckCast(dVar.b(), Room.class, "com.byted.broadcast.lite")) != null) {
            kotlin.jvm.internal.l.b(room, "it");
            this.e = room;
            c();
        }
    }
}

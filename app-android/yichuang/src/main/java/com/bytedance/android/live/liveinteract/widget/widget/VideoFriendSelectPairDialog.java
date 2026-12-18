package com.bytedance.android.live.liveinteract.widget.widget;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAnchorApi;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.widget.widget.SelectPairRankAdapter;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.rank.model.e;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableTransformer;
import io.reactivex.SingleTransformer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.w;

/* compiled from: VideoFriendSelectPairDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002:\u0001,B%\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\b\u0010\"\u001a\u00020#H\u0016J\u0012\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'H\u0014J\b\u0010(\u001a\u00020%H\u0016J\u0012\u0010)\u001a\u00020%2\b\u0010*\u001a\u0004\u0018\u00010+H\u0016R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006-"}, d2 = {"Lcom/bytedance/android/live/liveinteract/widget/widget/VideoFriendSelectPairDialog;", "Lcom/bytedance/android/livesdk/widget/CommonBottomDialog;", "Lcom/bytedance/android/live/liveinteract/widget/widget/SelectPairRankAdapter$SelectPairRankItemViewHolder$CallBack;", "context", "Landroid/content/Context;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "pairUser", "Lcom/bytedance/android/live/liveinteract/plantform/model/PairUser;", "mCallBack", "Lcom/bytedance/android/live/liveinteract/widget/widget/VideoFriendSelectPairDialog$CallBack;", "(Landroid/content/Context;Lcom/bytedance/ies/sdk/widgets/DataCenter;Lcom/bytedance/android/live/liveinteract/plantform/model/PairUser;Lcom/bytedance/android/live/liveinteract/widget/widget/VideoFriendSelectPairDialog$CallBack;)V", "adapter", "Lcom/bytedance/android/live/liveinteract/widget/widget/SelectPairRankAdapter;", "getAdapter", "()Lcom/bytedance/android/live/liveinteract/widget/widget/SelectPairRankAdapter;", "setAdapter", "(Lcom/bytedance/android/live/liveinteract/widget/widget/SelectPairRankAdapter;)V", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "getDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "setDataCenter", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "getMCallBack", "()Lcom/bytedance/android/live/liveinteract/widget/widget/VideoFriendSelectPairDialog$CallBack;", "setMCallBack", "(Lcom/bytedance/android/live/liveinteract/widget/widget/VideoFriendSelectPairDialog$CallBack;)V", "mGuestId", "", "getPairUser", "()Lcom/bytedance/android/live/liveinteract/plantform/model/PairUser;", "setPairUser", "(Lcom/bytedance/android/live/liveinteract/plantform/model/PairUser;)V", "getLayoutId", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onDetachedFromWindow", "onSelectRankItem", "user", "Lcom/bytedance/android/live/base/model/user/User;", "CallBack", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.widget.widget.q, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class VideoFriendSelectPairDialog extends com.bytedance.android.livesdk.widget.CommonBottomDialog implements SelectPairRankAdapter.a.InterfaceC0009a {
    private CompositeDisposable a;
    private SelectPairRankAdapter b;
    private String c;
    private com.bytedance.ies.sdk.widgets.a d;
    private com.bytedance.android.live.liveinteract.plantform.model.h e;
    private a f;

    /* compiled from: VideoFriendSelectPairDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/liveinteract/widget/widget/VideoFriendSelectPairDialog$CallBack;", "", "onUpdatePairSuccess", "", "users", "", "Lcom/bytedance/android/live/liveinteract/plantform/model/PairUser;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.q$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        void a(List<com.bytedance.android.live.liveinteract.plantform.model.h> list);
    }

    /* compiled from: VideoFriendSelectPairDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006¨\u0006\u0007"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/rank/model/LinkerRankListResponse;", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/live/liveinteract/widget/widget/VideoFriendSelectPairDialog$onCreate$3$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.q$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Consumer<com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.rank.model.e>> {
        final /* synthetic */ Room b;

        b(Room room) {
            this.b = room;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.rank.model.e> dVar) {
            com.bytedance.android.livesdk.rank.model.e eVar;
            List<? extends e.a> list;
            if (dVar == null || (eVar = (com.bytedance.android.livesdk.rank.model.e) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.rank.model.e.class, "com.byted.broadcast.lite")) == null || (list = eVar.a) == null) {
                return;
            }
            if (list.size() >= 100) {
                list.removeAll((Collection) ZeusTransformUtils.preCheckCast(list.subList(99, list.size()), Collection.class, "com.byted.broadcast.lite"));
            }
            VideoFriendSelectPairDialog.this.getB().a(list);
            VideoFriendSelectPairDialog.this.getB().notifyDataSetChanged();
        }
    }

    /* compiled from: VideoFriendSelectPairDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.q$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d<T> implements Consumer<Throwable> {
        public static final d a = new d();

        d() {
        }

        public final void a(Throwable th) {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: VideoFriendSelectPairDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/live/liveinteract/plantform/model/ListPairUsersData;", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/live/liveinteract/widget/widget/VideoFriendSelectPairDialog$onSelectRankItem$2$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.q$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e<T> implements Consumer<com.bytedance.android.live.network.response.d<com.bytedance.android.live.liveinteract.plantform.model.e>> {
        final /* synthetic */ w.d b;

        e(w.d dVar) {
            this.b = dVar;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<com.bytedance.android.live.liveinteract.plantform.model.e> dVar) {
            a f = VideoFriendSelectPairDialog.this.getF();
            List<com.bytedance.android.live.liveinteract.plantform.model.h> list = ((com.bytedance.android.live.liveinteract.plantform.model.e) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.live.liveinteract.plantform.model.e.class, "com.byted.broadcast.lite")).a;
            kotlin.jvm.internal.l.b(list, "it.data.users");
            glide.a(list);
            VideoFriendSelectPairDialog.this.dismiss();
        }
    }

    /* compiled from: VideoFriendSelectPairDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "throwable", "", "accept", "com/bytedance/android/live/liveinteract/widget/widget/VideoFriendSelectPairDialog$onSelectRankItem$2$2"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.q$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f<T> implements Consumer<Throwable> {
        final /* synthetic */ w.d b;

        f(w.d dVar) {
            this.b = dVar;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            kotlin.jvm.internal.l.d(th, "throwable");
            com.bytedance.android.live.core.utils.o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(VideoFriendSelectPairDialog.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), th);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public VideoFriendSelectPairDialog(android.content.Context r3, com.bytedance.ies.sdk.widgets.a r4, com.bytedance.android.live.liveinteract.plantform.model.h r5, com.bytedance.android.live.liveinteract.widget.widget.VideoFriendSelectPairDialog.a r6) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<com.bytedance.android.live.liveinteract.widget.widget.q$a> r0 = com.bytedance.android.live.liveinteract.widget.widget.VideoFriendSelectPairDialog.a.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            com.bytedance.android.live.liveinteract.widget.widget.q$a r6 = (com.bytedance.android.live.liveinteract.widget.widget.VideoFriendSelectPairDialog.a) r6
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "dataCenter"
            kotlin.jvm.internal.l.d(r4, r0)
            java.lang.String r0 = "pairUser"
            kotlin.jvm.internal.l.d(r5, r0)
            java.lang.String r0 = "mCallBack"
            kotlin.jvm.internal.l.d(r6, r0)
            r2.<init>(r3)
            r2.d = r4
            r2.e = r5
            r2.f = r6
            io.reactivex.disposables.CompositeDisposable r4 = new io.reactivex.disposables.CompositeDisposable
            r4.<init>()
            r2.a = r4
            com.bytedance.android.live.liveinteract.widget.widget.o r4 = new com.bytedance.android.live.liveinteract.widget.widget.o
            java.lang.Class<com.bytedance.android.live.liveinteract.widget.widget.o$a$a> r5 = com.bytedance.android.live.liveinteract.widget.widget.SelectPairRankAdapter.a.InterfaceC0009a.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r5, r1)
            com.bytedance.android.live.liveinteract.widget.widget.o$a$a r5 = (com.bytedance.android.live.liveinteract.widget.widget.SelectPairRankAdapter.a.InterfaceC0009a) r5
            r4.<init>(r3, r5)
            r2.b = r4
            java.lang.String r3 = ""
            r2.c = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.widget.widget.VideoFriendSelectPairDialog.<init>(android.content.Context, com.bytedance.ies.sdk.widgets.a, com.bytedance.android.live.liveinteract.plantform.model.h, com.bytedance.android.live.liveinteract.widget.widget.q$a):void");
    }

    /* renamed from: b, reason: from getter */
    public final a getF() {
        return this.f;
    }

    /* renamed from: a, reason: from getter */
    public final SelectPairRankAdapter getB() {
        return this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle savedInstanceState) {
        String str;
        User a2;
        String secUid;
        com.bytedance.live.datacontext.IMutableNonNull<Room> a3;
        User a4;
        com.bytedance.android.live.liveinteract.plantform.model.d dVar;
        User a5;
        String id;
        super.onCreate(savedInstanceState);
        setCanceledOnTouchOutside(true);
        ((FrameLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_iv_back, "id", "ttlive_iv_back")), FrameLayout.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new c(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        com.bytedance.android.live.liveinteract.plantform.model.h hVar = this.e;
        if (hVar != null && (dVar = hVar.a) != null && (a5 = dVar.a()) != null && (id = a5.getId()) != null) {
            this.c = id;
        }
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_select_pair_title, "id", "tv_select_pair_title")), TextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(textView, "tv_select_pair_title");
        int mapRes = ZeusTransformUtils.mapRes(R.string.ttlive_live_video_friend_select_pair_title, "string", "ttlive_live_video_friend_select_pair_title");
        Object[] objArr = new Object[1];
        com.bytedance.android.live.liveinteract.plantform.model.d dVar2 = this.e.a;
        if (dVar2 == null || (a4 = dVar2.a()) == null || (str = a4.getNickName()) == null) {
            str = "";
        }
        objArr[0] = str;
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(mapRes, objArr), CharSequence.class, "com.byted.broadcast.lite"));
        RecyclerView recyclerView = (RecyclerView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.rv_pair_guest_rank, "id", "rv_pair_guest_rank")), RecyclerView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(recyclerView, "rv_pair_guest_rank");
        recyclerView.setAdapter((RecyclerView.Adapter) ZeusTransformUtils.preCheckCast(this.b, RecyclerView.Adapter.class, "com.byted.broadcast.lite"));
        RecyclerView recyclerView2 = (RecyclerView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.rv_pair_guest_rank, "id", "rv_pair_guest_rank")), RecyclerView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(recyclerView2, "rv_pair_guest_rank");
        recyclerView2.setLayoutManager((RecyclerView.LayoutManager) ZeusTransformUtils.preCheckCast(new LinearLayoutManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 1, false), RecyclerView.LayoutManager.class, "com.byted.broadcast.lite"));
        RoomContext a6 = RoomContext.a.a(RoomContext.b, null, 0L, 3, null);
        Room room = (a6 == null || (a3 = a6.a()) == null) ? null : (Room) ZeusTransformUtils.preCheckCast(a3.a(), Room.class, "com.byted.broadcast.lite");
        if (room != null) {
            LinkApi linkApi = (LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite");
            long id2 = room.getId();
            User owner = room.getOwner();
            kotlin.jvm.internal.l.b(owner, "room.owner");
            String secUid2 = owner.getSecUid();
            com.bytedance.android.live.liveinteract.plantform.model.d dVar3 = this.e.a;
            Disposable subscribe = linkApi.getLinkerRankList(id2, secUid2, (dVar3 == null || (a2 = dVar3.a()) == null || (secUid = a2.getSecUid()) == null) ? "" : secUid, 8).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(room), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(d.a, Consumer.class, "com.byted.broadcast.lite"));
            if (subscribe != null) {
                this.a.add(subscribe);
            }
        }
    }

    /* compiled from: VideoFriendSelectPairDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.q$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            VideoFriendSelectPairDialog.this.dismiss();
        }
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_video_friend_select_pair, "layout", "ttlive_dialog_video_friend_select_pair");
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.dispose();
    }

    @Override // com.bytedance.android.live.liveinteract.widget.widget.SelectPairRankAdapter.a.InterfaceC0009a
    public void a(User user) {
        com.bytedance.live.datacontext.IMutableNonNull<Room> a2;
        String id;
        w.d dVar = new w.d();
        dVar.a = "";
        if (user != null && (id = user.getId()) != null) {
            dVar.a = id;
        }
        RoomContext a3 = RoomContext.a.a(RoomContext.b, null, 0L, 3, null);
        Room room = (a3 == null || (a2 = a3.a()) == null) ? null : (Room) ZeusTransformUtils.preCheckCast(a2.a(), Room.class, "com.byted.broadcast.lite");
        if (room != null) {
            this.a.add(((LinkAnchorApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkAnchorApi.class), LinkAnchorApi.class, "com.byted.broadcast.lite")).updatePairUser(room.getId(), this.c, (String) ZeusTransformUtils.preCheckCast(dVar.a, String.class, "com.byted.broadcast.lite")).compose((SingleTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), SingleTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new e(dVar), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new f(dVar), Consumer.class, "com.byted.broadcast.lite")));
        }
    }
}

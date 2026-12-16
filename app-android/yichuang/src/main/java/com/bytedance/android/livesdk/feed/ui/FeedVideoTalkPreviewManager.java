package com.bytedance.android.livesdk.feed.ui;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.liveinteract.plantform.model.i;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.feed.adapter.FeedVideoTalkRoomWindowAdapter;
import com.bytedance.android.livesdk.feed.api.FeedLinkApi;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Lists;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.SingleTransformer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: FeedVideoTalkPreviewManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0015\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010J\u0016\u0010\u0016\u001a\u00020\u000e2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/livesdk/feed/ui/FeedVideoTalkPreviewManager;", "Landroid/view/View$OnAttachStateChangeListener;", "mRlv", "Landroidx/recyclerview/widget/RecyclerView;", "mContainer", "Landroid/widget/FrameLayout;", "(Landroid/support/v7/widget/RecyclerView;Landroid/widget/FrameLayout;)V", "isFetching", "", "mAdapter", "Lcom/bytedance/android/livesdk/feed/adapter/FeedVideoTalkRoomWindowAdapter;", "mCompositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "bindRoom", "", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "onViewAttachedToWindow", v.a, "Landroid/view/View;", "onViewDetachedFromWindow", "showVideoTalkList", "updateList", "list", "", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "Companion", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.feed.ui.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class FeedVideoTalkPreviewManager implements View.OnAttachStateChangeListener {
    public static final a a = new a(null);
    private final CompositeDisposable b;
    private final FeedVideoTalkRoomWindowAdapter c;
    private boolean d;
    private final RecyclerView e;
    private final FrameLayout f;

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View v) {
        l.d(v, v.a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FeedVideoTalkPreviewManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/live/liveinteract/plantform/model/PlayerInfoListData;", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.ui.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T> implements Consumer<com.bytedance.android.live.network.response.d<i>> {
        final /* synthetic */ Room b;

        b(Room room) {
            this.b = room;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<i> dVar) {
            List<com.bytedance.android.live.liveinteract.plantform.model.d> list;
            FeedVideoTalkPreviewManager.this.d = false;
            if (dVar == null || dVar.data == null) {
                return;
            }
            this.b.setCachedListPlayerInfoData((i) ZeusTransformUtils.preCheckCast(dVar.data, i.class, "com.byted.broadcast.lite"));
            i iVar = (i) ZeusTransformUtils.preCheckCast(dVar.data, i.class, "com.byted.broadcast.lite");
            if (iVar == null || (list = iVar.a) == null) {
                return;
            }
            FeedVideoTalkPreviewManager.a(FeedVideoTalkPreviewManager.this, list);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FeedVideoTalkPreviewManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "throwable", "", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.ui.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c<T> implements Consumer<Throwable> {
        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            FeedVideoTalkPreviewManager.this.d = false;
        }
    }

    public FeedVideoTalkPreviewManager(RecyclerView recyclerView, FrameLayout frameLayout) {
        l.d(recyclerView, "mRlv");
        this.e = recyclerView;
        this.f = frameLayout;
        this.b = new CompositeDisposable();
        recyclerView.addOnAttachStateChangeListener((View.OnAttachStateChangeListener) ZeusTransformUtils.preCheckCast(this, View.OnAttachStateChangeListener.class, "com.byted.broadcast.lite"));
        this.c = new FeedVideoTalkRoomWindowAdapter();
    }

    public static final /* synthetic */ void a(FeedVideoTalkPreviewManager feedVideoTalkPreviewManager, List list) {
        feedVideoTalkPreviewManager.a((List<? extends com.bytedance.android.live.liveinteract.plantform.model.d>) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: FeedVideoTalkPreviewManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/feed/ui/FeedVideoTalkPreviewManager$Companion;", "", "()V", "SIZE", "", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.ui.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public final void a(Room room) {
        if (room == null) {
            return;
        }
        RecyclerView recyclerView = this.e;
        recyclerView.setLayoutManager((RecyclerView.LayoutManager) ZeusTransformUtils.preCheckCast(new LinearLayoutManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(recyclerView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), RecyclerView.LayoutManager.class, "com.byted.broadcast.lite"));
        this.e.setAdapter((RecyclerView.Adapter) ZeusTransformUtils.preCheckCast(this.c, RecyclerView.Adapter.class, "com.byted.broadcast.lite"));
        b(room);
    }

    public final void b(Room room) {
        if (room == null) {
            return;
        }
        if (room.getCachedListPlayerInfoData() != null && !Lists.isEmpty(room.getCachedListPlayerInfoData().a)) {
            List<com.bytedance.android.live.liveinteract.plantform.model.d> list = room.getCachedListPlayerInfoData().a;
            l.b(list, "room.cachedListPlayerInfoData.mPlayerInfo");
            a(list);
        } else {
            if (this.d) {
                return;
            }
            this.d = true;
            this.b.add(((FeedLinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(FeedLinkApi.class), FeedLinkApi.class, "com.byted.broadcast.lite")).getList(room.getId(), room.getOwnerUserId(), 2, 0).compose((SingleTransformer) ZeusTransformUtils.preCheckCast(j.a(), SingleTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(room), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new c(), Consumer.class, "com.byted.broadcast.lite")));
        }
    }

    private final void a(List<? extends com.bytedance.android.live.liveinteract.plantform.model.d> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        FrameLayout frameLayout = this.f;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        ArrayList<com.bytedance.android.live.liveinteract.plantform.model.d> arrayList = new ArrayList<>(6);
        for (int i = 0; i < 6; i++) {
            arrayList.add(new com.bytedance.android.live.liveinteract.plantform.model.d());
        }
        if (Lists.isEmpty(list2)) {
            this.c.a(arrayList);
        } else {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                com.bytedance.android.live.liveinteract.plantform.model.d dVar = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
                if (dVar.c > 0 && dVar.c <= arrayList.size()) {
                    arrayList.set(dVar.c - 1, dVar);
                }
            }
            this.c.a(arrayList);
        }
        this.c.notifyDataSetChanged();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v) {
        l.d(v, v.a);
        this.b.dispose();
    }
}

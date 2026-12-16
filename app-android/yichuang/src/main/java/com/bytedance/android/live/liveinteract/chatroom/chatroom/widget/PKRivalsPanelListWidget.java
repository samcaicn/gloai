package com.bytedance.android.live.liveinteract.chatroom.chatroom.widget;

import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.f;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter.g;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.PkInviteListMonitor;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewbinder.PKRivalsSearchFootViewBinder;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewbinder.PKRivalsSearchViewBinder;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livesdk.chatroom.model.interact.i;
import com.bytedance.android.livesdk.chatroom.model.interact.n;
import com.bytedance.android.livesdk.chatroom.ui.SSLinearLayoutManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: PKRivalsPanelListWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0002\u0018\u0000 %2\u00020\u00012\u00020\u0002:\u0001%B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002J\u0012\u0010\u0015\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u001f\u0010\u0018\u001a\u00020\u00122\u0010\u0010\u0019\u001a\f\u0012\u0006\b\u0001\u0012\u00020\b\u0018\u00010\u001aH\u0017¢\u0006\u0002\u0010\u001bJ\u001a\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u001f\u0010\u001e\u001a\u00020\u00122\u0010\u0010\u0019\u001a\f\u0012\u0006\b\u0001\u0012\u00020\b\u0018\u00010\u001aH\u0016¢\u0006\u0002\u0010\u001bJ\u0018\u0010\u001f\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u0010H\u0002J\b\u0010\"\u001a\u00020\u0012H\u0016J\u0018\u0010#\u001a\b\u0012\u0004\u0012\u00020\b0$2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/widget/PKRivalsPanelListWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/contract/InteractDialogPKSearchContract$InviteListener;", "mPresenter", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/presenter/InteractDialogPKSearchPresenter;", "(Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/presenter/InteractDialogPKSearchPresenter;)V", "list", "Ljava/util/LinkedList;", "", "mAdapter", "Lme/drakeet/multitype/MultiTypeAdapter;", "mInviteListMonitor", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/utils/PkInviteListMonitor;", "mListView", "Landroidx/recyclerview/widget/RecyclerView;", "getLayoutId", "", "handleSearchedRivalsListChanged", "", "searchedData", "Lcom/bytedance/android/livesdk/chatroom/model/interact/ListRivalsSearchData;", "onCancel", "searchAnchorInfo", "Lcom/bytedance/android/livesdk/chatroom/model/interact/RivalsSearchAnchorInfo;", "onInit", "args", "", "([Ljava/lang/Object;)V", "onInvite", "inviteType", "onLoad", "onScroll", "rv", "state", "onUnload", "updateAdapterItemList", "", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class PKRivalsPanelListWidget extends LiveRecyclableWidget implements f.a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f5275a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private RecyclerView f5276b;

    /* renamed from: c, reason: collision with root package name */
    private PkInviteListMonitor f5277c;
    private me.a.a.e d;
    private LinkedList<Object> e;
    private final g f;

    /* compiled from: PKRivalsPanelListWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c<T> implements Observer<Boolean> {
        c() {
        }

        @Override // androidx.lifecycle.Observer
        public /* synthetic */ void onChanged(Boolean bool) {
            a((Boolean) ZeusTransformUtils.preCheckCast(bool, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            if (bool == null) {
                l.a();
            }
            l.b(bool, "it!!");
            if (bool.booleanValue()) {
                PKRivalsPanelListWidget.a(PKRivalsPanelListWidget.this).clear();
                PKRivalsPanelListWidget.b(PKRivalsPanelListWidget.this).scrollToPosition(0);
            }
        }
    }

    /* compiled from: PKRivalsPanelListWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "searchedData", "Lcom/bytedance/android/livesdk/chatroom/model/interact/ListRivalsSearchData;", "onChanged"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class d<T> implements Observer<i> {
        d() {
        }

        @Override // androidx.lifecycle.Observer
        public /* synthetic */ void onChanged(i iVar) {
            a((i) ZeusTransformUtils.preCheckCast(iVar, i.class, "com.byted.broadcast.lite"));
        }

        public final void a(i iVar) {
            PKRivalsPanelListWidget.this.a(iVar);
        }
    }

    /* compiled from: PKRivalsPanelListWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class e<T> implements Observer<Boolean> {
        e() {
        }

        @Override // androidx.lifecycle.Observer
        public /* synthetic */ void onChanged(Boolean bool) {
            a((Boolean) ZeusTransformUtils.preCheckCast(bool, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            if (bool == null) {
                l.a();
            }
            if (bool.booleanValue() && !PKRivalsPanelListWidget.a(PKRivalsPanelListWidget.this).isEmpty() && ZeusTransformUtils.instanceOf(((List) ZeusTransformUtils.preCheckCast(PKRivalsPanelListWidget.a(PKRivalsPanelListWidget.this), List.class, "com.byted.broadcast.lite")).get(PKRivalsPanelListWidget.a(PKRivalsPanelListWidget.this).size() - 1), PKRivalsSearchFootViewBinder.a.class)) {
                PKRivalsPanelListWidget.a(PKRivalsPanelListWidget.this).removeLast();
            }
        }
    }

    public static final /* synthetic */ LinkedList a(PKRivalsPanelListWidget pKRivalsPanelListWidget) {
        LinkedList<Object> linkedList = pKRivalsPanelListWidget.e;
        if (linkedList == null) {
            l.c("list");
        }
        return linkedList;
    }

    public static final /* synthetic */ RecyclerView b(PKRivalsPanelListWidget pKRivalsPanelListWidget) {
        RecyclerView recyclerView = pKRivalsPanelListWidget.f5276b;
        if (recyclerView == null) {
            l.c("mListView");
        }
        return recyclerView;
    }

    public PKRivalsPanelListWidget(g gVar) {
        l.d(gVar, "mPresenter");
        this.f = gVar;
    }

    /* compiled from: PKRivalsPanelListWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/widget/PKRivalsPanelListWidget$Companion;", "", "()V", "TYPE_LOAD_MORE", "", "TYPE_NO_MORE", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.f.a
    public void a(int i, n nVar) {
        IService a2 = com.bytedance.android.live.m.e.a(m.class);
        l.b(a2, "ServiceManager.getServic…IRoomService::class.java)");
        Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(a2, m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (currentRoom != null && com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.b.a(2, i, currentRoom.getOwnerUserId(), 0) && com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.b.a(currentRoom.getOwnerUserId(), 2, i)) {
            com.bytedance.android.live.linkpk.c.h().g = i;
            this.f.a(currentRoom.getId(), i, nVar);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.f.a
    public void a(n nVar) {
        this.f.a(nVar);
        this.dataCenter.a("data_pk_match_state", 0);
    }

    public void a(Object[] objArr) {
        View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.list, "id", "list"));
        l.b(findViewById, "findViewById(R.id.list)");
        this.f5276b = (RecyclerView) ZeusTransformUtils.preCheckCast(findViewById, RecyclerView.class, "com.byted.broadcast.lite");
        this.f5277c = new PkInviteListMonitor();
        this.d = new me.a.a.e();
        this.e = new LinkedList<>();
        me.a.a.e eVar = this.d;
        if (eVar == null) {
            l.c("mAdapter");
        }
        PkInviteListMonitor pkInviteListMonitor = this.f5277c;
        if (pkInviteListMonitor == null) {
            l.c("mInviteListMonitor");
        }
        f.a aVar = (f.a) ZeusTransformUtils.preCheckCast(this, f.a.class, "com.byted.broadcast.lite");
        com.bytedance.ies.sdk.widgets.a aVar2 = this.dataCenter;
        l.b(aVar2, "dataCenter");
        eVar.a(n.class, (me.a.a.c) ZeusTransformUtils.preCheckCast(new PKRivalsSearchViewBinder(pkInviteListMonitor, aVar, aVar2), me.a.a.c.class, "com.byted.broadcast.lite"));
        me.a.a.e eVar2 = this.d;
        if (eVar2 == null) {
            l.c("mAdapter");
        }
        eVar2.a(PKRivalsSearchFootViewBinder.a.class, (me.a.a.c) ZeusTransformUtils.preCheckCast(new PKRivalsSearchFootViewBinder(), me.a.a.c.class, "com.byted.broadcast.lite"));
        RecyclerView recyclerView = this.f5276b;
        if (recyclerView == null) {
            l.c("mListView");
        }
        me.a.a.e eVar3 = this.d;
        if (eVar3 == null) {
            l.c("mAdapter");
        }
        recyclerView.setAdapter((RecyclerView.Adapter) ZeusTransformUtils.preCheckCast(eVar3, RecyclerView.Adapter.class, "com.byted.broadcast.lite"));
        RecyclerView recyclerView2 = this.f5276b;
        if (recyclerView2 == null) {
            l.c("mListView");
        }
        recyclerView2.setLayoutManager((RecyclerView.LayoutManager) ZeusTransformUtils.preCheckCast(new SSLinearLayoutManager(this.context, 1, false), RecyclerView.LayoutManager.class, "com.byted.broadcast.lite"));
        RecyclerView recyclerView3 = this.f5276b;
        if (recyclerView3 == null) {
            l.c("mListView");
        }
        recyclerView3.setItemViewCacheSize(8);
        RecyclerView recyclerView4 = this.f5276b;
        if (recyclerView4 == null) {
            l.c("mListView");
        }
        recyclerView4.setItemAnimator((RecyclerView.ItemAnimator) ZeusTransformUtils.preCheckCast((Object) null, RecyclerView.ItemAnimator.class, "com.byted.broadcast.lite"));
        RecyclerView recyclerView5 = this.f5276b;
        if (recyclerView5 == null) {
            l.c("mListView");
        }
        recyclerView5.addOnScrollListener((RecyclerView.OnScrollListener) ZeusTransformUtils.preCheckCast(new b(), RecyclerView.OnScrollListener.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: PKRivalsPanelListWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/live/liveinteract/chatroom/chatroom/widget/PKRivalsPanelListWidget$onInit$1", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "onScrollStateChanged", "", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "newState", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b extends RecyclerView.OnScrollListener {
        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            l.d(recyclerView, "recyclerView");
            PKRivalsPanelListWidget.this.a(recyclerView, newState);
            super.onScrollStateChanged(recyclerView, newState);
        }
    }

    public void b(Object[] objArr) {
        this.f.e.observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new c(), Observer.class, "com.byted.broadcast.lite"));
        this.f.f5061c.observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new d(), Observer.class, "com.byted.broadcast.lite"));
        this.f.f.observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new e(), Observer.class, "com.byted.broadcast.lite"));
    }

    public void a_() {
        this.f.a((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"));
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_layout_pk_rivals_panel_list, "layout", "ttlive_layout_pk_rivals_panel_list");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(i iVar) {
        if (iVar != null) {
            me.a.a.e eVar = this.d;
            if (eVar == null) {
                l.c("mAdapter");
            }
            eVar.a(b(iVar));
            me.a.a.e eVar2 = this.d;
            if (eVar2 == null) {
                l.c("mAdapter");
            }
            eVar2.notifyDataSetChanged();
        }
    }

    private final List<Object> b(i iVar) {
        PKRivalsSearchFootViewBinder.a aVar = new PKRivalsSearchFootViewBinder.a();
        if (iVar == null) {
            LinkedList<Object> linkedList = this.e;
            if (linkedList == null) {
                l.c("list");
            }
            return (List) ZeusTransformUtils.preCheckCast(linkedList, List.class, "com.byted.broadcast.lite");
        }
        LinkedList<Object> linkedList2 = this.e;
        if (linkedList2 == null) {
            l.c("list");
        }
        linkedList2.addAll((Collection) ZeusTransformUtils.preCheckCast(iVar.a(), Collection.class, "com.byted.broadcast.lite"));
        if (!iVar.b()) {
            aVar.a(1);
            LinkedList<Object> linkedList3 = this.e;
            if (linkedList3 == null) {
                l.c("list");
            }
            linkedList3.add(aVar);
        } else {
            aVar.a(0);
            LinkedList<Object> linkedList4 = this.e;
            if (linkedList4 == null) {
                l.c("list");
            }
            linkedList4.add(aVar);
        }
        LinkedList<Object> linkedList5 = this.e;
        if (linkedList5 == null) {
            l.c("list");
        }
        return (List) ZeusTransformUtils.preCheckCast(linkedList5, List.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 0) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager == null) {
                throw new u("null cannot be cast to non-null type android.support.v7.widget.LinearLayoutManager");
            }
            if (((LinearLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, LinearLayoutManager.class, "com.byted.broadcast.lite")).findLastVisibleItemPosition() >= r2.getItemCount() - 1) {
                this.f.a();
            }
        }
    }
}

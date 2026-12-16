package com.bytedance.android.live.liveinteract.chatroom.chatroom.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.linkpk.UserListInviteType;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.f;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter.g;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.PkInviteListMonitor;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.recyclerview.ExposeRecyclerView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.recyclerview.OnItemExposeListener;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewbinder.PKRivalsRankViewBinder;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewholder.h;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livesdk.chatroom.g.a.j;
import com.bytedance.android.livesdk.chatroom.g.a.n;
import com.bytedance.android.livesdk.chatroom.ui.SSLinearLayoutManager;
import com.bytedance.android.livesdk.u.c.i;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import me.a.a.e;

/* compiled from: PKRivalsSearchRankListView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 <2\u00020\u00012\u00020\u0002:\u0001<B\u0011\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005B\u001b\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bB#\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\b\u0010!\u001a\u00020\"H\u0002J\u0006\u0010#\u001a\u00020\"J\u0012\u0010$\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\u001a\u0010'\u001a\u00020\"2\u0006\u0010(\u001a\u00020\n2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J \u0010)\u001a\u00020\"2\u0006\u0010*\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\nH\u0002J\"\u0010-\u001a\u00020\"2\u0006\u0010.\u001a\u00020\n2\u0006\u0010/\u001a\u00020\u000f2\b\u00100\u001a\u0004\u0018\u00010\u0013H\u0002J\u000e\u00101\u001a\u00020\"2\u0006\u0010/\u001a\u00020\u000fJ\u0018\u00102\u001a\u00020\"2\u0006\u00103\u001a\u00020\u001d2\u0006\u0010.\u001a\u00020\nH\u0014J\u001e\u00104\u001a\u00020\"2\u0006\u00105\u001a\u00020\u00112\u0006\u00106\u001a\u00020\u00152\u0006\u00107\u001a\u00020 J\u0010\u00108\u001a\u00020\"2\b\u00100\u001a\u0004\u0018\u00010\u0013J\u0016\u00109\u001a\b\u0012\u0004\u0012\u00020;0:2\u0006\u00100\u001a\u00020\u0013H\u0002R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082.¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/widget/PKRivalsSearchRankListView;", "Landroid/widget/FrameLayout;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/contract/InteractDialogPKSearchContract$InviteRankRivalListener;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mAdapter", "Lme/drakeet/multitype/MultiTypeAdapter;", "mContentsReady", "", "mDataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "mGroupRivals", "Lcom/bytedance/android/livesdk/chatroom/interact/model/GroupRivals;", "mGroupType", "Lcom/bytedance/android/livesdk/chatroom/interact/model/GroupRivals$GroupType;", "mHasExposed", "mInviteListMonitor", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/utils/PkInviteListMonitor;", "mIsSelected", "mListView", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/utils/recyclerview/ExposeRecyclerView;", "mOutOfRankListView", "Landroid/view/View;", "mPageContentVisible", "mPresenter", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/presenter/InteractDialogPKSearchPresenter;", "checkContentVisible", "", "init", "onCancelRankRival", "battleRival", "Lcom/bytedance/android/livesdk/chatroom/interact/model/BattleRival;", "onInviteRankRival", "inviteType", "onItemExpose", "item", "logicalVisible", "position", "onPageContentVisibilityChanged", "visibility", "isSelected", "groupRivals", "onSelected", "onVisibilityChanged", "changedView", "setParam", "dataCenter", "groupType", "presenter", "update", "updateAdapterItemList", "", "", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class PKRivalsSearchRankListView extends FrameLayout implements f.b {

    /* renamed from: a, reason: collision with root package name */
    public static final a f5307a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private View f5308b;

    /* renamed from: c, reason: collision with root package name */
    private ExposeRecyclerView f5309c;
    private PkInviteListMonitor d;
    private e e;
    private com.bytedance.ies.sdk.widgets.a f;
    private g g;
    private n.a h;
    private boolean i;
    private boolean j;
    private n k;
    private boolean l;
    private boolean m;
    private HashMap n;

    public View a(int i) {
        if (this.n == null) {
            this.n = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.n.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.n.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* compiled from: PKRivalsSearchRankListView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/widget/PKRivalsSearchRankListView$Companion;", "", "()V", "HOURLY_RANK_GLOBAL", "", "HOURLY_RANK_REGION", "POPULARITY_RANK", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public PKRivalsSearchRankListView(Context context, AttributeSet attributeSet) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"));
        a();
    }

    public final void a() {
        ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_pk_search_rank_list, "layout", "ttlive_view_pk_search_rank_list"), (ViewGroup) ZeusTransformUtils.preCheckCast(this, ViewGroup.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.out_of_rank_list_view, "id", "out_of_rank_list_view"));
        l.b(findViewById, "findViewById(R.id.out_of_rank_list_view)");
        this.f5308b = findViewById;
        View findViewById2 = findViewById(ZeusTransformUtils.mapRes(R.id.rank_list, "id", "rank_list"));
        l.b(findViewById2, "findViewById(R.id.rank_list)");
        ExposeRecyclerView exposeRecyclerView = (ExposeRecyclerView) ZeusTransformUtils.preCheckCast(findViewById2, ExposeRecyclerView.class, "com.byted.broadcast.lite");
        this.f5309c = exposeRecyclerView;
        if (exposeRecyclerView == null) {
            l.c("mListView");
        }
        exposeRecyclerView.setLayoutManager((RecyclerView.LayoutManager) ZeusTransformUtils.preCheckCast(new SSLinearLayoutManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 1, false), RecyclerView.LayoutManager.class, "com.byted.broadcast.lite"));
        ExposeRecyclerView exposeRecyclerView2 = this.f5309c;
        if (exposeRecyclerView2 == null) {
            l.c("mListView");
        }
        exposeRecyclerView2.setRecyclerItemExposeListener((OnItemExposeListener) ZeusTransformUtils.preCheckCast(new b(), OnItemExposeListener.class, "com.byted.broadcast.lite"));
        this.e = new e();
    }

    /* compiled from: PKRivalsSearchRankListView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"com/bytedance/android/live/liveinteract/chatroom/chatroom/widget/PKRivalsSearchRankListView$init$1", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/utils/recyclerview/OnItemExposeListener;", "onItemViewVisible", "", "item", "Landroid/view/View;", "visible", "", "position", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b implements OnItemExposeListener {
        b() {
        }

        @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.recyclerview.OnItemExposeListener
        public void a(View view, boolean z, int i) {
            l.d(view, "item");
            PKRivalsSearchRankListView.this.a(view, z, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(View view, boolean z, int i) {
        ExposeRecyclerView exposeRecyclerView = this.f5309c;
        if (exposeRecyclerView == null) {
            l.c("mListView");
        }
        RecyclerView.ViewHolder childViewHolder = exposeRecyclerView.getChildViewHolder(view);
        if (ZeusTransformUtils.instanceOf(childViewHolder, h.class)) {
            ((h) ZeusTransformUtils.preCheckCast(childViewHolder, h.class, "com.byted.broadcast.lite")).a(z && this.i);
        }
    }

    public final void a(com.bytedance.ies.sdk.widgets.a aVar, n.a aVar2, g gVar) {
        CharSequence charSequence;
        l.d(aVar, "dataCenter");
        l.d(aVar2, "groupType");
        l.d(gVar, "presenter");
        this.f = aVar;
        this.h = aVar2;
        this.g = gVar;
        this.d = new PkInviteListMonitor();
        e eVar = this.e;
        if (eVar == null) {
            l.c("mAdapter");
        }
        PkInviteListMonitor pkInviteListMonitor = this.d;
        if (pkInviteListMonitor == null) {
            l.c("mInviteListMonitor");
        }
        f.b bVar = (f.b) ZeusTransformUtils.preCheckCast(this, f.b.class, "com.byted.broadcast.lite");
        com.bytedance.ies.sdk.widgets.a aVar3 = this.f;
        if (aVar3 == null) {
            l.c("mDataCenter");
        }
        eVar.a(PKRivalsRankViewBinder.a.class, (me.a.a.c) ZeusTransformUtils.preCheckCast(new PKRivalsRankViewBinder(pkInviteListMonitor, bVar, aVar3), me.a.a.c.class, "com.byted.broadcast.lite"));
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.out_of_rank_list_hint_phase2, "id", "out_of_rank_list_hint_phase2")), TextView.class, "com.byted.broadcast.lite");
        if (textView != null) {
            n.a aVar4 = this.h;
            if (aVar4 != null) {
                int i = c.f5345a[aVar4.ordinal()];
                if (i == 1) {
                    charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_out_of_popularity_rank_list_hint_phase2, "string", "ttlive_interact_pk_out_of_popularity_rank_list_hint_phase2")), CharSequence.class, "com.byted.broadcast.lite");
                } else if (i == 2) {
                    charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_out_of_hourly_rank_list_hint_phase2, "string", "ttlive_interact_pk_out_of_hourly_rank_list_hint_phase2")), CharSequence.class, "com.byted.broadcast.lite");
                }
                textView.setText(charSequence);
            }
            charSequence = (CharSequence) ZeusTransformUtils.preCheckCast("", CharSequence.class, "com.byted.broadcast.lite");
            textView.setText(charSequence);
        }
        ExposeRecyclerView exposeRecyclerView = this.f5309c;
        if (exposeRecyclerView == null) {
            l.c("mListView");
        }
        e eVar2 = this.e;
        if (eVar2 == null) {
            l.c("mAdapter");
        }
        exposeRecyclerView.setAdapter((RecyclerView.Adapter) ZeusTransformUtils.preCheckCast(eVar2, RecyclerView.Adapter.class, "com.byted.broadcast.lite"));
    }

    @Override // android.view.View
    public void onVisibilityChanged(View changedView, int visibility) {
        l.d(changedView, "changedView");
        super.onVisibilityChanged(changedView, visibility);
        b();
    }

    public final void a(boolean z) {
        this.j = z;
        b();
    }

    private final void b() {
        a(getVisibility(), this.j, this.k);
        ExposeRecyclerView exposeRecyclerView = this.f5309c;
        if (exposeRecyclerView == null) {
            l.c("mListView");
        }
        exposeRecyclerView.a(this.i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0053, code lost:
    
        if (r7 != 2) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void a(int r10, boolean r11, com.bytedance.android.livesdk.chatroom.g.a.n r12) {
        /*
            Method dump skipped, instructions count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.chatroom.chatroom.widget.PKRivalsSearchRankListView.a(int, boolean, com.bytedance.android.livesdk.chatroom.g.a.n):void");
    }

    public final void update(n nVar) {
        this.l = true;
        this.m = false;
        this.k = nVar;
        b();
        if ((nVar != null ? nVar.b : null) == null || nVar.b.isEmpty()) {
            LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.out_of_rank_list_view, "id", "out_of_rank_list_view")), LinearLayout.class, "com.byted.broadcast.lite");
            l.b(linearLayout, "out_of_rank_list_view");
            linearLayout.setVisibility(0);
            ExposeRecyclerView exposeRecyclerView = (ExposeRecyclerView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.rank_list, "id", "rank_list")), ExposeRecyclerView.class, "com.byted.broadcast.lite");
            l.b(exposeRecyclerView, "rank_list");
            exposeRecyclerView.setVisibility(8);
            return;
        }
        LinearLayout linearLayout2 = (LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.out_of_rank_list_view, "id", "out_of_rank_list_view")), LinearLayout.class, "com.byted.broadcast.lite");
        l.b(linearLayout2, "out_of_rank_list_view");
        linearLayout2.setVisibility(8);
        ExposeRecyclerView exposeRecyclerView2 = (ExposeRecyclerView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.rank_list, "id", "rank_list")), ExposeRecyclerView.class, "com.byted.broadcast.lite");
        l.b(exposeRecyclerView2, "rank_list");
        exposeRecyclerView2.setVisibility(0);
        e eVar = this.e;
        if (eVar == null) {
            l.c("mAdapter");
        }
        eVar.a(a(nVar));
        e eVar2 = this.e;
        if (eVar2 == null) {
            l.c("mAdapter");
        }
        eVar2.notifyDataSetChanged();
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0061, code lost:
    
        if (r1.equals("popularity_rank") != false) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.List<java.lang.Object> a(com.bytedance.android.livesdk.chatroom.g.a.n r8) {
        /*
            r7 = this;
            java.lang.Long r0 = r8.a
            long r0 = r0.longValue()
            int r1 = (int) r0
            com.bytedance.android.livesdk.chatroom.g.a.n$a r0 = com.bytedance.android.livesdk.chatroom.g.a.n.a.f
            int r0 = r0.ordinal()
            r2 = 10
            r3 = 6
            if (r1 != r0) goto L15
            r0 = 10
            goto L1c
        L15:
            com.bytedance.android.livesdk.chatroom.g.a.n$a r0 = com.bytedance.android.livesdk.chatroom.g.a.n.a.d
            int r0 = r0.ordinal()
            r0 = 6
        L1c:
            java.lang.String r1 = r8.e
            java.lang.Class<java.lang.CharSequence> r4 = java.lang.CharSequence.class
            java.lang.String r5 = "com.byted.broadcast.lite"
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r4, r5)
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L66
            java.lang.String r1 = r8.e
            if (r1 != 0) goto L33
            goto L64
        L33:
            int r4 = r1.hashCode()
            r6 = -351423754(0xffffffffeb0db2f6, float:-1.7130366E26)
            if (r4 == r6) goto L5b
            r2 = 641745480(0x26404248, float:6.670321E-16)
            if (r4 == r2) goto L51
            r2 = 949970329(0x389f6599, float:7.600635E-5)
            if (r4 == r2) goto L47
            goto L64
        L47:
            java.lang.String r2 = "hourly_rank_region"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L64
            r2 = 7
            goto L65
        L51:
            java.lang.String r2 = "hourly_rank_global"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L64
            r2 = 6
            goto L65
        L5b:
            java.lang.String r3 = "popularity_rank"
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L64
            goto L65
        L64:
            r2 = r0
        L65:
            r0 = r2
        L66:
            java.util.LinkedList r1 = new java.util.LinkedList
            r1.<init>()
            java.lang.Class<java.util.List> r2 = java.util.List.class
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r2, r5)
            java.util.List r1 = (java.util.List) r1
            java.util.List r8 = r8.b
            if (r8 == 0) goto L9c
            java.util.Iterator r8 = r8.iterator()
        L7b:
            boolean r2 = r8.hasNext()
            if (r2 == 0) goto L9c
            java.lang.Object r2 = r8.next()
            java.lang.Class<com.bytedance.android.livesdk.chatroom.g.a.j> r3 = com.bytedance.android.livesdk.chatroom.g.a.j.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r3, r5)
            com.bytedance.android.livesdk.chatroom.g.a.j r2 = (com.bytedance.android.livesdk.chatroom.g.a.j) r2
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.h.i$a r3 = new com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.h.i$a
            r3.<init>()
            r3.a(r0)
            r3.a(r2)
            r1.add(r3)
            goto L7b
        L9c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.chatroom.chatroom.widget.PKRivalsSearchRankListView.a(com.bytedance.android.livesdk.chatroom.g.a.n):java.util.List");
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.f.b
    public void a(int i, j jVar) {
        IService a2 = com.bytedance.android.live.m.e.a(m.class);
        l.b(a2, "ServiceManager.getServic…IRoomService::class.java)");
        Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(a2, m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (currentRoom != null && com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.b.a(2, i, currentRoom.getOwnerUserId(), 0) && com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.b.a(currentRoom.getOwnerUserId().toString(), 2, i)) {
            com.bytedance.android.live.linkpk.c.h().g = i;
            g gVar = this.g;
            if (gVar == null) {
                l.c("mPresenter");
            }
            gVar.a(currentRoom.getId(), i, jVar);
            HashMap hashMap = new HashMap();
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("is_oncemore", "0");
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("invitee_list", UserListInviteType.f4399a.d(i));
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("is_recommend_list", "0");
            com.bytedance.android.livesdk.u.h a3 = com.bytedance.android.livesdk.u.h.a();
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            com.bytedance.android.live.linkpk.c h = com.bytedance.android.live.linkpk.c.h();
            l.b(h, "LinkCrossRoomDataHolder.inst()");
            a3.a("connection_invite", map, new Object[]{new i().a(300), h.l(), Room.class});
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.f.b
    public void a(j jVar) {
        g gVar = this.g;
        if (gVar == null) {
            l.c("mPresenter");
        }
        gVar.a(jVar);
        com.bytedance.ies.sdk.widgets.a aVar = this.f;
        if (aVar == null) {
            l.c("mDataCenter");
        }
        aVar.a("data_pk_match_state", 0);
    }
}

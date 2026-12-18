package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.fragment;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.rxutils.autodispose.ac;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.o;
import com.bytedance.android.live.liveinteract.api.b.model.LatestBanRecord;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.LinkBannedUtil;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.PkFeedbackDialog;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.PkRandomView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.InteractDialogPkRecordContract;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.m;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter.InteractDialogPKRecordPresenter;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.PkInviteListMonitor;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewbinder.PKRecordFootViewBinder;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewbinder.PKRecordViewBinder;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.livesdk.chatroom.g_.a_.i;
import com.bytedance.android.livesdk.chatroom.ui.SSLinearLayoutManager;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.depend.model.live.BattleConsecutiveRecordInfo;
import com.bytedance.android.livesdkapi.depend.model.live.BattleRecord;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.SingleConverter;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: InteractPKRecordFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0002\u0018\u0000 E2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001EB\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u001fH\u0016J\b\u0010 \u001a\u00020\u0016H\u0016J\u0012\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$H\u0002J\b\u0010%\u001a\u00020\"H\u0002J&\u0010&\u001a\u0004\u0018\u00010\u00122\u0006\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u00162\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\b\u0010,\u001a\u00020\"H\u0016J\b\u0010-\u001a\u00020\"H\u0016J\u0012\u0010.\u001a\u00020\"2\b\u0010/\u001a\u0004\u0018\u000100H\u0016J\u0018\u00101\u001a\u00020\"2\u0006\u00102\u001a\u00020\u00142\u0006\u0010/\u001a\u000200H\u0016J\u0012\u00103\u001a\u00020\"2\b\u00104\u001a\u0004\u0018\u000105H\u0016J\b\u00106\u001a\u00020\"H\u0016J\u0012\u00107\u001a\u00020\"2\b\u00104\u001a\u0004\u0018\u000105H\u0016J\u0012\u00108\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\b\u00109\u001a\u00020\"H\u0016J\b\u0010:\u001a\u00020\"H\u0016J\u0018\u0010;\u001a\u00020\"2\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\u0014H\u0002J\u001a\u0010?\u001a\u00020\"2\u0006\u0010@\u001a\u00020\u00122\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\u0010\u0010A\u001a\u00020\"2\u0006\u0010B\u001a\u00020\u0006H\u0016J\u0018\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00190D2\b\u0010#\u001a\u0004\u0018\u00010$H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006F"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/fragment/InteractPKRecordFragment;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/contract/InteractDialogPkRecordContract$View;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/contract/InteractDialogPkRecordContract$InviteListener;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/PkRandomView$RandomListener;", "()V", "hasShownConsecutiveWinInfo", "", "isFirstQuerySuccess", "isFirstVisible", "mAdapter", "Lme/drakeet/multitype/MultiTypeAdapter;", "mDataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "mHandler", "Landroid/os/Handler;", "mInviteListMonitor", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/utils/PkInviteListMonitor;", "mPreloadProgressIcon", "Landroid/view/View;", "mSkinType", "", "mTopView", "Landroid/view/ViewGroup;", "recordList", "Ljava/util/LinkedList;", "", "selfRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getHeight", "", "getTitle", "", "getTopView", "handlePKRecordListChanged", "", "battleRecordsResponse", "Lcom/bytedance/android/livesdk/chatroom/interact/model/BattleRecordsResponse;", "initTopView", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onDestroyView", "onFeedback", "battleRecord", "Lcom/bytedance/android/livesdkapi/depend/model/live/BattleRecord;", "onInvite", "inviteType", "onInviteFailed", "exception", "", "onInviteSuccess", "onQueryPKRecordsFailed", "onQueryPKRecordsSuccess", "onRandom", "onResume", "onScroll", "rv", "Landroidx/recyclerview/widget/RecyclerView;", "state", "onViewCreated", "view", "setUserVisibleHint", "isVisibleToUser", "updateAdapterItemList", "", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class InteractPKRecordFragment extends InteractDialogPkRecordContract.c implements PkRandomView.b, InteractDialogPkRecordContract.a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f4924a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private com.bytedance.ies.sdk.widgets.a f4925b;

    /* renamed from: c, reason: collision with root package name */
    private Room f4926c;
    private boolean f;
    private int g;
    private ViewGroup h;
    private PkInviteListMonitor i;
    private me.a.a.e j;
    private LinkedList<Object> k;
    private View l;
    private HashMap n;
    private final Handler d = new Handler();
    private boolean e = true;
    private boolean m = true;

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.InteractDialogPkRecordContract.c
    public View a(int i) {
        if (this.n == null) {
            this.n = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.n.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.n.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.InteractDialogPkRecordContract.c
    public void c() {
        HashMap hashMap = this.n;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public float getHeight() {
        return 432.0f;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public String getTitle() {
        return "";
    }

    /* compiled from: InteractPKRecordFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "latestBanRecordResponse", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/live/liveinteract/api/chatroom/model/LatestBanRecord;", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.e$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c<T> implements Consumer<com.bytedance.android.live.network.response.d<LatestBanRecord>> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f4928a;

        c(Context context) {
            this.f4928a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<LatestBanRecord> dVar) {
            l.d(dVar, "latestBanRecordResponse");
            LinkBannedUtil.f4580a.a(this.f4928a, dVar, ZeusTransformUtils.mapRes(R.string.ttlive_pk_interact_ban_title, "string", "ttlive_pk_interact_ban_title"), ZeusTransformUtils.mapRes(R.string.ttlive_pk_ban_time_left_content, "string", "ttlive_pk_ban_time_left_content"), "anchor_link");
        }
    }

    /* compiled from: InteractPKRecordFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.e$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class d<T> implements Consumer<Throwable> {

        /* renamed from: a, reason: collision with root package name */
        public static final d f4929a = new d();

        d() {
        }

        public final void a(Throwable th) {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    public static final /* synthetic */ PkInviteListMonitor a(InteractPKRecordFragment interactPKRecordFragment) {
        PkInviteListMonitor pkInviteListMonitor = interactPKRecordFragment.i;
        if (pkInviteListMonitor == null) {
            l.c("mInviteListMonitor");
        }
        return pkInviteListMonitor;
    }

    public static final /* synthetic */ void a(InteractPKRecordFragment interactPKRecordFragment, m.b bVar) {
        interactPKRecordFragment.mDialog = (m.b) ZeusTransformUtils.wrapperContextForParams(bVar, m.b.class, "com.byted.broadcast.lite");
    }

    public static final /* synthetic */ InteractDialogPkRecordContract.b b(InteractPKRecordFragment interactPKRecordFragment) {
        return (InteractDialogPkRecordContract.b) ZeusTransformUtils.preCheckCast(interactPKRecordFragment.mPresenter, InteractDialogPkRecordContract.b.class, "com.byted.broadcast.lite");
    }

    /* compiled from: InteractPKRecordFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/fragment/InteractPKRecordFragment$Companion;", "", "()V", "PK_RECORD_DIALOG_HEIGHT", "", "PK_RECORD_QUERY_PER_COUNT", "", "newInstance", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/fragment/InteractPKRecordFragment;", "view", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/contract/LinkDialogContract$View;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "skinType", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final InteractPKRecordFragment a(m.b bVar, com.bytedance.ies.sdk.widgets.a aVar, int i) {
            m.b bVar2 = (m.b) ZeusTransformUtils.wrapperContextForParams(bVar, m.b.class, "com.byted.broadcast.lite");
            l.d(aVar, "dataCenter");
            InteractPKRecordFragment interactPKRecordFragment = new InteractPKRecordFragment();
            interactPKRecordFragment.setPresenter((b.a) ZeusTransformUtils.preCheckCast(new InteractDialogPKRecordPresenter((InteractDialogPkRecordContract.c) ZeusTransformUtils.preCheckCast(interactPKRecordFragment, InteractDialogPkRecordContract.c.class, "com.byted.broadcast.lite")), b.a.class, "com.byted.broadcast.lite"));
            InteractPKRecordFragment.a(interactPKRecordFragment, bVar2);
            interactPKRecordFragment.f4925b = aVar;
            interactPKRecordFragment.f4926c = (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
            interactPKRecordFragment.i = new PkInviteListMonitor();
            interactPKRecordFragment.g = i;
            interactPKRecordFragment.f = false;
            interactPKRecordFragment.m = true;
            return interactPKRecordFragment;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        l.d(inflater, "inflater");
        d();
        View inflate = ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.ttlive_fragment_interact_pk_record, "layout", "ttlive_fragment_interact_pk_record"), container, false, "com.byted.broadcast.lite");
        View findViewById = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.preload_progress_icon_double_ball, "id", "preload_progress_icon_double_ball"));
        l.b(findViewById, "view.findViewById(R.id.p…rogress_icon_double_ball)");
        this.l = findViewById;
        return inflate;
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        l.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.mDataHolder.az = "normal";
        View view2 = this.l;
        if (view2 == null) {
            l.c("mPreloadProgressIcon");
        }
        view2.setVisibility(0);
        ((TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_random, "id", "tv_random")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new e(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        this.k = new LinkedList<>();
        me.a.a.e eVar = new me.a.a.e();
        this.j = eVar;
        if (eVar == null) {
            l.c("mAdapter");
        }
        eVar.a(PKRecordFootViewBinder.a.class, (me.a.a.c) ZeusTransformUtils.preCheckCast(new PKRecordFootViewBinder(), me.a.a.c.class, "com.byted.broadcast.lite"));
        me.a.a.e eVar2 = this.j;
        if (eVar2 == null) {
            l.c("mAdapter");
        }
        PkInviteListMonitor pkInviteListMonitor = this.i;
        if (pkInviteListMonitor == null) {
            l.c("mInviteListMonitor");
        }
        eVar2.a(PKRecordViewBinder.a.class, (me.a.a.c) ZeusTransformUtils.preCheckCast(new PKRecordViewBinder(pkInviteListMonitor, (InteractDialogPkRecordContract.a) ZeusTransformUtils.preCheckCast(this, InteractDialogPkRecordContract.a.class, "com.byted.broadcast.lite"), this.f4925b), me.a.a.c.class, "com.byted.broadcast.lite"));
        RecyclerView recyclerView = (RecyclerView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.recycler_view, "id", "recycler_view")), RecyclerView.class, "com.byted.broadcast.lite");
        l.b(recyclerView, "recycler_view");
        me.a.a.e eVar3 = this.j;
        if (eVar3 == null) {
            l.c("mAdapter");
        }
        recyclerView.setAdapter((RecyclerView.Adapter) ZeusTransformUtils.preCheckCast(eVar3, RecyclerView.Adapter.class, "com.byted.broadcast.lite"));
        RecyclerView recyclerView2 = (RecyclerView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.recycler_view, "id", "recycler_view")), RecyclerView.class, "com.byted.broadcast.lite");
        l.b(recyclerView2, "recycler_view");
        recyclerView2.setLayoutManager((RecyclerView.LayoutManager) ZeusTransformUtils.preCheckCast(new SSLinearLayoutManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 1, false), RecyclerView.LayoutManager.class, "com.byted.broadcast.lite"));
        ((RecyclerView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.recycler_view, "id", "recycler_view")), RecyclerView.class, "com.byted.broadcast.lite")).setItemViewCacheSize(8);
        RecyclerView recyclerView3 = (RecyclerView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.recycler_view, "id", "recycler_view")), RecyclerView.class, "com.byted.broadcast.lite");
        l.b(recyclerView3, "recycler_view");
        recyclerView3.setItemAnimator((RecyclerView.ItemAnimator) ZeusTransformUtils.preCheckCast((Object) null, RecyclerView.ItemAnimator.class, "com.byted.broadcast.lite"));
        ((RecyclerView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.recycler_view, "id", "recycler_view")), RecyclerView.class, "com.byted.broadcast.lite")).addOnScrollListener((RecyclerView.OnScrollListener) ZeusTransformUtils.preCheckCast(new f(), RecyclerView.OnScrollListener.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: InteractPKRecordFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.e$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            InteractPKRecordFragment.this.a();
            h.a().a("livesdk_random_pk_button_click", new Object[]{Room.class});
        }
    }

    /* compiled from: InteractPKRecordFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/live/liveinteract/chatroom/chatroom/interact/fragment/InteractPKRecordFragment$onViewCreated$2", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "onScrollStateChanged", "", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "newState", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.e$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class f extends RecyclerView.OnScrollListener {
        f() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            l.d(recyclerView, "recyclerView");
            InteractPKRecordFragment.this.a(recyclerView, newState);
            super.onScrollStateChanged(recyclerView, newState);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.InteractDialogPkRecordContract.c
    public void a(Throwable th) {
        if (this.mStatusViewValid) {
            PkInviteListMonitor pkInviteListMonitor = this.i;
            if (pkInviteListMonitor == null) {
                l.c("mInviteListMonitor");
            }
            pkInviteListMonitor.a(1);
            b((i) null);
            View view = this.l;
            if (view == null) {
                l.c("mPreloadProgressIcon");
            }
            view.setVisibility(8);
            o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), th);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.InteractDialogPkRecordContract.c
    public void a(i iVar) {
        if (this.mStatusViewValid) {
            PkInviteListMonitor pkInviteListMonitor = this.i;
            if (pkInviteListMonitor == null) {
                l.c("mInviteListMonitor");
            }
            pkInviteListMonitor.a(0);
            b(iVar);
            View view = this.l;
            if (view == null) {
                l.c("mPreloadProgressIcon");
            }
            view.setVisibility(8);
            if (this.m) {
                h.a().a("livesdk_pk_record_show", new Object[]{Room.class});
                this.m = false;
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.InteractDialogPkRecordContract.c
    public void b(Throwable th) {
        if (this.mStatusViewValid) {
            com.bytedance.android.live.linkpk.c.h().g();
            if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c_.b.class) && ((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite")).b() == 31012) {
                ((ac) ZeusTransformUtils.preCheckCast(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).getLatestBanRecord(14).as((SingleConverter) ZeusTransformUtils.preCheckCast(autoDisposeWithTransformer(), SingleConverter.class, "com.byted.broadcast.lite")), ac.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new c((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(d.f4929a, Consumer.class, "com.byted.broadcast.lite"));
                this.mDialog.dismiss();
                return;
            }
            o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), th);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.InteractDialogPkRecordContract.c
    public void b() {
        if (this.mStatusViewValid) {
            this.mDataHolder.N = 0;
            com.bytedance.ies.sdk.widgets.a aVar = this.f4925b;
            if (aVar != null) {
                aVar.a("data_pk_match_state", 1);
            }
            this.mDialog.dismiss();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public ViewGroup getTopView() {
        ViewGroup viewGroup = this.h;
        if (viewGroup == null) {
            l.c("mTopView");
        }
        return viewGroup;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.InteractDialogPkRecordContract.a
    public void a(int i, BattleRecord battleRecord) {
        l.d(battleRecord, "battleRecord");
        m.b bVar = this.mDialog;
        l.b(bVar, "mDialog");
        if (bVar.d() == null) {
            return;
        }
        m.b bVar2 = this.mDialog;
        l.b(bVar2, "mDialog");
        Room d2 = bVar2.d();
        l.b(d2, "mDialog.currentRoom");
        if (com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.b.a(2, i, d2.getOwnerUserId(), 0)) {
            m.b bVar3 = this.mDialog;
            l.b(bVar3, "mDialog");
            if (com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.b.a(bVar3.d().getOwnerUserId().toString(), 2, i)) {
                com.bytedance.android.live.linkpk.c.h().g = i;
                InteractDialogPkRecordContract.b bVar4 = (InteractDialogPkRecordContract.b) ZeusTransformUtils.preCheckCast(this.mPresenter, InteractDialogPkRecordContract.b.class, "com.byted.broadcast.lite");
                if (bVar4 != null) {
                    m.b bVar5 = this.mDialog;
                    l.b(bVar5, "mDialog");
                    Room d3 = bVar5.d();
                    l.b(d3, "mDialog.currentRoom");
                    bVar4.a(d3.getId(), i, battleRecord);
                }
                Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
                map.put("is_oncemore", "0");
                map.put("invitee_list", "history");
                map.put("connection_type", "manual_pk");
                map.put("is_recommend_list", "0");
                h a2 = h.a();
                com.bytedance.android.live.linkpk.c h = com.bytedance.android.live.linkpk.c.h();
                l.b(h, "LinkCrossRoomDataHolder.inst()");
                a2.a("connection_invite", map, new Object[]{new com.bytedance.android.livesdk.log.model.i().a(300), h.l(), Room.class});
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.InteractDialogPkRecordContract.a
    public void a(BattleRecord battleRecord) {
        PkFeedbackDialog.a aVar = PkFeedbackDialog.d;
        IService a2 = com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class);
        l.b(a2, "ServiceManager.getServic…IRoomService::class.java)");
        PkFeedbackDialog a3 = aVar.a(false, ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a2, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom(), PkFeedbackDialog.f4617b, this.f4925b, battleRecord);
        FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
        a3.show(fragmentActivity != null ? fragmentActivity.getSupportFragmentManager() : null, PkFeedbackDialog.f4616a);
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.PkRandomView.b
    public void a() {
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d_.a a2 = com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d_.a.a();
        l.b(a2, "AutoMatchManager.inst()");
        if (a2.c()) {
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d_.a.a().b();
            h a3 = h.a();
            com.bytedance.android.live.linkpk.c h = com.bytedance.android.live.linkpk.c.h();
            l.b(h, "LinkCrossRoomDataHolder.inst()");
            a3.a("match_cancel_click", new Object[]{h.l(), Room.class});
            return;
        }
        if (com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.b.a(2, -1, "", 1)) {
            this.mDataHolder.N = 1;
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d_.a a4 = com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d_.a.a();
            m.b bVar = this.mDialog;
            l.b(bVar, "mDialog");
            Room d2 = bVar.d();
            l.b(d2, "mDialog.currentRoom");
            a4.a(d2.getId());
            Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
            map.put("is_oncemore", "0");
            map.put("connection_type", "random_pk");
            h a5 = h.a();
            com.bytedance.android.live.linkpk.c h2 = com.bytedance.android.live.linkpk.c.h();
            l.b(h2, "LinkCrossRoomDataHolder.inst()");
            a5.a("connection_invite", map, new Object[]{new com.bytedance.android.livesdk.log.model.i().a(300), h2.l(), Room.class});
        }
        if (this.mDialog != null) {
            this.mDialog.dismiss();
        }
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        PkInviteListMonitor pkInviteListMonitor = this.i;
        if (pkInviteListMonitor == null) {
            l.c("mInviteListMonitor");
        }
        pkInviteListMonitor.a();
        InteractDialogPkRecordContract.b bVar = (InteractDialogPkRecordContract.b) ZeusTransformUtils.preCheckCast(this.mPresenter, InteractDialogPkRecordContract.b.class, "com.byted.broadcast.lite");
        if (bVar != null) {
            bVar.a(0, 20, true);
        }
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.d.removeCallbacksAndMessages(null);
        InteractDialogPkRecordContract.b bVar = (InteractDialogPkRecordContract.b) ZeusTransformUtils.preCheckCast(this.mPresenter, InteractDialogPkRecordContract.b.class, "com.byted.broadcast.lite");
        if (bVar != null) {
            bVar.detach();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.InteractDialogPkRecordContract.c, com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        InteractDialogPkRecordContract.b bVar = (InteractDialogPkRecordContract.b) ZeusTransformUtils.preCheckCast(this.mPresenter, InteractDialogPkRecordContract.b.class, "com.byted.broadcast.lite");
        if (bVar != null) {
            bVar.a();
        }
        LinkedList<Object> linkedList = this.k;
        if (linkedList == null) {
            l.c("recordList");
        }
        linkedList.clear();
        c();
    }

    @Override // androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        RecyclerView recyclerView = (RecyclerView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.recycler_view, "id", "recycler_view")), RecyclerView.class, "com.byted.broadcast.lite");
        if (recyclerView != null) {
            recyclerView.setNestedScrollingEnabled(isVisibleToUser);
            recyclerView.requestLayout();
        }
        if (this.e && isVisibleToUser) {
            this.d.post((Runnable) ZeusTransformUtils.preCheckCast(new g(), Runnable.class, "com.byted.broadcast.lite"));
            this.e = false;
        }
    }

    /* compiled from: InteractPKRecordFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.e$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            InteractPKRecordFragment.a(InteractPKRecordFragment.this).a();
            InteractDialogPkRecordContract.b b2 = InteractPKRecordFragment.b(InteractPKRecordFragment.this);
            if (b2 != null) {
                b2.a(0, 20, true);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x002a, code lost:
    
        if ((r10 == null || r10.isEmpty()) != false) goto L12;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void b(com.bytedance.android.livesdk.chatroom.g_.a_.i r18) {
        /*
            Method dump skipped, instructions count: 566
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.fragment.InteractPKRecordFragment.b(com.bytedance.android.livesdk.chatroom.g_.a_.i):void");
    }

    private final List<Object> c(i iVar) {
        if (iVar != null) {
            LinkedList<Object> linkedList = this.k;
            if (linkedList == null) {
                l.c("recordList");
            }
            boolean z = true;
            if (!linkedList.isEmpty()) {
                LinkedList<Object> linkedList2 = this.k;
                if (linkedList2 == null) {
                    l.c("recordList");
                }
                List list = (List) ZeusTransformUtils.preCheckCast(linkedList2, List.class, "com.byted.broadcast.lite");
                LinkedList<Object> linkedList3 = this.k;
                if (linkedList3 == null) {
                    l.c("recordList");
                }
                if (ZeusTransformUtils.instanceOf(list.get(linkedList3.size() - 1), PKRecordFootViewBinder.a.class)) {
                    LinkedList<Object> linkedList4 = this.k;
                    if (linkedList4 == null) {
                        l.c("recordList");
                    }
                    linkedList4.removeLast();
                }
            }
            Iterator it = iVar.b.iterator();
            while (it.hasNext()) {
                BattleRecord battleRecord = (BattleRecord) ZeusTransformUtils.preCheckCast(it.next(), BattleRecord.class, "com.byted.broadcast.lite");
                PKRecordViewBinder.a aVar = new PKRecordViewBinder.a();
                aVar.a(8);
                aVar.a(battleRecord);
                aVar.b(this.g);
                if (!this.f && iVar.a.consecutiveCount >= 2 && iVar.a.battleResultType == 1 && battleRecord != null && battleRecord.battleResultType == 1) {
                    BattleConsecutiveRecordInfo battleConsecutiveRecordInfo = iVar.a;
                    aVar.a(battleConsecutiveRecordInfo != null ? Integer.valueOf((int) battleConsecutiveRecordInfo.consecutiveCount) : null);
                    this.f = true;
                } else {
                    aVar.a((Integer) 0);
                }
                LinkedList<Object> linkedList5 = this.k;
                if (linkedList5 == null) {
                    l.c("recordList");
                }
                linkedList5.add(aVar);
            }
            PKRecordFootViewBinder.a aVar2 = new PKRecordFootViewBinder.a();
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(iVar.c, CharSequence.class, "com.byted.broadcast.lite");
            if (charSequence != null && charSequence.length() != 0) {
                z = false;
            }
            if (z) {
                LinkedList<Object> linkedList6 = this.k;
                if (linkedList6 == null) {
                    l.c("recordList");
                }
                if (linkedList6.size() > 6) {
                    aVar2.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_record_loading_more, "string", "ttlive_interact_pk_record_loading_more")));
                    LinkedList<Object> linkedList7 = this.k;
                    if (linkedList7 == null) {
                        l.c("recordList");
                    }
                    linkedList7.add(aVar2);
                }
            }
            aVar2.a(iVar.c);
            LinkedList<Object> linkedList8 = this.k;
            if (linkedList8 == null) {
                l.c("recordList");
            }
            linkedList8.add(aVar2);
        }
        LinkedList<Object> linkedList9 = this.k;
        if (linkedList9 == null) {
            l.c("recordList");
        }
        return (List) ZeusTransformUtils.preCheckCast(linkedList9, List.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(RecyclerView recyclerView, int i) {
        InteractDialogPkRecordContract.b bVar;
        if (i == 0) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager == null) {
                throw new u("null cannot be cast to non-null type android.support.v7.widget.LinearLayoutManager");
            }
            if (((LinearLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, LinearLayoutManager.class, "com.byted.broadcast.lite")).findLastVisibleItemPosition() < r2.getItemCount() - 1 || (bVar = (InteractDialogPkRecordContract.b) ZeusTransformUtils.preCheckCast(this.mPresenter, InteractDialogPkRecordContract.b.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            bVar.b();
        }
    }

    private final void d() {
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_interact_pk_record_top, "layout", "ttlive_dialog_interact_pk_record_top"), (ViewGroup) null, "com.byted.broadcast.lite");
        if (inflate == null) {
            throw new u("null cannot be cast to non-null type android.view.ViewGroup");
        }
        ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(inflate, ViewGroup.class, "com.byted.broadcast.lite");
        this.h = viewGroup;
        if (viewGroup == null) {
            l.c("mTopView");
        }
        ((ImageView) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(viewGroup, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_iv_back, "id", "ttlive_iv_back")), ImageView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new b(), View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InteractPKRecordFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.e$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            InteractPKRecordFragment.this.mDialog.a();
        }
    }
}

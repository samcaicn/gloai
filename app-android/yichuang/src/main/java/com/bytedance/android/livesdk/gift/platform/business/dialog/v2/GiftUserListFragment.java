package com.bytedance.android.livesdk.gift.platform.business.dialog.v2;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.FansClubMember;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.FansClubData;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.n;
import com.bytedance.android.live.core.utils.z;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.r;
import com.bytedance.android.livesdk.gift.platform.core.h;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.utils.ak;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.s;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: GiftUserListFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 .2\u00020\u0001:\u0003./0B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010!\u001a\u00020\u001eH\u0002J\b\u0010\"\u001a\u00020\u001eH\u0002J\u0012\u0010#\u001a\u00020\u001e2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\u0012\u0010&\u001a\u00020\u001e2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J&\u0010'\u001a\u0004\u0018\u00010\u00162\u0006\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\u001a\u0010,\u001a\u00020\u001e2\u0006\u0010-\u001a\u00020\u00162\b\u0010$\u001a\u0004\u0018\u00010%H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u00060\u0006R\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082D¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/GiftUserListFragment;", "Lcom/bytedance/android/livesdk/LiveDialogFragment;", "()V", "NAME_MAX_LEN", "", "mAdapter", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/GiftUserListFragment$UserListAdapter;", "mContext", "Landroid/content/Context;", "getMContext", "()Landroid/content/Context;", "setMContext", "(Landroid/content/Context;)V", "mIsAnchor", "", "mIsVertical", "mLinkPlayerInfoList", "", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "mRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "mRootView", "Landroid/view/View;", "mShouldShowStatusBar", "mUserPlayerInfoList", "", "Lcom/bytedance/android/live/base/model/user/User;", "mode", "updateUser", "Lkotlin/Function0;", "", "viewModel", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftViewModelManager;", "getLinkList", "init", "onActivityCreated", "savedInstanceState", "Landroid/os/Bundle;", "onCreate", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "Companion", "UserListAdapter", "UserListViewHolder", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class GiftUserListFragment extends LiveDialogFragment {
    public static final a a = new a(null);
    private Context b;
    private r d;
    private RecyclerView e;
    private View f;
    private int k;
    private boolean l;
    private boolean m;
    private HashMap o;
    private final boolean c = true;
    private List<? extends com.bytedance.android.live.liveinteract.plantform.model.d> g = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
    private List<User> h = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
    private final int i = 10;
    private final b j = new b();
    private Function0<ab> n = (Function0) ZeusTransformUtils.preCheckCast(f.a, Function0.class, "com.byted.broadcast.lite");

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this.o;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public View _$_findCachedViewById(int i) {
        if (this.o == null) {
            this.o = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.o.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.o.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* compiled from: GiftUserListFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.d$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f extends m implements Function0<ab> {
        public static final f a = new f();

        f() {
            super(0);
        }

        public final void a() {
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }
    }

    public static final /* synthetic */ void a(GiftUserListFragment giftUserListFragment, List list) {
        giftUserListFragment.h = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }

    public static final /* synthetic */ void a(GiftUserListFragment giftUserListFragment, Function0 function0) {
        giftUserListFragment.n = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
    }

    public static final /* synthetic */ void b(GiftUserListFragment giftUserListFragment, List list) {
        giftUserListFragment.g = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }

    /* compiled from: GiftUserListFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JH\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/GiftUserListFragment$Companion;", "", "()V", "TAG", "", "newInstance", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/GiftUserListFragment;", "viewModel", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftViewModelManager;", "context", "Landroid/content/Context;", "mLinkPlayerInfoList", "", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "userList", "", "Lcom/bytedance/android/live/base/model/user/User;", "mode", "", "updateUser", "Lkotlin/Function0;", "", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final GiftUserListFragment a(r rVar, Context context, List<? extends com.bytedance.android.live.liveinteract.plantform.model.d> list, List<User> list2, int i, Function0<ab> function0) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            List list3 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            List list4 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
            Function0 function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
            l.d(rVar, "viewModel");
            l.d(context2, "context");
            l.d(list3, "mLinkPlayerInfoList");
            l.d(list4, "userList");
            l.d(function02, "updateUser");
            GiftUserListFragment giftUserListFragment = new GiftUserListFragment();
            giftUserListFragment.d = rVar;
            giftUserListFragment.a(context2);
            GiftUserListFragment.b(giftUserListFragment, list3);
            GiftUserListFragment.a(giftUserListFragment, list4);
            giftUserListFragment.l = rVar.i() || n.a(context2);
            giftUserListFragment.k = i;
            giftUserListFragment.m = rVar.i();
            GiftUserListFragment.a(giftUserListFragment, function02);
            return giftUserListFragment;
        }
    }

    /* renamed from: a, reason: from getter */
    public final Context getB() {
        return this.b;
    }

    public final void a(Context context) {
        this.b = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (this.l) {
            setStyle(1, ZeusTransformUtils.mapRes(R.style.ttlive_gift_dialog_with_status_bar, "style", "ttlive_gift_dialog_with_status_bar"));
        } else {
            setStyle(1, ZeusTransformUtils.mapRes(R.style.ttlive_gift_dialog, "style", "ttlive_gift_dialog"));
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        l.d(inflater, "inflater");
        View inflate = ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.ttlive_gift_user_list_widget, "layout", "ttlive_gift_user_list_widget"), container, false, "com.byted.broadcast.lite");
        this.f = inflate;
        this.e = inflate != null ? (RecyclerView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.gift_user_list, "id", "gift_user_list")), RecyclerView.class, "com.byted.broadcast.lite") : null;
        return this.f;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onActivityCreated(Bundle savedInstanceState) {
        Dialog dialog = getDialog();
        ak.a(dialog, 1);
        dialog.setCanceledOnTouchOutside(true);
        super.onActivityCreated(savedInstanceState);
        l.b(dialog, "dialog");
        Window window = dialog.getWindow();
        if (window != null) {
            window.setGravity(80);
            window.setSoftInputMode(48);
            window.setLayout(-1, (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(window.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 340.0f));
            if (this.l) {
                window.clearFlags(1024);
                window.setAttributes(window.getAttributes());
            }
        }
        b();
    }

    /* compiled from: Comparisons.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.d$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d<T> implements Comparator<T> {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return kotlin.a.a.a((Comparable) ZeusTransformUtils.preCheckCast(Integer.valueOf(((com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(t, com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite")).c), Comparable.class, "com.byted.broadcast.lite"), (Comparable) ZeusTransformUtils.preCheckCast(Integer.valueOf(((com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(t2, com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite")).c), Comparable.class, "com.byted.broadcast.lite"));
        }
    }

    private final void b() {
        RecyclerView recyclerView = this.e;
        if (recyclerView != null) {
            recyclerView.setLayoutManager((RecyclerView.LayoutManager) ZeusTransformUtils.preCheckCast(new LinearLayoutManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 1, false), RecyclerView.LayoutManager.class, "com.byted.broadcast.lite"));
        }
        RecyclerView recyclerView2 = this.e;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter((RecyclerView.Adapter) ZeusTransformUtils.preCheckCast(this.j, RecyclerView.Adapter.class, "com.byted.broadcast.lite"));
        }
        c();
    }

    private final void c() {
        if (com.bytedance.android.live.liveinteract.api.l.b(this.k, 64)) {
            this.j.notifyDataSetChanged();
            return;
        }
        if (com.bytedance.android.live.liveinteract.api.l.b(this.k, 4)) {
            this.h.clear();
            IService a2 = com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class);
            l.b(a2, "ServiceManager.getServic…IRoomService::class.java)");
            Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a2, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
            User owner = currentRoom != null ? currentRoom.getOwner() : null;
            if (owner != null) {
                this.h.add(owner);
                User user = (User) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.linkpk.c.h().e("data_guest_user"), User.class, "com.byted.broadcast.lite");
                if (user != null) {
                    this.h.add(user);
                }
            }
        } else {
            r rVar = this.d;
            if (rVar != null && rVar.m() && (!((Collection) ZeusTransformUtils.preCheckCast(this.g, Collection.class, "com.byted.broadcast.lite")).isEmpty())) {
                this.h.clear();
                if (com.bytedance.android.live.liveinteract.api.l.b(this.k, 2)) {
                    if (this.g.isEmpty()) {
                        String changeMode2String = ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).changeMode2String(this.k);
                        Boolean isOnlineGuestLinkEmpty = ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).isOnlineGuestLinkEmpty(this.m);
                        l.b(isOnlineGuestLinkEmpty, "ServiceManager.getServic…GuestLinkEmpty(mIsAnchor)");
                        h.a(changeMode2String, isOnlineGuestLinkEmpty.booleanValue() ? "true" : "false");
                        return;
                    }
                    List<? extends com.bytedance.android.live.liveinteract.plantform.model.d> a3 = s.a((Iterable) ZeusTransformUtils.preCheckCast(this.g, Iterable.class, "com.byted.broadcast.lite"), (Comparator) ZeusTransformUtils.preCheckCast(new e(), Comparator.class, "com.byted.broadcast.lite"));
                    this.g = a3;
                    List<User> list = this.h;
                    User a4 = ((com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(a3.get(a3.size() - 1), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite")).a();
                    l.b(a4, "mLinkPlayerInfoList[mLin…erInfoList.size - 1].user");
                    list.add(a4);
                    Iterator<? extends com.bytedance.android.live.liveinteract.plantform.model.d> it = this.g.iterator();
                    while (it.hasNext()) {
                        com.bytedance.android.live.liveinteract.plantform.model.d dVar = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
                        List<User> list2 = this.h;
                        User a5 = dVar.a();
                        l.b(a5, "userInfo.user");
                        list2.add(a5);
                    }
                    List<User> list3 = this.h;
                    list3.remove(list3.size() - 1);
                } else {
                    List<? extends com.bytedance.android.live.liveinteract.plantform.model.d> a6 = s.a((Iterable) ZeusTransformUtils.preCheckCast(this.g, Iterable.class, "com.byted.broadcast.lite"), (Comparator) ZeusTransformUtils.preCheckCast(new d(), Comparator.class, "com.byted.broadcast.lite"));
                    this.g = a6;
                    Iterator<? extends com.bytedance.android.live.liveinteract.plantform.model.d> it2 = a6.iterator();
                    while (it2.hasNext()) {
                        com.bytedance.android.live.liveinteract.plantform.model.d dVar2 = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it2.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
                        List<User> list4 = this.h;
                        User a7 = dVar2.a();
                        l.b(a7, "userInfo.user");
                        list4.add(a7);
                    }
                }
            }
        }
        this.j.notifyDataSetChanged();
    }

    /* compiled from: Comparisons.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.d$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e<T> implements Comparator<T> {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return kotlin.a.a.a((Comparable) ZeusTransformUtils.preCheckCast(Integer.valueOf(((com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(t2, com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite")).c), Comparable.class, "com.byted.broadcast.lite"), (Comparable) ZeusTransformUtils.preCheckCast(Integer.valueOf(((com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(t, com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite")).c), Comparable.class, "com.byted.broadcast.lite"));
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        l.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
    }

    /* compiled from: GiftUserListFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u001c\u0010\u0007\u001a\u00020\b2\n\u0010\t\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\n\u001a\u00020\u0006H\u0016J\u001c\u0010\u000b\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0006H\u0016¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/GiftUserListFragment$UserListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/GiftUserListFragment$UserListViewHolder;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/GiftUserListFragment;", "(Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/GiftUserListFragment;)V", "getItemCount", "", "onBindViewHolder", "", "viewHolder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "p1", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public final class b extends RecyclerView.Adapter<c> {
        public b() {
        }

        public /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            a((c) ZeusTransformUtils.preCheckCast(viewHolder, c.class, "com.byted.broadcast.lite"), i);
        }

        public /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            return (RecyclerView.ViewHolder) ZeusTransformUtils.preCheckCast(a(viewGroup, i), RecyclerView.ViewHolder.class, "com.byted.broadcast.lite");
        }

        public c a(ViewGroup viewGroup, int i) {
            l.d(viewGroup, "parent");
            View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(GiftUserListFragment.this.getB(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_base_gift_receiver_view_holder, "layout", "ttlive_base_gift_receiver_view_holder"), viewGroup, false, "com.byted.broadcast.lite");
            GiftUserListFragment giftUserListFragment = GiftUserListFragment.this;
            l.b(inflate, "view");
            return new c(giftUserListFragment, inflate);
        }

        public int getItemCount() {
            return GiftUserListFragment.this.h.size();
        }

        public void a(c cVar, int i) {
            l.d(cVar, "viewHolder");
            cVar.a((User) ZeusTransformUtils.preCheckCast(GiftUserListFragment.this.h.get(i), User.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: GiftUserListFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000bH\u0002J\u0010\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000bH\u0002J\u000e\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000bJ\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/GiftUserListFragment$UserListViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/GiftUserListFragment;Landroid/view/View;)V", "fansGroupName", "Landroid/widget/TextView;", "fansIcon", "Landroid/widget/ImageView;", "mHonorView", "mUser", "Lcom/bytedance/android/live/base/model/user/User;", "mUserAvatarView", "mUserNameView", "bindFansIcon", "", "userInfo", "bindHonor", "bindView", "setFansViewVisibility", "visibility", "", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.d$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public final class c extends RecyclerView.ViewHolder {
        final /* synthetic */ GiftUserListFragment a;
        private ImageView b;
        private TextView c;
        private ImageView d;
        private ImageView e;
        private TextView f;
        private User g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(GiftUserListFragment giftUserListFragment, View view) {
            super(view);
            l.d(view, "itemView");
            this.a = giftUserListFragment;
            View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.user_avatar, "id", "user_avatar"));
            l.b(findViewById, "itemView.findViewById(R.id.user_avatar)");
            this.b = (ImageView) ZeusTransformUtils.preCheckCast(findViewById, ImageView.class, "com.byted.broadcast.lite");
            View findViewById2 = view.findViewById(ZeusTransformUtils.mapRes(R.id.user_name, "id", "user_name"));
            l.b(findViewById2, "itemView.findViewById(R.id.user_name)");
            this.c = (TextView) ZeusTransformUtils.preCheckCast(findViewById2, TextView.class, "com.byted.broadcast.lite");
            View findViewById3 = view.findViewById(ZeusTransformUtils.mapRes(R.id.honor, "id", "honor"));
            l.b(findViewById3, "itemView.findViewById(R.id.honor)");
            this.d = (ImageView) ZeusTransformUtils.preCheckCast(findViewById3, ImageView.class, "com.byted.broadcast.lite");
            View findViewById4 = view.findViewById(ZeusTransformUtils.mapRes(R.id.fans_icon, "id", "fans_icon"));
            l.b(findViewById4, "itemView.findViewById(R.id.fans_icon)");
            this.e = (ImageView) ZeusTransformUtils.preCheckCast(findViewById4, ImageView.class, "com.byted.broadcast.lite");
            View findViewById5 = view.findViewById(ZeusTransformUtils.mapRes(R.id.fans_group_name, "id", "fans_group_name"));
            l.b(findViewById5, "itemView.findViewById(R.id.fans_group_name)");
            this.f = (TextView) ZeusTransformUtils.preCheckCast(findViewById5, TextView.class, "com.byted.broadcast.lite");
        }

        public final void a(User user) {
            l.d(user, "userInfo");
            this.g = user;
            if (user.getAvatarThumb() != null) {
                com.bytedance.android.livesdk.chatroom.utils.l.b(this.b, user.getAvatarThumb(), this.b.getWidth(), this.b.getHeight(), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_default_head_small, "drawable", "ttlive_ic_default_head_small"));
            } else {
                com.bytedance.android.livesdk.chatroom.utils.l.a(this.b, ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_default_head_small, "drawable", "ttlive_ic_default_head_small"));
            }
            String nickName = user.getNickName();
            if ((nickName != null ? nickName.length() : 0) >= this.a.i) {
                nickName = l.a((String) ZeusTransformUtils.preCheckCast(nickName != null ? nickName.subSequence(0, this.a.i) : null, String.class, "com.byted.broadcast.lite"), "...");
            }
            this.c.setText((CharSequence) ZeusTransformUtils.preCheckCast(nickName, CharSequence.class, "com.byted.broadcast.lite"));
            r rVar = this.a.d;
            if (rVar != null && !rVar.u()) {
                b(user);
                c(user);
            }
            this.itemView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new ViewOnClickListenerC0131c(user), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: GiftUserListFragment.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.d$c$c, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class ViewOnClickListenerC0131c implements View.OnClickListener {
            final /* synthetic */ User b;

            ViewOnClickListenerC0131c(User user) {
                this.b = user;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Room h;
                User owner;
                User f;
                User user = c.this.g;
                String str = null;
                String id = user != null ? user.getId() : null;
                r rVar = c.this.a.d;
                if (!l.a(id, (rVar == null || (f = rVar.f()) == null) ? null : f.getId())) {
                    r rVar2 = c.this.a.d;
                    if (rVar2 != null) {
                        rVar2.a(c.this.g);
                    }
                    c.this.a.n.invoke();
                    c.this.a.dismissAllowingStateLoss();
                    String id2 = this.b.getId();
                    r rVar3 = c.this.a.d;
                    if (rVar3 != null && (h = rVar3.h()) != null && (owner = h.getOwner()) != null) {
                        str = owner.getId();
                    }
                    com.bytedance.android.livesdk.gift.platform.business.dialog.v2.c.a(this.b.getId(), c.this.a.h.size(), l.a(id2, str) ? "anchor" : "guest", ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).changeMode2String(c.this.a.k));
                    return;
                }
                c.this.a.dismissAllowingStateLoss();
            }
        }

        private final void b(User user) {
            ImageModel imageModel = (ImageModel) ZeusTransformUtils.preCheckCast((Object) null, ImageModel.class, "com.byted.broadcast.lite");
            if (user.getUserHonor() != null) {
                com.bytedance.android.live.base.model.user.m userHonor = user.getUserHonor();
                l.b(userHonor, "userInfo.userHonor");
                imageModel = userHonor.e();
            }
            if (imageModel != null && !CollectionUtils.isEmpty((Collection) ZeusTransformUtils.preCheckCast(imageModel.getUrls(), Collection.class, "com.byted.broadcast.lite"))) {
                com.bytedance.android.livesdk.chatroom.utils.l.a(this.d, imageModel, (z.a) ZeusTransformUtils.preCheckCast(new b(), z.a.class, "com.byted.broadcast.lite"));
                this.d.setVisibility(0);
            } else {
                this.d.setVisibility(8);
            }
        }

        /* compiled from: GiftUserListFragment.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\u0010\u0006\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\bH\u0016J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J*\u0010\n\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016¨\u0006\u0010"}, d2 = {"com/bytedance/android/livesdk/gift/platform/business/dialog/v2/GiftUserListFragment$UserListViewHolder$bindHonor$1", "Lcom/bytedance/android/live/core/utils/ImageUtil$ImageLoadListener;", "onLoadFailed", "", "imageModel", "Lcom/bytedance/android/live/base/model/ImageModel;", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onLoadStarted", "onLoadSuccess", "width", "", "height", "fromNetwork", "", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.d$c$b */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class b implements z.a {
            public void a(ImageModel imageModel) {
            }

            public void a(ImageModel imageModel, Exception exc) {
            }

            b() {
            }

            public void a(ImageModel imageModel, int i, int i2, boolean z) {
                ViewGroup.LayoutParams layoutParams = c.this.d.getLayoutParams();
                l.b(layoutParams, "mHonorView.layoutParams");
                int a = an.a(30.0f);
                layoutParams.width = a;
                layoutParams.height = (i2 * a) / i;
                c.this.d.setLayoutParams(layoutParams);
            }
        }

        private final void c(User user) {
            ImageModel imageModel;
            if (user.getFansClub() == null) {
                a(8);
                return;
            }
            FansClubMember fansClub = user.getFansClub();
            l.b(fansClub, "userInfo.fansClub");
            FansClubData data = fansClub.getData();
            l.b(data, "userInfo.fansClub.data");
            if (FansClubData.isValid(data) && data.badge != null && data.badge.icons != null && (imageModel = (ImageModel) ZeusTransformUtils.preCheckCast(data.badge.icons.get(2), ImageModel.class, "com.byted.broadcast.lite")) != null && !CollectionUtils.isEmpty((Collection) ZeusTransformUtils.preCheckCast(imageModel.getUrls(), Collection.class, "com.byted.broadcast.lite"))) {
                com.bytedance.android.livesdk.chatroom.utils.l.a(this.e, imageModel, (z.a) ZeusTransformUtils.preCheckCast(new a(data), z.a.class, "com.byted.broadcast.lite"));
                a(0);
            } else {
                a(8);
            }
        }

        /* compiled from: GiftUserListFragment.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J(\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0016¨\u0006\u000f"}, d2 = {"com/bytedance/android/livesdk/gift/platform/business/dialog/v2/GiftUserListFragment$UserListViewHolder$bindFansIcon$1", "Lcom/bytedance/android/live/core/utils/ImageUtil$ImageLoadListener;", "onLoadFailed", "", "imageModel", "Lcom/bytedance/android/live/base/model/ImageModel;", "e", "Ljava/lang/Exception;", "onLoadStarted", "onLoadSuccess", "width", "", "height", "fromNetwork", "", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.d$c$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a implements z.a {
            final /* synthetic */ FansClubData b;

            public void a(ImageModel imageModel) {
                l.d(imageModel, "imageModel");
            }

            public void a(ImageModel imageModel, Exception exc) {
                l.d(imageModel, "imageModel");
                l.d(exc, "e");
            }

            a(FansClubData fansClubData) {
                this.b = fansClubData;
            }

            public void a(ImageModel imageModel, int i, int i2, boolean z) {
                l.d(imageModel, "imageModel");
                ViewGroup.LayoutParams layoutParams = c.this.e.getLayoutParams();
                l.b(layoutParams, "fansIcon.layoutParams");
                int a = an.a(16.0f);
                layoutParams.height = a;
                layoutParams.width = (i * a) / i2;
                c.this.e.setLayoutParams(layoutParams);
                UIUtils.updateLayout((View) ZeusTransformUtils.preCheckCast(c.this.f, View.class, "com.byted.broadcast.lite"), layoutParams.width, layoutParams.height);
                UIUtils.setText(c.this.f, (CharSequence) ZeusTransformUtils.preCheckCast(this.b.clubName, CharSequence.class, "com.byted.broadcast.lite"));
            }
        }

        private final void a(int i) {
            this.e.setVisibility(i);
            this.f.setVisibility(i);
        }
    }
}

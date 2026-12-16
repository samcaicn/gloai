package com.bytedance.android.live.liveinteract.chatroom.chatroom.list;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.f.b;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteListContract;
import com.bytedance.android.live.liveinteract.interact.audience.c.v2.InteractAudienceListCallback;
import com.bytedance.android.live.liveinteract.plantform.g.j;
import com.bytedance.android.live.liveinteract.plantform.model.d;
import com.bytedance.android.live.liveinteract.plantform.model.i;
import com.bytedance.android.livesdk.utils.br;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.s;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import me.a.a.c;
import me.a.a.e;

/* compiled from: BaseTalkInviteListFragmentV2.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010@\u001a\u00020AH\u0016J\b\u0010B\u001a\u00020\u000bH\u0016J\u0010\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020\u0005H\u0002J\u0012\u0010F\u001a\u00020D2\b\u0010G\u001a\u0004\u0018\u00010HH\u0016J&\u0010I\u001a\u0004\u0018\u00010J2\u0006\u0010K\u001a\u00020L2\b\u0010M\u001a\u0004\u0018\u00010N2\b\u0010G\u001a\u0004\u0018\u00010HH\u0016J\u0010\u0010O\u001a\u00020D2\u0006\u0010P\u001a\u00020QH\u0016J\u0016\u0010R\u001a\u00020D2\f\u0010S\u001a\b\u0012\u0004\u0012\u00020\u00050TH\u0016J\u0010\u0010U\u001a\u00020D2\u0006\u0010V\u001a\u00020WH\u0016J \u0010X\u001a\u00020D2\u0006\u0010Y\u001a\u00020Z2\u0006\u0010[\u001a\u00020\u000b2\u0006\u0010\\\u001a\u00020\u000bH\u0016J\u0010\u0010]\u001a\u00020D2\u0006\u0010^\u001a\u00020_H\u0016J\u001a\u0010`\u001a\u00020D2\u0006\u0010a\u001a\u00020J2\b\u0010G\u001a\u0004\u0018\u00010HH\u0016J\b\u0010b\u001a\u00020DH\u0004J\u0016\u0010c\u001a\u00020D2\f\u0010S\u001a\b\u0012\u0004\u0012\u00020\u00050TH\u0002R \u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0019\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019R\u001a\u0010\u001c\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0017\"\u0004\b\u001d\u0010\u0019R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001c\u0010$\u001a\u0004\u0018\u00010%X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001c\u0010*\u001a\u0004\u0018\u00010+X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001c\u00100\u001a\u0004\u0018\u000101X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001c\u00106\u001a\u0004\u0018\u000107X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001a\u0010<\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010=X¦\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?¨\u0006d"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkInviteListFragmentV2;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkInviteListContract$View;", "()V", "audienceList", "", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "getAudienceList", "()Ljava/util/List;", "setAudienceList", "(Ljava/util/List;)V", "currentUserId", "", "kotlin.jvm.PlatformType", "getCurrentUserId", "()Ljava/lang/String;", "dataLoadCallback", "Lcom/bytedance/android/live/liveinteract/interact/audience/fragment/v2/InteractAudienceListCallback;", "getDataLoadCallback", "()Lcom/bytedance/android/live/liveinteract/interact/audience/fragment/v2/InteractAudienceListCallback;", "setDataLoadCallback", "(Lcom/bytedance/android/live/liveinteract/interact/audience/fragment/v2/InteractAudienceListCallback;)V", "isAdmin", "", "()Z", "setAdmin", "(Z)V", "isAnchor", "setAnchor", "isVideo", "setVideo", "mAdapter", "Lme/drakeet/multitype/MultiTypeAdapter;", "getMAdapter", "()Lme/drakeet/multitype/MultiTypeAdapter;", "setMAdapter", "(Lme/drakeet/multitype/MultiTypeAdapter;)V", "mEmpty", "Landroid/widget/LinearLayout;", "getMEmpty", "()Landroid/widget/LinearLayout;", "setMEmpty", "(Landroid/widget/LinearLayout;)V", "mEmptyHintView", "Landroid/widget/TextView;", "getMEmptyHintView", "()Landroid/widget/TextView;", "setMEmptyHintView", "(Landroid/widget/TextView;)V", "mRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "getMRecyclerView", "()Landroid/support/v7/widget/RecyclerView;", "setMRecyclerView", "(Landroid/support/v7/widget/RecyclerView;)V", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "setRoom", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "userCenter", "Lcom/bytedance/android/live/liveinteract/plantform/base/ILinkUserInfoCenter;", "getUserCenter", "()Lcom/bytedance/android/live/liveinteract/plantform/base/ILinkUserInfoCenter;", "getHeight", "", "getTitle", "invite", "", "playerInfo", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onFailed", "throwable", "", "onFetchInviteSuccess", "linkPlayerInfos", "", "onFetchOnlineFriendsSuccess", "body", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/model/AnchorFriendsBody;", "onInviteFriendSuccess", "user", "Lcom/bytedance/android/live/base/model/user/User;", "inviteeType", "recommendReason", "onInviteListUpdate", "data", "Lcom/bytedance/android/live/liveinteract/plantform/model/PlayerInfoListData;", "onViewCreated", "view", "refreshInviteList", "refreshInviteListAdapter", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.i, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class BaseTalkInviteListFragmentV2 extends BaseTalkInviteListContract.b {

    /* renamed from: a, reason: collision with root package name */
    private RecyclerView f4721a;

    /* renamed from: b, reason: collision with root package name */
    private e f4722b;

    /* renamed from: c, reason: collision with root package name */
    private LinearLayout f4723c;
    private TextView d;
    private Room e;
    private boolean f;
    private boolean g;
    private boolean h;
    private List<d> i;
    private InteractAudienceListCallback j;
    private final String k;
    private HashMap l;

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteListContract.b
    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this.l;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteListContract.b
    public View _$_findCachedViewById(int i) {
        if (this.l == null) {
            this.l = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.l.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.l.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public float getHeight() {
        return 100.0f;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public String getTitle() {
        return "";
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteListContract.b, com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteListContract.b
    public void onFetchInviteSuccess(List<? extends d> linkPlayerInfos) {
        l.d((List) ZeusTransformUtils.wrapperContextForParams(linkPlayerInfos, List.class, "com.byted.broadcast.lite"), "linkPlayerInfos");
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteListContract.b
    public void onFetchOnlineFriendsSuccess(b bVar) {
        l.d(bVar, "body");
    }

    /* compiled from: BaseTalkInviteListFragmentV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "playerInfo", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "invoke", "com/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkInviteListFragmentV2$onViewCreated$2$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.i$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a extends m implements Function1<d, ab> {
        a() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((d) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(d dVar) {
            l.d(dVar, "playerInfo");
            if (dVar.a() != null) {
                BaseTalkInviteListFragmentV2.this.a(dVar);
            }
        }
    }

    public BaseTalkInviteListFragmentV2() {
        IService a2 = com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class);
        l.b(a2, "ServiceManager.getServic…IRoomService::class.java)");
        this.e = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a2, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        this.g = ((com.bytedance.android.live.user.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.b.class), com.bytedance.android.live.user.b.class, "com.byted.broadcast.lite")).user().h();
        this.h = true;
        this.i = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        this.k = ((com.bytedance.android.live.user.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.b.class), com.bytedance.android.live.user.b.class, "com.byted.broadcast.lite")).user().b();
    }

    /* renamed from: a, reason: from getter */
    public final Room getE() {
        return this.e;
    }

    public final void a(boolean z) {
        this.h = z;
    }

    public final void a(InteractAudienceListCallback interactAudienceListCallback) {
        this.j = (InteractAudienceListCallback) ZeusTransformUtils.wrapperContextForParams(interactAudienceListCallback, InteractAudienceListCallback.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Room room = this.e;
        this.f = l.a(room != null ? room.getOwnerUserId() : null, ((com.bytedance.android.live.user.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.b.class), com.bytedance.android.live.user.b.class, "com.byted.broadcast.lite")).user().b());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        l.d(inflater, "inflater");
        return ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_interact_base_talk_invite_list_v2, "layout", "ttlive_dialog_interact_base_talk_invite_list_v2"), container, false, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        l.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.f4721a = (RecyclerView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.invite_rlv, "id", "invite_rlv")), RecyclerView.class, "com.byted.broadcast.lite");
        this.f4723c = (LinearLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.invite_empty, "id", "invite_empty")), LinearLayout.class, "com.byted.broadcast.lite");
        this.d = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.invite_empty_hint, "id", "invite_empty_hint")), TextView.class, "com.byted.broadcast.lite");
        this.f4722b = new e();
        RecyclerView recyclerView = this.f4721a;
        if (recyclerView != null) {
            recyclerView.setLayoutManager((RecyclerView.LayoutManager) ZeusTransformUtils.preCheckCast(new LinearLayoutManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(recyclerView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), RecyclerView.LayoutManager.class, "com.byted.broadcast.lite"));
            recyclerView.setAdapter((RecyclerView.Adapter) ZeusTransformUtils.preCheckCast(this.f4722b, RecyclerView.Adapter.class, "com.byted.broadcast.lite"));
        }
        e eVar = this.f4722b;
        if (eVar != null) {
            eVar.a(this.i);
            eVar.a(d.class, (c) ZeusTransformUtils.preCheckCast(new FriendsInviteItemBinder(this.h, (Function1) ZeusTransformUtils.preCheckCast(new a(), Function1.class, "com.byted.broadcast.lite")), c.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(d dVar) {
        if (dVar.m == 1) {
            ((BaseTalkInviteListContract.a) ZeusTransformUtils.preCheckCast(this.mPresenter, BaseTalkInviteListContract.a.class, "com.byted.broadcast.lite")).inviteAudience(dVar, 1);
            String str = this.g ? "administrator" : "anchor";
            User a2 = dVar.a();
            l.b(a2, "playerInfo.user");
            String id = a2.getId();
            l.b(id, "playerInfo.user.id");
            j.a(str, id, "mutual_page", (Boolean) null, 8, (Object) null);
            return;
        }
        ((BaseTalkInviteListContract.a) ZeusTransformUtils.preCheckCast(this.mPresenter, BaseTalkInviteListContract.a.class, "com.byted.broadcast.lite")).inviteFriend(dVar);
    }

    public final void b() {
        if (this.f || com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.b()) {
            ((BaseTalkInviteListContract.a) ZeusTransformUtils.preCheckCast(this.mPresenter, BaseTalkInviteListContract.a.class, "com.byted.broadcast.lite")).fetchInviteList(this.f || com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.b());
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteListContract.b
    public void onFailed(Throwable throwable) {
        InteractAudienceListCallback interactAudienceListCallback;
        l.d(throwable, "throwable");
        e eVar = this.f4722b;
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(eVar != null ? eVar.a() : null, Collection.class, "com.byted.broadcast.lite");
        if (!(collection == null || collection.isEmpty()) || (interactAudienceListCallback = this.j) == null) {
            return;
        }
        interactAudienceListCallback.b();
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteListContract.b
    public void onInviteListUpdate(i iVar) {
        l.d(iVar, "data");
        if (getView() == null) {
            return;
        }
        List<? extends d> list = iVar.a;
        l.b(list, "data.mPlayerInfo");
        a(list);
    }

    private final void a(List<? extends d> list) {
        InteractAudienceListCallback interactAudienceListCallback;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        e eVar = this.f4722b;
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(eVar != null ? eVar.a() : null, Collection.class, "com.byted.broadcast.lite");
        boolean z = true;
        if ((collection == null || collection.isEmpty()) && (interactAudienceListCallback = this.j) != null) {
            interactAudienceListCallback.a();
        }
        Collection collection2 = (Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite");
        if (collection2 != null && !collection2.isEmpty()) {
            z = false;
        }
        if (z) {
            LinearLayout linearLayout = this.f4723c;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            RecyclerView recyclerView = this.f4721a;
            if (recyclerView != null) {
                recyclerView.setVisibility(8);
            }
            TextView textView = this.d;
            if (textView != null) {
                textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_video_talk_apply_empty_v2, "string", "ttlive_interact_video_talk_apply_empty_v2")), CharSequence.class, "com.byted.broadcast.lite"));
                return;
            }
            return;
        }
        LinearLayout linearLayout2 = this.f4723c;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
        RecyclerView recyclerView2 = this.f4721a;
        if (recyclerView2 != null) {
            recyclerView2.setVisibility(0);
        }
        this.i.clear();
        this.i.addAll((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite"));
        e eVar2 = this.f4722b;
        if (eVar2 != null) {
            eVar2.notifyDataSetChanged();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteListContract.b
    public void onInviteFriendSuccess(User user, String inviteeType, String recommendReason) {
        l.d(user, "user");
        l.d(inviteeType, "inviteeType");
        l.d(recommendReason, "recommendReason");
        d dVar = (d) ZeusTransformUtils.preCheckCast((Object) null, d.class, "com.byted.broadcast.lite");
        int i = -1;
        int i2 = 0;
        for (Object obj : (Iterable) ZeusTransformUtils.preCheckCast(this.i, Iterable.class, "com.byted.broadcast.lite")) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                s.b();
            }
            d dVar2 = (d) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite");
            User a2 = dVar2.a();
            l.b(a2, "v.user");
            if (l.a(a2.getId(), user.getId())) {
                i = i2;
                dVar = dVar2;
            }
            i2 = i3;
        }
        if (dVar != null) {
            dVar.l = br.a();
            e eVar = this.f4722b;
            if (eVar != null) {
                eVar.notifyItemChanged(i);
            }
        }
    }
}

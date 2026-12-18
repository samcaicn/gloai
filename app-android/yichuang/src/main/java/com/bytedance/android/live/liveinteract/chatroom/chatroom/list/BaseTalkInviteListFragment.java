package com.bytedance.android.live.liveinteract.chatroom.chatroom.list;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.OnlineFriendsCircleContainer;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteListContract;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.util.InviteFriendsLogger;
import com.bytedance.android.live.liveinteract.plantform.a.h;
import com.bytedance.android.live.liveinteract.plantform.model.f;
import com.bytedance.android.live.liveinteract.plantform.model.i;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.utils.br;
import com.bytedance.android.livesdk.utils.bs;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Lists;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.s;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.u;

/* compiled from: BaseTalkInviteListFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010_\u001a\b\u0012\u0004\u0012\u00020\u000f0`2\f\u0010a\u001a\b\u0012\u0004\u0012\u00020\u000f0`H\u0002J\b\u0010b\u001a\u00020cH\u0016J\u0010\u0010d\u001a\u00020e2\u0006\u0010f\u001a\u00020\u000fH\u0002J\b\u0010g\u001a\u00020\bH&J\b\u0010h\u001a\u00020eH\u0016J\u0012\u0010i\u001a\u00020j2\b\u0010k\u001a\u0004\u0018\u00010lH\u0016J&\u0010m\u001a\u0004\u0018\u0001022\u0006\u0010n\u001a\u00020o2\b\u0010p\u001a\u0004\u0018\u00010q2\b\u0010k\u001a\u0004\u0018\u00010lH\u0016J\u0010\u0010r\u001a\u00020j2\u0006\u0010s\u001a\u00020tH\u0016J\u0016\u0010u\u001a\u00020j2\f\u0010v\u001a\b\u0012\u0004\u0012\u00020\u000f0`H\u0016J\u0010\u0010w\u001a\u00020j2\u0006\u0010x\u001a\u00020yH\u0016J \u0010z\u001a\u00020j2\u0006\u0010{\u001a\u00020|2\u0006\u0010}\u001a\u00020e2\u0006\u0010~\u001a\u00020eH\u0016J\u0011\u0010\u007f\u001a\u00020j2\u0007\u0010a\u001a\u00030\u0080\u0001H\u0016J\u001c\u0010\u0081\u0001\u001a\u00020j2\u0007\u0010\u0082\u0001\u001a\u0002022\b\u0010k\u001a\u0004\u0018\u00010lH\u0016J\t\u0010\u0083\u0001\u001a\u00020jH\u0004J\u0012\u0010\u0084\u0001\u001a\u00020j2\u0007\u0010\u0085\u0001\u001a\u00020\u0016H\u0016R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019R\u0012\u0010\u001c\u001a\u00020\u0016X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0017R\u0012\u0010\u001d\u001a\u00020\u0016X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0017R\u0012\u0010\u001e\u001a\u00020\u0016X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0017R\u0014\u0010\u001f\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0017R\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u001c\u0010%\u001a\u0004\u0018\u00010&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001c\u0010+\u001a\u0004\u0018\u00010,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001c\u00101\u001a\u0004\u0018\u000102X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001c\u00107\u001a\u0004\u0018\u00010,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010.\"\u0004\b9\u00100R\u001c\u0010:\u001a\u0004\u0018\u00010;X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001c\u0010@\u001a\u0004\u0018\u00010AX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u001c\u0010F\u001a\u0004\u0018\u00010AX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010C\"\u0004\bH\u0010ER\u001a\u0010I\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010\u0017\"\u0004\bK\u0010\u0019R\u001c\u0010L\u001a\u0004\u0018\u00010MX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u001c\u0010R\u001a\u0004\u0018\u000102X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u00104\"\u0004\bT\u00106R\u001c\u0010U\u001a\u0004\u0018\u00010VX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\u001a\u0010[\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\\X¦\u0004¢\u0006\u0006\u001a\u0004\b]\u0010^¨\u0006\u0086\u0001"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkInviteListFragment;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkInviteListContract$View;", "()V", "adapterCallback", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/ListCallback;", "getAdapterCallback", "()Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/ListCallback;", "audienceLastIndex", "", "getAudienceLastIndex", "()I", "setAudienceLastIndex", "(I)V", "audienceList", "", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "getAudienceList", "()Ljava/util/List;", "friendList", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/FriendsData;", "getFriendList", "isAdmin", "", "()Z", "setAdmin", "(Z)V", "isAnchor", "setAnchor", "isAudio", "isEqualOn", "isKtvOn", "isOnline", "list", "Ljava/util/LinkedList;", "", "getList", "()Ljava/util/LinkedList;", "mAdapter", "Lme/drakeet/multitype/MultiTypeAdapter;", "getMAdapter", "()Lme/drakeet/multitype/MultiTypeAdapter;", "setMAdapter", "(Lme/drakeet/multitype/MultiTypeAdapter;)V", "mEmpty", "Landroid/widget/LinearLayout;", "getMEmpty", "()Landroid/widget/LinearLayout;", "setMEmpty", "(Landroid/widget/LinearLayout;)V", "mEmptyIv", "Landroid/view/View;", "getMEmptyIv", "()Landroid/view/View;", "setMEmptyIv", "(Landroid/view/View;)V", "mError", "getMError", "setMError", "mFriendAvatars", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/OnlineFriendsCircleContainer;", "getMFriendAvatars", "()Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/OnlineFriendsCircleContainer;", "setMFriendAvatars", "(Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/OnlineFriendsCircleContainer;)V", "mInviteHint", "Landroid/widget/TextView;", "getMInviteHint", "()Landroid/widget/TextView;", "setMInviteHint", "(Landroid/widget/TextView;)V", "mInviteTv", "getMInviteTv", "setMInviteTv", "mIsShowShareBtn", "getMIsShowShareBtn", "setMIsShowShareBtn", "mRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "getMRecyclerView", "()Landroid/support/v7/widget/RecyclerView;", "setMRecyclerView", "(Landroid/support/v7/widget/RecyclerView;)V", "mRefreshProgress", "getMRefreshProgress", "setMRefreshProgress", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "setRoom", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "userCenter", "Lcom/bytedance/android/live/liveinteract/plantform/base/ILinkUserInfoCenter;", "getUserCenter", "()Lcom/bytedance/android/live/liveinteract/plantform/base/ILinkUserInfoCenter;", "filterSelfOnInvitePage", "", "data", "getHeight", "", "getInterestedInviteeType", "", "info", "getScene", "getTitle", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onFailed", "throwable", "", "onFetchInviteSuccess", "linkPlayerInfos", "onFetchOnlineFriendsSuccess", "body", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/model/AnchorFriendsBody;", "onInviteFriendSuccess", "user", "Lcom/bytedance/android/live/base/model/user/User;", "inviteeType", "recommendReason", "onInviteListUpdate", "Lcom/bytedance/android/live/liveinteract/plantform/model/PlayerInfoListData;", "onViewCreated", "view", "refreshList", "setUserVisibleHint", "isVisibleToUser", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteListFragment, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class BaseTalkInviteListFragment extends BaseTalkInviteListContract.b {
    private HashMap _$_findViewCache;
    private int audienceLastIndex;
    private boolean isAnchor;
    private me.a.a.e mAdapter;
    private LinearLayout mEmpty;
    private View mEmptyIv;
    private LinearLayout mError;
    private OnlineFriendsCircleContainer mFriendAvatars;
    private TextView mInviteHint;
    private TextView mInviteTv;
    private boolean mIsShowShareBtn;
    private RecyclerView mRecyclerView;
    private View mRefreshProgress;
    private Room room;
    private final LinkedList<Object> list = new LinkedList<>();
    private boolean isAdmin = ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().h();
    private final List<com.bytedance.android.live.liveinteract.plantform.model.d> audienceList = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
    private final List<FriendsData> friendList = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteListContract.b
    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteListContract.b
    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this._$_findViewCache.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public abstract ListCallback getAdapterCallback();

    public abstract int getScene();

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public String getTitle() {
        return "";
    }

    public abstract h<com.bytedance.android.live.liveinteract.plantform.model.d> getUserCenter();

    public abstract boolean isAudio();

    public abstract boolean isEqualOn();

    public abstract boolean isKtvOn();

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteListContract.b, com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* compiled from: BaseTalkInviteListFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "info", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "invoke", "com/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkInviteListFragment$onViewCreated$2$2"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.h$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b extends m implements Function1<com.bytedance.android.live.liveinteract.plantform.model.d, ab> {
        b() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(com.bytedance.android.live.liveinteract.plantform.model.d dVar) {
            l.d(dVar, "info");
            User a2 = dVar.a();
            if (a2 != null) {
                BaseTalkInviteListFragment.access$getMPresenter$p(BaseTalkInviteListFragment.this).inviteFriend(dVar);
                InviteFriendsLogger inviteFriendsLogger = InviteFriendsLogger.f4774a;
                boolean isAudio = BaseTalkInviteListFragment.this.isAudio();
                String id = a2.getId();
                l.b(id, "it.id");
                InviteFriendsLogger.a(inviteFriendsLogger, isAudio, id, dVar.j, "icon", "mutual", (int[]) null, 32, (Object) null);
            }
        }
    }

    /* compiled from: BaseTalkInviteListFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "invoke", "com/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkInviteListFragment$onViewCreated$2$3"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.h$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c extends m implements Function0<ab> {
        c() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            int size = ((Collection) ZeusTransformUtils.preCheckCast(BaseTalkInviteListFragment.this.getList(), Collection.class, "com.byted.broadcast.lite")).size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    i = -1;
                    break;
                } else if (l.a(BaseTalkInviteListFragment.this.getList().get(i), RoomInviteMoreData.f4764a)) {
                    break;
                } else {
                    i++;
                }
            }
            if (i > 0 && BaseTalkInviteListFragment.this.getAudienceList().size() > 10) {
                BaseTalkInviteListFragment.this.getList().remove(i);
                BaseTalkInviteListFragment.this.getList().addAll(i, (Collection) ZeusTransformUtils.preCheckCast(BaseTalkInviteListFragment.this.getAudienceList().subList(10, BaseTalkInviteListFragment.this.getAudienceList().size()), Collection.class, "com.byted.broadcast.lite"));
            }
            me.a.a.e mAdapter = BaseTalkInviteListFragment.this.getMAdapter();
            if (mAdapter != null) {
                mAdapter.notifyDataSetChanged();
            }
        }
    }

    /* compiled from: BaseTalkInviteListFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.h$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class d extends m implements Function0<ab> {

        /* renamed from: a, reason: collision with root package name */
        public static final d f4719a = new d();

        d() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            au.a("该功能暂不支持");
        }
    }

    public static final /* synthetic */ BaseTalkInviteListContract.a access$getMPresenter$p(BaseTalkInviteListFragment baseTalkInviteListFragment) {
        return (BaseTalkInviteListContract.a) ZeusTransformUtils.preCheckCast(baseTalkInviteListFragment.mPresenter, BaseTalkInviteListContract.a.class, "com.byted.broadcast.lite");
    }

    public final RecyclerView getMRecyclerView() {
        return this.mRecyclerView;
    }

    public final void setMRecyclerView(RecyclerView recyclerView) {
        this.mRecyclerView = recyclerView;
    }

    public final me.a.a.e getMAdapter() {
        return this.mAdapter;
    }

    public final void setMAdapter(me.a.a.e eVar) {
        this.mAdapter = eVar;
    }

    public final LinearLayout getMError() {
        return this.mError;
    }

    public final void setMError(LinearLayout linearLayout) {
        this.mError = linearLayout;
    }

    public final LinearLayout getMEmpty() {
        return this.mEmpty;
    }

    public final void setMEmpty(LinearLayout linearLayout) {
        this.mEmpty = linearLayout;
    }

    public final LinkedList<Object> getList() {
        return this.list;
    }

    public final boolean getMIsShowShareBtn() {
        return this.mIsShowShareBtn;
    }

    public final void setMIsShowShareBtn(boolean z) {
        this.mIsShowShareBtn = z;
    }

    public final Room getRoom() {
        return this.room;
    }

    public final void setRoom(Room room) {
        this.room = room;
    }

    /* renamed from: isAnchor, reason: from getter */
    public final boolean getIsAnchor() {
        return this.isAnchor;
    }

    public final void setAnchor(boolean z) {
        this.isAnchor = z;
    }

    /* renamed from: isAdmin, reason: from getter */
    public final boolean getIsAdmin() {
        return this.isAdmin;
    }

    public final void setAdmin(boolean z) {
        this.isAdmin = z;
    }

    public final View getMRefreshProgress() {
        return this.mRefreshProgress;
    }

    public final void setMRefreshProgress(View view) {
        this.mRefreshProgress = view;
    }

    public final TextView getMInviteTv() {
        return this.mInviteTv;
    }

    public final void setMInviteTv(TextView textView) {
        this.mInviteTv = textView;
    }

    public final TextView getMInviteHint() {
        return this.mInviteHint;
    }

    public final void setMInviteHint(TextView textView) {
        this.mInviteHint = textView;
    }

    public final View getMEmptyIv() {
        return this.mEmptyIv;
    }

    public final void setMEmptyIv(View view) {
        this.mEmptyIv = view;
    }

    public final OnlineFriendsCircleContainer getMFriendAvatars() {
        return this.mFriendAvatars;
    }

    public final void setMFriendAvatars(OnlineFriendsCircleContainer onlineFriendsCircleContainer) {
        this.mFriendAvatars = onlineFriendsCircleContainer;
    }

    public final List<com.bytedance.android.live.liveinteract.plantform.model.d> getAudienceList() {
        return this.audienceList;
    }

    public final List<FriendsData> getFriendList() {
        return this.friendList;
    }

    public final int getAudienceLastIndex() {
        return this.audienceLastIndex;
    }

    public final void setAudienceLastIndex(int i) {
        this.audienceLastIndex = i;
    }

    private final boolean isOnline() {
        List c2;
        String b2 = ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b();
        h<com.bytedance.android.live.liveinteract.plantform.model.d> userCenter = getUserCenter();
        if (userCenter == null || (c2 = userCenter.c()) == null) {
            return false;
        }
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(c2, Iterable.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(iterable, Collection.class) && ((Collection) ZeusTransformUtils.preCheckCast(iterable, Collection.class, "com.byted.broadcast.lite")).isEmpty()) {
            return false;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            com.bytedance.android.live.liveinteract.plantform.model.d dVar = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
            l.b(dVar, "it");
            User a2 = dVar.a();
            l.b(a2, "it.user");
            if (l.a(a2.getId(), b2)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        IService a2 = com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class);
        l.b(a2, "ServiceManager.getServic…IRoomService::class.java)");
        Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a2, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        this.room = currentRoom;
        this.isAnchor = l.a(currentRoom != null ? currentRoom.getOwnerUserId() : null, ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        l.d(inflater, "inflater");
        return ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_interact_base_talk_invite_list, "layout", "ttlive_dialog_interact_base_talk_invite_list"), container, false, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        l.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.mRecyclerView = (RecyclerView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.rlv, "id", "rlv")), RecyclerView.class, "com.byted.broadcast.lite");
        this.mError = (LinearLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.error, "id", "error")), LinearLayout.class, "com.byted.broadcast.lite");
        this.mEmpty = (LinearLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.empty, "id", "empty")), LinearLayout.class, "com.byted.broadcast.lite");
        this.mAdapter = new me.a.a.e();
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager((RecyclerView.LayoutManager) ZeusTransformUtils.preCheckCast(new LinearLayoutManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(recyclerView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), RecyclerView.LayoutManager.class, "com.byted.broadcast.lite"));
            recyclerView.setAdapter((RecyclerView.Adapter) ZeusTransformUtils.preCheckCast(this.mAdapter, RecyclerView.Adapter.class, "com.byted.broadcast.lite"));
        }
        me.a.a.e eVar = this.mAdapter;
        if (eVar != null) {
            eVar.a((List) ZeusTransformUtils.preCheckCast(this.list, List.class, "com.byted.broadcast.lite"));
            eVar.a(InviteMoreData.class, (me.a.a.c) ZeusTransformUtils.preCheckCast(new InviteMoreItemBinder(getScene(), isAudio(), (Function0) ZeusTransformUtils.preCheckCast(d.f4719a, Function0.class, "com.byted.broadcast.lite")), me.a.a.c.class, "com.byted.broadcast.lite"));
            eVar.a(FriendsData.class, (me.a.a.c) ZeusTransformUtils.preCheckCast(new FriendsItemBinder(isAudio(), (Function1) ZeusTransformUtils.preCheckCast(new b(), Function1.class, "com.byted.broadcast.lite")), me.a.a.c.class, "com.byted.broadcast.lite"));
            eVar.a(RoomInviteMoreData.class, (me.a.a.c) ZeusTransformUtils.preCheckCast(new RoomInviteMoreItemBinder((Function0) ZeusTransformUtils.preCheckCast(new c(), Function0.class, "com.byted.broadcast.lite")), me.a.a.c.class, "com.byted.broadcast.lite"));
        }
        view.findViewById(ZeusTransformUtils.mapRes(R.id.refresh, "id", "refresh")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new e(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        this.mRefreshProgress = view.findViewById(ZeusTransformUtils.mapRes(R.id.userlist_refresh_progress, "id", "userlist_refresh_progress"));
        View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.invite_tv, "id", "invite_tv"));
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(findViewById, TextView.class, "com.byted.broadcast.lite");
        textView.setVisibility(8);
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_invite_audience_button, "string", "ttlive_interact_invite_audience_button")), CharSequence.class, "com.byted.broadcast.lite"));
        textView.setBackground(ContextCompat.getDrawable((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(textView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_talk_video_invite, "drawable", "ttlive_bg_talk_video_invite")));
        this.mInviteTv = (TextView) ZeusTransformUtils.preCheckCast(findViewById, TextView.class, "com.byted.broadcast.lite");
        View findViewById2 = view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_hint, "id", "tv_hint"));
        ((TextView) ZeusTransformUtils.preCheckCast(findViewById2, TextView.class, "com.byted.broadcast.lite")).setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_talk_invite_friend_empty, "string", "ttlive_interact_talk_invite_friend_empty")), CharSequence.class, "com.byted.broadcast.lite"));
        this.mInviteHint = (TextView) ZeusTransformUtils.preCheckCast(findViewById2, TextView.class, "com.byted.broadcast.lite");
        this.mEmptyIv = view.findViewById(ZeusTransformUtils.mapRes(R.id.empty_iv, "id", "empty_iv"));
        this.mFriendAvatars = (OnlineFriendsCircleContainer) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.friends_avatars, "id", "friends_avatars")), OnlineFriendsCircleContainer.class, "com.byted.broadcast.lite");
    }

    /* compiled from: BaseTalkInviteListFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.h$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BaseTalkInviteListFragment.access$getMPresenter$p(BaseTalkInviteListFragment.this).fetchInviteList(BaseTalkInviteListFragment.this.getIsAnchor() || com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.b());
        }
    }

    private final String getInterestedInviteeType(com.bytedance.android.live.liveinteract.plantform.model.d dVar) {
        List list = dVar.r;
        l.b(list, "info.tags");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite")).iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            f fVar = (f) ZeusTransformUtils.preCheckCast(it.next(), glide.class, "com.byted.broadcast.lite");
            if (fVar.a == 2) {
                z = true;
            } else if (fVar.a == 3) {
                z2 = true;
            }
        }
        return z ? "mutual" : z2 ? "fans" : "none";
    }

    @Override // androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            recyclerView.setNestedScrollingEnabled(isVisibleToUser);
        }
        RecyclerView recyclerView2 = this.mRecyclerView;
        if (recyclerView2 != null) {
            recyclerView2.requestLayout();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteListContract.b
    public void onFailed(Throwable throwable) {
        l.d(throwable, "throwable");
        if (getView() == null) {
            return;
        }
        throwable.printStackTrace();
        this.mIsShowShareBtn = false;
        LinearLayout linearLayout = this.mEmpty;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
        LinearLayout linearLayout2 = this.mError;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(0);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteListContract.b
    public void onInviteListUpdate(i iVar) {
        l.d(iVar, "data");
        if (getView() != null) {
            Collection collection = (Collection) ZeusTransformUtils.preCheckCast(iVar.a, Collection.class, "com.byted.broadcast.lite");
            if (collection == null || collection.isEmpty()) {
                LinearLayout linearLayout = this.mEmpty;
                if (linearLayout != null) {
                    linearLayout.setVisibility(0);
                }
                LinearLayout linearLayout2 = this.mError;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(8);
                }
                RecyclerView recyclerView = this.mRecyclerView;
                if (recyclerView != null) {
                    recyclerView.setVisibility(8);
                    return;
                }
                return;
            }
            LinearLayout linearLayout3 = this.mEmpty;
            if (linearLayout3 != null) {
                linearLayout3.setVisibility(8);
            }
            LinearLayout linearLayout4 = this.mError;
            if (linearLayout4 != null) {
                linearLayout4.setVisibility(8);
            }
            RecyclerView recyclerView2 = this.mRecyclerView;
            if (recyclerView2 != null) {
                recyclerView2.setVisibility(0);
            }
            this.audienceList.clear();
            this.friendList.clear();
            this.audienceLastIndex = 0;
            List list = iVar.a;
            if (list == null) {
                list = s.a();
            }
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                com.bytedance.android.live.liveinteract.plantform.model.d dVar = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
                int i = dVar.m;
                if (i == 1) {
                    List<com.bytedance.android.live.liveinteract.plantform.model.d> list2 = this.audienceList;
                    l.b(dVar, "it");
                    list2.add(dVar);
                } else if (i == 2) {
                    List<FriendsData> list3 = this.friendList;
                    l.b(dVar, "it");
                    list3.add(new FriendsData(dVar));
                }
            }
            LinkedList<Object> linkedList = this.list;
            linkedList.clear();
            linkedList.add(InviteMoreData.f4759a);
            this.audienceLastIndex++;
            if (!((Collection) ZeusTransformUtils.preCheckCast(this.audienceList, Collection.class, "com.byted.broadcast.lite")).isEmpty()) {
                if (getScene() == 4) {
                    if (this.audienceList.size() > 10) {
                        linkedList.addAll((Collection) ZeusTransformUtils.preCheckCast(this.audienceList.subList(0, 10), Collection.class, "com.byted.broadcast.lite"));
                        this.audienceLastIndex += 10;
                        linkedList.add(RoomInviteMoreData.f4764a);
                    } else {
                        linkedList.addAll((Collection) ZeusTransformUtils.preCheckCast(this.audienceList, Collection.class, "com.byted.broadcast.lite"));
                        this.audienceLastIndex += this.audienceList.size();
                    }
                } else if (this.audienceList.size() > 3) {
                    linkedList.addAll((Collection) ZeusTransformUtils.preCheckCast(this.audienceList.subList(0, 3), Collection.class, "com.byted.broadcast.lite"));
                    this.audienceLastIndex += 3;
                    linkedList.add(RoomInviteMoreData.f4764a);
                    if (this.isAnchor) {
                        InviteFriendsLogger.f4774a.b(isAudio());
                    }
                } else {
                    linkedList.addAll((Collection) ZeusTransformUtils.preCheckCast(this.audienceList, Collection.class, "com.byted.broadcast.lite"));
                    this.audienceLastIndex += this.audienceList.size();
                }
            }
            if (!((Collection) ZeusTransformUtils.preCheckCast(this.friendList, Collection.class, "com.byted.broadcast.lite")).isEmpty()) {
                linkedList.addAll((Collection) ZeusTransformUtils.preCheckCast(this.friendList, Collection.class, "com.byted.broadcast.lite"));
            }
            me.a.a.e eVar = this.mAdapter;
            if (eVar != null) {
                eVar.notifyDataSetChanged();
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteListContract.b
    public void onInviteFriendSuccess(User user, String inviteeType, String recommendReason) {
        List list;
        l.d(user, "user");
        l.d(inviteeType, "inviteeType");
        l.d(recommendReason, "recommendReason");
        com.bytedance.android.live.liveinteract.plantform.model.d dVar = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
        int i = -1;
        if (!((Collection) ZeusTransformUtils.preCheckCast(this.friendList, Collection.class, "com.byted.broadcast.lite")).isEmpty()) {
            int i2 = 0;
            for (Object obj : (Iterable) ZeusTransformUtils.preCheckCast(this.list, Iterable.class, "com.byted.broadcast.lite")) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    s.b();
                }
                if (ZeusTransformUtils.instanceOf(obj, FriendsData.class)) {
                    User a2 = ((FriendsData) ZeusTransformUtils.preCheckCast(obj, FriendsData.class, "com.byted.broadcast.lite")).getF4742a().a();
                    l.b(a2, "v.info.user");
                    if (l.a(a2.getId(), user.getId())) {
                        dVar = ((FriendsData) ZeusTransformUtils.preCheckCast(obj, FriendsData.class, "com.byted.broadcast.lite")).getF4742a();
                        i = i2;
                    }
                }
                i2 = i3;
            }
        }
        if (dVar != null) {
            SettingKey settingKey = LiveConfigSettingKeys.INVITE_PANEL_ENABLE_CALLING_ICON;
            l.b(settingKey, "LiveConfigSettingKeys.IN…PANEL_ENABLE_CALLING_ICON");
            Object value = settingKey.getValue();
            l.b(value, "LiveConfigSettingKeys.IN…ENABLE_CALLING_ICON.value");
            if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue() && dVar.j && (list = dVar.r) != null) {
                Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it.hasNext()) {
                    if (((f) ZeusTransformUtils.preCheckCast(it.next(), glide.class, "com.byted.broadcast.lite")).a == 2) {
                        dVar.A = true;
                    }
                }
            }
            dVar.l = br.a();
        }
        me.a.a.e eVar = this.mAdapter;
        if (eVar != null) {
            eVar.notifyItemChanged(i);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteListContract.b
    public void onFetchInviteSuccess(List<? extends com.bytedance.android.live.liveinteract.plantform.model.d> linkPlayerInfos) {
        List<? extends com.bytedance.android.live.liveinteract.plantform.model.d> list = (List) ZeusTransformUtils.wrapperContextForParams(linkPlayerInfos, List.class, "com.byted.broadcast.lite");
        l.d(list, "linkPlayerInfos");
        if (getView() == null) {
            return;
        }
        List<com.bytedance.android.live.liveinteract.plantform.model.d> filterSelfOnInvitePage = filterSelfOnInvitePage(list);
        if (Lists.isEmpty(filterSelfOnInvitePage)) {
            ((BaseTalkInviteListContract.a) ZeusTransformUtils.preCheckCast(this.mPresenter, BaseTalkInviteListContract.a.class, "com.byted.broadcast.lite")).fetchOnlineFriends();
            return;
        }
        this.list.clear();
        SearchData searchData = new SearchData();
        if (getScene() != 4) {
            this.list.add(searchData);
        }
        this.mIsShowShareBtn = false;
        this.list.addAll((Collection) ZeusTransformUtils.preCheckCast(filterSelfOnInvitePage, Collection.class, "com.byted.broadcast.lite"));
        me.a.a.e eVar = this.mAdapter;
        if (eVar != null) {
            eVar.notifyDataSetChanged();
        }
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            recyclerView.setVisibility(0);
        }
        LinearLayout linearLayout = this.mEmpty;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        LinearLayout linearLayout2 = this.mError;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteListContract.b
    public void onFetchOnlineFriendsSuccess(com.bytedance.android.live.liveinteract.chatroom.chatroom.f_.b bVar) {
        User owner;
        l.d(bVar, "body");
        LinearLayout linearLayout = this.mEmpty;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        LinearLayout linearLayout2 = this.mError;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
        Room room = this.room;
        if ((room != null && (owner = room.getOwner()) != null && owner.getSecret() == 1) || (!this.isAnchor && this.isAdmin)) {
            View view = this.mEmptyIv;
            if (view != null) {
                view.setVisibility(0);
            }
            OnlineFriendsCircleContainer onlineFriendsCircleContainer = this.mFriendAvatars;
            if (onlineFriendsCircleContainer != null) {
                onlineFriendsCircleContainer.setVisibility(8);
                return;
            }
            return;
        }
        this.mIsShowShareBtn = true;
        if (Lists.isEmpty(bVar.f4771a)) {
            View view2 = this.mEmptyIv;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            TextView textView = this.mInviteTv;
            if (textView != null) {
                textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_invite_audience_button, "string", "ttlive_interact_invite_audience_button")), CharSequence.class, "com.byted.broadcast.lite"));
            }
        } else {
            View view3 = this.mEmptyIv;
            if (view3 != null) {
                view3.setVisibility(8);
            }
            OnlineFriendsCircleContainer onlineFriendsCircleContainer2 = this.mFriendAvatars;
            if (onlineFriendsCircleContainer2 != null) {
                onlineFriendsCircleContainer2.a(bVar.f4771a);
            }
            OnlineFriendsCircleContainer onlineFriendsCircleContainer3 = this.mFriendAvatars;
            if (onlineFriendsCircleContainer3 != null) {
                onlineFriendsCircleContainer3.setVisibility(0);
            }
            TextView textView2 = this.mInviteTv;
            if (textView2 != null) {
                textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_invite_friends_button, "string", "ttlive_interact_invite_friends_button")), CharSequence.class, "com.byted.broadcast.lite"));
            }
        }
        TextView textView3 = this.mInviteHint;
        if (textView3 != null) {
            textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(bVar.f4772b, CharSequence.class, "com.byted.broadcast.lite"));
        }
        TextView textView4 = this.mInviteTv;
        if (textView4 != null) {
            textView4.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_invite_friends_button, "string", "ttlive_interact_invite_friends_button")), CharSequence.class, "com.byted.broadcast.lite"));
        }
        TextView textView5 = this.mInviteTv;
        if (textView5 != null) {
            textView5.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new a(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: BaseTalkInviteListFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.h$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            User owner;
            HashMap hashMap = new HashMap();
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            Room room = BaseTalkInviteListFragment.this.getRoom();
            map.put("live_type", (room == null || !room.isLiveTypeAudio()) ? "video_live" : "voice_live");
            Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            Room room2 = BaseTalkInviteListFragment.this.getRoom();
            map2.put("anchor_id", String.valueOf((room2 == null || (owner = room2.getOwner()) == null) ? null : owner.getId()));
            Map map3 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            Room room3 = BaseTalkInviteListFragment.this.getRoom();
            map3.put("room_id", String.valueOf(room3 != null ? Long.valueOf(room3.getId()) : null));
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("request_page", "invite");
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("function_type", BaseTalkInviteListFragment.this.isEqualOn() ? "party" : "radio");
            com.bytedance.android.livesdk.log.h.a().a("livesdk_anchor_invite_user_button_click", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[0]);
            BaseTalkInviteListContract.a access$getMPresenter$p = BaseTalkInviteListFragment.access$getMPresenter$p(BaseTalkInviteListFragment.this);
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(BaseTalkInviteListFragment.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            if (context != null) {
                access$getMPresenter$p.showShareDialog(1, (Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, "com.byted.broadcast.lite"));
                BaseTalkInviteListFragment.this.mDialog.dismiss();
                return;
            }
            throw new u("null cannot be cast to non-null type android.app.Activity");
        }
    }

    private final List<com.bytedance.android.live.liveinteract.plantform.model.d> filterSelfOnInvitePage(List<? extends com.bytedance.android.live.liveinteract.plantform.model.d> data) {
        List list = (List) ZeusTransformUtils.wrapperContextForParams(data, List.class, "com.byted.broadcast.lite");
        String b2 = ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b();
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
        for (Object obj : iterable) {
            l.b(((com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite")).a(), "it.user");
            if (!l.a(r4.getId(), b2)) {
                collection.add(obj);
            }
        }
        return (List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public float getHeight() {
        return ay.c(bs.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) * 1.2f) - 48;
    }

    public final void refreshList() {
        if (com.bytedance.android.live.liveinteract.chatroom.chatroom.util.b.a(this.isAnchor)) {
            ((BaseTalkInviteListContract.a) ZeusTransformUtils.preCheckCast(this.mPresenter, BaseTalkInviteListContract.a.class, "com.byted.broadcast.lite")).fetchInviteList(this.isAnchor || com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.b());
        } else {
            ((BaseTalkInviteListContract.a) ZeusTransformUtils.preCheckCast(this.mPresenter, BaseTalkInviteListContract.a.class, "com.byted.broadcast.lite")).fetchList();
        }
    }
}

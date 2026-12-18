package com.bytedance.android.live.liveinteract.chatroom.chatroom.list;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.OnlineFriendsCircleContainer;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.BaseRefreshLayout;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListContract;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livesdk.chatroom.ui.DoubleColorBallAnimationView;
import com.bytedance.android.livesdk.log.h;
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
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: BaseTalkApplyListFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0017\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010X\u001a\b\u0012\u0004\u0012\u00020Z0Y2\f\u0010[\u001a\b\u0012\u0004\u0012\u00020Z0YJ\b\u0010\\u001a\u00020]H\u0016J\b\u0010^\u001a\u00020_H\u0016J\u0010\u0010`\u001a\u00020a2\u0006\u0010b\u001a\u00020\u0003H\u0016J\b\u0010c\u001a\u00020\u0003H\u0002J\u0016\u0010d\u001a\u00020a2\f\u0010e\u001a\b\u0012\u0004\u0012\u00020Z0YH\u0016J\u0016\u0010f\u001a\u00020a2\f\u0010e\u001a\b\u0012\u0004\u0012\u00020Z0YH\u0016J\u0012\u0010g\u001a\u00020a2\b\u0010h\u001a\u0004\u0018\u00010iH\u0016J&\u0010j\u001a\u0004\u0018\u00010G2\u0006\u0010k\u001a\u00020l2\b\u0010m\u001a\u0004\u0018\u00010n2\b\u0010h\u001a\u0004\u0018\u00010iH\u0016J\b\u0010o\u001a\u00020aH\u0016J\u0010\u0010p\u001a\u00020a2\u0006\u0010q\u001a\u00020rH\u0016J.\u0010s\u001a\u00020a2\f\u0010e\u001a\b\u0012\u0004\u0012\u00020Z0Y2\u0006\u0010t\u001a\u00020u2\u0006\u0010b\u001a\u00020\u00032\u0006\u0010v\u001a\u00020_H\u0016J\u0016\u0010w\u001a\u00020a2\f\u0010e\u001a\b\u0012\u0004\u0012\u00020Z0YH\u0016J\u0010\u0010x\u001a\u00020a2\u0006\u0010y\u001a\u00020zH\u0016J\b\u0010{\u001a\u00020aH\u0016J\u0018\u0010|\u001a\u00020a2\u0006\u0010}\u001a\u00020A2\u0006\u0010~\u001a\u00020uH\u0002J\u0010\u0010\u007f\u001a\u00020a2\u0006\u0010q\u001a\u00020rH\u0016J\u0012\u0010\u0080\u0001\u001a\u00020a2\u0007\u0010\u0081\u0001\u001a\u00020uH\u0016J\u001c\u0010\u0082\u0001\u001a\u00020a2\u0007\u0010\u0083\u0001\u001a\u00020G2\b\u0010h\u001a\u0004\u0018\u00010iH\u0016J\u0010\u0010\u0084\u0001\u001a\u00020a2\u0007\u0010\u0085\u0001\u001a\u00020_J\u0012\u0010\u0086\u0001\u001a\u00020a2\u0007\u0010\u0087\u0001\u001a\u00020\u0003H\u0016J%\u0010\u0088\u0001\u001a\b\u0012\u0004\u0012\u00020\u00160Y2\f\u0010e\u001a\b\u0012\u0004\u0012\u00020Z0Y2\u0006\u0010b\u001a\u00020\u0003H\u0002J\u001b\u0010\u0089\u0001\u001a\u00020a2\u0007\u0010\u008a\u0001\u001a\u00020\u00032\u0007\u0010\u008b\u0001\u001a\u00020\u0003H\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0004R\u001a\u0010\u0012\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0010\"\u0004\b\u0013\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0010R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\u001f\u001a\u0004\u0018\u00010 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001c\u0010%\u001a\u0004\u0018\u00010&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001c\u0010+\u001a\u0004\u0018\u00010 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\"\"\u0004\b-\u0010$R\u001c\u0010.\u001a\u0004\u0018\u00010/X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001c\u00104\u001a\u0004\u0018\u000105X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001c\u0010:\u001a\u0004\u0018\u000105X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u00107\"\u0004\b<\u00109R\u001a\u0010=\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u0010\"\u0004\b?\u0010\u0004R\u001c\u0010@\u001a\u0004\u0018\u00010AX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u001c\u0010F\u001a\u0004\u0018\u00010GX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u001c\u0010L\u001a\u0004\u0018\u00010MX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u001c\u0010R\u001a\u0004\u0018\u00010SX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010U\"\u0004\bV\u0010W¨\u0006\u008c\u0001"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkApplyListFragment;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkApplyListContract$View;", "isAudio", "", "(Z)V", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "getDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "setDataCenter", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "handler", "Landroid/os/Handler;", "getHandler", "()Landroid/os/Handler;", "isAdmin", "()Z", "setAdmin", "isAnchor", "setAnchor", "list", "Ljava/util/LinkedList;", "", "getList", "()Ljava/util/LinkedList;", "mAdapter", "Lme/drakeet/multitype/MultiTypeAdapter;", "getMAdapter", "()Lme/drakeet/multitype/MultiTypeAdapter;", "setMAdapter", "(Lme/drakeet/multitype/MultiTypeAdapter;)V", "mEmpty", "Landroid/widget/LinearLayout;", "getMEmpty", "()Landroid/widget/LinearLayout;", "setMEmpty", "(Landroid/widget/LinearLayout;)V", "mEmptyIv", "Landroid/widget/ImageView;", "getMEmptyIv", "()Landroid/widget/ImageView;", "setMEmptyIv", "(Landroid/widget/ImageView;)V", "mError", "getMError", "setMError", "mFriendAvatars", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/OnlineFriendsCircleContainer;", "getMFriendAvatars", "()Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/OnlineFriendsCircleContainer;", "setMFriendAvatars", "(Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/OnlineFriendsCircleContainer;)V", "mInviteHint", "Landroid/widget/TextView;", "getMInviteHint", "()Landroid/widget/TextView;", "setMInviteHint", "(Landroid/widget/TextView;)V", "mInviteTv", "getMInviteTv", "setMInviteTv", "mIsShowShareBtn", "getMIsShowShareBtn", "setMIsShowShareBtn", "mRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "getMRecyclerView", "()Landroid/support/v7/widget/RecyclerView;", "setMRecyclerView", "(Landroid/support/v7/widget/RecyclerView;)V", "mRefreshProgress", "Landroid/view/View;", "getMRefreshProgress", "()Landroid/view/View;", "setMRefreshProgress", "(Landroid/view/View;)V", "mSwipeRefreshLayout", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/refreshlayout/BaseRefreshLayout;", "getMSwipeRefreshLayout", "()Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/refreshlayout/BaseRefreshLayout;", "setMSwipeRefreshLayout", "(Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/refreshlayout/BaseRefreshLayout;)V", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "setRoom", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "filterSelfOnInvitePage", "", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "data", "getHeight", "", "getTitle", "", "hasSearchMore", "", "hasMore", "isEqualOn", "onCheckApplySuccess", "linkPlayerInfos", "onCheckInviteSuccess", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onDestroy", "onFailed", "throwable", "", "onFetchApplySuccess", "totalCount", "", "nextCursor", "onFetchOldApplySuccess", "onFetchOnlineFriendsSuccess", "body", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/model/AnchorFriendsBody;", "onResume", "onScroll", "rv", "state", "onSendCallFail", "onSendLinkCallSuccess", "result", "onViewCreated", "view", "revertApplyUserFromAdapterList", "uid", "setUserVisibleHint", "isVisibleToUser", "updateAdapterItemList", "updateAutoApplyModeTipsState", "isError", "dataEmpty", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListFragment, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class BaseTalkApplyListFragment extends BaseTalkApplyListContract.b {
    private HashMap _$_findViewCache;
    private com.bytedance.ies.sdk.widgets.a dataCenter;
    private boolean isAnchor;
    private final boolean isAudio;
    private me.a.a.e mAdapter;
    private LinearLayout mEmpty;
    private ImageView mEmptyIv;
    private LinearLayout mError;
    private OnlineFriendsCircleContainer mFriendAvatars;
    private TextView mInviteHint;
    private TextView mInviteTv;
    private boolean mIsShowShareBtn;
    private RecyclerView mRecyclerView;
    private View mRefreshProgress;
    private BaseRefreshLayout mSwipeRefreshLayout;
    private Room room;
    private final LinkedList<Object> list = new LinkedList<>();
    private final Handler handler = new Handler();
    private boolean isAdmin = ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().h();

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListContract.b
    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListContract.b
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

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public String getTitle() {
        return "";
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListContract.b
    public void hasSearchMore(boolean hasMore) {
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListContract.b, com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListContract.b
    public void onSendCallFail(Throwable throwable) {
        l.d(throwable, "throwable");
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListContract.b
    public void onSendLinkCallSuccess(int result) {
    }

    public void updateAutoApplyModeTipsState(boolean isError, boolean dataEmpty) {
    }

    public BaseTalkApplyListFragment(boolean z) {
        this.isAudio = z;
    }

    public static final /* synthetic */ BaseTalkApplyListContract.a access$getMPresenter$p(BaseTalkApplyListFragment baseTalkApplyListFragment) {
        return (BaseTalkApplyListContract.a) ZeusTransformUtils.preCheckCast(baseTalkApplyListFragment.mPresenter, BaseTalkApplyListContract.a.class, "com.byted.broadcast.lite");
    }

    public final BaseRefreshLayout getMSwipeRefreshLayout() {
        return this.mSwipeRefreshLayout;
    }

    public final void setMSwipeRefreshLayout(BaseRefreshLayout baseRefreshLayout) {
        this.mSwipeRefreshLayout = baseRefreshLayout;
    }

    public final LinkedList<Object> getList() {
        return this.list;
    }

    public final View getMRefreshProgress() {
        return this.mRefreshProgress;
    }

    public final void setMRefreshProgress(View view) {
        this.mRefreshProgress = view;
    }

    public final RecyclerView getMRecyclerView() {
        return this.mRecyclerView;
    }

    public final void setMRecyclerView(RecyclerView recyclerView) {
        this.mRecyclerView = recyclerView;
    }

    public final LinearLayout getMEmpty() {
        return this.mEmpty;
    }

    public final void setMEmpty(LinearLayout linearLayout) {
        this.mEmpty = linearLayout;
    }

    public final LinearLayout getMError() {
        return this.mError;
    }

    public final void setMError(LinearLayout linearLayout) {
        this.mError = linearLayout;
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

    public final ImageView getMEmptyIv() {
        return this.mEmptyIv;
    }

    public final void setMEmptyIv(ImageView imageView) {
        this.mEmptyIv = imageView;
    }

    public final OnlineFriendsCircleContainer getMFriendAvatars() {
        return this.mFriendAvatars;
    }

    public final void setMFriendAvatars(OnlineFriendsCircleContainer onlineFriendsCircleContainer) {
        this.mFriendAvatars = onlineFriendsCircleContainer;
    }

    public final me.a.a.e getMAdapter() {
        return this.mAdapter;
    }

    public final void setMAdapter(me.a.a.e eVar) {
        this.mAdapter = eVar;
    }

    public final com.bytedance.ies.sdk.widgets.a getDataCenter() {
        return this.dataCenter;
    }

    public final void setDataCenter(com.bytedance.ies.sdk.widgets.a aVar) {
        this.dataCenter = aVar;
    }

    /* renamed from: isAudio, reason: from getter */
    public final boolean getIsAudio() {
        return this.isAudio;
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

    public final Handler getHandler() {
        return this.handler;
    }

    /* renamed from: isAdmin, reason: from getter */
    public final boolean getIsAdmin() {
        return this.isAdmin;
    }

    public final void setAdmin(boolean z) {
        this.isAdmin = z;
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        IService a2 = com.bytedance.android.live.m.e.a(m.class);
        l.b(a2, "ServiceManager.getServic…IRoomService::class.java)");
        Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(a2, m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        this.room = currentRoom;
        this.isAnchor = l.a(currentRoom != null ? currentRoom.getOwnerUserId() : null, ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        l.d(inflater, "inflater");
        return ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_interact_base_talk_apply_list, "layout", "ttlive_dialog_interact_base_talk_apply_list"), container, false, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        TextView textView;
        TextView textView2;
        l.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.mSwipeRefreshLayout = (BaseRefreshLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.userlist_swipe_refresh_layout, "id", "userlist_swipe_refresh_layout")), BaseRefreshLayout.class, "com.byted.broadcast.lite");
        this.mRecyclerView = (RecyclerView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.rlv, "id", "rlv")), RecyclerView.class, "com.byted.broadcast.lite");
        this.mRefreshProgress = (View) ZeusTransformUtils.preCheckCast((DoubleColorBallAnimationView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.userlist_refresh_progress, "id", "userlist_refresh_progress")), DoubleColorBallAnimationView.class, "com.byted.broadcast.lite"), View.class, "com.byted.broadcast.lite");
        this.mEmpty = (LinearLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.empty, "id", "empty")), LinearLayout.class, "com.byted.broadcast.lite");
        this.mError = (LinearLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.error, "id", "error")), LinearLayout.class, "com.byted.broadcast.lite");
        this.mInviteTv = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.invite_tv, "id", "invite_tv")), TextView.class, "com.byted.broadcast.lite");
        this.mInviteHint = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.invite_hint, "id", "invite_hint")), TextView.class, "com.byted.broadcast.lite");
        this.mEmptyIv = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.empty_iv, "id", "empty_iv")), ImageView.class, "com.byted.broadcast.lite");
        this.mFriendAvatars = (OnlineFriendsCircleContainer) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.friends_avatars, "id", "friends_avatars")), OnlineFriendsCircleContainer.class, "com.byted.broadcast.lite");
        me.a.a.e eVar = new me.a.a.e();
        this.mAdapter = eVar;
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            recyclerView.setAdapter((RecyclerView.Adapter) ZeusTransformUtils.preCheckCast(eVar, RecyclerView.Adapter.class, "com.byted.broadcast.lite"));
        }
        RecyclerView recyclerView2 = this.mRecyclerView;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager((RecyclerView.LayoutManager) ZeusTransformUtils.preCheckCast(new LinearLayoutManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), RecyclerView.LayoutManager.class, "com.byted.broadcast.lite"));
        }
        me.a.a.e eVar2 = this.mAdapter;
        if (eVar2 != null) {
            eVar2.a((List) ZeusTransformUtils.preCheckCast(this.list, List.class, "com.byted.broadcast.lite"));
        }
        if (!this.isAnchor && this.isAdmin && (textView2 = this.mInviteTv) != null) {
            textView2.setVisibility(8);
        }
        TextView textView3 = this.mInviteTv;
        if (textView3 != null) {
            textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_invite_audience_button, "string", "ttlive_interact_invite_audience_button")), CharSequence.class, "com.byted.broadcast.lite"));
        }
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (context != null && (textView = this.mInviteTv) != null) {
            textView.setBackground(ContextCompat.getDrawable(context, ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_talk_video_invite, "drawable", "ttlive_bg_talk_video_invite")));
        }
        BaseRefreshLayout baseRefreshLayout = this.mSwipeRefreshLayout;
        if (baseRefreshLayout != null) {
            baseRefreshLayout.setmIsDisable(false);
        }
        BaseRefreshLayout baseRefreshLayout2 = this.mSwipeRefreshLayout;
        if (baseRefreshLayout2 != null) {
            baseRefreshLayout2.setOnRefreshListener((BaseRefreshLayout.c) ZeusTransformUtils.preCheckCast(new d(), BaseRefreshLayout.c.class, "com.byted.broadcast.lite"));
        }
        RecyclerView recyclerView3 = this.mRecyclerView;
        if (recyclerView3 != null) {
            recyclerView3.addOnScrollListener((RecyclerView.OnScrollListener) ZeusTransformUtils.preCheckCast(new e(), RecyclerView.OnScrollListener.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: BaseTalkApplyListFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkApplyListFragment$onViewCreated$2", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/refreshlayout/BaseRefreshLayout$OnRefreshListener;", "onFinish", "", "onLoose", "onNormal", "onRefresh", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.b$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class d implements BaseRefreshLayout.c {
        @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.BaseRefreshLayout.c
        public void b() {
        }

        @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.BaseRefreshLayout.c
        public void d() {
        }

        d() {
        }

        @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.BaseRefreshLayout.c
        public void a() {
            View mRefreshProgress = BaseTalkApplyListFragment.this.getMRefreshProgress();
            if (mRefreshProgress != null) {
                mRefreshProgress.setVisibility(0);
            }
        }

        @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.BaseRefreshLayout.c
        public void c() {
            BaseTalkApplyListFragment.this.getList().clear();
            BaseTalkApplyListContract.a.fetchList$default(BaseTalkApplyListFragment.access$getMPresenter$p(BaseTalkApplyListFragment.this), true, 0L, null, 6, null);
        }
    }

    /* compiled from: BaseTalkApplyListFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkApplyListFragment$onViewCreated$3", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "onScrollStateChanged", "", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "newState", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.b$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class e extends RecyclerView.OnScrollListener {
        e() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            l.d(recyclerView, "recyclerView");
            BaseTalkApplyListFragment.this.onScroll(recyclerView, newState);
            super.onScrollStateChanged(recyclerView, newState);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onScroll(RecyclerView rv, int state) {
        if (state == 0) {
            RecyclerView.LayoutManager layoutManager = rv.getLayoutManager();
            if (layoutManager == null) {
                throw new u("null cannot be cast to non-null type android.support.v7.widget.LinearLayoutManager");
            }
            if (((LinearLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, LinearLayoutManager.class, "com.byted.broadcast.lite")).findLastVisibleItemPosition() >= r8.getItemCount() - 1) {
                BaseTalkApplyListContract.a.fetchList$default((BaseTalkApplyListContract.a) ZeusTransformUtils.preCheckCast(this.mPresenter, BaseTalkApplyListContract.a.class, "com.byted.broadcast.lite"), false, 0L, null, 6, null);
            }
        }
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        ((BaseTalkApplyListContract.a) ZeusTransformUtils.preCheckCast(this.mPresenter, BaseTalkApplyListContract.a.class, "com.byted.broadcast.lite")).checkApply();
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListContract.b
    public void onFetchApplySuccess(List<? extends com.bytedance.android.live.liveinteract.plantform.model.d> linkPlayerInfos, int totalCount, boolean hasMore, String nextCursor) {
        List<? extends com.bytedance.android.live.liveinteract.plantform.model.d> list = (List) ZeusTransformUtils.wrapperContextForParams(linkPlayerInfos, List.class, "com.byted.broadcast.lite");
        l.d(list, "linkPlayerInfos");
        l.d(nextCursor, "nextCursor");
        if (getView() == null) {
            return;
        }
        BaseRefreshLayout baseRefreshLayout = this.mSwipeRefreshLayout;
        if (baseRefreshLayout != null && baseRefreshLayout.getG()) {
            this.handler.postDelayed((Runnable) ZeusTransformUtils.preCheckCast(new a(baseRefreshLayout), Runnable.class, "com.byted.broadcast.lite"), 1000L);
        }
        this.mIsShowShareBtn = false;
        me.a.a.e eVar = this.mAdapter;
        if (eVar != null) {
            eVar.a(updateAdapterItemList(list, hasMore));
        }
        me.a.a.e eVar2 = this.mAdapter;
        if (eVar2 != null) {
            eVar2.notifyDataSetChanged();
        }
        if (Lists.isEmpty((List) ZeusTransformUtils.preCheckCast(this.list, List.class, "com.byted.broadcast.lite"))) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                recyclerView.setVisibility(8);
            }
            LinearLayout linearLayout = this.mEmpty;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            LinearLayout linearLayout2 = this.mError;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(8);
            }
        } else {
            RecyclerView recyclerView2 = this.mRecyclerView;
            if (recyclerView2 != null) {
                recyclerView2.setVisibility(0);
            }
            LinearLayout linearLayout3 = this.mEmpty;
            if (linearLayout3 != null) {
                linearLayout3.setVisibility(8);
            }
            LinearLayout linearLayout4 = this.mError;
            if (linearLayout4 != null) {
                linearLayout4.setVisibility(8);
            }
        }
        updateAutoApplyModeTipsState(false, Lists.isEmpty((List) ZeusTransformUtils.preCheckCast(this.list, List.class, "com.byted.broadcast.lite")));
        this.handler.postDelayed((Runnable) ZeusTransformUtils.preCheckCast(new b(hasMore), Runnable.class, "com.byted.broadcast.lite"), 100L);
    }

    /* compiled from: BaseTalkApplyListFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ BaseRefreshLayout f4677a;

        a(BaseRefreshLayout baseRefreshLayout) {
            this.f4677a = baseRefreshLayout;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f4677a.c();
        }
    }

    /* compiled from: BaseTalkApplyListFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f4679b;

        b(boolean z) {
            this.f4679b = z;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f4679b) {
                RecyclerView mRecyclerView = BaseTalkApplyListFragment.this.getMRecyclerView();
                RecyclerView.LayoutManager layoutManager = mRecyclerView != null ? mRecyclerView.getLayoutManager() : null;
                if (layoutManager == null) {
                    throw new u("null cannot be cast to non-null type android.support.v7.widget.LinearLayoutManager");
                }
                if (((LinearLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, LinearLayoutManager.class, "com.byted.broadcast.lite")).findLastVisibleItemPosition() >= r0.getItemCount() - 1) {
                    BaseTalkApplyListContract.a.fetchList$default(BaseTalkApplyListFragment.access$getMPresenter$p(BaseTalkApplyListFragment.this), false, 0L, null, 6, null);
                }
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListContract.b
    public void onFetchOldApplySuccess(List<? extends com.bytedance.android.live.liveinteract.plantform.model.d> linkPlayerInfos) {
        List list = (List) ZeusTransformUtils.wrapperContextForParams(linkPlayerInfos, List.class, "com.byted.broadcast.lite");
        l.d(list, "linkPlayerInfos");
        if (getView() == null) {
            return;
        }
        this.list.clear();
        this.list.addAll((Collection) ZeusTransformUtils.preCheckCast(list, Collection.class, "com.byted.broadcast.lite"));
        if (Lists.isEmpty(list)) {
            return;
        }
        this.mIsShowShareBtn = false;
        me.a.a.e eVar = this.mAdapter;
        if (eVar != null) {
            eVar.a((List) ZeusTransformUtils.preCheckCast(this.list, List.class, "com.byted.broadcast.lite"));
        }
        me.a.a.e eVar2 = this.mAdapter;
        if (eVar2 != null) {
            eVar2.notifyDataSetChanged();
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
        updateAutoApplyModeTipsState(false, false);
    }

    private final List<Object> updateAdapterItemList(List<? extends com.bytedance.android.live.liveinteract.plantform.model.d> linkPlayerInfos, boolean hasMore) {
        User a2;
        List list = (List) ZeusTransformUtils.wrapperContextForParams(linkPlayerInfos, List.class, "com.byted.broadcast.lite");
        if (Lists.isEmpty(list)) {
            return (List) ZeusTransformUtils.preCheckCast(this.list, List.class, "com.byted.broadcast.lite");
        }
        LinkedList linkedList = new LinkedList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.bytedance.android.live.liveinteract.plantform.model.d dVar = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
            boolean z = false;
            Iterator<Object> it2 = this.list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                if (ZeusTransformUtils.instanceOf(next, com.bytedance.android.live.liveinteract.plantform.model.d.class)) {
                    User a3 = ((com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(next, com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite")).a();
                    String str = null;
                    String id = a3 != null ? a3.getId() : null;
                    if (dVar != null && (a2 = dVar.a()) != null) {
                        str = a2.getId();
                    }
                    if (l.a(id, str)) {
                        z = true;
                        break;
                    }
                }
            }
            if (!z) {
                linkedList.add(dVar);
            }
        }
        this.list.addAll((Collection) ZeusTransformUtils.preCheckCast(linkedList, Collection.class, "com.byted.broadcast.lite"));
        return (List) ZeusTransformUtils.preCheckCast(this.list, List.class, "com.byted.broadcast.lite");
    }

    public final List<com.bytedance.android.live.liveinteract.plantform.model.d> filterSelfOnInvitePage(List<? extends com.bytedance.android.live.liveinteract.plantform.model.d> data) {
        List list = (List) ZeusTransformUtils.wrapperContextForParams(data, List.class, "com.byted.broadcast.lite");
        l.d(list, "data");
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

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.handler.removeCallbacksAndMessages(null);
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListContract.b
    public void onCheckApplySuccess(List<? extends com.bytedance.android.live.liveinteract.plantform.model.d> linkPlayerInfos) {
        List list = (List) ZeusTransformUtils.wrapperContextForParams(linkPlayerInfos, List.class, "com.byted.broadcast.lite");
        l.d(list, "linkPlayerInfos");
        if (Lists.isEmpty(list)) {
            ((BaseTalkApplyListContract.a) ZeusTransformUtils.preCheckCast(this.mPresenter, BaseTalkApplyListContract.a.class, "com.byted.broadcast.lite")).checkInvite();
        } else {
            BaseTalkApplyListContract.a.fetchList$default((BaseTalkApplyListContract.a) ZeusTransformUtils.preCheckCast(this.mPresenter, BaseTalkApplyListContract.a.class, "com.byted.broadcast.lite"), true, 0L, null, 6, null);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListContract.b
    public void onCheckInviteSuccess(List<? extends com.bytedance.android.live.liveinteract.plantform.model.d> linkPlayerInfos) {
        List list = (List) ZeusTransformUtils.wrapperContextForParams(linkPlayerInfos, List.class, "com.byted.broadcast.lite");
        l.d(list, "linkPlayerInfos");
        if (Lists.isEmpty(list)) {
            ((BaseTalkApplyListContract.a) ZeusTransformUtils.preCheckCast(this.mPresenter, BaseTalkApplyListContract.a.class, "com.byted.broadcast.lite")).fetchOnlineFriends();
            return;
        }
        this.mIsShowShareBtn = false;
        LinearLayout linearLayout = this.mEmpty;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
        LinearLayout linearLayout2 = this.mError;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
        TextView textView = this.mInviteTv;
        if (textView != null) {
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_invite_audience_button, "string", "ttlive_interact_invite_audience_button")), CharSequence.class, "com.byted.broadcast.lite"));
        }
        TextView textView2 = this.mInviteHint;
        if (textView2 != null) {
            textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_invite_audience_hint, "string", "ttlive_interact_invite_audience_hint")), CharSequence.class, "com.byted.broadcast.lite"));
        }
        updateAutoApplyModeTipsState(false, true);
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListContract.b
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
        updateAutoApplyModeTipsState(false, true);
        Room room = this.room;
        if ((room != null && (owner = room.getOwner()) != null && owner.getSecret() == 1) || (!this.isAnchor && this.isAdmin)) {
            ImageView imageView = this.mEmptyIv;
            if (imageView != null) {
                imageView.setVisibility(0);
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
            ImageView imageView2 = this.mEmptyIv;
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
            TextView textView = this.mInviteTv;
            if (textView != null) {
                textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_invite_audience_button, "string", "ttlive_interact_invite_audience_button")), CharSequence.class, "com.byted.broadcast.lite"));
            }
        } else {
            ImageView imageView3 = this.mEmptyIv;
            if (imageView3 != null) {
                imageView3.setVisibility(8);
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
            textView5.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new c(bVar), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: BaseTalkApplyListFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkApplyListFragment$onFetchOnlineFriendsSuccess$1$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c implements View.OnClickListener {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.bytedance.android.live.liveinteract.chatroom.chatroom.f_.b f4681b;

        c(com.bytedance.android.live.liveinteract.chatroom.chatroom.f_.b bVar) {
            this.f4681b = bVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            String str;
            User owner;
            HashMap hashMap = new HashMap();
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            Room room = BaseTalkApplyListFragment.this.getRoom();
            map.put("live_type", (room == null || !room.isLiveTypeAudio()) ? "video_live" : "voice_live");
            Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            Room room2 = BaseTalkApplyListFragment.this.getRoom();
            map2.put("anchor_id", String.valueOf((room2 == null || (owner = room2.getOwner()) == null) ? null : owner.getId()));
            Map map3 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            Room room3 = BaseTalkApplyListFragment.this.getRoom();
            map3.put("room_id", String.valueOf(room3 != null ? Long.valueOf(room3.getId()) : null));
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("request_page", "apply");
            Map map4 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            if (com.bytedance.android.live.liveinteract.plantform.a.d.a_.a() != null) {
                str = "audience";
            } else {
                str = BaseTalkApplyListFragment.this.isEqualOn() ? "party" : "radio";
            }
            map4.put("function_type", str);
            h.a().a("livesdk_anchor_invite_user_button_click", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[0]);
            BaseTalkApplyListContract.a access$getMPresenter$p = BaseTalkApplyListFragment.access$getMPresenter$p(BaseTalkApplyListFragment.this);
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(BaseTalkApplyListFragment.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            if (context != null) {
                access$getMPresenter$p.showShareDialog(0, (Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, "com.byted.broadcast.lite"));
                BaseTalkApplyListFragment.this.mDialog.dismiss();
                return;
            }
            throw new u("null cannot be cast to non-null type android.app.Activity");
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListContract.b
    public void onFailed(Throwable throwable) {
        l.d(throwable, "throwable");
        if (getView() == null) {
            return;
        }
        throwable.printStackTrace();
        this.mIsShowShareBtn = false;
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
        LinearLayout linearLayout = this.mEmpty;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        LinearLayout linearLayout2 = this.mError;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(0);
        }
        updateAutoApplyModeTipsState(true, false);
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public float getHeight() {
        return ay.c(bs.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) * 1.2f) - 48;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isEqualOn() {
        IService a2 = com.bytedance.android.live.m.e.a(IInteractService.class);
        l.b(a2, "ServiceManager.getServic…eractService::class.java)");
        return ((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene() == 12;
    }

    public final void revertApplyUserFromAdapterList(String uid) {
        l.d(uid, "uid");
        int size = ((Collection) ZeusTransformUtils.preCheckCast(this.list, Collection.class, "com.byted.broadcast.lite")).size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            }
            Object obj = this.list.get(i);
            l.b(obj, "list[i]");
            if (ZeusTransformUtils.instanceOf(obj, com.bytedance.android.live.liveinteract.plantform.model.d.class)) {
                User a2 = ((com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite")).a();
                l.b(a2, "cur.user");
                if (l.a(a2.getId(), uid)) {
                    break;
                }
            }
            i++;
        }
        if (i < 0 || i >= this.list.size()) {
            return;
        }
        Object obj2 = this.list.get(i);
        l.b(obj2, "list[revertIndex]");
        if (ZeusTransformUtils.instanceOf(obj2, com.bytedance.android.live.liveinteract.plantform.model.d.class)) {
            ((com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(obj2, com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite")).D = true;
        }
        me.a.a.e eVar = this.mAdapter;
        if (eVar != null) {
            eVar.notifyItemChanged(i);
        }
    }
}

package com.bytedance.android.live.liveinteract.chatroom.chatroom.list;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.CustomOnlineFriendsCircleContainer;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewbinder.LinkApplyUserViewBinder;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListContract;
import com.bytedance.android.live.liveinteract.interact.audience.c.v2.InteractAudienceListCallback;
import com.bytedance.android.live.liveinteract.plantform.d.i;
import com.bytedance.android.live.liveinteract.plantform.d.x;
import com.bytedance.android.livesdk.u.c.s;
import com.bytedance.android.livesdk.u.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.StringUtils;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: BaseTalkApplyListFragmentV2.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Ò\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\b\u0017\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010|\u001a\u00020*H\u0002J\b\u0010}\u001a\u00020*H\u0002J\b\u0010~\u001a\u00020\u007fH\u0016J\t\u0010\u0080\u0001\u001a\u00020\u000eH\u0016J\u0011\u0010\u0081\u0001\u001a\u00030\u0082\u00012\u0007\u0010\u0083\u0001\u001a\u00020\u0015J\b\u0010\u0084\u0001\u001a\u00030\u0082\u0001J\b\u0010\u0085\u0001\u001a\u00030\u0082\u0001J\u0013\u0010\u0086\u0001\u001a\u00030\u0082\u00012\u0007\u0010\u0087\u0001\u001a\u00020*H\u0016J\b\u0010\u0088\u0001\u001a\u00030\u0082\u0001J\u001a\u0010\u0089\u0001\u001a\u00030\u0082\u00012\u000e\u0010\u008a\u0001\u001a\t\u0012\u0004\u0012\u00020\u00150\u008b\u0001H\u0016J\u001a\u0010\u008c\u0001\u001a\u00030\u0082\u00012\u000e\u0010\u008a\u0001\u001a\t\u0012\u0004\u0012\u00020\u00150\u008b\u0001H\u0016J\u0016\u0010\u008d\u0001\u001a\u00030\u0082\u00012\n\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008f\u0001H\u0016J.\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u0091\u00012\b\u0010\u0092\u0001\u001a\u00030\u0093\u00012\n\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0095\u00012\n\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008f\u0001H\u0016J\n\u0010\u0096\u0001\u001a\u00030\u0082\u0001H\u0016J\u0014\u0010\u0097\u0001\u001a\u00030\u0082\u00012\b\u0010\u0098\u0001\u001a\u00030\u0099\u0001H\u0016J5\u0010\u009a\u0001\u001a\u00030\u0082\u00012\u000e\u0010\u008a\u0001\u001a\t\u0012\u0004\u0012\u00020\u00150\u008b\u00012\u0007\u0010\u009b\u0001\u001a\u00020\u00042\u0007\u0010\u0087\u0001\u001a\u00020*2\u0007\u0010\u009c\u0001\u001a\u00020\u000eH\u0016J\u001a\u0010\u009d\u0001\u001a\u00030\u0082\u00012\u000e\u0010\u008a\u0001\u001a\t\u0012\u0004\u0012\u00020\u00150\u008b\u0001H\u0016J\u0014\u0010\u009e\u0001\u001a\u00030\u0082\u00012\b\u0010\u009f\u0001\u001a\u00030 \u0001H\u0016J\u0014\u0010¡\u0001\u001a\u00030\u0082\u00012\b\u0010\u0098\u0001\u001a\u00030\u0099\u0001H\u0016J\u0013\u0010¢\u0001\u001a\u00030\u0082\u00012\u0007\u0010£\u0001\u001a\u00020\u0004H\u0016J\b\u0010¤\u0001\u001a\u00030\u0082\u0001J \u0010¥\u0001\u001a\u00030\u0082\u00012\b\u0010¦\u0001\u001a\u00030\u0091\u00012\n\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008f\u0001H\u0016J\u0011\u0010§\u0001\u001a\u00030\u0082\u00012\u0007\u0010¨\u0001\u001a\u00020\u000eJ\u001a\u0010©\u0001\u001a\u00030\u0082\u00012\u000e\u0010ª\u0001\u001a\t\u0012\u0004\u0012\u00020\u00150\u008b\u0001H\u0002J\u001a\u0010«\u0001\u001a\u00030\u0082\u00012\u000e\u0010\u008a\u0001\u001a\t\u0012\u0004\u0012\u00020\u00150\u008b\u0001H\u0002J\n\u0010¬\u0001\u001a\u00030\u0082\u0001H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\nX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0006\"\u0004\b\u001c\u0010\bR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001c\u0010#\u001a\u0004\u0018\u00010$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001a\u0010)\u001a\u00020*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001a\u0010/\u001a\u00020*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010,\"\u0004\b0\u0010.R\u001a\u00101\u001a\u00020*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010,\"\u0004\b2\u0010.R\u001a\u00103\u001a\u00020*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010,\"\u0004\b4\u0010.R\u001a\u00105\u001a\u00020*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010,\"\u0004\b6\u0010.R\u001c\u00107\u001a\u0004\u0018\u000108X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001a\u0010=\u001a\u00020>X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u001c\u0010C\u001a\u0004\u0018\u00010DX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u001c\u0010I\u001a\u0004\u0018\u00010DX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010F\"\u0004\bK\u0010HR\u001c\u0010L\u001a\u0004\u0018\u00010MX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u001c\u0010R\u001a\u0004\u0018\u00010DX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010F\"\u0004\bT\u0010HR\u001c\u0010U\u001a\u0004\u0018\u00010VX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\u001c\u0010[\u001a\u0004\u0018\u00010MX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010O\"\u0004\b]\u0010QR\u001c\u0010^\u001a\u0004\u0018\u00010DX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010F\"\u0004\b`\u0010HR\u001c\u0010a\u001a\u0004\u0018\u00010MX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bb\u0010O\"\u0004\bc\u0010QR\u001c\u0010d\u001a\u0004\u0018\u00010eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR\u001c\u0010j\u001a\u0004\u0018\u00010kX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR\u001c\u0010p\u001a\u0004\u0018\u00010qX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR\u001c\u0010v\u001a\u0004\u0018\u00010wX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{¨\u0006\u00ad\u0001"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkApplyListFragmentV2;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkApplyListContract$View;", "()V", "INIT_APPLY_SHOW_COUNT", "", "getINIT_APPLY_SHOW_COUNT", "()I", "setINIT_APPLY_SHOW_COUNT", "(I)V", "MAX_APPLY_PER_PAGE", "", "getMAX_APPLY_PER_PAGE", "()J", "applyDataNextCursor", "", "getApplyDataNextCursor", "()Ljava/lang/String;", "setApplyDataNextCursor", "(Ljava/lang/String;)V", "applyUserCacheList", "Ljava/util/LinkedList;", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "getApplyUserCacheList", "()Ljava/util/LinkedList;", "setApplyUserCacheList", "(Ljava/util/LinkedList;)V", "currentAdapterIndex", "getCurrentAdapterIndex", "setCurrentAdapterIndex", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "getDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "setDataCenter", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "dataLoadCallback", "Lcom/bytedance/android/live/liveinteract/interact/audience/fragment/v2/InteractAudienceListCallback;", "getDataLoadCallback", "()Lcom/bytedance/android/live/liveinteract/interact/audience/fragment/v2/InteractAudienceListCallback;", "setDataLoadCallback", "(Lcom/bytedance/android/live/liveinteract/interact/audience/fragment/v2/InteractAudienceListCallback;)V", "hasMoreApplyData", "", "getHasMoreApplyData", "()Z", "setHasMoreApplyData", "(Z)V", "isAdmin", "setAdmin", "isAnchor", "setAnchor", "isLoadingMore", "setLoadingMore", "isVideo", "setVideo", "mAdapter", "Lme/drakeet/multitype/MultiTypeAdapter;", "getMAdapter", "()Lme/drakeet/multitype/MultiTypeAdapter;", "setMAdapter", "(Lme/drakeet/multitype/MultiTypeAdapter;)V", "mAnchorListener", "Lcom/bytedance/android/live/liveinteract/plantform/core/SimpleAnchorLinkListener;", "getMAnchorListener", "()Lcom/bytedance/android/live/liveinteract/plantform/core/SimpleAnchorLinkListener;", "setMAnchorListener", "(Lcom/bytedance/android/live/liveinteract/plantform/core/SimpleAnchorLinkListener;)V", "mApplyDataPanel", "Landroid/widget/LinearLayout;", "getMApplyDataPanel", "()Landroid/widget/LinearLayout;", "setMApplyDataPanel", "(Landroid/widget/LinearLayout;)V", "mApplyMorePanel", "getMApplyMorePanel", "setMApplyMorePanel", "mApplyMxdCountTv", "Landroid/widget/TextView;", "getMApplyMxdCountTv", "()Landroid/widget/TextView;", "setMApplyMxdCountTv", "(Landroid/widget/TextView;)V", "mCallLinkBtn", "getMCallLinkBtn", "setMCallLinkBtn", "mEmptyView", "Landroid/widget/RelativeLayout;", "getMEmptyView", "()Landroid/widget/RelativeLayout;", "setMEmptyView", "(Landroid/widget/RelativeLayout;)V", "mErrorRefreshBtn", "getMErrorRefreshBtn", "setMErrorRefreshBtn", "mErrorView", "getMErrorView", "setMErrorView", "mMoreHint", "getMMoreHint", "setMMoreHint", "mMoreIcon", "Landroid/widget/ImageView;", "getMMoreIcon", "()Landroid/widget/ImageView;", "setMMoreIcon", "(Landroid/widget/ImageView;)V", "mMoreUserAvatar", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/CustomOnlineFriendsCircleContainer;", "getMMoreUserAvatar", "()Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/CustomOnlineFriendsCircleContainer;", "setMMoreUserAvatar", "(Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/CustomOnlineFriendsCircleContainer;)V", "mRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "getMRecyclerView", "()Landroid/support/v7/widget/RecyclerView;", "setMRecyclerView", "(Landroid/support/v7/widget/RecyclerView;)V", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "setRoom", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "canLoadMore", "checkIsEmptyApplyList", "getHeight", "", "getTitle", "handleAcceptLinkApply", "", "linkPlayerInfo", "handleCloseMoreApplyAction", "handleLoadMoreApplyAction", "hasSearchMore", "hasMore", "loadMoreApplyList", "onCheckApplySuccess", "linkPlayerInfos", "", "onCheckInviteSuccess", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onDestroy", "onFailed", "throwable", "", "onFetchApplySuccess", "totalCount", "nextCursor", "onFetchOldApplySuccess", "onFetchOnlineFriendsSuccess", "body", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/model/AnchorFriendsBody;", "onSendCallFail", "onSendLinkCallSuccess", "result", "onStartFetchApplyList", "onViewCreated", "view", "revertApplyUserFromAdapterList", "uid", "updateApplyAdapterItemList", "playerInfoList", "updateApplyAdapterUI", "updateLoadMore", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class BaseTalkApplyListFragmentV2 extends BaseTalkApplyListContract.b {
    private HashMap A;

    /* renamed from: a, reason: collision with root package name */
    private RecyclerView f4684a;

    /* renamed from: b, reason: collision with root package name */
    private RelativeLayout f4685b;

    /* renamed from: c, reason: collision with root package name */
    private TextView f4686c;
    private LinearLayout d;
    private LinearLayout e;
    private InteractAudienceListCallback f;
    private LinearLayout g;
    private LinearLayout h;
    private TextView i;
    private CustomOnlineFriendsCircleContainer j;
    private TextView k;
    private ImageView l;
    private Room m;
    private me.a.a.e n;
    private com.bytedance.ies.sdk.widgets.a o;
    private int r;
    private boolean t;
    private boolean u;
    private boolean y;
    private final long p = 10;
    private int q = 2;
    private LinkedList<com.bytedance.android.live.liveinteract.plantform.model.d> s = new LinkedList<>();
    private boolean v = true;
    private boolean w = true;
    private String x = "";
    private x z = (x) ZeusTransformUtils.preCheckCast(new a(), x.class, "com.byted.broadcast.lite");

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListContract.b
    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this.A;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListContract.b
    public View _$_findCachedViewById(int i) {
        if (this.A == null) {
            this.A = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.A.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.A.put(Integer.valueOf(i), findViewById);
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

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListContract.b
    public void onCheckApplySuccess(List<? extends com.bytedance.android.live.liveinteract.plantform.model.d> linkPlayerInfos) {
        l.d((List) ZeusTransformUtils.wrapperContextForParams(linkPlayerInfos, List.class, "com.byted.broadcast.lite"), "linkPlayerInfos");
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListContract.b
    public void onCheckInviteSuccess(List<? extends com.bytedance.android.live.liveinteract.plantform.model.d> linkPlayerInfos) {
        l.d((List) ZeusTransformUtils.wrapperContextForParams(linkPlayerInfos, List.class, "com.byted.broadcast.lite"), "linkPlayerInfos");
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListContract.b, com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListContract.b
    public void onFetchOldApplySuccess(List<? extends com.bytedance.android.live.liveinteract.plantform.model.d> linkPlayerInfos) {
        l.d((List) ZeusTransformUtils.wrapperContextForParams(linkPlayerInfos, List.class, "com.byted.broadcast.lite"), "linkPlayerInfos");
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListContract.b
    public void onFetchOnlineFriendsSuccess(com.bytedance.android.live.liveinteract.chatroom.chatroom.f.b bVar) {
        l.d(bVar, "body");
    }

    /* compiled from: BaseTalkApplyListFragmentV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.c$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class d extends m implements Function1<com.bytedance.android.live.liveinteract.plantform.model.d, ab> {
        d() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(com.bytedance.android.live.liveinteract.plantform.model.d dVar) {
            l.d(dVar, "it");
            BaseTalkApplyListFragmentV2.this.a(dVar);
        }
    }

    public static final /* synthetic */ BaseTalkApplyListContract.a a(BaseTalkApplyListFragmentV2 baseTalkApplyListFragmentV2) {
        return (BaseTalkApplyListContract.a) ZeusTransformUtils.preCheckCast(baseTalkApplyListFragmentV2.mPresenter, BaseTalkApplyListContract.a.class, "com.byted.broadcast.lite");
    }

    public final void a(InteractAudienceListCallback interactAudienceListCallback) {
        this.f = (InteractAudienceListCallback) ZeusTransformUtils.wrapperContextForParams(interactAudienceListCallback, InteractAudienceListCallback.class, "com.byted.broadcast.lite");
    }

    /* renamed from: a, reason: from getter */
    public final Room getM() {
        return this.m;
    }

    public final void a(com.bytedance.ies.sdk.widgets.a aVar) {
        this.o = aVar;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getT() {
        return this.t;
    }

    public final void a(boolean z) {
        this.v = z;
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        IService a2 = com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class);
        l.b(a2, "ServiceManager.getServic…IRoomService::class.java)");
        Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a2, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        this.m = currentRoom;
        this.t = l.a(currentRoom != null ? currentRoom.getOwnerUserId() : null, ((com.bytedance.android.live.user.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.b.class), com.bytedance.android.live.user.b.class, "com.byted.broadcast.lite")).user().b());
        this.u = ((com.bytedance.android.live.user.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.b.class), com.bytedance.android.live.user.b.class, "com.byted.broadcast.lite")).user().h();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        l.d(inflater, "inflater");
        return ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_interact_base_talk_apply_list_v2, "layout", "ttlive_dialog_interact_base_talk_apply_list_v2"), container, false, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        com.bytedance.android.live.liveinteract.plantform.a.c a2;
        com.bytedance.android.live.liveinteract.plantform.d.a c2;
        com.bytedance.android.live.liveinteract.plantform.d.b a3;
        l.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.d = (LinearLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.error, "id", "error")), LinearLayout.class, "com.byted.broadcast.lite");
        this.f4685b = (RelativeLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.link_call_empty_panel, "id", "link_call_empty_panel")), RelativeLayout.class, "com.byted.broadcast.lite");
        this.f4686c = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.refresh, "id", "refresh")), TextView.class, "com.byted.broadcast.lite");
        LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.link_call_btn, "id", "link_call_btn")), LinearLayout.class, "com.byted.broadcast.lite");
        this.e = linearLayout;
        if (linearLayout != null) {
            linearLayout.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new b(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        TextView textView = this.f4686c;
        if (textView != null) {
            textView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new c(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        this.f4684a = (RecyclerView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.rlv, "id", "rlv")), RecyclerView.class, "com.byted.broadcast.lite");
        me.a.a.e eVar = new me.a.a.e();
        this.n = eVar;
        RecyclerView recyclerView = this.f4684a;
        if (recyclerView != null) {
            recyclerView.setAdapter((RecyclerView.Adapter) ZeusTransformUtils.preCheckCast(eVar, RecyclerView.Adapter.class, "com.byted.broadcast.lite"));
        }
        RecyclerView recyclerView2 = this.f4684a;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager((RecyclerView.LayoutManager) ZeusTransformUtils.preCheckCast(new LinearLayoutManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), RecyclerView.LayoutManager.class, "com.byted.broadcast.lite"));
        }
        me.a.a.e eVar2 = this.n;
        if (eVar2 != null) {
            eVar2.a((List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite"));
        }
        me.a.a.e eVar3 = this.n;
        if (eVar3 != null) {
            eVar3.a(com.bytedance.android.live.liveinteract.plantform.model.d.class, (me.a.a.c) ZeusTransformUtils.preCheckCast(new LinkApplyUserViewBinder(this.t, (Function1) ZeusTransformUtils.preCheckCast(new d(), Function1.class, "com.byted.broadcast.lite")), me.a.a.c.class, "com.byted.broadcast.lite"));
        }
        this.g = (LinearLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.link_apply_panel, "id", "link_apply_panel")), LinearLayout.class, "com.byted.broadcast.lite");
        this.h = (LinearLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.link_apply_more, "id", "link_apply_more")), LinearLayout.class, "com.byted.broadcast.lite");
        this.j = (CustomOnlineFriendsCircleContainer) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.more_user_avatars, "id", "more_user_avatars")), CustomOnlineFriendsCircleContainer.class, "com.byted.broadcast.lite");
        this.k = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.link_apply_more_hint, "id", "link_apply_more_hint")), TextView.class, "com.byted.broadcast.lite");
        this.l = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.link_apply_more_icon, "id", "link_apply_more_icon")), ImageView.class, "com.byted.broadcast.lite");
        this.i = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.link_apply_message_count, "id", "link_apply_message_count")), TextView.class, "com.byted.broadcast.lite");
        LinearLayout linearLayout2 = this.h;
        if (linearLayout2 != null) {
            linearLayout2.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new e(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        if (this.t) {
            com.bytedance.android.live.liveinteract.plantform.a.d a4 = com.bytedance.android.live.liveinteract.plantform.a.d.a.a();
            if (a4 == null || (a3 = a4.a()) == null) {
                return;
            }
            a3.a((i) ZeusTransformUtils.preCheckCast(this.z, i.class, "com.byted.broadcast.lite"));
            return;
        }
        if (!this.u || (a2 = com.bytedance.android.live.liveinteract.plantform.a.c.a.a()) == null || (c2 = a2.c()) == null) {
            return;
        }
        c2.a((i) ZeusTransformUtils.preCheckCast(this.z, i.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: BaseTalkApplyListFragmentV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (!BaseTalkApplyListFragmentV2.this.getT()) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_talk_call_link_permission, "string", "ttlive_talk_call_link_permission"), 1);
            } else {
                BaseTalkApplyListFragmentV2.a(BaseTalkApplyListFragmentV2.this).sendLinkCall();
            }
        }
    }

    /* compiled from: BaseTalkApplyListFragmentV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BaseTalkApplyListFragmentV2.this.f();
        }
    }

    /* compiled from: BaseTalkApplyListFragmentV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.c$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (BaseTalkApplyListFragmentV2.this.h()) {
                BaseTalkApplyListFragmentV2.this.d();
            } else {
                BaseTalkApplyListFragmentV2.this.c();
            }
        }
    }

    /* compiled from: BaseTalkApplyListFragmentV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkApplyListFragmentV2$mAnchorListener$1", "Lcom/bytedance/android/live/liveinteract/plantform/core/SimpleAnchorLinkListener;", "onPermitFailed", "", "uid", "", "throwable", "", "onPermitSuccess", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a extends x {
        a() {
        }

        public void onPermitSuccess(String uid) {
            l.d(uid, "uid");
            super.onPermitSuccess(uid);
            new Handler(Looper.getMainLooper()).post((Runnable) ZeusTransformUtils.preCheckCast(new RunnableC0114a(uid), Runnable.class, "com.byted.broadcast.lite"));
        }

        /* compiled from: BaseTalkApplyListFragmentV2.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.c$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        static final class RunnableC0114a implements Runnable {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f4689b;

            RunnableC0114a(String str) {
                this.f4689b = str;
            }

            @Override // java.lang.Runnable
            public final void run() {
                BaseTalkApplyListFragmentV2.this.a(this.f4689b);
            }
        }

        public void onPermitFailed(String uid, Throwable throwable) {
            l.d(uid, "uid");
            super.onPermitFailed(uid, throwable);
            if (ZeusTransformUtils.instanceOf(throwable, com.bytedance.android.live.base.c.b.class)) {
                au.a(((com.bytedance.android.live.base.c.b) ZeusTransformUtils.preCheckCast(throwable, com.bytedance.android.live.base.c.b.class, "com.byted.broadcast.lite")).c());
            } else {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_talk_call_link_error, "string", "ttlive_talk_call_link_error"));
            }
        }
    }

    public final void a(String str) {
        l.d(str, "uid");
        int size = ((Collection) ZeusTransformUtils.preCheckCast(this.s, Collection.class, "com.byted.broadcast.lite")).size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            }
            com.bytedance.android.live.liveinteract.plantform.model.d dVar = this.s.get(i);
            l.b(dVar, "applyUserCacheList[i]");
            User a2 = ((com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(dVar, com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite")).a();
            l.b(a2, "applyUserCacheList[i].user");
            if (l.a(a2.getId(), str)) {
                break;
            } else {
                i++;
            }
        }
        if (i < 0 || i >= this.s.size()) {
            return;
        }
        ((com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(this.s.get(i), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite")).D = true;
        me.a.a.e eVar = this.n;
        if (eVar != null) {
            eVar.notifyItemChanged(i);
        }
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onDestroy() {
        com.bytedance.android.live.liveinteract.plantform.a.c a2;
        com.bytedance.android.live.liveinteract.plantform.d.a c2;
        com.bytedance.android.live.liveinteract.plantform.d.b a3;
        super.onDestroy();
        if (this.t) {
            com.bytedance.android.live.liveinteract.plantform.a.d a4 = com.bytedance.android.live.liveinteract.plantform.a.d.a.a();
            if (a4 == null || (a3 = a4.a()) == null) {
                return;
            }
            a3.b((i) ZeusTransformUtils.preCheckCast(this.z, i.class, "com.byted.broadcast.lite"));
            return;
        }
        if (!this.u || (a2 = com.bytedance.android.live.liveinteract.plantform.a.c.a.a()) == null || (c2 = a2.c()) == null) {
            return;
        }
        c2.b((i) ZeusTransformUtils.preCheckCast(this.z, i.class, "com.byted.broadcast.lite"));
    }

    public final void a(com.bytedance.android.live.liveinteract.plantform.model.d dVar) {
        l.d(dVar, "linkPlayerInfo");
        if (this.t) {
            com.bytedance.android.live.liveinteract.plantform.a.d a2 = com.bytedance.android.live.liveinteract.plantform.a.d.a.a();
            if (a2 != null) {
                User a3 = dVar.a();
                l.b(a3, "linkPlayerInfo.user");
                a2.permit(a3);
                return;
            }
            return;
        }
        if (this.u) {
            com.bytedance.android.live.liveinteract.plantform.a.c a4 = com.bytedance.android.live.liveinteract.plantform.a.c.a.a();
            if (a4 != null) {
                a4.a(dVar);
                return;
            }
            return;
        }
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_guest_not_allow_operate_for_talk_room, "string", "ttlive_guest_not_allow_operate_for_talk_room"));
    }

    public final void c() {
        int size = this.s.size();
        int i = this.q;
        if (size < i) {
            i = this.s.size();
        }
        List<com.bytedance.android.live.liveinteract.plantform.model.d> subList = this.s.subList(0, i);
        l.b(subList, "applyUserCacheList.subList(0, endIndex)");
        a((List<? extends com.bytedance.android.live.liveinteract.plantform.model.d>) subList);
    }

    public final void d() {
        if (this.y) {
            return;
        }
        if (this.w) {
            e();
        } else {
            a((List<? extends com.bytedance.android.live.liveinteract.plantform.model.d>) ZeusTransformUtils.preCheckCast(this.s, List.class, "com.byted.broadcast.lite"));
            i();
        }
    }

    public final void e() {
        this.y = true;
        ((BaseTalkApplyListContract.a) ZeusTransformUtils.preCheckCast(this.mPresenter, BaseTalkApplyListContract.a.class, "com.byted.broadcast.lite")).fetchList(false, this.p, this.x);
    }

    public final void f() {
        this.r = 0;
        this.s.clear();
        this.w = true;
        this.x = "";
        this.y = true;
        ((BaseTalkApplyListContract.a) ZeusTransformUtils.preCheckCast(this.mPresenter, BaseTalkApplyListContract.a.class, "com.byted.broadcast.lite")).fetchList(true, this.p, this.x);
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListContract.b
    public void onFetchApplySuccess(List<? extends com.bytedance.android.live.liveinteract.plantform.model.d> linkPlayerInfos, int totalCount, boolean hasMore, String nextCursor) {
        InteractAudienceListCallback interactAudienceListCallback;
        List<? extends com.bytedance.android.live.liveinteract.plantform.model.d> list = (List) ZeusTransformUtils.wrapperContextForParams(linkPlayerInfos, List.class, "com.byted.broadcast.lite");
        l.d(list, "linkPlayerInfos");
        l.d(nextCursor, "nextCursor");
        if (getView() == null) {
            return;
        }
        TextView textView = this.i;
        if (textView != null) {
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_talk_room_call_link_count, "string", "ttlive_talk_room_call_link_count"), Integer.valueOf(totalCount)), CharSequence.class, "com.byted.broadcast.lite"));
        }
        if (this.r == 0 && (interactAudienceListCallback = this.f) != null) {
            interactAudienceListCallback.a();
        }
        this.w = hasMore;
        this.x = nextCursor;
        LinearLayout linearLayout = this.d;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        b(list);
        i();
        this.y = false;
    }

    private final void a(List<? extends com.bytedance.android.live.liveinteract.plantform.model.d> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        this.r = list2.size();
        me.a.a.e eVar = this.n;
        if (eVar != null) {
            eVar.a(list2);
        }
        if (g()) {
            RelativeLayout relativeLayout = this.f4685b;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
            }
            LinearLayout linearLayout = this.g;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
                return;
            }
            return;
        }
        me.a.a.e eVar2 = this.n;
        if (eVar2 != null) {
            eVar2.notifyDataSetChanged();
        }
        RelativeLayout relativeLayout2 = this.f4685b;
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(8);
        }
        LinearLayout linearLayout2 = this.g;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(0);
        }
    }

    private final boolean g() {
        return this.r <= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean h() {
        return this.w || this.r < this.s.size();
    }

    private final void i() {
        if (!h()) {
            if (this.r <= this.q) {
                LinearLayout linearLayout = this.h;
                if (linearLayout != null) {
                    linearLayout.setVisibility(8);
                    return;
                }
                return;
            }
            CustomOnlineFriendsCircleContainer customOnlineFriendsCircleContainer = this.j;
            if (customOnlineFriendsCircleContainer != null) {
                customOnlineFriendsCircleContainer.setVisibility(8);
            }
            TextView textView = this.k;
            if (textView != null) {
                textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_talk_close_message, "string", "ttlive_talk_close_message")), CharSequence.class, "com.byted.broadcast.lite"));
            }
            ImageView imageView = this.l;
            if (imageView != null) {
                imageView.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_pk_userlist_title_collapse, "drawable", "ttlive_ic_pk_userlist_title_collapse"));
                return;
            }
            return;
        }
        TextView textView2 = this.k;
        if (textView2 != null) {
            textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_talk_more_message, "string", "ttlive_talk_more_message")), CharSequence.class, "com.byted.broadcast.lite"));
        }
        ImageView imageView2 = this.l;
        if (imageView2 != null) {
            imageView2.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_pk_userlist_title_expand, "drawable", "ttlive_ic_pk_userlist_title_expand"));
        }
        int i = this.r + 3;
        if (i > this.s.size()) {
            i = this.s.size();
        }
        List<com.bytedance.android.live.liveinteract.plantform.model.d> subList = this.s.subList(this.r, i);
        l.b(subList, "applyUserCacheList.subLi…apterIndex, endUserIndex)");
        List<com.bytedance.android.live.liveinteract.chatroom.chatroom.f.a> list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(subList, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            com.bytedance.android.live.liveinteract.plantform.model.d dVar = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
            com.bytedance.android.live.liveinteract.chatroom.chatroom.f.a aVar = new com.bytedance.android.live.liveinteract.chatroom.chatroom.f.a();
            l.b(dVar, "it");
            aVar.f4769a = dVar.a();
            list.add(aVar);
        }
        if (subList.size() > 0) {
            CustomOnlineFriendsCircleContainer customOnlineFriendsCircleContainer2 = this.j;
            if (customOnlineFriendsCircleContainer2 != null) {
                customOnlineFriendsCircleContainer2.a(list);
            }
            CustomOnlineFriendsCircleContainer customOnlineFriendsCircleContainer3 = this.j;
            if (customOnlineFriendsCircleContainer3 != null) {
                customOnlineFriendsCircleContainer3.setVisibility(0);
            }
        }
    }

    private final void b(List<? extends com.bytedance.android.live.liveinteract.plantform.model.d> list) {
        this.s.addAll((Collection) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), Collection.class, "com.byted.broadcast.lite"));
        int i = this.r;
        if (i == 0) {
            int size = this.s.size();
            int i2 = this.q;
            if (size <= i2) {
                i2 = this.s.size();
            }
            List<com.bytedance.android.live.liveinteract.plantform.model.d> subList = this.s.subList(0, i2);
            l.b(subList, "applyUserCacheList.subList(0, endIndex)");
            a((List<? extends com.bytedance.android.live.liveinteract.plantform.model.d>) subList);
            return;
        }
        int i3 = i + ((int) this.p);
        if (i3 > this.s.size()) {
            i3 = this.s.size();
        }
        List<com.bytedance.android.live.liveinteract.plantform.model.d> subList2 = this.s.subList(0, i3);
        l.b(subList2, "applyUserCacheList.subList(0, endIndex)");
        a((List<? extends com.bytedance.android.live.liveinteract.plantform.model.d>) subList2);
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListContract.b
    public void onSendCallFail(Throwable throwable) {
        l.d(throwable, "throwable");
        if (getView() == null) {
            return;
        }
        if (ZeusTransformUtils.instanceOf(throwable, com.bytedance.android.live.base.c.b.class) && ((com.bytedance.android.live.base.c.b) ZeusTransformUtils.preCheckCast(throwable, com.bytedance.android.live.base.c.b.class, "com.byted.broadcast.lite")).b() == 4004028) {
            if (StringUtils.isEmpty(((com.bytedance.android.live.base.c.b) ZeusTransformUtils.preCheckCast(throwable, com.bytedance.android.live.base.c.b.class, "com.byted.broadcast.lite")).c())) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_talk_call_link_frequently, "string", "ttlive_talk_call_link_frequently"), 1);
            } else {
                au.a(((com.bytedance.android.live.base.c.b) ZeusTransformUtils.preCheckCast(throwable, com.bytedance.android.live.base.c.b.class, "com.byted.broadcast.lite")).c());
            }
            Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
            map.put("live_type", this.v ? "video_live" : "voice_live");
            map.put("function_type", "audience");
            h.a().a("livesdk_anchor_call_up_failure", map, new Object[]{Room.class});
            return;
        }
        throwable.printStackTrace();
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_talk_call_link_error, "string", "ttlive_talk_call_link_error"), 1);
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListContract.b
    public void onSendLinkCallSuccess(int result) {
        if (getView() != null) {
            if (result == 0) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_talk_call_link_success, "string", "ttlive_talk_call_link_success"), 1);
                Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
                map.put("live_type", this.v ? "video_live" : "voice_live");
                map.put("function_type", "audience");
                h.a().a("livesdk_anchor_call_up", map, new Object[]{Room.class, s.class});
                return;
            }
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_talk_call_link_error, "string", "ttlive_talk_call_link_error"), 1);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListContract.b
    public void onFailed(Throwable throwable) {
        InteractAudienceListCallback interactAudienceListCallback;
        l.d(throwable, "throwable");
        this.y = false;
        me.a.a.e eVar = this.n;
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(eVar != null ? eVar.a() : null, Collection.class, "com.byted.broadcast.lite");
        if ((collection == null || collection.isEmpty()) && (interactAudienceListCallback = this.f) != null) {
            interactAudienceListCallback.b();
        }
        if (getView() == null) {
            return;
        }
        throwable.printStackTrace();
        RecyclerView recyclerView = this.f4684a;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
        RelativeLayout relativeLayout = this.f4685b;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        LinearLayout linearLayout = this.d;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListContract.b
    public void hasSearchMore(boolean hasMore) {
        this.w = hasMore;
        this.y = false;
    }
}

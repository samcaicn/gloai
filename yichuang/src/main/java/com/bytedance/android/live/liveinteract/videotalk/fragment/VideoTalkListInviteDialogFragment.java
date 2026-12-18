package com.bytedance.android.live.liveinteract.videotalk.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteListContract;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteListFragment;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.list.ListCallback;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.list.SearchCallback;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.list.SearchData;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.b;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.m;
import com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkAdminService;
import com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkAnchorService;
import com.bytedance.android.live.liveinteract.plantform.core.AdminLinkManager;
import com.bytedance.android.live.liveinteract.plantform.core.AnchorLinkManager;
import com.bytedance.android.live.liveinteract.plantform.core.IAdminLinkListener;
import com.bytedance.android.live.liveinteract.plantform.core.SimpleAnchorLinkListener;
import com.bytedance.android.live.liveinteract.plantform.model.d;
import com.bytedance.android.live.liveinteract.videotalk.adapter.VideoTalkGuestViewBinder;
import com.bytedance.android.live.liveinteract.videotalk.presenter.VideoTalkListInvitePresenter;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdk.chatroom.g_.a_.o;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.utils.bs;
import com.bytedance.ies.sdk.widgets.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.g;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import me.a.a.c;

/* compiled from: VideoTalkListInviteDialogFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000g\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\b\u0018\u0000 22\u00020\u0001:\u00012B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010#\u001a\u00020$H\u0016J\b\u0010%\u001a\u00020&H\u0016J\b\u0010'\u001a\u00020(H\u0016J\u0012\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010,H\u0016J\b\u0010-\u001a\u00020*H\u0016J\b\u0010.\u001a\u00020*H\u0016J\u001a\u0010/\u001a\u00020*2\u0006\u00100\u001a\u0002012\b\u0010+\u001a\u0004\u0018\u00010,H\u0016R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0010\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u0011X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R#\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u001f\u0010 ¨\u00063"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/fragment/VideoTalkListInviteDialogFragment;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkInviteListFragment;", "()V", "adapterCallback", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/ListCallback;", "getAdapterCallback", "()Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/ListCallback;", "adapterSearchCallback", "com/bytedance/android/live/liveinteract/videotalk/fragment/VideoTalkListInviteDialogFragment$adapterSearchCallback$1", "Lcom/bytedance/android/live/liveinteract/videotalk/fragment/VideoTalkListInviteDialogFragment$adapterSearchCallback$1;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "getDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "setDataCenter", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "isAudio", "", "()Z", "isEqualOn", "isKtvOn", "mAnchorListener", "Lcom/bytedance/android/live/liveinteract/plantform/core/SimpleAnchorLinkListener;", "getMAnchorListener", "()Lcom/bytedance/android/live/liveinteract/plantform/core/SimpleAnchorLinkListener;", "setMAnchorListener", "(Lcom/bytedance/android/live/liveinteract/plantform/core/SimpleAnchorLinkListener;)V", "mInviteCallback", "userCenter", "Lcom/bytedance/android/live/liveinteract/plantform/base/ILinkUserInfoCenter;", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "getUserCenter", "()Lcom/bytedance/android/live/liveinteract/plantform/base/ILinkUserInfoCenter;", "userCenter$delegate", "Lkotlin/Lazy;", "getHeight", "", "getScene", "", "getTitle", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onResume", "onViewCreated", "view", "Landroid/view/View;", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class VideoTalkListInviteDialogFragment extends h {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private HashMap _$_findViewCache;
    private a dataCenter;
    private final boolean isAudio;
    private final boolean isKtvOn;
    private SimpleAnchorLinkListener mInviteCallback;
    private final s adapterCallback = (s) ZeusTransformUtils.preCheckCast(new VideoTalkListInviteDialogFragment$adapterCallback$1(this), s.class, "com.byted.broadcast.lite");
    private final g userCenter$delegate = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(VideoTalkListInviteDialogFragment$userCenter$2.INSTANCE, Function0.class, "com.byted.broadcast.lite"));
    private final VideoTalkListInviteDialogFragment$adapterSearchCallback$1 adapterSearchCallback = new v() { // from class: com.bytedance.android.live.liveinteract.videotalk.fragment.VideoTalkListInviteDialogFragment$adapterSearchCallback$1
        public void search() {
            a dataCenter = VideoTalkListInviteDialogFragment.this.getDataCenter();
            if (dataCenter != null) {
                dataCenter.a("data_video_talk_show_invite_list_or_search", true);
            }
        }
    };
    private SimpleAnchorLinkListener mAnchorListener = (SimpleAnchorLinkListener) ZeusTransformUtils.preCheckCast(new SimpleAnchorLinkListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.fragment.VideoTalkListInviteDialogFragment$mAnchorListener$1
        @Override // com.bytedance.android.live.liveinteract.plantform.core.SimpleAnchorLinkListener, com.bytedance.android.live.liveinteract.plantform.core.IAdminLinkListener
        public void onInviteSuccess(String str, o oVar) {
            l.d(str, "uid");
            l.d(oVar, "result");
            super.onInviteSuccess(str, oVar);
        }
    }, SimpleAnchorLinkListener.class, "com.byted.broadcast.lite");

    @JvmStatic
    public static final VideoTalkListInviteDialogFragment newInstance(m.b bVar, a aVar) {
        return INSTANCE.newInstance((m.b) ZeusTransformUtils.wrapperContextForParams(bVar, m.b.class, "com.byted.broadcast.lite"), aVar);
    }

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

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

    public int getScene() {
        return 8;
    }

    public String getTitle() {
        return "";
    }

    public com.bytedance.android.live.liveinteract.plantform.base.h<d> getUserCenter() {
        return (com.bytedance.android.live.liveinteract.plantform.base.h) ZeusTransformUtils.preCheckCast(this.userCenter$delegate.a(), com.bytedance.android.live.liveinteract.plantform.base.h.class, "com.byted.broadcast.lite");
    }

    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public static final /* synthetic */ void access$setMDialog$p(VideoTalkListInviteDialogFragment videoTalkListInviteDialogFragment, m.b bVar) {
        videoTalkListInviteDialogFragment.mDialog = (m.b) ZeusTransformUtils.wrapperContextForParams(bVar, m.b.class, "com.byted.broadcast.lite");
    }

    public final a getDataCenter() {
        return this.dataCenter;
    }

    public final void setDataCenter(a aVar) {
        this.dataCenter = aVar;
    }

    public s getAdapterCallback() {
        return this.adapterCallback;
    }

    /* renamed from: isAudio, reason: from getter */
    public boolean getIsAudio() {
        return this.isAudio;
    }

    /* renamed from: isKtvOn, reason: from getter */
    public boolean getIsKtvOn() {
        return this.isKtvOn;
    }

    public boolean isEqualOn() {
        IService a = e.a(IInteractService.class);
        l.b(a, "ServiceManager.getServic…eractService::class.java)");
        return ((IInteractService) ZeusTransformUtils.preCheckCast(a, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene() == 12;
    }

    /* compiled from: VideoTalkListInviteDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0007¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/fragment/VideoTalkListInviteDialogFragment$Companion;", "", "()V", "newInstance", "Lcom/bytedance/android/live/liveinteract/videotalk/fragment/VideoTalkListInviteDialogFragment;", "view", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/contract/LinkDialogContract$View;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.g gVar) {
            this();
        }

        @JvmStatic
        public final VideoTalkListInviteDialogFragment newInstance(m.b bVar, a aVar) {
            m.b bVar2 = (m.b) ZeusTransformUtils.wrapperContextForParams(bVar, m.b.class, "com.byted.broadcast.lite");
            l.d(bVar2, "view");
            VideoTalkListInviteDialogFragment videoTalkListInviteDialogFragment = new VideoTalkListInviteDialogFragment();
            VideoTalkListInviteDialogFragment.access$setMDialog$p(videoTalkListInviteDialogFragment, bVar2);
            videoTalkListInviteDialogFragment.setDataCenter(aVar);
            IService a = e.a(com.bytedance.android.live.room.m.class);
            l.b(a, "ServiceManager.getServic…IRoomService::class.java)");
            videoTalkListInviteDialogFragment.setRoom(((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom());
            return videoTalkListInviteDialogFragment;
        }
    }

    public final SimpleAnchorLinkListener getMAnchorListener() {
        return this.mAnchorListener;
    }

    public final void setMAnchorListener(SimpleAnchorLinkListener simpleAnchorLinkListener) {
        l.d(simpleAnchorLinkListener, "<set-?>");
        this.mAnchorListener = simpleAnchorLinkListener;
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.mPresenter = (b.a) ZeusTransformUtils.preCheckCast(new VideoTalkListInvitePresenter(getRoom(), (g.b) ZeusTransformUtils.preCheckCast(this, g.b.class, "com.byted.broadcast.lite")), b.a.class, "com.byted.broadcast.lite");
        ((g.a) ZeusTransformUtils.preCheckCast(this.mPresenter, g.a.class, "com.byted.broadcast.lite")).attach((com.bytedance.android.livesdk.common.e) ZeusTransformUtils.preCheckCast(this, com.bytedance.android.livesdk.common.e.class, "com.byted.broadcast.lite"));
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        AdminLinkManager adminLinkManager;
        AnchorLinkManager anchorLinkManager;
        l.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
        me.a.a.e mAdapter = getMAdapter();
        if (mAdapter != null) {
            mAdapter.a(w.class, (c) ZeusTransformUtils.preCheckCast(new com.bytedance.android.live.liveinteract.chatroom.chatroom.e.e((v) ZeusTransformUtils.preCheckCast(this.adapterSearchCallback, v.class, "com.byted.broadcast.lite")), c.class, "com.byted.broadcast.lite"));
        }
        me.a.a.e mAdapter2 = getMAdapter();
        if (mAdapter2 != null) {
            mAdapter2.a(d.class, (c) ZeusTransformUtils.preCheckCast(new VideoTalkGuestViewBinder(getAdapterCallback(), 1), c.class, "com.byted.broadcast.lite"));
        }
        if (isAnchor()) {
            IVideoTalkAnchorService a = IVideoTalkAnchorService.a.a();
            if (a == null || (anchorLinkManager = a.getAnchorLinkManager()) == null) {
                return;
            }
            anchorLinkManager.a((IAdminLinkListener) ZeusTransformUtils.preCheckCast(this.mAnchorListener, IAdminLinkListener.class, "com.byted.broadcast.lite"));
            return;
        }
        IVideoTalkAdminService a2 = IVideoTalkAdminService.a.a();
        if (a2 == null || (adminLinkManager = a2.getAdminLinkManager()) == null) {
            return;
        }
        adminLinkManager.a((IAdminLinkListener) ZeusTransformUtils.preCheckCast(this.mAnchorListener, IAdminLinkListener.class, "com.byted.broadcast.lite"));
    }

    public void onResume() {
        super.onResume();
        refreshList();
    }

    public void onDestroy() {
        IVideoTalkAdminService a;
        AdminLinkManager adminLinkManager;
        AdminLinkManager adminLinkManager2;
        IVideoTalkAnchorService a2;
        AnchorLinkManager anchorLinkManager;
        AnchorLinkManager anchorLinkManager2;
        super.onDestroy();
        g.a aVar = (g.a) ZeusTransformUtils.preCheckCast(this.mPresenter, g.a.class, "com.byted.broadcast.lite");
        if (aVar != null) {
            aVar.detach();
        }
        if (isAnchor()) {
            IVideoTalkAnchorService a3 = IVideoTalkAnchorService.a.a();
            if (a3 != null && (anchorLinkManager2 = a3.getAnchorLinkManager()) != null) {
                anchorLinkManager2.b((IAdminLinkListener) ZeusTransformUtils.preCheckCast(this.mAnchorListener, IAdminLinkListener.class, "com.byted.broadcast.lite"));
            }
            SimpleAnchorLinkListener simpleAnchorLinkListener = this.mInviteCallback;
            if (simpleAnchorLinkListener == null || (a2 = IVideoTalkAnchorService.a.a()) == null || (anchorLinkManager = a2.getAnchorLinkManager()) == null) {
                return;
            }
            anchorLinkManager.b((IAdminLinkListener) ZeusTransformUtils.preCheckCast(simpleAnchorLinkListener, IAdminLinkListener.class, "com.byted.broadcast.lite"));
            return;
        }
        IVideoTalkAdminService a4 = IVideoTalkAdminService.a.a();
        if (a4 != null && (adminLinkManager2 = a4.getAdminLinkManager()) != null) {
            adminLinkManager2.b((IAdminLinkListener) ZeusTransformUtils.preCheckCast(this.mAnchorListener, IAdminLinkListener.class, "com.byted.broadcast.lite"));
        }
        SimpleAnchorLinkListener simpleAnchorLinkListener2 = this.mInviteCallback;
        if (simpleAnchorLinkListener2 == null || (a = IVideoTalkAdminService.a.a()) == null || (adminLinkManager = a.getAdminLinkManager()) == null) {
            return;
        }
        adminLinkManager.b((IAdminLinkListener) ZeusTransformUtils.preCheckCast(simpleAnchorLinkListener2, IAdminLinkListener.class, "com.byted.broadcast.lite"));
    }

    public float getHeight() {
        return ay.c(bs.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) * 1.2f) - 48;
    }
}

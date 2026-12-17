package com.bytedance.android.live.liveinteract.videotalk.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.PagerAdapter;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.audio.b.a;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.m;
import com.bytedance.android.live.liveinteract.plantform.ui.LinkNoScrollViewPager;
import com.bytedance.android.live.liveinteract.videotalk.fragment.VideoTalkInviteContainerFragment;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.live.datacontext.DataContexts;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: VideoTalkGuestInviteFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 C2\u00020\u0001:\u0001CB\u0005¢\u0006\u0002\u0010\u0002J\b\u00109\u001a\u00020:H\u0016J\b\u0010;\u001a\u00020\u001cH\u0016J\b\u0010<\u001a\u00020.H\u0016J&\u0010=\u001a\u0004\u0018\u00010(2\u0006\u0010>\u001a\u00020?2\b\u0010@\u001a\u0004\u0018\u00010.2\b\u0010A\u001a\u0004\u0018\u00010BH\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010!\u001a\u0004\u0018\u00010\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001a\u0010'\u001a\u00020(X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001a\u0010-\u001a\u00020.X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001a\u00103\u001a\u000204X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108¨\u0006D"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/fragment/VideoTalkGuestInviteFragment;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/audio/contract/AudioTalkDialogContract$View;", "()V", "currentItem", "", "getCurrentItem", "()I", "setCurrentItem", "(I)V", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "getDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "setDataCenter", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "inviteDialogFragment", "Lcom/bytedance/android/live/liveinteract/videotalk/fragment/VideoTalkInviteContainerFragment;", "getInviteDialogFragment", "()Lcom/bytedance/android/live/liveinteract/videotalk/fragment/VideoTalkInviteContainerFragment;", "setInviteDialogFragment", "(Lcom/bytedance/android/live/liveinteract/videotalk/fragment/VideoTalkInviteContainerFragment;)V", "pagerAdapter", "Landroidx/fragment/app/FragmentPagerAdapter;", "getPagerAdapter", "()Landroid/support/v4/app/FragmentPagerAdapter;", "setPagerAdapter", "(Landroid/support/v4/app/FragmentPagerAdapter;)V", "requestPage", "", "getRequestPage", "()Ljava/lang/String;", "setRequestPage", "(Ljava/lang/String;)V", "roomContext", "Lcom/bytedance/android/livesdk/chatroom/RoomContext;", "getRoomContext", "()Lcom/bytedance/android/livesdk/chatroom/RoomContext;", "setRoomContext", "(Lcom/bytedance/android/livesdk/chatroom/RoomContext;)V", "rootView", "Landroid/view/View;", "getRootView", "()Landroid/view/View;", "setRootView", "(Landroid/view/View;)V", "topBarView", "Landroid/view/ViewGroup;", "getTopBarView", "()Landroid/view/ViewGroup;", "setTopBarView", "(Landroid/view/ViewGroup;)V", "viewPager", "Lcom/bytedance/android/live/liveinteract/plantform/ui/LinkNoScrollViewPager;", "getViewPager", "()Lcom/bytedance/android/live/liveinteract/plantform/ui/LinkNoScrollViewPager;", "setViewPager", "(Lcom/bytedance/android/live/liveinteract/plantform/ui/LinkNoScrollViewPager;)V", "getHeight", "", "getTitle", "getTopView", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class VideoTalkGuestInviteFragment extends a.a {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private HashMap _$_findViewCache;
    private int currentItem;
    private com.bytedance.ies.sdk.widgets.a dataCenter;
    public VideoTalkInviteContainerFragment inviteDialogFragment;
    public FragmentPagerAdapter pagerAdapter;
    private String requestPage = "";
    private RoomContext roomContext;
    public View rootView;
    public ViewGroup topBarView;
    public LinkNoScrollViewPager viewPager;

    @JvmStatic
    public static final VideoTalkGuestInviteFragment newInstance(m.b bVar, com.bytedance.ies.sdk.widgets.a aVar, String str) {
        return INSTANCE.newInstance((m.b) ZeusTransformUtils.wrapperContextForParams(bVar, m.b.class, "com.byted.broadcast.lite"), aVar, str);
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

    public float getHeight() {
        return 432.0f;
    }

    public String getTitle() {
        return "";
    }

    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public static final /* synthetic */ void access$setMDialog$p(VideoTalkGuestInviteFragment videoTalkGuestInviteFragment, m.b bVar) {
        videoTalkGuestInviteFragment.mDialog = (m.b) ZeusTransformUtils.wrapperContextForParams(bVar, m.b.class, "com.byted.broadcast.lite");
    }

    public final View getRootView() {
        View view = this.rootView;
        if (view == null) {
            l.c("rootView");
        }
        return view;
    }

    public final void setRootView(View view) {
        l.d(view, "<set-?>");
        this.rootView = view;
    }

    public final ViewGroup getTopBarView() {
        ViewGroup viewGroup = this.topBarView;
        if (viewGroup == null) {
            l.c("topBarView");
        }
        return viewGroup;
    }

    public final void setTopBarView(ViewGroup viewGroup) {
        l.d(viewGroup, "<set-?>");
        this.topBarView = viewGroup;
    }

    public final LinkNoScrollViewPager getViewPager() {
        LinkNoScrollViewPager linkNoScrollViewPager = this.viewPager;
        if (linkNoScrollViewPager == null) {
            l.c("viewPager");
        }
        return linkNoScrollViewPager;
    }

    public final void setViewPager(LinkNoScrollViewPager linkNoScrollViewPager) {
        l.d(linkNoScrollViewPager, "<set-?>");
        this.viewPager = linkNoScrollViewPager;
    }

    public final FragmentPagerAdapter getPagerAdapter() {
        FragmentPagerAdapter fragmentPagerAdapter = this.pagerAdapter;
        if (fragmentPagerAdapter == null) {
            l.c("pagerAdapter");
        }
        return fragmentPagerAdapter;
    }

    public final void setPagerAdapter(FragmentPagerAdapter fragmentPagerAdapter) {
        l.d(fragmentPagerAdapter, "<set-?>");
        this.pagerAdapter = fragmentPagerAdapter;
    }

    public final VideoTalkInviteContainerFragment getInviteDialogFragment() {
        VideoTalkInviteContainerFragment videoTalkInviteContainerFragment = this.inviteDialogFragment;
        if (videoTalkInviteContainerFragment == null) {
            l.c("inviteDialogFragment");
        }
        return videoTalkInviteContainerFragment;
    }

    public final void setInviteDialogFragment(VideoTalkInviteContainerFragment videoTalkInviteContainerFragment) {
        l.d(videoTalkInviteContainerFragment, "<set-?>");
        this.inviteDialogFragment = videoTalkInviteContainerFragment;
    }

    public final int getCurrentItem() {
        return this.currentItem;
    }

    public final void setCurrentItem(int i) {
        this.currentItem = i;
    }

    public final String getRequestPage() {
        return this.requestPage;
    }

    public final void setRequestPage(String str) {
        l.d(str, "<set-?>");
        this.requestPage = str;
    }

    public final com.bytedance.ies.sdk.widgets.a getDataCenter() {
        return this.dataCenter;
    }

    public final void setDataCenter(com.bytedance.ies.sdk.widgets.a aVar) {
        this.dataCenter = aVar;
    }

    public final RoomContext getRoomContext() {
        return this.roomContext;
    }

    public final void setRoomContext(RoomContext roomContext) {
        this.roomContext = roomContext;
    }

    /* compiled from: VideoTalkGuestInviteFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/fragment/VideoTalkGuestInviteFragment$Companion;", "", "()V", "newInstance", "Lcom/bytedance/android/live/liveinteract/videotalk/fragment/VideoTalkGuestInviteFragment;", "dialog", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/contract/LinkDialogContract$View;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "requestPage", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        @JvmStatic
        public final VideoTalkGuestInviteFragment newInstance(m.b bVar, com.bytedance.ies.sdk.widgets.a aVar, String str) {
            m.b bVar2 = (m.b) ZeusTransformUtils.wrapperContextForParams(bVar, m.b.class, "com.byted.broadcast.lite");
            l.d(bVar2, "dialog");
            l.d(aVar, "dataCenter");
            l.d(str, "requestPage");
            VideoTalkGuestInviteFragment videoTalkGuestInviteFragment = new VideoTalkGuestInviteFragment();
            VideoTalkGuestInviteFragment.access$setMDialog$p(videoTalkGuestInviteFragment, bVar2);
            videoTalkGuestInviteFragment.setDataCenter(aVar);
            videoTalkGuestInviteFragment.setRequestPage(str);
            com.bytedance.live.datacontext.DataContext a = j.a(RoomContext.class);
            if (!ZeusTransformUtils.instanceOf(a, RoomContext.class)) {
                a = null;
            }
            videoTalkGuestInviteFragment.setRoomContext((RoomContext) ZeusTransformUtils.preCheckCast((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast((RoomContext) ZeusTransformUtils.preCheckCast(a, RoomContext.class, "com.byted.broadcast.lite"), com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), RoomContext.class, "com.byted.broadcast.lite"));
            return videoTalkGuestInviteFragment;
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        l.d(inflater, "inflater");
        View inflate = ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_interact_audio_talk, "layout", "ttlive_dialog_interact_audio_talk"), container, false, "com.byted.broadcast.lite");
        l.b(inflate, "inflater.inflate(R.layou…o_talk, container, false)");
        this.rootView = inflate;
        if (inflate == null) {
            l.c("rootView");
        }
        View findViewById = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.vp, "id", "vp"));
        l.b(findViewById, "rootView.findViewById(R.id.vp)");
        this.viewPager = (LinkNoScrollViewPager) ZeusTransformUtils.preCheckCast(findViewById, LinkNoScrollViewPager.class, "com.byted.broadcast.lite");
        VideoTalkInviteContainerFragment.Companion companion = VideoTalkInviteContainerFragment.INSTANCE;
        m.b bVar = this.mDialog;
        l.b(bVar, "mDialog");
        this.inviteDialogFragment = companion.newInstance(bVar, this.dataCenter);
        final FragmentManager childFragmentManager = getChildFragmentManager();
        this.pagerAdapter = (FragmentPagerAdapter) ZeusTransformUtils.preCheckCast(new FragmentPagerAdapter(childFragmentManager) { // from class: com.bytedance.android.live.liveinteract.videotalk.fragment.VideoTalkGuestInviteFragment$onCreateView$1
            public int getCount() {
                return 1;
            }

            public Fragment getItem(int index) {
                return (Fragment) ZeusTransformUtils.preCheckCast(VideoTalkGuestInviteFragment.this.getInviteDialogFragment(), Fragment.class, "com.byted.broadcast.lite");
            }
        }, FragmentPagerAdapter.class, "com.byted.broadcast.lite");
        LinkNoScrollViewPager linkNoScrollViewPager = this.viewPager;
        if (linkNoScrollViewPager == null) {
            l.c("viewPager");
        }
        FragmentPagerAdapter fragmentPagerAdapter = this.pagerAdapter;
        if (fragmentPagerAdapter == null) {
            l.c("pagerAdapter");
        }
        linkNoScrollViewPager.setAdapter((PagerAdapter) ZeusTransformUtils.preCheckCast(fragmentPagerAdapter, PagerAdapter.class, "com.byted.broadcast.lite"));
        LinkNoScrollViewPager linkNoScrollViewPager2 = this.viewPager;
        if (linkNoScrollViewPager2 == null) {
            l.c("viewPager");
        }
        linkNoScrollViewPager2.setCurrentItem(this.currentItem);
        View inflate2 = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_guest_invite_audio_talk_top, "layout", "ttlive_dialog_guest_invite_audio_talk_top"), (ViewGroup) null, "com.byted.broadcast.lite");
        if (inflate2 == null) {
            throw new u("null cannot be cast to non-null type android.view.ViewGroup");
        }
        this.topBarView = (ViewGroup) ZeusTransformUtils.preCheckCast(inflate2, ViewGroup.class, "com.byted.broadcast.lite");
        View view = this.rootView;
        if (view == null) {
            l.c("rootView");
        }
        return view;
    }

    public ViewGroup getTopView() {
        ViewGroup viewGroup = this.topBarView;
        if (viewGroup == null) {
            l.c("topBarView");
        }
        return viewGroup;
    }
}

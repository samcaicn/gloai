package com.bytedance.android.live.liveinteract.videotalk.fragment;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.TalkRoomFeedbackDialog;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.m;
import com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkAdminService;
import com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkAnchorService;
import com.bytedance.android.live.liveinteract.plantform.base.h;
import com.bytedance.android.live.liveinteract.plantform.model.d;
import com.bytedance.android.live.liveinteract.plantform.ui.LinkNoScrollViewPager;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomABSettingUtils;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.videotalk.contract.VideoTalkDialogContract;
import com.bytedance.android.live.liveinteract.videotalk.dialog.VideoTalkSettingDialog;
import com.bytedance.android.live.liveinteract.videotalk.fragment.VideoTalkInviteContainerFragment;
import com.bytedance.android.live.liveinteract.videotalk.fragment.VideoTalkListApplyDialogFragment;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodel.IVideoTalkRoomSubScene;
import com.bytedance.android.livesdk.chatroom.viewmodel.SwitchSceneWithPlayModeEvent;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.utils.ae;
import com.bytedance.android.livesdk.widget.LiveAlertDialog;
import com.bytedance.android.livesdk.widget.j;
import com.bytedance.android.livesdkapi.base.Observer;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.live.datacontext.DataContexts;
import com.bytedance.live.datacontext.IConstantNullable;
import com.bytedance.ies.sdk.widgets.a;
import com.google.android.material.tabs.TabLayout;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.n;
import kotlin.u;

/* compiled from: VideoTalkAdminInviteFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 a2\u00020\u0001:\u0001aB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010P\u001a\u00020QH\u0016J\b\u0010R\u001a\u00020KH\u0016J\b\u0010S\u001a\u00020<H\u0016J\b\u0010T\u001a\u00020UH\u0002J\b\u0010V\u001a\u00020UH\u0002J&\u0010W\u001a\u0004\u0018\u00010*2\u0006\u0010X\u001a\u00020Y2\b\u0010Z\u001a\u0004\u0018\u00010<2\b\u0010[\u001a\u0004\u0018\u00010\\H\u0016J\b\u0010]\u001a\u00020UH\u0016J\b\u0010^\u001a\u00020UH\u0002J\b\u0010_\u001a\u00020UH\u0002J\b\u0010`\u001a\u00020UH\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010!\u001a\u00020\"X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0014\u0010'\u001a\b\u0012\u0004\u0012\u00020\n0(X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010)\u001a\u00020*X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R \u0010/\u001a\b\u0012\u0004\u0012\u00020\n00X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001c\u00105\u001a\u0004\u0018\u000106X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001a\u0010;\u001a\u00020<X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u001a\u0010A\u001a\u00020BX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u001a\u0010G\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010\f\"\u0004\bI\u0010\u000eR\u001a\u0010J\u001a\u00020KX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010M\"\u0004\bN\u0010O¨\u0006b"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/fragment/VideoTalkAdminInviteFragment;", "Lcom/bytedance/android/live/liveinteract/videotalk/contract/VideoTalkDialogContract$View;", "()V", "applyDialogFragment", "Lcom/bytedance/android/live/liveinteract/videotalk/fragment/VideoTalkListApplyDialogFragment;", "getApplyDialogFragment", "()Lcom/bytedance/android/live/liveinteract/videotalk/fragment/VideoTalkListApplyDialogFragment;", "setApplyDialogFragment", "(Lcom/bytedance/android/live/liveinteract/videotalk/fragment/VideoTalkListApplyDialogFragment;)V", "currentItem", "", "getCurrentItem", "()I", "setCurrentItem", "(I)V", "inviteDialogFragment", "Lcom/bytedance/android/live/liveinteract/videotalk/fragment/VideoTalkInviteContainerFragment;", "getInviteDialogFragment", "()Lcom/bytedance/android/live/liveinteract/videotalk/fragment/VideoTalkInviteContainerFragment;", "setInviteDialogFragment", "(Lcom/bytedance/android/live/liveinteract/videotalk/fragment/VideoTalkInviteContainerFragment;)V", "mDataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "getMDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "setMDataCenter", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "mIsAnchor", "", "getMIsAnchor", "()Z", "setMIsAnchor", "(Z)V", "mPagerAdapter", "Landroidx/fragment/app/FragmentPagerAdapter;", "getMPagerAdapter", "()Landroid/support/v4/app/FragmentPagerAdapter;", "setMPagerAdapter", "(Landroid/support/v4/app/FragmentPagerAdapter;)V", "mPlayerStateObserver", "Lcom/bytedance/android/livesdkapi/base/Observer;", "mRoot", "Landroid/view/View;", "getMRoot", "()Landroid/view/View;", "setMRoot", "(Landroid/view/View;)V", "mSetTabCallback", "Lcom/bytedance/android/live/liveinteract/plantform/base/Callback;", "getMSetTabCallback", "()Lcom/bytedance/android/live/liveinteract/plantform/base/Callback;", "setMSetTabCallback", "(Lcom/bytedance/android/live/liveinteract/plantform/base/Callback;)V", "mSettingDialog", "Lcom/bytedance/android/live/liveinteract/videotalk/dialog/VideoTalkSettingDialog;", "getMSettingDialog", "()Lcom/bytedance/android/live/liveinteract/videotalk/dialog/VideoTalkSettingDialog;", "setMSettingDialog", "(Lcom/bytedance/android/live/liveinteract/videotalk/dialog/VideoTalkSettingDialog;)V", "mTopView", "Landroid/view/ViewGroup;", "getMTopView", "()Landroid/view/ViewGroup;", "setMTopView", "(Landroid/view/ViewGroup;)V", "mViewPager", "Lcom/bytedance/android/live/liveinteract/plantform/ui/LinkNoScrollViewPager;", "getMViewPager", "()Lcom/bytedance/android/live/liveinteract/plantform/ui/LinkNoScrollViewPager;", "setMViewPager", "(Lcom/bytedance/android/live/liveinteract/plantform/ui/LinkNoScrollViewPager;)V", "position", "getPosition", "setPosition", "requestPage", "", "getRequestPage", "()Ljava/lang/String;", "setRequestPage", "(Ljava/lang/String;)V", "getHeight", "", "getTitle", "getTopView", "initAdminOperationButton", "", "initTopView", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "savedInstanceState", "Landroid/os/Bundle;", "onDetach", "onEndLinkClick", "wannaCancelApply", "wannaDisconnect", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class VideoTalkAdminInviteFragment extends VideoTalkDialogContract.View {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private HashMap _$_findViewCache;
    public VideoTalkListApplyDialogFragment applyDialogFragment;
    private int currentItem;
    public VideoTalkInviteContainerFragment inviteDialogFragment;
    private a mDataCenter;
    private boolean mIsAnchor;
    public FragmentPagerAdapter mPagerAdapter;
    public View mRoot;
    private VideoTalkSettingDialog mSettingDialog;
    public ViewGroup mTopView;
    public LinkNoScrollViewPager mViewPager;
    private String requestPage = "";
    private int position = -1;
    private final Observer<Integer> mPlayerStateObserver = (Observer) ZeusTransformUtils.preCheckCast(new Observer<Integer>() { // from class: com.bytedance.android.live.liveinteract.videotalk.fragment.VideoTalkAdminInviteFragment$mPlayerStateObserver$1
        public /* synthetic */ void onChanged(Object obj) {
            onChanged((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, "com.byted.broadcast.lite"));
        }

        public final void onChanged(Integer num) {
            if (num != null && num.intValue() == 0) {
                ((TextView) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(VideoTalkAdminInviteFragment.this.getMTopView(), View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.admin_operation, "id", "admin_operation")), TextView.class, "com.byted.broadcast.lite")).setText(ZeusTransformUtils.mapRes(R.string.ttlive_interact_apply_link, "string", "ttlive_interact_apply_link"));
                return;
            }
            if (num != null && num.intValue() == 1) {
                ((TextView) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(VideoTalkAdminInviteFragment.this.getMTopView(), View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.admin_operation, "id", "admin_operation")), TextView.class, "com.byted.broadcast.lite")).setText(ZeusTransformUtils.mapRes(R.string.ttlive_interact_audience_cancel_apply, "string", "ttlive_interact_audience_cancel_apply"));
            } else if (num != null && num.intValue() == 2) {
                ((TextView) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(VideoTalkAdminInviteFragment.this.getMTopView(), View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.admin_operation, "id", "admin_operation")), TextView.class, "com.byted.broadcast.lite")).setText(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_disconnect, "string", "ttlive_live_interact_disconnect"));
            }
        }
    }, Observer.class, "com.byted.broadcast.lite");
    private com.bytedance.android.live.liveinteract.plantform.base.a<Integer> mSetTabCallback = (com.bytedance.android.live.liveinteract.plantform.base.a) ZeusTransformUtils.preCheckCast(new com.bytedance.android.live.liveinteract.plantform.base.a<Integer>() { // from class: com.bytedance.android.live.liveinteract.videotalk.fragment.VideoTalkAdminInviteFragment$mSetTabCallback$1
        @Override // com.bytedance.android.live.liveinteract.plantform.base.a
        public /* synthetic */ void run(Integer num) {
            run2((Integer) ZeusTransformUtils.preCheckCast(num, Integer.class, "com.byted.broadcast.lite"));
        }

        /* renamed from: run, reason: avoid collision after fix types in other method */
        public void run2(Integer param) {
            if (param != null) {
                VideoTalkAdminInviteFragment.this.getMViewPager().setCurrentItem(((Number) ZeusTransformUtils.preCheckCast(param, Number.class, "com.byted.broadcast.lite")).intValue());
            }
        }
    }, com.bytedance.android.live.liveinteract.plantform.base.a.class, "com.byted.broadcast.lite");

    @JvmStatic
    public static final VideoTalkAdminInviteFragment newInstance(m.b bVar, a aVar, int i, String str, int i2) {
        return INSTANCE.newInstance((m.b) ZeusTransformUtils.wrapperContextForParams(bVar, m.b.class, "com.byted.broadcast.lite"), aVar, i, str, i2);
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

    public static final /* synthetic */ void access$setMDialog$p(VideoTalkAdminInviteFragment videoTalkAdminInviteFragment, m.b bVar) {
        videoTalkAdminInviteFragment.mDialog = (m.b) ZeusTransformUtils.wrapperContextForParams(bVar, m.b.class, "com.byted.broadcast.lite");
    }

    public final View getMRoot() {
        View view = this.mRoot;
        if (view == null) {
            l.c("mRoot");
        }
        return view;
    }

    public final void setMRoot(View view) {
        l.d(view, "<set-?>");
        this.mRoot = view;
    }

    public final ViewGroup getMTopView() {
        ViewGroup viewGroup = this.mTopView;
        if (viewGroup == null) {
            l.c("mTopView");
        }
        return viewGroup;
    }

    public final void setMTopView(ViewGroup viewGroup) {
        l.d(viewGroup, "<set-?>");
        this.mTopView = viewGroup;
    }

    public final LinkNoScrollViewPager getMViewPager() {
        LinkNoScrollViewPager linkNoScrollViewPager = this.mViewPager;
        if (linkNoScrollViewPager == null) {
            l.c("mViewPager");
        }
        return linkNoScrollViewPager;
    }

    public final void setMViewPager(LinkNoScrollViewPager linkNoScrollViewPager) {
        l.d(linkNoScrollViewPager, "<set-?>");
        this.mViewPager = linkNoScrollViewPager;
    }

    public final FragmentPagerAdapter getMPagerAdapter() {
        FragmentPagerAdapter fragmentPagerAdapter = this.mPagerAdapter;
        if (fragmentPagerAdapter == null) {
            l.c("mPagerAdapter");
        }
        return fragmentPagerAdapter;
    }

    public final void setMPagerAdapter(FragmentPagerAdapter fragmentPagerAdapter) {
        l.d(fragmentPagerAdapter, "<set-?>");
        this.mPagerAdapter = fragmentPagerAdapter;
    }

    public final boolean getMIsAnchor() {
        return this.mIsAnchor;
    }

    public final void setMIsAnchor(boolean z) {
        this.mIsAnchor = z;
    }

    public final VideoTalkSettingDialog getMSettingDialog() {
        return this.mSettingDialog;
    }

    public final void setMSettingDialog(VideoTalkSettingDialog videoTalkSettingDialog) {
        this.mSettingDialog = videoTalkSettingDialog;
    }

    public final VideoTalkListApplyDialogFragment getApplyDialogFragment() {
        VideoTalkListApplyDialogFragment videoTalkListApplyDialogFragment = this.applyDialogFragment;
        if (videoTalkListApplyDialogFragment == null) {
            l.c("applyDialogFragment");
        }
        return videoTalkListApplyDialogFragment;
    }

    public final void setApplyDialogFragment(VideoTalkListApplyDialogFragment videoTalkListApplyDialogFragment) {
        l.d(videoTalkListApplyDialogFragment, "<set-?>");
        this.applyDialogFragment = videoTalkListApplyDialogFragment;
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

    public final int getPosition() {
        return this.position;
    }

    public final void setPosition(int i) {
        this.position = i;
    }

    /* compiled from: VideoTalkAdminInviteFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J0\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\nH\u0007¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/fragment/VideoTalkAdminInviteFragment$Companion;", "", "()V", "newInstance", "Lcom/bytedance/android/live/liveinteract/videotalk/fragment/VideoTalkAdminInviteFragment;", "dialog", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/contract/LinkDialogContract$View;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "currentItem", "", "requestPage", "", "position", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        @JvmStatic
        public final VideoTalkAdminInviteFragment newInstance(m.b bVar, a aVar, int i, String str, int i2) {
            m.b bVar2 = (m.b) ZeusTransformUtils.wrapperContextForParams(bVar, m.b.class, "com.byted.broadcast.lite");
            l.d(bVar2, "dialog");
            l.d(aVar, "dataCenter");
            l.d(str, "requestPage");
            VideoTalkAdminInviteFragment videoTalkAdminInviteFragment = new VideoTalkAdminInviteFragment();
            VideoTalkAdminInviteFragment.access$setMDialog$p(videoTalkAdminInviteFragment, bVar2);
            videoTalkAdminInviteFragment.setMDataCenter(aVar);
            videoTalkAdminInviteFragment.setCurrentItem(i);
            videoTalkAdminInviteFragment.setRequestPage(str);
            videoTalkAdminInviteFragment.setPosition(i2);
            Object b = aVar.b("data_is_anchor", false);
            l.b(b, "dataCenter.get(WidgetCon…nt.DATA_IS_ANCHOR, false)");
            videoTalkAdminInviteFragment.setMIsAnchor(((Boolean) ZeusTransformUtils.preCheckCast(b, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
            return videoTalkAdminInviteFragment;
        }
    }

    public final a getMDataCenter() {
        return this.mDataCenter;
    }

    public final void setMDataCenter(a aVar) {
        this.mDataCenter = aVar;
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        h<d> linkUserInfoCenter;
        List<d> d;
        h<d> linkUserInfoCenter2;
        h<d> linkUserInfoCenter3;
        List<d> d2;
        h<d> linkUserInfoCenter4;
        l.d(inflater, "inflater");
        View inflate = ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_interact_video_talk, "layout", "ttlive_dialog_interact_video_talk"), container, false, "com.byted.broadcast.lite");
        l.b(inflate, "inflater.inflate(R.layou…o_talk, container, false)");
        this.mRoot = inflate;
        if (inflate == null) {
            l.c("mRoot");
        }
        LinkNoScrollViewPager linkNoScrollViewPager = (LinkNoScrollViewPager) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.vp, "id", "vp")), LinkNoScrollViewPager.class, "com.byted.broadcast.lite");
        l.b(linkNoScrollViewPager, "mRoot.vp");
        this.mViewPager = linkNoScrollViewPager;
        IService a = e.a(com.bytedance.android.live.room.m.class);
        l.b(a, "ServiceManager.getServic…IRoomService::class.java)");
        ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        VideoTalkListApplyDialogFragment.Companion companion = VideoTalkListApplyDialogFragment.INSTANCE;
        m.b bVar = this.mDialog;
        l.b(bVar, "mDialog");
        this.applyDialogFragment = companion.newInstance(bVar, this.mSetTabCallback, this.mDataCenter);
        VideoTalkInviteContainerFragment.Companion companion2 = VideoTalkInviteContainerFragment.INSTANCE;
        m.b bVar2 = this.mDialog;
        l.b(bVar2, "mDialog");
        this.inviteDialogFragment = companion2.newInstance(bVar2, this.mDataCenter);
        final FragmentManager childFragmentManager = getChildFragmentManager();
        this.mPagerAdapter = (FragmentPagerAdapter) ZeusTransformUtils.preCheckCast(new FragmentPagerAdapter(childFragmentManager) { // from class: com.bytedance.android.live.liveinteract.videotalk.fragment.VideoTalkAdminInviteFragment$onCreateView$1
            public int getCount() {
                return 2;
            }

            public Fragment getItem(int index) {
                if (index == 0) {
                    return (Fragment) ZeusTransformUtils.preCheckCast(VideoTalkAdminInviteFragment.this.getApplyDialogFragment(), Fragment.class, "com.byted.broadcast.lite");
                }
                return (Fragment) ZeusTransformUtils.preCheckCast(VideoTalkAdminInviteFragment.this.getInviteDialogFragment(), Fragment.class, "com.byted.broadcast.lite");
            }
        }, FragmentPagerAdapter.class, "com.byted.broadcast.lite");
        LinkNoScrollViewPager linkNoScrollViewPager2 = this.mViewPager;
        if (linkNoScrollViewPager2 == null) {
            l.c("mViewPager");
        }
        linkNoScrollViewPager2.addOnPageChangeListener((ViewPager.OnPageChangeListener) ZeusTransformUtils.preCheckCast(new ViewPager.OnPageChangeListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.fragment.VideoTalkAdminInviteFragment$onCreateView$2
            public void onPageScrollStateChanged(int p0) {
            }

            public void onPageScrolled(int p0, float p1, int p2) {
            }

            public void onPageSelected(int p0) {
                VideoTalkInviteContainerFragment inviteDialogFragment;
                VideoTalkInviteSearchFragment searchDialog;
                EditText mEditText;
                r<IVideoTalkRoomSubScene> r;
                IVideoTalkRoomSubScene iVideoTalkRoomSubScene;
                SwitchSceneWithPlayModeEvent a2;
                User owner;
                r<IVideoTalkRoomSubScene> r2;
                IVideoTalkRoomSubScene iVideoTalkRoomSubScene2;
                SwitchSceneWithPlayModeEvent a3;
                User owner2;
                IService a4 = e.a(com.bytedance.android.live.room.m.class);
                l.b(a4, "ServiceManager.getServic…IRoomService::class.java)");
                Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a4, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
                if (p0 == 0 && VideoTalkAdminInviteFragment.this.getApplyDialogFragment().getMIsShowShareBtn()) {
                    HashMap hashMap = new HashMap();
                    Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
                    Boolean valueOf = currentRoom != null ? Boolean.valueOf(currentRoom.isLiveTypeAudio()) : null;
                    if (valueOf == null) {
                        l.a();
                    }
                    map.put("live_type", valueOf.booleanValue() ? "voice_live" : "video_live");
                    ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("anchor_id", String.valueOf((currentRoom == null || (owner2 = currentRoom.getOwner()) == null) ? null : owner2.getId()));
                    ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf((currentRoom != null ? Long.valueOf(currentRoom.getId()) : null).longValue()));
                    ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("request_page", "apply");
                    n a5 = com.bytedance.android.live.liveinteract.chatroom.chatroom.g.a.a.a();
                    ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put(a5.a(), a5.b());
                    RoomContext roomContext = (RoomContext) ZeusTransformUtils.preCheckCast(j.a(RoomContext.class), RoomContext.class, "com.byted.broadcast.lite");
                    n b = com.bytedance.android.live.liveinteract.chatroom.chatroom.g.a.a.b(false, false, (roomContext == null || (r2 = roomContext.r()) == null || (iVideoTalkRoomSubScene2 = (IVideoTalkRoomSubScene) ZeusTransformUtils.preCheckCast(r2.c(), IVideoTalkRoomSubScene.class, "com.byted.broadcast.lite")) == null || (a3 = iVideoTalkRoomSubScene2.a()) == null || a3.getA() != 12) ? false : true);
                    ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put(b.a(), b.b());
                    TalkRoomLogUtils.a((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
                    com.bytedance.android.livesdk.log.h.a().a("livesdk_anchor_invite_user_button_show", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[0]);
                }
                if (p0 == 1) {
                    HashMap hashMap2 = new HashMap();
                    ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put("live_type", (currentRoom == null || !currentRoom.isLiveTypeAudio()) ? "video_live" : "voice_live");
                    ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put("anchor_id", String.valueOf((currentRoom == null || (owner = currentRoom.getOwner()) == null) ? null : owner.getId()));
                    ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(currentRoom != null ? Long.valueOf(currentRoom.getId()) : null));
                    ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put("request_page", "invite");
                    n a6 = com.bytedance.android.live.liveinteract.chatroom.chatroom.g.a.a.a();
                    ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put(a6.a(), a6.b());
                    RoomContext roomContext2 = (RoomContext) ZeusTransformUtils.preCheckCast(j.a(RoomContext.class), RoomContext.class, "com.byted.broadcast.lite");
                    n b2 = com.bytedance.android.live.liveinteract.chatroom.chatroom.g.a.a.b(false, false, (roomContext2 == null || (r = roomContext2.r()) == null || (iVideoTalkRoomSubScene = (IVideoTalkRoomSubScene) ZeusTransformUtils.preCheckCast(r.c(), IVideoTalkRoomSubScene.class, "com.byted.broadcast.lite")) == null || (a2 = iVideoTalkRoomSubScene.a()) == null || a2.getA() != 12) ? false : true);
                    ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put(b2.a(), b2.b());
                    com.bytedance.android.livesdk.log.h.a().a("livesdk_anchor_invite_user_button_show", (Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite"), new Object[0]);
                }
                if (p0 == 0 && (inviteDialogFragment = VideoTalkAdminInviteFragment.this.getInviteDialogFragment()) != null && (searchDialog = inviteDialogFragment.getSearchDialog()) != null && (mEditText = searchDialog.getMEditText()) != null) {
                    ae.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(VideoTalkAdminInviteFragment.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), mEditText);
                }
                com.bytedance.android.live.liveinteract.chatroom.chatroom.g.a.a(com.bytedance.android.live.liveinteract.chatroom.chatroom.g.a.a, false, false, false, p0 == 0 ? "apply" : "invite", l.a(VideoTalkAdminInviteFragment.this.getRequestPage(), "seat") ? "seat" : "icon", (String) null, 32, (Object) null);
            }
        }, ViewPager.OnPageChangeListener.class, "com.byted.broadcast.lite"));
        LinkNoScrollViewPager linkNoScrollViewPager3 = this.mViewPager;
        if (linkNoScrollViewPager3 == null) {
            l.c("mViewPager");
        }
        FragmentPagerAdapter fragmentPagerAdapter = this.mPagerAdapter;
        if (fragmentPagerAdapter == null) {
            l.c("mPagerAdapter");
        }
        linkNoScrollViewPager3.setAdapter((PagerAdapter) ZeusTransformUtils.preCheckCast(fragmentPagerAdapter, PagerAdapter.class, "com.byted.broadcast.lite"));
        LinkNoScrollViewPager linkNoScrollViewPager4 = this.mViewPager;
        if (linkNoScrollViewPager4 == null) {
            l.c("mViewPager");
        }
        linkNoScrollViewPager4.setCurrentItem(this.currentItem);
        initTopView();
        a aVar = this.mDataCenter;
        if (aVar != null) {
            aVar.a("data_video_talk_dot_with_number_show", "");
        }
        if (this.mIsAnchor) {
            IVideoTalkAnchorService a2 = IVideoTalkAnchorService.a.a();
            if (a2 != null && (linkUserInfoCenter4 = a2.getLinkUserInfoCenter()) != null) {
                linkUserInfoCenter4.f();
            }
            IVideoTalkAnchorService a3 = IVideoTalkAnchorService.a.a();
            if (a3 != null && (linkUserInfoCenter3 = a3.getLinkUserInfoCenter()) != null && (d2 = linkUserInfoCenter3.d()) != null && d2.size() == 0) {
                LinkNoScrollViewPager linkNoScrollViewPager5 = this.mViewPager;
                if (linkNoScrollViewPager5 == null) {
                    l.c("mViewPager");
                }
                linkNoScrollViewPager5.setCurrentItem(1);
            }
        } else {
            IVideoTalkAdminService a4 = IVideoTalkAdminService.a.a();
            if (a4 != null && (linkUserInfoCenter2 = a4.getLinkUserInfoCenter()) != null) {
                linkUserInfoCenter2.f();
            }
            IVideoTalkAdminService a5 = IVideoTalkAdminService.a.a();
            if (a5 != null && (linkUserInfoCenter = a5.getLinkUserInfoCenter()) != null && (d = linkUserInfoCenter.d()) != null && d.size() == 0) {
                LinkNoScrollViewPager linkNoScrollViewPager6 = this.mViewPager;
                if (linkNoScrollViewPager6 == null) {
                    l.c("mViewPager");
                }
                linkNoScrollViewPager6.setCurrentItem(1);
            }
        }
        View view = this.mRoot;
        if (view == null) {
            l.c("mRoot");
        }
        return view;
    }

    private final void initTopView() {
        r<IVideoTalkRoomSubScene> r;
        IVideoTalkRoomSubScene iVideoTalkRoomSubScene;
        SwitchSceneWithPlayModeEvent a;
        TabLayout.Tab text;
        TabLayout.Tab text2;
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_interact_video_talk_top, "layout", "ttlive_dialog_interact_video_talk_top"), (ViewGroup) null, "com.byted.broadcast.lite");
        if (inflate == null) {
            throw new u("null cannot be cast to non-null type android.view.ViewGroup");
        }
        ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(inflate, ViewGroup.class, "com.byted.broadcast.lite");
        this.mTopView = viewGroup;
        if (viewGroup == null) {
            l.c("mTopView");
        }
        TabLayout tabLayout = (TabLayout) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(viewGroup, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.tab, "id", "tab")), TabLayout.class, "com.byted.broadcast.lite");
        tabLayout.addTab(tabLayout.newTab());
        tabLayout.addTab(tabLayout.newTab());
        View view = this.mRoot;
        if (view == null) {
            l.c("mRoot");
        }
        tabLayout.setupWithViewPager((LinkNoScrollViewPager) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.vp, "id", "vp")), LinkNoScrollViewPager.class, "com.byted.broadcast.lite"));
        TabLayout.Tab tabAt = tabLayout.getTabAt(0);
        if (tabAt != null && (text2 = tabAt.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_video_talk_apply_message, "string", "ttlive_interact_video_talk_apply_message")), CharSequence.class, "com.byted.broadcast.lite"))) != null) {
            text2.setTag(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_video_talk_apply_message, "string", "ttlive_interact_video_talk_apply_message")));
        }
        TabLayout.Tab tabAt2 = tabLayout.getTabAt(1);
        if (tabAt2 != null && (text = tabAt2.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_video_talk_invite_message, "string", "ttlive_interact_video_talk_invite_message")), CharSequence.class, "com.byted.broadcast.lite"))) != null) {
            text.setTag(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_video_talk_invite_message, "string", "ttlive_interact_video_talk_invite_message")));
        }
        ViewGroup viewGroup2 = this.mTopView;
        if (viewGroup2 == null) {
            l.c("mTopView");
        }
        ((TextView) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(viewGroup2, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.set, "id", "set")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.fragment.VideoTalkAdminInviteFragment$initTopView$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                VideoTalkSettingDialog videoTalkSettingDialog;
                m.b bVar;
                Boolean bool;
                IService a2 = e.a(com.bytedance.android.live.room.m.class);
                l.b(a2, "ServiceManager.getServic…IRoomService::class.java)");
                Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a2, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
                if (currentRoom != null) {
                    VideoTalkAdminInviteFragment videoTalkAdminInviteFragment = VideoTalkAdminInviteFragment.this;
                    Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(videoTalkAdminInviteFragment.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                    if (context != null) {
                        l.b(context, "context");
                        boolean mIsAnchor = VideoTalkAdminInviteFragment.this.getMIsAnchor();
                        a mDataCenter = VideoTalkAdminInviteFragment.this.getMDataCenter();
                        boolean z = true;
                        if (mDataCenter != null && (bool = (Boolean) ZeusTransformUtils.preCheckCast(mDataCenter.b("data_is_portrait", true), Boolean.class, "com.byted.broadcast.lite")) != null) {
                            z = bool.booleanValue();
                        }
                        videoTalkSettingDialog = new VideoTalkSettingDialog(currentRoom, context, mIsAnchor, z, VideoTalkAdminInviteFragment.this.getPosition());
                    } else {
                        videoTalkSettingDialog = null;
                    }
                    videoTalkAdminInviteFragment.setMSettingDialog(videoTalkSettingDialog);
                    VideoTalkSettingDialog mSettingDialog = VideoTalkAdminInviteFragment.this.getMSettingDialog();
                    if (mSettingDialog != null) {
                        mSettingDialog.show();
                    }
                    bVar = VideoTalkAdminInviteFragment.this.mDialog;
                    if (bVar != null) {
                        bVar.dismiss();
                    }
                }
            }
        }, View.OnClickListener.class, "com.byted.broadcast.lite"));
        ViewGroup viewGroup3 = this.mTopView;
        if (viewGroup3 == null) {
            l.c("mTopView");
        }
        ((TextView) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(viewGroup3, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.close, "id", "close")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.fragment.VideoTalkAdminInviteFragment$initTopView$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                m.b bVar;
                bVar = VideoTalkAdminInviteFragment.this.mDialog;
                if (bVar != null) {
                    bVar.dismiss();
                }
                VideoTalkAdminInviteFragment.this.onEndLinkClick();
            }
        }, View.OnClickListener.class, "com.byted.broadcast.lite"));
        ViewGroup viewGroup4 = this.mTopView;
        if (viewGroup4 == null) {
            l.c("mTopView");
        }
        ((TextView) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(viewGroup4, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.tv_update_position, "id", "tv_update_position")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.fragment.VideoTalkAdminInviteFragment$initTopView$3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                m.b bVar;
                r<IVideoTalkRoomSubScene> r2;
                IVideoTalkRoomSubScene iVideoTalkRoomSubScene2;
                SwitchSceneWithPlayModeEvent a2;
                IVideoTalkAnchorService a3 = IVideoTalkAnchorService.a.a();
                if (a3 != null) {
                    a3.updatePosition(VideoTalkAdminInviteFragment.this.getPosition());
                }
                bVar = VideoTalkAdminInviteFragment.this.mDialog;
                if (bVar != null) {
                    bVar.dismiss();
                }
                RoomContext roomContext = (RoomContext) ZeusTransformUtils.preCheckCast(j.a(RoomContext.class), RoomContext.class, "com.byted.broadcast.lite");
                HashMap hashMap = new HashMap();
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("live_type", "video_live");
                if (roomContext != null && (r2 = roomContext.r()) != null && (iVideoTalkRoomSubScene2 = (IVideoTalkRoomSubScene) ZeusTransformUtils.preCheckCast(r2.c(), IVideoTalkRoomSubScene.class, "com.byted.broadcast.lite")) != null && (a2 = iVideoTalkRoomSubScene2.a()) != null) {
                    TalkRoomLogUtils.a((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), Integer.valueOf(a2.getA()), (Integer) null, 4, (Object) null);
                }
                TalkRoomLogUtils.a((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("seat_num", String.valueOf(VideoTalkAdminInviteFragment.this.getPosition() + 1));
                com.bytedance.android.livesdk.log.h.a().a("livesdk_anchor_audience_connection_seat_setting_click", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class});
            }
        }, View.OnClickListener.class, "com.byted.broadcast.lite"));
        if (this.mIsAnchor) {
            ViewGroup viewGroup5 = this.mTopView;
            if (viewGroup5 == null) {
                l.c("mTopView");
            }
            LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(viewGroup5, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.anchor_operation_container, "id", "anchor_operation_container")), LinearLayout.class, "com.byted.broadcast.lite");
            l.b(linearLayout, "mTopView.anchor_operation_container");
            linearLayout.setVisibility(0);
            ViewGroup viewGroup6 = this.mTopView;
            if (viewGroup6 == null) {
                l.c("mTopView");
            }
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(viewGroup6, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.admin_operation, "id", "admin_operation")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView, "mTopView.admin_operation");
            textView.setVisibility(8);
            RoomContext roomContext = (RoomContext) ZeusTransformUtils.preCheckCast(j.a(RoomContext.class), RoomContext.class, "com.byted.broadcast.lite");
            if (this.position != -1 && roomContext != null && (r = roomContext.r()) != null && (iVideoTalkRoomSubScene = (IVideoTalkRoomSubScene) ZeusTransformUtils.preCheckCast(r.c(), IVideoTalkRoomSubScene.class, "com.byted.broadcast.lite")) != null && (a = iVideoTalkRoomSubScene.a()) != null && a.getA() == 12) {
                ViewGroup viewGroup7 = this.mTopView;
                if (viewGroup7 == null) {
                    l.c("mTopView");
                }
                TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(viewGroup7, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.close, "id", "close")), TextView.class, "com.byted.broadcast.lite");
                l.b(textView2, "mTopView.close");
                textView2.setVisibility(8);
                ViewGroup viewGroup8 = this.mTopView;
                if (viewGroup8 == null) {
                    l.c("mTopView");
                }
                TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(viewGroup8, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.tv_update_position, "id", "tv_update_position")), TextView.class, "com.byted.broadcast.lite");
                l.b(textView3, "mTopView.tv_update_position");
                textView3.setVisibility(0);
                ViewGroup viewGroup9 = this.mTopView;
                if (viewGroup9 == null) {
                    l.c("mTopView");
                }
                TextView textView4 = (TextView) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(viewGroup9, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.tv_update_position, "id", "tv_update_position")), TextView.class, "com.byted.broadcast.lite");
                l.b(textView4, "mTopView.tv_update_position");
                textView4.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_update_position, "string", "ttlive_interact_update_position"), new Object[]{String.valueOf(this.position + 1)}), CharSequence.class, "com.byted.broadcast.lite"));
                return;
            }
            ViewGroup viewGroup10 = this.mTopView;
            if (viewGroup10 == null) {
                l.c("mTopView");
            }
            TextView textView5 = (TextView) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(viewGroup10, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.close, "id", "close")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView5, "mTopView.close");
            textView5.setVisibility(0);
            ViewGroup viewGroup11 = this.mTopView;
            if (viewGroup11 == null) {
                l.c("mTopView");
            }
            TextView textView6 = (TextView) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(viewGroup11, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.tv_update_position, "id", "tv_update_position")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView6, "mTopView.tv_update_position");
            textView6.setVisibility(8);
            return;
        }
        ViewGroup viewGroup12 = this.mTopView;
        if (viewGroup12 == null) {
            l.c("mTopView");
        }
        LinearLayout linearLayout2 = (LinearLayout) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(viewGroup12, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.anchor_operation_container, "id", "anchor_operation_container")), LinearLayout.class, "com.byted.broadcast.lite");
        l.b(linearLayout2, "mTopView.anchor_operation_container");
        linearLayout2.setVisibility(8);
        ViewGroup viewGroup13 = this.mTopView;
        if (viewGroup13 == null) {
            l.c("mTopView");
        }
        TextView textView7 = (TextView) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(viewGroup13, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.admin_operation, "id", "admin_operation")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView7, "mTopView.admin_operation");
        textView7.setVisibility(0);
        initAdminOperationButton();
        ViewGroup viewGroup14 = this.mTopView;
        if (viewGroup14 == null) {
            l.c("mTopView");
        }
        TextView textView8 = (TextView) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(viewGroup14, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.close, "id", "close")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView8, "mTopView.close");
        textView8.setVisibility(0);
        ViewGroup viewGroup15 = this.mTopView;
        if (viewGroup15 == null) {
            l.c("mTopView");
        }
        TextView textView9 = (TextView) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(viewGroup15, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.tv_update_position, "id", "tv_update_position")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView9, "mTopView.tv_update_position");
        textView9.setVisibility(8);
    }

    public void onDetach() {
        super.onDetach();
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().a(this.mPlayerStateObserver);
    }

    private final void initAdminOperationButton() {
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a a = com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a();
        l.b(a, "LinkPlayerState.inst()");
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(a.q(), Integer.class, "com.byted.broadcast.lite");
        if (num != null && num.intValue() == 0) {
            ViewGroup viewGroup = this.mTopView;
            if (viewGroup == null) {
                l.c("mTopView");
            }
            ((TextView) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(viewGroup, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.admin_operation, "id", "admin_operation")), TextView.class, "com.byted.broadcast.lite")).setText(ZeusTransformUtils.mapRes(R.string.ttlive_interact_apply_link, "string", "ttlive_interact_apply_link"));
        } else if (num != null && num.intValue() == 1) {
            ViewGroup viewGroup2 = this.mTopView;
            if (viewGroup2 == null) {
                l.c("mTopView");
            }
            ((TextView) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(viewGroup2, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.admin_operation, "id", "admin_operation")), TextView.class, "com.byted.broadcast.lite")).setText(ZeusTransformUtils.mapRes(R.string.ttlive_interact_audience_cancel_apply, "string", "ttlive_interact_audience_cancel_apply"));
        } else if (num != null && num.intValue() == 2) {
            ViewGroup viewGroup3 = this.mTopView;
            if (viewGroup3 == null) {
                l.c("mTopView");
            }
            ((TextView) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(viewGroup3, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.admin_operation, "id", "admin_operation")), TextView.class, "com.byted.broadcast.lite")).setText(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_disconnect, "string", "ttlive_live_interact_disconnect"));
        }
        ViewGroup viewGroup4 = this.mTopView;
        if (viewGroup4 == null) {
            l.c("mTopView");
        }
        ((TextView) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(viewGroup4, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.admin_operation, "id", "admin_operation")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.fragment.VideoTalkAdminInviteFragment$initAdminOperationButton$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m.b bVar;
                int i;
                com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a a2 = com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a();
                l.b(a2, "LinkPlayerState.inst()");
                Integer num2 = (Integer) ZeusTransformUtils.preCheckCast(a2.q(), Integer.class, "com.byted.broadcast.lite");
                if (num2 != null && num2.intValue() == 0) {
                    String requestPage = VideoTalkAdminInviteFragment.this.getRequestPage();
                    int hashCode = requestPage.hashCode();
                    if (hashCode == -1383228885) {
                        if (requestPage.equals("bottom")) {
                            i = com.bytedance.android.live.liveinteract.plantform.c.a.c;
                        }
                        i = com.bytedance.android.live.liveinteract.plantform.c.a.a;
                    } else {
                        if (hashCode == 3526149 && requestPage.equals("seat")) {
                            i = com.bytedance.android.live.liveinteract.plantform.c.a.b;
                        }
                        i = com.bytedance.android.live.liveinteract.plantform.c.a.a;
                    }
                    IVideoTalkAdminService a3 = IVideoTalkAdminService.a.a();
                    if (a3 != null) {
                        a3.apply(-1, i, "video_admin_operation_click");
                        return;
                    }
                    return;
                }
                if (num2 != null && num2.intValue() == 1) {
                    VideoTalkAdminInviteFragment.this.wannaCancelApply();
                    return;
                }
                if (num2 != null && num2.intValue() == 2) {
                    if (TalkRoomABSettingUtils.a(VideoTalkAdminInviteFragment.this.getMIsAnchor())) {
                        bVar = VideoTalkAdminInviteFragment.this.mDialog;
                        bVar.dismiss();
                        com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.TalkRoomFeedbackDialog a4 = e.a.a(com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.TalkRoomFeedbackDialog.b, com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.d(), VideoTalkAdminInviteFragment.this.getMIsAnchor(), VideoTalkAdminInviteFragment.this.getRequestPage(), (String) null, (com.bytedance.android.live.liveinteract.api.FeedbackDialogListener) null, 24, (Object) null);
                        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(VideoTalkAdminInviteFragment.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                        if (context == null) {
                            throw new u("null cannot be cast to non-null type android.support.v4.app.FragmentActivity");
                        }
                        a4.show(((FragmentActivity) ZeusTransformUtils.preCheckCast(context, FragmentActivity.class, "com.byted.broadcast.lite")).getSupportFragmentManager(), com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.TalkRoomFeedbackDialog.a);
                        return;
                    }
                    VideoTalkAdminInviteFragment.this.wannaDisconnect();
                }
            }
        }, View.OnClickListener.class, "com.byted.broadcast.lite"));
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().b(this.mPlayerStateObserver);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void wannaCancelApply() {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(requireContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        l.b(context, "requireContext()");
        glide.a d = new glide.a(context).d(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_radio_interact_cancel_apply_confirm, "string", "ttlive_live_radio_interact_cancel_apply_confirm")));
        String a = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_confirm, "string", "ttlive_confirm"));
        l.b(a, "ResUtil.getString(R.string.ttlive_confirm)");
        glide.a b = d.b(a, (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.fragment.VideoTalkAdminInviteFragment$wannaCancelApply$1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
                IVideoTalkAdminService a2 = IVideoTalkAdminService.a.a();
                if (a2 != null) {
                    a2.cancelApply();
                }
            }
        }, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite"));
        String a2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_cancel, "string", "ttlive_cancel"));
        l.b(a2, "ResUtil.getString(R.string.ttlive_cancel)");
        b.a(a2, (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.fragment.VideoTalkAdminInviteFragment$wannaCancelApply$2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
            }
        }, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void wannaDisconnect() {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(requireContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        l.b(context, "requireContext()");
        glide.a d = new glide.a(context).d(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_radio_interact_audience_disconnect_confirm, "string", "ttlive_live_radio_interact_audience_disconnect_confirm")));
        String a = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_confirm_kick_out, "string", "ttlive_live_interact_confirm_kick_out"));
        l.b(a, "ResUtil.getString(R.stri…nteract_confirm_kick_out)");
        glide.a b = d.b(a, (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.fragment.VideoTalkAdminInviteFragment$wannaDisconnect$1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                int i2;
                ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
                String requestPage = VideoTalkAdminInviteFragment.this.getRequestPage();
                int hashCode = requestPage.hashCode();
                if (hashCode == -1383228885) {
                    if (requestPage.equals("bottom")) {
                        i2 = com.bytedance.android.live.liveinteract.plantform.c.a.j;
                    }
                    i2 = com.bytedance.android.live.liveinteract.plantform.c.a.h;
                } else {
                    if (hashCode == 3526149 && requestPage.equals("seat")) {
                        i2 = com.bytedance.android.live.liveinteract.plantform.c.a.i;
                    }
                    i2 = com.bytedance.android.live.liveinteract.plantform.c.a.h;
                }
                IVideoTalkAdminService a2 = IVideoTalkAdminService.a.a();
                if (a2 != null) {
                    a2.disconnect(i2, true);
                }
            }
        }, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite"));
        String a2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_cancel, "string", "ttlive_cancel"));
        l.b(a2, "ResUtil.getString(R.string.ttlive_cancel)");
        b.a(a2, (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.fragment.VideoTalkAdminInviteFragment$wannaDisconnect$2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
            }
        }, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).f();
    }

    public final com.bytedance.android.live.liveinteract.plantform.base.a<Integer> getMSetTabCallback() {
        return this.mSetTabCallback;
    }

    public final void setMSetTabCallback(com.bytedance.android.live.liveinteract.plantform.base.a<Integer> aVar) {
        com.bytedance.android.live.liveinteract.plantform.base.a<Integer> aVar2 = (com.bytedance.android.live.liveinteract.plantform.base.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.liveinteract.plantform.base.a.class, "com.byted.broadcast.lite");
        l.d(aVar2, "<set-?>");
        this.mSetTabCallback = aVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onEndLinkClick() {
        if (TalkRoomABSettingUtils.a(this.mIsAnchor)) {
            com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.TalkRoomFeedbackDialog a = e.a.a(com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.TalkRoomFeedbackDialog.b, com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.d(), this.mIsAnchor, this.requestPage, (String) null, (com.bytedance.android.live.liveinteract.api.FeedbackDialogListener) null, 24, (Object) null);
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            if (context == null) {
                throw new u("null cannot be cast to non-null type android.support.v4.app.FragmentActivity");
            }
            a.show(((FragmentActivity) ZeusTransformUtils.preCheckCast(context, FragmentActivity.class, "com.byted.broadcast.lite")).getSupportFragmentManager(), com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.TalkRoomFeedbackDialog.a);
            return;
        }
        new j.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).a(5).b(ZeusTransformUtils.mapRes(R.string.ttlive_video_talk_room_turn_off_confirm_title, "string", "ttlive_video_talk_room_turn_off_confirm_title")).c(ZeusTransformUtils.mapRes(R.string.ttlive_video_talk_room_turn_off_tips, "string", "ttlive_video_talk_room_turn_off_tips")).a(2.0f).b(0, ZeusTransformUtils.mapRes(R.string.ttlive_video_talk_room_off_confirm, "string", "ttlive_video_talk_room_off_confirm"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.fragment.VideoTalkAdminInviteFragment$onEndLinkClick$liveDialog$1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
                IVideoTalkAnchorService a2 = IVideoTalkAnchorService.a.a();
                if (a2 != null) {
                    a2.finishVideoTalk();
                }
            }
        }, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).b(1, ZeusTransformUtils.mapRes(R.string.ttlive_cancel, "string", "ttlive_cancel"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.fragment.VideoTalkAdminInviteFragment$onEndLinkClick$liveDialog$2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
            }
        }, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).d(false).c();
    }

    public ViewGroup getTopView() {
        ViewGroup viewGroup = this.mTopView;
        if (viewGroup == null) {
            l.c("mTopView");
        }
        return viewGroup;
    }
}

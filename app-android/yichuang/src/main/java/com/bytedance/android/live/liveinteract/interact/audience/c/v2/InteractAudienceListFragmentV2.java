package com.bytedance.android.live.liveinteract.interact.audience.c.v2;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.m;
import com.bytedance.android.live.liveinteract.interact.audience.c.v2.InteractAudienceApplyListFragmentV2;
import com.bytedance.android.live.liveinteract.interact.audience.c.v2.InteractAudienceInviteListFragmentV2;
import com.bytedance.android.live.liveinteract.plantform.a.g;
import com.bytedance.android.live.liveinteract.videotalk.contract.VideoTalkDialogContract;
import com.bytedance.android.livesdk.chatroom.ui.DouyinLoadingLayout;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: InteractAudienceListFragmentV2.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 82\u00020\u00012\u00020\u0002:\u00018B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010$\u001a\u00020%H\u0016J\b\u0010&\u001a\u00020'H\u0016J\b\u0010(\u001a\u00020\u0019H\u0002J\u000e\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u0019J\u0010\u0010,\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\u0019H\u0002J\u0010\u0010-\u001a\u00020\u00072\u0006\u0010+\u001a\u00020\u0019H\u0002J&\u0010.\u001a\u0004\u0018\u00010\u001f2\u0006\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u0001022\b\u00103\u001a\u0004\u0018\u000104H\u0017J\b\u00105\u001a\u00020*H\u0016J\b\u00106\u001a\u00020*H\u0016J\u0006\u00107\u001a\u00020*R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u001fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u00069"}, d2 = {"Lcom/bytedance/android/live/liveinteract/interact/audience/fragment/v2/InteractAudienceListFragmentV2;", "Lcom/bytedance/android/live/liveinteract/videotalk/contract/VideoTalkDialogContract$View;", "Lcom/bytedance/android/live/liveinteract/interact/audience/fragment/v2/InteractAudienceListCallback;", "()V", "applyDialogFragment", "Lcom/bytedance/android/live/liveinteract/interact/audience/fragment/v2/InteractAudienceApplyListFragmentV2;", "inviteDialogFragment", "Lcom/bytedance/android/live/liveinteract/interact/audience/fragment/v2/InteractAudienceInviteListFragmentV2;", "loadDataSuccessCnt", "", "getLoadDataSuccessCnt", "()I", "setLoadDataSuccessCnt", "(I)V", "loadingView", "Lcom/bytedance/android/livesdk/chatroom/ui/DouyinLoadingLayout;", "mDataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "getMDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "setMDataCenter", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "mDataPanel", "Landroidx/core/widget/NestedScrollView;", "mIsAnchor", "", "getMIsAnchor", "()Z", "setMIsAnchor", "(Z)V", "mRootView", "Landroid/view/View;", "getMRootView", "()Landroid/view/View;", "setMRootView", "(Landroid/view/View;)V", "getHeight", "", "getTitle", "", "isVideoInteractOn", "loadListFragment", "", "isVideo", "obtainApplyFragment", "obtainInviteFragment", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDataLoadError", "onDataLoadSuccess", "unloadListFragment", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.interact.audience.c.a.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class InteractAudienceListFragmentV2 extends VideoTalkDialogContract.View implements InteractAudienceListCallback {

    /* renamed from: a, reason: collision with root package name */
    public View f5466a;

    /* renamed from: c, reason: collision with root package name */
    private boolean f5467c;
    private DouyinLoadingLayout d;
    private NestedScrollView e;
    private InteractAudienceApplyListFragmentV2 f;
    private InteractAudienceInviteListFragmentV2 g;
    private com.bytedance.ies.sdk.widgets.a h;
    private int i;
    private HashMap k;

    /* renamed from: b, reason: collision with root package name */
    public static final a f5465b = new a(null);
    private static final String j = j;
    private static final String j = j;

    @JvmStatic
    public static final InteractAudienceListFragmentV2 a(m.b bVar, com.bytedance.ies.sdk.widgets.a aVar) {
        return f5465b.a((m.b) ZeusTransformUtils.wrapperContextForParams(bVar, m.b.class, "com.byted.broadcast.lite"), aVar);
    }

    public void d() {
        HashMap hashMap = this.k;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public float getHeight() {
        return 432.0f;
    }

    public String getTitle() {
        return "";
    }

    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        d();
    }

    public static final /* synthetic */ void a(InteractAudienceListFragmentV2 interactAudienceListFragmentV2, m.b bVar) {
        interactAudienceListFragmentV2.mDialog = (m.b) ZeusTransformUtils.wrapperContextForParams(bVar, m.b.class, "com.byted.broadcast.lite");
    }

    public final void a(boolean z) {
        this.f5467c = z;
    }

    public final void a(com.bytedance.ies.sdk.widgets.a aVar) {
        this.h = aVar;
    }

    /* compiled from: InteractAudienceListFragmentV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/bytedance/android/live/liveinteract/interact/audience/fragment/v2/InteractAudienceListFragmentV2$Companion;", "", "()V", "APPLY_TAG", "", "INVITE_TAG", "TAG", "newInstance", "Lcom/bytedance/android/live/liveinteract/interact/audience/fragment/v2/InteractAudienceListFragmentV2;", "dialog", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/contract/LinkDialogContract$View;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.interact.audience.c.a.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        @JvmStatic
        public final InteractAudienceListFragmentV2 a(m.b bVar, com.bytedance.ies.sdk.widgets.a aVar) {
            m.b bVar2 = (m.b) ZeusTransformUtils.wrapperContextForParams(bVar, m.b.class, "com.byted.broadcast.lite");
            l.d(bVar2, "dialog");
            l.d(aVar, "dataCenter");
            InteractAudienceListFragmentV2 interactAudienceListFragmentV2 = new InteractAudienceListFragmentV2();
            InteractAudienceListFragmentV2.a(interactAudienceListFragmentV2, bVar2);
            interactAudienceListFragmentV2.a(aVar);
            Object b2 = aVar.b("data_is_anchor", false);
            l.b(b2, "dataCenter.get(WidgetCon…nt.DATA_IS_ANCHOR, false)");
            interactAudienceListFragmentV2.a(((Boolean) ZeusTransformUtils.preCheckCast(b2, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
            return interactAudienceListFragmentV2;
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        l.d(inflater, "inflater");
        View inflate = ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_interact_audience_list_fragment_v2, "layout", "ttlive_dialog_interact_audience_list_fragment_v2"), container, false, "com.byted.broadcast.lite");
        l.b(inflate, "inflater.inflate(R.layou…ent_v2, container, false)");
        this.f5466a = inflate;
        if (inflate == null) {
            l.c("mRootView");
        }
        View findViewById = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.loading_view, "id", "loading_view"));
        l.b(findViewById, "mRootView.findViewById(R.id.loading_view)");
        DouyinLoadingLayout douyinLoadingLayout = (DouyinLoadingLayout) ZeusTransformUtils.preCheckCast(findViewById, DouyinLoadingLayout.class, "com.byted.broadcast.lite");
        this.d = douyinLoadingLayout;
        if (douyinLoadingLayout == null) {
            l.c("loadingView");
        }
        douyinLoadingLayout.setVisibility(0);
        View view = this.f5466a;
        if (view == null) {
            l.c("mRootView");
        }
        View findViewById2 = view.findViewById(ZeusTransformUtils.mapRes(R.id.data_scroll_panel, "id", "data_scroll_panel"));
        l.b(findViewById2, "mRootView.findViewById(R.id.data_scroll_panel)");
        this.e = (NestedScrollView) ZeusTransformUtils.preCheckCast(findViewById2, NestedScrollView.class, "com.byted.broadcast.lite");
        if (e()) {
            b(true);
        }
        View view2 = this.f5466a;
        if (view2 == null) {
            l.c("mRootView");
        }
        return view2;
    }

    public final void b(boolean z) {
        com.bytedance.android.live.core.b.a.c(j, "interact audience loadListFragment");
        InteractAudienceApplyListFragmentV2 c2 = c(z);
        InteractAudienceInviteListFragmentV2 d = d(z);
        FragmentTransaction beginTransaction = getChildFragmentManager().beginTransaction();
        if (!c2.isAdded()) {
            beginTransaction.add(ZeusTransformUtils.mapRes(R.id.interact_apply_container, "id", "interact_apply_container"), (Fragment) ZeusTransformUtils.preCheckCast(c2, Fragment.class, "com.byted.broadcast.lite"), "apply_list");
        }
        if (!d.isAdded()) {
            beginTransaction.add(ZeusTransformUtils.mapRes(R.id.interact_invite_container, "id", "interact_invite_container"), (Fragment) ZeusTransformUtils.preCheckCast(d, Fragment.class, "com.byted.broadcast.lite"), "invite_list");
        }
        beginTransaction.commitAllowingStateLoss();
    }

    public final void c() {
        InteractAudienceInviteListFragmentV2 interactAudienceInviteListFragmentV2;
        com.bytedance.android.live.core.b.a.c(j, "interact audience unloadListFragment");
        InteractAudienceApplyListFragmentV2 interactAudienceApplyListFragmentV2 = this.f;
        if (interactAudienceApplyListFragmentV2 == null || (interactAudienceInviteListFragmentV2 = this.g) == null) {
            return;
        }
        getChildFragmentManager().beginTransaction().remove((Fragment) ZeusTransformUtils.preCheckCast(interactAudienceApplyListFragmentV2, Fragment.class, "com.byted.broadcast.lite")).remove((Fragment) ZeusTransformUtils.preCheckCast(interactAudienceInviteListFragmentV2, Fragment.class, "com.byted.broadcast.lite")).commitAllowingStateLoss();
        this.f = (InteractAudienceApplyListFragmentV2) ZeusTransformUtils.preCheckCast((Object) null, InteractAudienceApplyListFragmentV2.class, "com.byted.broadcast.lite");
        this.g = (InteractAudienceInviteListFragmentV2) ZeusTransformUtils.preCheckCast((Object) null, InteractAudienceInviteListFragmentV2.class, "com.byted.broadcast.lite");
    }

    private final InteractAudienceApplyListFragmentV2 c(boolean z) {
        InteractAudienceApplyListFragmentV2 interactAudienceApplyListFragmentV2 = this.f;
        if (interactAudienceApplyListFragmentV2 != null) {
            return interactAudienceApplyListFragmentV2;
        }
        InteractAudienceApplyListFragmentV2.a aVar = InteractAudienceApplyListFragmentV2.f5455a;
        m.b bVar = this.mDialog;
        l.b(bVar, "mDialog");
        InteractAudienceApplyListFragmentV2 a2 = aVar.a(bVar, z, this.h, (InteractAudienceListCallback) ZeusTransformUtils.preCheckCast(this, InteractAudienceListCallback.class, "com.byted.broadcast.lite"));
        this.f = a2;
        return a2;
    }

    private final InteractAudienceInviteListFragmentV2 d(boolean z) {
        InteractAudienceInviteListFragmentV2 interactAudienceInviteListFragmentV2 = this.g;
        if (interactAudienceInviteListFragmentV2 != null) {
            return interactAudienceInviteListFragmentV2;
        }
        InteractAudienceInviteListFragmentV2.a aVar = InteractAudienceInviteListFragmentV2.f5461a;
        m.b bVar = this.mDialog;
        l.b(bVar, "mDialog");
        InteractAudienceInviteListFragmentV2 a2 = aVar.a(bVar, z, this.h, (InteractAudienceListCallback) ZeusTransformUtils.preCheckCast(this, InteractAudienceListCallback.class, "com.byted.broadcast.lite"));
        this.g = a2;
        return a2;
    }

    private final boolean e() {
        com.bytedance.android.live.liveinteract.plantform.a.g s = g.-CC.s();
        return s != null && s.f(2);
    }

    @Override // com.bytedance.android.live.liveinteract.interact.audience.c.v2.InteractAudienceListCallback
    public void b() {
        DouyinLoadingLayout douyinLoadingLayout = this.d;
        if (douyinLoadingLayout == null) {
            l.c("loadingView");
        }
        douyinLoadingLayout.setVisibility(8);
    }

    @Override // com.bytedance.android.live.liveinteract.interact.audience.c.v2.InteractAudienceListCallback
    public void a() {
        int i = this.i + 1;
        this.i = i;
        if (i >= 2) {
            DouyinLoadingLayout douyinLoadingLayout = this.d;
            if (douyinLoadingLayout == null) {
                l.c("loadingView");
            }
            douyinLoadingLayout.setVisibility(8);
        }
    }
}

package com.bytedance.android.live.liveinteract.videotalk.fragment;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListContract;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListFragment;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.list.ListCallback;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.b;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.m;
import com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkAdminService;
import com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkAnchorService;
import com.bytedance.android.live.liveinteract.plantform.base.a;
import com.bytedance.android.live.liveinteract.plantform.core.AdminLinkManager;
import com.bytedance.android.live.liveinteract.plantform.core.AnchorLinkManager;
import com.bytedance.android.live.liveinteract.plantform.core.IAdminLinkListener;
import com.bytedance.android.live.liveinteract.plantform.model.d;
import com.bytedance.android.live.liveinteract.videotalk.adapter.VideoTalkGuestViewBinder;
import com.bytedance.android.live.liveinteract.videotalk.presenter.VideoTalkListApplyPresenter;
import com.bytedance.android.livesdk.common.e;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableConverter;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import me.a.a.c;

/* compiled from: VideoTalkListApplyDialogFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0013H\u0016J\u001a\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u0018\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001cH\u0014R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001f"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/fragment/VideoTalkListApplyDialogFragment;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkApplyListFragment;", "()V", "adapterCallback", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/ListCallback;", "getAdapterCallback", "()Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/ListCallback;", "setAdapterCallback", "(Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/ListCallback;)V", "mPermitCallback", "Lcom/bytedance/android/live/liveinteract/plantform/core/IAdminLinkListener;", "mTabCallback", "Lcom/bytedance/android/live/liveinteract/plantform/base/Callback;", "", "getMTabCallback", "()Lcom/bytedance/android/live/liveinteract/plantform/base/Callback;", "setMTabCallback", "(Lcom/bytedance/android/live/liveinteract/plantform/base/Callback;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onViewCreated", "view", "Landroid/view/View;", "updateAutoApplyModeTipsState", "isError", "", "dataEmpty", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class VideoTalkListApplyDialogFragment extends b {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private HashMap _$_findViewCache;
    private s adapterCallback;
    private IAdminLinkListener mPermitCallback;
    private a<Integer> mTabCallback;

    @JvmStatic
    public static final VideoTalkListApplyDialogFragment newInstance(m.b bVar, a<Integer> aVar, com.bytedance.ies.sdk.widgets.a aVar2) {
        return INSTANCE.newInstance((m.b) ZeusTransformUtils.wrapperContextForParams(bVar, m.b.class, "com.byted.broadcast.lite"), (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite"), aVar2);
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

    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public VideoTalkListApplyDialogFragment() {
        super(false);
        this.adapterCallback = (s) ZeusTransformUtils.preCheckCast(new VideoTalkListApplyDialogFragment$adapterCallback$1(this), s.class, "com.byted.broadcast.lite");
    }

    public static final /* synthetic */ void access$setMDialog$p(VideoTalkListApplyDialogFragment videoTalkListApplyDialogFragment, m.b bVar) {
        videoTalkListApplyDialogFragment.mDialog = (m.b) ZeusTransformUtils.wrapperContextForParams(bVar, m.b.class, "com.byted.broadcast.lite");
    }

    public final a<Integer> getMTabCallback() {
        return this.mTabCallback;
    }

    public final void setMTabCallback(a<Integer> aVar) {
        this.mTabCallback = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
    }

    public final s getAdapterCallback() {
        return this.adapterCallback;
    }

    public final void setAdapterCallback(s sVar) {
        s sVar2 = (s) ZeusTransformUtils.wrapperContextForParams(sVar, s.class, "com.byted.broadcast.lite");
        l.d(sVar2, "<set-?>");
        this.adapterCallback = sVar2;
    }

    /* compiled from: VideoTalkListApplyDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J*\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0007¨\u0006\f"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/fragment/VideoTalkListApplyDialogFragment$Companion;", "", "()V", "newInstance", "Lcom/bytedance/android/live/liveinteract/videotalk/fragment/VideoTalkListApplyDialogFragment;", "view", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/contract/LinkDialogContract$View;", "callback", "Lcom/bytedance/android/live/liveinteract/plantform/base/Callback;", "", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        @JvmStatic
        public final VideoTalkListApplyDialogFragment newInstance(m.b bVar, a<Integer> aVar, com.bytedance.ies.sdk.widgets.a aVar2) {
            m.b bVar2 = (m.b) ZeusTransformUtils.wrapperContextForParams(bVar, m.b.class, "com.byted.broadcast.lite");
            a<Integer> aVar3 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
            l.d(bVar2, "view");
            VideoTalkListApplyDialogFragment videoTalkListApplyDialogFragment = new VideoTalkListApplyDialogFragment();
            videoTalkListApplyDialogFragment.setMTabCallback(aVar3);
            VideoTalkListApplyDialogFragment.access$setMDialog$p(videoTalkListApplyDialogFragment, bVar2);
            videoTalkListApplyDialogFragment.setDataCenter(aVar2);
            return videoTalkListApplyDialogFragment;
        }
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.mPresenter = (b.a) ZeusTransformUtils.preCheckCast(new VideoTalkListApplyPresenter(getRoom(), (a.b) ZeusTransformUtils.preCheckCast(this, a.b.class, "com.byted.broadcast.lite")), b.a.class, "com.byted.broadcast.lite");
        ((a.a) ZeusTransformUtils.preCheckCast(this.mPresenter, a.a.class, "com.byted.broadcast.lite")).attach((e) ZeusTransformUtils.preCheckCast(this, e.class, "com.byted.broadcast.lite"));
        ((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ak.a.a().a(com.bytedance.android.live.liveinteract.api.b.a.e.class).as((ObservableConverter) ZeusTransformUtils.preCheckCast(autoDispose(), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<com.bytedance.android.live.liveinteract.api.b.a.e>() { // from class: com.bytedance.android.live.liveinteract.videotalk.fragment.VideoTalkListApplyDialogFragment$onCreate$1
            public /* synthetic */ void accept(Object obj) {
                accept((com.bytedance.android.live.liveinteract.api.b.a.e) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.liveinteract.api.b.a.e.class, "com.byted.broadcast.lite"));
            }

            public final void accept(com.bytedance.android.live.liveinteract.api.b.a.e eVar) {
                List a;
                VideoTalkListApplyDialogFragment videoTalkListApplyDialogFragment = VideoTalkListApplyDialogFragment.this;
                LinearLayout mError = videoTalkListApplyDialogFragment.getMError();
                boolean z = true;
                boolean z2 = mError != null && mError.getVisibility() == 0;
                me.a.a.e mAdapter = VideoTalkListApplyDialogFragment.this.getMAdapter();
                if (mAdapter != null && (a = mAdapter.a()) != null) {
                    z = a.isEmpty();
                }
                videoTalkListApplyDialogFragment.updateAutoApplyModeTipsState(z2, z);
                me.a.a.e mAdapter2 = VideoTalkListApplyDialogFragment.this.getMAdapter();
                if (mAdapter2 != null) {
                    mAdapter2.notifyDataSetChanged();
                }
            }
        }, Consumer.class, "com.byted.broadcast.lite"));
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        l.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
        me.a.a.e mAdapter = getMAdapter();
        if (mAdapter != null) {
            mAdapter.a(d.class, (c) ZeusTransformUtils.preCheckCast(new VideoTalkGuestViewBinder(this.adapterCallback, 0), c.class, "com.byted.broadcast.lite"));
        }
        TextView mInviteTv = getMInviteTv();
        if (mInviteTv != null) {
            mInviteTv.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.fragment.VideoTalkListApplyDialogFragment$onViewCreated$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    com.bytedance.android.live.liveinteract.plantform.base.a<Integer> mTabCallback = VideoTalkListApplyDialogFragment.this.getMTabCallback();
                    if (mTabCallback != null) {
                        mTabCallback.run(1);
                    }
                }
            }, View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        updateAutoApplyModeTipsState(false, true);
    }

    public void onDestroy() {
        AdminLinkManager adminLinkManager;
        AnchorLinkManager anchorLinkManager;
        super.onDestroy();
        a.a aVar = (a.a) ZeusTransformUtils.preCheckCast(this.mPresenter, a.a.class, "com.byted.broadcast.lite");
        if (aVar != null) {
            aVar.detach();
        }
        IAdminLinkListener iAdminLinkListener = this.mPermitCallback;
        if (iAdminLinkListener != null) {
            if (isAnchor()) {
                IVideoTalkAnchorService a = IVideoTalkAnchorService.a.a();
                if (a == null || (anchorLinkManager = a.getAnchorLinkManager()) == null) {
                    return;
                }
                anchorLinkManager.b(iAdminLinkListener);
                return;
            }
            IVideoTalkAdminService a2 = IVideoTalkAdminService.a.a();
            if (a2 == null || (adminLinkManager = a2.getAdminLinkManager()) == null) {
                return;
            }
            adminLinkManager.b(iAdminLinkListener);
        }
    }

    public void updateAutoApplyModeTipsState(boolean isError, boolean dataEmpty) {
        if (!isError && !dataEmpty) {
            com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.et;
            l.b(cVar, "LivePluginProperties.VIDEO_TALK_NEED_VERIFY");
            if (!((Boolean) ZeusTransformUtils.preCheckCast(cVar.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.apply_mode_tips_layout, "id", "apply_mode_tips_layout")), LinearLayout.class, "com.byted.broadcast.lite");
                if (linearLayout != null) {
                    ay.c((View) ZeusTransformUtils.preCheckCast(linearLayout, View.class, "com.byted.broadcast.lite"));
                    return;
                }
                return;
            }
        }
        LinearLayout linearLayout2 = (LinearLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.apply_mode_tips_layout, "id", "apply_mode_tips_layout")), LinearLayout.class, "com.byted.broadcast.lite");
        if (linearLayout2 != null) {
            ay.a((View) ZeusTransformUtils.preCheckCast(linearLayout2, View.class, "com.byted.broadcast.lite"));
        }
    }
}

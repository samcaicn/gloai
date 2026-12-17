package com.bytedance.android.live.liveinteract.videotalk.fragment;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.audio.b.b;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.m;
import com.bytedance.android.live.liveinteract.videotalk.fragment.VideoTalkInviteSearchFragment;
import com.bytedance.android.live.liveinteract.videotalk.fragment.VideoTalkListInviteDialogFragment;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.utils.ae;
import com.bytedance.android.livesdk.utils.bs;
import com.bytedance.ies.sdk.widgets.a;
import com.bytedance.ies.sdk.widgets.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: VideoTalkInviteContainerFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 52\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u00015B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010!\u001a\u00020\"H\u0016J\b\u0010#\u001a\u00020$H\u0016J\u0012\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0003H\u0016J&\u0010(\u001a\u0004\u0018\u00010)2\u0006\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-2\b\u0010.\u001a\u0004\u0018\u00010/H\u0016J\b\u00100\u001a\u00020&H\u0016J\u001a\u00101\u001a\u00020&2\u0006\u00102\u001a\u00020)2\b\u0010.\u001a\u0004\u0018\u00010/H\u0016J\u000e\u00103\u001a\u00020&2\u0006\u00104\u001a\u00020\u001cR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u00066"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/fragment/VideoTalkInviteContainerFragment;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/audio/contract/AudioTalkInviteContainerContract$View;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "()V", "handler", "Landroid/os/Handler;", "getHandler", "()Landroid/os/Handler;", "inviteDialog", "Lcom/bytedance/android/live/liveinteract/videotalk/fragment/VideoTalkListInviteDialogFragment;", "getInviteDialog", "()Lcom/bytedance/android/live/liveinteract/videotalk/fragment/VideoTalkListInviteDialogFragment;", "setInviteDialog", "(Lcom/bytedance/android/live/liveinteract/videotalk/fragment/VideoTalkListInviteDialogFragment;)V", "mDataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "getMDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "setMDataCenter", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "searchDialog", "Lcom/bytedance/android/live/liveinteract/videotalk/fragment/VideoTalkInviteSearchFragment;", "getSearchDialog", "()Lcom/bytedance/android/live/liveinteract/videotalk/fragment/VideoTalkInviteSearchFragment;", "setSearchDialog", "(Lcom/bytedance/android/live/liveinteract/videotalk/fragment/VideoTalkInviteSearchFragment;)V", "totalFragment", "Landroidx/fragment/app/Fragment;", "getTotalFragment", "()Landroid/support/v4/app/Fragment;", "setTotalFragment", "(Landroid/support/v4/app/Fragment;)V", "getHeight", "", "getTitle", "", "onChanged", "", "t", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onViewCreated", "view", "showFragment", "fragment", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class VideoTalkInviteContainerFragment extends b.a implements Observer<d> {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private HashMap _$_findViewCache;
    private final Handler handler = new Handler();
    private VideoTalkListInviteDialogFragment inviteDialog;
    private a mDataCenter;
    private VideoTalkInviteSearchFragment searchDialog;
    private Fragment totalFragment;

    @JvmStatic
    public static final VideoTalkInviteContainerFragment newInstance(m.b bVar, a aVar) {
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

    public String getTitle() {
        return "";
    }

    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public static final /* synthetic */ void access$setMDialog$p(VideoTalkInviteContainerFragment videoTalkInviteContainerFragment, m.b bVar) {
        videoTalkInviteContainerFragment.mDialog = (m.b) ZeusTransformUtils.wrapperContextForParams(bVar, m.b.class, "com.byted.broadcast.lite");
    }

    public /* synthetic */ void onChanged(Object obj) {
        onChanged((d) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite"));
    }

    public final Fragment getTotalFragment() {
        return this.totalFragment;
    }

    public final void setTotalFragment(Fragment fragment) {
        this.totalFragment = fragment;
    }

    public final VideoTalkListInviteDialogFragment getInviteDialog() {
        return this.inviteDialog;
    }

    public final void setInviteDialog(VideoTalkListInviteDialogFragment videoTalkListInviteDialogFragment) {
        this.inviteDialog = videoTalkListInviteDialogFragment;
    }

    public final VideoTalkInviteSearchFragment getSearchDialog() {
        return this.searchDialog;
    }

    public final void setSearchDialog(VideoTalkInviteSearchFragment videoTalkInviteSearchFragment) {
        this.searchDialog = videoTalkInviteSearchFragment;
    }

    public final a getMDataCenter() {
        return this.mDataCenter;
    }

    public final void setMDataCenter(a aVar) {
        this.mDataCenter = aVar;
    }

    public final Handler getHandler() {
        return this.handler;
    }

    /* compiled from: VideoTalkInviteContainerFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0007¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/fragment/VideoTalkInviteContainerFragment$Companion;", "", "()V", "newInstance", "Lcom/bytedance/android/live/liveinteract/videotalk/fragment/VideoTalkInviteContainerFragment;", "dialog", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/contract/LinkDialogContract$View;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        @JvmStatic
        public final VideoTalkInviteContainerFragment newInstance(m.b bVar, a aVar) {
            m.b bVar2 = (m.b) ZeusTransformUtils.wrapperContextForParams(bVar, m.b.class, "com.byted.broadcast.lite");
            l.d(bVar2, "dialog");
            VideoTalkInviteContainerFragment videoTalkInviteContainerFragment = new VideoTalkInviteContainerFragment();
            videoTalkInviteContainerFragment.setMDataCenter(aVar);
            VideoTalkInviteContainerFragment.access$setMDialog$p(videoTalkInviteContainerFragment, bVar2);
            return videoTalkInviteContainerFragment;
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        l.d(inflater, "inflater");
        return ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_interact_video_talk_invite_container, "layout", "ttlive_dialog_interact_video_talk_invite_container"), container, false, "com.byted.broadcast.lite");
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        l.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
        VideoTalkListInviteDialogFragment.Companion companion = VideoTalkListInviteDialogFragment.INSTANCE;
        m.b bVar = this.mDialog;
        l.b(bVar, "mDialog");
        this.inviteDialog = companion.newInstance(bVar, this.mDataCenter);
        VideoTalkInviteSearchFragment.Companion companion2 = VideoTalkInviteSearchFragment.INSTANCE;
        m.b bVar2 = this.mDialog;
        l.b(bVar2, "mDialog");
        this.searchDialog = companion2.newInstance(bVar2, this.mDataCenter);
        a aVar = this.mDataCenter;
        if (aVar != null) {
            aVar.a("data_video_talk_show_invite_list_or_search", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        }
        a aVar2 = this.mDataCenter;
        if (aVar2 != null) {
            aVar2.a("data_video_talk_show_invite_list_or_search", false);
        }
    }

    public void onDestroy() {
        super.onDestroy();
        this.handler.removeCallbacksAndMessages(null);
        a aVar = this.mDataCenter;
        if (aVar != null) {
            aVar.a((Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        }
    }

    public float getHeight() {
        return ay.c(bs.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) * 1.2f) - 48;
    }

    public final void showFragment(Fragment fragment) {
        l.d(fragment, "fragment");
        if (!fragment.isAdded()) {
            if (this.totalFragment == null) {
                getChildFragmentManager().beginTransaction().add(ZeusTransformUtils.mapRes(R.id.invite_container, "id", "invite_container"), fragment, fragment.getClass().getName()).commitAllowingStateLoss();
            } else {
                FragmentTransaction beginTransaction = getChildFragmentManager().beginTransaction();
                Fragment fragment2 = this.totalFragment;
                if (fragment2 == null) {
                    l.a();
                }
                beginTransaction.hide(fragment2).add(ZeusTransformUtils.mapRes(R.id.invite_container, "id", "invite_container"), fragment, fragment.getClass().getName()).commitAllowingStateLoss();
            }
        } else {
            Fragment fragment3 = this.totalFragment;
            if (fragment3 != null) {
                getChildFragmentManager().beginTransaction().hide(fragment3).show(fragment).commitAllowingStateLoss();
            }
        }
        this.totalFragment = fragment;
    }

    public void onChanged(d dVar) {
        if (dVar == null) {
            return;
        }
        String a = dVar.a();
        if (a.hashCode() == 73092145 && a.equals("data_video_talk_show_invite_list_or_search")) {
            Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite");
            if (this.searchDialog == null || this.inviteDialog == null || bool == null) {
                return;
            }
            if (bool.booleanValue()) {
                VideoTalkInviteSearchFragment videoTalkInviteSearchFragment = this.searchDialog;
                if (videoTalkInviteSearchFragment != null) {
                    showFragment((Fragment) ZeusTransformUtils.preCheckCast(videoTalkInviteSearchFragment, Fragment.class, "com.byted.broadcast.lite"));
                    this.handler.postDelayed((Runnable) ZeusTransformUtils.preCheckCast(new Runnable() { // from class: com.bytedance.android.live.liveinteract.videotalk.fragment.VideoTalkInviteContainerFragment$onChanged$$inlined$let$lambda$1
                        @Override // java.lang.Runnable
                        public final void run() {
                            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(VideoTalkInviteContainerFragment.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                            VideoTalkInviteSearchFragment searchDialog = VideoTalkInviteContainerFragment.this.getSearchDialog();
                            ae.a(context, searchDialog != null ? searchDialog.getMEditText() : null);
                        }
                    }, Runnable.class, "com.byted.broadcast.lite"), 100L);
                    return;
                }
                return;
            }
            VideoTalkListInviteDialogFragment videoTalkListInviteDialogFragment = this.inviteDialog;
            if (videoTalkListInviteDialogFragment != null) {
                showFragment((Fragment) ZeusTransformUtils.preCheckCast(videoTalkListInviteDialogFragment, Fragment.class, "com.byted.broadcast.lite"));
            }
        }
    }
}

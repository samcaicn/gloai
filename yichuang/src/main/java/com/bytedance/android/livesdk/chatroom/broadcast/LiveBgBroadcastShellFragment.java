package com.bytedance.android.livesdk.chatroom.broadcast;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.chat.OnBackPressedListener;
import com.bytedance.android.livesdkapi.depend.model.broadcast.ILiveBgBroadcastFragment;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: LiveBgBroadcastShellFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\u000b\u0018\u0000 92\u00020\u00012\u00020\u00022\u00020\u0003:\u00019B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\bH\u0002J\b\u0010\u0010\u001a\u00020\u000eH\u0016J\b\u0010\u0011\u001a\u00020\u000eH\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u0012\u0010\u0014\u001a\u00020\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0013H\u0016J&\u0010\u0018\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010\u001d\u001a\u00020\u000eH\u0016J\u0010\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020 H\u0016J\u0010\u0010!\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020\u000eH\u0016J\u001a\u0010%\u001a\u00020\u000e2\b\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010(\u001a\u00020\u0013H\u0016J\b\u0010)\u001a\u00020\u000eH\u0016J:\u0010*\u001a\u00020\u000e2\b\u0010+\u001a\u0004\u0018\u00010\u00162\b\u0010,\u001a\u0004\u0018\u00010-2\b\u0010.\u001a\u0004\u0018\u00010/2\b\u00100\u001a\u0004\u0018\u00010/2\b\u00101\u001a\u0004\u0018\u00010/H\u0016J\b\u00102\u001a\u00020\u000eH\u0016J\u0010\u00103\u001a\u00020\u000e2\u0006\u00104\u001a\u00020\u0013H\u0016J$\u00105\u001a\u00020\u000e2\u0006\u00106\u001a\u00020\u00132\b\u00107\u001a\u0004\u0018\u00010/2\b\u00108\u001a\u0004\u0018\u00010/H\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/broadcast/LiveBgBroadcastShellFragment;", "Lcom/bytedance/android/live/core/ui/BaseFragment;", "Lcom/bytedance/android/live/broadcast/api/IBroadcastFunctionBridge;", "Lcom/bytedance/android/livesdkapi/depend/model/broadcast/ILiveBgBroadcastFragment;", "()V", "mBroadcastCoreFragment", "Lcom/bytedance/android/live/room/IBroadcastCoreFragment;", "mLiveInteractionFragment", "Lcom/bytedance/android/live/room/IInteractionFragment;", "mRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "mRootView", "Landroid/view/View;", "finish", "", "getInteractionFragment", "hideInteractionFragment", "initDumpView", "isTrialToReal", "", "onActivityCreated", "savedInstanceState", "Landroid/os/Bundle;", "onBackPressed", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onDestroy", "onLiveStreamPushKbps", "kbps", "", "onNetworkStatus", "status", "", "onSurfaceRenderReady", "setPlaceHolderBg", "drawable", "Landroid/graphics/drawable/Drawable;", "isHide", "showInteractionFragment", "showLiveEndDialog", "bundle", "bannedUrl", "", "bannedDialogTitle", "", "bannedReason", "bannedDialogContent", "stopLive", "switchRecordEnable", "enable", "updateSmallIllegalDialog", "show", IHostAction.BUNDLE_TITLE, "content", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.broadcast.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveBgBroadcastShellFragment extends com.bytedance.android.live.core.f.a implements com.bytedance.android.live.broadcast.api.a, ILiveBgBroadcastFragment {
    public static final a a = new a(null);
    private View b;
    private com.bytedance.android.live.room.b c;
    private Room d;
    private HashMap e;

    public void a() {
        HashMap hashMap = this.e;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public void finish() {
    }

    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        a();
    }

    /* compiled from: LiveBgBroadcastShellFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/broadcast/LiveBgBroadcastShellFragment$Companion;", "", "()V", "ARGS_EXTRA", "", "LIVE_END", "TAG", "newInstance", "Lcom/bytedance/android/livesdkapi/depend/model/broadcast/ILiveBgBroadcastFragment;", "extra", "Landroid/os/Bundle;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.broadcast.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final ILiveBgBroadcastFragment a(Bundle bundle) {
            Bundle bundle2 = new Bundle();
            bundle2.putBundle("extra", bundle);
            LiveBgBroadcastShellFragment liveBgBroadcastShellFragment = new LiveBgBroadcastShellFragment();
            liveBgBroadcastShellFragment.setArguments(bundle2);
            return (ILiveBgBroadcastFragment) ZeusTransformUtils.preCheckCast(liveBgBroadcastShellFragment, ILiveBgBroadcastFragment.class, "com.byted.broadcast.lite");
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        l.d(inflater, "inflater");
        View inflate = ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.ttlive_bg_broadcast_fragment_shell_layout, "layout", "ttlive_bg_broadcast_fragment_shell_layout"), container, false, "com.byted.broadcast.lite");
        l.b(inflate, "inflater.inflate(R.layou…layout, container, false)");
        this.b = inflate;
        if (inflate == null) {
            l.c("mRootView");
        }
        return inflate;
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        ((IPerformanceManager) ZeusTransformUtils.preCheckCast(e.a(IPerformanceManager.class), IPerformanceManager.class, "com.byted.broadcast.lite")).setIsAnchor(true);
        ((IPerformanceManager) ZeusTransformUtils.preCheckCast(e.a(IPerformanceManager.class), IPerformanceManager.class, "com.byted.broadcast.lite")).setIsLive(true);
        ((IPerformanceManager) ZeusTransformUtils.preCheckCast(e.a(IPerformanceManager.class), IPerformanceManager.class, "com.byted.broadcast.lite")).monitorPerformance("create_live");
        ((IPerformanceManager) ZeusTransformUtils.preCheckCast(e.a(IPerformanceManager.class), IPerformanceManager.class, "com.byted.broadcast.lite")).startTimerMonitor(a.hashCode());
        ((IPerformanceManager) ZeusTransformUtils.preCheckCast(e.a(IPerformanceManager.class), IPerformanceManager.class, "com.byted.broadcast.lite")).onEnterRoom();
        IService a2 = e.a(m.class);
        l.b(a2, "ServiceManager.getServic…IRoomService::class.java)");
        this.d = ((m) ZeusTransformUtils.preCheckCast(a2, m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
        if (fragmentActivity == null) {
            l.a();
        }
        l.b(fragmentActivity, "activity!!");
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        Fragment findFragmentByTag = supportFragmentManager.findFragmentByTag("IBroadcastCoreFragment");
        if (findFragmentByTag != null) {
            supportFragmentManager.beginTransaction().remove(findFragmentByTag).commitAllowingStateLoss();
        }
        IBroadcastService iBroadcastService = (IBroadcastService) ZeusTransformUtils.preCheckCast(e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.broadcast.api.a aVar = (com.bytedance.android.live.broadcast.api.a) ZeusTransformUtils.preCheckCast(this, com.bytedance.android.live.broadcast.api.a_.class, "com.byted.broadcast.lite");
        Bundle arguments = getArguments();
        Fragment createBgBroadcastFragment = iBroadcastService.createBgBroadcastFragment(aVar, arguments != null ? arguments.getBundle("extra") : null);
        if (ZeusTransformUtils.instanceOf(createBgBroadcastFragment, com.bytedance.android.live.room.b_.class)) {
            this.c = (com.bytedance.android.live.room.b) ZeusTransformUtils.preCheckCast(createBgBroadcastFragment, com.bytedance.android.live.room.b_.class, "com.byted.broadcast.lite");
        }
        supportFragmentManager.beginTransaction().add(ZeusTransformUtils.mapRes(R.id.core_container, "id", "core_container"), createBgBroadcastFragment, "IBroadcastCoreFragment").commit();
    }

    public boolean onBackPressed() {
        FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
        if (fragmentActivity == null) {
            l.a();
        }
        l.b(fragmentActivity, "activity!!");
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        l.b(supportFragmentManager, "activity!!.supportFragmentManager");
        List fragments = supportFragmentManager.getFragments();
        l.b(fragments, "activity!!.supportFragmentManager.fragments");
        if (fragments == null) {
            return false;
        }
        Iterator it = fragments.iterator();
        while (it.hasNext()) {
            Fragment fragment = (Fragment) ZeusTransformUtils.preCheckCast(it.next(), Fragment.class, "com.byted.broadcast.lite");
            if (ZeusTransformUtils.instanceOf(fragment, OnBackPressedListener.class) && ((OnBackPressedListener) ZeusTransformUtils.preCheckCast(fragment, OnBackPressedListener.class, "com.byted.broadcast.lite")).onBackPressed()) {
                return true;
            }
        }
        return false;
    }

    public void onDestroy() {
        super.onDestroy();
        ((IPerformanceManager) ZeusTransformUtils.preCheckCast(e.a(IPerformanceManager.class), IPerformanceManager.class, "com.byted.broadcast.lite")).setIsLive(false);
        ((IPerformanceManager) ZeusTransformUtils.preCheckCast(e.a(IPerformanceManager.class), IPerformanceManager.class, "com.byted.broadcast.lite")).onModuleStop("stream");
        ((IPerformanceManager) ZeusTransformUtils.preCheckCast(e.a(IPerformanceManager.class), IPerformanceManager.class, "com.byted.broadcast.lite")).stopTimerMonitor(hashCode());
        ((IPerformanceManager) ZeusTransformUtils.preCheckCast(e.a(IPerformanceManager.class), IPerformanceManager.class, "com.byted.broadcast.lite")).onExitRoom();
        ((IPerformanceManager) ZeusTransformUtils.preCheckCast(e.a(IPerformanceManager.class), IPerformanceManager.class, "com.byted.broadcast.lite")).release(hashCode());
        ((IPerformanceManager) ZeusTransformUtils.preCheckCast(e.a(IPerformanceManager.class), IPerformanceManager.class, "com.byted.broadcast.lite")).setPushStreamInfo(-1.0d, -1.0d, -1.0d);
    }
}

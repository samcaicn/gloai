package com.bytedance.android.livesdk.chatroom.broadcast;

import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.rxutils.autodispose.d;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.room.e;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.broadcast.utils.LiveRealStartUtils;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.event.g;
import com.bytedance.android.livesdkapi.depend.chat.OnBackPressedListener;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.livesdkapi.view.IBackPress;
import com.bytedance.common.utility.collection.WeakHandler;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableConverter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: LiveBroadcastShellFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\r\u0018\u0000 R2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001RB\u0005¢\u0006\u0002\u0010\u0005J\b\u0010\u0018\u001a\u00020\rH\u0002J\u0012\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\u0012\u0010\u001d\u001a\u00020\u001a2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0013H\u0002J\b\u0010\u001f\u001a\u00020\u001aH\u0016J\b\u0010 \u001a\u00020\u001aH\u0002J\b\u0010!\u001a\u00020\u000fH\u0016J\u0012\u0010\"\u001a\u00020\u001a2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\"\u0010%\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020'2\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J\b\u0010+\u001a\u00020\u000fH\u0016J&\u0010,\u001a\u0004\u0018\u00010\u00152\u0006\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u0001002\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\b\u00101\u001a\u00020\u001aH\u0016J\u0010\u00102\u001a\u00020\u001a2\u0006\u00103\u001a\u000204H\u0016J\u0010\u00105\u001a\u00020\u001a2\u0006\u00106\u001a\u00020'H\u0016J\b\u00107\u001a\u00020\u001aH\u0016J\b\u00108\u001a\u00020\u001aH\u0002J\u0010\u00109\u001a\u00020\u001a2\u0006\u0010:\u001a\u00020\rH\u0002J\u001a\u0010;\u001a\u00020\u001a2\b\u0010<\u001a\u0004\u0018\u00010\u00072\u0006\u0010=\u001a\u00020\u000fH\u0016J\u0010\u0010>\u001a\u00020\u001a2\u0006\u0010?\u001a\u00020\u000fH\u0002J\b\u0010@\u001a\u00020\u001aH\u0016J:\u0010A\u001a\u00020\u001a2\b\u0010B\u001a\u0004\u0018\u00010$2\b\u0010C\u001a\u0004\u0018\u00010D2\b\u0010E\u001a\u0004\u0018\u00010F2\b\u0010G\u001a\u0004\u0018\u00010F2\b\u0010H\u001a\u0004\u0018\u00010FH\u0016J8\u0010I\u001a\u00020\u001a2\b\u0010B\u001a\u0004\u0018\u00010$2\b\u0010C\u001a\u0004\u0018\u00010D2\b\u0010E\u001a\u0004\u0018\u00010F2\b\u0010G\u001a\u0004\u0018\u00010F2\b\u0010H\u001a\u0004\u0018\u00010FJ\b\u0010J\u001a\u00020\u001aH\u0016J\u0010\u0010K\u001a\u00020\u001a2\u0006\u0010L\u001a\u00020\u000fH\u0016J$\u0010M\u001a\u00020\u001a2\u0006\u0010N\u001a\u00020\u000f2\b\u0010O\u001a\u0004\u0018\u00010F2\b\u0010P\u001a\u0004\u0018\u00010FH\u0016J\b\u0010Q\u001a\u00020\u000fH\u0002R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006S"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/broadcast/LiveBroadcastShellFragment;", "Lcom/bytedance/android/live/core/ui/BaseFragment;", "Lcom/bytedance/android/live/broadcast/api/IBroadcastFunctionBridge;", "Lcom/bytedance/android/livesdkapi/view/IBackPress;", "Lcom/bytedance/common/utility/collection/WeakHandler$IHandler;", "()V", "mBackgroundDrawable", "Landroid/graphics/drawable/Drawable;", "mBackgroundView", "Lcom/bytedance/android/live/core/widget/HSImageView;", "mBroadcastCoreFragment", "Lcom/bytedance/android/live/room/IBroadcastCoreFragment;", "mInteractionFragment", "Lcom/bytedance/android/live/room/IInteractionFragment;", "mIsTrialToReal", "", "mLiveEndFragment", "Lcom/bytedance/android/live/room/ILiveBroadcastEndFragment;", "mRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "mRootView", "Landroid/view/View;", "mWeakHandler", "Lcom/bytedance/common/utility/collection/WeakHandler;", "getInteractionFragment", "handleMsg", "", "msg", "Landroid/os/Message;", "handleOnRealStartSuccess", "room", "hideInteractionFragment", "initDumpView", "isTrialToReal", "onActivityCreated", "savedInstanceState", "Landroid/os/Bundle;", "onActivityResult", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "onBackPressed", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onDestroy", "onLiveStreamPushKbps", "kbps", "", "onNetworkStatus", "status", "onSurfaceRenderReady", "registerLiveRealStart", "removeInteractionFragment", "fragment", "setPlaceHolderBg", "drawable", "isHide", "showBroadcastCoreFragment", "isFromTrial", "showInteractionFragment", "showLiveEndDialog", "bundle", "bannedUrl", "", "bannedDialogTitle", "", "bannedReason", "bannedDialogContent", "showLiveEndFragmentDialog", "stopLive", "switchRecordEnable", "enable", "updateSmallIllegalDialog", "show", IHostAction.BUNDLE_TITLE, "content", "useLiveEndNewStyle", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.broadcast.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveBroadcastShellFragment extends com.bytedance.android.live.core.f.a implements com.bytedance.android.live.broadcast.api.a, IBackPress, WeakHandler.IHandler {
    public static final a a = new a(null);
    private View b;
    private com.bytedance.android.live.room.b c;
    private e d;
    private Room e;
    private HSImageView f;
    private Drawable g;
    private boolean h;
    private WeakHandler i = new WeakHandler((WeakHandler.IHandler) ZeusTransformUtils.preCheckCast(this, WeakHandler.IHandler.class, "com.byted.broadcast.lite"));
    private HashMap j;

    public void a() {
        HashMap hashMap = this.j;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public void handleMsg(Message msg) {
    }

    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveBroadcastShellFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "event", "Lcom/bytedance/android/livesdk/event/LiveRealStartEvent;", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.broadcast.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T> implements Consumer<g> {
        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((g) ZeusTransformUtils.preCheckCast(obj, g.class, "com.byted.broadcast.lite"));
        }

        public final void a(g gVar) {
            LiveBroadcastShellFragment.this.h = true;
            LiveRealStartUtils.a.a(gVar, (Activity) ZeusTransformUtils.preCheckCast((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveBroadcastShellFragment.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), LiveBroadcastShellFragment.this.e, LiveBroadcastShellFragment.this.f, LiveBroadcastShellFragment.this.g, (LiveRealStartUtils.a.InterfaceC0056a) ZeusTransformUtils.preCheckCast(new LiveRealStartUtils.a.InterfaceC0056a() { // from class: com.bytedance.android.livesdk.chatroom.broadcast.b.b.1
                @Override // com.bytedance.android.livesdk.chatroom.broadcast.utils.LiveRealStartUtils.a.InterfaceC0056a
                public void a(Room room) {
                    LiveBroadcastShellFragment.this.a(room);
                }
            }, LiveRealStartUtils.a.InterfaceC0056a.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: LiveBroadcastShellFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/broadcast/LiveBroadcastShellFragment$Companion;", "", "()V", "ARGS_EXTRA", "", "TAG", "newInstance", "Landroidx/fragment/app/Fragment;", "extra", "Landroid/os/Bundle;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.broadcast.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final Fragment a(Bundle bundle) {
            Bundle bundle2 = new Bundle();
            bundle2.putBundle("extra", bundle);
            LiveBroadcastShellFragment liveBroadcastShellFragment = new LiveBroadcastShellFragment();
            liveBroadcastShellFragment.setArguments(bundle2);
            return (Fragment) ZeusTransformUtils.preCheckCast(liveBroadcastShellFragment, Fragment.class, "com.byted.broadcast.lite");
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        l.d(inflater, "inflater");
        View inflate = ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.ttlive_broadcast_fragment_shell_layout, "layout", "ttlive_broadcast_fragment_shell_layout"), container, false, "com.byted.broadcast.lite");
        l.b(inflate, "inflater.inflate(R.layou…layout, container, false)");
        this.b = inflate;
        if (inflate == null) {
            l.c("mRootView");
        }
        this.f = (HSImageView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.live_activity_background, "id", "live_activity_background")), HSImageView.class, "com.byted.broadcast.lite");
        View view = this.b;
        if (view == null) {
            l.c("mRootView");
        }
        return view;
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        ((IPerformanceManager) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IPerformanceManager.class), IPerformanceManager.class, "com.byted.broadcast.lite")).setIsAnchor(true);
        ((IPerformanceManager) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IPerformanceManager.class), IPerformanceManager.class, "com.byted.broadcast.lite")).setIsLive(true);
        ((IPerformanceManager) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IPerformanceManager.class), IPerformanceManager.class, "com.byted.broadcast.lite")).monitorPerformance("create_live");
        ((IPerformanceManager) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IPerformanceManager.class), IPerformanceManager.class, "com.byted.broadcast.lite")).startTimerMonitor(a.hashCode());
        ((IPerformanceManager) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IPerformanceManager.class), IPerformanceManager.class, "com.byted.broadcast.lite")).onEnterRoom();
        a(false);
        b();
    }

    private final void a(boolean z) {
        IService a2 = com.bytedance.android.live.m.e.a(m.class);
        l.b(a2, "ServiceManager.getServic…IRoomService::class.java)");
        this.e = ((m) ZeusTransformUtils.preCheckCast(a2, m.class, "com.byted.broadcast.lite")).getCurrentRoom();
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
        Bundle arguments = getArguments();
        Bundle bundle = arguments != null ? arguments.getBundle("extra") : null;
        if (bundle != null) {
            bundle.putBoolean("from_trial", z);
        }
        Fragment createLiveBroadcastFragment = ((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).createLiveBroadcastFragment((com.bytedance.android.live.broadcast.api.a) ZeusTransformUtils.preCheckCast(this, com.bytedance.android.live.broadcast.api.a_.class, "com.byted.broadcast.lite"), bundle);
        if (ZeusTransformUtils.instanceOf(createLiveBroadcastFragment, com.bytedance.android.live.room.b_.class)) {
            this.c = (com.bytedance.android.live.room.b) ZeusTransformUtils.preCheckCast(createLiveBroadcastFragment, com.bytedance.android.live.room.b_.class, "com.byted.broadcast.lite");
        }
        supportFragmentManager.beginTransaction().add(ZeusTransformUtils.mapRes(R.id.core_container, "id", "core_container"), createLiveBroadcastFragment, "IBroadcastCoreFragment").commit();
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        e eVar = this.d;
        if (eVar != null) {
            eVar.onActivityResult(requestCode, resultCode, data);
        }
    }

    public boolean onBackPressed() {
        FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
        if (fragmentActivity != null) {
            l.b(fragmentActivity, "activity ?: return false");
            if (ZeusTransformUtils.instanceOf(this.d, DialogFragment.class)) {
                e eVar = this.d;
                if (eVar == null) {
                    throw new u("null cannot be cast to non-null type android.support.v4.app.DialogFragment");
                }
                Dialog dialog = ((DialogFragment) ZeusTransformUtils.preCheckCast(eVar, DialogFragment.class, "com.byted.broadcast.lite")).getDialog();
                if (dialog != null) {
                    Window window = dialog.getWindow();
                    FragmentActivity fragmentActivity2 = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
                    if (fragmentActivity2 == null) {
                        l.a();
                    }
                    l.b(fragmentActivity2, "getActivity()!!");
                    if (window != fragmentActivity2.getWindow()) {
                        return false;
                    }
                }
            }
            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            l.b(supportFragmentManager, "activity.supportFragmentManager");
            List fragments = supportFragmentManager.getFragments();
            l.b(fragments, "activity.supportFragmentManager.fragments");
            Iterator it = fragments.iterator();
            while (it.hasNext()) {
                Fragment fragment = (Fragment) ZeusTransformUtils.preCheckCast(it.next(), Fragment.class, "com.byted.broadcast.lite");
                if (!ZeusTransformUtils.instanceOf(fragment, OnBackPressedListener.class)) {
                    fragment = null;
                }
                OnBackPressedListener onBackPressedListener = (OnBackPressedListener) ZeusTransformUtils.preCheckCast(fragment, OnBackPressedListener.class, "com.byted.broadcast.lite");
                if (onBackPressedListener != null && onBackPressedListener.onBackPressed()) {
                    return true;
                }
            }
        }
        return false;
    }

    private final void b() {
        ((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ak.a.a().a(g.class).observeOn(AndroidSchedulers.mainThread()).compose(j.a((Fragment) ZeusTransformUtils.preCheckCast(this, Fragment.class, "com.byted.broadcast.lite"))).as((ObservableConverter) ZeusTransformUtils.preCheckCast(d.a((Fragment) ZeusTransformUtils.preCheckCast(this, Fragment.class, "com.byted.broadcast.lite")), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new b(), Consumer.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Room room) {
        if (room == null) {
            return;
        }
        this.e = room;
        IService a2 = com.bytedance.android.live.m.e.a(m.class);
        l.b(a2, "ServiceManager.getServic…IRoomService::class.java)");
        ((m) ZeusTransformUtils.preCheckCast(a2, m.class, "com.byted.broadcast.lite")).setCurrentRoom(room);
        if (((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
        if (fragmentActivity == null) {
            l.a();
        }
        l.b(fragmentActivity, "activity!!");
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        l.b(supportFragmentManager, "activity!!.supportFragmentManager");
        List fragments = supportFragmentManager.getFragments();
        l.b(fragments, "activity!!.supportFragmentManager.fragments");
        Iterator it = fragments.iterator();
        while (it.hasNext()) {
            Fragment fragment = (Fragment) ZeusTransformUtils.preCheckCast(it.next(), Fragment.class, "com.byted.broadcast.lite");
            if (ZeusTransformUtils.instanceOf(fragment, DialogFragment.class)) {
                ((DialogFragment) ZeusTransformUtils.preCheckCast(fragment, DialogFragment.class, "com.byted.broadcast.lite")).dismissAllowingStateLoss();
            }
        }
        a(true);
    }

    public void onDestroy() {
        super.onDestroy();
        ((IPerformanceManager) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IPerformanceManager.class), IPerformanceManager.class, "com.byted.broadcast.lite")).setIsLive(false);
        ((IPerformanceManager) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IPerformanceManager.class), IPerformanceManager.class, "com.byted.broadcast.lite")).onModuleStop("stream");
        ((IPerformanceManager) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IPerformanceManager.class), IPerformanceManager.class, "com.byted.broadcast.lite")).stopTimerMonitor(hashCode());
        ((IPerformanceManager) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IPerformanceManager.class), IPerformanceManager.class, "com.byted.broadcast.lite")).onExitRoom();
        ((IPerformanceManager) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IPerformanceManager.class), IPerformanceManager.class, "com.byted.broadcast.lite")).release(hashCode());
        ((IPerformanceManager) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IPerformanceManager.class), IPerformanceManager.class, "com.byted.broadcast.lite")).setPushStreamInfo(-1.0d, -1.0d, -1.0d);
    }
}

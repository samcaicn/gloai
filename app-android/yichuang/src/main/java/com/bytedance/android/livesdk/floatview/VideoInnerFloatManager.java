package com.bytedance.android.livesdk.floatview;

import android.R;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.utils.ba;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livehostapi.foundation.depend.IHostAppMonitorListener;
import com.bytedance.android.livesdk.chatroom.event.AudioCommentStopPlayEvent;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.utils.bs;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.InnerContextEntity;
import com.bytedance.android.livesdkapi.view.IVideoFloatManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashSet;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.functions.Function0;

/* compiled from: VideoInnerFloatManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 *2\u00020\u0001:\u0001*B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\u001a\u0010\u0011\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018J\u0016\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0016J\u0010\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0010\u0010\u001e\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\u0010\u0010\u001e\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016J\u0016\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0016J\u0010\u0010 \u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0014\u0010!\u001a\u0004\u0018\u00010\u00162\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002J\u000e\u0010\"\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020#J\u0006\u0010$\u001a\u00020\u0007J\u0010\u0010%\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\rH\u0016J\u0012\u0010&\u001a\u00020\u00122\b\u0010'\u001a\u0004\u0018\u00010\tH\u0016J\u000e\u0010(\u001a\u00020\u00122\u0006\u0010)\u001a\u00020\u0007R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/bytedance/android/livesdk/floatview/VideoInnerFloatManager;", "Lcom/bytedance/android/livesdkapi/view/IVideoFloatManager;", "()V", "mCloseActivitySet", "Ljava/util/HashSet;", "", "mShopResumeFlag", "", "mVideoFloatManager", "Lcom/bytedance/android/livesdkapi/view/IVideoFloatManager$VideoFloatManagerListener;", "mVideoFloatView", "Lcom/bytedance/android/livesdk/floatview/VideoFloatWindowView;", "params", "Landroid/widget/RelativeLayout$LayoutParams;", "getParams", "()Landroid/widget/RelativeLayout$LayoutParams;", "videoFloatWindowPlay", "attach", "", "activity", "Landroid/app/Activity;", "container", "Landroid/widget/FrameLayout;", "context", "Lcom/bytedance/android/livesdkapi/view/IVideoFloatManager$AutoFloatEnable;", "attachFragment", "fragment", "Landroidx/fragment/app/Fragment;", "rootView", "autoDetach", "detach", "detachFragment", "ensureFloatingView", "getActivityRoot", "isClosed", "Landroid/content/Context;", "isInnerFloatPlay", "layoutParams", "setVideoFloatManagerListener", "listener", "toggleLiveAudio", "mute", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.floatview.o, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class VideoInnerFloatManager implements IVideoFloatManager {
    public static final a a = new a(null);
    private static final VideoFloatWindowLifecycle g;
    private static final kotlin.g h;
    private static final kotlin.g i;
    private VideoFloatWindowView b;
    private IVideoFloatManager.VideoFloatManagerListener c;
    private HashSet<Integer> d;
    private boolean e;
    private boolean f;

    private VideoInnerFloatManager() {
        VideoFloatWindowHelper.a.k();
        IHostApp iHostApp = (IHostApp) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostApp.class), IHostApp.class, "com.byted.broadcast.lite");
        if (iHostApp != null) {
            iHostApp.registerLiveLifeCycleListener((IHostAppMonitorListener) ZeusTransformUtils.preCheckCast(g, IHostAppMonitorListener.class, "com.byted.broadcast.lite"));
        }
        this.d = new HashSet<>();
    }

    public /* synthetic */ VideoInnerFloatManager(kotlin.jvm.internal.g gVar) {
        this();
    }

    public static final /* synthetic */ FrameLayout a(VideoInnerFloatManager videoInnerFloatManager, Activity activity) {
        return videoInnerFloatManager.d((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"));
    }

    public static final /* synthetic */ void b(VideoInnerFloatManager videoInnerFloatManager, Activity activity) {
        videoInnerFloatManager.c((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: VideoInnerFloatManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0011\u001a\u00020\u0012R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R!\u0010\t\u001a\u00020\n8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u000e\u0010\b\u0012\u0004\b\u000b\u0010\u0002\u001a\u0004\b\f\u0010\rR\u0010\u0010\u000f\u001a\u00020\u00108\u0002X\u0083\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/livesdk/floatview/VideoInnerFloatManager$Companion;", "", "()V", "fragmentLifecycleListener", "Lcom/bytedance/android/livesdk/floatview/ILiveFragmentLifecycleListener;", "getFragmentLifecycleListener", "()Lcom/bytedance/android/livesdk/floatview/ILiveFragmentLifecycleListener;", "fragmentLifecycleListener$delegate", "Lkotlin/Lazy;", "instance", "Lcom/bytedance/android/livesdk/floatview/VideoInnerFloatManager;", "instance$annotations", "getInstance", "()Lcom/bytedance/android/livesdk/floatview/VideoInnerFloatManager;", "instance$delegate", "lifecycleListener", "Lcom/bytedance/android/livesdk/floatview/VideoFloatWindowLifecycle;", "isAppBackground", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.floatview.o$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        public final ILiveFragmentLifecycleListener a() {
            kotlin.g gVar = VideoInnerFloatManager.h;
            a aVar = VideoInnerFloatManager.a;
            return (ILiveFragmentLifecycleListener) ZeusTransformUtils.preCheckCast(gVar.a(), ILiveFragmentLifecycleListener.class, "com.byted.broadcast.lite");
        }

        public final VideoInnerFloatManager c() {
            kotlin.g gVar = VideoInnerFloatManager.i;
            a aVar = VideoInnerFloatManager.a;
            return (VideoInnerFloatManager) ZeusTransformUtils.preCheckCast(gVar.a(), VideoInnerFloatManager.class, "com.byted.broadcast.lite");
        }

        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final boolean b() {
            return VideoInnerFloatManager.g.getB();
        }
    }

    /* compiled from: VideoInnerFloatManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\u0003H\u0016J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\u000f"}, d2 = {"com/bytedance/android/livesdk/floatview/VideoInnerFloatManager$Companion$lifecycleListener$1", "Lcom/bytedance/android/live/broadcast/api/ILiveLifecycleListener;", "onBackToDesktop", "", "context", "Landroid/content/Context;", "onCreate", "activity", "Landroid/app/Activity;", "onDesktopToBack", "onDestory", "onPause", "onResume", "onStart", "onStop", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.floatview.o$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements com.bytedance.android.live.broadcast.api.c {
        public void a(Context context) {
        }

        d() {
        }

        public void a(Activity activity) {
            InnerContextEntity i;
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(activity2, "activity");
            IService a = com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class);
            kotlin.jvm.internal.l.b(a, "ServiceManager.getServic…IRoomService::class.java)");
            if (((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom() != null) {
                if (ZeusTransformUtils.instanceOf(activity2, IVideoFloatManager.AutoFloatEnable.class) && ((IVideoFloatManager.AutoFloatEnable) ZeusTransformUtils.preCheckCast(activity2, IVideoFloatManager.AutoFloatEnable.class, "com.byted.broadcast.lite")).isAutoFloatEnable()) {
                    return;
                }
                VideoInnerFloatManager.a.c().d.add(Integer.valueOf(activity2.hashCode()));
                Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(VideoFloatWindowHelper.a.l(), Iterable.class, "com.byted.broadcast.lite");
                VideoFloatWindowView videoFloatWindowView = VideoInnerFloatManager.a.c().b;
                if (s.a(iterable, (videoFloatWindowView == null || (i = videoFloatWindowView.getI()) == null) ? null : i.getRequestPage())) {
                    return;
                }
                VideoInnerFloatManager.b(VideoInnerFloatManager.a.c(), activity2);
            }
        }

        public void b(Activity activity) {
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(activity2, "activity");
            VideoInnerFloatManager.a.c().b(activity2);
            if (VideoInnerFloatManager.a.c().d.contains(Integer.valueOf(activity2.hashCode()))) {
                VideoInnerFloatManager.a.c().d.remove(Integer.valueOf(activity2.hashCode()));
            }
        }

        public void c(Activity activity) {
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(activity2, "activity");
            if (!VideoInnerFloatManager.a.c().a((Context) ZeusTransformUtils.preCheckCast(activity2, Context.class, "com.byted.broadcast.lite")) && VideoFloatWindowHelper.a.k()) {
                if (ZeusTransformUtils.instanceOf(activity2, IVideoFloatManager.AutoFloatEnable.class) && VideoFloatWindowHelper.a.a(((IVideoFloatManager.AutoFloatEnable) ZeusTransformUtils.preCheckCast(activity2, IVideoFloatManager.AutoFloatEnable.class, "com.byted.broadcast.lite")).getRequestPage()) && ((IVideoFloatManager.AutoFloatEnable) ZeusTransformUtils.preCheckCast(activity2, IVideoFloatManager.AutoFloatEnable.class, "com.byted.broadcast.lite")).isAutoFloatEnable()) {
                    VideoInnerFloatManager.a.c().a(activity2);
                } else {
                    VideoInnerFloatManager.b(VideoInnerFloatManager.a.c(), activity2);
                }
            }
        }

        public void d(Activity activity) {
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(activity2, "activity");
            if ((VideoInnerFloatManager.a.b() && VideoFloatWindowHelper.a.a((Context) ZeusTransformUtils.preCheckCast(activity2, Context.class, "com.byted.broadcast.lite"))) || activity2.isFinishing()) {
                VideoInnerFloatManager.a.c().b(activity2);
            }
        }

        public void e(Activity activity) {
            VideoFloatWindowView videoFloatWindowView;
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(activity2, "activity");
            VideoFloatWindowView videoFloatWindowView2 = VideoInnerFloatManager.a.c().b;
            ViewParent parent = videoFloatWindowView2 != null ? videoFloatWindowView2.getParent() : null;
            if (!ZeusTransformUtils.instanceOf(parent, View.class)) {
                parent = null;
            }
            View view = (View) ZeusTransformUtils.preCheckCast(parent, View.class, "com.byted.broadcast.lite");
            if (!kotlin.jvm.internal.l.a((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(ba.a(view != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite") : null), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), activity2) || (videoFloatWindowView = VideoInnerFloatManager.a.c().b) == null) {
                return;
            }
            videoFloatWindowView.e();
        }

        public void f(Activity activity) {
            VideoFloatWindowView videoFloatWindowView;
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(activity2, "activity");
            VideoFloatWindowView videoFloatWindowView2 = VideoInnerFloatManager.a.c().b;
            ViewParent parent = videoFloatWindowView2 != null ? videoFloatWindowView2.getParent() : null;
            if (!ZeusTransformUtils.instanceOf(parent, View.class)) {
                parent = null;
            }
            View view = (View) ZeusTransformUtils.preCheckCast(parent, View.class, "com.byted.broadcast.lite");
            if (!kotlin.jvm.internal.l.a((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(ba.a(view != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite") : null), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), activity2) || (videoFloatWindowView = VideoInnerFloatManager.a.c().b) == null) {
                return;
            }
            videoFloatWindowView.f();
        }
    }

    static {
        Application application = (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(application, "GlobalContext.getApplication()");
        g = new VideoFloatWindowLifecycle((Context) ZeusTransformUtils.preCheckCast(application, Context.class, "com.byted.broadcast.lite"), (com.bytedance.android.live.broadcast.api.c) ZeusTransformUtils.preCheckCast(new d(), com.bytedance.android.live.broadcast.api.c.class, "com.byted.broadcast.lite"));
        h = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(b.a, Function0.class, "com.byted.broadcast.lite"));
        i = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(c.a, Function0.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: VideoInnerFloatManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\t\n\u0000\n\u0002\b\u0003*\u0001\u0001\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "com/bytedance/android/livesdk/floatview/VideoInnerFloatManager$Companion$fragmentLifecycleListener$2$1", "invoke", "()Lcom/bytedance/android/livesdk/floatview/VideoInnerFloatManager$Companion$fragmentLifecycleListener$2$1;"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.floatview.o$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b extends kotlin.jvm.internal.m implements Function0<AnonymousClass1> {
        public static final b a = new b();

        b() {
            super(0);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.android.livesdk.floatview.o$b$1] */
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AnonymousClass1 invoke() {
            return new ILiveFragmentLifecycleListener() { // from class: com.bytedance.android.livesdk.floatview.o.b.1
                @Override // com.bytedance.android.livesdk.floatview.ILiveFragmentLifecycleListener
                public void a(Fragment fragment, FrameLayout frameLayout) {
                    kotlin.jvm.internal.l.d(fragment, "fragment");
                    kotlin.jvm.internal.l.d(frameLayout, "rootView");
                    if (ZeusTransformUtils.instanceOf(fragment, IVideoFloatManager.AutoFloatEnable.class) && ((IVideoFloatManager.AutoFloatEnable) ZeusTransformUtils.preCheckCast(fragment, IVideoFloatManager.AutoFloatEnable.class, "com.byted.broadcast.lite")).isAutoFloatEnable()) {
                        if (VideoInnerFloatManager.a.c().b == null) {
                            VideoInnerFloatManager.a.c().a(frameLayout, (IVideoFloatManager.AutoFloatEnable) ZeusTransformUtils.preCheckCast(fragment, IVideoFloatManager.AutoFloatEnable.class, "com.byted.broadcast.lite"));
                        }
                        VideoInnerFloatManager.a.c().e = true;
                    }
                }

                @Override // com.bytedance.android.livesdk.floatview.ILiveFragmentLifecycleListener
                public void b(Fragment fragment, FrameLayout frameLayout) {
                    kotlin.jvm.internal.l.d(fragment, "fragment");
                    kotlin.jvm.internal.l.d(frameLayout, "rootView");
                    if (ZeusTransformUtils.instanceOf(fragment, IVideoFloatManager.AutoFloatEnable.class) && ((IVideoFloatManager.AutoFloatEnable) ZeusTransformUtils.preCheckCast(fragment, IVideoFloatManager.AutoFloatEnable.class, "com.byted.broadcast.lite")).isAutoFloatEnable()) {
                        FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(fragment.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
                        if ((VideoInnerFloatManager.a.b() && VideoFloatWindowHelper.a.a((Context) ZeusTransformUtils.preCheckCast(fragmentActivity, Context.class, "com.byted.broadcast.lite"))) || (fragmentActivity != null && fragmentActivity.isFinishing())) {
                            VideoInnerFloatManager.a.c().a(frameLayout);
                            VideoInnerFloatManager.a.c().e = false;
                        } else {
                            if (VideoInnerFloatManager.a.b()) {
                                return;
                            }
                            VideoFloatWindowView videoFloatWindowView = VideoInnerFloatManager.a.c().b;
                            if (videoFloatWindowView != null) {
                                videoFloatWindowView.g();
                            }
                            VideoInnerFloatManager.a.c().a(frameLayout);
                            VideoInnerFloatManager.a.c().e = false;
                        }
                    }
                }

                @Override // com.bytedance.android.livesdk.floatview.ILiveFragmentLifecycleListener
                public void c(Fragment fragment, FrameLayout frameLayout) {
                    kotlin.jvm.internal.l.d(fragment, "fragment");
                    kotlin.jvm.internal.l.d(frameLayout, "rootView");
                    VideoFloatWindowView videoFloatWindowView = VideoInnerFloatManager.a.c().b;
                    if (videoFloatWindowView != null) {
                        videoFloatWindowView.e();
                    }
                }

                @Override // com.bytedance.android.livesdk.floatview.ILiveFragmentLifecycleListener
                public void d(Fragment fragment, FrameLayout frameLayout) {
                    kotlin.jvm.internal.l.d(fragment, "fragment");
                    kotlin.jvm.internal.l.d(frameLayout, "rootView");
                    VideoFloatWindowView videoFloatWindowView = VideoInnerFloatManager.a.c().b;
                    if (videoFloatWindowView != null) {
                        videoFloatWindowView.f();
                    }
                }

                @Override // com.bytedance.android.livesdk.floatview.ILiveFragmentLifecycleListener
                public void e(Fragment fragment, FrameLayout frameLayout) {
                    kotlin.jvm.internal.l.d(fragment, "fragment");
                    kotlin.jvm.internal.l.d(frameLayout, "rootView");
                    if (ZeusTransformUtils.instanceOf(fragment, IVideoFloatManager.AutoFloatEnable.class) && ((IVideoFloatManager.AutoFloatEnable) ZeusTransformUtils.preCheckCast(fragment, IVideoFloatManager.AutoFloatEnable.class, "com.byted.broadcast.lite")).isAutoFloatEnable() && ((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(fragment.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) != null) {
                        VideoFloatWindowView videoFloatWindowView = VideoInnerFloatManager.a.c().b;
                        if (videoFloatWindowView != null) {
                            videoFloatWindowView.g();
                        }
                        VideoInnerFloatManager.a.c().a(frameLayout);
                        VideoInnerFloatManager.a.c().e = false;
                    }
                }
            };
        }
    }

    /* compiled from: VideoInnerFloatManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/floatview/VideoInnerFloatManager;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.floatview.o$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c extends kotlin.jvm.internal.m implements Function0<VideoInnerFloatManager> {
        public static final c a = new c();

        c() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final VideoInnerFloatManager invoke() {
            return new VideoInnerFloatManager(null);
        }
    }

    public final boolean a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "activity");
        return this.d.contains(Integer.valueOf(context2.hashCode()));
    }

    public final boolean a() {
        return (a.c().b != null && this.e) || this.f;
    }

    private final void b(FrameLayout frameLayout) {
        if (this.b != null) {
            return;
        }
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(frameLayout.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(context, "container.context");
        VideoFloatWindowView videoFloatWindowView = new VideoFloatWindowView(context, 1);
        FrameLayout videoContainer = videoFloatWindowView.getVideoContainer();
        if (videoContainer != null) {
            videoContainer.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(e(), ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        }
        this.b = videoFloatWindowView;
        setVideoFloatManagerListener(this.c);
    }

    public final void a(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        FrameLayout d2 = d(activity2);
        if (!ZeusTransformUtils.instanceOf(activity2, IVideoFloatManager.AutoFloatEnable.class)) {
            activity2 = null;
        }
        a(d2, (IVideoFloatManager.AutoFloatEnable) ZeusTransformUtils.preCheckCast(activity2, IVideoFloatManager.AutoFloatEnable.class, "com.byted.broadcast.lite"));
    }

    public final void a(FrameLayout frameLayout, IVideoFloatManager.AutoFloatEnable autoFloatEnable) {
        InnerContextEntity i2;
        VideoFloatWindowView videoFloatWindowView;
        IVideoFloatManager.AutoFloatEnable autoFloatEnable2 = (IVideoFloatManager.AutoFloatEnable) ZeusTransformUtils.wrapperContextForParams(autoFloatEnable, IVideoFloatManager.AutoFloatEnable.class, "com.byted.broadcast.lite");
        IService a2 = com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class);
        kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic…IRoomService::class.java)");
        Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a2, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        String str = null;
        if (currentRoom != null && frameLayout != null) {
            b(frameLayout);
            if (autoFloatEnable2 != null && (videoFloatWindowView = this.b) != null) {
                videoFloatWindowView.setContainContext(new InnerContextEntity(autoFloatEnable2, frameLayout, true));
            }
            VideoFloatWindowView videoFloatWindowView2 = this.b;
            if ((videoFloatWindowView2 != null ? videoFloatWindowView2.getParent() : null) == frameLayout) {
                VideoFloatWindowView videoFloatWindowView3 = this.b;
                if (videoFloatWindowView3 != null) {
                    videoFloatWindowView3.a(currentRoom);
                    return;
                }
                return;
            }
            VideoFloatWindowView videoFloatWindowView4 = this.b;
            ViewParent parent = videoFloatWindowView4 != null ? videoFloatWindowView4.getParent() : null;
            if (!ZeusTransformUtils.instanceOf(parent, ViewGroup.class)) {
                parent = null;
            }
            ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, "com.byted.broadcast.lite");
            if (viewGroup != null) {
                viewGroup.removeView((View) ZeusTransformUtils.preCheckCast(this.b, View.class, "com.byted.broadcast.lite"));
            }
            if (frameLayout != null) {
                frameLayout.addView((View) ZeusTransformUtils.preCheckCast(this.b, View.class, "com.byted.broadcast.lite"));
            }
            VideoFloatWindowView videoFloatWindowView5 = this.b;
            if (videoFloatWindowView5 != null) {
                videoFloatWindowView5.a(currentRoom);
            }
        }
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(VideoFloatWindowHelper.a.l(), Iterable.class, "com.byted.broadcast.lite");
        VideoFloatWindowView videoFloatWindowView6 = a.c().b;
        if (videoFloatWindowView6 != null && (i2 = videoFloatWindowView6.getI()) != null) {
            str = i2.getRequestPage();
        }
        if (s.a(iterable, str)) {
            com.bytedance.android.livesdk.log.filter.i a3 = com.bytedance.android.livesdk.log.h.a().a(com.bytedance.android.livesdk.u.c.n.class);
            kotlin.jvm.internal.l.b(a3, "logFilter");
            Map a4 = a3.a();
            kotlin.jvm.internal.l.b(a4, "logFilter.map");
            a4.put("data_type", "commerce_data");
        } else {
            com.bytedance.android.livesdk.log.filter.i a5 = com.bytedance.android.livesdk.log.h.a().a(com.bytedance.android.livesdk.u.c.n.class);
            kotlin.jvm.internal.l.b(a5, "logFilter");
            a5.a().remove("data_type");
        }
        com.bytedance.android.livesdk.ak.a.a().a(new AudioCommentStopPlayEvent());
    }

    public final void b(Activity activity) {
        a(d((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite")));
    }

    public final void a(FrameLayout frameLayout) {
        VideoFloatWindowView videoFloatWindowView = this.b;
        if (videoFloatWindowView != null) {
            if (kotlin.jvm.internal.l.a(frameLayout, videoFloatWindowView != null ? videoFloatWindowView.getParent() : null)) {
                videoFloatWindowView.a();
                if (frameLayout != null) {
                    frameLayout.removeView((View) ZeusTransformUtils.preCheckCast(this.b, View.class, "com.byted.broadcast.lite"));
                }
                this.b = (VideoFloatWindowView) ZeusTransformUtils.preCheckCast((Object) null, VideoFloatWindowView.class, "com.byted.broadcast.lite");
            }
        }
    }

    private final void c(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        VideoFloatWindowView videoFloatWindowView = this.b;
        if (videoFloatWindowView != null) {
            a aVar = a;
            VideoFloatWindowView videoFloatWindowView2 = aVar.c().b;
            ViewParent parent = videoFloatWindowView2 != null ? videoFloatWindowView2.getParent() : null;
            if (!ZeusTransformUtils.instanceOf(parent, View.class)) {
                parent = null;
            }
            View view = (View) ZeusTransformUtils.preCheckCast(parent, View.class, "com.byted.broadcast.lite");
            Activity activity3 = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(ba.a(view != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite") : null), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
            if (!kotlin.jvm.internal.l.a(activity3, activity2)) {
                aVar.c().d.add(Integer.valueOf(activity3.hashCode()));
                videoFloatWindowView.a();
                VideoFloatWindowView videoFloatWindowView3 = this.b;
                ViewParent parent2 = videoFloatWindowView3 != null ? videoFloatWindowView3.getParent() : null;
                if (!ZeusTransformUtils.instanceOf(parent2, ViewGroup.class)) {
                    parent2 = null;
                }
                ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(parent2, ViewGroup.class, "com.byted.broadcast.lite");
                if (viewGroup != null) {
                    viewGroup.removeView((View) ZeusTransformUtils.preCheckCast(this.b, View.class, "com.byted.broadcast.lite"));
                }
                this.b = (VideoFloatWindowView) ZeusTransformUtils.preCheckCast((Object) null, VideoFloatWindowView.class, "com.byted.broadcast.lite");
            }
        }
    }

    /* compiled from: VideoInnerFloatManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\t\u001a\u00020\u0003H\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016J\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016¨\u0006\u000f"}, d2 = {"com/bytedance/android/livesdk/floatview/VideoInnerFloatManager$setVideoFloatManagerListener$1", "Lcom/bytedance/android/livesdk/floatview/IFloatViewListener;", "onAutoClose", "", "onClick", "onClose", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onReturnClick", "onShow", "onVideoChange", "width", "", "height", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.floatview.o$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e implements IFloatViewListener {
        @Override // com.bytedance.android.livesdk.floatview.IFloatViewListener
        public void a(int i, int i2) {
        }

        @Override // com.bytedance.android.livesdk.floatview.IFloatViewListener
        public void a(Configuration configuration) {
        }

        e() {
        }

        @Override // com.bytedance.android.livesdk.floatview.IFloatViewListener
        public void a() {
            IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener = VideoInnerFloatManager.this.c;
            if (videoFloatManagerListener != null) {
                videoFloatManagerListener.onShow();
            }
        }

        @Override // com.bytedance.android.livesdk.floatview.IFloatViewListener
        public void b() {
            InnerContextEntity i;
            IService a = com.bytedance.android.live.m.e.a(IHostApp.class);
            kotlin.jvm.internal.l.b(a, "ServiceManager.getService(IHostApp::class.java)");
            Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((IHostApp) ZeusTransformUtils.preCheckCast(a, IHostApp.class, "com.byted.broadcast.lite")).getTopActivity(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
            FrameLayout a2 = VideoInnerFloatManager.a(VideoInnerFloatManager.this, activity);
            if (!kotlin.jvm.internal.l.a(VideoInnerFloatManager.this.b != null ? r2.getParent() : null, a2)) {
                VideoFloatWindowView videoFloatWindowView = VideoInnerFloatManager.this.b;
                if (videoFloatWindowView != null && (i = videoFloatWindowView.getI()) != null) {
                    i.finish();
                }
            } else {
                activity.finish();
            }
            IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener = VideoInnerFloatManager.this.c;
            if (videoFloatManagerListener != null) {
                videoFloatManagerListener.onClick();
            }
        }

        @Override // com.bytedance.android.livesdk.floatview.IFloatViewListener
        public void c() {
            IService a = com.bytedance.android.live.m.e.a(IHostApp.class);
            kotlin.jvm.internal.l.b(a, "ServiceManager.getService(IHostApp::class.java)");
            Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((IHostApp) ZeusTransformUtils.preCheckCast(a, IHostApp.class, "com.byted.broadcast.lite")).getTopActivity(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
            FrameLayout a2 = VideoInnerFloatManager.a(VideoInnerFloatManager.this, activity);
            if (!kotlin.jvm.internal.l.a(VideoInnerFloatManager.this.b != null ? r3.getParent() : null, a2)) {
                VideoFloatWindowView videoFloatWindowView = VideoInnerFloatManager.this.b;
                if (videoFloatWindowView != null) {
                    VideoInnerFloatManager videoInnerFloatManager = VideoInnerFloatManager.this;
                    ViewParent parent = videoFloatWindowView.getParent();
                    videoInnerFloatManager.a((FrameLayout) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(parent, FrameLayout.class) ? parent : null, FrameLayout.class, "com.byted.broadcast.lite"));
                }
            } else {
                VideoInnerFloatManager.this.b(activity);
            }
            VideoInnerFloatManager.this.d.add(Integer.valueOf(activity.hashCode()));
            IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener = VideoInnerFloatManager.this.c;
            if (videoFloatManagerListener != null) {
                videoFloatManagerListener.onClose();
            }
        }

        @Override // com.bytedance.android.livesdk.floatview.IFloatViewListener
        public void d() {
            IService a = com.bytedance.android.live.m.e.a(IHostApp.class);
            kotlin.jvm.internal.l.b(a, "ServiceManager.getService(IHostApp::class.java)");
            Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((IHostApp) ZeusTransformUtils.preCheckCast(a, IHostApp.class, "com.byted.broadcast.lite")).getTopActivity(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
            FrameLayout a2 = VideoInnerFloatManager.a(VideoInnerFloatManager.this, activity);
            if (!kotlin.jvm.internal.l.a(VideoInnerFloatManager.this.b != null ? r3.getParent() : null, a2)) {
                VideoFloatWindowView videoFloatWindowView = VideoInnerFloatManager.this.b;
                if (videoFloatWindowView != null) {
                    VideoInnerFloatManager videoInnerFloatManager = VideoInnerFloatManager.this;
                    ViewParent parent = videoFloatWindowView.getParent();
                    videoInnerFloatManager.a((FrameLayout) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(parent, FrameLayout.class) ? parent : null, FrameLayout.class, "com.byted.broadcast.lite"));
                    return;
                }
                return;
            }
            VideoInnerFloatManager.this.b(activity);
        }

        @Override // com.bytedance.android.livesdk.floatview.IFloatViewListener
        public void e() {
            InnerContextEntity i;
            IService a = com.bytedance.android.live.m.e.a(IHostApp.class);
            kotlin.jvm.internal.l.b(a, "ServiceManager.getService(IHostApp::class.java)");
            Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((IHostApp) ZeusTransformUtils.preCheckCast(a, IHostApp.class, "com.byted.broadcast.lite")).getTopActivity(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
            FrameLayout a2 = VideoInnerFloatManager.a(VideoInnerFloatManager.this, activity);
            if (!kotlin.jvm.internal.l.a(VideoInnerFloatManager.this.b != null ? r2.getParent() : null, a2)) {
                VideoFloatWindowView videoFloatWindowView = VideoInnerFloatManager.this.b;
                if (videoFloatWindowView != null && (i = videoFloatWindowView.getI()) != null) {
                    i.finish();
                }
            } else {
                activity.finish();
            }
            IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener = VideoInnerFloatManager.this.c;
            if (videoFloatManagerListener != null) {
                videoFloatManagerListener.onReturnClick();
            }
        }
    }

    public void setVideoFloatManagerListener(IVideoFloatManager.VideoFloatManagerListener listener) {
        this.c = (IVideoFloatManager.VideoFloatManagerListener) ZeusTransformUtils.wrapperContextForParams(listener, IVideoFloatManager.VideoFloatManagerListener.class, "com.byted.broadcast.lite");
        VideoFloatWindowView videoFloatWindowView = this.b;
        if (videoFloatWindowView != null) {
            videoFloatWindowView.setFloatViewListener((IFloatViewListener) ZeusTransformUtils.preCheckCast(new e(), IFloatViewListener.class, "com.byted.broadcast.lite"));
        }
    }

    public void layoutParams(RelativeLayout.LayoutParams params) {
        FrameLayout videoContainer;
        kotlin.jvm.internal.l.d(params, "params");
        VideoFloatWindowView videoFloatWindowView = this.b;
        if (videoFloatWindowView == null || (videoContainer = videoFloatWindowView.getVideoContainer()) == null) {
            return;
        }
        params.width = 1;
        params.height = 1;
        videoContainer.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(params, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
    }

    private final RelativeLayout.LayoutParams e() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(1, 1);
        layoutParams.addRule(12);
        layoutParams.addRule(11);
        layoutParams.bottomMargin = (int) bs.b((Context) ZeusTransformUtils.preCheckCast((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 86.0f);
        return layoutParams;
    }

    private final FrameLayout d(Activity activity) {
        Window window;
        View decorView;
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        FrameLayout frameLayout = (activity2 == null || (window = ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite")) == null || (decorView = window.getDecorView()) == null) ? null : (FrameLayout) ZeusTransformUtils.preCheckCast(decorView.findViewById(R.id.content), FrameLayout.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(frameLayout, FrameLayout.class)) {
            return frameLayout;
        }
        return null;
    }
}

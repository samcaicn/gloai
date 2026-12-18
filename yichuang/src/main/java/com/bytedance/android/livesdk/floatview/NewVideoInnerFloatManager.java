package com.bytedance.android.livesdk.floatview;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.res.Configuration;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.utils.ba;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livehostapi.foundation.depend.IHostAppMonitorListener;
import com.bytedance.android.livesdk.chatroom.event.AudioCommentStopPlayEvent;
import com.bytedance.android.livesdk.chatroom.event.y;
import com.bytedance.android.livesdk.floatview.datasource.FloatWindowDataSourceFactory;
import com.bytedance.android.livesdk.floatview.datasource.FloatWindowEntityFactory;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.utils.bs;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.InnerContextEntity;
import com.bytedance.android.livesdkapi.view.IVideoFloatManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.s;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: NewVideoInnerFloatManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 H2\u00020\u0001:\u0001HB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J$\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eJ\u001a\u0010\u001f\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0002J \u0010!\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u001b2\b\u0010%\u001a\u0004\u0018\u00010\u0004J\b\u0010&\u001a\u00020\u0017H\u0002J\b\u0010'\u001a\u00020\u0019H\u0002J\u0010\u0010(\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bJ\u0016\u0010)\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u001bJ\u0010\u0010*\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\b\u0010+\u001a\u00020\u0019H\u0002J\u0014\u0010,\u001a\u0004\u0018\u00010\u001b2\b\u0010-\u001a\u0004\u0018\u00010.H\u0002J\u000e\u0010/\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\tJ\u0006\u00100\u001a\u00020\u0017J\u0012\u00101\u001a\u00020\u00172\b\u0010\u001c\u001a\u0004\u0018\u00010.H\u0002J\u0010\u00102\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0016\u00103\u001a\u00020\u00192\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u000205J\u000e\u00107\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\tJ\u0018\u00108\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eJ\u000e\u00109\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\tJ\u0010\u0010:\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\tH\u0002J\u0010\u0010;\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\tH\u0002J\b\u0010<\u001a\u00020\u0019H\u0002J\u0012\u0010=\u001a\u00020\u00192\b\u0010>\u001a\u0004\u0018\u00010\u000eH\u0016J\u0010\u0010?\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\tH\u0002J\u0016\u0010@\u001a\u00020\u00192\u0006\u0010-\u001a\u00020.2\u0006\u0010%\u001a\u00020\u0004J\u001e\u0010@\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020A2\u0006\u0010$\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u0004J\u0016\u0010B\u001a\u00020\u00192\u0006\u0010-\u001a\u00020.2\u0006\u0010%\u001a\u00020\u0004J\u0016\u0010B\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020#2\u0006\u0010%\u001a\u00020\u0004J\u0006\u0010C\u001a\u00020\u0019J\u0006\u0010D\u001a\u00020\u0019J\u0006\u0010E\u001a\u00020\u0019J\u000e\u0010F\u001a\u00020\u00192\u0006\u0010G\u001a\u00020\u0017R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006I"}, d2 = {"Lcom/bytedance/android/livesdk/floatview/NewVideoInnerFloatManager;", "Lcom/bytedance/android/livesdkapi/view/IVideoFloatManager;", "()V", "enterExtra", "Lcom/bytedance/android/livesdkapi/model/InnerContextEntity$InnerFloatExtra;", "entityHashCodeStack", "", "", "entityStack", "Lcom/bytedance/android/livesdkapi/model/InnerContextEntity;", "floatWindowCurrentState", "mCloseActivitySet", "Ljava/util/HashSet;", "mVideoFloatManager", "Lcom/bytedance/android/livesdkapi/view/IVideoFloatManager$VideoFloatManagerListener;", "mVideoFloatView", "Lcom/bytedance/android/livesdk/floatview/VideoFloatWindowView;", "params", "Landroid/widget/RelativeLayout$LayoutParams;", "getParams", "()Landroid/widget/RelativeLayout$LayoutParams;", "startContextHashCode", "videoFloatWindowPlay", "", "attach", "", "container", "Landroid/widget/FrameLayout;", "context", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "attachEntity", "entity", "attachFragment", "fragment", "Landroidx/fragment/app/Fragment;", "rootView", "extra", "canShowFloat", "clear", "detach", "detachFragment", "ensureFloatingView", "finishAllEntity", "getActivityRoot", "activity", "Landroid/app/Activity;", "isClosed", "isInnerFloatPlay", "isLiveActivity", "layoutParams", "log", "tag", "", "text", "onContextDestroy", "onContextStart", "onContextStop", "removeWhenEnterEntityResume", "removeWhenFirstEnterLive", "resumeNormal", "setVideoFloatManagerListener", "listener", "shouldIgnoreStart", "startShowFloat", "Landroidx/fragment/app/DialogFragment;", "startShowFloatInNextLifecycle", "stopFloatNow", "stopShowFloat", "stopShowFloatInNextLifecycle", "toggleLiveAudio", "mute", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.floatview.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class NewVideoInnerFloatManager implements IVideoFloatManager {
    public static final a a = new a(null);
    private static final VideoFloatWindowLifecycle k;
    private static final kotlin.g l;
    private static final kotlin.g m;
    private VideoFloatWindowView b;
    private IVideoFloatManager.VideoFloatManagerListener c;
    private HashSet<Integer> d;
    private boolean e;
    private int f;
    private final List<InnerContextEntity> g;
    private int h;
    private final List<Integer> i;
    private InnerContextEntity.InnerFloatExtra j;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NewVideoInnerFloatManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.floatview.f$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e extends kotlin.jvm.internal.m implements Function1<Room, ab> {
        final /* synthetic */ FrameLayout b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(FrameLayout frameLayout) {
            super(1);
            this.b = frameLayout;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((Room) ZeusTransformUtils.preCheckCast(obj, Room.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(Room room) {
            kotlin.jvm.internal.l.d(room, "it");
            NewVideoInnerFloatManager.this.a("FloatWindow", "data ready");
            VideoFloatWindowView videoFloatWindowView = NewVideoInnerFloatManager.this.b;
            if ((videoFloatWindowView != null ? videoFloatWindowView.getParent() : null) == this.b) {
                VideoFloatWindowView videoFloatWindowView2 = NewVideoInnerFloatManager.this.b;
                if (videoFloatWindowView2 != null) {
                    videoFloatWindowView2.a(room);
                    return;
                }
                return;
            }
            VideoFloatWindowView videoFloatWindowView3 = NewVideoInnerFloatManager.this.b;
            ViewParent parent = videoFloatWindowView3 != null ? videoFloatWindowView3.getParent() : null;
            ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(parent, ViewGroup.class) ? parent : null, ViewGroup.class, "com.byted.broadcast.lite");
            if (viewGroup != null) {
                viewGroup.removeView((View) ZeusTransformUtils.preCheckCast(NewVideoInnerFloatManager.this.b, View.class, "com.byted.broadcast.lite"));
            }
            this.b.addView((View) ZeusTransformUtils.preCheckCast(NewVideoInnerFloatManager.this.b, View.class, "com.byted.broadcast.lite"));
            VideoFloatWindowView videoFloatWindowView4 = NewVideoInnerFloatManager.this.b;
            if (videoFloatWindowView4 != null) {
                videoFloatWindowView4.a(room);
            }
        }
    }

    private NewVideoInnerFloatManager() {
        IHostApp iHostApp;
        if (VideoFloatWindowHelper.a.k() && (iHostApp = (IHostApp) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostApp.class), IHostApp.class, "com.byted.broadcast.lite")) != null) {
            iHostApp.registerLiveLifeCycleListener((IHostAppMonitorListener) ZeusTransformUtils.preCheckCast(k, IHostAppMonitorListener.class, "com.byted.broadcast.lite"));
        }
        this.d = new HashSet<>();
        this.g = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        this.i = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
    }

    public /* synthetic */ NewVideoInnerFloatManager(kotlin.jvm.internal.g gVar) {
        this();
    }

    /* compiled from: NewVideoInnerFloatManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0017\u001a\u00020\u0018R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR!\u0010\u000f\u001a\u00020\u00108FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\u000e\u0012\u0004\b\u0011\u0010\u0002\u001a\u0004\b\u0012\u0010\u0013R\u0010\u0010\u0015\u001a\u00020\u00168\u0002X\u0083\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/livesdk/floatview/NewVideoInnerFloatManager$Companion;", "", "()V", "STATE_BLOCK", "", "STATE_CLOSE", "STATE_INIT", "STATE_READY_SHOW", "STATE_SHOW", "fragmentLifecycleListener", "Lcom/bytedance/android/livesdkapi/service/IDialogFragmentLifecycle;", "getFragmentLifecycleListener", "()Lcom/bytedance/android/livesdkapi/service/IDialogFragmentLifecycle;", "fragmentLifecycleListener$delegate", "Lkotlin/Lazy;", "instance", "Lcom/bytedance/android/livesdk/floatview/NewVideoInnerFloatManager;", "instance$annotations", "getInstance", "()Lcom/bytedance/android/livesdk/floatview/NewVideoInnerFloatManager;", "instance$delegate", "lifecycleListener", "Lcom/bytedance/android/livesdk/floatview/VideoFloatWindowLifecycle;", "isAppBackground", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.floatview.f$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        public final NewVideoInnerFloatManager b() {
            kotlin.g gVar = NewVideoInnerFloatManager.m;
            a aVar = NewVideoInnerFloatManager.a;
            return (NewVideoInnerFloatManager) ZeusTransformUtils.preCheckCast(gVar.a(), NewVideoInnerFloatManager.class, "com.byted.broadcast.lite");
        }

        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final boolean a() {
            return NewVideoInnerFloatManager.k.getB();
        }
    }

    /* compiled from: NewVideoInnerFloatManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\n"}, d2 = {"com/bytedance/android/livesdk/floatview/NewVideoInnerFloatManager$Companion$lifecycleListener$1", "Lcom/bytedance/android/livesdk/floatview/LiveLifecycleListenerStub;", "onDestory", "", "activity", "Landroid/app/Activity;", "onPause", "onResume", "onStart", "onStop", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.floatview.f$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d extends LiveLifecycleListenerStub {
        d() {
        }

        @Override // com.bytedance.android.livesdk.floatview.LiveLifecycleListenerStub
        public void b(Activity activity) {
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(activity2, "activity");
            NewVideoInnerFloatManager.a.b().b(new InnerContextEntity(activity2));
        }

        @Override // com.bytedance.android.livesdk.floatview.LiveLifecycleListenerStub
        public void c(Activity activity) {
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(activity2, "activity");
            NewVideoInnerFloatManager b = NewVideoInnerFloatManager.a.b();
            InnerContextEntity a = FloatWindowEntityFactory.a(activity2, NewVideoInnerFloatManager.a.b().j);
            if (!ZeusTransformUtils.instanceOf(activity2, LifecycleOwner.class)) {
                activity2 = null;
            }
            b.a(a, (LifecycleOwner) ZeusTransformUtils.preCheckCast(activity2, LifecycleOwner.class, "com.byted.broadcast.lite"));
        }

        @Override // com.bytedance.android.livesdk.floatview.LiveLifecycleListenerStub
        public void d(Activity activity) {
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(activity2, "activity");
            NewVideoInnerFloatManager.a.b().a(new InnerContextEntity(activity2));
        }

        @Override // com.bytedance.android.livesdk.floatview.LiveLifecycleListenerStub
        public void e(Activity activity) {
            VideoFloatWindowView videoFloatWindowView;
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(activity2, "activity");
            NewVideoInnerFloatManager.a.b().a("FloatWindow", "onContextPause = " + activity2);
            VideoFloatWindowView videoFloatWindowView2 = NewVideoInnerFloatManager.a.b().b;
            ViewParent parent = videoFloatWindowView2 != null ? videoFloatWindowView2.getParent() : null;
            if (!ZeusTransformUtils.instanceOf(parent, View.class)) {
                parent = null;
            }
            View view = (View) ZeusTransformUtils.preCheckCast(parent, View.class, "com.byted.broadcast.lite");
            if (!kotlin.jvm.internal.l.a((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(ba.a(view != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite") : null), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), activity2) || (videoFloatWindowView = NewVideoInnerFloatManager.a.b().b) == null) {
                return;
            }
            videoFloatWindowView.e();
        }

        @Override // com.bytedance.android.livesdk.floatview.LiveLifecycleListenerStub
        public void f(Activity activity) {
            VideoFloatWindowView videoFloatWindowView;
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(activity2, "activity");
            NewVideoInnerFloatManager.a.b().a("FloatWindow", "onContextResume = " + activity2);
            VideoFloatWindowView videoFloatWindowView2 = NewVideoInnerFloatManager.a.b().b;
            ViewParent parent = videoFloatWindowView2 != null ? videoFloatWindowView2.getParent() : null;
            if (!ZeusTransformUtils.instanceOf(parent, View.class)) {
                parent = null;
            }
            View view = (View) ZeusTransformUtils.preCheckCast(parent, View.class, "com.byted.broadcast.lite");
            if (!kotlin.jvm.internal.l.a((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(ba.a(view != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite") : null), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), activity2) || (videoFloatWindowView = NewVideoInnerFloatManager.a.b().b) == null) {
                return;
            }
            videoFloatWindowView.f();
        }
    }

    static {
        Application application = (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(application, "GlobalContext.getApplication()");
        k = new VideoFloatWindowLifecycle((Context) ZeusTransformUtils.preCheckCast(application, Context.class, "com.byted.broadcast.lite"), (com.bytedance.android.live.broadcast.api.c) ZeusTransformUtils.preCheckCast(new d(), com.bytedance.android.live.broadcast.api.c.class, "com.byted.broadcast.lite"));
        l = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(b.a, Function0.class, "com.byted.broadcast.lite"));
        m = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(c.a, Function0.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: NewVideoInnerFloatManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\t\n\u0000\n\u0002\b\u0003*\u0001\u0001\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "com/bytedance/android/livesdk/floatview/NewVideoInnerFloatManager$Companion$fragmentLifecycleListener$2$1", "invoke", "()Lcom/bytedance/android/livesdk/floatview/NewVideoInnerFloatManager$Companion$fragmentLifecycleListener$2$1;"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.floatview.f$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b extends kotlin.jvm.internal.m implements Function0<AnonymousClass1> {
        public static final b a = new b();

        b() {
            super(0);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.android.livesdk.floatview.f$b$1] */
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AnonymousClass1 invoke() {
            return new DialogFragmentListenerStub() { // from class: com.bytedance.android.livesdk.floatview.f.b_.1
                @Override // com.bytedance.android.livesdk.floatview.DialogFragmentListenerStub
                public void onStart(DialogFragment fragment, FrameLayout rootView) {
                    kotlin.jvm.internal.l.d(fragment, "fragment");
                    kotlin.jvm.internal.l.d(rootView, "rootView");
                    NewVideoInnerFloatManager.a.b().a(FloatWindowEntityFactory.a(fragment, rootView, NewVideoInnerFloatManager.a.b().j), (LifecycleOwner) ZeusTransformUtils.preCheckCast(fragment, LifecycleOwner.class, "com.byted.broadcast.lite"));
                }

                @Override // com.bytedance.android.livesdk.floatview.DialogFragmentListenerStub
                public void onStop(DialogFragment fragment, FrameLayout rootView) {
                    kotlin.jvm.internal.l.d(fragment, "fragment");
                    kotlin.jvm.internal.l.d(rootView, "rootView");
                    NewVideoInnerFloatManager.a.b().a(new InnerContextEntity(fragment, rootView));
                }

                @Override // com.bytedance.android.livesdk.floatview.DialogFragmentListenerStub
                public void onPause(DialogFragment fragment, FrameLayout rootView) {
                    kotlin.jvm.internal.l.d(fragment, "fragment");
                    kotlin.jvm.internal.l.d(rootView, "rootView");
                    VideoFloatWindowView videoFloatWindowView = NewVideoInnerFloatManager.a.b().b;
                    if (videoFloatWindowView != null) {
                        videoFloatWindowView.e();
                    }
                }

                @Override // com.bytedance.android.livesdk.floatview.DialogFragmentListenerStub
                public void onResume(DialogFragment fragment, FrameLayout rootView) {
                    kotlin.jvm.internal.l.d(fragment, "fragment");
                    kotlin.jvm.internal.l.d(rootView, "rootView");
                    VideoFloatWindowView videoFloatWindowView = NewVideoInnerFloatManager.a.b().b;
                    if (videoFloatWindowView != null) {
                        videoFloatWindowView.f();
                    }
                }

                @Override // com.bytedance.android.livesdk.floatview.DialogFragmentListenerStub
                public void onDestroy(DialogFragment fragment) {
                    kotlin.jvm.internal.l.d(fragment, "fragment");
                    NewVideoInnerFloatManager.a.b().b(new InnerContextEntity(fragment, (FrameLayout) null));
                }
            };
        }
    }

    /* compiled from: NewVideoInnerFloatManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/floatview/NewVideoInnerFloatManager;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.floatview.f$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c extends kotlin.jvm.internal.m implements Function0<NewVideoInnerFloatManager> {
        public static final c a = new c();

        c() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final NewVideoInnerFloatManager invoke() {
            return new NewVideoInnerFloatManager(null);
        }
    }

    public final void a(Fragment fragment, FrameLayout frameLayout, InnerContextEntity.InnerFloatExtra innerFloatExtra) {
        kotlin.jvm.internal.l.d(fragment, "fragment");
        kotlin.jvm.internal.l.d(frameLayout, "rootView");
        if (ZeusTransformUtils.instanceOf(fragment, IVideoFloatManager.AutoFloatEnable.class) && ((IVideoFloatManager.AutoFloatEnable) ZeusTransformUtils.preCheckCast(fragment, IVideoFloatManager.AutoFloatEnable.class, "com.byted.broadcast.lite")).isAutoFloatEnable()) {
            g();
            InnerContextEntity.InnerFloatExtra innerFloatExtra2 = new InnerContextEntity.InnerFloatExtra();
            innerFloatExtra2.setRequestPage(((IVideoFloatManager.AutoFloatEnable) ZeusTransformUtils.preCheckCast(fragment, IVideoFloatManager.AutoFloatEnable.class, "com.byted.broadcast.lite")).getRequestPage());
            this.j = innerFloatExtra2;
            InnerContextEntity innerContextEntity = new InnerContextEntity((IVideoFloatManager.AutoFloatEnable) ZeusTransformUtils.preCheckCast(fragment, IVideoFloatManager.AutoFloatEnable.class, "com.byted.broadcast.lite"), frameLayout, true);
            innerContextEntity.setRequestPage(((IVideoFloatManager.AutoFloatEnable) ZeusTransformUtils.preCheckCast(fragment, IVideoFloatManager.AutoFloatEnable.class, "com.byted.broadcast.lite")).getRequestPage());
            innerContextEntity.setDataSource(FloatWindowDataSourceFactory.a(innerFloatExtra));
            innerContextEntity.setMobParams(innerFloatExtra != null ? innerFloatExtra.getMobParams() : null);
            this.g.add(innerContextEntity);
            this.f = 3;
            b(innerContextEntity, (LifecycleOwner) ZeusTransformUtils.preCheckCast(fragment, LifecycleOwner.class, "com.byted.broadcast.lite"));
            this.h = fragment.hashCode();
        }
    }

    public final void a(Fragment fragment, FrameLayout frameLayout) {
        kotlin.jvm.internal.l.d(fragment, "fragment");
        kotlin.jvm.internal.l.d(frameLayout, "rootView");
        if (ZeusTransformUtils.instanceOf(fragment, IVideoFloatManager.AutoFloatEnable.class) && ((IVideoFloatManager.AutoFloatEnable) ZeusTransformUtils.preCheckCast(fragment, IVideoFloatManager.AutoFloatEnable.class, "com.byted.broadcast.lite")).isAutoFloatEnable()) {
            a();
        }
    }

    public final void a(Activity activity, InnerContextEntity.InnerFloatExtra innerFloatExtra) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(activity2, "activity");
        kotlin.jvm.internal.l.d(innerFloatExtra, "extra");
        a("", "startShowFloatInNextLifecycle");
        g();
        this.f = 1;
        this.h = activity2.hashCode();
        this.j = innerFloatExtra;
    }

    public final void a(Fragment fragment, InnerContextEntity.InnerFloatExtra innerFloatExtra) {
        kotlin.jvm.internal.l.d(fragment, "fragment");
        kotlin.jvm.internal.l.d(innerFloatExtra, "extra");
        a("", "startShowFloatInNextLifecycle");
        g();
        this.f = 1;
        this.h = fragment.hashCode();
        this.j = innerFloatExtra;
    }

    public final void a(DialogFragment dialogFragment, FrameLayout frameLayout, InnerContextEntity.InnerFloatExtra innerFloatExtra) {
        kotlin.jvm.internal.l.d(dialogFragment, "fragment");
        kotlin.jvm.internal.l.d(frameLayout, "rootView");
        kotlin.jvm.internal.l.d(innerFloatExtra, "extra");
        g();
        this.j = innerFloatExtra;
        InnerContextEntity a2 = FloatWindowEntityFactory.a(dialogFragment, frameLayout, innerFloatExtra);
        a2.setRequestPage(innerFloatExtra.getRequestPage());
        this.g.add(a2);
        this.f = 2;
        b(a2, (LifecycleOwner) ZeusTransformUtils.preCheckCast(dialogFragment, LifecycleOwner.class, "com.byted.broadcast.lite"));
        this.h = dialogFragment.hashCode();
    }

    public final void b(Activity activity, InnerContextEntity.InnerFloatExtra innerFloatExtra) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(activity2, "activity");
        kotlin.jvm.internal.l.d(innerFloatExtra, "extra");
        g();
        this.j = innerFloatExtra;
        InnerContextEntity a2 = FloatWindowEntityFactory.a(activity2, innerFloatExtra);
        a2.setRequestPage(innerFloatExtra.getRequestPage());
        this.g.add(a2);
        this.f = 2;
        b(a2, (LifecycleOwner) ZeusTransformUtils.preCheckCast(activity2, LifecycleOwner.class, "com.byted.broadcast.lite"));
        this.h = activity2.hashCode();
    }

    public final void a() {
        h();
        VideoFloatWindowView videoFloatWindowView = this.b;
        if (videoFloatWindowView != null) {
            InnerContextEntity i = videoFloatWindowView.getI();
            a(i != null ? i.getRootView() : null);
        }
        g();
        this.f = 0;
        IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener = this.c;
        if (videoFloatManagerListener != null) {
            videoFloatManagerListener.onClose();
        }
    }

    public final void b() {
        h();
        VideoFloatWindowView videoFloatWindowView = this.b;
        if (videoFloatWindowView != null) {
            InnerContextEntity i = videoFloatWindowView.getI();
            a(i != null ? i.getRootView() : null);
            InnerContextEntity i2 = videoFloatWindowView.getI();
            if (i2 != null) {
                this.i.remove(Integer.valueOf(i2.hashCode()));
                this.g.remove(i2);
            }
        }
        if (this.f == 2) {
            this.f = 3;
        }
    }

    public final void c() {
        if (this.f == 2) {
            this.f = 3;
        }
    }

    private final void b(InnerContextEntity innerContextEntity, LifecycleOwner lifecycleOwner) {
        String str;
        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
        a aVar = a;
        aVar.b().e = true;
        InnerContextEntity.InnerFloatExtra innerFloatExtra = this.j;
        if (innerFloatExtra == null || (str = innerFloatExtra.getRequestPage()) == null) {
            str = "";
        }
        innerContextEntity.setRequestPage(str);
        aVar.b().a(innerContextEntity.getRootView(), innerContextEntity, lifecycleOwner2);
        this.f = 2;
    }

    private final boolean c(InnerContextEntity innerContextEntity) {
        int i;
        WeakReference activityRef = innerContextEntity.getActivityRef();
        if (a(activityRef != null ? (Activity) ZeusTransformUtils.preCheckCast(activityRef.get(), Activity.class, "com.byted.broadcast.lite") : null) || (i = this.h) == 0) {
            return true;
        }
        int indexOf = this.i.indexOf(Integer.valueOf(i));
        int indexOf2 = this.i.indexOf(Integer.valueOf(innerContextEntity.hashCode()));
        return indexOf2 > 0 && indexOf > indexOf2;
    }

    public final void a(InnerContextEntity innerContextEntity, LifecycleOwner lifecycleOwner) {
        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(innerContextEntity, "entity");
        a("FloatWindow", "onContextStart = " + innerContextEntity);
        if (!this.i.contains(Integer.valueOf(innerContextEntity.hashCode()))) {
            this.i.add(Integer.valueOf(innerContextEntity.hashCode()));
        }
        d(innerContextEntity);
        e(innerContextEntity);
        if (c(innerContextEntity)) {
            return;
        }
        int i = this.f;
        if (i != 1 && i != 2) {
            if (i == 3 && (!((Collection) ZeusTransformUtils.preCheckCast(this.g, Collection.class, "com.byted.broadcast.lite")).isEmpty())) {
                List<InnerContextEntity> list = this.g;
                if (kotlin.jvm.internal.l.a(innerContextEntity, (InnerContextEntity) ZeusTransformUtils.preCheckCast(list.get(list.size() - 1), InnerContextEntity.class, "com.byted.broadcast.lite"))) {
                    List<InnerContextEntity> list2 = this.g;
                    b((InnerContextEntity) ZeusTransformUtils.preCheckCast(list2.get(list2.size() - 1), InnerContextEntity.class, "com.byted.broadcast.lite"), lifecycleOwner2);
                    return;
                }
                return;
            }
            return;
        }
        if (!this.g.contains(innerContextEntity)) {
            this.g.add(innerContextEntity);
        }
        b(innerContextEntity, lifecycleOwner2);
    }

    private final void d(InnerContextEntity innerContextEntity) {
        if (this.h != innerContextEntity.hashCode() || this.g.contains(innerContextEntity)) {
            return;
        }
        VideoFloatWindowView videoFloatWindowView = this.b;
        if (videoFloatWindowView != null) {
            h();
            InnerContextEntity i = videoFloatWindowView.getI();
            a(i != null ? i.getRootView() : null);
        }
        this.e = false;
        this.f = 0;
        a("FloatWindow", "onContextResume and resume " + innerContextEntity);
    }

    private final void e(InnerContextEntity innerContextEntity) {
        WeakReference activityRef = innerContextEntity.getActivityRef();
        if (a(activityRef != null ? (Activity) ZeusTransformUtils.preCheckCast(activityRef.get(), Activity.class, "com.byted.broadcast.lite") : null) && this.f == 2) {
            int indexOf = this.i.indexOf(Integer.valueOf(this.h));
            int indexOf2 = this.i.indexOf(Integer.valueOf(innerContextEntity.hashCode()));
            if (indexOf2 <= 0 || indexOf2 <= indexOf) {
                return;
            }
            VideoFloatWindowView videoFloatWindowView = this.b;
            if (videoFloatWindowView != null) {
                InnerContextEntity i = videoFloatWindowView.getI();
                a(i != null ? i.getRootView() : null);
            }
            this.e = false;
            this.f = 0;
            a("FloatWindow", "removeWhenFirstEnterLive " + innerContextEntity);
        }
    }

    public final void a(InnerContextEntity innerContextEntity) {
        InnerContextEntity i;
        kotlin.jvm.internal.l.d(innerContextEntity, "entity");
        a("FloatWindow", "onContextStop = " + innerContextEntity);
        int i2 = this.f;
        if (i2 == 2 || i2 == 4) {
            a aVar = a;
            if (!aVar.a() && this.f == 4 && aVar.b().g.contains(innerContextEntity) && aVar.b().g.size() <= 1) {
                h();
                this.f = 0;
                aVar.b().e = false;
            }
            VideoFloatWindowView videoFloatWindowView = aVar.b().b;
            if (videoFloatWindowView == null || (i = videoFloatWindowView.getI()) == null || !i.equals(innerContextEntity)) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("equal ");
            VideoFloatWindowView videoFloatWindowView2 = aVar.b().b;
            sb.append(videoFloatWindowView2 != null ? videoFloatWindowView2.getI() : null);
            sb.append("  ");
            sb.append(innerContextEntity);
            a("", sb.toString());
            if (aVar.a() || aVar.b().g.size() != 1) {
                return;
            }
            h();
            aVar.b().a(innerContextEntity.getRootView());
            aVar.b().e = false;
            this.f = 0;
            a("FloatWindow", "onContextDetach and resume " + innerContextEntity);
        }
    }

    public final void b(InnerContextEntity innerContextEntity) {
        kotlin.jvm.internal.l.d(innerContextEntity, "entity");
        a("FloatWindow", "onContextDestroy = " + innerContextEntity);
        if (this.g.contains(innerContextEntity)) {
            this.g.remove(innerContextEntity);
        }
        if (this.i.contains(Integer.valueOf(innerContextEntity.hashCode()))) {
            this.i.remove(Integer.valueOf(innerContextEntity.hashCode()));
        }
        if (this.h == innerContextEntity.hashCode()) {
            g();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() {
        this.g.clear();
        InnerContextEntity.InnerFloatExtra innerFloatExtra = this.j;
        if (innerFloatExtra != null) {
            innerFloatExtra.clear();
        }
        this.h = 0;
        this.f = 0;
    }

    public final boolean d() {
        return (a.b().b != null && this.e) || this.f == 4;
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
            videoContainer.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(j(), ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        }
        this.b = videoFloatWindowView;
        setVideoFloatManagerListener(this.c);
    }

    public final void a(FrameLayout frameLayout, InnerContextEntity innerContextEntity, LifecycleOwner lifecycleOwner) {
        InnerContextEntity i;
        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
        a("FloatWindow", "attach " + innerContextEntity);
        if (frameLayout == null || innerContextEntity == null) {
            return;
        }
        b(frameLayout);
        VideoFloatWindowView videoFloatWindowView = this.b;
        if (videoFloatWindowView != null) {
            videoFloatWindowView.setContainContext(innerContextEntity);
        }
        VideoFloatWindowView videoFloatWindowView2 = this.b;
        String str = null;
        if (com.bytedance.android.livesdk.floatview.datasource.e.a(innerContextEntity, videoFloatWindowView2 != null ? videoFloatWindowView2.getE() : null)) {
            a("FloatWindow", "data changed");
            VideoFloatWindowView videoFloatWindowView3 = this.b;
            if (videoFloatWindowView3 != null) {
                videoFloatWindowView3.a();
            }
        }
        VideoFloatWindowView videoFloatWindowView4 = this.b;
        if ((videoFloatWindowView4 != null ? videoFloatWindowView4.getParent() : null) != frameLayout) {
            VideoFloatWindowView videoFloatWindowView5 = this.b;
            ViewParent parent = videoFloatWindowView5 != null ? videoFloatWindowView5.getParent() : null;
            if (!ZeusTransformUtils.instanceOf(parent, ViewGroup.class)) {
                parent = null;
            }
            ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, "com.byted.broadcast.lite");
            if (viewGroup != null) {
                viewGroup.removeView((View) ZeusTransformUtils.preCheckCast(this.b, View.class, "com.byted.broadcast.lite"));
            }
            frameLayout.addView((View) ZeusTransformUtils.preCheckCast(this.b, View.class, "com.byted.broadcast.lite"));
        }
        com.bytedance.android.livesdk.floatview.datasource.e.a(innerContextEntity, lifecycleOwner2, (Function1) ZeusTransformUtils.preCheckCast(new e(frameLayout), Function1.class, "com.byted.broadcast.lite"));
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(VideoFloatWindowHelper.a.l(), Iterable.class, "com.byted.broadcast.lite");
        VideoFloatWindowView videoFloatWindowView6 = a.b().b;
        if (videoFloatWindowView6 != null && (i = videoFloatWindowView6.getI()) != null) {
            str = i.getRequestPage();
        }
        if (s.a(iterable, str)) {
            com.bytedance.android.livesdk.log.filter.i a2 = com.bytedance.android.livesdk.log.h.a().a(com.bytedance.android.livesdk.u.c.n.class);
            kotlin.jvm.internal.l.b(a2, "logFilter");
            Map a3 = a2.a();
            kotlin.jvm.internal.l.b(a3, "logFilter.map");
            a3.put("data_type", "commerce_data");
        } else {
            com.bytedance.android.livesdk.log.filter.i a4 = com.bytedance.android.livesdk.log.h.a().a(com.bytedance.android.livesdk.u.c.n.class);
            kotlin.jvm.internal.l.b(a4, "logFilter");
            a4.a().remove("data_type");
        }
        com.bytedance.android.livesdk.ak.a.a().a(new AudioCommentStopPlayEvent());
    }

    public final void a(FrameLayout frameLayout) {
        VideoFloatWindowView videoFloatWindowView = this.b;
        if (videoFloatWindowView != null) {
            a("FloatWindow", "detach " + videoFloatWindowView.getI());
            VideoFloatWindowView videoFloatWindowView2 = this.b;
            if (kotlin.jvm.internal.l.a(frameLayout, videoFloatWindowView2 != null ? videoFloatWindowView2.getParent() : null)) {
                videoFloatWindowView.a();
                if (frameLayout != null) {
                    frameLayout.removeView((View) ZeusTransformUtils.preCheckCast(this.b, View.class, "com.byted.broadcast.lite"));
                }
                this.b = (VideoFloatWindowView) ZeusTransformUtils.preCheckCast((Object) null, VideoFloatWindowView.class, "com.byted.broadcast.lite");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        VideoFloatWindowView videoFloatWindowView = this.b;
        if (videoFloatWindowView != null) {
            videoFloatWindowView.g();
        } else {
            com.bytedance.android.livesdk.ak.a.a().a(new y(33));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        Activity activity;
        for (int size = this.g.size() - 1; size >= 0; size--) {
            InnerContextEntity innerContextEntity = (InnerContextEntity) ZeusTransformUtils.preCheckCast(this.g.get(size), InnerContextEntity.class, "com.byted.broadcast.lite");
            if (innerContextEntity.getType() != 2 || (activity = ZeusTransformUtils.getActivity(innerContextEntity, "com.byted.broadcast.lite")) == null || !this.g.contains(new InnerContextEntity(activity))) {
                innerContextEntity.finish();
            }
        }
    }

    /* compiled from: NewVideoInnerFloatManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\t\u001a\u00020\u0003H\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016J\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016¨\u0006\u000f"}, d2 = {"com/bytedance/android/livesdk/floatview/NewVideoInnerFloatManager$setVideoFloatManagerListener$1", "Lcom/bytedance/android/livesdk/floatview/IFloatViewListener;", "onAutoClose", "", "onClick", "onClose", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onReturnClick", "onShow", "onVideoChange", "width", "", "height", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.floatview.f$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f implements IFloatViewListener {
        @Override // com.bytedance.android.livesdk.floatview.IFloatViewListener
        public void a(int i, int i2) {
        }

        @Override // com.bytedance.android.livesdk.floatview.IFloatViewListener
        public void a(Configuration configuration) {
        }

        f() {
        }

        @Override // com.bytedance.android.livesdk.floatview.IFloatViewListener
        public void a() {
            IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener = NewVideoInnerFloatManager.this.c;
            if (videoFloatManagerListener != null) {
                videoFloatManagerListener.onShow();
            }
        }

        @Override // com.bytedance.android.livesdk.floatview.IFloatViewListener
        public void b() {
            VideoFloatWindowView videoFloatWindowView = NewVideoInnerFloatManager.this.b;
            InnerContextEntity i = videoFloatWindowView != null ? videoFloatWindowView.getI() : null;
            VideoFloatWindowView videoFloatWindowView2 = NewVideoInnerFloatManager.this.b;
            if (videoFloatWindowView2 != null) {
                NewVideoInnerFloatManager newVideoInnerFloatManager = NewVideoInnerFloatManager.this;
                InnerContextEntity i2 = videoFloatWindowView2.getI();
                newVideoInnerFloatManager.a(i2 != null ? i2.getRootView() : null);
            }
            if (!com.bytedance.android.livesdk.floatview.datasource.e.a(i)) {
                NewVideoInnerFloatManager.this.i();
                NewVideoInnerFloatManager.this.h();
            }
            NewVideoInnerFloatManager.this.g();
            IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener = NewVideoInnerFloatManager.this.c;
            if (videoFloatManagerListener != null) {
                videoFloatManagerListener.onClick();
            }
        }

        @Override // com.bytedance.android.livesdk.floatview.IFloatViewListener
        public void c() {
            VideoFloatWindowView videoFloatWindowView = NewVideoInnerFloatManager.this.b;
            if (videoFloatWindowView != null) {
                NewVideoInnerFloatManager newVideoInnerFloatManager = NewVideoInnerFloatManager.this;
                InnerContextEntity i = videoFloatWindowView.getI();
                newVideoInnerFloatManager.a(i != null ? i.getRootView() : null);
            }
            NewVideoInnerFloatManager.this.f = 4;
            IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener = NewVideoInnerFloatManager.this.c;
            if (videoFloatManagerListener != null) {
                videoFloatManagerListener.onClose();
            }
        }

        @Override // com.bytedance.android.livesdk.floatview.IFloatViewListener
        public void d() {
            NewVideoInnerFloatManager.this.g();
            NewVideoInnerFloatManager.this.f = 0;
        }

        @Override // com.bytedance.android.livesdk.floatview.IFloatViewListener
        public void e() {
            VideoFloatWindowView videoFloatWindowView = NewVideoInnerFloatManager.this.b;
            if (videoFloatWindowView != null) {
                NewVideoInnerFloatManager newVideoInnerFloatManager = NewVideoInnerFloatManager.this;
                InnerContextEntity i = videoFloatWindowView.getI();
                newVideoInnerFloatManager.a(i != null ? i.getRootView() : null);
            }
            NewVideoInnerFloatManager.this.i();
            NewVideoInnerFloatManager.this.g();
            IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener = NewVideoInnerFloatManager.this.c;
            if (videoFloatManagerListener != null) {
                videoFloatManagerListener.onReturnClick();
            }
        }
    }

    public void setVideoFloatManagerListener(IVideoFloatManager.VideoFloatManagerListener listener) {
        this.c = (IVideoFloatManager.VideoFloatManagerListener) ZeusTransformUtils.wrapperContextForParams(listener, IVideoFloatManager.VideoFloatManagerListener.class, "com.byted.broadcast.lite");
        VideoFloatWindowView videoFloatWindowView = this.b;
        if (videoFloatWindowView != null) {
            videoFloatWindowView.setFloatViewListener((IFloatViewListener) ZeusTransformUtils.preCheckCast(new f(), IFloatViewListener.class, "com.byted.broadcast.lite"));
        }
    }

    private final boolean a(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (activity2 == null) {
            return false;
        }
        IHostApp iHostApp = (IHostApp) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostApp.class), IHostApp.class, "com.byted.broadcast.lite");
        List<Class> allLiveActivity = iHostApp != null ? iHostApp.getAllLiveActivity() : null;
        if (allLiveActivity == null) {
            return false;
        }
        Iterator<Class> it = allLiveActivity.iterator();
        while (it.hasNext()) {
            if (((Class) ZeusTransformUtils.preCheckCast(it.next(), Class.class, "com.byted.broadcast.lite")).isAssignableFrom(activity2.getClass())) {
                return true;
            }
        }
        return false;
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

    private final RelativeLayout.LayoutParams j() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(1, 1);
        layoutParams.addRule(12);
        layoutParams.addRule(11);
        layoutParams.bottomMargin = (int) bs.b((Context) ZeusTransformUtils.preCheckCast((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 86.0f);
        return layoutParams;
    }

    public final void a(boolean z) {
        VideoFloatWindowView videoFloatWindowView = this.b;
        if (videoFloatWindowView != null) {
            videoFloatWindowView.a(z);
        }
    }

    public final void a(String str, String str2) {
        kotlin.jvm.internal.l.d(str, "tag");
        kotlin.jvm.internal.l.d(str2, "text");
        Log.d("FloatWindow", "state = " + this.f + "  " + str2);
    }
}

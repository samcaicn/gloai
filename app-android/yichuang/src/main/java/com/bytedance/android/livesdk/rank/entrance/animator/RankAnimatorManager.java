package com.bytedance.android.livesdk.rank.entrance.animator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.os.Message;
import com.bytedance.android.livesdk.rank.entrance.model.HorizontalAnimData;
import com.bytedance.android.livesdk.rank.entrance.model.IAnimData;
import com.bytedance.android.livesdk.rank.entrance.model.RankEntranceData;
import com.bytedance.android.livesdk.rank.entrance.model.RankPage;
import com.bytedance.android.livesdk.rank.entrance.model.VerticalAnimData;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: RankAnimatorManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u0000 22\u00020\u0001:\u00012B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u001a\u001a\u0004\u0018\u00010\rJ\u0012\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u0018\u0010\u001f\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\r2\u0006\u0010!\u001a\u00020\u0006H\u0002J\u0006\u0010\"\u001a\u00020\u001cJ\u0006\u0010#\u001a\u00020\u001cJ\b\u0010$\u001a\u00020\u001cH\u0002J\u0016\u0010%\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020'J\u0018\u0010)\u001a\u00020\u001c2\u0006\u0010*\u001a\u00020\u00062\b\b\u0002\u0010+\u001a\u00020,J\u0006\u0010-\u001a\u00020\u001cJ\b\u0010.\u001a\u00020\u001cH\u0002J\u0010\u0010/\u001a\u00020\u001c2\u0006\u0010+\u001a\u00020,H\u0002J\u0010\u00100\u001a\u00020\u001c2\b\u00101\u001a\u0004\u0018\u00010\u0017R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/bytedance/android/livesdk/rank/entrance/animator/RankAnimatorManager;", "Lcom/bytedance/android/livesdkapi/depend/handler/WeakHandler$IHandler;", "animListener", "Lcom/bytedance/android/livesdk/rank/entrance/animator/IAnimListener;", "(Lcom/bytedance/android/livesdk/rank/entrance/animator/IAnimListener;)V", "hideAnimation", "", "getHideAnimation", "()Z", "setHideAnimation", "(Z)V", "mAnimDataList", "Ljava/util/LinkedList;", "Lcom/bytedance/android/livesdk/rank/entrance/model/IAnimData;", "mAnimListener", "mCurrentData", "mHandler", "Lcom/bytedance/android/livesdkapi/depend/handler/WeakHandler;", "mHorizontalAnimController", "Lcom/bytedance/android/livesdk/rank/entrance/animator/HorizontalRollingAnimController;", "mIsAnimLooping", "mIsPaused", "mRankEntranceData", "Lcom/bytedance/android/livesdk/rank/entrance/model/RankEntranceData;", "mVerticalAnimController", "Lcom/bytedance/android/livesdk/rank/entrance/animator/VerticalRollingAnimController;", "getCurrentAnimData", "handleMsg", "", "msg", "Landroid/os/Message;", "handleNextAnimation", "animData", "fromVertical", "onResume", "onStop", "prepareNextLoopAnimData", "setupRollingAnimView", "animationViewA", "Lcom/bytedance/android/livesdk/rank/entrance/animator/IVerticalRollingOverView;", "animationViewB", "startLoopAnimationDelay", "dropFirst", "delay", "", "stopLoopAnimation", "tryConsumeAnimData", "tryEnterLoop", "updateRollingAnimData", "rankEntranceData", "Companion", "liverank-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.rank.entrance.a.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class RankAnimatorManager implements WeakHandler.IHandler {
    public static final a a = new a(null);
    private final IAnimListener b;
    private final VerticalRollingAnimController c;
    private final HorizontalRollingAnimController d;
    private final WeakHandler e;
    private RankEntranceData f;
    private boolean g;
    private boolean h;
    private final LinkedList<IAnimData> i;
    private IAnimData j;
    private boolean k;

    public RankAnimatorManager(IAnimListener iAnimListener) {
        IAnimListener iAnimListener2 = (IAnimListener) ZeusTransformUtils.wrapperContextForParams(iAnimListener, IAnimListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iAnimListener2, "animListener");
        this.b = iAnimListener2;
        this.c = new VerticalRollingAnimController();
        this.d = new HorizontalRollingAnimController();
        this.e = new WeakHandler((WeakHandler.IHandler) ZeusTransformUtils.preCheckCast(this, WeakHandler.IHandler.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.i = new LinkedList<>();
    }

    public static final /* synthetic */ void a(RankAnimatorManager rankAnimatorManager, IAnimData iAnimData, boolean z) {
        rankAnimatorManager.a((IAnimData) ZeusTransformUtils.wrapperContextForParams(iAnimData, IAnimData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), z);
    }

    /* compiled from: RankAnimatorManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdk/rank/entrance/animator/RankAnimatorManager$Companion;", "", "()V", "MSG_WHAT_START_LOOP", "", "MSG_WHAT_STOP_LOOP", "ROLLING_ANIM_INTERVAL", "", "TAG", "", "liverank-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.rank.entrance.a.g$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public final void a(boolean z) {
        this.k = z;
    }

    public final void a(RankEntranceData rankEntranceData) {
        if (rankEntranceData == null || !rankEntranceData.d()) {
            return;
        }
        this.f = rankEntranceData;
    }

    public final void a(IVerticalRollingOverView iVerticalRollingOverView, IVerticalRollingOverView iVerticalRollingOverView2) {
        IVerticalRollingOverView iVerticalRollingOverView3 = (IVerticalRollingOverView) ZeusTransformUtils.wrapperContextForParams(iVerticalRollingOverView, IVerticalRollingOverView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        IVerticalRollingOverView iVerticalRollingOverView4 = (IVerticalRollingOverView) ZeusTransformUtils.wrapperContextForParams(iVerticalRollingOverView2, IVerticalRollingOverView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iVerticalRollingOverView3, "animationViewA");
        l.d(iVerticalRollingOverView4, "animationViewB");
        this.c.a(iVerticalRollingOverView3, iVerticalRollingOverView4);
    }

    public final void a(boolean z, long j) {
        f();
        if (z) {
            LinkedList<IAnimData> linkedList = this.i;
            if (!(!((Collection) ZeusTransformUtils.preCheckCast(linkedList, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isEmpty())) {
                linkedList = null;
            }
            this.j = linkedList != null ? (IAnimData) ZeusTransformUtils.preCheckCast(linkedList.pop(), IAnimData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null;
        }
        a(j);
    }

    public final void a() {
        this.g = false;
        this.c.b();
        this.d.a();
        this.i.clear();
        this.f = (RankEntranceData) ZeusTransformUtils.preCheckCast((Object) null, RankEntranceData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.e.removeCallbacksAndMessages(null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.handler.WeakHandler.IHandler
    public void handleMsg(Message msg) {
        if (msg == null || msg.what != 1) {
            return;
        }
        e();
    }

    private final void a(long j) {
        if (this.i.isEmpty() || this.g) {
            return;
        }
        this.g = true;
        WeakHandler weakHandler = this.e;
        weakHandler.sendMessageDelayed(weakHandler.obtainMessage(1), j);
    }

    private final void e() {
        if (this.h) {
            com.bytedance.android.live.core.b.a.c("RankAnimatorManager", "current state paused");
            return;
        }
        IAnimData iAnimData = (IAnimData) ZeusTransformUtils.preCheckCast(this.i.pop(), IAnimData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.i.isEmpty()) {
            f();
        }
        this.j = iAnimData;
        if (ZeusTransformUtils.instanceOf(iAnimData, VerticalAnimData.class)) {
            this.c.a((VerticalAnimData) ZeusTransformUtils.preCheckCast(iAnimData, VerticalAnimData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.k, (IVerticalRollingListener) ZeusTransformUtils.preCheckCast(new b(this, iAnimData), IVerticalRollingListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        } else if (ZeusTransformUtils.instanceOf(iAnimData, HorizontalAnimData.class)) {
            IVerticalRollingOverView d = this.c.getD();
            if (ZeusTransformUtils.instanceOf(d, IHorizontalRollingOverView.class)) {
                this.d.a((IHorizontalRollingOverView) ZeusTransformUtils.preCheckCast(d, IHorizontalRollingOverView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (HorizontalAnimData) ZeusTransformUtils.preCheckCast(iAnimData, HorizontalAnimData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.k, (AnimatorListenerAdapter) ZeusTransformUtils.preCheckCast(new c(this, iAnimData), AnimatorListenerAdapter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }
    }

    /* compiled from: RankAnimatorManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/rank/entrance/animator/RankAnimatorManager$tryConsumeAnimData$1", "Lcom/bytedance/android/livesdk/rank/entrance/animator/IVerticalRollingListener;", "onAnimationEnd", "", "view", "Lcom/bytedance/android/livesdk/rank/entrance/animator/IVerticalRollingOverView;", "onAnimationStart", "liverank-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.rank.entrance.a.g$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b implements IVerticalRollingListener {
        final /* synthetic */ RankAnimatorManager a;
        final /* synthetic */ IAnimData b;

        b(RankAnimatorManager rankAnimatorManager, IAnimData iAnimData) {
            IAnimData iAnimData2 = (IAnimData) ZeusTransformUtils.wrapperContextForParams(iAnimData, IAnimData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = rankAnimatorManager;
            this.b = iAnimData2;
        }

        @Override // com.bytedance.android.livesdk.rank.entrance.animator.IVerticalRollingListener
        public void a(IVerticalRollingOverView iVerticalRollingOverView) {
            IVerticalRollingOverView iVerticalRollingOverView2 = (IVerticalRollingOverView) ZeusTransformUtils.wrapperContextForParams(iVerticalRollingOverView, IVerticalRollingOverView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (ZeusTransformUtils.instanceOf(iVerticalRollingOverView2, IHorizontalRollingOverView.class)) {
                ((IHorizontalRollingOverView) ZeusTransformUtils.preCheckCast(iVerticalRollingOverView2, IHorizontalRollingOverView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
            }
            this.a.b.b(this.b);
        }

        @Override // com.bytedance.android.livesdk.rank.entrance.animator.IVerticalRollingListener
        public void b(IVerticalRollingOverView iVerticalRollingOverView) {
            RankAnimatorManager.a(this.a, this.b, true);
        }
    }

    /* compiled from: RankAnimatorManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/rank/entrance/animator/RankAnimatorManager$tryConsumeAnimData$2", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "onAnimationStart", "liverank-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.rank.entrance.a.g$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c extends AnimatorListenerAdapter {
        final /* synthetic */ RankAnimatorManager a;
        final /* synthetic */ IAnimData b;

        c(RankAnimatorManager rankAnimatorManager, IAnimData iAnimData) {
            IAnimData iAnimData2 = (IAnimData) ZeusTransformUtils.wrapperContextForParams(iAnimData, IAnimData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = rankAnimatorManager;
            this.b = iAnimData2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            this.a.b.b(this.b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            RankAnimatorManager.a(this.a, this.b, false);
        }
    }

    private final void a(IAnimData iAnimData, boolean z) {
        this.b.a((IAnimData) ZeusTransformUtils.wrapperContextForParams(iAnimData, IAnimData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        WeakHandler weakHandler = this.e;
        weakHandler.sendMessageDelayed(weakHandler.obtainMessage(1), 5000L);
    }

    private final void f() {
        List<List<RankPage>> e;
        RankEntranceData rankEntranceData = this.f;
        if (rankEntranceData == null || (e = rankEntranceData.e()) == null) {
            return;
        }
        int i = 0;
        for (Object obj : (Iterable) ZeusTransformUtils.preCheckCast(e, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) {
            int i2 = i + 1;
            if (i < 0) {
                s.b();
            }
            int i3 = 0;
            for (Object obj2 : (Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(obj, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    s.b();
                }
                RankPage rankPage = (RankPage) ZeusTransformUtils.preCheckCast(obj2, RankPage.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (i3 == 0) {
                    this.i.offer(new VerticalAnimData(i % 2 == 1, rankPage));
                } else if (i3 == 1) {
                    this.i.offer(new HorizontalAnimData(rankPage));
                }
                i3 = i4;
            }
            i = i2;
        }
    }

    public final void b() {
        com.bytedance.android.live.core.b.a.c("RankAnimatorManager", "App onStop");
        this.h = true;
    }

    public final void c() {
        com.bytedance.android.live.core.b.a.c("RankAnimatorManager", "App onResume");
        this.h = false;
        if (this.g) {
            e();
        }
    }

    /* renamed from: d, reason: from getter */
    public final IAnimData getJ() {
        return this.j;
    }
}

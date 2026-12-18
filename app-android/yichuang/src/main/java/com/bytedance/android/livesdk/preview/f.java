package com.bytedance.android.livesdk.preview;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.api.IBaseHorizontalLiveListViewWrapper;
import com.bytedance.android.live.base.api.IFeedProvider;
import com.bytedance.android.live.base.api.ILiveBorderAnimControllerWrapper;
import com.bytedance.android.live.base.api.callback_.CallbackWrapper;
import com.bytedance.android.live.base.api.callback_.EmptyCallbackWrapper;
import com.bytedance.android.live.base.api.outer.ILivePreviewLayoutWrapper;
import com.bytedance.android.live.core.setting.CoreSettingKeys;
import com.bytedance.android.live.core.utils.FeedDraw;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.uikit.refresh.b;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.preview.f;
import com.bytedance.android.livesdk.utils.ao;
import com.bytedance.android.livesdk.widget.LiveSwipeRefreshLayout;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.bytedance.android.livesdk.widget.SafeInterceptTouchLayout;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.ILiveRoomListProvider;
import com.bytedance.android.livesdkapi.feed.IPullable;
import com.bytedance.android.livesdkapi.roomplayer.ILivePreviewCoverView;
import com.bytedance.android.livesdkapi.roomplayer.LiveMetricsParams;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.geckox.Constants;
import com.ss.android.common.util.NetworkUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;

/* compiled from: LivePreviewLayout.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class f extends FrameLayout implements ILivePreviewLayoutWrapper {
    private ILiveRoomListProvider A;
    private com.bytedance.android.livesdk.aa.a B;
    private ILivePreviewCoverView C;
    private Context a;
    private View b;
    private String c;
    private LiveVerticalViewPager d;
    private SafeInterceptTouchLayout e;
    private LiveSwipeRefreshLayout f;
    private ILiveBorderAnimControllerWrapper g;
    private Bundle h;
    private boolean i;
    private boolean j;
    private boolean k;
    private LiveMetricsParams l;
    private h m;
    private a n;
    private boolean o;
    private boolean p;
    private ILivePreviewLayoutWrapper.OnRefreshListenerWrapper q;
    private final ao r;
    private final ao.a s;
    private IBaseHorizontalLiveListViewWrapper t;
    private FrameLayout u;
    private TextView v;
    private int w;
    private final int x;
    private ValueAnimator y;
    private int z;

    public View getView() {
        return this;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public f(android.content.Context r8) {
        /*
            r7 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r8, r0, r1)
            android.content.Context r8 = (android.content.Context) r8
            r7.<init>(r8)
            java.lang.String r0 = ""
            r7.c = r0
            r0 = 0
            r7.g = r0
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            r7.h = r2
            r2 = 0
            r7.i = r2
            r7.j = r2
            r3 = 1
            r7.k = r3
            com.bytedance.android.livesdkapi.roomplayer.LiveMetricsParams r4 = new com.bytedance.android.livesdkapi.roomplayer.LiveMetricsParams
            com.bytedance.android.livesdkapi.roomplayer.EnterFromMerge r5 = com.bytedance.android.livesdkapi.roomplayer.EnterFromMerge.LIVE_CHANNEL
            com.bytedance.android.livesdkapi.roomplayer.EnterMethod r6 = com.bytedance.android.livesdkapi.roomplayer.EnterMethod.LIVE_CELL
            r4.<init>(r5, r6)
            r7.l = r4
            r7.o = r3
            r7.p = r2
            r7.q = r0
            com.bytedance.android.livesdk.utils.ao r3 = new com.bytedance.android.livesdk.utils.ao
            r3.<init>()
            r7.r = r3
            com.bytedance.android.livesdk.preview.-$$Lambda$f$d46Co1K-uXdHdRTqN96tSFAD_GQ r3 = new com.bytedance.android.livesdk.preview.-$$Lambda$f$d46Co1K-uXdHdRTqN96tSFAD_GQ
            r3.<init>()
            r7.s = r3
            r7.w = r2
            r3 = 1120010240(0x42c20000, float:97.0)
            int r3 = com.bytedance.android.live.core.utils.an.a(r3)
            r7.x = r3
            r7.y = r0
            r7.z = r2
            r7.C = r0
            android.content.Context r8 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r8, r1)
            r7.a = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.preview.f.<init>(android.content.Context):void");
    }

    public f a(ILiveBorderAnimControllerWrapper iLiveBorderAnimControllerWrapper) {
        this.g = (ILiveBorderAnimControllerWrapper) ZeusTransformUtils.wrapperContextForParams(iLiveBorderAnimControllerWrapper, ILiveBorderAnimControllerWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this;
    }

    public f a(Bundle bundle) {
        if (bundle != null) {
            this.h.putAll(bundle);
        }
        return this;
    }

    public f a(boolean z) {
        this.i = z;
        return this;
    }

    public f b(boolean z) {
        this.j = z;
        return this;
    }

    public f c(boolean z) {
        this.k = z;
        return this;
    }

    public f a() {
        a(this.a);
        return this;
    }

    private void a(Context context) {
        Context wrapperContext = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = wrapperContext;
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(wrapperContext), ZeusTransformUtils.mapRes(R.layout.ttlive_preview_layout, "layout", "ttlive_preview_layout"), this, true, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = inflate;
        this.d = (LiveVerticalViewPager) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.viewpager, "id", "viewpager")), LiveVerticalViewPager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        SafeInterceptTouchLayout safeInterceptTouchLayout = (SafeInterceptTouchLayout) ZeusTransformUtils.preCheckCast(this.b.findViewById(ZeusTransformUtils.mapRes(R.id.container, "id", "container")), SafeInterceptTouchLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.e = safeInterceptTouchLayout;
        safeInterceptTouchLayout.setBackgroundColor(ZeusTransformUtils.getResources(this, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getColor(ZeusTransformUtils.mapRes(R.color.liveuikit_black, "color", "liveuikit_black")));
        LiveSwipeRefreshLayout liveSwipeRefreshLayout = (LiveSwipeRefreshLayout) ZeusTransformUtils.preCheckCast(this.b.findViewById(ZeusTransformUtils.mapRes(R.id.swipe_refresh, "id", "swipe_refresh")), LiveSwipeRefreshLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.f = liveSwipeRefreshLayout;
        liveSwipeRefreshLayout.a(this.d, this.e);
        if (this.i) {
            c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(NetworkUtils.NetworkType networkType) {
        if (networkType == NetworkUtils.NetworkType.NONE) {
            if (this.p) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_toast_network_exception, "string", "ttlive_toast_network_exception"));
                b(this.d.getCurrentItem());
            }
        } else {
            if (this.p && !getCurrentPreviewCoverView().c()) {
                a(this.d.getCurrentItem(), false);
                LivePreviewCoverView currentPreviewCoverView = getCurrentPreviewCoverView();
                if (currentPreviewCoverView != null) {
                    currentPreviewCoverView.setMute(false);
                }
            }
            j();
        }
        if (NetworkUtils.isMobile(this.a)) {
            au.c(ZeusTransformUtils.getResources(this.a, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_network_on_mobile, "string", "ttlive_live_network_on_mobile")), 1);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.r.a(this.a);
        this.r.a(this.s);
        b(this.h);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        onRelease();
        super.onDetachedFromWindow();
    }

    public void onPlay() {
        this.p = true;
        a(this.d.getCurrentItem(), true);
    }

    public void onStop() {
        b(this.d.getCurrentItem());
        this.p = false;
    }

    public void onRelease() {
        l();
        this.r.a();
        this.r.b(this.s);
    }

    public void setRefreshListener(ILivePreviewLayoutWrapper.OnRefreshListenerWrapper onRefreshListenerWrapper) {
        this.q = (ILivePreviewLayoutWrapper.OnRefreshListenerWrapper) ZeusTransformUtils.wrapperContextForParams(onRefreshListenerWrapper, ILivePreviewLayoutWrapper.OnRefreshListenerWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void onPullRefresh() {
        this.f.setRefreshing(true);
        i();
        IBaseHorizontalLiveListViewWrapper iBaseHorizontalLiveListViewWrapper = this.t;
        if (iBaseHorizontalLiveListViewWrapper != null) {
            iBaseHorizontalLiveListViewWrapper.refresh();
        }
    }

    private void b() {
        UIUtils.updateLayoutMargin(this.e, -3, 0, -3, -3);
        d(false);
        UIUtils.setViewVisibility(this.v, 8);
        UIUtils.setViewVisibility(this.u, 8);
    }

    private void c() {
        this.u = (FrameLayout) ZeusTransformUtils.preCheckCast(this.b.findViewById(ZeusTransformUtils.mapRes(R.id.follow_view_container, "id", "follow_view_container")), FrameLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(this.b.findViewById(ZeusTransformUtils.mapRes(R.id.tv_follow_user_count, "id", "tv_follow_user_count")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.v = textView;
        textView.setVisibility(8);
        IFeedProvider iFeedProvider = (IFeedProvider) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IFeedProvider.class), IFeedProvider.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (iFeedProvider != null) {
            Bundle bundle = new Bundle();
            bundle.putAll(this.h);
            this.t = iFeedProvider.getFollowListView(this.a, bundle, this.g);
        }
        if (this.t == null) {
            this.u.setVisibility(8);
            this.e.setInterceptTouchEvent(false);
            return;
        }
        this.u.removeAllViews();
        this.u.addView(this.t.self(), new FrameLayout.LayoutParams(-1, -2));
        this.t.setEmptyListener(new CallbackWrapper() { // from class: com.bytedance.android.livesdk.preview.-$$Lambda$f$QTLSjHGZlgIBrgHWRj0KUdBthAM
            public final void invoke(Object obj) {
                glide.this.b((Boolean) obj);
            }
        });
        this.t.setErrorListener(new CallbackWrapper() { // from class: com.bytedance.android.livesdk.preview.-$$Lambda$f$t3HbNfYMEW40vG_OukWWM8mzkAc
            public final void invoke(Object obj) {
                glide.this.a((Boolean) obj);
            }
        });
        this.t.setRoomCountListener(new CallbackWrapper() { // from class: com.bytedance.android.livesdk.preview.-$$Lambda$f$muvbW6GrpROYVkm8SWEqNWTs52M
            public final void invoke(Object obj) {
                glide.this.a((Integer) obj);
            }
        });
        this.e.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.android.livesdk.preview.-$$Lambda$f$Yo_tU4BiHF9u_wmkfeKy3VvdCCY
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                boolean a2;
                a2 = glide.this.a(view, motionEvent);
                return a2;
            }
        });
        this.v.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.preview.-$$Lambda$f$2gMy2gAxF4TXCRHhW2hdXp8gPXQ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                glide.this.a(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Boolean bool) {
        Log.e("LivePreviewLayout", "initFollowView: setEmptyListener:isEmpty=" + bool);
        if (bool.booleanValue()) {
            b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Boolean bool) {
        Log.e("LivePreviewLayout", "initFollowView: setErrorListener:isError=" + bool);
        if (bool.booleanValue()) {
            b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Integer num) {
        Log.e("LivePreviewLayout", "initFollowView: setRoomCountListener:roomCount=" + num);
        this.v.setText(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_feed_hot_room_count, "string", "ttlive_feed_hot_room_count"), new Object[]{num.toString()}));
        if (num.intValue() <= 0) {
            b();
            return;
        }
        UIUtils.setViewVisibility(this.v, 0);
        if (this.o && this.j) {
            this.o = false;
            e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean a(View view, MotionEvent motionEvent) {
        if (!this.i || !this.e.getA()) {
            return false;
        }
        if (motionEvent.getAction() == 1) {
            f();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        e();
    }

    private void d() {
        ValueAnimator valueAnimator = this.y;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.y.removeAllUpdateListeners();
            this.y.cancel();
            this.y = null;
        }
    }

    private void e() {
        if (this.w == 0) {
            this.w = this.u.getMeasuredHeight();
        }
        if (this.w == 0) {
            this.w = (int) UIUtils.dip2Px(this.a, 100.0f);
        }
        if (this.w == 0) {
            return;
        }
        d();
        ValueAnimator duration = ValueAnimator.ofInt(0, this.x).setDuration(300L);
        this.y = duration;
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.livesdk.preview.-$$Lambda$f$ZR3fWzU-SZwTI42c6dZKJ5hX9cA
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                glide.this.b(valueAnimator);
            }
        });
        this.u.setVisibility(0);
        this.y.start();
        this.v.animate().alpha(0.0f).scaleY(0.01f).scaleX(0.01f).setDuration(300L).setListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.preview.f.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                glide.this.v.setVisibility(8);
                glide.this.d(true);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(ValueAnimator valueAnimator) {
        UIUtils.updateLayoutMargin(this.e, -3, ((Integer) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue(), -3, -3);
        this.e.requestLayout();
    }

    private void f() {
        if (this.w == 0) {
            this.w = this.u.getMeasuredHeight();
        }
        d();
        ValueAnimator duration = ValueAnimator.ofInt(this.w, 0).setDuration(300L);
        this.y = duration;
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.livesdk.preview.-$$Lambda$f$S4ju8ATb1EO9WYGZBi0hKYGPaLg
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                glide.this.a(valueAnimator);
            }
        });
        this.y.start();
        this.v.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(300L).setListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.preview.f.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                glide.this.v.setVisibility(0);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                glide.this.e.setInterceptTouchEvent(false);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(ValueAnimator valueAnimator) {
        UIUtils.updateLayoutMargin(this.e, -3, ((Integer) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue(), -3, -3);
        this.e.requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(boolean z) {
        SafeInterceptTouchLayout safeInterceptTouchLayout = this.e;
        if (safeInterceptTouchLayout != null) {
            safeInterceptTouchLayout.setInterceptTouchEvent(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, boolean z) {
        Room c;
        ILivePreviewCoverView a2;
        if (!this.p || (c = c(i)) == null || (a2 = a(i)) == null) {
            return;
        }
        a2.stream(c);
        if (z) {
            a2.onShow();
        }
    }

    private void b(int i) {
        ILivePreviewCoverView a2 = a(i);
        if (a2 == null) {
            return;
        }
        a2.release();
    }

    private Room c(int i) {
        ILiveRoomListProvider iLiveRoomListProvider;
        Room room;
        if (i < 0 || (iLiveRoomListProvider = this.A) == null || i >= iLiveRoomListProvider.size() || (room = (Room) ZeusTransformUtils.preCheckCast(this.A.getRoomList().get(i), Room.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null || room.getRoomId() <= 0 || room.getOwner() == null) {
            return null;
        }
        return room;
    }

    private void b(Bundle bundle) {
        l();
        if (bundle == null) {
            bundle = new Bundle();
        }
        String lowerName = this.l.getEnterFromMerge().lowerName();
        String lowerName2 = this.l.getEnterMethod().lowerName();
        String string = this.h.getString("enter_from_merge", lowerName);
        String string2 = this.h.getString("enter_method", lowerName2);
        String conventRequestFrom = FeedDraw.conventRequestFrom(string, string2, new Bundle());
        String a2 = com.bytedance.android.live.core.feed.LiveFeedOutFlowHelper.a(string, string2);
        this.c = a2;
        com.bytedance.android.livesdk.live.c.b bVar = new com.bytedance.android.livesdk.live.c.b(bundle, a2, conventRequestFrom, string + Constants.KEY_SEPARATOR + string2);
        bVar.a();
        this.A = bVar;
        b(this.z, true);
        IBaseHorizontalLiveListViewWrapper iBaseHorizontalLiveListViewWrapper = this.t;
        if (iBaseHorizontalLiveListViewWrapper == null || !this.i) {
            return;
        }
        iBaseHorizontalLiveListViewWrapper.refresh();
    }

    public LivePreviewCoverView getCurrentPreviewCoverView() {
        LiveVerticalViewPager liveVerticalViewPager;
        h hVar = this.m;
        if (hVar == null || hVar.getCount() == 0 || (liveVerticalViewPager = this.d) == null) {
            return null;
        }
        return this.m.c(liveVerticalViewPager.getCurrentItem());
    }

    public ILivePreviewCoverView a(int i) {
        h hVar = this.m;
        if (hVar == null || hVar.getCount() == 0 || this.d == null || this.m.getCount() <= i || i < 0) {
            return null;
        }
        return this.m.c(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        int currentItem;
        Room c;
        LiveVerticalViewPager liveVerticalViewPager = this.d;
        if (liveVerticalViewPager == null || this.m == null || (c = c((currentItem = liveVerticalViewPager.getCurrentItem()))) == null) {
            return;
        }
        int i = currentItem + 1;
        if (i < this.m.getCount()) {
            this.n.onPageSelected(i);
        }
        this.A.removeRoom(c.getRoomId());
    }

    private void b(int i, boolean z) {
        ILiveRoomListProvider iLiveRoomListProvider;
        ILiveRoomListProvider iLiveRoomListProvider2 = this.A;
        if (iLiveRoomListProvider2 == null) {
            return;
        }
        this.m = new AnonymousClass3(this, this.a, iLiveRoomListProvider2, this.l);
        this.d.setOffscreenPageLimit(1);
        try {
            this.d.setAdapter(this.m);
        } catch (Exception unused) {
        }
        this.z = i;
        this.d.a(i, false);
        a aVar = new a();
        this.n = aVar;
        this.d.setOnPageChangeListener(aVar);
        if (z || ((iLiveRoomListProvider = this.A) != null && iLiveRoomListProvider.size() > 1)) {
            com.bytedance.android.livesdk.aa.g a2 = com.bytedance.android.livesdk.aa.f.a(this.e, this.d);
            this.B = a2;
            if (a2 != null) {
                a2.a(new com.bytedance.android.livesdk.aa.c() { // from class: com.bytedance.android.livesdk.preview.f.4
                    public void a(com.bytedance.android.livesdk.aa.a aVar2, int i2, float f) {
                    }

                    public void a() {
                        glide.this.j();
                        com.bytedance.android.livesdk.log.h.a().a("end", new s(), Room.class);
                    }
                });
                this.B.a(true);
            }
            this.d.bringToFront();
        }
        a.a(this.n, getCurrentPreviewCoverView());
        j();
        h();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePreviewLayout.java */
    /* renamed from: com.bytedance.android.livesdk.preview.f$3, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class AnonymousClass3 extends h {
        final /* synthetic */ f a;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        AnonymousClass3(com.bytedance.android.livesdk.preview.f r3, android.content.Context r4, com.bytedance.android.livesdkapi.feed.ILiveRoomListProvider r5, com.bytedance.android.livesdkapi.roomplayer.LiveMetricsParams r6) {
            /*
                r2 = this;
                java.lang.Class<android.content.Context> r0 = android.content.Context.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                android.content.Context r4 = (android.content.Context) r4
                r2.a = r3
                r2.<init>(r4, r5, r6)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.preview.f.AnonymousClass3.<init>(com.bytedance.android.livesdk.preview.f, android.content.Context, com.bytedance.android.livesdkapi.feed.ILiveRoomListProvider, com.bytedance.android.livesdkapi.roomplayer.LiveMetricsParams):void");
        }

        @Override // com.bytedance.android.livesdk.preview.h, com.bytedance.android.livesdk.preview.b
        public View a(int i) {
            LivePreviewCoverView livePreviewCoverView = new LivePreviewCoverView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.a, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.a.l, this.a.h);
            livePreviewCoverView.setPositionInLayout(i);
            livePreviewCoverView.setExtra(this.a.A.getRoomArgs(i));
            livePreviewCoverView.setOnDislikeCallback(new EmptyCallbackWrapper() { // from class: com.bytedance.android.livesdk.preview.-$$Lambda$f$3$pKleIR3jqV2ZdxlmPaqOVOIbGsQ
                public final void invoke() {
                    glide.AnonymousClass3.this.b();
                }
            });
            livePreviewCoverView.setInPreviewLayout(true);
            return livePreviewCoverView;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b() {
            this.a.g();
        }

        public void notifyDataSetChanged() {
            super.notifyDataSetChanged();
            this.a.d.post(new Runnable() { // from class: com.bytedance.android.livesdk.preview.f.3.1
                @Override // java.lang.Runnable
                public void run() {
                    if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(AnonymousClass3.this.a.a, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
                        if (ZeusTransformUtils.instanceOf((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(AnonymousClass3.this.a.a, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Activity.class) && ((Activity) ZeusTransformUtils.preCheckCast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(AnonymousClass3.this.a.a, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isFinishing()) {
                            return;
                        }
                        LivePreviewCoverView currentPreviewCoverView = AnonymousClass3.this.a.getCurrentPreviewCoverView();
                        if (currentPreviewCoverView != null && AnonymousClass3.this.a.n != null && currentPreviewCoverView != AnonymousClass3.this.a.C) {
                            AnonymousClass3.this.a.n.onPageSelected(AnonymousClass3.this.a.d.getCurrentItem());
                        }
                        AnonymousClass3.this.a.j();
                    }
                }
            });
        }
    }

    private void h() {
        this.f.setEnabled(false);
        this.f.setOnRefreshListener(new b.b() { // from class: com.bytedance.android.livesdk.preview.-$$Lambda$f$O4-5NQNJhKmfPEDCQqazm8EQTSo
            public final void onRefresh() {
                glide.this.m();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m() {
        i();
        IBaseHorizontalLiveListViewWrapper iBaseHorizontalLiveListViewWrapper = this.t;
        if (iBaseHorizontalLiveListViewWrapper != null) {
            iBaseHorizontalLiveListViewWrapper.refresh();
        }
    }

    private void i() {
        ILiveRoomListProvider iLiveRoomListProvider = this.A;
        if (iLiveRoomListProvider == null || this.f == null) {
            StringBuilder sb = new StringBuilder();
            sb.append("tryPullToRefresh: ");
            String str = "call create() first!!";
            sb.append(this.A == null ? "refresh before attach to window" : this.f == null ? "call create() first!!" : "");
            Log.d("LivePreviewLayout", sb.toString());
            ILivePreviewLayoutWrapper.OnRefreshListenerWrapper onRefreshListenerWrapper = this.q;
            if (onRefreshListenerWrapper != null) {
                if (this.A == null) {
                    str = "refresh before attach to window";
                } else if (this.f != null) {
                    str = "";
                }
                onRefreshListenerWrapper.onError(str);
                return;
            }
            return;
        }
        if (ZeusTransformUtils.instanceOf(iLiveRoomListProvider, IPullable.class)) {
            ((IPullable) ZeusTransformUtils.preCheckCast(this.A, IPullable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).pullToRefresh(new IPullable.IPullCallback<Integer>() { // from class: com.bytedance.android.livesdk.preview.f.5
                @Override // com.bytedance.android.livesdkapi.feed.IPullable.IPullCallback
                public /* synthetic */ void onSuccess(Integer num) {
                    a((Integer) ZeusTransformUtils.preCheckCast(num, Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }

                public void a(Integer num) {
                    glide.this.f.setRefreshing(false);
                    if (num.intValue() == 0) {
                        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_no_more_live, "string", "ttlive_no_more_live"));
                    }
                    if (glide.this.d != null && glide.this.A != null && glide.this.A.size() > 0) {
                        glide.this.d.a(0, false);
                    }
                    if (glide.this.q != null) {
                        Log.d("LivePreviewLayout", "tryPullToRefresh: mOnRefreshListener call onSuccess");
                        glide.this.q.onSuccess();
                    }
                }

                @Override // com.bytedance.android.livesdkapi.feed.IPullable.IPullCallback
                public void onError(Throwable th) {
                    glide.this.f.setRefreshing(false);
                    if (ZeusTransformUtils.instanceOf(th, IOException.class)) {
                        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_pull_failed_by_network, "string", "ttlive_pull_failed_by_network"));
                    } else {
                        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_pull_failed_by_server, "string", "ttlive_pull_failed_by_server"));
                    }
                    if (glide.this.q != null) {
                        Log.d("LivePreviewLayout", "tryPullToRefresh: mOnRefreshListener: onError:" + th.getMessage());
                        glide.this.q.onError(th.getMessage());
                    }
                }
            });
            return;
        }
        this.f.setRefreshing(false);
        if (this.q != null) {
            Log.d("LivePreviewLayout", "tryPullToRefresh: mOnRefreshListener: data provider is not pullable");
            this.q.onError("data provider is not pullable");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        h hVar;
        int currentItem = this.d.getCurrentItem();
        if (currentItem >= 0 && (hVar = this.m) != null && hVar.getCount() - currentItem <= k()) {
            this.A.loadMore(currentItem);
        }
    }

    private int k() {
        com.bytedance.android.live.base.model.feed.b bVar = (com.bytedance.android.live.base.model.feed.b) ZeusTransformUtils.preCheckCast(CoreSettingKeys.LIVE_FEED_PRELOAD.getValue(), com.bytedance.android.live.base.model.feed.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int c = bVar != null ? bVar.c() : 0;
        if (c <= 0) {
            return 2;
        }
        return c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LivePreviewLayout.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class a implements ViewPager.OnPageChangeListener {
        private int e;
        private int b = 0;
        private int c = -1;
        private ILivePreviewCoverView d = null;
        private boolean f = false;
        private final SparseBooleanArray g = new SparseBooleanArray();

        static /* synthetic */ void a(a aVar, ILivePreviewCoverView iLivePreviewCoverView) {
            aVar.a((ILivePreviewCoverView) ZeusTransformUtils.wrapperContextForParams(iLivePreviewCoverView, ILivePreviewCoverView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public a() {
            this.e = glide.this.z;
        }

        private void a(ILivePreviewCoverView iLivePreviewCoverView) {
            this.d = (ILivePreviewCoverView) ZeusTransformUtils.wrapperContextForParams(iLivePreviewCoverView, ILivePreviewCoverView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        private boolean a(int i, float f, boolean z) {
            if (!glide.this.p) {
                return false;
            }
            int count = glide.this.m.getCount();
            if (i < 0 || i >= count || glide.this.a(i) == null || this.g.get(i)) {
                return false;
            }
            return z ? f > 0.05f : f < 0.95f;
        }

        private void a(int i) {
            a(i, false);
        }

        private void a(int i, boolean z) {
            if (glide.this.m == null) {
                return;
            }
            int count = glide.this.m.getCount();
            if (i < 0 || i >= count || glide.this.a(i) == null || this.g.get(i)) {
                return;
            }
            this.g.put(i, true);
            glide.this.a(i, z);
        }

        public void onPageScrolled(int i, float f, int i2) {
            if (glide.this.B != null && ZeusTransformUtils.instanceOf(glide.this.B.a(), ViewPager.OnPageChangeListener.class)) {
                ((ViewPager.OnPageChangeListener) ZeusTransformUtils.preCheckCast(glide.this.B.a(), ViewPager.OnPageChangeListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onPageScrolled(i, f, i2);
            }
            ILivePreviewCoverView iLivePreviewCoverView = this.d;
            if (iLivePreviewCoverView != null && i2 > 0) {
                if (ZeusTransformUtils.instanceOf(iLivePreviewCoverView, LivePreviewCoverView.class)) {
                    ((LivePreviewCoverView) ZeusTransformUtils.preCheckCast(this.d, LivePreviewCoverView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).e();
                }
                this.d.cancelAutoEnterGuide(true);
            }
            int currentItem = glide.this.d.getCurrentItem();
            this.g.put(currentItem, true);
            if (i == currentItem) {
                int i3 = i + 1;
                if (a(i3, f, true)) {
                    a(i3);
                }
            } else if (i == currentItem - 1 && a(i, f, false)) {
                a(i);
            }
            if (i != this.c || f >= 1.0E-10f) {
                return;
            }
            a(i, glide.this.a(i));
        }

        private void a(int i, ILivePreviewCoverView iLivePreviewCoverView) {
            ILivePreviewCoverView iLivePreviewCoverView2;
            ILivePreviewCoverView iLivePreviewCoverView3 = (ILivePreviewCoverView) ZeusTransformUtils.wrapperContextForParams(iLivePreviewCoverView, ILivePreviewCoverView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (iLivePreviewCoverView3 == null || iLivePreviewCoverView3 == (iLivePreviewCoverView2 = this.d)) {
                return;
            }
            if (iLivePreviewCoverView2 != null) {
                iLivePreviewCoverView2.release();
            }
            if (!ZeusTransformUtils.instanceOf(iLivePreviewCoverView3, LivePreviewCoverView.class) || !((LivePreviewCoverView) ZeusTransformUtils.preCheckCast(iLivePreviewCoverView3, LivePreviewCoverView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c()) {
                glide.this.a(i, true);
            } else {
                iLivePreviewCoverView3.onShow();
            }
            this.d = iLivePreviewCoverView3;
            this.c = -1;
            glide.this.j();
        }

        public void onPageSelected(int i) {
            glide.this.f.setEnabled(i == 0 && glide.this.k);
            this.f = this.e < i;
            this.e = i;
            this.c = i;
            if (this.b == 0) {
                a(i, glide.this.a(i));
            }
        }

        public void onPageScrollStateChanged(int i) {
            this.b = i;
            if (i == 0) {
                a();
            }
        }

        private void a() {
            glide.this.m.a(glide.this.getCurrentPreviewCoverView());
            this.g.clear();
            this.g.put(glide.this.d.getCurrentItem(), true);
        }
    }

    private void l() {
        try {
            this.d.setAdapter(null);
        } catch (Exception unused) {
        }
        if (this.m != null) {
            b(this.d.getCurrentItem());
            this.m.a();
            this.m = null;
        }
        a aVar = this.n;
        if (aVar != null) {
            a.a(aVar, (ILivePreviewCoverView) null);
            this.n = null;
        }
        ILiveRoomListProvider iLiveRoomListProvider = this.A;
        if (iLiveRoomListProvider != null) {
            iLiveRoomListProvider.release();
            this.A = null;
        }
        if (this.q != null) {
            this.q = null;
        }
    }
}

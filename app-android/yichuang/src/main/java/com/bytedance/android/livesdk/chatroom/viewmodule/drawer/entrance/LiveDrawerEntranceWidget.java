package com.bytedance.android.livesdk.chatroom.viewmodule.drawer.entrance;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.Observer;
import com.airbnb.lottie.LottieAnimationView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.core.setting.c;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.i;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.e;
import com.bytedance.android.livesdk.chatroom.ui.am;
import com.bytedance.android.livesdk.chatroom.utils.l;
import com.bytedance.android.livesdk.chatroom.utils.r;
import com.bytedance.android.livesdk.chatroom.viewmodule.drawer.entrance.LiveDrawerEntranceWidget;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.u.h;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdk.user.g;
import com.bytedance.android.livesdk.utils.bs;
import com.bytedance.android.livesdkapi.ILiveParentLoadingView;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.eventbus.LogEvent;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.bytedance.ies.sdk.widgets.d;
import com.facebook.drawee.view.SimpleDraweeView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveDrawerEntranceWidget extends LiveRecyclableWidget implements Observer<d> {
    private static boolean f = true;
    private static int g = 30;
    private View a;
    private ObjectAnimator b;
    private LottieAnimationView c;
    private SimpleDraweeView d;
    private TextView e;
    private float h;
    private float i;
    private Disposable j;
    private Disposable k;
    private View l;
    private View m;
    private PopupWindow n;
    private PopupWindow o;
    private AnimatorSet p;
    private AnimatorSet q;
    private boolean r;
    private long s = 0;

    public /* synthetic */ void onChanged(Object obj) {
        a((d) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite"));
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_below_live_drawer_entrance, "layout", "ttlive_below_live_drawer_entrance");
    }

    public void a(Object[] objArr) {
        float b = bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 100.0f) + bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 64.0f);
        this.h = b;
        this.i = (b * 1000.0f) / 280.0f;
        this.a = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.slide_light, "id", "slide_light"));
        this.c = (LottieAnimationView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.entrance_anim, "id", "entrance_anim")), LottieAnimationView.class, "com.byted.broadcast.lite");
        this.d = (SimpleDraweeView) ZeusTransformUtils.preCheckCast(this.containerView.findViewById(ZeusTransformUtils.mapRes(R.id.entrance_webp_anim, "id", "entrance_webp_anim")), SimpleDraweeView.class, "com.byted.broadcast.lite");
        this.e = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.entrance_text, "id", "entrance_text")), TextView.class, "com.byted.broadcast.lite");
        if (objArr != null && objArr.length > 0 && ZeusTransformUtils.instanceOf(objArr[0], Boolean.class)) {
            this.r = ((Boolean) ZeusTransformUtils.preCheckCast(objArr[0], Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        } else {
            this.r = false;
        }
    }

    public void b(Object[] objArr) {
        if (this.a == null || this.c == null || this.d == null) {
            return;
        }
        this.dataCenter.a("DATA_DRAWER_LAYOUT_IS_OPEN", this).b("data_keyboard_status_douyin", this);
        c();
        if (x() && f) {
            this.j = ((y) ZeusTransformUtils.preCheckCast(Observable.just(this).delay(5000L, TimeUnit.MILLISECONDS).compose(j.a()).as(com.bytedance.android.live.core.rxutils.autodispose.d.a(com.bytedance.android.live.core.rxutils.autodispose.a.a(getLifecycle(), Lifecycle.Event.ON_DESTROY))), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.drawer.entrance.-$$Lambda$LiveDrawerEntranceWidget$iIhCo4BcFVDu1zZSw5fkI3VHcUw
                public final void accept(Object obj) {
                    ((LiveDrawerEntranceWidget) obj).f();
                }
            }, j.b());
        }
        final String reqFrom = e.a().getReqFrom();
        final String title = e.a().getTitle();
        this.contentView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.drawer.entrance.-$$Lambda$LiveDrawerEntranceWidget$nW2DXpSu2XjRhTwYLhIcQtoDMXo
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LiveDrawerEntranceWidget.this.a(reqFrom, title, view);
            }
        });
        b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, String str2, View view) {
        if (TextUtils.equals(str, "homepage_follow") && !TTLiveSDKContext.getHostService().g().d()) {
            TTLiveSDKContext.getHostService().g().a(this.context, LoginParams.a().setMsg(c.a()).setImageUrl(c.b()).setEnterFrom("live_detail").setSource("live").setFromType(1).build()).subscribe(new g());
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("pull_type", "button");
        bundle.putBoolean("home_refresh", TextUtils.isEmpty(str2) && TextUtils.equals(str, "homepage_fresh"));
        bundle.putString("live_req_from", str);
        com.bytedance.android.livesdk.ak.a.a().a(new LogEvent("button"));
        com.bytedance.android.livesdk.drawer.b.a((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(i.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), true, bundle, this.dataCenter);
        f = false;
        g = 0;
        e();
        if (this.s > 0) {
            HashMap hashMap = new HashMap();
            Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom();
            if (currentRoom == null || currentRoom.author() == null) {
                return;
            }
            hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(currentRoom.getId()));
            hashMap.put("anchor_id", currentRoom.author().getId());
            hashMap.put("duration", String.valueOf(System.currentTimeMillis() - this.s));
            h.a().a("livesdk_guide_bubble_after_click", hashMap, new Object[0]);
        }
    }

    private void c() {
        d();
    }

    private void d() {
        String reqFrom = e.a().getReqFrom();
        String title = e.a().getTitle();
        String str = "asset://com.ss.android.ies.live.sdk/ttlive_drawer_entrance_fl_webp_anim.webp";
        if (!TextUtils.isEmpty(title)) {
            UIUtils.setText(this.e, title);
        } else if (TextUtils.equals(reqFrom, "homepage_follow")) {
            UIUtils.setText(this.e, "更多关注");
            UIUtils.updateLayout(this.contentView, (int) bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 97.0f), -3);
        } else if (TextUtils.equals(reqFrom, "homepage_fresh")) {
            UIUtils.setText(this.e, "更多同城");
        } else {
            str = "http://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_drawer_entrance_webp_anim.webp";
        }
        ViewGroup.LayoutParams layoutParams = this.d.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = (int) bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.d.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "http://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_drawer_entrance_webp_anim.webp".equals(str) ? 22.0f : 11.3f);
            this.d.setLayoutParams(layoutParams);
        }
        UIUtils.setViewVisibility(this.c, 8);
        UIUtils.setViewVisibility(this.d, 0);
        com.facebook.drawee.b.a j = ((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().a(str).c(false), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).j();
        this.d.setController(j);
        if (!x() || this.d == null || g <= 0) {
            return;
        }
        j.a(new com.facebook.drawee.b.c() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.drawer.entrance.LiveDrawerEntranceWidget.1
            public void onFinalImageSet(String str2, @Nullable Object obj, @Nullable Animatable animatable) {
                Animatable animatable2 = (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, "com.byted.broadcast.lite");
                if (animatable2 != null) {
                    animatable2.start();
                }
            }
        });
        this.k = ((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.utils.c.b.a(0L, 1L, TimeUnit.SECONDS).take(g).compose(j.a()).as(com.bytedance.android.live.core.rxutils.autodispose.d.a(com.bytedance.android.live.core.rxutils.autodispose.a.a(getLifecycle(), Lifecycle.Event.ON_DESTROY))), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.drawer.entrance.-$$Lambda$LiveDrawerEntranceWidget$Dic_rlKW0vDUuNR_76b5DYLjuCw
            public final void accept(Object obj) {
                LiveDrawerEntranceWidget.a((Long) obj);
            }
        }, j.b(), new Action() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.drawer.entrance.-$$Lambda$LiveDrawerEntranceWidget$JCwsWDaMPF3rv6sKVkrX8E_Upv4
            public final void run() {
                LiveDrawerEntranceWidget.this.e();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Long l) throws Exception {
        g--;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        SimpleDraweeView simpleDraweeView = this.d;
        if (simpleDraweeView != null && simpleDraweeView.getController() != null && this.d.getController().r() != null) {
            this.d.getController().r().stop();
        }
        LottieAnimationView lottieAnimationView = this.c;
        if (lottieAnimationView != null) {
            lottieAnimationView.cancelAnimation();
        }
        Disposable disposable = this.j;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.k;
        if (disposable2 != null) {
            disposable2.dispose();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        ObjectAnimator objectAnimator = this.b;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.a, "translationX", bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), -64.0f), this.h).setDuration(this.i);
        this.b = duration;
        duration.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.drawer.entrance.LiveDrawerEntranceWidget.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                UIUtils.setViewVisibility(LiveDrawerEntranceWidget.this.a, 0);
                boolean unused = LiveDrawerEntranceWidget.f = false;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                UIUtils.setViewVisibility(LiveDrawerEntranceWidget.this.a, 8);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                UIUtils.setViewVisibility(LiveDrawerEntranceWidget.this.a, 8);
            }
        });
        this.b.start();
    }

    public void a_() {
        this.dataCenter.a(this);
        e();
        ObjectAnimator objectAnimator = this.b;
        if (objectAnimator != null) {
            objectAnimator.cancel();
            this.b = null;
        }
        this.s = 0L;
    }

    public void a(d dVar) {
        if (!isViewValid() || dVar == null || dVar.b() == null) {
            return;
        }
        if ("DATA_DRAWER_LAYOUT_IS_OPEN".equals(dVar.a())) {
            if (((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                f = false;
                g = 0;
                e();
                return;
            }
            return;
        }
        if ("data_keyboard_status_douyin".equals(dVar.a())) {
            boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
            if (this.containerView != null) {
                this.containerView.setVisibility(booleanValue ? 8 : 0);
            }
        }
    }

    public void b() {
        com.bytedance.android.live.j.a.b bVar;
        if (!TextUtils.equals((String) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.cb.getValue(), String.class, "com.byted.broadcast.lite"), "result")) {
            if (com.bytedance.android.livesdk.slideuptip.b.d() || this.r) {
                return;
            }
            if (ZeusTransformUtils.instanceOf((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ILiveParentLoadingView.class) && ((ILiveParentLoadingView) ZeusTransformUtils.preCheckCast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ILiveParentLoadingView.class, "com.byted.broadcast.lite")).isLoadingViewActive()) {
                return;
            }
            j();
            return;
        }
        if (com.bytedance.android.livesdk.slideuptip.b.d() || this.r) {
            return;
        }
        if ((ZeusTransformUtils.instanceOf((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ILiveParentLoadingView.class) && ((ILiveParentLoadingView) ZeusTransformUtils.preCheckCast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ILiveParentLoadingView.class, "com.byted.broadcast.lite")).isLoadingViewActive()) || (bVar = (com.bytedance.android.live.j.a.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.j.a.b.class), com.bytedance.android.live.j.a.b.class, "com.byted.broadcast.lite")) == null || !bVar.a() || ((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.cc.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            return;
        }
        if (ZeusTransformUtils.instanceOf((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ILiveParentLoadingView.class) && ((ILiveParentLoadingView) ZeusTransformUtils.preCheckCast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ILiveParentLoadingView.class, "com.byted.broadcast.lite")).isLoadingViewActive()) {
            return;
        }
        com.bytedance.android.livesdk.ao.b.cc.setValue(true);
        k();
    }

    private void j() {
        PopupWindow popupWindow = this.n;
        if (popupWindow == null || !popupWindow.isShowing()) {
            l();
            if (this.l != null) {
                o();
            }
        }
    }

    private void k() {
        PopupWindow popupWindow = this.o;
        if (popupWindow == null || !popupWindow.isShowing()) {
            m();
            if (this.m != null) {
                p();
            }
        }
    }

    private void l() {
        if (this.l == null || this.n == null) {
            View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_include_first_more_anchor_for_dy, "layout", "ttlive_view_include_first_more_anchor_for_dy"), this.containerView, false, "com.byted.broadcast.lite");
            this.l = inflate;
            inflate.setVisibility(4);
            n();
            this.l.setVisibility(0);
            PopupWindow popupWindow = new PopupWindow(this.l, -2, -2, false);
            this.n = popupWindow;
            popupWindow.setBackgroundDrawable(null);
            this.n.setFocusable(true);
            this.n.setOutsideTouchable(true);
            this.l.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.drawer.entrance.-$$Lambda$LiveDrawerEntranceWidget$v4HKMCq2f2HJrns7ZMLT00RlY5g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LiveDrawerEntranceWidget.this.b(view);
                }
            });
            this.s = System.currentTimeMillis();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(View view) {
        PopupWindow popupWindow = this.n;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        com.bytedance.android.livesdk.ak.a.a().a(new LogEvent("draw"));
        Bundle bundle = new Bundle();
        bundle.putString("pull_type", "draw");
        com.bytedance.android.livesdk.drawer.b.a((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(i.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), true, bundle, this.dataCenter);
        if (this.s > 0) {
            HashMap hashMap = new HashMap();
            Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom();
            if (currentRoom == null || currentRoom.author() == null) {
                return;
            }
            hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(currentRoom.getId()));
            hashMap.put("anchor_id", currentRoom.author().getId());
            hashMap.put("duration", String.valueOf(System.currentTimeMillis() - this.s));
            h.a().a("livesdk_guide_bubble_after_click", hashMap, new Object[0]);
        }
    }

    private void m() {
        if (this.m == null || this.o == null) {
            View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_include_first_search_for_dy, "layout", "ttlive_view_include_first_search_for_dy"), this.containerView, false, "com.byted.broadcast.lite");
            this.m = inflate;
            inflate.setVisibility(0);
            PopupWindow popupWindow = new PopupWindow(this.m, -2, -2, false);
            this.o = popupWindow;
            popupWindow.setBackgroundDrawable(null);
            this.o.setFocusable(true);
            this.o.setOutsideTouchable(true);
            this.m.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.drawer.entrance.-$$Lambda$LiveDrawerEntranceWidget$Ke9lRklodB4zyAVC-cbYlE5_z64
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LiveDrawerEntranceWidget.this.a(view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        PopupWindow popupWindow = this.o;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        this.m.setVisibility(8);
        com.bytedance.android.livesdk.ak.a.a().a(new LogEvent("draw"));
        Bundle bundle = new Bundle();
        bundle.putString("pull_type", "draw");
        com.bytedance.android.livesdk.drawer.b.a((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(i.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), true, bundle, this.dataCenter);
    }

    private void n() {
        List<String> a;
        int[] a2;
        if (this.l == null || (a = r.a()) == null || a.size() <= 2 || (a2 = am.a(0, a.size() - 1, 3)) == null) {
            return;
        }
        int b = (int) bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 24.0f);
        l.a((HSImageView) ZeusTransformUtils.preCheckCast(this.l.findViewById(ZeusTransformUtils.mapRes(R.id.img_left, "id", "img_left")), HSImageView.class, "com.byted.broadcast.lite"), ImageModel.genBy((String) ZeusTransformUtils.preCheckCast(a.get(a2[0]), String.class, "com.byted.broadcast.lite")), b, b);
        l.a((HSImageView) ZeusTransformUtils.preCheckCast(this.l.findViewById(ZeusTransformUtils.mapRes(R.id.img_middle, "id", "img_middle")), HSImageView.class, "com.byted.broadcast.lite"), ImageModel.genBy((String) ZeusTransformUtils.preCheckCast(a.get(a2[1]), String.class, "com.byted.broadcast.lite")), b, b);
        l.a((HSImageView) ZeusTransformUtils.preCheckCast(this.l.findViewById(ZeusTransformUtils.mapRes(R.id.img_middle, "id", "img_middle")), HSImageView.class, "com.byted.broadcast.lite"), ImageModel.genBy((String) ZeusTransformUtils.preCheckCast(a.get(a2[2]), String.class, "com.byted.broadcast.lite")), b, b);
    }

    private void o() {
        if (this.l == null || this.n == null || this.contentView == null) {
            return;
        }
        com.bytedance.android.livesdk.ao.b.cb.setValue("result");
        int b = (int) bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), -138.0f);
        int b2 = (int) bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), -36.0f);
        this.p = new AnimatorSet();
        this.l.clearAnimation();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.l, "scaleX", 0.8f, 1.0f, 1.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.l, "scaleY", 0.8f, 1.0f, 1.0f);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.l, "alpha", 0.0f, 1.0f, 1.0f);
        this.l.setPivotX(an.b() - an.a(66.0f));
        this.l.setPivotY(r6.getHeight() / 2);
        this.p.setDuration(300L);
        this.p.play(ofFloat).with(ofFloat2).with(ofFloat3);
        this.p.start();
        this.p.addListener(new AnonymousClass3());
        try {
            this.n.showAsDropDown(this.contentView, b, b2);
            this.l.setLayerType(2, null);
            HashMap hashMap = new HashMap();
            Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom();
            if (currentRoom == null || currentRoom.author() == null) {
                return;
            }
            hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(currentRoom.getId()));
            hashMap.put("anchor_id", currentRoom.author().getId());
            h.a().a("livesdk_guide_bubble_show", hashMap, new Object[0]);
        } catch (WindowManager.BadTokenException unused) {
            com.bytedance.android.live.core.b.a.c("LiveDrawerEntranceWidget.showMoreAnchorGuide", "BadTokenException");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.drawer.entrance.LiveDrawerEntranceWidget$3, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public class AnonymousClass3 extends AnimatorListenerAdapter {
        AnonymousClass3() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            ((y) ZeusTransformUtils.preCheckCast(Observable.just(LiveDrawerEntranceWidget.this).delay(3000L, TimeUnit.MILLISECONDS).compose(j.a()).as(LiveDrawerEntranceWidget.this.autoDispose()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.drawer.entrance.-$$Lambda$LiveDrawerEntranceWidget$3$1pzJdgxA-g0-uu3GzAfnrNNa13k
                public final void accept(Object obj) {
                    LiveDrawerEntranceWidget.AnonymousClass3.a((LiveDrawerEntranceWidget) obj);
                }
            }, j.b());
            LiveDrawerEntranceWidget.this.l.setLayerType(0, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void a(Object obj) throws Exception {
            ((LiveDrawerEntranceWidget) ZeusTransformUtils.preCheckCast(obj, LiveDrawerEntranceWidget.class, "com.byted.broadcast.lite")).q();
        }
    }

    private void p() {
        if (this.m == null || this.o == null || this.contentView == null) {
            return;
        }
        int b = (int) bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), -40.0f);
        int b2 = (int) bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 0.0f);
        this.q = new AnimatorSet();
        this.m.clearAnimation();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.m, "scaleX", 0.8f, 1.0f, 1.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.m, "scaleY", 0.8f, 1.0f, 1.0f);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.m, "alpha", 0.0f, 1.0f, 1.0f);
        this.m.setPivotX(an.b() - an.a(66.0f));
        this.m.setPivotY(r5.getHeight() / 2);
        this.q.setDuration(300L);
        this.q.play(ofFloat).with(ofFloat2).with(ofFloat3);
        this.q.start();
        this.q.addListener(new AnonymousClass4());
        try {
            this.o.showAsDropDown(this.contentView, b, b2);
            this.m.setLayerType(2, null);
        } catch (WindowManager.BadTokenException unused) {
            com.bytedance.android.live.core.b.a.c("LiveDrawerEntranceWidget.showMoreAnchorGuide", "BadTokenException");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.drawer.entrance.LiveDrawerEntranceWidget$4, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public class AnonymousClass4 extends AnimatorListenerAdapter {
        AnonymousClass4() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            ((y) ZeusTransformUtils.preCheckCast(Observable.just(LiveDrawerEntranceWidget.this).delay(7000L, TimeUnit.MILLISECONDS).compose(j.a()).as(LiveDrawerEntranceWidget.this.autoDispose()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.drawer.entrance.-$$Lambda$LiveDrawerEntranceWidget$4$ICqUJTDDOpTRE2AsLRSWEHqFQec
                public final void accept(Object obj) {
                    LiveDrawerEntranceWidget.AnonymousClass4.a((LiveDrawerEntranceWidget) obj);
                }
            }, j.b());
            LiveDrawerEntranceWidget.this.m.setLayerType(0, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void a(Object obj) throws Exception {
            ((LiveDrawerEntranceWidget) ZeusTransformUtils.preCheckCast(obj, LiveDrawerEntranceWidget.class, "com.byted.broadcast.lite")).q();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        AnimatorSet animatorSet = this.p;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        View view = this.l;
        if (view != null) {
            view.clearAnimation();
            this.l = null;
        }
        PopupWindow popupWindow = this.n;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        AnimatorSet animatorSet2 = this.q;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        View view2 = this.m;
        if (view2 != null) {
            view2.clearAnimation();
        }
        PopupWindow popupWindow2 = this.o;
        if (popupWindow2 != null) {
            popupWindow2.dismiss();
        }
        this.s = 0L;
    }

    private boolean x() {
        return e.c() == 1;
    }
}

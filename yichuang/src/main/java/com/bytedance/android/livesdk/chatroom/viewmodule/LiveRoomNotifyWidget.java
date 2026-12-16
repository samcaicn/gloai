package com.bytedance.android.livesdk.chatroom.viewmodule;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.uikit.rtl.AutoRTLImageView;
import com.bytedance.android.livesdk.chatroom.event.ToolbarLandscapeBlockEvent;
import com.bytedance.android.livesdk.chatroom.utils.l;
import com.bytedance.android.livesdk.chatroom.utils.r;
import com.bytedance.android.livesdk.chatroom.viewmodule.LiveRoomNotifyWidget;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.dz;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.u.c.p;
import com.bytedance.android.livesdk.u.c.s;
import com.bytedance.android.livesdk.utils.ar;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.eventbus.JumpToOtherRoomEvent;
import com.bytedance.android.livesdkapi.eventbus.JumpToOtherWrapperEvent;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.livesdkapi.message.TextPiece;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveRoomNotifyWidget extends LiveRecyclableWidget implements Observer<com.bytedance.ies.sdk.widgets.d>, WeakHandler.IHandler {
    private View a;
    private AutoRTLImageView b;
    private TextView c;
    private Room d;
    private WeakHandler e;
    private int f;
    private AnimatorSet g;
    private AnimatorSet h;
    private AnimatorSet i;
    private boolean j;
    private CompositeDisposable k;
    private View n;
    private a o;
    private View p;
    private long l = 2000;
    private int m = 0;
    private int q = 4;
    private final ArrayList<dz> r = new ArrayList<>();
    private Boolean s = true;
    private Boolean t = false;

    public void handleMsg(Message message) {
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_module_live_room_notify, "layout", "ttlive_module_live_room_notify");
    }

    public void a(Object... objArr) {
        this.j = b("huawei&honor");
        this.a = this.contentView;
        this.b = (AutoRTLImageView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.background, "id", "background")), AutoRTLImageView.class, "com.byted.broadcast.lite");
        this.c = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.notification_text_normal, "id", "notification_text_normal")), TextView.class, "com.byted.broadcast.lite");
        this.p = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.right_back, "id", "right_back"));
        if (com.bytedance.android.live.uikit.c.b.a(this.context) && this.j) {
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.notification_text_not_rtl, "id", "notification_text_not_rtl")), TextView.class, "com.byted.broadcast.lite");
            this.c = textView;
            textView.setGravity(8388613);
        } else if (!com.bytedance.android.live.uikit.c.b.a(this.context) && Build.VERSION.SDK_INT >= 17) {
            this.c.setTextDirection(3);
        }
        this.f = UIUtils.getScreenWidth(this.context);
        this.e = new WeakHandler(this);
        e();
    }

    public void b(Object... objArr) {
        this.d = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room"), Room.class, "com.byted.broadcast.lite");
        this.dataCenter.b("data_keyboard_status_douyin", this);
        if (!((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_portrait", true), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
            layoutParams.width = an.a(400.0f);
            this.a.setLayoutParams(layoutParams);
        }
        b();
        j();
        c();
        d();
        k();
    }

    private void b() {
        if (((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_portrait", true), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            this.q = 47;
            UIUtils.updateLayoutMargin(this.containerView, -3, (int) UIUtils.dip2Px(this.context, this.q), -3, -3);
        }
    }

    private void c() {
        if (!w()) {
            if (com.bytedance.android.livesdk.utils.b.b.a()) {
                this.q = 32;
            } else {
                this.q = 32;
                ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
                if (ZeusTransformUtils.instanceOf(layoutParams, FrameLayout.LayoutParams.class)) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
                    layoutParams2.gravity = 8388611;
                    layoutParams2.leftMargin = an.a(14.0f);
                    layoutParams2.rightMargin = an.a(14.0f);
                }
            }
        } else if (r.a(this.dataCenter) && ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_portrait", true), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            this.q = 47;
        }
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
        if (activity != null) {
            this.n = activity.findViewById(ZeusTransformUtils.mapRes(R.id.viewpager, "id", "viewpager"));
        }
        View view = this.contentView;
        a aVar = new a();
        this.o = aVar;
        view.setOnTouchListener(aVar);
        this.a.setOnTouchListener(this.o);
        this.c.setOnTouchListener(this.o);
        UIUtils.updateLayout(this.containerView, -3, (int) UIUtils.dip2Px(this.context, 36.0f));
        UIUtils.updateLayoutMargin(this.containerView, -3, (int) UIUtils.dip2Px(this.context, this.q), -3, -3);
        UIUtils.updateLayoutMargin(this.c, -3, -3, (int) UIUtils.dip2Px(this.context, 20.0f), -3);
        if (ZeusTransformUtils.instanceOf(this.containerView.getLayoutParams(), ViewGroup.MarginLayoutParams.class)) {
            this.m = ((ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(this.containerView.getLayoutParams(), ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite")).topMargin;
        }
    }

    private void d() {
        Room room;
        if (this.dataCenter == null || (room = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room"), Room.class, "com.byted.broadcast.lite")) == null || !room.isKoiRoom()) {
            return;
        }
        this.q = 47;
        UIUtils.updateLayoutMargin(this.containerView, -3, (int) UIUtils.dip2Px(this.context, this.q), -3, -3);
        if (this.containerView == null || !ZeusTransformUtils.instanceOf(this.containerView.getLayoutParams(), ViewGroup.MarginLayoutParams.class)) {
            return;
        }
        this.m = ((ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(this.containerView.getLayoutParams(), ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite")).topMargin;
    }

    public void a_() {
        this.contentView.setVisibility(8);
        this.e.removeCallbacksAndMessages((Object) null);
        this.r.clear();
        this.g.cancel();
        this.h.cancel();
        this.i.cancel();
        CompositeDisposable compositeDisposable = this.k;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        a aVar = this.o;
        if (aVar != null) {
            aVar.a();
        }
    }

    private void e() {
        ObjectAnimator ofFloat;
        ObjectAnimator ofFloat2;
        ObjectAnimator ofFloat3;
        if (com.bytedance.android.live.uikit.c.b.a(this.context) && !this.j) {
            ofFloat = ObjectAnimator.ofFloat(this.a, "translationX", -this.f, 12.0f);
        } else {
            ofFloat = ObjectAnimator.ofFloat(this.a, "translationX", this.f, -12.0f);
        }
        ofFloat.setInterpolator(PathInterpolatorCompat.create(0.01f, 0.34f, 0.07f, 1.12f));
        ofFloat.setDuration(1500L);
        if (com.bytedance.android.live.uikit.c.b.a(this.context) && !this.j) {
            ofFloat2 = ObjectAnimator.ofFloat(this.a, "translationX", 12.0f, 0.0f);
        } else {
            ofFloat2 = ObjectAnimator.ofFloat(this.a, "translationX", -12.0f, 0.0f);
        }
        ofFloat2.setInterpolator(PathInterpolatorCompat.create(0.01f, 0.34f, 0.07f, 1.12f));
        ofFloat2.setDuration(200L);
        if (com.bytedance.android.live.uikit.c.b.a(this.context) && !this.j) {
            ofFloat3 = ObjectAnimator.ofFloat(this.a, "translationX", 0.0f, this.f);
        } else {
            ofFloat3 = ObjectAnimator.ofFloat(this.a, "translationX", 0.0f, -this.f);
        }
        ofFloat3.setInterpolator(PathInterpolatorCompat.create(0.4f, 0.0f, 0.68f, 0.06f));
        ofFloat3.setDuration(1000L);
        this.g = new AnimatorSet();
        this.i = new AnimatorSet();
        this.h = new AnimatorSet();
        this.g.playSequentially(ofFloat);
        this.i.playSequentially(ofFloat2);
        this.h.playSequentially(ofFloat3);
        this.g.addListener(new AnonymousClass1());
        this.h.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.LiveRoomNotifyWidget.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                LiveRoomNotifyWidget.this.a.setVisibility(8);
                com.bytedance.android.livesdk.chatroom.bl.c.INSTANCE.a();
                LiveRoomNotifyWidget.this.f();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.LiveRoomNotifyWidget$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public class AnonymousClass1 extends AnimatorListenerAdapter {
        AnonymousClass1() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            LiveRoomNotifyWidget.this.a.setVisibility(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            final int i;
            if (!LiveRoomNotifyWidget.this.isViewValid() || LiveRoomNotifyWidget.this.e == null) {
                return;
            }
            LiveRoomNotifyWidget.this.i.start();
            boolean z = false;
            if (LiveRoomNotifyWidget.this.c.getLayout() != null) {
                int lineWidth = (int) LiveRoomNotifyWidget.this.c.getLayout().getLineWidth(0);
                int width = LiveRoomNotifyWidget.this.c.getWidth();
                if (width == 0) {
                    width = LiveRoomNotifyWidget.this.c.getMeasuredWidth();
                }
                i = lineWidth - ((width - LiveRoomNotifyWidget.this.c.getCompoundPaddingRight()) - LiveRoomNotifyWidget.this.c.getCompoundPaddingLeft());
                if (i > 0) {
                    z = true;
                }
            } else {
                i = 0;
            }
            LiveRoomNotifyWidget.this.l -= 1700;
            if (!z) {
                LiveRoomNotifyWidget.this.contentView.postDelayed(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$LiveRoomNotifyWidget$1$NhC1zorA5U6zzPGDq-3zYlr2wZs
                    @Override // java.lang.Runnable
                    public final void run() {
                        LiveRoomNotifyWidget.AnonymousClass1.this.a();
                    }
                }, LiveRoomNotifyWidget.this.l > 0 ? LiveRoomNotifyWidget.this.l : 2000L);
            } else {
                LiveRoomNotifyWidget.this.contentView.postDelayed(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$LiveRoomNotifyWidget$1$SGOwf5VKtw_rbTdR-S-owK9ShTQ
                    @Override // java.lang.Runnable
                    public final void run() {
                        LiveRoomNotifyWidget.AnonymousClass1.this.a(i);
                    }
                }, 500L);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a() {
            if (LiveRoomNotifyWidget.this.isViewValid()) {
                LiveRoomNotifyWidget.this.h.start();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(int i) {
            if (LiveRoomNotifyWidget.this.isViewValid()) {
                if (LiveRoomNotifyWidget.this.c.getScrollX() != 0 && com.bytedance.android.live.uikit.c.b.a(LiveRoomNotifyWidget.this.context)) {
                    i = LiveRoomNotifyWidget.this.c.getScrollX() - i;
                }
                ObjectAnimator duration = ObjectAnimator.ofInt(LiveRoomNotifyWidget.this.c, "scrollX", i).setDuration(2000L);
                duration.setInterpolator(PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f));
                duration.addListener(new C00781());
                duration.start();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.LiveRoomNotifyWidget$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public class C00781 extends AnimatorListenerAdapter {
            C00781() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                LiveRoomNotifyWidget.this.contentView.postDelayed(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$LiveRoomNotifyWidget$1$1$3q8_ntllL2UElJxcOU5K-EkGrAI
                    @Override // java.lang.Runnable
                    public final void run() {
                        LiveRoomNotifyWidget.AnonymousClass1.C00781.this.a();
                    }
                }, LiveRoomNotifyWidget.this.l > 2000 ? 500 + (LiveRoomNotifyWidget.this.l - 2000) : 500L);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void a() {
                if (LiveRoomNotifyWidget.this.isViewValid()) {
                    LiveRoomNotifyWidget.this.h.start();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        if (!this.r.isEmpty()) {
            dz dzVar = (dz) ZeusTransformUtils.preCheckCast(this.r.get(0), dz.class, "com.byted.broadcast.lite");
            this.r.remove(0);
            a(dzVar, (Boolean) true);
            return;
        }
        this.s = true;
    }

    public void a(dz dzVar) {
        a(dzVar, (Boolean) false);
    }

    private void a(dz dzVar, Boolean bool) {
        if (!isViewValid() || dzVar == null) {
            com.bytedance.android.livesdk.chatroom.bl.c.INSTANCE.a();
            return;
        }
        if (((com.bytedance.android.livesdk.model.a) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.aW.getValue(), com.bytedance.android.livesdk.model.a.class, "com.byted.broadcast.lite")).d() || w() || !(dzVar.a() == 1 || dzVar.a() == 11)) {
            if (!this.s.booleanValue() && !bool.booleanValue()) {
                this.r.add(dzVar);
                return;
            }
            this.s = false;
            if (this.t.booleanValue()) {
                this.r.add(dzVar);
                return;
            }
            if (dzVar.c() == null || dzVar.c().isEmpty()) {
                UIUtils.setViewVisibility(this.p, 8);
                this.p.setVisibility(8);
            } else if (dzVar.c().equals("sslocal://webcast_room")) {
                UIUtils.setViewVisibility(this.p, 8);
            } else {
                UIUtils.setViewVisibility(this.p, 0);
                this.p.setVisibility(0);
            }
            this.a.setVisibility(0);
            this.a.setTranslationX(this.f);
            this.c.setScrollX(0);
            a(dzVar, "show");
            if (dzVar.supportDisplayText()) {
                Text text = dzVar.getBaseMessage().displayText;
                List pieces = text.getPieces();
                if (!CollectionUtils.isEmpty(pieces)) {
                    Iterator it = pieces.iterator();
                    while (it.hasNext()) {
                        TextPiece textPiece = (TextPiece) ZeusTransformUtils.preCheckCast(it.next(), TextPiece.class, "com.byted.broadcast.lite");
                        if (textPiece.getUserValue() != null && textPiece.getUserValue().getUser() != null) {
                            textPiece.getUserValue().getUser().setShouldUseRealName(true);
                        }
                    }
                }
                this.c.setText(com.bytedance.android.livesdk.chatroom.textmessage.e.a(text.getDefaultPattern(), text));
            } else if (dzVar.d() != null && dzVar.d().b != null) {
                this.c.setText(dzVar.d().b.a());
            }
            if (dzVar.d() == null || dzVar.d().b() == null || Lists.isEmpty(dzVar.d().b().getUrls())) {
                if (dzVar.isLocalInsertMsg && dzVar.f() != 0) {
                    this.b.setBackgroundResource(dzVar.f());
                }
                com.bytedance.android.live.core.utils.fresco.d.a(this.b, String.valueOf(ZeusTransformUtils.mapRes(R.id.background, "id", "background")), dzVar);
                this.b.post(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$LiveRoomNotifyWidget$6wfYpYpFdCBFrBLSdhKdATZBIHs
                    @Override // java.lang.Runnable
                    public final void run() {
                        LiveRoomNotifyWidget.this.l();
                    }
                });
                return;
            }
            this.b.setBackgroundResource(0);
            com.bytedance.android.live.core.utils.fresco.d.a(this.b, String.valueOf(ZeusTransformUtils.mapRes(R.id.background, "id", "background")), dzVar);
            com.bytedance.android.livesdk.chatroom.utils.l.a((View) this.b, dzVar.d().b(), true, (l.a) new AnonymousClass3());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l() {
        b((dz) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.utils.fresco.d.a(this.b, String.valueOf(ZeusTransformUtils.mapRes(R.id.background, "id", "background"))), dz.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.LiveRoomNotifyWidget$3, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public class AnonymousClass3 implements l.a {
        AnonymousClass3() {
        }

        @Override // com.bytedance.android.livesdk.chatroom.n.l.a
        public void a(Bitmap bitmap) {
            if (LiveRoomNotifyWidget.this.isViewValid()) {
                an.a(LiveRoomNotifyWidget.this.b, com.bytedance.android.livesdk.chatroom.utils.l.a(bitmap, an.getResources() != null ? an.getResources().getDisplayMetrics().density / 3.0f : 1.0f));
                if (!LiveRoomNotifyWidget.this.j && com.bytedance.android.live.uikit.c.b.a(LiveRoomNotifyWidget.this.context)) {
                    LiveRoomNotifyWidget.this.b.setRotationY(180.0f);
                }
                LiveRoomNotifyWidget.this.b.post(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$LiveRoomNotifyWidget$3$jprU83aNrRNKNIBb2rz1fknZGG0
                    @Override // java.lang.Runnable
                    public final void run() {
                        LiveRoomNotifyWidget.AnonymousClass3.this.a();
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a() {
            LiveRoomNotifyWidget liveRoomNotifyWidget = LiveRoomNotifyWidget.this;
            liveRoomNotifyWidget.b((dz) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.utils.fresco.d.a(liveRoomNotifyWidget.b, String.valueOf(ZeusTransformUtils.mapRes(R.id.background, "id", "background"))), dz.class, "com.byted.broadcast.lite"));
        }

        @Override // com.bytedance.android.livesdk.chatroom.n.l.a
        public void a(Exception exc) {
            LiveRoomNotifyWidget.this.s = true;
            AutoRTLImageView autoRTLImageView = LiveRoomNotifyWidget.this.b;
            final com.bytedance.android.livesdk.chatroom.bl.c cVar = com.bytedance.android.livesdk.chatroom.bl.c.INSTANCE;
            cVar.getClass();
            autoRTLImageView.post(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$641xeyy-dUhcuhTpRfb833urYGg
                @Override // java.lang.Runnable
                public final void run() {
                    com.bytedance.android.livesdk.chatroom.bl.c.this.a();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(final dz dzVar) {
        long j;
        if (dzVar == null) {
            return;
        }
        final String c = dzVar.c();
        final User e = dzVar.e();
        final long j2 = dzVar.getBaseMessage().messageId;
        long j3 = dzVar.getBaseMessage().roomId;
        a(c);
        try {
            j = Long.parseLong(Uri.parse(c).getQueryParameter(DefaultLivePlayerActivity.ROOM_ID));
        } catch (NumberFormatException e2) {
            Logger.e(e2.toString());
            j = 0;
        }
        long j4 = j;
        final int b = dzVar.b();
        this.a.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$LiveRoomNotifyWidget$KUGP3Px3gemM9XVCAxT1LyBOzSU
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LiveRoomNotifyWidget.this.b(c, e, j2, b, dzVar, view);
            }
        });
        this.c.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$LiveRoomNotifyWidget$vXtAnt8270oGwwh3xLiu5LCaz8Y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LiveRoomNotifyWidget.this.a(c, e, j2, b, dzVar, view);
            }
        });
        if (dzVar.d() != null) {
            this.l = dzVar.d().a() * 1000;
        }
        this.g.start();
        HashMap hashMap = new HashMap();
        hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(j4));
        hashMap.put("message_type", String.valueOf(b));
        hashMap.put("enter_from_merge", "live_detail");
        hashMap.put("enter_method", "top_message");
        hashMap.put("top_message_type", "gift");
        hashMap.putAll(ar.a.a(this.d));
        hashMap.put("live_type", ar.a.a(this.d.getStreamType()));
        Uri parse = Uri.parse(c);
        String queryParameter = parse.getQueryParameter("gift_id");
        if (!StringUtils.isEmpty(queryParameter)) {
            hashMap.put("gift_id", queryParameter);
        }
        String queryParameter2 = parse.getQueryParameter("anchor_id");
        if (!StringUtils.isEmpty(queryParameter2)) {
            hashMap.put("anchor_id", queryParameter2);
        }
        com.bytedance.android.livesdk.u.h.a().a("livesdk_live_show", hashMap, new Object[]{p.class, new s().b("live_view").a("live_detail").c("top_message").g("click").f("core"), Room.class});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(String str, User user, long j, int i, dz dzVar, View view) {
        a(str, user, j, i);
        a(dzVar, "click");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, User user, long j, int i, dz dzVar, View view) {
        a(str, user, j, i);
        a(dzVar, "click");
    }

    private void a(String str) {
        int width = this.c.getWidth();
        if (this.t.booleanValue() && width == 0) {
            this.c.measure(0, 0);
            width = this.c.getMeasuredWidth();
        }
        int d = width + an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_global_notification_text_margin_left, "dimen", "ttlive_global_notification_text_margin_left")) + an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_global_notification_text_margin_right, "dimen", "ttlive_global_notification_text_margin_right"));
        ViewGroup.LayoutParams layoutParams = this.b.getLayoutParams();
        layoutParams.width = an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_global_notification_right_array_width, "dimen", "ttlive_global_notification_right_array_width")) + d;
        if (!TextUtils.isEmpty(str) && ZeusTransformUtils.instanceOf(this.p.getLayoutParams(), ViewGroup.MarginLayoutParams.class)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(this.p.getLayoutParams(), ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
            marginLayoutParams.leftMargin = d;
            layoutParams.width += an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_global_notification_right_array_side, "dimen", "ttlive_global_notification_right_array_side"));
            this.p.setLayoutParams(marginLayoutParams);
        }
        this.b.setLayoutParams(layoutParams);
    }

    private void a(String str, User user, long j, int i) {
        String str2;
        if (TextUtils.isEmpty(str) || str.equals("sslocal://webcast_room")) {
            return;
        }
        Uri parse = Uri.parse(str);
        if (parse.getQuery() == null) {
            str2 = "enter_from_widget=notify&msg_type=" + i;
        } else {
            str2 = str + "&enter_from_widget=notify&msg_type=" + i;
        }
        if (a(parse)) {
            str2 = str2 + "&enter_live_source=top_message&enter_from_v3=live_detail&enter_from_module=top_message&top_message_type=gift";
            ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).setCrossRoomGift(new com.bytedance.android.live.room.b.a(str2, user, j));
        }
        com.bytedance.android.livesdk.al.h.k().i().handle(this.context, ((str2 + "&back_room=true&host=aweme") + String.format(Locale.US, "&%s=%s", "data_live_new_feed_style", Boolean.valueOf(r.a(this.dataCenter)))) + "&enter_from_merge=live_detail&enter_method=top_message");
    }

    private boolean a(Uri uri) {
        return (uri == null || TextUtils.isEmpty(uri.getQueryParameter("gift_id"))) ? false : true;
    }

    private boolean b(String str) {
        return str.contains(Build.BRAND.toLowerCase());
    }

    private void j() {
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.k = compositeDisposable;
        compositeDisposable.add(com.bytedance.android.livesdk.ak.a.a().a(JumpToOtherWrapperEvent.class).subscribe(new Consumer<JumpToOtherWrapperEvent>() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.LiveRoomNotifyWidget.4
            public /* synthetic */ void accept(Object obj) throws Exception {
                a((JumpToOtherWrapperEvent) ZeusTransformUtils.preCheckCast(obj, JumpToOtherWrapperEvent.class, "com.byted.broadcast.lite"));
            }

            public void a(JumpToOtherWrapperEvent jumpToOtherWrapperEvent) throws Exception {
                if (jumpToOtherWrapperEvent == null || jumpToOtherWrapperEvent.event == null) {
                    return;
                }
                JumpToOtherRoomEvent jumpToOtherRoomEvent = jumpToOtherWrapperEvent.event;
                if (jumpToOtherRoomEvent.enterExtra == null) {
                    jumpToOtherRoomEvent.enterExtra = new Bundle();
                }
                jumpToOtherRoomEvent.enterExtra.putInt("back_source", 1);
                com.bytedance.android.livesdk.chatroom.helper.a.a((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveRoomNotifyWidget.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), LiveRoomNotifyWidget.this.dataCenter, jumpToOtherRoomEvent.enterExtra);
                com.bytedance.android.livesdk.ak.a.a().a(new JumpToOtherRoomEvent(jumpToOtherRoomEvent.roomId, "live_detail", jumpToOtherRoomEvent.enterExtra));
            }
        }));
    }

    private void a(dz dzVar, String str) {
        String str2;
        HashMap hashMap = new HashMap(7);
        Room room = this.d;
        if (room != null) {
            hashMap.put(DefaultLivePlayerActivity.ROOM_ID, room.getIdStr());
            hashMap.put("anchor_id", this.d.getOwnerUserId());
        }
        if (dzVar != null) {
            switch ((int) dzVar.a()) {
                case 1:
                    str2 = "gift";
                    break;
                case 2:
                    str2 = "upgrade";
                    break;
                case 3:
                    str2 = "activity";
                    break;
                case 4:
                    str2 = "fans_club";
                    break;
                case 5:
                case 7:
                case DailyRankMessage.TYPE_CUSTOMIZED_HOUR_RANK /* 9 */:
                default:
                    str2 = "";
                    break;
                case 6:
                    str2 = "warden_buy";
                    break;
                case 8:
                    str2 = "regional_rank";
                    break;
                case Prop.CNY_PROP_SEND_COUNT /* 10 */:
                    str2 = "vehicle";
                    break;
                case 11:
                    str2 = "endless_gift";
                    break;
                case DailyRankMessage.TYPE_RANK_V2 /* 12 */:
                    str2 = "vip";
                    break;
                case 13:
                    str2 = "rank_hourly";
                    break;
                case 14:
                    str2 = "rank_regional";
                    break;
            }
            hashMap.put("message_type", str2);
            hashMap.put("action_type", str);
            try {
                Uri parse = Uri.parse(dzVar.c());
                if (!TextUtils.isEmpty(parse.getQueryParameter(DefaultLivePlayerActivity.ROOM_ID))) {
                    hashMap.put("to_room_id", parse.getQueryParameter(DefaultLivePlayerActivity.ROOM_ID));
                }
                if (!TextUtils.isEmpty(parse.getQueryParameter("user_id"))) {
                    hashMap.put("to_anchor_id", parse.getQueryParameter("user_id"));
                }
                if (!TextUtils.isEmpty(parse.getQueryParameter("gift_id"))) {
                    hashMap.put("present_id", parse.getQueryParameter("gift_id"));
                    hashMap.put("gift_id", parse.getQueryParameter("gift_id"));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        com.bytedance.android.livesdk.u.h.a().a("livesdk_top_message", hashMap, new Object[0]);
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        if (dVar == null || TextUtils.isEmpty(dVar.a()) || dVar.b() == null) {
            return;
        }
        String a2 = dVar.a();
        a2.hashCode();
        if (a2.equals("data_keyboard_status_douyin")) {
            UIUtils.setViewVisibility(this.containerView, ((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? 4 : 0);
        }
    }

    private void k() {
        ((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ak.a.a().a(ToolbarLandscapeBlockEvent.class).observeOn(AndroidSchedulers.mainThread()).as(com.bytedance.android.live.core.rxutils.autodispose.d.a(this)), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$LiveRoomNotifyWidget$nUY1TDtdPHAC3B9qOitGmA7roP0
            public final void accept(Object obj) {
                LiveRoomNotifyWidget.this.a((ToolbarLandscapeBlockEvent) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(ToolbarLandscapeBlockEvent toolbarLandscapeBlockEvent) {
        Room room = this.d;
        if (room == null || room.isMediaRoom() || !((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_LAND_BOTTOM_DANMAKU_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            if (toolbarLandscapeBlockEvent.getA()) {
                this.containerView.setVisibility(8);
            } else {
                this.containerView.setVisibility(0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public class a implements View.OnTouchListener {
        int[] a = new int[2];
        private int c;
        private int d;
        private int e;
        private int f;
        private float g;
        private boolean h;
        private VelocityTracker i;
        private boolean j;
        private int k;
        private int l;
        private ValueAnimator m;
        private ValueAnimator n;

        a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int rawX = (int) motionEvent.getRawX();
            int rawY = (int) motionEvent.getRawY();
            int action = motionEvent.getAction();
            if (action == 0) {
                if (LiveRoomNotifyWidget.this.n != null) {
                    LiveRoomNotifyWidget.this.n.setEnabled(false);
                }
                this.j = false;
                this.c = rawX;
                this.d = rawY;
                this.e = rawX;
                this.f = rawY;
                this.g = ViewConfiguration.get((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveRoomNotifyWidget.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getScaledTouchSlop();
                this.h = true;
                b();
            } else {
                if (action != 1) {
                    if (action == 2) {
                        int i = rawX - this.e;
                        int i2 = rawY - this.f;
                        ViewGroup.LayoutParams layoutParams = LiveRoomNotifyWidget.this.containerView.getLayoutParams();
                        if (ZeusTransformUtils.instanceOf(layoutParams, RelativeLayout.LayoutParams.class)) {
                            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite");
                            int i3 = layoutParams2.topMargin + i2;
                            if (i3 > LiveRoomNotifyWidget.this.m) {
                                i3 = LiveRoomNotifyWidget.this.m;
                            }
                            layoutParams2.topMargin = i3;
                            LiveRoomNotifyWidget.this.containerView.setLayoutParams(layoutParams2);
                        }
                        int abs = Math.abs(i);
                        int abs2 = Math.abs(i2);
                        float f = abs;
                        float f2 = this.g;
                        if (f > f2 || abs2 > f2) {
                            this.h = false;
                        }
                        this.e = rawX;
                        this.f = rawY;
                    } else if (action != 3) {
                        if (LiveRoomNotifyWidget.this.n != null) {
                            LiveRoomNotifyWidget.this.n.setEnabled(true);
                        }
                    }
                }
                boolean a = a(motionEvent);
                this.j = a;
                if (!a && this.h && Math.abs(rawX - this.c) < this.g && Math.abs(rawY - this.d) < this.g) {
                    LiveRoomNotifyWidget.this.a.performClick();
                }
                if (LiveRoomNotifyWidget.this.n != null) {
                    LiveRoomNotifyWidget.this.n.setEnabled(true);
                }
                if (this.j) {
                    c();
                } else {
                    d();
                }
            }
            return true;
        }

        private boolean a(MotionEvent motionEvent) {
            if (this.i == null) {
                this.i = VelocityTracker.obtain();
            }
            this.i.addMovement(motionEvent);
            VelocityTracker velocityTracker = this.i;
            velocityTracker.computeCurrentVelocity(1000);
            float yVelocity = velocityTracker.getYVelocity();
            LiveRoomNotifyWidget.this.containerView.getLocationOnScreen(this.a);
            return yVelocity > 1000.0f || this.k > this.a[1];
        }

        private void b() {
            if (this.k > 0) {
                return;
            }
            int[] iArr = new int[2];
            LiveRoomNotifyWidget.this.containerView.getLocationOnScreen(iArr);
            this.k = iArr[1] >> 1;
            this.l = ((LiveRoomNotifyWidget.this.m - iArr[1]) - LiveRoomNotifyWidget.this.containerView.getHeight()) - 5;
        }

        private void c() {
            final ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(LiveRoomNotifyWidget.this.containerView.getLayoutParams(), ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
            ValueAnimator ofInt = ValueAnimator.ofInt(marginLayoutParams.topMargin, this.l);
            this.m = ofInt;
            ofInt.setDuration(400L);
            this.m.setInterpolator(new DecelerateInterpolator());
            this.m.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.LiveRoomNotifyWidget.a.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    super.onAnimationStart(animator);
                    if (LiveRoomNotifyWidget.this.g != null) {
                        LiveRoomNotifyWidget.this.g.cancel();
                    }
                    if (LiveRoomNotifyWidget.this.h != null) {
                        LiveRoomNotifyWidget.this.h.cancel();
                    }
                    if (LiveRoomNotifyWidget.this.i != null) {
                        LiveRoomNotifyWidget.this.i.cancel();
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    UIUtils.setViewVisibility(LiveRoomNotifyWidget.this.a, 8);
                    UIUtils.updateLayoutMargin(LiveRoomNotifyWidget.this.containerView, -3, LiveRoomNotifyWidget.this.m, -3, -3);
                    com.bytedance.android.livesdk.chatroom.bl.c.INSTANCE.a();
                }
            });
            this.m.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.LiveRoomNotifyWidget.a.2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    Object animatedValue = valueAnimator.getAnimatedValue();
                    if (!ZeusTransformUtils.instanceOf(animatedValue, Integer.class) || LiveRoomNotifyWidget.this.containerView == null) {
                        return;
                    }
                    marginLayoutParams.topMargin = ((Integer) ZeusTransformUtils.preCheckCast(animatedValue, Integer.class, "com.byted.broadcast.lite")).intValue();
                    LiveRoomNotifyWidget.this.containerView.setLayoutParams(marginLayoutParams);
                }
            });
            this.m.start();
        }

        private void d() {
            final ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(LiveRoomNotifyWidget.this.containerView.getLayoutParams(), ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
            ValueAnimator ofInt = ValueAnimator.ofInt(marginLayoutParams.topMargin, LiveRoomNotifyWidget.this.m);
            this.n = ofInt;
            ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.LiveRoomNotifyWidget.a.3
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    Object animatedValue = valueAnimator.getAnimatedValue();
                    if (!ZeusTransformUtils.instanceOf(animatedValue, Integer.class) || LiveRoomNotifyWidget.this.containerView == null) {
                        return;
                    }
                    marginLayoutParams.topMargin = ((Integer) ZeusTransformUtils.preCheckCast(animatedValue, Integer.class, "com.byted.broadcast.lite")).intValue();
                    LiveRoomNotifyWidget.this.containerView.setLayoutParams(marginLayoutParams);
                }
            });
            this.n.setInterpolator(new DecelerateInterpolator());
            this.n.setDuration(400L);
            this.n.start();
        }

        void a() {
            ValueAnimator valueAnimator = this.n;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimator2 = this.m;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
        }
    }

    public void onPause() {
        super.onPause();
        this.t = true;
    }

    public void onResume() {
        super.onResume();
        this.t = false;
    }
}

package com.bytedance.android.livesdk.gift.doodle.view;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.gift.f;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveGiftQueueConfig;
import com.bytedance.android.livesdk.gift.doodle.a_.b;
import com.bytedance.android.livesdk.gift.doodle.view.DoodleGiftView;
import com.bytedance.android.livesdk.gift.platform.core.strategy.c;
import com.bytedance.android.livesdk.gift.platform.core.ui.GiftUserInfoView;
import com.bytedance.android.livesdk.message.d;
import com.bytedance.android.livesdk.message.e;
import com.bytedance.android.livesdk.message.i;
import com.bytedance.android.livesdk.message.model.af;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayDeque;
import java.util.Queue;

/* compiled from: DoodleAnimationView.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a extends FrameLayout implements View.OnClickListener, e {
    private b a;
    private Queue<com.bytedance.android.livesdk.gift.doodle.d_.b> b;
    private DoodleGiftView c;
    private GiftUserInfoView d;
    private int e;
    private f f;
    private boolean g;
    private String h;
    private int i;
    private AnimatorSet j;
    private ObjectAnimator k;
    private boolean l;
    private boolean m;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public a(android.content.Context r4) {
        /*
            r3 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.content.Context r4 = (android.content.Context) r4
            r3.<init>(r4)
            r0 = 0
            r3.g = r0
            com.bytedance.android.live.core.setting.SettingKey<java.lang.Integer> r0 = com.bytedance.android.livesdk.config.LiveSettingKeys.LIVE_MESSAGE_QUEUE_MAX_LENGTH
            java.lang.Object r0 = r0.getValue()
            java.lang.Class<java.lang.Integer> r2 = java.lang.Integer.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r3.i = r0
            r3.a(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.doodle.view.a.<init>(android.content.Context):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean c() {
        return ((LiveGiftQueueConfig) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_GIFT_QUEUE_CONFIG.getValue(), LiveGiftQueueConfig.class, "com.byted.broadcast.lite")).getA() || !(this.m || com.bytedance.android.livesdk.utils.b.b.a());
    }

    public void setPortrait(boolean z) {
        this.m = z;
    }

    private void a(Context context) {
        ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")), getLayoutResource(), this, true, "com.byted.broadcast.lite");
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.l = true;
        this.e = (int) ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_video_gift_user_view_margin_top_80, "dimen", "ttlive_video_gift_user_view_margin_top_80"));
        GiftUserInfoView giftUserInfoView = (GiftUserInfoView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.gift_user_info_view, "id", "gift_user_info_view")), GiftUserInfoView.class, "com.byted.broadcast.lite");
        this.d = giftUserInfoView;
        giftUserInfoView.setOnClickListener(this);
        DoodleGiftView doodleGiftView = (DoodleGiftView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.doodle_gift_view, "id", "doodle_gift_view")), DoodleGiftView.class, "com.byted.broadcast.lite");
        this.c = doodleGiftView;
        doodleGiftView.a(DoodleGiftView.a.play).a(new com.bytedance.android.livesdk.gift.doodle.c_.a() { // from class: com.bytedance.android.livesdk.gift.doodle.view.a.1
            @Override // com.bytedance.android.livesdk.gift.doodle.c_.a
            public void a(long j, float f) {
                a.this.c.setVisibility(0);
                a.this.f();
                if (a.this.c()) {
                    return;
                }
                a.this.a(j);
            }

            @Override // com.bytedance.android.livesdk.gift.doodle.c_.a
            public void a(long j) {
                if (a.this.c()) {
                    return;
                }
                a.this.b(j);
            }

            @Override // com.bytedance.android.livesdk.gift.doodle.c_.a
            public void a() {
                a.this.c.setVisibility(4);
                a.this.d.setVisibility(4);
                a.this.g = false;
                if (!a.this.l) {
                    a.this.e();
                } else {
                    i.a().b();
                }
            }
        });
        this.a = new b();
        this.b = new ArrayDeque();
        if (this.l) {
            i.a().a(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        b();
        super.onDetachedFromWindow();
    }

    private int getLayoutResource() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_view_doodle_animation, "layout", "ttlive_view_doodle_animation");
    }

    public void setUserEventListener(f fVar) {
        this.f = (f) ZeusTransformUtils.wrapperContextForParams(fVar, glide.class, "com.byted.broadcast.lite");
    }

    public void a(af afVar) {
        User f = afVar.f();
        if (f != null && glide.getId().equals(((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b())) {
            afVar.j = true;
        }
        if (this.l) {
            i.a().a(afVar);
            return;
        }
        com.bytedance.android.livesdk.gift.doodle.d_.b a = this.a.a(afVar);
        if (a != null) {
            this.b.add(a);
            d();
        }
        e();
    }

    private void d() {
        if (this.b.size() > this.i) {
            this.b.remove();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        if (this.b.isEmpty() || this.g) {
            return;
        }
        com.bytedance.android.livesdk.gift.doodle.d_.b bVar = (com.bytedance.android.livesdk.gift.doodle.d_.b) ZeusTransformUtils.preCheckCast(this.b.poll(), com.bytedance.android.livesdk.gift.doodle.d_.b.class, "com.byted.broadcast.lite");
        setUserInfo(bVar);
        this.c.a(bVar).a();
        this.g = true;
        com.bytedance.android.live.core.b_.a.c("DoodleAnimationView", "播放涂鸦礼物动画， giftMessageId=" + bVar.h());
    }

    private void setUserInfo(com.bytedance.android.livesdk.gift.doodle.d_.b bVar) {
        if (c() || bVar.k() == null) {
            return;
        }
        this.h = bVar.k().getId();
        if (bVar.k() != null && bVar.k().getAvatarThumb() != null) {
            this.d.setAvatarImage(bVar.k().getAvatarThumb());
        }
        if (bVar.k() != null) {
            this.d.setAvatarBorder(bVar.k().getBorder() != null ? bVar.k().getBorder().a() : null);
        }
        if (bVar.k() != null && bVar.k().getUserHonor() != null && bVar.k().getUserHonor().e() != null) {
            this.d.setHonorImage(bVar.k().getUserHonor().e());
        }
        this.d.setUserNameText(bVar.k().getNickName());
        this.d.setDescriptionText(bVar.j());
        this.d.setDisplayText(com.bytedance.android.livesdk.chatroom.textmessage.e.a(bVar.m(), bVar.j()));
        this.d.setUserId(this.h);
        this.d.setBackgroundRes(c.CC.a().a(bVar.g()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(this.d.getLayoutParams(), FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
        layoutParams.topMargin = this.e;
        this.d.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j) {
        this.d.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(long j) {
        this.d.b();
    }

    public void a() {
        Queue<com.bytedance.android.livesdk.gift.doodle.d_.b> queue = this.b;
        if (queue != null) {
            queue.clear();
        }
        g();
    }

    public void b() {
        this.b.clear();
        g();
        if (this.l) {
            i.a().b(this);
        }
    }

    private void g() {
        this.g = false;
        DoodleGiftView doodleGiftView = this.c;
        if (doodleGiftView != null) {
            doodleGiftView.d();
            this.c.setVisibility(4);
        }
        GiftUserInfoView giftUserInfoView = this.d;
        if (giftUserInfoView != null) {
            giftUserInfoView.setVisibility(4);
        }
        AnimatorSet animatorSet = this.j;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.j.cancel();
        }
        ObjectAnimator objectAnimator = this.k;
        if (objectAnimator == null || !objectAnimator.isRunning()) {
            return;
        }
        this.k.cancel();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        f fVar = this.f;
        if (fVar == null || !this.g) {
            return;
        }
        fVar.a(this.h);
    }

    @Override // com.bytedance.android.livesdk.message.e
    public boolean a(d dVar) {
        com.bytedance.android.livesdk.gift.doodle.d_.b a;
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        if (!ZeusTransformUtils.instanceOf(dVar2, af.class) || (a = this.a.a(dVar2)) == null) {
            return false;
        }
        setUserInfo(a);
        this.c.a(a).a();
        this.g = true;
        com.bytedance.android.live.core.b_.a.c("DoodleAnimationView", "播放涂鸦礼物动画， giftMessageId=" + a.h());
        return true;
    }
}

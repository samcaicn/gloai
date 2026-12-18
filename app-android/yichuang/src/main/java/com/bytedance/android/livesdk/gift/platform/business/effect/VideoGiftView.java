package com.bytedance.android.livesdk.gift.platform.business.effect;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.gift.f;
import com.bytedance.android.livesdk.chatroom.textmessage.e;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveGiftQueueConfig;
import com.bytedance.android.livesdk.gift.effect.b.a;
import com.bytedance.android.livesdk.gift.model.c;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.gift.platform.business.effect.c.e;
import com.bytedance.android.livesdk.gift.platform.business.effect.player.a;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManager;
import com.bytedance.android.livesdk.gift.platform.core.ui.GiftUserInfoView;
import com.bytedance.android.livesdk.message.model.el;
import com.bytedance.android.livesdk.log.j;
import com.bytedance.android.livesdk.utils.b.b;
import com.bytedance.android.livesdkapi.depend.live.gift.IPlayerActionListener;
import com.bytedance.android.livesdkapi.depend.live.gift.IResultMonitor;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class VideoGiftView extends FrameLayout implements View.OnClickListener {
    private GiftUserInfoView a;
    private FrameLayout b;
    private FrameLayout c;
    private View d;
    private TextView e;
    private ImageView f;
    private a g;
    private f h;
    private float i;
    private float j;
    private boolean k;
    private el.a l;
    private com.bytedance.android.livesdk.gift.platform.business.effect.player.a m;
    private Map<String, Object> n;
    private Runnable o;
    private int p;
    private int q;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public VideoGiftView(android.content.Context r3, android.util.AttributeSet r4) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            r2.<init>(r3, r4)
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            r2.n = r4
            r4 = 0
            r2.p = r4
            r2.q = r4
            r2.a(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.effect.VideoGiftView.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    private void a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.i = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_video_gift_user_view_margin_top_80, "dimen", "ttlive_video_gift_user_view_margin_top_80"));
        this.j = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_video_gift_user_view_margin_top_140, "dimen", "ttlive_video_gift_user_view_margin_top_140"));
        ZeusTransformUtils.inflate(LayoutInflater.from(context2), getResourceLayout(), this, true, "com.byted.broadcast.lite");
        this.c = (FrameLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.user_view_container, "id", "user_view_container")), FrameLayout.class, "com.byted.broadcast.lite");
        this.a = (GiftUserInfoView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.user_view, "id", "user_view")), GiftUserInfoView.class, "com.byted.broadcast.lite");
        this.b = (FrameLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.video_view, "id", "video_view")), FrameLayout.class, "com.byted.broadcast.lite");
        this.d = findViewById(ZeusTransformUtils.mapRes(R.id.text_effect_body, "id", "text_effect_body"));
        this.f = (ImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.text_effect_iv, "id", "text_effect_iv")), ImageView.class, "com.byted.broadcast.lite");
        this.e = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.text_effect_tv, "id", "text_effect_tv")), TextView.class, "com.byted.broadcast.lite");
        this.a.setOnClickListener(this);
        this.n.put("desc", "播放大礼物动画");
    }

    private boolean f() {
        return ((LiveGiftQueueConfig) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_GIFT_QUEUE_CONFIG.getValue(), LiveGiftQueueConfig.class, "com.byted.broadcast.lite")).getA() || !(this.k || b.a());
    }

    private int getResourceLayout() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_view_video_gift, "layout", "ttlive_view_video_gift");
    }

    public void setPortrait(boolean z) {
        this.k = z;
    }

    public void a(Context context, LifecycleOwner lifecycleOwner, IPlayerActionListener iPlayerActionListener, a.InterfaceC0136a interfaceC0136a, IResultMonitor iResultMonitor) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.m = new com.bytedance.android.livesdk.gift.platform.business.effect.player.a(context2, this.b, (IPlayerActionListener) ZeusTransformUtils.wrapperContextForParams(iPlayerActionListener, IPlayerActionListener.class, "com.byted.broadcast.lite"), (a.InterfaceC0136a) ZeusTransformUtils.wrapperContextForParams(interfaceC0136a, a.InterfaceC0136a.class, "com.byted.broadcast.lite"), (IResultMonitor) ZeusTransformUtils.wrapperContextForParams(iResultMonitor, IResultMonitor.class, "com.byted.broadcast.lite"));
    }

    public void setUserEventListener(f fVar) {
        this.h = (f) ZeusTransformUtils.wrapperContextForParams(fVar, glide.class, "com.byted.broadcast.lite");
    }

    public void a(com.bytedance.android.livesdk.gift.effect.b.a aVar, User user) {
        if (this.m == null || aVar == null) {
            return;
        }
        this.g = aVar;
        setUserInfo(aVar);
        setTextEffect(aVar.h());
        a(aVar);
        e.a(e.a.playcontroller_receive, aVar.a(), aVar.i(), aVar.b());
        this.m.a(aVar.d(), aVar.a(), aVar.i(), aVar.b());
    }

    public void a(com.bytedance.android.livesdk.gift.effect.b.a aVar, Runnable runnable, long j) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        if (this.m == null || aVar == null) {
            return;
        }
        this.o = runnable2;
        this.g = aVar;
        setUserInfo(aVar);
        setTextEffect(aVar.h());
        a(aVar);
        setVisibility(0);
        b();
        a();
        if (runnable2 != null && j > 0) {
            postDelayed(runnable2, j);
        } else if (runnable2 != null) {
            post(runnable2);
        }
    }

    private void a(com.bytedance.android.livesdk.gift.effect.b.a aVar) {
        this.n.put("effect_id", Long.valueOf(aVar.b()));
        this.n.put("gift_id", Long.valueOf(aVar.i()));
        this.n.put("msg_id", Long.valueOf(aVar.a()));
        this.n.put("from_user_id", aVar.f() != null ? aVar.f().getId() : "");
        this.n.put("log_id", aVar.l());
        j.b().a("ttlive_gift", this.n);
    }

    public void a(boolean z) {
        if (z) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(this.a.getLayoutParams(), FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
            layoutParams.topMargin = (int) this.j;
            this.a.setLayoutParams(layoutParams);
        } else {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(this.a.getLayoutParams(), FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
            layoutParams2.topMargin = (int) this.i;
            this.a.setLayoutParams(layoutParams2);
        }
    }

    private void setUserInfo(com.bytedance.android.livesdk.gift.effect.b.a aVar) {
        c findGiftById;
        if (f() || aVar == null || aVar.f() == null) {
            return;
        }
        User f = aVar.f();
        this.a.setUserId(glide.getId());
        if (glide.getAvatarThumb() != null) {
            this.a.setAvatarImage(glide.getAvatarThumb());
        }
        this.a.setAvatarBorder(glide.getBorder() != null ? glide.getBorder().a() : null);
        if (glide.getUserHonor() != null && glide.getUserHonor().e() != null) {
            this.a.setHonorImage(glide.getUserHonor().e());
        }
        this.a.setUserNameText(a(f));
        if (aVar.k() != null) {
            this.a.setSpannable(aVar.k());
        } else {
            this.a.setDescriptionText(aVar.g());
        }
        if (!((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_VIDEO_GIFT_ENABLE_TRAY_BG_EFFECT, false), Boolean.class, "com.byted.broadcast.lite")).booleanValue() || (findGiftById = GiftManager.inst().findGiftById(aVar.i())) == null) {
            return;
        }
        this.a.setBackgroundRes(((com.bytedance.android.livesdk.gift.platform.core.strategy.c) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().a(com.bytedance.android.livesdk.gift.platform.core.strategy.c.class), com.bytedance.android.livesdk.gift.platform.core.strategy.c.class, "com.byted.broadcast.lite")).a(findGiftById.e()));
    }

    private void setTextEffect(el elVar) {
        if (elVar == null) {
            return;
        }
        this.l = this.k ? elVar.a() : elVar.b();
    }

    public void a(float f, float f2, float f3, float f4) {
        if (this.l == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(this.d.getLayoutParams(), FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
        layoutParams.width = (int) (this.l.h() * f);
        layoutParams.height = (int) (this.l.i() * f2);
        this.d.setLayoutParams(layoutParams);
        this.d.setX((this.l.f() * f) + f3);
        this.d.setY((this.l.g() * f2) + f4);
        this.e.setTextSize(0, UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.l.b()));
        if (!StringUtils.isEmpty(this.l.j())) {
            try {
                this.e.setShadowLayer(an.a(this.l.m()), an.a(this.l.k()), an.a(this.l.l()), Color.parseColor(this.l.j()));
            } catch (IllegalArgumentException unused) {
                Logger.e("parseColor failure. colorStr: " + this.l.j());
            }
        }
        a(this.l.a());
        if (this.l.c() == null) {
            this.f.setVisibility(8);
        } else {
            com.bytedance.android.live.core.utils.fresco.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).a(this.l.c()).a(ImageView.ScaleType.FIT_XY).a(this.f);
            this.f.setVisibility(0);
        }
    }

    private void a(Text text) {
        if (text == null) {
            Logger.e("displayText is null!");
            return;
        }
        String defaultPattern = text.getDefaultPattern();
        e.a a = com.bytedance.android.livesdk.chatroom.textmessage.e.a();
        a.d(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_text_message_height_color, "color", "ttlive_text_message_height_color")));
        this.e.setText(com.bytedance.android.livesdk.chatroom.textmessage.e.a(defaultPattern, text, a).a());
    }

    public void a() {
        if (this.l == null) {
            return;
        }
        this.d.setVisibility(0);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.d, "alpha", 0.0f, 0.0f).setDuration(this.l.d());
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.d, "alpha", 0.0f, 1.0f).setDuration(500L);
        ObjectAnimator duration3 = ObjectAnimator.ofFloat(this.d, "alpha", 1.0f, 1.0f).setDuration(this.l.e() - 500);
        ObjectAnimator duration4 = ObjectAnimator.ofFloat(this.d, "alpha", 1.0f, 0.0f).setDuration(500L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(duration, duration2, duration3, duration4);
        animatorSet.start();
    }

    public void b() {
        com.bytedance.android.livesdk.gift.effect.b.a aVar;
        if (f() || (aVar = this.g) == null || !aVar.j()) {
            return;
        }
        this.a.a();
    }

    public void c() {
        GiftUserInfoView giftUserInfoView;
        if (f() || (giftUserInfoView = this.a) == null) {
            return;
        }
        giftUserInfoView.b();
    }

    public void a(int i) {
        UIUtils.setViewVisibility(this.c, i);
    }

    public void b(boolean z) {
        com.bytedance.android.livesdk.gift.platform.business.effect.player.a aVar = this.m;
        if (aVar != null) {
            aVar.a(z);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.o;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        d();
    }

    public void d() {
        com.bytedance.android.livesdk.gift.platform.business.effect.player.a aVar = this.m;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        f fVar = this.h;
        if (fVar != null) {
            fVar.a(this.a.getUserId());
        }
    }

    private String a(User user) {
        if (user == null) {
            return null;
        }
        if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_VIDEO_GIFT_ENABLE_DISPLAY_USER_NAME, false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            return user.displayId;
        }
        return user.getNickName();
    }

    public String getPlayerType() {
        com.bytedance.android.livesdk.gift.platform.business.effect.player.a aVar = this.m;
        return aVar != null ? aVar.b() : "unknown";
    }

    public void a(final float f, final int i) {
        if (f <= 0.0f || f >= 1.0f) {
            return;
        }
        this.b.post(new Runnable() { // from class: com.bytedance.android.livesdk.gift.platform.business.effect.-$$Lambda$VideoGiftView$uzp2LziHXAR_Bn4sVIPeIvT_BNw
            @Override // java.lang.Runnable
            public final void run() {
                VideoGiftView.this.b(f, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(float f, int i) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(this.b.getLayoutParams(), FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
        int height = this.b.getHeight();
        int width = this.b.getWidth();
        if (this.q == 0) {
            this.q = height;
        }
        if (this.p == 0) {
            this.p = width;
        }
        layoutParams.width = (int) (width * f);
        layoutParams.height = (int) (height * f);
        layoutParams.gravity = i;
        this.b.setLayoutParams(layoutParams);
    }

    public void e() {
        this.b.post(new Runnable() { // from class: com.bytedance.android.livesdk.gift.platform.business.effect.-$$Lambda$VideoGiftView$N2eVLSCh7Je9zD6sqtOyEiQSA7Y
            @Override // java.lang.Runnable
            public final void run() {
                VideoGiftView.this.g();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g() {
        if (this.q == 0 || this.p == 0) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(this.b.getLayoutParams(), FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
        layoutParams.width = this.p;
        layoutParams.height = this.q;
        layoutParams.gravity = 8388659;
        this.b.setLayoutParams(layoutParams);
    }
}

package com.bytedance.android.livesdk.gift.platform.core.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.view.LayoutInflater;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.utils.l;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class GiftUserInfoView extends ConstraintLayout {
    private ImageView a;
    private ImageView b;
    private TextView c;
    private TextView d;
    private HSImageView e;
    private ObjectAnimator f;
    private AnimatorSet g;
    private AnimatorSet h;
    private a i;
    private com.bytedance.android.livesdk.gift.effect.d.a_.a j;
    private String k;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public GiftUserInfoView(android.content.Context r3, android.util.AttributeSet r4) {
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
            com.bytedance.android.livesdk.gift.platform.core.ui.GiftUserInfoView$a r4 = new com.bytedance.android.livesdk.gift.platform.core.ui.GiftUserInfoView$a
            r0 = 0
            r4.<init>()
            r2.i = r4
            com.bytedance.android.livesdk.gift.effect.d.a_.a r4 = new com.bytedance.android.livesdk.gift.effect.d.a_.a
            r4.<init>()
            r2.j = r4
            r2.a(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.core.ui.GiftUserInfoView.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void a(Context context) {
        ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")), getLayoutResource(), this, "com.byted.broadcast.lite");
        this.a = (ImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.avatar_iv, "id", "avatar_iv")), ImageView.class, "com.byted.broadcast.lite");
        this.b = (ImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.honor_iv, "id", "honor_iv")), ImageView.class, "com.byted.broadcast.lite");
        this.c = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.user_name_tv, "id", "user_name_tv")), TextView.class, "com.byted.broadcast.lite");
        this.d = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.description_tv, "id", "description_tv")), TextView.class, "com.byted.broadcast.lite");
        this.e = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.iv_avatar_border, "id", "iv_avatar_border")), HSImageView.class, "com.byted.broadcast.lite");
    }

    public void onDetachedFromWindow() {
        c();
        super.onDetachedFromWindow();
    }

    private int getLayoutResource() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_view_gift_user_info, "layout", "ttlive_view_gift_user_info");
    }

    public void setAvatarImage(ImageModel imageModel) {
        this.i.b = imageModel;
    }

    public void setHonorImage(ImageModel imageModel) {
        this.i.c = imageModel;
    }

    public void setAvatarBorder(ImageModel imageModel) {
        this.i.d = imageModel;
    }

    public void setUserNameText(String str) {
        a.a(this.i, (CharSequence) str);
    }

    public void setUserNameTextColor(int i) {
        this.c.setTextColor(i);
    }

    public void setDescriptionText(String str) {
        a.b(this.i, str);
    }

    public void setDisplayText(Spannable spannable) {
        a.a(this.i, (Spannable) ZeusTransformUtils.wrapperContextForParams(spannable, Spannable.class, "com.byted.broadcast.lite"));
    }

    public void setSpannable(Spannable spannable) {
        a.b(this.i, (Spannable) ZeusTransformUtils.wrapperContextForParams(spannable, Spannable.class, "com.byted.broadcast.lite"));
    }

    public void setBackgroundRes(int i) {
        this.i.i = i;
    }

    public void setDescriptionTextColor(int i) {
        this.d.setTextColor(i);
    }

    public String getUserId() {
        return this.k;
    }

    public void setUserId(String str) {
        this.i.h = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void a(long j) {
        final int i;
        if (ViewCompat.isAttachedToWindow(this)) {
            boolean z = false;
            if (this.d.getLayout() != null) {
                i = ((int) this.d.getLayout().getLineWidth(0)) - ((this.d.getWidth() - this.d.getCompoundPaddingRight()) - this.d.getCompoundPaddingLeft());
                if (i > 0) {
                    z = true;
                }
            } else {
                i = 0;
            }
            if (z) {
                this.d.postDelayed(new Runnable() { // from class: com.bytedance.android.livesdk.gift.platform.core.ui.-$$Lambda$GiftUserInfoView$hKCk-aYIoWOKPJ_WnQADmAkThBQ
                    @Override // java.lang.Runnable
                    public final void run() {
                        GiftUserInfoView.this.a(i);
                    }
                }, j);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(int i) {
        if (this.d.getScrollX() != 0 && com.bytedance.android.live.uikit.c.b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            i = this.d.getScrollX() - i;
        }
        ObjectAnimator duration = ObjectAnimator.ofInt(this.d, "scrollX", i).setDuration(2000L);
        this.f = duration;
        duration.setInterpolator(new LinearInterpolator());
        this.f.start();
    }

    private void c() {
        this.a.setImageDrawable(null);
        this.b.setImageDrawable(null);
        this.c.setText((CharSequence) null);
        this.d.setText((CharSequence) null);
        this.e.setImageDrawable((Drawable) null);
        ObjectAnimator objectAnimator = this.f;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            this.f.cancel();
        }
        AnimatorSet animatorSet = this.g;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.g.cancel();
        }
        AnimatorSet animatorSet2 = this.h;
        if (animatorSet2 != null) {
            animatorSet2.removeAllListeners();
            this.h.cancel();
        }
        this.j.a();
        this.i.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a() {
        if (ViewCompat.isAttachedToWindow(this)) {
            if (this.g == null) {
                AnimatorSet a2 = com.bytedance.android.livesdk.gift.platform.business.effect.c.a.a(this);
                this.g = a2;
                a2.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.gift.platform.core.ui.GiftUserInfoView.1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                        GiftUserInfoView.this.setVisibility(0);
                        GiftUserInfoView.this.d();
                        GiftUserInfoView.this.post(new Runnable() { // from class: com.bytedance.android.livesdk.gift.platform.core.ui.GiftUserInfoView.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                GiftUserInfoView.this.a(160L);
                            }
                        });
                    }
                });
            }
            if (this.g.isRunning()) {
                return;
            }
            this.j.a(this.g);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void b() {
        if (ViewCompat.isAttachedToWindow(this)) {
            if (this.h == null) {
                AnimatorSet b = com.bytedance.android.livesdk.gift.platform.business.effect.c.a.b(this);
                this.h = b;
                b.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.gift.platform.core.ui.GiftUserInfoView.2
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        GiftUserInfoView.this.setVisibility(4);
                    }
                });
            }
            if (this.h.isRunning()) {
                return;
            }
            this.j.a(this.h);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void d() {
        a aVar;
        if (!ViewCompat.isAttachedToWindow(this) || (aVar = this.i) == null) {
            return;
        }
        if (aVar.b != null) {
            l.b(this.a, this.i.b, ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_withdraw_default_avatar, "drawable", "ttlive_ic_withdraw_default_avatar"));
        }
        if (this.i.d == null || !((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GIFT_SHOW_AVATAR_BORDER, true), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            this.e.setVisibility(4);
        } else {
            this.e.setVisibility(0);
            l.a((ImageView) this.e, this.i.d);
        }
        if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GIFT_SHOW_HONOR_ICON, true), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && this.i.c != null) {
            l.b(this.b, this.i.c);
        }
        this.c.setText(this.i.g);
        if (this.i.f != null) {
            this.d.setText(this.i.f);
        } else {
            this.d.setText(this.i.e);
        }
        setBackgroundResource(this.i.i);
        this.k = this.i.h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public class a {
        private ImageModel b;
        private ImageModel c;
        private ImageModel d;
        private CharSequence e;
        private Spannable f;
        private CharSequence g;
        private String h;
        private int i;

        private a() {
            this.i = ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_gift_user_info, "drawable", "ttlive_bg_gift_user_info");
        }

        static /* synthetic */ Spannable a(a aVar, Spannable spannable) {
            Spannable spannable2 = (Spannable) ZeusTransformUtils.wrapperContextForParams(spannable, Spannable.class, "com.byted.broadcast.lite");
            aVar.f = spannable2;
            return spannable2;
        }

        static /* synthetic */ CharSequence a(a aVar, CharSequence charSequence) {
            CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite");
            aVar.g = charSequence2;
            return charSequence2;
        }

        static /* synthetic */ CharSequence b(a aVar, CharSequence charSequence) {
            CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite");
            aVar.e = charSequence2;
            return charSequence2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a() {
            this.b = null;
            this.c = null;
            this.d = null;
            this.e = null;
            this.g = null;
            this.h = "";
            this.i = ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_gift_user_info, "drawable", "ttlive_bg_gift_user_info");
        }
    }
}

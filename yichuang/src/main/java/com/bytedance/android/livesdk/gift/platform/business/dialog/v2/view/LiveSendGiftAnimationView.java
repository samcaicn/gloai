package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Spannable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.x;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveSendGiftAnimationView extends FrameLayout {
    public final float a;
    private Context b;
    private Pair<Float, Animator> c;
    private HSImageView d;
    private HSImageView e;
    private TextView f;
    private TextView g;
    private View h;
    private ViewGroup i;
    private boolean j;
    private AnimatorSet k;
    private ImageModel l;
    private ObjectAnimator m;
    private ObjectAnimator n;
    private ObjectAnimator o;
    private ObjectAnimator p;
    private String q;
    private Bitmap r;
    private Spannable s;

    public LiveSendGiftAnimationView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LiveSendGiftAnimationView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            r2.<init>(r3, r4, r5)
            android.content.Context r4 = r2.getContext()
            android.content.Context r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r4, r1)
            java.lang.Class<android.content.Context> r5 = android.content.Context.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r1)
            android.content.Context r4 = (android.content.Context) r4
            r5 = 1123024896(0x42f00000, float:120.0)
            float r4 = com.bytedance.common.utility.UIUtils.dip2Px(r4, r5)
            r2.a = r4
            r4 = 0
            r2.j = r4
            java.lang.String r4 = ""
            r2.q = r4
            r4 = 0
            r2.r = r4
            r2.s = r4
            android.content.Context r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r3, r1)
            r2.b = r3
            r2.d()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.LiveSendGiftAnimationView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public HSImageView getGiftImage() {
        return this.e;
    }

    private void d() {
        if (((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.TTLIVE_CHOOSE_GIFT_AREA.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            ZeusTransformUtils.inflate(this.b, ZeusTransformUtils.mapRes(R.layout.ttlive_base_send_gift_animation_view_v2, "layout", "ttlive_base_send_gift_animation_view_v2"), this, "com.byted.broadcast.lite");
        } else {
            ZeusTransformUtils.inflate(this.b, ZeusTransformUtils.mapRes(R.layout.ttlive_base_send_gift_animation_view, "layout", "ttlive_base_send_gift_animation_view"), this, "com.byted.broadcast.lite");
        }
        this.e = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.gift_image, "id", "gift_image")), HSImageView.class, "com.byted.broadcast.lite");
        this.d = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.new_gift_image, "id", "new_gift_image")), HSImageView.class, "com.byted.broadcast.lite");
        this.f = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.diamond, "id", "diamond")), TextView.class, "com.byted.broadcast.lite");
        this.g = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.send, "id", "send")), TextView.class, "com.byted.broadcast.lite");
        this.h = findViewById(ZeusTransformUtils.mapRes(R.id.bottom_container, "id", "bottom_container"));
        this.i = (ViewGroup) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.root_view, "id", "root_view")), ViewGroup.class, "com.byted.broadcast.lite");
        this.d.setVisibility(8);
    }

    public void a(ImageModel imageModel, String str, int i, String str2, boolean z) {
        Bitmap bitmap = this.r;
        if (bitmap == null) {
            x.b(this.e, imageModel, an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_panel_icon_size, "dimen", "ttlive_gift_panel_icon_size")), an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_panel_icon_size, "dimen", "ttlive_gift_panel_icon_size")));
        } else {
            this.e.setImageBitmap(bitmap);
        }
        this.l = imageModel;
        this.f.setText(str);
        this.f.setTextColor(i);
        this.g.setText(str2);
        if (z) {
            this.g.setText(ZeusTransformUtils.mapRes(R.string.ttlive_giving, "string", "ttlive_giving"));
            this.g.setTextColor(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_colorffffff_57, "color", "ttlive_colorffffff_57")));
            this.h.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_base_gift_selected_bottom_lock_bg, "drawable", "ttlive_base_gift_selected_bottom_lock_bg"));
        } else if (this.j) {
            this.g.setText(ZeusTransformUtils.mapRes(R.string.ttlive_send_single, "string", "ttlive_send_single"));
            this.g.setTextColor(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.white, "color", "white")));
            this.h.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_base_gift_group_selected_bottom_bg, "drawable", "ttlive_base_gift_group_selected_bottom_bg"));
        } else {
            this.g.setText(ZeusTransformUtils.mapRes(R.string.ttlive_giving, "string", "ttlive_giving"));
            this.g.setTextColor(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.white, "color", "white")));
            this.h.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_base_gift_selected_bottom_bg, "drawable", "ttlive_base_gift_selected_bottom_bg"));
        }
        if (!TextUtils.isEmpty(this.q)) {
            this.g.setText(this.q);
        }
        Spannable spannable = this.s;
        if (spannable != null) {
            this.g.setText(spannable);
        }
    }

    public void a(String str) {
        this.f.setText(str);
    }

    public void setPanelBackground(Drawable drawable) {
        ViewGroup viewGroup;
        if (drawable == null || (viewGroup = this.i) == null) {
            return;
        }
        viewGroup.setBackground(drawable);
    }

    public void setSendText(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.q = str;
        this.g.setText(str);
    }

    public void setSendText(Spannable spannable) {
        Spannable spannable2 = (Spannable) ZeusTransformUtils.wrapperContextForParams(spannable, Spannable.class, "com.byted.broadcast.lite");
        if (spannable2 == null || spannable2.length() <= 0) {
            return;
        }
        this.s = spannable2;
        this.g.setText(spannable2);
    }

    public void a(ImageModel imageModel, boolean z) {
        if (z) {
            e();
        } else {
            f();
        }
        x.b(this.d, this.l, an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_panel_icon_size, "dimen", "ttlive_gift_panel_icon_size")), an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_panel_icon_size, "dimen", "ttlive_gift_panel_icon_size")));
        x.b(this.e, imageModel, an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_panel_icon_size, "dimen", "ttlive_gift_panel_icon_size")), an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_panel_icon_size, "dimen", "ttlive_gift_panel_icon_size")));
        this.d.setVisibility(0);
        this.e.setVisibility(0);
        if (z) {
            this.m.start();
            this.n.start();
        } else {
            this.o.start();
            this.p.start();
        }
        this.l = imageModel;
    }

    public void a(ImageModel imageModel, Bitmap bitmap, boolean z, boolean z2) {
        if (z2) {
            if (z) {
                e();
            } else {
                f();
            }
            Bitmap bitmap2 = this.r;
            if (bitmap2 == null) {
                com.bytedance.android.livesdk.chatroom.utils.l.a(this.d, imageModel);
            } else {
                this.d.setImageBitmap(bitmap2);
            }
            if (bitmap == null) {
                com.bytedance.android.livesdk.chatroom.utils.l.a(this.e, imageModel);
            } else {
                this.e.setImageBitmap(bitmap);
            }
            this.d.setVisibility(0);
            this.e.setVisibility(0);
            if (z) {
                this.m.start();
                this.n.start();
            } else {
                this.o.start();
                this.p.start();
            }
        } else {
            this.e.setImageBitmap(bitmap);
        }
        this.r = bitmap;
    }

    private void e() {
        this.m = ObjectAnimator.ofFloat(this.e, "translationX", -this.a, 0.0f);
        this.n = ObjectAnimator.ofFloat(this.d, "translationX", 0.0f, this.a);
        this.m.setInterpolator(PathInterpolatorCompat.create(0.66f, 0.0f, 0.34f, 1.0f));
        this.n.setInterpolator(PathInterpolatorCompat.create(0.66f, 0.0f, 0.34f, 1.0f));
        this.m.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.LiveSendGiftAnimationView.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float width = ((LiveSendGiftAnimationView.this.h.getWidth() - LiveSendGiftAnimationView.this.e.getWidth()) / 2.0f) + LiveSendGiftAnimationView.this.e.getWidth();
                float floatValue = ((Float) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Float.class, "com.byted.broadcast.lite")).floatValue();
                float width2 = floatValue < (-width) ? LiveSendGiftAnimationView.this.e.getWidth() : LiveSendGiftAnimationView.this.e.getWidth() - (floatValue + width);
                if (Build.VERSION.SDK_INT >= 18) {
                    LiveSendGiftAnimationView.this.e.setClipBounds(new Rect((int) width2, 0, LiveSendGiftAnimationView.this.e.getWidth(), LiveSendGiftAnimationView.this.e.getHeight()));
                }
            }
        });
        this.n.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.LiveSendGiftAnimationView.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float width = (LiveSendGiftAnimationView.this.h.getWidth() - LiveSendGiftAnimationView.this.d.getWidth()) / 2.0f;
                float floatValue = ((Float) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Float.class, "com.byted.broadcast.lite")).floatValue();
                float width2 = floatValue < width ? LiveSendGiftAnimationView.this.d.getWidth() : LiveSendGiftAnimationView.this.d.getWidth() - (floatValue - width);
                if (Build.VERSION.SDK_INT >= 18) {
                    LiveSendGiftAnimationView.this.d.setClipBounds(new Rect(0, 0, (int) width2, LiveSendGiftAnimationView.this.e.getHeight()));
                }
            }
        });
        this.m.setDuration(200L);
        this.n.setDuration(200L);
        this.n.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.LiveSendGiftAnimationView.3
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                LiveSendGiftAnimationView.this.d.setVisibility(0);
                LiveSendGiftAnimationView.this.e.setVisibility(0);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                LiveSendGiftAnimationView.this.d.setVisibility(8);
            }
        });
    }

    private void f() {
        this.o = ObjectAnimator.ofFloat(this.e, "translationX", this.a, 0.0f);
        this.p = ObjectAnimator.ofFloat(this.d, "translationX", 0.0f, -this.a);
        this.o.setInterpolator(PathInterpolatorCompat.create(0.66f, 0.0f, 0.34f, 1.0f));
        this.p.setInterpolator(PathInterpolatorCompat.create(0.66f, 0.0f, 0.34f, 1.0f));
        this.o.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.LiveSendGiftAnimationView.4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float width = ((LiveSendGiftAnimationView.this.h.getWidth() - LiveSendGiftAnimationView.this.e.getWidth()) / 2.0f) + LiveSendGiftAnimationView.this.e.getWidth();
                float floatValue = ((Float) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Float.class, "com.byted.broadcast.lite")).floatValue();
                float f = floatValue > width ? 0.0f : width - floatValue;
                if (Build.VERSION.SDK_INT >= 18) {
                    LiveSendGiftAnimationView.this.e.setClipBounds(new Rect(0, 0, (int) f, LiveSendGiftAnimationView.this.e.getHeight()));
                }
            }
        });
        this.p.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.LiveSendGiftAnimationView.5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Float.class, "com.byted.broadcast.lite")).floatValue();
                float f = -((LiveSendGiftAnimationView.this.h.getWidth() - LiveSendGiftAnimationView.this.d.getWidth()) / 2.0f);
                float f2 = floatValue > f ? 0.0f : f - floatValue;
                if (Build.VERSION.SDK_INT >= 18) {
                    LiveSendGiftAnimationView.this.d.setClipBounds(new Rect((int) f2, 0, LiveSendGiftAnimationView.this.e.getWidth(), LiveSendGiftAnimationView.this.e.getHeight()));
                }
            }
        });
        this.o.setDuration(200L);
        this.p.setDuration(200L);
        this.p.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.LiveSendGiftAnimationView.6
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                LiveSendGiftAnimationView.this.d.setVisibility(0);
                LiveSendGiftAnimationView.this.e.setVisibility(0);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                LiveSendGiftAnimationView.this.d.setVisibility(8);
            }
        });
    }

    public void a(float f) {
        Pair<Float, Animator> pair = this.c;
        if (pair == null || pair.second == null || this.c.first == null || ((Float) ZeusTransformUtils.preCheckCast(this.c.first, Float.class, "com.byted.broadcast.lite")).floatValue() != f) {
            Pair<Float, Animator> pair2 = new Pair<>(Float.valueOf(f), ObjectAnimator.ofPropertyValuesHolder(this, PropertyValuesHolder.ofFloat("scaleX", 1.0f, f, 1.0f), PropertyValuesHolder.ofFloat("scaleY", 1.0f, f, 1.0f)));
            this.c = pair2;
            ((Animator) ZeusTransformUtils.preCheckCast(pair2.second, Animator.class, "com.byted.broadcast.lite")).setDuration(200L);
            ((Animator) ZeusTransformUtils.preCheckCast(this.c.second, Animator.class, "com.byted.broadcast.lite")).setInterpolator(PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f));
        }
        ((Animator) ZeusTransformUtils.preCheckCast(this.c.second, Animator.class, "com.byted.broadcast.lite")).start();
    }

    public void a(float f, Animator.AnimatorListener animatorListener) {
        Animator.AnimatorListener animatorListener2 = (Animator.AnimatorListener) ZeusTransformUtils.wrapperContextForParams(animatorListener, Animator.AnimatorListener.class, "com.byted.broadcast.lite");
        Pair<Float, Animator> pair = this.c;
        if (pair == null || pair.second == null || this.c.first == null || ((Float) ZeusTransformUtils.preCheckCast(this.c.first, Float.class, "com.byted.broadcast.lite")).floatValue() != f) {
            PropertyValuesHolder ofFloat = PropertyValuesHolder.ofFloat("scaleX", 1.0f, f, 1.0f);
            PropertyValuesHolder ofFloat2 = PropertyValuesHolder.ofFloat("scaleY", 1.0f, f, 1.0f);
            Interpolator create = PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f);
            Pair<Float, Animator> pair2 = new Pair<>(Float.valueOf(f), ObjectAnimator.ofPropertyValuesHolder(this, ofFloat, ofFloat2));
            this.c = pair2;
            ((Animator) ZeusTransformUtils.preCheckCast(pair2.second, Animator.class, "com.byted.broadcast.lite")).setInterpolator(create);
            ((Animator) ZeusTransformUtils.preCheckCast(this.c.second, Animator.class, "com.byted.broadcast.lite")).setDuration(200L);
        }
        ((Animator) ZeusTransformUtils.preCheckCast(this.c.second, Animator.class, "com.byted.broadcast.lite")).addListener(animatorListener2);
        ((Animator) ZeusTransformUtils.preCheckCast(this.c.second, Animator.class, "com.byted.broadcast.lite")).start();
    }

    public void a() {
        float a = an.a(10.0f);
        float a2 = an.a(5.0f);
        float f = -a;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.e, "translationY", 0.0f, f);
        ofFloat.setInterpolator(PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f));
        ofFloat.setDuration(200L);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.e, "translationY", f, 0.0f);
        ofFloat2.setInterpolator(PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f));
        ofFloat.setDuration(150L);
        float f2 = -a2;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.e, "translationY", 0.0f, f2);
        ofFloat3.setInterpolator(PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f));
        ofFloat3.setDuration(150L);
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.e, "translationY", f2, 0.0f);
        ofFloat4.setInterpolator(PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f));
        ofFloat3.setDuration(150L);
        AnimatorSet animatorSet = new AnimatorSet();
        this.k = animatorSet;
        animatorSet.playSequentially(ofFloat, ofFloat2, ofFloat3, ofFloat4);
        this.k.start();
    }

    public boolean b() {
        return this.j;
    }

    public void a(boolean z, boolean z2) {
        this.j = z;
        if (z2) {
            this.g.setText(ZeusTransformUtils.mapRes(R.string.ttlive_giving, "string", "ttlive_giving"));
            this.h.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_base_gift_selected_bottom_lock_bg, "drawable", "ttlive_base_gift_selected_bottom_lock_bg"));
        } else if (z) {
            this.g.setText(ZeusTransformUtils.mapRes(R.string.ttlive_send_single, "string", "ttlive_send_single"));
            this.h.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_base_gift_group_selected_bottom_bg, "drawable", "ttlive_base_gift_group_selected_bottom_bg"));
        } else {
            this.g.setText(ZeusTransformUtils.mapRes(R.string.ttlive_giving, "string", "ttlive_giving"));
            this.h.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_base_gift_selected_bottom_bg, "drawable", "ttlive_base_gift_selected_bottom_bg"));
        }
        if (!TextUtils.isEmpty(this.q)) {
            this.g.setText(this.q);
        }
        Spannable spannable = this.s;
        if (spannable != null) {
            this.g.setText(spannable);
        }
    }

    public void c() {
        AnimatorSet animatorSet = this.k;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }
}

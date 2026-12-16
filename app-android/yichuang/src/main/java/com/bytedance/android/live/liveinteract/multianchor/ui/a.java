package com.bytedance.android.live.liveinteract.multianchor.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.chatroom.utils.l;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: AnchorLinkRandomItemView.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a extends FrameLayout {
    private View a;
    private View b;
    private ImageView c;
    private Animation d;
    private Animation e;

    public a(Context context) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
        b();
    }

    private void b() {
        ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_item_pk_random_dialog, "layout", "ttlive_item_pk_random_dialog"), this, "com.byted.broadcast.lite");
        this.a = findViewById(ZeusTransformUtils.mapRes(R.id.anim1, "id", "anim1"));
        this.b = findViewById(ZeusTransformUtils.mapRes(R.id.anim2, "id", "anim2"));
        this.c = (ImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.head, "id", "head")), ImageView.class, "com.byted.broadcast.lite");
        Animation loadAnimation = AnimationUtils.loadAnimation((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.anim.ttlive_pk_random_pk_avatar, "anim", "ttlive_pk_random_pk_avatar"));
        this.d = loadAnimation;
        loadAnimation.setDuration(1300L);
        this.d.setRepeatCount(1);
        this.d.setInterpolator(new LinearInterpolator());
        this.d.setAnimationListener(new Animation.AnimationListener() { // from class: com.bytedance.android.live.liveinteract.multianchor.ui.a.1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                UIUtils.setViewVisibility(a.this.a, 4);
            }
        });
        Animation loadAnimation2 = AnimationUtils.loadAnimation((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.anim.ttlive_pk_random_pk_avatar, "anim", "ttlive_pk_random_pk_avatar"));
        this.e = loadAnimation2;
        loadAnimation2.setDuration(1300L);
        this.e.setStartOffset(700L);
        this.d.setRepeatCount(1);
        this.e.setInterpolator(new LinearInterpolator());
        this.e.setAnimationListener(new Animation.AnimationListener() { // from class: com.bytedance.android.live.liveinteract.multianchor.ui.a.2
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                UIUtils.setViewVisibility(a.this.b, 4);
            }
        });
    }

    public void a(ImageModel imageModel) {
        l.b(this.c, imageModel);
    }

    public void a() {
        View view = this.a;
        if (view != null) {
            UIUtils.setViewVisibility(view, 0);
            this.a.startAnimation(this.d);
            UIUtils.setViewVisibility(this.b, 0);
            this.b.startAnimation(this.e);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Animation animation = this.d;
        if (animation != null) {
            animation.cancel();
        }
        Animation animation2 = this.e;
        if (animation2 != null) {
            animation2.cancel();
        }
    }
}

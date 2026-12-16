package com.bytedance.android.livesdk.chatroom.ui;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.widget.HSImageView;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LoadingAnimView extends FrameLayout {
    private HSImageView a;
    private HSImageView b;
    private TextView c;
    private Animatable d;
    private Animatable e;
    private String f;
    private String g;
    private Drawable h;
    private Drawable i;
    private int j;
    private boolean k;

    static /* synthetic */ Animatable a(LoadingAnimView loadingAnimView, Animatable animatable) {
        Animatable animatable2 = (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, "com.byted.broadcast.lite");
        loadingAnimView.d = animatable2;
        return animatable2;
    }

    static /* synthetic */ Animatable b(LoadingAnimView loadingAnimView, Animatable animatable) {
        Animatable animatable2 = (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, "com.byted.broadcast.lite");
        loadingAnimView.e = animatable2;
        return animatable2;
    }

    public LoadingAnimView(Context context, AttributeSet attributeSet) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"));
        this.f = "asset://com.ss.android.ies.live.sdk/ttlive_ic_loading_center.webp";
        this.g = "asset://com.ss.android.ies.live.sdk/ttlive_ic_loading_point.webp";
        this.j = -1;
        this.k = false;
        b();
    }

    private void b() {
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_loading_animation, "layout", "ttlive_view_loading_animation"), this, true, "com.byted.broadcast.lite");
        this.c = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.loading_text_view, "id", "loading_text_view")), TextView.class, "com.byted.broadcast.lite");
        this.a = (HSImageView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.loading_anim_view, "id", "loading_anim_view")), HSImageView.class, "com.byted.broadcast.lite");
        this.a.setController(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().a(this.f).a(new com.facebook.drawee.b.c() { // from class: com.bytedance.android.livesdk.chatroom.ui.LoadingAnimView.1
            public void onFinalImageSet(String str, Object obj, Animatable animatable) {
                Animatable animatable2 = (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, "com.byted.broadcast.lite");
                super.onFinalImageSet(str, obj, animatable2);
                LoadingAnimView.a(LoadingAnimView.this, animatable2);
                if (ZeusTransformUtils.instanceOf(animatable2, Drawable.class)) {
                    LoadingAnimView.this.h = (Drawable) ZeusTransformUtils.preCheckCast(animatable2, Drawable.class, "com.byted.broadcast.lite");
                }
                LoadingAnimView.this.c();
            }
        }), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).j());
        this.b = (HSImageView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.loading_ellipsis_view, "id", "loading_ellipsis_view")), HSImageView.class, "com.byted.broadcast.lite");
        this.b.setController(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().a(this.g).a(new com.facebook.drawee.b.c() { // from class: com.bytedance.android.livesdk.chatroom.ui.LoadingAnimView.2
            public void onFinalImageSet(String str, Object obj, Animatable animatable) {
                Animatable animatable2 = (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, "com.byted.broadcast.lite");
                super.onFinalImageSet(str, obj, animatable2);
                LoadingAnimView.b(LoadingAnimView.this, animatable2);
                if (ZeusTransformUtils.instanceOf(animatable2, Drawable.class)) {
                    LoadingAnimView.this.i = (Drawable) ZeusTransformUtils.preCheckCast(animatable2, Drawable.class, "com.byted.broadcast.lite");
                }
                LoadingAnimView.this.c();
            }
        }), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        a(this.j);
        if (this.k) {
            d();
        } else {
            e();
        }
    }

    private void d() {
        Animatable animatable = this.d;
        if (animatable != null && !animatable.isRunning()) {
            this.d.start();
            this.c.setVisibility(0);
        }
        Animatable animatable2 = this.e;
        if (animatable2 == null || animatable2.isRunning()) {
            return;
        }
        this.e.start();
        this.c.setVisibility(0);
    }

    public void a() {
        this.k = false;
        e();
    }

    private void e() {
        Animatable animatable = this.d;
        if (animatable != null && animatable.isRunning()) {
            this.d.stop();
        }
        Animatable animatable2 = this.e;
        if (animatable2 == null || !animatable2.isRunning()) {
            return;
        }
        this.e.stop();
    }

    public void setColor(int i) {
        if (i == 0) {
            return;
        }
        this.j = i;
        a(i);
    }

    private void a(int i) {
        Drawable drawable = this.h;
        if (drawable != null) {
            drawable.setColorFilter(i, PorterDuff.Mode.SRC_ATOP);
        }
        Drawable drawable2 = this.i;
        if (drawable2 != null) {
            drawable2.setColorFilter(i, PorterDuff.Mode.SRC_ATOP);
        }
        TextView textView = this.c;
        if (textView != null) {
            textView.setTextColor(i);
        }
    }
}

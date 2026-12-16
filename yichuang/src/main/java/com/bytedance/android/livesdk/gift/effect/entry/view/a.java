package com.bytedance.android.livesdk.gift.effect.entry.view;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Build;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.x;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.textmessage.e;
import com.bytedance.android.livesdk.chatroom.utils.l;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: BaseEnterSpecialView.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a extends ConstraintLayout {
    private HSImageView a;
    private HSImageView b;
    private TextView c;
    private HSImageView d;
    private BaseLightView e;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public a(android.content.Context r3) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            r2.<init>(r3)
            int r0 = r2.getLayoutResource()
            inflate(r3, r0, r2)
            r2.d()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.effect.entry.view.a.<init>(android.content.Context):void");
    }

    private int getLayoutResource() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_view_user_enter_bg, "layout", "ttlive_view_user_enter_bg");
    }

    private void d() {
        this.a = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.avatar_icon, "id", "avatar_icon")), HSImageView.class, "com.byted.broadcast.lite");
        this.b = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.honor_icon, "id", "honor_icon")), HSImageView.class, "com.byted.broadcast.lite");
        this.c = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.description_tv, "id", "description_tv")), TextView.class, "com.byted.broadcast.lite");
        this.d = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.anim_icon, "id", "anim_icon")), HSImageView.class, "com.byted.broadcast.lite");
        this.e = (BaseLightView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.base_light_view, "id", "base_light_view")), BaseLightView.class, "com.byted.broadcast.lite");
        if (!com.bytedance.android.live.uikit.c.b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) && Build.VERSION.SDK_INT >= 17) {
            this.c.setTextDirection(3);
        }
        this.d.setVisibility(4);
    }

    public void a(com.bytedance.android.livesdk.gift.effect.entry.e.a aVar, e.a aVar2) {
        if (aVar.d() != null) {
            l.b(this.a, aVar.d(), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_default_head_small, "drawable", "ttlive_ic_default_head_small"));
        }
        if (aVar.e() != null) {
            x.b(this.b, aVar.e());
        } else {
            this.b.setVisibility(8);
        }
        if (aVar.k() != null) {
            if (aVar.k().d() != null) {
                this.c.setText(e.a(aVar.k().d().getDefaultPattern(), aVar.k().d(), aVar2).a().toString());
            }
            if (!aVar.n() && aVar.k().c() != null) {
                x.b(this.d, aVar.k().c());
            } else {
                this.d.setVisibility(8);
            }
        }
    }

    public void a() {
        final int i;
        boolean z = false;
        if (this.c.getLayout() != null) {
            i = ((int) this.c.getLayout().getLineWidth(0)) - ((this.c.getWidth() - this.c.getCompoundPaddingRight()) - this.c.getCompoundPaddingLeft());
            if (i > 0) {
                z = true;
            }
        } else {
            i = 0;
        }
        if (z) {
            this.c.post(new Runnable() { // from class: com.bytedance.android.livesdk.gift.effect.entry.view.-$$Lambda$a$1trDx80eBby44o8IP8uPrw18brA
                @Override // java.lang.Runnable
                public final void run() {
                    a.this.a(i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(int i) {
        if (this.c.getScrollX() != 0 && com.bytedance.android.live.uikit.c.b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            i = this.c.getScrollX() - i;
        }
        ObjectAnimator duration = ObjectAnimator.ofInt(this.c, "scrollX", i).setDuration(1200L);
        duration.setInterpolator(new LinearInterpolator());
        duration.start();
    }

    public void b() {
        this.e.a();
    }

    public void c() {
        this.d.setVisibility(0);
        ObjectAnimator.ofFloat(this.d, "alpha", 0.0f, 1.0f).setDuration(334L).start();
    }
}

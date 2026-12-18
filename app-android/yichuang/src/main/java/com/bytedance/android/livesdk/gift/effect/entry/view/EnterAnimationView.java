package com.bytedance.android.livesdk.gift.effect.entry.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.live.gift.f;
import com.bytedance.android.livesdk.message.model.ci;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class EnterAnimationView extends FrameLayout {
    private com.bytedance.android.livesdk.gift.effect.entry.c.a a;
    private com.bytedance.android.livesdk.gift.effect.entry.a.c b;
    private boolean c;
    private com.bytedance.ies.sdk.widgets.a d;

    public EnterAnimationView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public EnterAnimationView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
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
            r4 = 1
            r2.c = r4
            r2.a(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.effect.entry.view.EnterAnimationView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public void setDataCenter(com.bytedance.ies.sdk.widgets.a aVar) {
        this.d = aVar;
        com.bytedance.android.livesdk.gift.effect.entry.c.a aVar2 = this.a;
        if (aVar2 != null) {
            aVar2.a(aVar);
        }
    }

    private void a(Context context) {
        this.a = new com.bytedance.android.livesdk.gift.effect.entry.c.a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), this);
        this.b = new com.bytedance.android.livesdk.gift.effect.entry.a.c();
    }

    public void setUserEventListener(f fVar) {
        f fVar2 = (f) ZeusTransformUtils.wrapperContextForParams(fVar, glide.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.gift.effect.entry.c.a aVar = this.a;
        if (aVar != null) {
            aVar.a(fVar2);
        }
    }

    public void setChildMarginBottom(int i) {
        com.bytedance.android.livesdk.gift.effect.entry.c.a aVar = this.a;
        if (aVar != null) {
            aVar.a(i);
        }
    }

    public void a(com.bytedance.android.livesdk.gift.effect.entry.e.a aVar) {
        if (this.c) {
            if (aVar.k() == null && aVar.i() == -1) {
                return;
            }
            this.a.a(aVar);
        }
    }

    public void a(ci ciVar) {
        com.bytedance.android.livesdk.gift.effect.entry.e.b a = com.bytedance.android.livesdk.gift.effect.entry.a.a.a(ciVar);
        if (this.c) {
            this.a.a(a);
        }
    }

    public void a() {
        com.bytedance.android.livesdk.gift.effect.entry.c.a aVar = this.a;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        this.c = i == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b();
    }

    public void b() {
        this.a.c();
    }
}

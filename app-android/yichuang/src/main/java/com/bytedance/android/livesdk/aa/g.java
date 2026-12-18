package com.bytedance.android.livesdk.aa;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.livesdk.aa.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: VerticalOverScrollBounceEffectDecorator.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class g extends e {

    /* compiled from: VerticalOverScrollBounceEffectDecorator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    protected static class b extends e.AbstractC0033e {
        @Override // com.bytedance.android.livesdk.aa.e.AbstractC0033e
        public boolean a(View view, MotionEvent motionEvent) {
            if (motionEvent.getHistorySize() == 0) {
                return false;
            }
            float y = motionEvent.getY(0) - motionEvent.getHistoricalY(0, 0);
            if (Math.abs(motionEvent.getX(0) - motionEvent.getHistoricalX(0, 0)) > Math.abs(y)) {
                return false;
            }
            this.a = view.getTranslationY();
            this.b = y;
            this.c = this.b > 0.0f;
            return true;
        }
    }

    /* compiled from: VerticalOverScrollBounceEffectDecorator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    protected static class a extends e.a {
        public a() {
            this.a = View.TRANSLATION_Y;
        }

        @Override // com.bytedance.android.livesdk.aa.e.a
        public void a(View view) {
            this.b = view.getTranslationY();
            this.c = view.getHeight();
        }
    }

    public g(com.bytedance.android.livesdk.aa.a_.a aVar, View view, View view2) {
        this((com.bytedance.android.livesdk.aa.a_.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.livesdk.aa.a_.a.class, "com.byted.broadcast.lite"), view, view2, 3.0f, 1.0f, -2.0f);
    }

    public g(com.bytedance.android.livesdk.aa.a_.a aVar, View view, View view2, float f, float f2, float f3) {
        super((com.bytedance.android.livesdk.aa.a_.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.livesdk.aa.a_.a.class, "com.byted.broadcast.lite"), view, view2, f3, f, f2);
    }

    @Override // com.bytedance.android.livesdk.aa.e
    public e.AbstractC0033e e() {
        return new b();
    }

    @Override // com.bytedance.android.livesdk.aa.e
    public e.a f() {
        return new a();
    }

    @Override // com.bytedance.android.livesdk.aa.e
    public void a(View view, float f) {
        view.setTranslationY(b(view, f));
    }

    @Override // com.bytedance.android.livesdk.aa.e
    public void a(View view, float f, MotionEvent motionEvent) {
        float b2 = b(view, f);
        view.setTranslationY(b2);
        motionEvent.offsetLocation(b2 - motionEvent.getY(0), 0.0f);
    }

    private float b(View view, float f) {
        if (f < 0.0f) {
            if (this.m == null) {
                return 0.0f;
            }
            float height = this.m.getHeight() - 5;
            if (Math.abs(f) > Math.abs(height)) {
                f = -height;
            }
            this.m.setTranslationY((view.getBottom() + f) - 5.0f);
        } else if (f > 0.0f) {
            if (this.l == null) {
                return 0.0f;
            }
            float height2 = this.l.getHeight() - 5;
            if (Math.abs(f) > Math.abs(height2)) {
                f = height2;
            }
            this.l.setTranslationY((f - this.l.getHeight()) + 5.0f);
        }
        return f;
    }
}

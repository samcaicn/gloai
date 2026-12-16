package com.bytedance.android.livesdk.chatroom.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LivingView extends FrameLayout {
    private static final int a = com.bytedance.android.live.core.utils.an.a(32.0f);
    private static final int b = com.bytedance.android.live.core.utils.an.a(40.0f);
    private static final int c = com.bytedance.android.live.core.utils.an.a(48.0f);
    private static final int d = com.bytedance.android.live.core.utils.an.a(56.0f);
    private static final int e = com.bytedance.android.live.core.utils.an.a(64.0f);
    private static final int f = com.bytedance.android.live.core.utils.an.a(68.0f);
    private static final int g = com.bytedance.android.live.core.utils.an.a(72.0f);
    private static final int h = com.bytedance.android.live.core.utils.an.a(80.0f);
    private static final int i = com.bytedance.android.live.core.utils.an.a(13.0f);
    private static final int j = com.bytedance.android.live.core.utils.an.a(33.0f);
    private static final int k = com.bytedance.android.live.core.utils.an.a(14.0f);
    private static final int l = com.bytedance.android.live.core.utils.an.a(50.0f);
    private static final int m = com.bytedance.android.live.core.utils.an.a(20.0f);
    private static final int n = com.bytedance.android.live.core.utils.an.a(49.5f);
    private static final int o = com.bytedance.android.live.core.utils.an.a(21.0f);
    private TextView p;
    private an q;

    public LivingView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), -1);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LivingView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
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
            r2.a(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.LivingView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private void a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.p = new TextView(context2);
        an anVar = new an(context2);
        this.q = anVar;
        addView(anVar);
        addView(this.p);
        this.p.setVisibility(8);
        this.q.setVisibility(8);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i2, int i3) {
        int i4;
        int i5;
        int i6;
        this.p.setTextColor(com.bytedance.android.live.core.utils.an.b(ZeusTransformUtils.mapRes(R.color.ttlive_hs_s13, "color", "ttlive_hs_s13")));
        this.p.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_profile_head_living, "drawable", "ttlive_bg_profile_head_living"));
        this.p.setText(ZeusTransformUtils.mapRes(R.string.ttlive_core_is_living_head, "string", "ttlive_core_is_living_head"));
        this.p.setGravity(17);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        int i7 = layoutParams.width;
        int i8 = layoutParams.height;
        float f2 = 10.0f;
        int i9 = 0;
        if (i7 == a) {
            int a2 = com.bytedance.android.live.core.utils.an.a(5.0f);
            i5 = a2;
            i9 = i7 - (a2 * 2);
            i4 = i;
            f2 = 8.0f;
        } else {
            if (i7 == b) {
                i9 = j;
                i4 = k;
                i6 = (i7 - i9) / 2;
            } else if (i7 == c) {
                int a3 = com.bytedance.android.live.core.utils.an.a(8.0f);
                i4 = (int) (com.bytedance.android.live.core.utils.an.a(6.0f) + com.bytedance.android.live.core.utils.an.b(10.0f));
                i9 = i7 - (a3 * 2);
                i5 = a3;
            } else if (i7 == d) {
                i9 = j;
                i4 = k;
                i6 = (i7 - i9) / 2;
            } else {
                if (i7 == f) {
                    i7 += com.bytedance.android.live.core.utils.an.a(8.0f);
                    i8 += com.bytedance.android.live.core.utils.an.a(8.0f);
                } else if (i7 == g) {
                    i9 = l;
                    i4 = m;
                    f2 = 12.0f;
                    i5 = (i7 - i9) / 2;
                } else if (i7 == h) {
                    i7 += com.bytedance.android.live.core.utils.an.a(8.0f);
                    i8 += com.bytedance.android.live.core.utils.an.a(8.0f);
                    f2 = 13.5f;
                    i9 = n;
                    i4 = o;
                    i5 = (i7 - i9) / 2;
                }
                i4 = 0;
                f2 = 0.0f;
                i5 = 0;
            }
            i5 = i6;
            f2 = 9.0f;
        }
        this.q.getLayoutParams().width = i7;
        this.q.getLayoutParams().height = i8;
        this.p.setTextSize(f2);
        this.p.getLayoutParams().width = i9;
        this.p.getLayoutParams().height = i4;
        if (ZeusTransformUtils.instanceOf(this.p.getLayoutParams(), FrameLayout.LayoutParams.class)) {
            ((FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(this.p.getLayoutParams(), FrameLayout.LayoutParams.class, "com.byted.broadcast.lite")).topMargin = i8 - i4;
            ((FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(this.p.getLayoutParams(), FrameLayout.LayoutParams.class, "com.byted.broadcast.lite")).leftMargin = i5;
            ((FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(this.p.getLayoutParams(), FrameLayout.LayoutParams.class, "com.byted.broadcast.lite")).rightMargin = i5;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i7, 1073741824), View.MeasureSpec.makeMeasureSpec(i8, 1073741824));
    }
}

package com.bytedance.android.livesdk.chatroom.view;

import android.view.View;
import android.widget.FrameLayout;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class MaxWidthSupportLayout extends FrameLayout {
    private static int a = 49;
    private int b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public MaxWidthSupportLayout(android.content.Context r3, android.util.AttributeSet r4) {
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
            android.content.Context r4 = r2.getContext()
            android.content.Context r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r4, r1)
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r0, r1)
            android.content.Context r4 = (android.content.Context) r4
            int r4 = com.bytedance.common.utility.UIUtils.getScreenWidth(r4)
            int r0 = com.bytedance.android.livesdk.chatroom.view.MaxWidthSupportLayout.a
            float r0 = (float) r0
            float r3 = com.bytedance.common.utility.UIUtils.dip2Px(r3, r0)
            int r3 = (int) r3
            int r4 = r4 - r3
            r2.b = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.view.MaxWidthSupportLayout.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    public void setMaxWidth(int i) {
        this.b = i;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        if (this.b > 0) {
            int mode = View.MeasureSpec.getMode(i);
            int size = View.MeasureSpec.getSize(i);
            int i3 = this.b;
            if (size > i3) {
                i = View.MeasureSpec.makeMeasureSpec(i3, mode);
            }
        }
        super.onMeasure(i, i2);
    }
}

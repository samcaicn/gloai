package com.bytedance.android.livesdk.feed.tab.c;

import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.view.ViewGroup;
import android.widget.CheckedTextView;
import android.widget.ImageView;
import android.widget.LinearLayout;

/* compiled from: TabCheckView.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a extends LinearLayout {
    CheckedTextView a;
    ImageView b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public a(android.content.Context r5) {
        /*
            r4 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            android.content.Context r5 = (android.content.Context) r5
            r4.<init>(r5)
            int r0 = com.byted.broadcast.lite.R.layout.ttlive_item_tab_check_view
            java.lang.String r2 = "layout"
            java.lang.String r3 = "ttlive_item_tab_check_view"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r2, r3)
            inflate(r5, r0, r4)
            int r5 = com.byted.broadcast.lite.R.id.ttlive_tab_text
            java.lang.String r0 = "id"
            java.lang.String r2 = "ttlive_tab_text"
            int r5 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r5, r0, r2)
            android.view.View r5 = r4.findViewById(r5)
            java.lang.Class<android.widget.CheckedTextView> r2 = android.widget.CheckedTextView.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r2, r1)
            android.widget.CheckedTextView r5 = (android.widget.CheckedTextView) r5
            r4.a = r5
            int r5 = com.byted.broadcast.lite.R.id.ttlive_tab_bottom_indicator
            java.lang.String r2 = "ttlive_tab_bottom_indicator"
            int r5 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r5, r0, r2)
            android.view.View r5 = r4.findViewById(r5)
            java.lang.Class<android.widget.ImageView> r0 = android.widget.ImageView.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r0, r1)
            android.widget.ImageView r5 = (android.widget.ImageView) r5
            r4.b = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.feed.tab.c.a.<init>(android.content.Context):void");
    }

    public void setChecked(boolean z) {
        this.a.setChecked(z);
        if (z) {
            this.a.setTypeface(Typeface.DEFAULT_BOLD);
            this.b.setVisibility(0);
        } else {
            this.a.setTypeface(Typeface.DEFAULT);
            this.b.setVisibility(8);
        }
    }

    public void setIndicatorWidth(int i) {
        ViewGroup.LayoutParams layoutParams = this.b.getLayoutParams();
        layoutParams.width = i;
        this.b.setLayoutParams(layoutParams);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.a.setTextColor(colorStateList);
    }

    public void a(int i, float f) {
        this.a.setTextSize(i, f);
    }

    public void setText(String str) {
        this.a.setText(str);
    }
}

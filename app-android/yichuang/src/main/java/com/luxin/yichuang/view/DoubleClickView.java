package com.luxin.yichuang.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import f.t.a.f;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class DoubleClickView extends RelativeLayout {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends f.r.a.f.a {
        public a(DoubleClickView doubleClickView) {
        }

        @Override // f.r.a.f.a
        public void a(View view) {
            f.b("v.getLeft" + view.getLeft());
            f.b("v.getTop" + view.getTop());
            f.b("v.getBottom" + view.getBottom());
            f.b("v.getRight" + view.getRight());
        }
    }

    public DoubleClickView(Context context) {
        this(context, null);
    }

    public final void a() {
        setOnClickListener(new a(this));
    }

    public DoubleClickView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DoubleClickView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a();
    }
}

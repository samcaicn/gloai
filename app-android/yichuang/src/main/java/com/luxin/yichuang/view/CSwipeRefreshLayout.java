package com.luxin.yichuang.view;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import androidx.core.content.res.ResourcesCompat;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class CSwipeRefreshLayout extends SwipeRefreshLayout {
    public CSwipeRefreshLayout(Context context) {
        super(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CSwipeRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setColorSchemeColors(new int[]{ResourcesCompat.getColor(getResources(), 2131099838, (Resources.Theme) null)});
    }
}

package com.bytedance.lynxuicomponent.ui.banner;

import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: CoverFlowTransformer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b implements ViewPager.PageTransformer {
    public void transformPage(View view, float f) {
        ViewPager viewPager = (ViewPager) ZeusTransformUtils.preCheckCast(view.getParent(), ViewPager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int left = (view.getLeft() - viewPager.getPaddingLeft()) - viewPager.getScrollX();
        int measuredWidth = (viewPager.getMeasuredWidth() - viewPager.getPaddingLeft()) - viewPager.getPaddingRight();
        float a = a((measuredWidth != 0 ? left / measuredWidth : 0.0f) * 9.0f, -9.0f, 9.0f);
        view.setCameraDistance(1280.0f);
        view.setRotationY(-a);
    }

    private static float a(float f, float f2, float f3) {
        return Math.min(f3, Math.max(f2, f));
    }
}

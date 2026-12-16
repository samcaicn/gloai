package com.bytedance.android.livesdk.aa.a;

import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;

/* compiled from: ViewPagerOverScrollDecorAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b implements ViewPager.OnPageChangeListener, a {
    protected final LiveVerticalViewPager a;
    protected int b;
    protected float c = 0.0f;

    public void onPageScrollStateChanged(int i) {
    }

    public void onPageSelected(int i) {
    }

    public b(LiveVerticalViewPager liveVerticalViewPager) {
        this.b = 0;
        this.a = liveVerticalViewPager;
        this.b = liveVerticalViewPager.getCurrentItem();
    }

    @Override // com.bytedance.android.livesdk.aa.a.a
    public View a() {
        return this.a;
    }

    @Override // com.bytedance.android.livesdk.aa.a.a
    public boolean b() {
        return this.b == 0 && this.c == 0.0f;
    }

    @Override // com.bytedance.android.livesdk.aa.a.a
    public boolean c() {
        return this.b == this.a.getAdapter().getCount() - 1 && this.c == 0.0f;
    }

    public void onPageScrolled(int i, float f, int i2) {
        this.b = i;
        this.c = f;
    }
}

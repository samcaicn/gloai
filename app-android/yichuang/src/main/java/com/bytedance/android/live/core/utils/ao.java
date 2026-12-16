package com.bytedance.android.live.core.utils;

import android.app.Activity;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.live.core.setting.SettingKey;
import java.util.HashSet;
import java.util.Set;

/* compiled from: SlideFinishUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class ao {

    /* renamed from: a, reason: collision with root package name */
    public static SettingKey<Boolean> f3608a = new SettingKey<>("enable_slide_finish", false, "右滑退出页面");

    /* renamed from: b, reason: collision with root package name */
    static Set<Class<? extends Activity>> f3609b = new HashSet();

    /* compiled from: SlideFinishUtil.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class a extends ViewPager.SimpleOnPageChangeListener {

        /* renamed from: a, reason: collision with root package name */
        private final ViewPager f3610a;

        public a(ViewPager viewPager) {
            this.f3610a = viewPager;
        }

        @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i, float f, int i2) {
            ViewPager viewPager;
            if (i != 0 || f != 0.0f || (viewPager = this.f3610a) == null || viewPager.getParent() == null) {
                return;
            }
            this.f3610a.getParent().requestDisallowInterceptTouchEvent(false);
        }
    }
}

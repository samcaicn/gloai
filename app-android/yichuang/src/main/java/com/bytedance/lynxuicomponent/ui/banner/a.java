package com.bytedance.lynxuicomponent.ui.banner;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Scroller;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Field;
import java.util.List;

/* compiled from: Banner.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a extends FrameLayout implements ViewPager.OnPageChangeListener {
    private int a;
    private int b;
    private int c;
    private int d;
    private int e;
    private String f;
    private boolean g;
    private boolean h;
    private boolean i;
    private boolean j;
    private int k;
    private int l;
    private int m;
    private int n;
    private int o;
    private List<View> p;
    private List<View> q;
    private BannerViewPager r;
    private LinearLayout s;
    private C0082a t;
    private ViewPager.OnPageChangeListener u;
    private final Runnable v;

    public a(Context context) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), null);
    }

    public a(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public a(android.content.Context r4, android.util.AttributeSet r5, int r6) {
        /*
            r3 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.content.Context r4 = (android.content.Context) r4
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            android.util.AttributeSet r5 = (android.util.AttributeSet) r5
            r3.<init>(r4, r5, r6)
            r5 = 5
            r3.a = r5
            r5 = 20
            r3.b = r5
            r3.c = r5
            r5 = 5000(0x1388, float:7.006E-42)
            r3.d = r5
            r5 = 500(0x1f4, float:7.0E-43)
            r3.e = r5
            java.lang.String r5 = "normal"
            r3.f = r5
            r5 = 1
            r3.g = r5
            r3.h = r5
            r3.i = r5
            r3.j = r5
            r6 = 255(0xff, float:3.57E-43)
            int r0 = android.graphics.Color.argb(r6, r6, r6, r6)
            r3.k = r0
            r0 = 89
            int r6 = android.graphics.Color.argb(r0, r6, r6, r6)
            r3.l = r6
            r6 = -1
            r3.m = r6
            r6 = 0
            r3.n = r6
            r3.o = r6
            com.bytedance.lynxuicomponent.ui.banner.a$1 r6 = new com.bytedance.lynxuicomponent.ui.banner.a$1
            r6.<init>()
            r3.v = r6
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r3.p = r6
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r3.q = r6
            android.view.LayoutInflater r4 = android.view.LayoutInflater.from(r4)
            int r6 = com.byted.broadcast.lite.R.layout.banner
            java.lang.String r0 = "layout"
            java.lang.String r2 = "banner"
            int r6 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r6, r0, r2)
            android.view.View r4 = com.volcengine.zeus.transform.ZeusTransformUtils.inflate(r4, r6, r3, r5, r1)
            int r5 = com.byted.broadcast.lite.R.id.bannerViewPager
            java.lang.String r6 = "id"
            java.lang.String r0 = "bannerViewPager"
            int r5 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r5, r6, r0)
            android.view.View r5 = r4.findViewById(r5)
            java.lang.Class<com.bytedance.lynxuicomponent.ui.banner.BannerViewPager> r0 = com.bytedance.lynxuicomponent.ui.banner.BannerViewPager.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r0, r1)
            com.bytedance.lynxuicomponent.ui.banner.BannerViewPager r5 = (com.bytedance.lynxuicomponent.ui.banner.BannerViewPager) r5
            r3.r = r5
            int r5 = com.byted.broadcast.lite.R.id.circleIndicator
            java.lang.String r0 = "circleIndicator"
            int r5 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r5, r6, r0)
            android.view.View r4 = r4.findViewById(r5)
            java.lang.Class<android.widget.LinearLayout> r5 = android.widget.LinearLayout.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r1)
            android.widget.LinearLayout r4 = (android.widget.LinearLayout) r4
            r3.s = r4
            r3.d()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.lynxuicomponent.ui.banner.a.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private GradientDrawable h(int i) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(i);
        return gradientDrawable;
    }

    private void d() {
        try {
            Field declaredField = ViewPager.class.getDeclaredField("mScroller");
            declaredField.setAccessible(true);
            declaredField.set(this.r, new b(this, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.r.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
        } catch (Exception e) {
            Log.e("", e.getMessage());
        }
    }

    public a a(int i) {
        this.k = i;
        return this;
    }

    public a b(int i) {
        this.l = i;
        return this;
    }

    public a a(String str) {
        this.f = str;
        return this;
    }

    public a a(boolean z) {
        this.h = z;
        return this;
    }

    public a c(int i) {
        this.m = i;
        C0082a c0082a = this.t;
        if (c0082a != null && i < c0082a.getCount()) {
            if (this.h) {
                int currentItem = this.r.getCurrentItem();
                this.r.setCurrentItem((g(i) + currentItem) - g(currentItem));
            } else {
                this.r.setCurrentItem(this.m);
            }
        }
        return this;
    }

    public a b(boolean z) {
        this.i = z;
        if (z) {
            b();
        }
        return this;
    }

    public a d(int i) {
        this.e = i;
        return this;
    }

    public a e(int i) {
        this.d = i;
        return this;
    }

    public a c(boolean z) {
        this.g = z;
        return this;
    }

    public a d(boolean z) {
        this.j = z;
        return this;
    }

    public void a() {
        int i = 0;
        if (this.f.equals("coverflow")) {
            this.r.setClipToPadding(false);
            int i2 = this.o / 5;
            this.r.setPadding(i2, 0, i2, 0);
            this.r.setPageMargin(10);
            this.r.setOffscreenPageLimit(2);
            this.r.setPageTransformer(false, new com.bytedance.lynxuicomponent.ui.banner.b());
        } else {
            this.r.setPageMargin(10);
            ViewGroup.LayoutParams layoutParams = this.r.getLayoutParams();
            if (ZeusTransformUtils.instanceOf(layoutParams, ViewGroup.MarginLayoutParams.class)) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.MarginLayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                marginLayoutParams.leftMargin = 0;
                marginLayoutParams.rightMargin = 0;
            }
            this.r.setOffscreenPageLimit(1);
            this.r.setPageTransformer(false, null);
        }
        this.r.setScrollable(this.j);
        C0082a c0082a = this.t;
        if (c0082a == null) {
            this.t = new C0082a();
            this.r.addOnPageChangeListener(this);
            this.r.setAdapter(this.t);
        } else {
            c0082a.notifyDataSetChanged();
        }
        int i3 = this.m;
        if (i3 != -1 && i3 < this.p.size()) {
            i = this.m;
        }
        this.m = i;
        if (this.h) {
            i += 50;
        }
        this.r.setCurrentItem(i);
        if (this.i) {
            b();
        }
    }

    public a f(int i) {
        this.o = i;
        return this;
    }

    public a a(View view) {
        if (view != null) {
            this.p.add(view);
            if (this.g) {
                View view2 = new View((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                view2.setClickable(false);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.b, this.c);
                layoutParams.leftMargin = this.a;
                layoutParams.rightMargin = this.a;
                this.s.addView(view2, layoutParams);
                if (this.q.size() == 0) {
                    view2.setBackground(h(this.k));
                } else {
                    view2.setBackground(h(this.l));
                }
                this.q.add(view2);
            } else {
                this.s.setVisibility(8);
            }
        }
        C0082a c0082a = this.t;
        if (c0082a != null) {
            c0082a.notifyDataSetChanged();
        }
        return this;
    }

    public void b() {
        removeCallbacks(this.v);
        postDelayed(this.v, this.d);
    }

    public void c() {
        removeCallbacks(this.v);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.i) {
            int action = motionEvent.getAction();
            if (action == 1 || action == 3 || action == 4) {
                b();
            } else if (action == 0) {
                c();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public int g(int i) {
        if (this.p.size() == 0 || !this.h) {
            return i;
        }
        int i2 = i - 50;
        int abs = Math.abs(i2) % this.p.size();
        return (i2 >= 0 || abs == 0) ? abs : this.p.size() - abs;
    }

    /* compiled from: Banner.java */
    /* renamed from: com.bytedance.lynxuicomponent.ui.banner.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    class C0082a extends PagerAdapter {
        public int getItemPosition(Object obj) {
            return -2;
        }

        public boolean isViewFromObject(View view, Object obj) {
            return view == obj;
        }

        C0082a() {
        }

        public int a() {
            return a.this.p.size();
        }

        public int getCount() {
            if (!a.this.h || a() <= 0) {
                return a.this.p.size();
            }
            return 100;
        }

        public Object instantiateItem(ViewGroup viewGroup, int i) {
            if (a.this.p.size() == 0) {
                return null;
            }
            int g = a.this.g(i);
            View view = (View) ZeusTransformUtils.preCheckCast(a.this.p.get(g), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Log.d("Django", "instantiateItem: " + g);
            viewGroup.removeView(view);
            viewGroup.addView(view);
            return view;
        }

        public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
            Log.d("Django", "destroyItem: " + a.this.g(i));
        }

        public float getPageWidth(int i) {
            return a.this.f.equals("carousel") ? 0.8f : 1.0f;
        }
    }

    public void onPageScrollStateChanged(int i) {
        if (this.u == null || this.p.size() <= 0) {
            return;
        }
        this.u.onPageScrollStateChanged(i);
    }

    public void onPageScrolled(int i, float f, int i2) {
        if (this.u == null || this.p.size() <= 0) {
            return;
        }
        this.u.onPageScrolled(g(i), f, i2);
    }

    public void onPageSelected(int i) {
        ViewPager.OnPageChangeListener onPageChangeListener = this.u;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageSelected(g(i));
        }
        if (this.g) {
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.b, this.c);
            layoutParams.leftMargin = this.a;
            layoutParams.rightMargin = this.a;
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(this.b, this.c);
            layoutParams2.leftMargin = this.a;
            layoutParams2.rightMargin = this.a;
            if (!this.q.isEmpty()) {
                ((View) ZeusTransformUtils.preCheckCast(this.q.get(g(this.n)), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setBackground(h(this.l));
                ((View) ZeusTransformUtils.preCheckCast(this.q.get(g(this.n)), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setLayoutParams(layoutParams2);
                ((View) ZeusTransformUtils.preCheckCast(this.q.get(g(i)), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setBackground(h(this.k));
                ((View) ZeusTransformUtils.preCheckCast(this.q.get(g(i)), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setLayoutParams(layoutParams);
            }
            this.n = i;
        }
    }

    public void setOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.u = (ViewPager.OnPageChangeListener) ZeusTransformUtils.wrapperContextForParams(onPageChangeListener, ViewPager.OnPageChangeListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Banner.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class b extends Scroller {
        final /* synthetic */ a a;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public b(com.bytedance.lynxuicomponent.ui.banner.a r3, android.content.Context r4) {
            /*
                r2 = this;
                java.lang.Class<android.content.Context> r0 = android.content.Context.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                android.content.Context r4 = (android.content.Context) r4
                r2.a = r3
                r2.<init>(r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.lynxuicomponent.ui.banner.a.b.<init>(com.bytedance.lynxuicomponent.ui.banner.a, android.content.Context):void");
        }

        @Override // android.widget.Scroller
        public void startScroll(int i, int i2, int i3, int i4, int i5) {
            super.startScroll(i, i2, i3, i4, this.a.e);
        }

        @Override // android.widget.Scroller
        public void startScroll(int i, int i2, int i3, int i4) {
            super.startScroll(i, i2, i3, i4, this.a.e);
        }
    }
}

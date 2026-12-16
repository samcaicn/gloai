package com.bytedance.ies.xelement.banner;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Scroller;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.livesdkapi.roomplayer.RoomErrorKt;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: Banner.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a extends FrameLayout implements ViewPager.OnPageChangeListener {
    private BannerViewPager A;
    private LinearLayout B;
    private C0074a C;
    private ViewPager.OnPageChangeListener D;
    private boolean E;
    private List<LynxUI> F;
    private final Runnable G;
    private Method H;
    private Field I;
    private int a;
    private int b;
    private int c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private String m;
    private boolean n;
    private boolean o;
    private boolean p;
    private boolean q;
    private boolean r;
    private boolean s;
    private int t;
    private int u;
    private int v;
    private int w;
    private int x;
    private int y;
    private List<View> z;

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
            r5 = 5000(0x1388, float:7.006E-42)
            r3.a = r5
            r6 = 5
            r3.b = r6
            r6 = 20
            r3.c = r6
            r3.d = r6
            r3.e = r5
            r5 = 500(0x1f4, float:7.0E-43)
            r3.f = r5
            r5 = 10
            r3.g = r5
            r5 = -1
            r3.h = r5
            r3.i = r5
            r3.j = r5
            r3.k = r5
            r5 = 1
            r3.l = r5
            java.lang.String r6 = "normal"
            r3.m = r6
            r3.n = r5
            r3.o = r5
            r3.p = r5
            r3.q = r5
            r3.r = r5
            r3.s = r5
            r6 = 128(0x80, float:1.794E-43)
            r0 = 0
            int r6 = android.graphics.Color.argb(r6, r0, r0, r0)
            r3.t = r6
            r6 = 255(0xff, float:3.57E-43)
            int r2 = android.graphics.Color.argb(r6, r6, r6, r6)
            r3.u = r2
            r2 = 89
            int r6 = android.graphics.Color.argb(r2, r6, r6, r6)
            r3.v = r6
            r3.w = r0
            r3.x = r0
            r3.y = r0
            r3.E = r0
            java.util.concurrent.CopyOnWriteArrayList r6 = new java.util.concurrent.CopyOnWriteArrayList
            r6.<init>()
            r3.F = r6
            com.bytedance.ies.xelement.banner.a$3 r6 = new com.bytedance.ies.xelement.banner.a$3
            r6.<init>()
            r3.G = r6
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r3.z = r6
            android.view.LayoutInflater r4 = android.view.LayoutInflater.from(r4)
            int r6 = com.byted.broadcast.lite.R.layout.x_swiper_banner
            java.lang.String r0 = "layout"
            java.lang.String r2 = "x_swiper_banner"
            int r6 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r6, r0, r2)
            android.view.View r4 = com.volcengine.zeus.transform.ZeusTransformUtils.inflate(r4, r6, r3, r5, r1)
            int r5 = com.byted.broadcast.lite.R.id.bannerViewPager
            java.lang.String r6 = "id"
            java.lang.String r0 = "bannerViewPager"
            int r5 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r5, r6, r0)
            android.view.View r5 = r4.findViewById(r5)
            java.lang.Class<com.bytedance.ies.xelement.banner.BannerViewPager> r0 = com.bytedance.ies.xelement.banner.BannerViewPager.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r0, r1)
            com.bytedance.ies.xelement.banner.BannerViewPager r5 = (com.bytedance.ies.xelement.banner.BannerViewPager) r5
            r3.A = r5
            int r5 = com.byted.broadcast.lite.R.id.circleIndicator
            java.lang.String r0 = "circleIndicator"
            int r5 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r5, r6, r0)
            android.view.View r4 = r4.findViewById(r5)
            java.lang.Class<android.widget.LinearLayout> r5 = android.widget.LinearLayout.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r1)
            android.widget.LinearLayout r4 = (android.widget.LinearLayout) r4
            r3.B = r4
            r3.d()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.banner.a.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private GradientDrawable o(int i) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(i);
        return gradientDrawable;
    }

    private void d() {
        try {
            Field declaredField = ViewPager.class.getDeclaredField("mScroller");
            declaredField.setAccessible(true);
            declaredField.set(this.A, new b(this, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.A.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
        } catch (Exception e) {
            LLog.e("Banner", e.getMessage());
        }
    }

    public a a(int i) {
        this.u = i;
        return this;
    }

    public a b(int i) {
        this.v = i;
        return this;
    }

    public a a(boolean z) {
        if (this.o != z) {
            int n = n(this.A.getCurrentItem());
            this.o = z;
            C0074a c0074a = this.C;
            if (c0074a != null) {
                c0074a.notifyDataSetChanged();
                this.A.setCurrentItem(n);
            }
        }
        return this;
    }

    public a b(boolean z) {
        this.r = z;
        return this;
    }

    public a c(int i) {
        this.t = i;
        return this;
    }

    public a d(final int i) {
        C0074a c0074a;
        this.w = i;
        if (n(this.A.getCurrentItem()) == i && (c0074a = this.C) != null && c0074a.getCount() > 0) {
            return this;
        }
        C0074a c0074a2 = this.C;
        if (c0074a2 != null && i < c0074a2.getCount()) {
            this.A.post(new Runnable() { // from class: com.bytedance.ies.xelement.banner.a.1
                @Override // java.lang.Runnable
                public void run() {
                    if (a.this.o) {
                        int currentItem = a.this.A.getCurrentItem();
                        a.this.A.setCurrentItem((i + currentItem) - a.this.n(currentItem), a.this.s);
                    } else {
                        a aVar = a.this;
                        aVar.w = Math.max(Math.min(aVar.w, a.this.F.size()), 0);
                        a.this.A.setCurrentItem(a.this.w, a.this.s);
                    }
                }
            });
        } else {
            this.A.postDelayed(new Runnable() { // from class: com.bytedance.ies.xelement.banner.a.2
                @Override // java.lang.Runnable
                public void run() {
                    a.this.a();
                }
            }, 200L);
        }
        return this;
    }

    public a c(boolean z) {
        this.p = z;
        b();
        return this;
    }

    public a e(int i) {
        this.f = i;
        return this;
    }

    public a f(int i) {
        this.e = i;
        b();
        return this;
    }

    public a d(boolean z) {
        this.n = z;
        return this;
    }

    public a e(boolean z) {
        this.q = z;
        BannerViewPager bannerViewPager = this.A;
        if (bannerViewPager != null) {
            bannerViewPager.setScrollable(z);
        }
        return this;
    }

    public a a(String str) {
        this.m = str;
        if (!(str.equals("coverflow") || str.equals("flat-coverflow"))) {
            this.r = true;
            this.t = Color.argb(RoomErrorKt.ERROR_CODE_TEEN_MODE, 0, 0, 0);
        }
        a(this.m, this.g, this.h, this.i, this.s);
        return this;
    }

    public a g(int i) {
        this.g = i;
        a(this.m, i, this.h, this.i, this.s);
        return this;
    }

    public a h(int i) {
        this.h = i;
        a(this.m, this.g, i, this.i, this.s);
        return this;
    }

    public a i(int i) {
        this.i = i;
        a(this.m, this.g, this.h, i, this.s);
        return this;
    }

    public a f(boolean z) {
        this.s = z;
        a(this.m, this.g, this.h, this.i, z);
        return this;
    }

    public a j(int i) {
        this.l = i;
        return this;
    }

    public a k(int i) {
        this.j = i;
        return this;
    }

    public a l(int i) {
        this.k = i;
        return this;
    }

    private void a(String str, int i, int i2, int i3, boolean z) {
        int i4;
        C0074a c0074a = this.C;
        if (c0074a != null) {
            c0074a.notifyDataSetChanged();
        }
        if (str.equals("coverflow") || str.equals("flat-coverflow")) {
            this.A.setClipToPadding(false);
            int i5 = this.y / 5;
            if (i2 >= 0 && i3 >= 0) {
                this.A.setPadding(i2 + i, 0, i3 + i, 0);
            } else {
                this.A.setPadding(i5, 0, i5, 0);
            }
            this.A.setPageMargin(i);
            this.A.setOffscreenPageLimit(2);
            if (str.equals("coverflow")) {
                this.A.setPageTransformer(false, new com.bytedance.ies.xelement.banner.b());
                return;
            }
            return;
        }
        if (str.equals("multi-pages")) {
            this.A.setClipToPadding(false);
            int i6 = this.j;
            if (i6 >= 0 && (i4 = this.k) >= 0) {
                this.A.setPadding(i6, 0, i4, 0);
            }
            this.A.setPageMargin(i);
            this.A.setOffscreenPageLimit(1);
            return;
        }
        this.A.setPageMargin(i);
        ViewGroup.LayoutParams layoutParams = this.A.getLayoutParams();
        if (ZeusTransformUtils.instanceOf(layoutParams, ViewGroup.MarginLayoutParams.class)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.MarginLayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            marginLayoutParams.leftMargin = 0;
            marginLayoutParams.rightMargin = 0;
        }
        this.A.setOffscreenPageLimit(1);
        this.A.setPageTransformer(false, null);
    }

    public void a() {
        int i;
        a(this.m, this.g, this.h, this.i, this.s);
        e(this.q);
        if (this.C == null) {
            this.C = new C0074a();
            this.A.addOnPageChangeListener(this);
            this.A.setAdapter(this.C);
        }
        int i2 = this.w;
        if (i2 < 0 || i2 >= this.F.size()) {
            this.w = 0;
        }
        if (this.o) {
            i = (this.a / 2) + this.w;
        } else {
            i = this.w;
        }
        a(i, this.s, true);
        if (this.p) {
            b();
        }
    }

    public a m(int i) {
        this.y = i;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public View a(int i, int i2) {
        if (this.F.size() == 0) {
            return new View((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        LynxUI lynxUI = (LynxUI) ZeusTransformUtils.preCheckCast(this.F.get(i2), LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        View view = lynxUI.getView();
        FrameLayout frameLayout = new FrameLayout((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        if (ZeusTransformUtils.instanceOf(view, ViewGroup.class)) {
            frameLayout.setClipChildren(lynxUI.getOverflow() == 0);
        }
        if (ZeusTransformUtils.instanceOf(view.getParent(), ViewGroup.class)) {
            ((ViewGroup) ZeusTransformUtils.preCheckCast(view.getParent(), ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).removeView(view);
        }
        if (this.E) {
            view.setTag("swiper_lynx_view_tag");
        }
        frameLayout.addView(view);
        View view2 = new View((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        frameLayout.addView(view2, new FrameLayout.LayoutParams(-1, -1));
        if (!this.r) {
            view2.setBackgroundColor(this.t);
            view2.setTag("swiper_item_mask_tag");
        }
        if (this.E) {
            frameLayout.setTag(Integer.valueOf(i));
        }
        return frameLayout;
    }

    public a a(LynxUI lynxUI) {
        if (lynxUI != null) {
            this.F.add(lynxUI);
            if (this.n) {
                View view = new View((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                view.setClickable(false);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.c, this.d);
                layoutParams.leftMargin = this.b;
                layoutParams.rightMargin = this.b;
                this.B.addView(view, layoutParams);
                view.setBackground(o(this.v));
                this.z.add(view);
            }
        }
        if (this.C != null) {
            g();
            this.C.notifyDataSetChanged();
        }
        e();
        return this;
    }

    private void e() {
        if (this.C != null) {
            Iterator<View> it = this.z.iterator();
            while (it.hasNext()) {
                ((View) ZeusTransformUtils.preCheckCast(it.next(), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setBackground(o(this.v));
            }
            int i = 0;
            int i2 = this.w;
            if (i2 >= 0 && i2 < this.z.size()) {
                i = this.w;
            }
            if (this.z.size() > 0) {
                ((View) ZeusTransformUtils.preCheckCast(this.z.get(i), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setBackground(o(this.u));
                this.x = this.A.getCurrentItem();
            }
        }
    }

    public void b(LynxUI lynxUI) {
        Iterator<LynxUI> it = this.F.iterator();
        while (it.hasNext()) {
            if (((LynxUI) ZeusTransformUtils.preCheckCast(it.next(), LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == lynxUI) {
                this.F.remove(lynxUI);
                if (this.n) {
                    try {
                        this.z.remove(0);
                        LinearLayout linearLayout = this.B;
                        linearLayout.removeView(linearLayout.getChildAt(0));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                if (this.C != null) {
                    g();
                    this.C.notifyDataSetChanged();
                }
                e();
                return;
            }
        }
    }

    public void b() {
        removeCallbacks(this.G);
        postDelayed(this.G, this.e);
    }

    public void c() {
        removeCallbacks(this.G);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.p) {
            int action = motionEvent.getAction();
            if (action == 1 || action == 3 || action == 4) {
                b();
            } else if (action == 0) {
                c();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public int n(int i) {
        if (this.F.size() == 0 || !this.o) {
            return i;
        }
        int i2 = i - (this.a / 2);
        int abs = Math.abs(i2) % this.F.size();
        return (i2 >= 0 || abs == 0) ? abs : this.F.size() - abs;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Banner.java */
    /* renamed from: com.bytedance.ies.xelement.banner.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class C0074a extends PagerAdapter {
        public int getItemPosition(Object obj) {
            return -2;
        }

        public boolean isViewFromObject(View view, Object obj) {
            return view == obj;
        }

        C0074a() {
        }

        public int getCount() {
            return a.this.o ? a.this.a : a.this.F.size();
        }

        public Object instantiateItem(ViewGroup viewGroup, int i) {
            View a = a.this.a(i, a.this.n(i));
            viewGroup.addView(a);
            return a;
        }

        public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
            viewGroup.removeView((View) ZeusTransformUtils.preCheckCast(obj, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public float getPageWidth(int i) {
            if (!a.this.m.equals("multi-pages")) {
                return a.this.m.equals("carousel") ? 0.8f : 1.0f;
            }
            if (a.this.y == 0) {
                return 1.0f;
            }
            return a.this.l / a.this.y;
        }
    }

    public void onPageScrollStateChanged(int i) {
        ViewPager.OnPageChangeListener onPageChangeListener = this.D;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrollStateChanged(i);
        }
    }

    public void onPageScrolled(int i, float f, int i2) {
        if (f()) {
            a(i, findViewWithTag(Integer.valueOf(i)));
            if (f > 0.0f) {
                int i3 = i + 1;
                a(i3, findViewWithTag(Integer.valueOf(i3)));
            }
        }
        ViewPager.OnPageChangeListener onPageChangeListener = this.D;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrolled(n(i), f, i2);
        }
        if (this.r || this.F == null) {
            return;
        }
        int n = n(i);
        View q = q(n);
        View r = r(n);
        View s = s(n);
        if (q != null) {
            q.setAlpha(f);
        }
        if (r != null) {
            r.setAlpha(1.0f - f);
        }
        if (s != null) {
            s.setAlpha(1.0f - f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean f() {
        return this.E && this.o && "normal".equals(this.m) && this.F.size() == 2;
    }

    private void a(int i, View view) {
        View p;
        if (ZeusTransformUtils.instanceOf(view, ViewGroup.class) && view.findViewWithTag("swiper_lynx_view_tag") == null && (p = p(n(i))) != null) {
            if (ZeusTransformUtils.instanceOf(p.getParent(), ViewGroup.class)) {
                ((ViewGroup) ZeusTransformUtils.preCheckCast(p.getParent(), ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).removeView(p);
            }
            ((ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).addView(p);
        }
    }

    private View p(int i) {
        List<LynxUI> list;
        if (i < 0 || (list = this.F) == null || list.size() == 0 || i >= this.F.size()) {
            return null;
        }
        return ((LynxUI) ZeusTransformUtils.preCheckCast(this.F.get(i), LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getView();
    }

    private View q(int i) {
        List<LynxUI> list;
        View view;
        if (i < 0 || (list = this.F) == null || list.size() == 0 || i >= this.F.size() || (view = ((LynxUI) ZeusTransformUtils.preCheckCast(this.F.get(i), LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getView()) == null) {
            return null;
        }
        return view.findViewWithTag("swiper_item_mask_tag");
    }

    private View r(int i) {
        List<LynxUI> list;
        View view;
        if (i >= 0 && (list = this.F) != null && list.size() != 0 && i < this.F.size()) {
            int size = this.F.size();
            if (i == 0) {
                view = ((LynxUI) ZeusTransformUtils.preCheckCast(this.F.get(size - 1), LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getView();
            } else {
                view = ((LynxUI) ZeusTransformUtils.preCheckCast(this.F.get(i - 1), LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getView();
            }
            if (view != null) {
                return view.findViewWithTag("swiper_item_mask_tag");
            }
        }
        return null;
    }

    private void g() {
        try {
            if (this.I == null) {
                Field declaredField = ViewPager.class.getDeclaredField("mFirstLayout");
                this.I = declaredField;
                declaredField.setAccessible(true);
            }
            this.I.set(this.A, true);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void a(int i, boolean z, boolean z2) {
        try {
            g();
            if (this.H == null) {
                Method declaredMethod = ViewPager.class.getDeclaredMethod("setCurrentItemInternal", Integer.TYPE, Boolean.TYPE, Boolean.TYPE);
                this.H = declaredMethod;
                declaredMethod.setAccessible(true);
            }
            this.H.invoke(this.A, Integer.valueOf(i), Boolean.valueOf(z), Boolean.valueOf(z2));
        } catch (Throwable th) {
            th.printStackTrace();
            this.A.setCurrentItem(i, z);
        }
    }

    private View s(int i) {
        List<LynxUI> list;
        View view;
        if (i >= 0 && (list = this.F) != null && list.size() != 0 && i < this.F.size()) {
            if (i == this.F.size() - 1) {
                view = ((LynxUI) ZeusTransformUtils.preCheckCast(this.F.get(0), LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getView();
            } else {
                view = ((LynxUI) ZeusTransformUtils.preCheckCast(this.F.get(i + 1), LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getView();
            }
            if (view != null) {
                return view.findViewWithTag("swiper_item_mask_tag");
            }
        }
        return null;
    }

    public void onPageSelected(int i) {
        ViewPager.OnPageChangeListener onPageChangeListener = this.D;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageSelected(n(i));
        }
        if (this.n) {
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.c, this.d);
            layoutParams.leftMargin = this.b;
            layoutParams.rightMargin = this.b;
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(this.c, this.d);
            layoutParams2.leftMargin = this.b;
            layoutParams2.rightMargin = this.b;
            int n = n(this.x);
            int n2 = n(i);
            if (this.F.size() == 0) {
                n2 = 0;
            }
            if (!this.z.isEmpty() && a(n, this.z) && a(n2, this.z)) {
                ((View) ZeusTransformUtils.preCheckCast(this.z.get(n), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setBackground(o(this.v));
                ((View) ZeusTransformUtils.preCheckCast(this.z.get(n), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setLayoutParams(layoutParams2);
                ((View) ZeusTransformUtils.preCheckCast(this.z.get(n2), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setBackground(o(this.u));
                ((View) ZeusTransformUtils.preCheckCast(this.z.get(n2), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setLayoutParams(layoutParams);
                this.x = i;
            }
        }
    }

    public void setOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.D = (ViewPager.OnPageChangeListener) ZeusTransformUtils.wrapperContextForParams(onPageChangeListener, ViewPager.OnPageChangeListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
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
        public b(com.bytedance.ies.xelement.banner.a r3, android.content.Context r4) {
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
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.banner.a.b.<init>(com.bytedance.ies.xelement.banner.a, android.content.Context):void");
        }

        @Override // android.widget.Scroller
        public void startScroll(int i, int i2, int i3, int i4, int i5) {
            super.startScroll(i, i2, i3, i4, this.a.f);
        }

        @Override // android.widget.Scroller
        public void startScroll(int i, int i2, int i3, int i4) {
            super.startScroll(i, i2, i3, i4, this.a.f);
        }
    }

    public void setOverflow(int i) {
        if (i == 0) {
            this.A.setLayerType(0, null);
        }
        setClipChildren(i != 0);
    }

    public void setTwoItemCircularSwipe(boolean z) {
        this.E = z;
    }

    private static boolean a(int i, Collection<?> collection) {
        return i >= 0 && i < ((Collection) ZeusTransformUtils.wrapperContextForParams(collection, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).size();
    }

    public void setLayerTextureType(int i) {
        this.A.setLayerType(i, null);
    }
}

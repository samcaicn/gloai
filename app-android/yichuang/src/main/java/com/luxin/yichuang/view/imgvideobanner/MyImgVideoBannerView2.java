package com.luxin.yichuang.view.imgvideobanner;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.luxin.yichuang.R;
import com.luxin.yichuang.zb.ZbSettingConfig;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MyImgVideoBannerView2 extends FrameLayout {
    public final ViewPager2 a;
    public final LinearLayout b;
    public final ArrayList<glide.r_.a.q.u.a> c;
    public final Handler d;
    public BannerAdapter2 e;

    /* renamed from: f, reason: collision with root package name */
    public final g f230f;
    public e g;
    public f h;
    public boolean i;
    public long j;
    public boolean k;
    public boolean l;
    public ZbSettingConfig m;
    public boolean n;
    public boolean o;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends ViewPager2.OnPageChangeCallback {
        public a() {
        }

        public void onPageScrolled(int i, float f2, int i2) {
            super.onPageScrolled(i, f2, i2);
        }

        public void onPageSelected(int i) {
            super.onPageSelected(i);
            if (MyImgVideoBannerView2.this.c.size() > 0) {
                int size = i % MyImgVideoBannerView2.this.c.size();
                for (int i2 = 0; i2 < MyImgVideoBannerView2.this.b.getChildCount(); i2++) {
                    MyImgVideoBannerView2.this.b.getChildAt(i2).setEnabled(false);
                    if (size == i2) {
                        MyImgVideoBannerView2.this.b.getChildAt(i2).setEnabled(true);
                    }
                }
                if (MyImgVideoBannerView2.this.h != null) {
                    glide.w_.a.m.a.b("aacc", "onPageSelected_position:" + i + ",isTemporaryAdd:" + MyImgVideoBannerView2.this.o);
                    MyImgVideoBannerView2.this.h.a(size, MyImgVideoBannerView2.this.o);
                    MyImgVideoBannerView2.this.o = false;
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MyImgVideoBannerView2.this.f230f.a(false);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MyImgVideoBannerView2.this.f230f.a(false);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements Runnable {
        public final /* synthetic */ int a;

        public d(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a >= 0) {
                MyImgVideoBannerView2.this.a.setCurrentItem(this.a, false);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface e {
        void a(int i);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface f {
        void a(int i, boolean z);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements Runnable {
        public g() {
        }

        public void a(boolean z) {
            b();
            if (MyImgVideoBannerView2.this.k && MyImgVideoBannerView2.this.c.size() > 1) {
                int currentItem = MyImgVideoBannerView2.this.a.getCurrentItem() % MyImgVideoBannerView2.this.c.size();
                glide.r_.a.q.u.a aVar = (glide.r_.a.q.u.a) MyImgVideoBannerView2.this.c.get(currentItem);
                glide.t_.a.f.b("start_item:" + currentItem + ",dataBean.viewType:" + aVar.f397f + ",isPlayComplete:" + z + ",dataBean.isPlayComplete():" + aVar.d());
                if (MyImgVideoBannerView2.this.i) {
                    return;
                }
                long a = aVar.a();
                if (MyImgVideoBannerView2.this.j != 0) {
                    a = MyImgVideoBannerView2.this.j;
                }
                MyImgVideoBannerView2.this.d.postDelayed(this, a);
            }
        }

        public void b() {
            MyImgVideoBannerView2.this.d.removeCallbacks(this);
            MyImgVideoBannerView2.this.d.removeCallbacksAndMessages(null);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (MyImgVideoBannerView2.this.c.size() <= 1) {
                return;
            }
            int currentItem = MyImgVideoBannerView2.this.a.getCurrentItem() + 1;
            MyImgVideoBannerView2.this.a.setCurrentItem(currentItem, false);
            glide.r_.a.q.u.a aVar = (glide.r_.a.q.u.a) MyImgVideoBannerView2.this.c.get(currentItem % MyImgVideoBannerView2.this.c.size());
            if (aVar.f397f == 2) {
                b();
                return;
            }
            long a = aVar.a();
            if (MyImgVideoBannerView2.this.j != 0) {
                a = MyImgVideoBannerView2.this.j;
            }
            MyImgVideoBannerView2.this.d.postDelayed(this, a);
        }
    }

    public MyImgVideoBannerView2(@NonNull Context context) {
        this(context, null);
    }

    public MyImgVideoBannerView2(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public MyImgVideoBannerView2(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = new ArrayList<>();
        this.d = new Handler(Looper.myLooper());
        this.k = true;
        View inflate = LayoutInflater.from(context).inflate(R.layout.layout_my_img_video_banner, this);
        ViewPager2 findViewById = inflate.findViewById(R.id.viewPager2);
        this.a = findViewById;
        findViewById.setUserInputEnabled(false);
        this.b = (LinearLayout) inflate.findViewById(R.id.ll_dot);
        RecyclerView childAt = findViewById.getChildAt(0);
        childAt.getLayoutManager().setItemPrefetchEnabled(false);
        childAt.setItemViewCacheSize(0);
        findViewById.registerOnPageChangeCallback(new a());
        this.f230f = new g();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1 || actionMasked == 3 || actionMasked == 4) {
            this.i = false;
            this.d.postDelayed(new b(), 100L);
        } else if (actionMasked == 0) {
            this.i = true;
            this.f230f.b();
        }
        return false;
    }

    public int getCurrentItem() {
        return this.c.size() == 0 ? this.a.getCurrentItem() : this.a.getCurrentItem() % this.c.size();
    }

    public ArrayList<glide.r_.a.q.u.a> getTestDataVideo() {
        return this.c;
    }

    public void j() {
        this.b.setVisibility(8);
    }

    public void k(boolean z) {
        this.k = z;
        if (!z) {
            this.f230f.b();
        } else {
            this.i = false;
            this.f230f.a(false);
        }
    }

    public synchronized void l() {
        if (this.c.size() <= 1) {
            return;
        }
        int currentItem = this.a.getCurrentItem();
        if (currentItem >= 1) {
            this.a.setCurrentItem(currentItem - 1, false);
        }
    }

    public synchronized void m() {
        if (this.c.size() <= 1) {
            return;
        }
        this.a.setCurrentItem(this.a.getCurrentItem() + 1, false);
    }

    public void n() {
        this.e.notifyDataSetChanged();
    }

    public void o(int i) {
        this.a.getCurrentItem();
        this.a.setCurrentItem(i, false);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    public void p() {
        this.d.postDelayed(new c(), 100L);
    }

    public void q() {
        this.f230f.b();
    }

    public void setBannerItemClickListener(e eVar) {
        this.g = eVar;
    }

    public void setData(List<glide.r_.a.q.u.a> list) {
        if (list.size() > 0 && this.a.getAdapter() == null) {
            BannerAdapter2 bannerAdapter2 = new BannerAdapter2(getContext(), new ArrayList(), this.f230f);
            this.e = bannerAdapter2;
            bannerAdapter2.b(this.g);
            this.e.d(this.l);
            this.e.e(this.n);
            this.a.setAdapter(this.e);
        }
        if (this.e == null || list.size() <= 0) {
            this.c.clear();
            BannerAdapter2 bannerAdapter22 = this.e;
            if (bannerAdapter22 != null) {
                bannerAdapter22.c(list);
            }
            this.a.setVisibility(8);
            return;
        }
        this.a.setVisibility(0);
        ZbSettingConfig zbSettingConfig = this.m;
        if (zbSettingConfig != null) {
            this.e.f(zbSettingConfig);
        }
        this.e.c(list);
        this.a.setCurrentItem(0, false);
        this.c.clear();
        this.c.addAll(list);
        this.b.removeAllViews();
        if (this.c.size() > 1) {
            this.a.setUserInputEnabled(true);
            for (int i = 0; i < this.c.size(); i++) {
                ImageView imageView = new ImageView(getContext());
                imageView.setEnabled(false);
                if (i == 0) {
                    imageView.setEnabled(true);
                }
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                layoutParams.setMargins(glide.w_.a.m.c.i(2.0f), 0, glide.w_.a.m.c.i(2.0f), 0);
                imageView.setLayoutParams(layoutParams);
                imageView.setImageResource(R.drawable.sel_banner_dot);
                this.b.addView(imageView);
            }
        } else {
            this.a.setUserInputEnabled(false);
        }
        this.f230f.a(false);
    }

    public void setData(List<glide.r_.a.q.u.a> list, int i) {
        if (list.size() > 0 && this.a.getAdapter() == null) {
            BannerAdapter2 bannerAdapter2 = new BannerAdapter2(getContext(), new ArrayList(), this.f230f);
            this.e = bannerAdapter2;
            bannerAdapter2.b(this.g);
            this.e.d(this.l);
            this.e.e(this.n);
            this.a.setAdapter(this.e);
        }
        if (this.e == null || list.size() <= 0) {
            this.c.clear();
            BannerAdapter2 bannerAdapter22 = this.e;
            if (bannerAdapter22 != null) {
                bannerAdapter22.c(list);
            }
            this.a.setVisibility(8);
            return;
        }
        this.a.setVisibility(0);
        ZbSettingConfig zbSettingConfig = this.m;
        if (zbSettingConfig != null) {
            this.e.f(zbSettingConfig);
        }
        this.e.c(list);
        this.b.postDelayed(new d(i), 80L);
        this.c.clear();
        this.c.addAll(list);
        this.b.removeAllViews();
        if (this.c.size() > 1) {
            this.a.setUserInputEnabled(true);
            for (int i2 = 0; i2 < this.c.size(); i2++) {
                ImageView imageView = new ImageView(getContext());
                imageView.setEnabled(false);
                if (i2 == 0) {
                    imageView.setEnabled(true);
                }
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                layoutParams.setMargins(glide.w_.a.m.c.i(2.0f), 0, glide.w_.a.m.c.i(2.0f), 0);
                imageView.setLayoutParams(layoutParams);
                imageView.setImageResource(R.drawable.sel_banner_dot);
                this.b.addView(imageView);
            }
        } else {
            this.a.setUserInputEnabled(false);
        }
        this.f230f.a(false);
    }

    public void setLoopTime(long j) {
        this.j = j * 1000;
        if (this.k) {
            this.f230f.a(false);
        } else {
            this.f230f.b();
        }
    }

    public void setNest(boolean z) {
    }

    public void setOnPageChangeListener(f fVar) {
        this.h = fVar;
    }

    public void setShowPlaceholder(boolean z) {
        this.l = z;
    }

    public void setTemporaryAdd(boolean z) {
        this.o = z;
    }

    public void setZbBanner(boolean z) {
        this.n = z;
    }

    public void setZbSettingConfig(ZbSettingConfig zbSettingConfig) {
        this.m = zbSettingConfig;
    }
}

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
import com.luxin.yichuang.view.MyLL;
import com.luxin.yichuang.zb.ZbSettingConfig;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MyImgVideoBannerView extends FrameLayout {
    public final ViewPager2 a;
    public final LinearLayout b;
    public final ArrayList<glide.r_.a.q.u.a> c;
    public final Handler d;
    public BannerAdapter e;

    /* renamed from: f, reason: collision with root package name */
    public final f f229f;
    public d g;
    public e h;
    public boolean i;
    public long j;
    public boolean k;
    public boolean l;
    public ZbSettingConfig m;
    public boolean n;
    public MyLL o;
    public boolean p;
    public boolean q;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends ViewPager2.OnPageChangeCallback {
        public a() {
        }

        public void onPageScrolled(int i, float f2, int i2) {
            super.onPageScrolled(i, f2, i2);
        }

        public void onPageSelected(int i) {
            super.onPageSelected(i);
            if (MyImgVideoBannerView.this.c.size() > 0) {
                int size = i % MyImgVideoBannerView.this.c.size();
                for (int i2 = 0; i2 < MyImgVideoBannerView.this.b.getChildCount(); i2++) {
                    MyImgVideoBannerView.this.b.getChildAt(i2).setEnabled(false);
                    if (size == i2) {
                        MyImgVideoBannerView.this.b.getChildAt(i2).setEnabled(true);
                    }
                }
                if (MyImgVideoBannerView.this.h != null) {
                    MyImgVideoBannerView.this.h.a(size, MyImgVideoBannerView.this.q);
                    MyImgVideoBannerView.this.q = false;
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
            MyImgVideoBannerView.this.f229f.a(false);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements Runnable {
        public final /* synthetic */ int a;

        public c(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a > 0) {
                MyImgVideoBannerView.this.a.setCurrentItem(this.a, false);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface d {
        void a(int i);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface e {
        void a(int i, boolean z);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements Runnable {
        public f() {
        }

        public void a(boolean z) {
            b();
            if (MyImgVideoBannerView.this.k && MyImgVideoBannerView.this.c.size() > 1) {
                int currentItem = MyImgVideoBannerView.this.a.getCurrentItem() % MyImgVideoBannerView.this.c.size();
                glide.r_.a.q.u.a aVar = (glide.r_.a.q.u.a) MyImgVideoBannerView.this.c.get(currentItem);
                glide.t_.a.f.b("start_item:" + currentItem + ",dataBean.viewType:" + aVar.f397f + ",isPlayComplete:" + z + ",dataBean.isPlayComplete():" + aVar.d());
                if (MyImgVideoBannerView.this.i) {
                    return;
                }
                long a = aVar.a();
                if (MyImgVideoBannerView.this.j != 0) {
                    a = MyImgVideoBannerView.this.j;
                }
                MyImgVideoBannerView.this.d.postDelayed(this, a);
            }
        }

        public void b() {
            MyImgVideoBannerView.this.d.removeCallbacks(this);
            MyImgVideoBannerView.this.d.removeCallbacksAndMessages(null);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (MyImgVideoBannerView.this.c.size() <= 1) {
                return;
            }
            int currentItem = MyImgVideoBannerView.this.a.getCurrentItem() + 1;
            MyImgVideoBannerView.this.a.setCurrentItem(currentItem);
            glide.r_.a.q.u.a aVar = (glide.r_.a.q.u.a) MyImgVideoBannerView.this.c.get(currentItem % MyImgVideoBannerView.this.c.size());
            if (aVar.f397f == 2) {
                b();
                return;
            }
            long a = aVar.a();
            if (MyImgVideoBannerView.this.j != 0) {
                a = MyImgVideoBannerView.this.j;
            }
            MyImgVideoBannerView.this.d.postDelayed(this, a);
        }
    }

    public MyImgVideoBannerView(@NonNull Context context) {
        this(context, null);
    }

    public MyImgVideoBannerView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public MyImgVideoBannerView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = new ArrayList<>();
        this.d = new Handler(Looper.myLooper());
        this.k = true;
        View inflate = LayoutInflater.from(context).inflate(R.layout.layout_my_img_video_banner, this);
        ViewPager2 findViewById = inflate.findViewById(R.id.viewPager2);
        this.a = findViewById;
        this.b = (LinearLayout) inflate.findViewById(R.id.ll_dot);
        RecyclerView childAt = findViewById.getChildAt(0);
        childAt.getLayoutManager().setItemPrefetchEnabled(false);
        childAt.setItemViewCacheSize(0);
        findViewById.registerOnPageChangeCallback(new a());
        this.f229f = new f();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.a.isUserInputEnabled()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1 || actionMasked == 3 || actionMasked == 4) {
            this.i = false;
            MyLL myLL = this.o;
            if (myLL != null) {
                myLL.setSonIsHorizontalScroll(false);
            }
            this.d.postDelayed(new b(), 100L);
        } else if (actionMasked == 0) {
            this.i = true;
            this.f229f.b();
            MyLL myLL2 = this.o;
            if (myLL2 != null) {
                myLL2.setSonIsHorizontalScroll(true);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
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
            this.f229f.b();
        } else {
            this.i = false;
            this.f229f.a(false);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.p) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void setBannerItemClickListener(d dVar) {
        this.g = dVar;
    }

    public void setData(List<glide.r_.a.q.u.a> list) {
        if (list.size() > 0 && this.a.getAdapter() == null) {
            BannerAdapter bannerAdapter = new BannerAdapter(getContext(), new ArrayList(), this.f229f);
            this.e = bannerAdapter;
            bannerAdapter.b(this.g);
            this.e.d(this.l);
            this.e.e(this.n);
            this.a.setAdapter(this.e);
        }
        if (this.e == null || list.size() <= 0) {
            this.c.clear();
            BannerAdapter bannerAdapter2 = this.e;
            if (bannerAdapter2 != null) {
                bannerAdapter2.c(list);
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
        this.f229f.a(false);
    }

    public void setData(List<glide.r_.a.q.u.a> list, int i) {
        if (list.size() > 0 && this.a.getAdapter() == null) {
            BannerAdapter bannerAdapter = new BannerAdapter(getContext(), new ArrayList(), this.f229f);
            this.e = bannerAdapter;
            bannerAdapter.b(this.g);
            this.e.d(this.l);
            this.e.e(this.n);
            this.a.setAdapter(this.e);
        }
        if (this.e == null || list.size() <= 0) {
            this.c.clear();
            BannerAdapter bannerAdapter2 = this.e;
            if (bannerAdapter2 != null) {
                bannerAdapter2.c(list);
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
        this.b.postDelayed(new c(i), 80L);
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
        this.f229f.a(false);
    }

    public void setLoopTime(long j) {
        this.j = j * 1000;
        if (this.k) {
            this.f229f.a(false);
        } else {
            this.f229f.b();
        }
    }

    public void setMyLL(MyLL myLL) {
        this.o = myLL;
    }

    public void setNest(boolean z) {
        this.p = z;
    }

    public void setOnPageChangeListener(e eVar) {
        this.h = eVar;
    }

    public void setShowPlaceholder(boolean z) {
        this.l = z;
    }

    public void setTemporaryAdd(boolean z) {
        this.q = z;
    }

    public void setZbBanner(boolean z) {
        this.n = z;
    }

    public void setZbSettingConfig(ZbSettingConfig zbSettingConfig) {
        this.m = zbSettingConfig;
    }
}

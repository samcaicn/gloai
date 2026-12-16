package com.luxin.yichuang.view;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.luxin.yichuang.R;
import f.g.a.b;
import f.g.a.n.e;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class AutoViewPager extends FrameLayout {
    public View a;
    public VerticalViewPager b;
    public PagerAdapter c;
    public boolean d;
    public ViewPager.OnPageChangeListener e;

    /* renamed from: f, reason: collision with root package name */
    public a f164f;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class AutoAdapter<T> extends PagerAdapter implements View.OnClickListener {
        public List<T> a;
        public Context b;

        public void a(View view, int i) {
        }

        public void destroyItem(@NonNull ViewGroup viewGroup, int i, @NonNull Object obj) {
            viewGroup.removeView((View) obj);
        }

        public int getCount() {
            List<T> list = this.a;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        public int getItemPosition(@NonNull Object obj) {
            return -2;
        }

        @NonNull
        public Object instantiateItem(@NonNull ViewGroup viewGroup, int i) {
            ImageView imageView = new ImageView(this.b);
            viewGroup.addView(imageView);
            b.u(this.b).s(this.a.get(i)).q0(new e().d()).A0(imageView);
            imageView.setTag(R.id.auto_id, Integer.valueOf(i));
            imageView.setOnClickListener(this);
            return imageView;
        }

        public boolean isViewFromObject(@NonNull View view, @NonNull Object obj) {
            return view == obj;
        }

        public void notifyDataSetChanged() {
            super.notifyDataSetChanged();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a(view, ((Integer) view.getTag(R.id.auto_id)).intValue());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class a extends Handler {
        public static int c = 5000;
        public ViewPager a;
        public boolean b;

        public a(ViewPager viewPager) {
            this.a = viewPager;
        }

        public void a() {
            this.b = false;
            if (hasMessages(100)) {
                return;
            }
            sendEmptyMessageDelayed(100, c);
        }

        public void b() {
            this.b = true;
            while (hasMessages(100)) {
                removeMessages(100);
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what != 100) {
                removeMessages(100);
                return;
            }
            if (!this.b) {
                sendEmptyMessageDelayed(100, c);
                int currentItem = this.a.getCurrentItem() + 1;
                if (currentItem >= this.a.getAdapter().getCount()) {
                    currentItem = 0;
                }
                this.a.setCurrentItem(currentItem);
                return;
            }
            removeMessages(100);
        }
    }

    public AutoViewPager(@NonNull Context context) {
        this(context, null);
    }

    public final void a(Context context, AttributeSet attributeSet, int i) {
        View inflate = LayoutInflater.from(context).inflate(R.layout.auto_viewpager, (ViewGroup) this, true);
        this.a = inflate;
        this.b = (VerticalViewPager) inflate.findViewById(R.id.pager);
        this.f164f = new a(this.b);
        if (this.d) {
            b();
        }
        this.b.addOnPageChangeListener(this.e);
    }

    public void b() {
        this.f164f.a();
    }

    public void c() {
        this.f164f.b();
    }

    public PagerAdapter getAdapter() {
        return this.c;
    }

    public void setAdapter(PagerAdapter pagerAdapter) {
        this.c = pagerAdapter;
        this.b.setAdapter(pagerAdapter);
    }

    public void setCanAuto(boolean z) {
        this.d = z;
        if (z) {
            return;
        }
        c();
    }

    public void setPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.e = onPageChangeListener;
        VerticalViewPager verticalViewPager = this.b;
        if (verticalViewPager != null) {
            verticalViewPager.addOnPageChangeListener(onPageChangeListener);
        }
    }

    public AutoViewPager(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public AutoViewPager(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = true;
        a(context, attributeSet, i);
    }
}

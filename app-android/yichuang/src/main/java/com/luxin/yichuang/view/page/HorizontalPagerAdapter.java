package com.luxin.yichuang.view.page;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import com.luxin.yichuang.R;
import f.r.a.q.w.d;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class HorizontalPagerAdapter extends PagerAdapter {
    public final d.a[] a;
    public LayoutInflater b;
    public boolean c;

    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        viewGroup.removeView((View) obj);
    }

    public int getCount() {
        if (this.c) {
            return 6;
        }
        return this.a.length;
    }

    public int getItemPosition(Object obj) {
        return -2;
    }

    public Object instantiateItem(ViewGroup viewGroup, int i) {
        View view;
        if (this.c) {
            view = this.b.inflate(R.layout.two_way_item, viewGroup, false);
        } else {
            View inflate = this.b.inflate(R.layout.item, viewGroup, false);
            d.a(inflate, this.a[i]);
            view = inflate;
        }
        viewGroup.addView(view);
        return view;
    }

    public boolean isViewFromObject(View view, Object obj) {
        return view.equals(obj);
    }
}

package f.r.a.q.w;

import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;

/* compiled from: InfiniteCyclePagerAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class a extends PagerAdapter {
    public final PagerAdapter a;
    public InterfaceC0209a b;

    /* compiled from: InfiniteCyclePagerAdapter.java */
    /* renamed from: f.r.a.q.w.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface InterfaceC0209a {
        void a();
    }

    public a(PagerAdapter pagerAdapter) {
        this.a = pagerAdapter;
    }

    public PagerAdapter a() {
        return this.a;
    }

    public int b(int i) {
        return i % this.a.getCount();
    }

    public void c(InterfaceC0209a interfaceC0209a) {
        this.b = interfaceC0209a;
    }

    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        this.a.destroyItem(viewGroup, b(i), obj);
    }

    public void finishUpdate(ViewGroup viewGroup) {
        this.a.finishUpdate(viewGroup);
    }

    public int getCount() {
        return this.a.getCount() == 0 ? 0 : 10000000;
    }

    public int getItemPosition(Object obj) {
        return this.a.getItemPosition(obj);
    }

    public CharSequence getPageTitle(int i) {
        return this.a.getPageTitle(b(i));
    }

    public float getPageWidth(int i) {
        return this.a.getPageWidth(b(i));
    }

    public Object instantiateItem(ViewGroup viewGroup, int i) {
        return this.a.instantiateItem(viewGroup, b(i));
    }

    public boolean isViewFromObject(View view, Object obj) {
        return this.a.isViewFromObject(view, obj);
    }

    public void notifyDataSetChanged() {
        this.a.notifyDataSetChanged();
        InterfaceC0209a interfaceC0209a = this.b;
        if (interfaceC0209a != null) {
            interfaceC0209a.a();
        }
    }

    public void registerDataSetObserver(DataSetObserver dataSetObserver) {
        this.a.registerDataSetObserver(dataSetObserver);
    }

    public void restoreState(Parcelable parcelable, ClassLoader classLoader) {
        this.a.restoreState(parcelable, classLoader);
    }

    public Parcelable saveState() {
        return this.a.saveState();
    }

    public void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
        this.a.setPrimaryItem(viewGroup, i, obj);
    }

    public void startUpdate(ViewGroup viewGroup) {
        this.a.startUpdate(viewGroup);
    }

    public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
        this.a.unregisterDataSetObserver(dataSetObserver);
    }
}

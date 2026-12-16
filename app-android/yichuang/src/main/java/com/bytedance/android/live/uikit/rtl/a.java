package com.bytedance.android.live.uikit.rtl;

import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: DelegatingPagerAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a extends PagerAdapter {
    private final PagerAdapter a;

    public a(PagerAdapter pagerAdapter) {
        this.a = pagerAdapter;
        pagerAdapter.registerDataSetObserver(new C0031a());
    }

    public PagerAdapter a() {
        return this.a;
    }

    public int getCount() {
        return this.a.getCount();
    }

    public void startUpdate(ViewGroup viewGroup) {
        this.a.startUpdate(viewGroup);
    }

    public Object instantiateItem(ViewGroup viewGroup, int i) {
        return this.a.instantiateItem(viewGroup, i);
    }

    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        this.a.destroyItem(viewGroup, i, obj);
    }

    public void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
        this.a.setPrimaryItem(viewGroup, i, obj);
    }

    public void finishUpdate(ViewGroup viewGroup) {
        this.a.finishUpdate(viewGroup);
    }

    @Deprecated
    public void startUpdate(View view) {
        this.a.startUpdate(view);
    }

    @Deprecated
    public Object instantiateItem(View view, int i) {
        return this.a.instantiateItem(view, i);
    }

    @Deprecated
    public void destroyItem(View view, int i, Object obj) {
        this.a.destroyItem(view, i, obj);
    }

    @Deprecated
    public void setPrimaryItem(View view, int i, Object obj) {
        this.a.setPrimaryItem(view, i, obj);
    }

    @Deprecated
    public void finishUpdate(View view) {
        this.a.finishUpdate(view);
    }

    public boolean isViewFromObject(View view, Object obj) {
        return this.a.isViewFromObject(view, obj);
    }

    public Parcelable saveState() {
        return this.a.saveState();
    }

    public void restoreState(Parcelable parcelable, ClassLoader classLoader) {
        this.a.restoreState((Parcelable) ZeusTransformUtils.wrapperContextForParams(parcelable, Parcelable.class, "com.byted.broadcast.lite"), classLoader);
    }

    public int getItemPosition(Object obj) {
        return this.a.getItemPosition(obj);
    }

    public void notifyDataSetChanged() {
        this.a.notifyDataSetChanged();
    }

    void b() {
        super.notifyDataSetChanged();
    }

    public void registerDataSetObserver(DataSetObserver dataSetObserver) {
        this.a.registerDataSetObserver(dataSetObserver);
    }

    public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
        this.a.unregisterDataSetObserver(dataSetObserver);
    }

    public CharSequence getPageTitle(int i) {
        return this.a.getPageTitle(i);
    }

    public float getPageWidth(int i) {
        return this.a.getPageWidth(i);
    }

    /* compiled from: DelegatingPagerAdapter.java */
    /* renamed from: com.bytedance.android.live.uikit.rtl.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private static class C0031a extends DataSetObserver {
        final a a;

        private C0031a(a aVar) {
            this.a = aVar;
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            a aVar = this.a;
            if (aVar != null) {
                aVar.b();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            onChanged();
        }
    }
}

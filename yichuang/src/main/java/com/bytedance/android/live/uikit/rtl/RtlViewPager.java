package com.bytedance.android.live.uikit.rtl;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.os.ParcelableCompat;
import androidx.core.os.ParcelableCompatCreatorCallbacks;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class RtlViewPager extends ViewPager {
    private int a;
    private HashMap<ViewPager.OnPageChangeListener, b> b;

    public RtlViewPager(Context context, AttributeSet attributeSet) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"));
        this.a = 0;
        this.b = new HashMap<>();
    }

    public void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        int i2 = i != 1 ? 0 : 1;
        if (i2 != this.a) {
            PagerAdapter adapter = super.getAdapter();
            int currentItem = adapter != null ? getCurrentItem() : 0;
            this.a = i2;
            if (adapter != null) {
                adapter.notifyDataSetChanged();
                setCurrentItem(currentItem);
            }
        }
    }

    public void setAdapter(PagerAdapter pagerAdapter) {
        if (pagerAdapter != null) {
            pagerAdapter = new a(pagerAdapter);
        }
        super.setAdapter(pagerAdapter);
        setCurrentItem(0);
    }

    public PagerAdapter getAdapter() {
        a aVar = (a) ZeusTransformUtils.preCheckCast(super.getAdapter(), a.class, "com.byted.broadcast.lite");
        if (aVar == null) {
            return null;
        }
        return aVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a() {
        return this.a == 1;
    }

    public int getCurrentItem() {
        int currentItem = super.getCurrentItem();
        return (super.getAdapter() == null || !a()) ? currentItem : (r1.getCount() - currentItem) - 1;
    }

    public void setCurrentItem(int i, boolean z) {
        PagerAdapter adapter = super.getAdapter();
        if (adapter != null && a()) {
            i = (adapter.getCount() - i) - 1;
        }
        super.setCurrentItem(i, z);
    }

    public void setCurrentItem(int i) {
        PagerAdapter adapter = super.getAdapter();
        if (adapter != null && a()) {
            i = (adapter.getCount() - i) - 1;
        }
        super.setCurrentItem(i);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class c implements Parcelable {
        public static final Parcelable.Creator<c> CREATOR = ParcelableCompat.newCreator(new ParcelableCompatCreatorCallbacks<c>() { // from class: com.bytedance.android.live.uikit.rtl.RtlViewPager.c.1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public c createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new c(parcel, classLoader);
            }

            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public c[] newArray(int i) {
                return new c[i];
            }
        });
        private final Parcelable a;
        private final int b;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        private c(Parcelable parcelable, int i) {
            this.a = (Parcelable) ZeusTransformUtils.wrapperContextForParams(parcelable, Parcelable.class, "com.byted.broadcast.lite");
            this.b = i;
        }

        private c(Parcel parcel, ClassLoader classLoader) {
            this.a = parcel.readParcelable(classLoader == null ? getClass().getClassLoader() : classLoader);
            this.b = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.a, i);
            parcel.writeInt(this.b);
        }
    }

    public Parcelable onSaveInstanceState() {
        return new c(super.onSaveInstanceState(), this.a);
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2 = (Parcelable) ZeusTransformUtils.wrapperContextForParams(parcelable, Parcelable.class, "com.byted.broadcast.lite");
        if (!ZeusTransformUtils.instanceOf(parcelable2, c.class)) {
            super.onRestoreInstanceState(parcelable2);
            return;
        }
        c cVar = (c) ZeusTransformUtils.preCheckCast(parcelable2, c.class, "com.byted.broadcast.lite");
        this.a = cVar.b;
        super.onRestoreInstanceState(cVar.a);
    }

    public void setOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        super.setOnPageChangeListener(new b(this, (ViewPager.OnPageChangeListener) ZeusTransformUtils.wrapperContextForParams(onPageChangeListener, ViewPager.OnPageChangeListener.class, "com.byted.broadcast.lite")));
    }

    public void addOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        ViewPager.OnPageChangeListener onPageChangeListener2 = (ViewPager.OnPageChangeListener) ZeusTransformUtils.wrapperContextForParams(onPageChangeListener, ViewPager.OnPageChangeListener.class, "com.byted.broadcast.lite");
        b bVar = new b(this, onPageChangeListener2);
        this.b.put(onPageChangeListener2, bVar);
        super.addOnPageChangeListener(bVar);
    }

    public void removeOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        b bVar = (b) ZeusTransformUtils.preCheckCast(this.b.remove((ViewPager.OnPageChangeListener) ZeusTransformUtils.wrapperContextForParams(onPageChangeListener, ViewPager.OnPageChangeListener.class, "com.byted.broadcast.lite")), b.class, "com.byted.broadcast.lite");
        if (bVar != null) {
            super.removeOnPageChangeListener(bVar);
        }
    }

    public void clearOnPageChangeListeners() {
        super.clearOnPageChangeListeners();
        this.b.clear();
    }

    public void onMeasure(int i, int i2) {
        if (View.MeasureSpec.getMode(i2) == 0) {
            int i3 = 0;
            for (int i4 = 0; i4 < getChildCount(); i4++) {
                View childAt = getChildAt(i4);
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(0, 0));
                int measuredHeight = childAt.getMeasuredHeight();
                if (measuredHeight > i3) {
                    i3 = measuredHeight;
                }
            }
            i2 = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
        }
        super.onMeasure(i, i2);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private class b implements ViewPager.OnPageChangeListener {
        final /* synthetic */ RtlViewPager a;
        private final ViewPager.OnPageChangeListener b;

        public b(RtlViewPager rtlViewPager, ViewPager.OnPageChangeListener onPageChangeListener) {
            ViewPager.OnPageChangeListener onPageChangeListener2 = (ViewPager.OnPageChangeListener) ZeusTransformUtils.wrapperContextForParams(onPageChangeListener, ViewPager.OnPageChangeListener.class, "com.byted.broadcast.lite");
            this.a = rtlViewPager;
            this.b = onPageChangeListener2;
        }

        public void onPageScrolled(int i, float f, int i2) {
            int width = this.a.getWidth();
            PagerAdapter adapter = RtlViewPager.super.getAdapter();
            if (this.a.a() && adapter != null) {
                int count = adapter.getCount();
                float f2 = width;
                int pageWidth = ((int) ((1.0f - adapter.getPageWidth(i)) * f2)) + i2;
                while (i < count && pageWidth > 0) {
                    i++;
                    pageWidth -= (int) (adapter.getPageWidth(i) * f2);
                }
                i = (count - i) - 1;
                i2 = -pageWidth;
                f = i2 / (f2 * adapter.getPageWidth(i));
            }
            this.b.onPageScrolled(i, f, i2);
        }

        public void onPageSelected(int i) {
            PagerAdapter adapter = RtlViewPager.super.getAdapter();
            if (this.a.a() && adapter != null) {
                i = (adapter.getCount() - i) - 1;
            }
            this.b.onPageSelected(i);
        }

        public void onPageScrollStateChanged(int i) {
            this.b.onPageScrollStateChanged(i);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private class a extends com.bytedance.android.live.uikit.rtl.a {
        public a(PagerAdapter pagerAdapter) {
            super(pagerAdapter);
        }

        @Override // com.bytedance.android.live.uikit.rtl.a
        public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
            if (RtlViewPager.this.a()) {
                i = (getCount() - i) - 1;
            }
            super.destroyItem(viewGroup, i, obj);
        }

        @Override // com.bytedance.android.live.uikit.rtl.a
        public void destroyItem(View view, int i, Object obj) {
            if (RtlViewPager.this.a()) {
                i = (getCount() - i) - 1;
            }
            super.destroyItem(view, i, obj);
        }

        @Override // com.bytedance.android.live.uikit.rtl.a
        public int getItemPosition(Object obj) {
            int itemPosition = super.getItemPosition(obj);
            if (!RtlViewPager.this.a()) {
                return itemPosition;
            }
            if (itemPosition == -1 || itemPosition == -2) {
                return -2;
            }
            return (getCount() - itemPosition) - 1;
        }

        @Override // com.bytedance.android.live.uikit.rtl.a
        public CharSequence getPageTitle(int i) {
            if (RtlViewPager.this.a()) {
                i = (getCount() - i) - 1;
            }
            return super.getPageTitle(i);
        }

        @Override // com.bytedance.android.live.uikit.rtl.a
        public float getPageWidth(int i) {
            if (RtlViewPager.this.a()) {
                i = (getCount() - i) - 1;
            }
            return super.getPageWidth(i);
        }

        @Override // com.bytedance.android.live.uikit.rtl.a
        public Object instantiateItem(ViewGroup viewGroup, int i) {
            if (RtlViewPager.this.a()) {
                i = (getCount() - i) - 1;
            }
            return super.instantiateItem(viewGroup, i);
        }

        @Override // com.bytedance.android.live.uikit.rtl.a
        public Object instantiateItem(View view, int i) {
            if (RtlViewPager.this.a()) {
                i = (getCount() - i) - 1;
            }
            return super.instantiateItem(view, i);
        }

        @Override // com.bytedance.android.live.uikit.rtl.a
        public void setPrimaryItem(View view, int i, Object obj) {
            if (RtlViewPager.this.a()) {
                i = (getCount() - i) - 1;
            }
            super.setPrimaryItem(view, i, obj);
        }

        @Override // com.bytedance.android.live.uikit.rtl.a
        public void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
            if (RtlViewPager.this.a()) {
                i = (getCount() - i) - 1;
            }
            super.setPrimaryItem(viewGroup, i, obj);
        }
    }
}

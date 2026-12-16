package com.bytedance.android.livesdk.feed.drawercategory.ui;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.HorizontalScrollView;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.utils.l;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Locale;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveDrawerPagerSlidingTabStrip extends HorizontalScrollView {
    private static final int[] a = {R.attr.textSize, R.attr.textColor};
    private ColorStateList A;
    private Typeface B;
    private int C;
    private ColorStateList D;
    private int E;
    private int F;
    private int G;
    private Locale H;
    private int I;
    private int J;
    private int K;
    private SparseArray<String> L;
    private SparseArray<String> M;
    private SparseArray<String> N;
    private d O;
    private int P;
    private int Q;
    private LinearLayout.LayoutParams b;
    private LinearLayout.LayoutParams c;
    private final e d;
    private ViewPager.OnPageChangeListener e;
    private LinearLayout f;
    private ViewPager g;
    private int h;
    private int i;
    private float j;
    private Paint k;
    private Paint l;
    private int m;
    private int n;
    private int o;
    private int p;
    private int q;
    private boolean r;
    private boolean s;
    private int t;
    private int u;
    private int v;
    private int w;
    private int x;
    private int y;
    private int z;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        View a(Context context, int i);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface b {
        int a(int i);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface d {
        void a(int i);
    }

    public LiveDrawerPagerSlidingTabStrip(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LiveDrawerPagerSlidingTabStrip(android.content.Context r9, android.util.AttributeSet r10, int r11) {
        /*
            Method dump skipped, instructions count: 654
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.feed.drawercategory.ui.LiveDrawerPagerSlidingTabStrip.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public void setIconResId(int i) {
        this.K = i;
    }

    public void setIndicatorBottomMargin(int i) {
        this.P = i;
    }

    public ViewPager getPager() {
        return this.g;
    }

    public void setViewPager(ViewPager viewPager) {
        this.g = viewPager;
        if (viewPager.getAdapter() == null) {
            throw new IllegalStateException("ViewPager does not have adapter INSTANCE.");
        }
        viewPager.setOnPageChangeListener(this.d);
        a();
    }

    public void setOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.e = (ViewPager.OnPageChangeListener) ZeusTransformUtils.wrapperContextForParams(onPageChangeListener, ViewPager.OnPageChangeListener.class, "com.byted.broadcast.lite");
    }

    public void a() {
        this.f.removeAllViews();
        this.h = this.g.getAdapter().getCount();
        for (int i = 0; i < this.h; i++) {
            if (ZeusTransformUtils.instanceOf(this.g.getAdapter(), a.class)) {
                a(i, ((a) ZeusTransformUtils.preCheckCast(this.g.getAdapter(), a.class, "com.byted.broadcast.lite")).a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), i));
            } else if (ZeusTransformUtils.instanceOf(this.g.getAdapter(), b.class)) {
                a(i, ((b) ZeusTransformUtils.preCheckCast(this.g.getAdapter(), b.class, "com.byted.broadcast.lite")).a(i));
            } else {
                CharSequence pageTitle = this.g.getAdapter().getPageTitle(i);
                if (pageTitle != null) {
                    a(i, pageTitle.toString());
                }
            }
        }
        b();
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.android.livesdk.feed.drawercategory.ui.LiveDrawerPagerSlidingTabStrip.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                if (Build.VERSION.SDK_INT < 16) {
                    LiveDrawerPagerSlidingTabStrip.this.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                } else {
                    LiveDrawerPagerSlidingTabStrip.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                }
                LiveDrawerPagerSlidingTabStrip liveDrawerPagerSlidingTabStrip = LiveDrawerPagerSlidingTabStrip.this;
                liveDrawerPagerSlidingTabStrip.i = liveDrawerPagerSlidingTabStrip.g.getCurrentItem();
                LiveDrawerPagerSlidingTabStrip liveDrawerPagerSlidingTabStrip2 = LiveDrawerPagerSlidingTabStrip.this;
                liveDrawerPagerSlidingTabStrip2.a(liveDrawerPagerSlidingTabStrip2.i, true);
                LiveDrawerPagerSlidingTabStrip liveDrawerPagerSlidingTabStrip3 = LiveDrawerPagerSlidingTabStrip.this;
                liveDrawerPagerSlidingTabStrip3.b(liveDrawerPagerSlidingTabStrip3.i, 0);
            }
        });
    }

    private void a(int i, String str) {
        View inflate;
        c cVar = new c();
        if (this.I > 0 && this.J > 0) {
            inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), this.I, (ViewGroup) null, false, "com.byted.broadcast.lite");
            cVar.a = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(this.J), TextView.class, "com.byted.broadcast.lite");
            cVar.c = inflate.findViewById(this.K);
        } else {
            inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(com.byted.broadcast.lite.R.layout.ttlive_item_pager_sliding_tab_strip, "layout", "ttlive_item_pager_sliding_tab_strip"), (ViewGroup) null, false, "com.byted.broadcast.lite");
            cVar.a = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(com.byted.broadcast.lite.R.id.text, "id", "text")), TextView.class, "com.byted.broadcast.lite");
            cVar.b = inflate.findViewById(ZeusTransformUtils.mapRes(com.byted.broadcast.lite.R.id.dot, "id", "dot"));
            cVar.b.setVisibility(8);
            cVar.c = inflate.findViewById(ZeusTransformUtils.mapRes(com.byted.broadcast.lite.R.id.icon, "id", "icon"));
            cVar.c.setVisibility(8);
        }
        cVar.a.setText(str);
        cVar.a.setGravity(17);
        cVar.a.setSingleLine();
        inflate.setTag(cVar);
        a(i, inflate);
    }

    private void a(int i, int i2) {
        ImageButton imageButton = new ImageButton((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        imageButton.setImageResource(i2);
        a(i, imageButton);
    }

    private void a(final int i, View view) {
        view.setFocusable(true);
        view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.feed.drawercategory.ui.LiveDrawerPagerSlidingTabStrip.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (LiveDrawerPagerSlidingTabStrip.this.O != null) {
                    LiveDrawerPagerSlidingTabStrip.this.O.a(i);
                }
                LiveDrawerPagerSlidingTabStrip.this.g.setCurrentItem(i);
            }
        });
        int i2 = this.x;
        view.setPadding(i2, 0, i2, 0);
        if (Build.VERSION.SDK_INT >= 17 && com.bytedance.android.live.uikit.c.b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            int i3 = this.x;
            view.setPaddingRelative(i3, 0, i3, 0);
        }
        this.f.addView(view, i, this.r ? this.c : this.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        int i = 0;
        while (i < this.h) {
            View childAt = this.f.getChildAt(i);
            childAt.setBackgroundResource(this.G);
            Object tag = childAt.getTag();
            if (ZeusTransformUtils.instanceOf(tag, c.class)) {
                c cVar = (c) ZeusTransformUtils.preCheckCast(tag, c.class, "com.byted.broadcast.lite");
                cVar.a.setTextSize(0, b(this.i == i));
                cVar.a.setTypeface(this.B, this.E);
                cVar.a.setTextColor(a(i == this.i));
            }
            i++;
        }
    }

    private ColorStateList a(boolean z) {
        return z ? this.D : this.A;
    }

    private int b(boolean z) {
        return z ? this.C : this.z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i, int i2) {
        View childAt;
        int left;
        if (this.h == 0 || (childAt = this.f.getChildAt(i)) == null) {
            return;
        }
        if (com.bytedance.android.live.uikit.c.b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            left = childAt.getLeft() - i2;
        } else {
            left = childAt.getLeft() + i2;
        }
        if (i > 0 || i2 > 0) {
            left -= this.t;
        }
        if (left != this.F) {
            this.F = left;
            scrollTo(left, 0);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i;
        super.onDraw(canvas);
        if (isInEditMode() || this.h == 0) {
            return;
        }
        int height = getHeight();
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.N.get(this.i), CharSequence.class, "com.byted.broadcast.lite"))) {
            this.k.setColor(an.a((String) ZeusTransformUtils.preCheckCast(this.N.get(this.i), String.class, "com.byted.broadcast.lite"), this.o));
        } else {
            this.k.setColor(this.o);
        }
        View childAt = this.f.getChildAt(this.i);
        float left = childAt.getLeft();
        float right = childAt.getRight();
        if (this.j > 0.0f && (i = this.i) < this.h - 1) {
            View childAt2 = this.f.getChildAt(i + 1);
            float left2 = childAt2.getLeft();
            float right2 = childAt2.getRight();
            float f2 = this.j;
            left = (left2 * f2) + ((1.0f - f2) * left);
            right = (right2 * f2) + ((1.0f - f2) * right);
        }
        int i2 = this.m;
        if (i2 != 0) {
            float f3 = ((right - left) - i2) / 2.0f;
            left += f3;
            right -= f3;
        }
        float f4 = right;
        float f5 = left;
        if (this.n > 0 && Build.VERSION.SDK_INT > 21) {
            int i3 = height - this.u;
            int i4 = this.P;
            int i5 = this.n;
            canvas.drawRoundRect(f5, i3 - i4, f4, height - i4, i5, i5, this.k);
        } else {
            int i6 = height - this.u;
            int i7 = this.P;
            canvas.drawRect(f5, i6 - i7, f4, height - i7, this.k);
        }
        this.k.setColor(this.p);
        canvas.drawRect(0.0f, height - this.v, this.f.getWidth(), height, this.k);
        this.l.setColor(this.q);
        for (int i8 = 0; i8 < this.h - 1; i8++) {
            View childAt3 = this.f.getChildAt(i8);
            canvas.drawLine(childAt3.getRight(), this.w, childAt3.getRight(), height - this.w, this.l);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private class e implements ViewPager.OnPageChangeListener {
        private e() {
        }

        public void onPageScrolled(int i, float f, int i2) {
            LiveDrawerPagerSlidingTabStrip.this.j = f;
            LiveDrawerPagerSlidingTabStrip.this.b(i, (int) (r0.f.getChildAt(i).getWidth() * f));
            LiveDrawerPagerSlidingTabStrip.this.invalidate();
            if (LiveDrawerPagerSlidingTabStrip.this.e != null) {
                LiveDrawerPagerSlidingTabStrip.this.e.onPageScrolled(i, f, i2);
            }
        }

        public void onPageScrollStateChanged(int i) {
            if (i == 0) {
                LiveDrawerPagerSlidingTabStrip liveDrawerPagerSlidingTabStrip = LiveDrawerPagerSlidingTabStrip.this;
                liveDrawerPagerSlidingTabStrip.b(liveDrawerPagerSlidingTabStrip.g.getCurrentItem(), 0);
            }
            if (LiveDrawerPagerSlidingTabStrip.this.e != null) {
                LiveDrawerPagerSlidingTabStrip.this.e.onPageScrollStateChanged(i);
            }
        }

        public void onPageSelected(int i) {
            LiveDrawerPagerSlidingTabStrip.this.i = i;
            if (LiveDrawerPagerSlidingTabStrip.this.e != null) {
                LiveDrawerPagerSlidingTabStrip.this.e.onPageSelected(i);
            }
            LiveDrawerPagerSlidingTabStrip.this.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, boolean z) {
        int childCount = this.f.getChildCount();
        if (childCount != 0 && i >= 0 && i < childCount) {
            View childAt = this.f.getChildAt(i);
            childAt.setSelected(z);
            Object tag = childAt.getTag();
            if (ZeusTransformUtils.instanceOf(tag, c.class)) {
                c cVar = (c) ZeusTransformUtils.preCheckCast(tag, c.class, "com.byted.broadcast.lite");
                if (z) {
                    String str = (String) ZeusTransformUtils.preCheckCast(this.L.get(i), String.class, "com.byted.broadcast.lite");
                    if (!TextUtils.isEmpty(str) && ZeusTransformUtils.instanceOf(cVar.c, HSImageView.class)) {
                        cVar.c.setVisibility(0);
                        l.a((HSImageView) ZeusTransformUtils.preCheckCast(cVar.c, HSImageView.class, "com.byted.broadcast.lite"), str);
                    }
                    if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.N.get(i), CharSequence.class, "com.byted.broadcast.lite"))) {
                        cVar.a.setTextColor(an.a((String) ZeusTransformUtils.preCheckCast(this.N.get(i), String.class, "com.byted.broadcast.lite"), this.o));
                    }
                } else {
                    String str2 = (String) ZeusTransformUtils.preCheckCast(this.M.get(i), String.class, "com.byted.broadcast.lite");
                    if (!TextUtils.isEmpty(str2) && ZeusTransformUtils.instanceOf(cVar.c, HSImageView.class)) {
                        cVar.c.setVisibility(0);
                        l.a((HSImageView) ZeusTransformUtils.preCheckCast(cVar.c, HSImageView.class, "com.byted.broadcast.lite"), str2);
                    }
                    cVar.a.setTextColor(this.A);
                }
                if (this.Q == 1) {
                    if (z) {
                        cVar.a.setTypeface(Typeface.DEFAULT_BOLD);
                    } else {
                        cVar.a.setTypeface(Typeface.DEFAULT);
                    }
                }
            }
        }
    }

    public void setTextSelectedStyle(int i) {
        this.Q = i;
    }

    public void setIndicatorColor(int i) {
        this.o = i;
        invalidate();
    }

    public void setIndicatorColorResource(int i) {
        this.o = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(i);
        invalidate();
    }

    public int getIndicatorColor() {
        return this.o;
    }

    public void setIndicatorHeight(int i) {
        this.u = i;
        invalidate();
    }

    public int getIndicatorHeight() {
        return this.u;
    }

    public void setUnderlineColor(int i) {
        this.p = i;
        invalidate();
    }

    public void setUnderlineColorResource(int i) {
        this.p = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(i);
        invalidate();
    }

    public int getUnderlineColor() {
        return this.p;
    }

    public void setDividerColor(int i) {
        this.q = i;
        invalidate();
    }

    public void setDividerColorResource(int i) {
        this.q = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(i);
        invalidate();
    }

    public int getDividerColor() {
        return this.q;
    }

    public void setUnderlineHeight(int i) {
        this.v = i;
        invalidate();
    }

    public int getUnderlineHeight() {
        return this.v;
    }

    public void setDividerPadding(int i) {
        this.w = i;
        invalidate();
    }

    public int getDividerPadding() {
        return this.w;
    }

    public void setScrollOffset(int i) {
        this.t = i;
        invalidate();
    }

    public int getScrollOffset() {
        return this.t;
    }

    public void setShouldExpand(boolean z) {
        this.r = z;
        requestLayout();
    }

    public boolean getShouldExpand() {
        return this.r;
    }

    public void setAllCaps(boolean z) {
        this.s = z;
    }

    public void setTextSize(int i) {
        this.z = i;
        b();
    }

    public int getTextSize() {
        return this.z;
    }

    public void setTextColor(int i) {
        this.A = ColorStateList.valueOf(i);
        b();
    }

    public void setTextColorResource(int i) {
        this.A = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColorStateList(i);
        b();
    }

    public ColorStateList getTextColor() {
        return this.A;
    }

    public void setTabBackground(int i) {
        this.G = i;
    }

    public int getTabBackground() {
        return this.G;
    }

    public void setTabPaddingLeftRight(int i) {
        this.x = i;
        b();
    }

    public int getTabPaddingLeftRight() {
        return this.x;
    }

    public int getIndicatorWidth() {
        return this.m;
    }

    public void setIndicatorWidth(int i) {
        this.m = i;
        b();
    }

    public void setIndicatorRadius(int i) {
        this.n = i;
        b();
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        f fVar = (f) ZeusTransformUtils.preCheckCast((Parcelable) ZeusTransformUtils.wrapperContextForParams(parcelable, Parcelable.class, "com.byted.broadcast.lite"), f.class, "com.byted.broadcast.lite");
        super.onRestoreInstanceState(fVar.getSuperState());
        this.i = fVar.a;
        requestLayout();
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public Parcelable onSaveInstanceState() {
        f fVar = new f(super.onSaveInstanceState());
        fVar.a = this.i;
        return fVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class f extends View.BaseSavedState {
        public static final Parcelable.Creator<f> CREATOR = new Parcelable.Creator<f>() { // from class: com.bytedance.android.livesdk.feed.drawercategory.ui.LiveDrawerPagerSlidingTabStrip.f.1
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public f createFromParcel(Parcel parcel) {
                return new f(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public f[] newArray(int i) {
                return new f[i];
            }
        };
        int a;

        f(Parcelable parcelable) {
            super((Parcelable) ZeusTransformUtils.wrapperContextForParams(parcelable, Parcelable.class, "com.byted.broadcast.lite"));
        }

        private f(Parcel parcel) {
            super(parcel);
            this.a = parcel.readInt();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class c {
        TextView a;
        View b;
        View c;

        c() {
        }
    }

    public void setOnTabClickListener(d dVar) {
        this.O = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
    }
}

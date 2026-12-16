package com.bytedance.android.live.effect.base;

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
import com.bytedance.android.livesdk.chatroom.n.l;
import com.facebook.drawee.view.SimpleDraweeView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Locale;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class LiveEffectPagerSlidingTabStrip extends HorizontalScrollView {

    /* renamed from: a, reason: collision with root package name */
    private static final int[] f3830a = {R.attr.textSize, R.attr.textColor};
    private ColorStateList A;
    private Typeface B;
    private int C;
    private int D;
    private int E;
    private Locale F;
    private int G;
    private int H;
    private int I;
    private SparseArray<String> J;
    private SparseArray<String> K;
    private SparseArray<String> L;
    private int M;
    private int N;

    /* renamed from: b, reason: collision with root package name */
    private LinearLayout.LayoutParams f3831b;

    /* renamed from: c, reason: collision with root package name */
    private LinearLayout.LayoutParams f3832c;
    private final d d;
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

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface a {
        View a(Context context, int i);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface b {
        int a(int i);
    }

    public LiveEffectPagerSlidingTabStrip(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LiveEffectPagerSlidingTabStrip(android.content.Context r8, android.util.AttributeSet r9, int r10) {
        /*
            Method dump skipped, instructions count: 612
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.base.LiveEffectPagerSlidingTabStrip.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public void setIconResId(int i) {
        this.I = i;
    }

    public void setIndicatorBottomMargin(int i) {
        this.M = i;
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
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.android.live.effect.base.LiveEffectPagerSlidingTabStrip.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                if (Build.VERSION.SDK_INT < 16) {
                    LiveEffectPagerSlidingTabStrip.this.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                } else {
                    LiveEffectPagerSlidingTabStrip.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                }
                LiveEffectPagerSlidingTabStrip liveEffectPagerSlidingTabStrip = LiveEffectPagerSlidingTabStrip.this;
                liveEffectPagerSlidingTabStrip.i = liveEffectPagerSlidingTabStrip.g.getCurrentItem();
                LiveEffectPagerSlidingTabStrip liveEffectPagerSlidingTabStrip2 = LiveEffectPagerSlidingTabStrip.this;
                liveEffectPagerSlidingTabStrip2.a(liveEffectPagerSlidingTabStrip2.i, true);
                LiveEffectPagerSlidingTabStrip liveEffectPagerSlidingTabStrip3 = LiveEffectPagerSlidingTabStrip.this;
                liveEffectPagerSlidingTabStrip3.b(liveEffectPagerSlidingTabStrip3.i, 0);
            }
        });
    }

    private void a(int i, String str) {
        View inflate;
        c cVar = new c();
        if (this.G > 0 && this.H > 0) {
            inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), this.G, (ViewGroup) null, false, "com.byted.broadcast.lite");
            cVar.f3836a = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(this.H), TextView.class, "com.byted.broadcast.lite");
            cVar.f3838c = inflate.findViewById(this.I);
        } else {
            inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(com.byted.broadcast.lite.R.layout.ttlive_effect_item_pager_sliding_tab_strip, "layout", "ttlive_effect_item_pager_sliding_tab_strip"), (ViewGroup) null, false, "com.byted.broadcast.lite");
            cVar.f3836a = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(com.byted.broadcast.lite.R.id.text, "id", "text")), TextView.class, "com.byted.broadcast.lite");
            cVar.f3837b = inflate.findViewById(ZeusTransformUtils.mapRes(com.byted.broadcast.lite.R.id.dot, "id", "dot"));
            cVar.f3837b.setVisibility(8);
            cVar.f3838c = inflate.findViewById(ZeusTransformUtils.mapRes(com.byted.broadcast.lite.R.id.icon, "id", "icon"));
            cVar.f3838c.setVisibility(8);
        }
        cVar.f3836a.setText(str);
        cVar.f3836a.setGravity(17);
        cVar.f3836a.setSingleLine();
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
        view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.effect.base.LiveEffectPagerSlidingTabStrip.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                LiveEffectPagerSlidingTabStrip.this.g.setCurrentItem(i);
            }
        });
        int i2 = this.x;
        view.setPadding(i2, 0, i2, 0);
        if (Build.VERSION.SDK_INT >= 17 && com.bytedance.android.live.uikit.c.b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            int i3 = this.x;
            view.setPaddingRelative(i3, 0, i3, 0);
        }
        this.f.addView(view, i, this.r ? this.f3832c : this.f3831b);
    }

    private void b() {
        for (int i = 0; i < this.h; i++) {
            View childAt = this.f.getChildAt(i);
            childAt.setBackgroundResource(this.E);
            Object tag = childAt.getTag();
            if (ZeusTransformUtils.instanceOf(tag, c.class)) {
                c cVar = (c) ZeusTransformUtils.preCheckCast(tag, c.class, "com.byted.broadcast.lite");
                cVar.f3836a.setTextSize(0, this.z);
                cVar.f3836a.setTypeface(this.B, this.C);
                cVar.f3836a.setTextColor(this.A);
                if (this.s) {
                    if (Build.VERSION.SDK_INT >= 14) {
                        cVar.f3836a.setAllCaps(true);
                    } else {
                        cVar.f3836a.setText(cVar.f3836a.getText().toString().toUpperCase(this.F));
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i, int i2) {
        int left;
        if (this.h == 0) {
            return;
        }
        if (com.bytedance.android.live.uikit.c.b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            left = this.f.getChildAt(i).getLeft() - i2;
        } else {
            left = this.f.getChildAt(i).getLeft() + i2;
        }
        if (i > 0 || i2 > 0) {
            left -= this.t;
        }
        if (left != this.D) {
            this.D = left;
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
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.L.get(this.i), CharSequence.class, "com.byted.broadcast.lite"))) {
            this.k.setColor(an.a((String) ZeusTransformUtils.preCheckCast(this.L.get(this.i), String.class, "com.byted.broadcast.lite"), this.o));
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
            float f = this.j;
            left = (left2 * f) + ((1.0f - f) * left);
            right = (right2 * f) + ((1.0f - f) * right);
        }
        int i2 = this.m;
        if (i2 != 0) {
            float f2 = ((right - left) - i2) / 2.0f;
            left += f2;
            right -= f2;
        }
        float f3 = right;
        float f4 = left;
        if (this.n > 0 && Build.VERSION.SDK_INT > 21) {
            int i3 = height - this.u;
            int i4 = this.M;
            int i5 = this.n;
            canvas.drawRoundRect(f4, i3 - i4, f3, height - i4, i5, i5, this.k);
        } else {
            int i6 = height - this.u;
            int i7 = this.M;
            canvas.drawRect(f4, i6 - i7, f3, height - i7, this.k);
        }
        this.k.setColor(this.p);
        canvas.drawRect(0.0f, height - this.v, this.f.getWidth(), height, this.k);
        this.l.setColor(this.q);
        for (int i8 = 0; i8 < this.h - 1; i8++) {
            View childAt3 = this.f.getChildAt(i8);
            canvas.drawLine(childAt3.getRight(), this.w, childAt3.getRight(), height - this.w, this.l);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    private class d implements ViewPager.OnPageChangeListener {
        private d() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i, float f, int i2) {
            if (LiveEffectPagerSlidingTabStrip.this.i != i) {
                LiveEffectPagerSlidingTabStrip liveEffectPagerSlidingTabStrip = LiveEffectPagerSlidingTabStrip.this;
                liveEffectPagerSlidingTabStrip.a(liveEffectPagerSlidingTabStrip.i, false);
                LiveEffectPagerSlidingTabStrip.this.a(i, true);
            }
            LiveEffectPagerSlidingTabStrip.this.i = i;
            LiveEffectPagerSlidingTabStrip.this.j = f;
            LiveEffectPagerSlidingTabStrip.this.b(i, (int) (r0.f.getChildAt(i).getWidth() * f));
            LiveEffectPagerSlidingTabStrip.this.invalidate();
            if (LiveEffectPagerSlidingTabStrip.this.e != null) {
                LiveEffectPagerSlidingTabStrip.this.e.onPageScrolled(i, f, i2);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i) {
            if (i == 0) {
                LiveEffectPagerSlidingTabStrip liveEffectPagerSlidingTabStrip = LiveEffectPagerSlidingTabStrip.this;
                liveEffectPagerSlidingTabStrip.b(liveEffectPagerSlidingTabStrip.g.getCurrentItem(), 0);
            }
            if (LiveEffectPagerSlidingTabStrip.this.e != null) {
                LiveEffectPagerSlidingTabStrip.this.e.onPageScrollStateChanged(i);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i) {
            if (LiveEffectPagerSlidingTabStrip.this.e != null) {
                LiveEffectPagerSlidingTabStrip.this.e.onPageSelected(i);
            }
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
                    String str = (String) ZeusTransformUtils.preCheckCast(this.J.get(i), String.class, "com.byted.broadcast.lite");
                    if (!TextUtils.isEmpty(str) && ZeusTransformUtils.instanceOf(cVar.f3838c, SimpleDraweeView.class)) {
                        cVar.f3838c.setVisibility(0);
                        l.a((SimpleDraweeView) ZeusTransformUtils.preCheckCast(cVar.f3838c, SimpleDraweeView.class, "com.byted.broadcast.lite"), str);
                    }
                    if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.L.get(i), CharSequence.class, "com.byted.broadcast.lite"))) {
                        cVar.f3836a.setTextColor(an.a((String) ZeusTransformUtils.preCheckCast(this.L.get(i), String.class, "com.byted.broadcast.lite"), this.o));
                    }
                } else {
                    String str2 = (String) ZeusTransformUtils.preCheckCast(this.K.get(i), String.class, "com.byted.broadcast.lite");
                    if (!TextUtils.isEmpty(str2) && ZeusTransformUtils.instanceOf(cVar.f3838c, SimpleDraweeView.class)) {
                        cVar.f3838c.setVisibility(0);
                        l.a((SimpleDraweeView) ZeusTransformUtils.preCheckCast(cVar.f3838c, SimpleDraweeView.class, "com.byted.broadcast.lite"), str2);
                    }
                    cVar.f3836a.setTextColor(this.A);
                }
                if (this.N == 1) {
                    if (z) {
                        cVar.f3836a.setTypeface(Typeface.DEFAULT_BOLD);
                    } else {
                        cVar.f3836a.setTypeface(Typeface.DEFAULT);
                    }
                }
            }
        }
    }

    public void setTextSelectedStyle(int i) {
        this.N = i;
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
        this.E = i;
    }

    public int getTabBackground() {
        return this.E;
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
        e eVar = (e) ZeusTransformUtils.preCheckCast((Parcelable) ZeusTransformUtils.wrapperContextForParams(parcelable, Parcelable.class, "com.byted.broadcast.lite"), e.class, "com.byted.broadcast.lite");
        super.onRestoreInstanceState(eVar.getSuperState());
        this.i = eVar.f3840a;
        requestLayout();
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public Parcelable onSaveInstanceState() {
        e eVar = new e(super.onSaveInstanceState());
        eVar.f3840a = this.i;
        return eVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class e extends View.BaseSavedState {
        public static final Parcelable.Creator<e> CREATOR = new Parcelable.Creator<e>() { // from class: com.bytedance.android.live.effect.base.LiveEffectPagerSlidingTabStrip.e.1
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public e createFromParcel(Parcel parcel) {
                return new e(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public e[] newArray(int i) {
                return new e[i];
            }
        };

        /* renamed from: a, reason: collision with root package name */
        int f3840a;

        e(Parcelable parcelable) {
            super((Parcelable) ZeusTransformUtils.wrapperContextForParams(parcelable, Parcelable.class, "com.byted.broadcast.lite"));
        }

        private e(Parcel parcel) {
            super(parcel);
            this.f3840a = parcel.readInt();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f3840a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class c {

        /* renamed from: a, reason: collision with root package name */
        TextView f3836a;

        /* renamed from: b, reason: collision with root package name */
        View f3837b;

        /* renamed from: c, reason: collision with root package name */
        View f3838c;

        c() {
        }
    }
}

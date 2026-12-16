package com.bytedance.android.live.uikit.layout;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class WrapLineFlowLayout extends ViewGroup {
    protected int a;
    protected int b;
    protected final boolean c;
    final ArrayList<a> d;

    @Override // android.view.ViewGroup
    public /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return a((AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"));
    }

    public WrapLineFlowLayout(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public WrapLineFlowLayout(android.content.Context r3, android.util.AttributeSet r4, int r5) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            r2.<init>(r3, r4, r5)
            r0 = 0
            r2.a = r0
            r2.b = r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2.d = r1
            int[] r1 = com.byted.broadcast.lite.R.styleable.WrapLineFlowLayout
            android.content.res.TypedArray r3 = r3.obtainStyledAttributes(r4, r1, r5, r0)
            int r4 = com.byted.broadcast.lite.R.styleable.WrapLineFlowLayout_hSpacing
            java.lang.String r5 = "styleable"
            java.lang.String r1 = "WrapLineFlowLayout_hSpacing"
            int r4 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r4, r5, r1)
            int r4 = r3.getDimensionPixelOffset(r4, r0)
            r2.a = r4
            int r4 = com.byted.broadcast.lite.R.styleable.WrapLineFlowLayout_vSpacing
            java.lang.String r1 = "WrapLineFlowLayout_vSpacing"
            int r4 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r4, r5, r1)
            int r4 = r3.getDimensionPixelOffset(r4, r0)
            r2.b = r4
            int r4 = com.byted.broadcast.lite.R.styleable.WrapLineFlowLayout_alignCenter
            java.lang.String r1 = "WrapLineFlowLayout_alignCenter"
            int r4 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r4, r5, r1)
            boolean r4 = r3.getBoolean(r4, r0)
            r2.c = r4
            r3.recycle()
            int r3 = r2.a
            if (r3 >= 0) goto L5c
            r2.a = r0
        L5c:
            int r3 = r2.b
            if (r3 >= 0) goto L62
            r2.b = r0
        L62:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.uikit.layout.WrapLineFlowLayout.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        int makeMeasureSpec;
        int i4;
        int i5;
        int makeMeasureSpec2;
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        int paddingTop = getPaddingTop();
        int paddingLeft = getPaddingLeft();
        if (mode == 0) {
            size = 0;
        }
        int paddingLeft2 = (size - getPaddingLeft()) - getPaddingRight();
        int childCount = getChildCount();
        this.d.clear();
        int i6 = paddingLeft2;
        int i7 = paddingLeft;
        int i8 = 0;
        int i9 = 0;
        while (i8 < childCount) {
            View childAt = getChildAt(i8);
            a aVar = (a) ZeusTransformUtils.preCheckCast(childAt.getLayoutParams(), a.class, "com.byted.broadcast.lite");
            if (paddingLeft2 <= 0) {
                i3 = paddingLeft;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(0, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 1073741824));
                aVar.a = i7;
                aVar.b = paddingTop;
                i4 = paddingLeft2;
                i5 = childCount;
            } else {
                i3 = paddingLeft;
                if (aVar.width == -2) {
                    makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(paddingLeft2, Integer.MIN_VALUE);
                } else if (aVar.width == -1) {
                    makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i6, 1073741824);
                } else {
                    makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(aVar.width, 1073741824);
                }
                i4 = paddingLeft2;
                if (aVar.height == -2) {
                    makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
                    i5 = childCount;
                } else {
                    i5 = childCount;
                    if (aVar.height == -1) {
                        makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 1073741824);
                    } else {
                        makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(aVar.height, 1073741824);
                    }
                }
                childAt.measure(makeMeasureSpec, makeMeasureSpec2);
                if (childAt.getMeasuredWidth() > i6) {
                    if (i9 > 0) {
                        paddingTop += i9 + this.b;
                    }
                    if (this.c && i6 > 1 && !this.d.isEmpty()) {
                        int i10 = i6 / 2;
                        Iterator<a> it = this.d.iterator();
                        while (it.hasNext()) {
                            ((a) ZeusTransformUtils.preCheckCast(it.next(), a.class, "com.byted.broadcast.lite")).a += i10;
                        }
                    }
                    this.d.clear();
                    i7 = i3;
                    i6 = i4;
                    i9 = 0;
                }
                aVar.a = i7;
                aVar.b = paddingTop;
                if (this.c) {
                    this.d.add(aVar);
                }
                int measuredWidth = childAt.getMeasuredWidth() + this.a;
                i7 += measuredWidth;
                i6 -= measuredWidth;
                if (childAt.getMeasuredHeight() > i9) {
                    i9 = childAt.getMeasuredHeight();
                }
            }
            i8++;
            childCount = i5;
            paddingLeft = i3;
            paddingLeft2 = i4;
        }
        if (this.c && i6 > 1 && !this.d.isEmpty()) {
            int i11 = i6 / 2;
            Iterator<a> it2 = this.d.iterator();
            while (it2.hasNext()) {
                ((a) ZeusTransformUtils.preCheckCast(it2.next(), a.class, "com.byted.broadcast.lite")).a += i11;
            }
        }
        if (i9 > 0) {
            paddingTop += i9;
        }
        if (mode2 == 0) {
            size2 = paddingTop + getPaddingBottom();
        } else if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(size2, paddingTop + getPaddingBottom());
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            a aVar = (a) ZeusTransformUtils.preCheckCast(childAt.getLayoutParams(), a.class, "com.byted.broadcast.lite");
            childAt.layout(aVar.a, aVar.b, aVar.a + childAt.getMeasuredWidth(), aVar.b + childAt.getMeasuredHeight());
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return ZeusTransformUtils.instanceOf(layoutParams, a.class);
    }

    @Override // android.view.ViewGroup
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public a generateDefaultLayoutParams() {
        return new a(-2, -2);
    }

    public a a(AttributeSet attributeSet) {
        return new a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"));
    }

    @Override // android.view.ViewGroup
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public a generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new a(layoutParams.width, layoutParams.height);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a extends ViewGroup.LayoutParams {
        public int a;
        public int b;

        public a(Context context, AttributeSet attributeSet) {
            super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"));
        }

        public a(int i, int i2) {
            super(i, i2);
        }
    }
}

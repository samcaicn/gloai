package com.a.a.a.e;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import androidx.core.view.NestedScrollingChild;
import androidx.core.view.NestedScrollingParent;
import androidx.legacy.widget.Space;
import androidx.viewpager.widget.ViewPager;
import com.a.a.a.a_.h;
import com.a.a.a.a_.j;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.LinkedList;
import java.util.List;

/* compiled from: RefreshContentWrapper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a implements ValueAnimator.AnimatorUpdateListener, com.a.a.a.a_.d, com.a.a.a.g.a {

    /* renamed from: a, reason: collision with root package name */
    protected View f487a;

    /* renamed from: b, reason: collision with root package name */
    protected View f488b;

    /* renamed from: c, reason: collision with root package name */
    protected View f489c;
    protected View d;
    protected View e;
    protected int f = 0;
    protected boolean g = true;
    protected boolean h = true;
    protected d i = new d();

    public a(View view) {
        this.f489c = view;
        this.f488b = view;
        this.f487a = view;
    }

    public void a(View view, h hVar) {
        h hVar2 = (h) ZeusTransformUtils.wrapperContextForParams(hVar, h.class, "com.byted.broadcast.lite");
        boolean isInEditMode = this.f487a.isInEditMode();
        View view2 = null;
        while (true) {
            if (view2 != null && (!ZeusTransformUtils.instanceOf(view2, NestedScrollingParent.class) || ZeusTransformUtils.instanceOf(view2, NestedScrollingChild.class))) {
                break;
            }
            view = a(view, view2 == null);
            if (view == view2) {
                break;
            }
            if (!isInEditMode) {
                com.a.a.a.h.a.a(view, hVar2, this);
            }
            view2 = view;
        }
        if (view2 != null) {
            this.f489c = view2;
        }
    }

    @Override // com.a.a.a.g.a
    public void a(boolean z, boolean z2) {
        this.g = z;
        this.h = z2;
    }

    public View a(View view, boolean z) {
        LinkedList linkedList = new LinkedList();
        List list = (List) ZeusTransformUtils.preCheckCast(linkedList, List.class, "com.byted.broadcast.lite");
        list.add(view);
        View view2 = null;
        while (list.size() > 0 && view2 == null) {
            View view3 = (View) ZeusTransformUtils.preCheckCast(linkedList.poll(), View.class, "com.byted.broadcast.lite");
            if (view3 != null) {
                if ((z || view3 != view) && com.a.a.a.h.b.c(view3)) {
                    view2 = view3;
                } else if (ZeusTransformUtils.instanceOf(view3, ViewGroup.class)) {
                    ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(view3, ViewGroup.class, "com.byted.broadcast.lite");
                    for (int i = 0; i < viewGroup.getChildCount(); i++) {
                        list.add(viewGroup.getChildAt(i));
                    }
                }
            }
        }
        return view2 == null ? view : view2;
    }

    public View a(View view, PointF pointF, View view2) {
        if (ZeusTransformUtils.instanceOf(view, ViewGroup.class) && pointF != null) {
            ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, "com.byted.broadcast.lite");
            PointF pointF2 = new PointF();
            for (int childCount = viewGroup.getChildCount(); childCount > 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount - 1);
                if (com.a.a.a.h.b.a(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                    if (!ZeusTransformUtils.instanceOf(childAt, ViewPager.class) && com.a.a.a.h.b.c(childAt)) {
                        return childAt;
                    }
                    pointF.offset(pointF2.x, pointF2.y);
                    View a2 = a(childAt, pointF, view2);
                    pointF.offset(-pointF2.x, -pointF2.y);
                    return a2;
                }
            }
        }
        return view2;
    }

    @Override // com.a.a.a.a_.d
    public View a() {
        return this.f487a;
    }

    @Override // com.a.a.a.a_.d
    public View b() {
        return this.f489c;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0033  */
    @Override // com.a.a.a.a_.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(int r6, int r7, int r8) {
        /*
            r5 = this;
            r0 = 1
            r1 = -1
            r2 = 0
            r3 = 0
            if (r7 == r1) goto L21
            android.view.View r4 = r5.f488b
            android.view.View r7 = r4.findViewById(r7)
            if (r7 == 0) goto L21
            if (r6 <= 0) goto L16
            float r4 = (float) r6
            r7.setTranslationY(r4)
            r7 = 1
            goto L22
        L16:
            float r4 = r7.getTranslationY()
            int r4 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r4 <= 0) goto L21
            r7.setTranslationY(r3)
        L21:
            r7 = 0
        L22:
            if (r8 == r1) goto L3e
            android.view.View r1 = r5.f488b
            android.view.View r8 = r1.findViewById(r8)
            if (r8 == 0) goto L3e
            if (r6 >= 0) goto L33
            float r7 = (float) r6
            r8.setTranslationY(r7)
            goto L3f
        L33:
            float r0 = r8.getTranslationY()
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 >= 0) goto L3e
            r8.setTranslationY(r3)
        L3e:
            r0 = r7
        L3f:
            if (r0 != 0) goto L48
            android.view.View r7 = r5.f488b
            float r8 = (float) r6
            r7.setTranslationY(r8)
            goto L4d
        L48:
            android.view.View r7 = r5.f488b
            r7.setTranslationY(r3)
        L4d:
            android.view.View r7 = r5.d
            if (r7 == 0) goto L59
            int r8 = java.lang.Math.max(r2, r6)
            float r8 = (float) r8
            r7.setTranslationY(r8)
        L59:
            android.view.View r7 = r5.e
            if (r7 == 0) goto L65
            int r6 = java.lang.Math.min(r2, r6)
            float r6 = (float) r6
            r7.setTranslationY(r6)
        L65:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.a.a.a.e.a.a(int, int, int):void");
    }

    @Override // com.a.a.a.a_.d
    public boolean c() {
        return this.g && this.i.a(this.f487a);
    }

    @Override // com.a.a.a.a_.d
    public boolean d() {
        return this.h && this.i.b(this.f487a);
    }

    @Override // com.a.a.a.a_.d
    public void a(MotionEvent motionEvent) {
        PointF pointF = new PointF(motionEvent.getX(), motionEvent.getY());
        pointF.offset(-this.f487a.getLeft(), -this.f487a.getTop());
        View view = this.f489c;
        View view2 = this.f487a;
        if (view != view2) {
            this.f489c = a(view2, pointF, view);
        }
        if (this.f489c == this.f487a) {
            this.i.f490a = null;
        } else {
            this.i.f490a = pointF;
        }
    }

    @Override // com.a.a.a.a_.d
    public void a(h hVar, View view, View view2) {
        h hVar2 = (h) ZeusTransformUtils.wrapperContextForParams(hVar, h.class, "com.byted.broadcast.lite");
        a(this.f487a, hVar2);
        if (view == null && view2 == null) {
            return;
        }
        this.d = view;
        this.e = view2;
        FrameLayout frameLayout = new FrameLayout((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.f487a.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        int indexOfChild = hVar2.a().getLayout().indexOfChild(this.f487a);
        hVar2.a().getLayout().removeView(this.f487a);
        frameLayout.addView(this.f487a, 0, new ViewGroup.LayoutParams(-1, -1));
        hVar2.a().getLayout().addView(frameLayout, indexOfChild, this.f487a.getLayoutParams());
        this.f487a = frameLayout;
        if (view != null) {
            view.setTag("fixed-top");
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(view.getParent(), ViewGroup.class, "com.byted.broadcast.lite");
            int indexOfChild2 = viewGroup.indexOfChild(view);
            viewGroup.removeView(view);
            layoutParams.height = com.a.a.a.h.b.a(view);
            viewGroup.addView(new Space((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.f487a.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), indexOfChild2, layoutParams);
            frameLayout.addView(view, 1, layoutParams);
        }
        if (view2 != null) {
            view2.setTag("fixed-bottom");
            ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
            ViewGroup viewGroup2 = (ViewGroup) ZeusTransformUtils.preCheckCast(view2.getParent(), ViewGroup.class, "com.byted.broadcast.lite");
            int indexOfChild3 = viewGroup2.indexOfChild(view2);
            viewGroup2.removeView(view2);
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(layoutParams2);
            layoutParams2.height = com.a.a.a.h.b.a(view2);
            viewGroup2.addView(new Space((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.f487a.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), indexOfChild3, layoutParams2);
            layoutParams3.gravity = 80;
            frameLayout.addView(view2, 1, layoutParams3);
        }
    }

    @Override // com.a.a.a.a_.d
    public void a(j jVar) {
        j jVar2 = (j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(jVar2, d.class)) {
            this.i = (d) ZeusTransformUtils.preCheckCast(jVar2, d.class, "com.byted.broadcast.lite");
        } else {
            this.i.f491b = jVar2;
        }
    }

    @Override // com.a.a.a.a_.d
    public void a(boolean z) {
        this.i.f492c = z;
    }

    @Override // com.a.a.a.a_.d
    public ValueAnimator.AnimatorUpdateListener a(int i) {
        View view = this.f489c;
        if (view == null || i == 0) {
            return null;
        }
        if ((i >= 0 || !com.a.a.a.h.b.b(view, 1)) && (i <= 0 || !com.a.a.a.h.b.b(this.f489c, -1))) {
            return null;
        }
        this.f = i;
        return this;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        try {
            float scaleY = (intValue - this.f) * this.f489c.getScaleY();
            if (ZeusTransformUtils.instanceOf(this.f489c, AbsListView.class)) {
                com.a.a.a.h.b.a((AbsListView) ZeusTransformUtils.preCheckCast(this.f489c, AbsListView.class, "com.byted.broadcast.lite"), (int) scaleY);
            } else {
                this.f489c.scrollBy(0, (int) scaleY);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.f = intValue;
    }
}

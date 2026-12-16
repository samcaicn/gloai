package WV;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import org.chromium.ui.base.LocalizationUtils;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.j1, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ViewOnTouchListenerC1259j1 implements View.OnTouchListener {
    public C1131h1 b;
    public final Handler c;
    public final View d;
    public final AbstractC1982uK e;
    public final PopupWindow f;
    public final RY g;
    public final C1403lG i;
    public C0192Hk j;
    public int k;
    public int l;
    public boolean m;
    public boolean n;
    public boolean o;
    public final Rect a = new Rect();
    public final RunnableC1001f1 h = new RunnableC1001f1(this);

    /* JADX WARN: Type inference failed for: r5v5, types: [WV.DW, java.lang.Object] */
    public ViewOnTouchListenerC1259j1(Context context, View view, Drawable drawable, ListView listView, RY ry) {
        C1066g1 c1066g1 = new C1066g1(this);
        this.i = new C1403lG();
        this.l = 0;
        View rootView = view.getRootView();
        this.d = rootView;
        this.e = new ViewOnLayoutChangeListenerC1196i1(rootView);
        if (DW.a == null) {
            DW.a = new Object();
        }
        DW.a.getClass();
        PopupWindow popupWindow = new PopupWindow(context);
        this.f = popupWindow;
        this.c = new Handler();
        this.g = ry;
        this.b = new C1131h1(new Rect(), false, false);
        popupWindow.setWidth(-2);
        popupWindow.setHeight(-2);
        popupWindow.setBackgroundDrawable(drawable);
        popupWindow.setContentView(listView);
        popupWindow.setTouchInterceptor(this);
        popupWindow.setOnDismissListener(c1066g1);
    }

    public final boolean a() {
        float f = this.d.getResources().getDisplayMetrics().density * 50.0f;
        if (this.b.c.height() >= f && this.b.c.width() >= f) {
            return true;
        }
        return false;
    }

    public final void b(int i) {
        this.k = Math.max(i, (int) Math.ceil(this.d.getResources().getDisplayMetrics().density * 50.0f));
    }

    public final void c() {
        if (!this.f.isShowing()) {
            this.g.a(this);
            this.e.a(this);
            e();
            if (a()) {
                d();
            }
        }
    }

    public final void d() {
        try {
            PopupWindow popupWindow = this.f;
            View view = this.d;
            Rect rect = this.b.c;
            popupWindow.showAtLocation(view, 8388659, rect.left, rect.top);
        } catch (WindowManager.BadTokenException unused) {
        }
    }

    public final void e() {
        boolean z;
        int i;
        int i2;
        int i3;
        boolean z2;
        boolean z3;
        boolean z4;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        boolean z5;
        View view = this.d;
        if (view.isAttachedToWindow()) {
            PopupWindow popupWindow = this.f;
            Drawable background = popupWindow.getBackground();
            Rect rect = this.a;
            background.getPadding(rect);
            int i11 = rect.left + rect.right;
            int i12 = rect.top + rect.bottom;
            Rect rect2 = this.g.a;
            C1131h1 c1131h1 = this.b;
            boolean z6 = c1131h1.a;
            if (popupWindow.isShowing() && !this.o) {
                z = true;
            } else {
                z = false;
            }
            View contentView = popupWindow.getContentView();
            Rect rect3 = this.e.a;
            int width = view.getWidth();
            int i13 = this.k;
            int i14 = this.l;
            boolean z7 = this.n;
            if (i13 != 0 && i13 < width) {
                width = i13;
            }
            if (width > i11) {
                i = width - i11;
            } else {
                i = 0;
            }
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE);
            contentView.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(0, 0));
            int measuredHeight = contentView.getMeasuredHeight();
            int measuredWidth = contentView.getMeasuredWidth();
            boolean z8 = c1131h1.b;
            if (i14 == 0) {
                if (z7) {
                    i9 = rect2.right;
                } else {
                    i9 = rect2.left;
                }
                int i15 = i9 - rect3.left;
                int i16 = rect3.right;
                i2 = i11;
                if (z7) {
                    i10 = rect2.left;
                } else {
                    i10 = rect2.right;
                }
                int i17 = i16 - i10;
                int i18 = measuredWidth + i2;
                i3 = i12;
                if (i15 >= i17) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z && z5 != z8) {
                    if (z8 && i18 <= i15) {
                        z5 = true;
                    }
                    if (!z8 && i18 <= i17) {
                        z8 = false;
                    }
                }
                z8 = z5;
            } else {
                i2 = i11;
                i3 = i12;
                if (i14 == 2) {
                    z8 = LocalizationUtils.isLayoutRtl();
                }
            }
            int i19 = (rect2.top - rect3.top) - i3;
            int i20 = (rect3.bottom - rect2.bottom) - i3;
            if (measuredHeight <= i20) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (measuredHeight <= i19) {
                z3 = true;
            } else {
                z3 = false;
            }
            if ((z2 && i20 >= i19) || !z3) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z && z6 != z4) {
                if (z6 && z2) {
                    z4 = true;
                }
                if (!z6 && z3) {
                    z4 = false;
                }
            }
            if (z4) {
                i19 = i20;
            }
            contentView.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(i19, Integer.MIN_VALUE));
            int measuredWidth2 = contentView.getMeasuredWidth() + i2;
            int measuredHeight2 = contentView.getMeasuredHeight() + i3;
            ViewGroup viewGroup = (ViewGroup) contentView;
            if ((viewGroup instanceof LinearLayout) && ((LinearLayout) viewGroup).getOrientation() == 0 && viewGroup.getChildCount() > 0) {
                int paddingEnd = contentView.getPaddingEnd() + contentView.getPaddingStart();
                for (int i21 = 0; i21 < viewGroup.getChildCount(); i21++) {
                    View childAt = viewGroup.getChildAt(i21);
                    int measuredWidth3 = childAt.getMeasuredWidth();
                    if (measuredWidth3 > 0) {
                        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
                        paddingEnd = layoutParams.leftMargin + layoutParams.rightMargin + paddingEnd + measuredWidth3;
                    }
                }
                measuredWidth2 = paddingEnd + i2;
            }
            if (i14 == 1) {
                i5 = ((rect2.width() - measuredWidth2) / 2) + rect2.left;
            } else if (z8) {
                if (z7) {
                    i6 = rect2.right;
                } else {
                    i6 = rect2.left;
                }
                i5 = i6 - measuredWidth2;
            } else {
                if (z7) {
                    i4 = rect2.left;
                } else {
                    i4 = rect2.right;
                }
                i5 = i4;
            }
            int i22 = rect3.right - measuredWidth2;
            if (i22 < 0) {
                i7 = i22;
            } else {
                i7 = 0;
            }
            if (i22 < 0) {
                i22 = 0;
            }
            if (i5 < i7) {
                i5 = i7;
            } else if (i5 > i22) {
                i5 = i22;
            }
            if (z4) {
                i8 = rect2.bottom;
            } else {
                i8 = rect2.top - measuredHeight2;
            }
            Rect rect4 = new Rect(i5, i8, measuredWidth2 + i5, measuredHeight2 + i8);
            this.b = new C1131h1(rect4, z4, z8);
            C0192Hk c0192Hk = this.j;
            if (c0192Hk != null) {
                rect4.width();
                rect4.height();
                c0192Hk.j.setBounds(rect2);
                c0192Hk.g.f.setBackgroundDrawable(AbstractC0810c3.b(c0192Hk.a, VJ.d0));
            }
            if (popupWindow.isShowing() && !a()) {
                popupWindow.dismiss();
            } else if (popupWindow.isShowing() && z4 != z6) {
                try {
                    this.m = true;
                    popupWindow.dismiss();
                    d();
                } finally {
                    this.m = false;
                }
            }
            if (a()) {
                popupWindow.update(rect4.left, rect4.top, rect4.width(), rect4.height());
            }
        }
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        String str;
        if (motionEvent.getAction() == 4) {
            str = "InProductHelp.OutsideTouch";
        } else {
            str = "InProductHelp.InsideTouch";
        }
        AbstractC1727qK.a(str);
        return false;
    }
}

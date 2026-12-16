package WV;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Hk, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0192Hk {
    public final Context a;
    public final View b;
    public boolean c;
    public int d = -1;
    public final ViewOnLayoutChangeListenerC0140Fk e;
    public String f;
    public final ViewOnTouchListenerC1259j1 g;
    public ArrayAdapter h;
    public final ListView i;
    public final Drawable j;
    public final int k;

    public C0192Hk(Context context, View view) {
        this.a = context;
        this.b = view;
        view.setId(WJ.R);
        view.setTag(this);
        ViewOnLayoutChangeListenerC0140Fk viewOnLayoutChangeListenerC0140Fk = new ViewOnLayoutChangeListenerC0140Fk(this);
        this.e = viewOnLayoutChangeListenerC0140Fk;
        view.addOnLayoutChangeListener(viewOnLayoutChangeListenerC0140Fk);
        C0166Gk c0166Gk = new C0166Gk(this);
        ListView listView = new ListView(context);
        this.i = listView;
        RY ry = new RY(view);
        if (true != ry.j) {
            ry.j = true;
            ry.c(true);
        }
        Drawable b = AbstractC0810c3.b(context, VJ.d0);
        this.j = b;
        ViewOnTouchListenerC1259j1 viewOnTouchListenerC1259j1 = new ViewOnTouchListenerC1259j1(context, view, b, listView, ry);
        this.g = viewOnTouchListenerC1259j1;
        viewOnTouchListenerC1259j1.i.b(c0166Gk);
        viewOnTouchListenerC1259j1.j = this;
        float dimensionPixelSize = context.getResources().getDimensionPixelSize(UJ.t);
        PopupWindow popupWindow = viewOnTouchListenerC1259j1.f;
        popupWindow.setElevation(dimensionPixelSize);
        Rect rect = new Rect();
        b.getPadding(rect);
        Rect rect2 = new Rect(0, rect.bottom, 0, rect.top);
        Rect rect3 = ry.d;
        if (!rect2.equals(rect3)) {
            rect3.set(rect2);
            ry.c(true);
        }
        this.k = rect.right + rect.left;
        viewOnTouchListenerC1259j1.l = 1;
        viewOnTouchListenerC1259j1.o = true;
        popupWindow.setOutsideTouchable(true);
    }

    public final void a() {
        ViewOnTouchListenerC1259j1 viewOnTouchListenerC1259j1 = this.g;
        boolean isShowing = viewOnTouchListenerC1259j1.f.isShowing();
        viewOnTouchListenerC1259j1.n = true;
        int i = this.a.getResources().getDisplayMetrics().widthPixels;
        int i2 = CW.a(this.h, null)[0];
        int i3 = this.k;
        int i4 = i2 + i3;
        if (i < i4) {
            viewOnTouchListenerC1259j1.b(i - i3);
        } else {
            View view = this.b;
            if (view.getWidth() < i2) {
                viewOnTouchListenerC1259j1.b(i4);
            } else {
                viewOnTouchListenerC1259j1.b(view.getWidth() + i3);
            }
        }
        viewOnTouchListenerC1259j1.c();
        ListView listView = this.i;
        listView.setDividerHeight(0);
        listView.setLayoutDirection(this.c ? 1 : 0);
        if (!isShowing) {
            listView.setContentDescription(this.f);
            listView.sendAccessibilityEvent(32);
        }
        int i5 = this.d;
        if (i5 >= 0) {
            listView.setSelection(i5);
            this.d = -1;
        }
    }
}

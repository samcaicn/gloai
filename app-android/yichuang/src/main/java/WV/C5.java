package WV;

import android.graphics.Rect;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C5 extends ArrayAdapter {
    public final C1299je a;
    public final HashSet b;
    public final boolean c;
    public final int d;

    public C5(C1299je c1299je, ArrayList arrayList, HashSet hashSet) {
        super(c1299je, YJ.k);
        this.a = c1299je;
        addAll(arrayList);
        this.b = hashSet;
        boolean z = false;
        int i = 0;
        while (true) {
            if (i < getCount()) {
                AbstractC0088Dk abstractC0088Dk = (AbstractC0088Dk) getItem(i);
                if (abstractC0088Dk.j() && !abstractC0088Dk.k()) {
                    break;
                } else {
                    i++;
                }
            } else {
                z = true;
                break;
            }
        }
        this.c = z;
        this.d = c1299je.getResources().getDimensionPixelSize(UJ.h);
    }

    public static TextView a(View view, int i, String str, boolean z) {
        TextView textView = (TextView) view.findViewById(i);
        if (TextUtils.isEmpty(str)) {
            textView.setVisibility(8);
            return null;
        }
        textView.setText(str);
        textView.setEnabled(z);
        textView.setVisibility(0);
        return textView;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public final boolean areAllItemsEnabled() {
        return this.c;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        int color;
        View view2 = null;
        C1299je c1299je = this.a;
        if (view == null) {
            view = LayoutInflater.from(c1299je).inflate(YJ.k, (ViewGroup) null);
            view.setBackground(new C0062Ck());
        }
        AbstractC0088Dk abstractC0088Dk = (AbstractC0088Dk) getItem(i);
        int dimensionPixelSize = c1299je.getResources().getDimensionPixelSize(UJ.g);
        C0062Ck c0062Ck = (C0062Ck) view.getBackground();
        if (i == 0) {
            c0062Ck.a.setColor(0);
        } else {
            int dimensionPixelSize2 = c1299je.getResources().getDimensionPixelSize(UJ.f);
            dimensionPixelSize += dimensionPixelSize2;
            Rect rect = c0062Ck.b;
            rect.set(0, 0, rect.right, dimensionPixelSize2);
            HashSet hashSet = this.b;
            if (hashSet != null && hashSet.contains(Integer.valueOf(i))) {
                color = c1299je.getColor(TJ.j);
            } else {
                color = c1299je.getColor(TJ.k);
            }
            c0062Ck.a.setColor(color);
        }
        TextView a = a(view, WJ.O, abstractC0088Dk.c(), false);
        if (a != null) {
            a.setTextSize(0, c1299je.getResources().getDimension(UJ.D));
            a.setTextColor(c1299je.getColor(TJ.i));
            dimensionPixelSize += c1299je.getResources().getDimensionPixelSize(UJ.i);
        }
        LinearLayout linearLayout = (LinearLayout) view.findViewById(WJ.Q);
        if (abstractC0088Dk.m()) {
            dimensionPixelSize = -2;
        }
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(0, dimensionPixelSize, 1.0f));
        TextView a2 = a(view, WJ.P, abstractC0088Dk.d(), abstractC0088Dk.j());
        TextView a3 = a(view, WJ.S, abstractC0088Dk.f(), abstractC0088Dk.j());
        a2.setSingleLine(!abstractC0088Dk.m());
        if (abstractC0088Dk.m()) {
            ViewTreeObserverOnGlobalLayoutListenerC2188xY viewTreeObserverOnGlobalLayoutListenerC2188xY = AY.a;
            int paddingStart = a2.getPaddingStart();
            int paddingEnd = a2.getPaddingEnd();
            int i2 = this.d;
            a2.setPaddingRelative(paddingStart, i2, paddingEnd, i2);
        }
        if (!abstractC0088Dk.k() && !abstractC0088Dk.i()) {
            a2.setTypeface(null, 0);
            if (a3 != null) {
                a3.setTypeface(null, 0);
            }
        } else {
            a2.setTypeface(null, 1);
            if (a3 != null) {
                a3.setTypeface(null, 1);
            }
        }
        a2.setTextSize(0, c1299je.getResources().getDimension(UJ.C));
        a2.setTextColor(c1299je.getColor(abstractC0088Dk.e()));
        if (a3 != null) {
            a3.setTextSize(0, c1299je.getResources().getDimension(UJ.C));
            a3.setTextColor(c1299je.getColor(abstractC0088Dk.e()));
        }
        TextView a4 = a(view, WJ.U, abstractC0088Dk.h(), false);
        if (a4 != null) {
            a4.setTextSize(0, c1299je.getResources().getDimension(UJ.D));
            a4.setTextColor(c1299je.getColor(TJ.i));
        }
        TextView a5 = a(view, WJ.T, abstractC0088Dk.g(), false);
        if (a5 != null) {
            a5.setTextSize(0, c1299je.getResources().getDimension(UJ.D));
            a5.setTextColor(c1299je.getColor(TJ.i));
        }
        ImageView imageView = (ImageView) view.findViewById(WJ.l1);
        ImageView imageView2 = (ImageView) view.findViewById(WJ.V);
        if (abstractC0088Dk.l()) {
            imageView2.setVisibility(8);
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
            imageView2.setVisibility(0);
        }
        if (!abstractC0088Dk.l()) {
            imageView = imageView2;
        }
        if (abstractC0088Dk.a() == null) {
            imageView.setVisibility(8);
        } else {
            imageView.setImageDrawable(abstractC0088Dk.a());
            imageView.setVisibility(0);
            view2 = imageView;
        }
        if (view2 != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
            marginLayoutParams.width = -2;
            marginLayoutParams.height = -2;
            int dimensionPixelSize3 = c1299je.getResources().getDimensionPixelSize(UJ.u);
            marginLayoutParams.setMarginStart(dimensionPixelSize3);
            marginLayoutParams.setMarginEnd(dimensionPixelSize3);
            view2.setLayoutParams(marginLayoutParams);
        }
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public final boolean isEnabled(int i) {
        if (i >= 0 && i < getCount()) {
            AbstractC0088Dk abstractC0088Dk = (AbstractC0088Dk) getItem(i);
            if (abstractC0088Dk.j() && !abstractC0088Dk.k()) {
                return true;
            }
            return false;
        }
        return false;
    }
}

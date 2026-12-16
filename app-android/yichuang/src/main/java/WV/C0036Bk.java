package WV;

import android.content.Context;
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

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Bk, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0036Bk extends ArrayAdapter {
    public final Context a;
    public final boolean b;
    public final int c;

    public C0036Bk(Context context, ArrayList arrayList) {
        super(context, YJ.x);
        this.a = context;
        addAll(arrayList);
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
        this.b = z;
        this.c = context.getResources().getDimensionPixelSize(UJ.x);
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public final boolean areAllItemsEnabled() {
        return this.b;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        Context context = this.a;
        if (view == null) {
            view = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(YJ.x, (ViewGroup) null);
            view.setBackground(new C0062Ck());
        }
        C0062Ck c0062Ck = (C0062Ck) view.getBackground();
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(UJ.w);
        if (i == 0) {
            c0062Ck.a.setColor(0);
        } else {
            int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(UJ.v);
            dimensionPixelSize += dimensionPixelSize2;
            Rect rect = c0062Ck.b;
            rect.set(0, 0, rect.right, dimensionPixelSize2);
            c0062Ck.a.setColor(context.getColor(TJ.k));
        }
        AbstractC0088Dk abstractC0088Dk = (AbstractC0088Dk) getItem(i);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(WJ.Q);
        if (abstractC0088Dk.m()) {
            dimensionPixelSize = -2;
        }
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(0, dimensionPixelSize, 1.0f));
        TextView textView = (TextView) view.findViewById(WJ.P);
        textView.setText(abstractC0088Dk.d());
        textView.setSingleLine(!abstractC0088Dk.m());
        if (abstractC0088Dk.m()) {
            ViewTreeObserverOnGlobalLayoutListenerC2188xY viewTreeObserverOnGlobalLayoutListenerC2188xY = AY.a;
            int paddingStart = textView.getPaddingStart();
            int paddingEnd = textView.getPaddingEnd();
            int i2 = this.c;
            textView.setPaddingRelative(paddingStart, i2, paddingEnd, i2);
        }
        textView.setEnabled(abstractC0088Dk.j());
        if (!abstractC0088Dk.k() && !abstractC0088Dk.i()) {
            textView.setTypeface(null, 0);
        } else {
            textView.setTypeface(null, 1);
        }
        textView.setTextColor(context.getColor(abstractC0088Dk.e()));
        textView.setTextSize(0, context.getResources().getDimension(UJ.C));
        TextView textView2 = (TextView) view.findViewById(WJ.U);
        String h = abstractC0088Dk.h();
        if (TextUtils.isEmpty(h)) {
            textView2.setVisibility(8);
        } else {
            textView2.setText(h);
            textView2.setTextSize(0, context.getResources().getDimension(UJ.D));
            textView2.setVisibility(0);
        }
        ImageView imageView = (ImageView) view.findViewById(WJ.l1);
        ImageView imageView2 = (ImageView) view.findViewById(WJ.V);
        if (abstractC0088Dk.l()) {
            imageView2.setVisibility(8);
        } else {
            imageView.setVisibility(8);
        }
        if (!abstractC0088Dk.l()) {
            imageView = imageView2;
        }
        if (abstractC0088Dk.b() == 0) {
            imageView.setVisibility(8);
            return view;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
        marginLayoutParams.width = -2;
        marginLayoutParams.height = -2;
        int dimensionPixelSize3 = context.getResources().getDimensionPixelSize(UJ.u);
        marginLayoutParams.setMarginStart(dimensionPixelSize3);
        marginLayoutParams.setMarginEnd(dimensionPixelSize3);
        imageView.setLayoutParams(marginLayoutParams);
        imageView.setImageDrawable(AbstractC0810c3.b(context, abstractC0088Dk.b()));
        imageView.setVisibility(0);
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

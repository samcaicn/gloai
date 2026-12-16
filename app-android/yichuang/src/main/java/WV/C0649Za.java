package WV;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import org.chromium.content.browser.selection.SelectionPopupControllerImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Za, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0649Za implements AdapterView.OnItemClickListener {
    public final ListView a;
    public final C1127gz b;
    public final View c;
    public final LinkedList d;
    public final W8 e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [WV.QD, WV.gz, android.widget.ListAdapter] */
    public C0649Za(C1299je c1299je, QA qa, View view, ListView listView, W8 w8) {
        ?? qd = new QD(qa);
        this.b = qd;
        this.c = view;
        this.a = listView;
        listView.setAdapter((ListAdapter) qd);
        listView.setDivider(null);
        listView.setOnItemClickListener(this);
        this.e = w8;
        this.d = new LinkedList();
        final int i = 0;
        qd.a(1, new C0076Cy(YJ.G), new InterfaceC1598oJ() { // from class: WV.Ya
            @Override // WV.InterfaceC1598oJ
            public final void a(C1470mJ c1470mJ, Object obj, Object obj2) {
                Drawable b;
                int b2;
                View view2 = (View) obj;
                AbstractC0955eJ abstractC0955eJ = (AbstractC0955eJ) obj2;
                switch (i) {
                    case 0:
                        TextView textView = (TextView) view2.findViewById(WJ.p0);
                        ImageView imageView = (ImageView) view2.findViewById(WJ.o0);
                        ImageView imageView2 = (ImageView) view2.findViewById(WJ.n0);
                        C1342kJ c1342kJ = AbstractC1192hz.a;
                        if (abstractC0955eJ == c1342kJ) {
                            int b3 = c1470mJ.b(c1342kJ);
                            if (b3 != 0) {
                                textView.setText(b3);
                                return;
                            }
                            return;
                        }
                        C1406lJ c1406lJ = AbstractC1192hz.b;
                        if (abstractC0955eJ == c1406lJ) {
                            CharSequence charSequence = (CharSequence) c1470mJ.c(c1406lJ);
                            if (charSequence != null) {
                                textView.setText(charSequence);
                                return;
                            }
                            return;
                        }
                        C1406lJ c1406lJ2 = AbstractC1192hz.c;
                        if (abstractC0955eJ == c1406lJ2) {
                            textView.setContentDescription((CharSequence) c1470mJ.c(c1406lJ2));
                            return;
                        }
                        C1342kJ c1342kJ2 = AbstractC1192hz.d;
                        C1085gJ c1085gJ = AbstractC1192hz.o;
                        int i2 = 4;
                        if (abstractC0955eJ != c1342kJ2 && abstractC0955eJ != AbstractC1192hz.f) {
                            C1406lJ c1406lJ3 = AbstractC1192hz.e;
                            if (abstractC0955eJ == c1406lJ3) {
                                Drawable drawable = (Drawable) c1470mJ.c(c1406lJ3);
                                boolean d = c1470mJ.d(c1085gJ);
                                if (drawable != null) {
                                    imageView.setImageDrawable(drawable);
                                    imageView.setVisibility(0);
                                    imageView2.setImageDrawable(null);
                                    imageView2.setVisibility(8);
                                    return;
                                }
                                imageView.setImageDrawable(null);
                                if (!d) {
                                    i2 = 8;
                                }
                                imageView.setVisibility(i2);
                                return;
                            }
                            if (abstractC0955eJ != AbstractC1192hz.g && abstractC0955eJ != AbstractC1192hz.h && abstractC0955eJ != AbstractC1192hz.i && abstractC0955eJ != AbstractC1192hz.j) {
                                if (abstractC0955eJ == c1085gJ) {
                                    if (imageView.getVisibility() != 0) {
                                        boolean d2 = c1470mJ.d(c1085gJ);
                                        imageView.setImageDrawable(null);
                                        if (!d2) {
                                            i2 = 8;
                                        }
                                        imageView.setVisibility(i2);
                                        return;
                                    }
                                    return;
                                }
                                C1278jJ c1278jJ = AbstractC1192hz.k;
                                if (abstractC0955eJ == c1278jJ) {
                                    textView.setEnabled(c1470mJ.d(c1278jJ));
                                    imageView.setEnabled(c1470mJ.d(c1278jJ));
                                    imageView2.setEnabled(c1470mJ.d(c1278jJ));
                                    return;
                                }
                                C1342kJ c1342kJ3 = AbstractC1192hz.l;
                                if (abstractC0955eJ == c1342kJ3) {
                                    if (c1470mJ.b(c1342kJ3) != 0) {
                                        imageView.setImageTintList(AbstractC0810c3.a(view2.getContext(), c1470mJ.b(c1342kJ3)));
                                        imageView2.setImageTintList(AbstractC0810c3.a(view2.getContext(), c1470mJ.b(c1342kJ3)));
                                        return;
                                    } else {
                                        imageView.setImageTintList(null);
                                        imageView2.setImageTintList(null);
                                        return;
                                    }
                                }
                                C1150hJ c1150hJ = AbstractC1192hz.m;
                                if (abstractC0955eJ == c1150hJ) {
                                    textView.setTextAppearance(c1470mJ.b(c1150hJ));
                                    return;
                                }
                                C1085gJ c1085gJ2 = AbstractC1192hz.n;
                                if (abstractC0955eJ == c1085gJ2) {
                                    if (c1470mJ.d(c1085gJ2)) {
                                        textView.setMaxLines(1);
                                        textView.setEllipsize(TextUtils.TruncateAt.END);
                                        return;
                                    } else {
                                        textView.setEllipsize(null);
                                        return;
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        int b4 = c1470mJ.b((C1150hJ) abstractC0955eJ);
                        if (b4 == 0) {
                            b = null;
                        } else {
                            b = AbstractC0810c3.b(view2.getContext(), b4);
                        }
                        boolean d3 = c1470mJ.d(c1085gJ);
                        if (abstractC0955eJ == c1342kJ2) {
                            if (b != null) {
                                imageView.setImageDrawable(b);
                                imageView.setVisibility(0);
                                imageView2.setImageDrawable(null);
                                imageView2.setVisibility(8);
                                return;
                            }
                            imageView.setImageDrawable(null);
                            if (!d3) {
                                i2 = 8;
                            }
                            imageView.setVisibility(i2);
                            return;
                        }
                        if (b != null) {
                            imageView2.setImageDrawable(b);
                            imageView2.setVisibility(0);
                            imageView.setImageDrawable(null);
                            if (!d3) {
                                i2 = 8;
                            }
                            imageView.setVisibility(i2);
                            return;
                        }
                        imageView2.setImageDrawable(null);
                        imageView2.setVisibility(8);
                        return;
                    default:
                        C1342kJ c1342kJ4 = AbstractC1576nz.a;
                        if (abstractC0955eJ == c1342kJ4) {
                            int b5 = c1470mJ.b(c1342kJ4);
                            if (b5 != 0) {
                                view2.setPadding(view2.getContext().getResources().getDimensionPixelSize(b5), view2.getPaddingTop(), view2.getPaddingRight(), view2.getPaddingBottom());
                                return;
                            }
                            return;
                        }
                        C1342kJ c1342kJ5 = AbstractC1576nz.b;
                        if (abstractC0955eJ == c1342kJ5 && (b2 = c1470mJ.b(c1342kJ5)) != 0) {
                            view2.setPadding(view2.getPaddingLeft(), view2.getPaddingTop(), view2.getContext().getResources().getDimensionPixelSize(b2), view2.getPaddingBottom());
                            return;
                        }
                        return;
                }
            }
        });
        final int i2 = 1;
        qd.a(0, new C0076Cy(YJ.I), new InterfaceC1598oJ() { // from class: WV.Ya
            @Override // WV.InterfaceC1598oJ
            public final void a(C1470mJ c1470mJ, Object obj, Object obj2) {
                Drawable b;
                int b2;
                View view2 = (View) obj;
                AbstractC0955eJ abstractC0955eJ = (AbstractC0955eJ) obj2;
                switch (i2) {
                    case 0:
                        TextView textView = (TextView) view2.findViewById(WJ.p0);
                        ImageView imageView = (ImageView) view2.findViewById(WJ.o0);
                        ImageView imageView2 = (ImageView) view2.findViewById(WJ.n0);
                        C1342kJ c1342kJ = AbstractC1192hz.a;
                        if (abstractC0955eJ == c1342kJ) {
                            int b3 = c1470mJ.b(c1342kJ);
                            if (b3 != 0) {
                                textView.setText(b3);
                                return;
                            }
                            return;
                        }
                        C1406lJ c1406lJ = AbstractC1192hz.b;
                        if (abstractC0955eJ == c1406lJ) {
                            CharSequence charSequence = (CharSequence) c1470mJ.c(c1406lJ);
                            if (charSequence != null) {
                                textView.setText(charSequence);
                                return;
                            }
                            return;
                        }
                        C1406lJ c1406lJ2 = AbstractC1192hz.c;
                        if (abstractC0955eJ == c1406lJ2) {
                            textView.setContentDescription((CharSequence) c1470mJ.c(c1406lJ2));
                            return;
                        }
                        C1342kJ c1342kJ2 = AbstractC1192hz.d;
                        C1085gJ c1085gJ = AbstractC1192hz.o;
                        int i22 = 4;
                        if (abstractC0955eJ != c1342kJ2 && abstractC0955eJ != AbstractC1192hz.f) {
                            C1406lJ c1406lJ3 = AbstractC1192hz.e;
                            if (abstractC0955eJ == c1406lJ3) {
                                Drawable drawable = (Drawable) c1470mJ.c(c1406lJ3);
                                boolean d = c1470mJ.d(c1085gJ);
                                if (drawable != null) {
                                    imageView.setImageDrawable(drawable);
                                    imageView.setVisibility(0);
                                    imageView2.setImageDrawable(null);
                                    imageView2.setVisibility(8);
                                    return;
                                }
                                imageView.setImageDrawable(null);
                                if (!d) {
                                    i22 = 8;
                                }
                                imageView.setVisibility(i22);
                                return;
                            }
                            if (abstractC0955eJ != AbstractC1192hz.g && abstractC0955eJ != AbstractC1192hz.h && abstractC0955eJ != AbstractC1192hz.i && abstractC0955eJ != AbstractC1192hz.j) {
                                if (abstractC0955eJ == c1085gJ) {
                                    if (imageView.getVisibility() != 0) {
                                        boolean d2 = c1470mJ.d(c1085gJ);
                                        imageView.setImageDrawable(null);
                                        if (!d2) {
                                            i22 = 8;
                                        }
                                        imageView.setVisibility(i22);
                                        return;
                                    }
                                    return;
                                }
                                C1278jJ c1278jJ = AbstractC1192hz.k;
                                if (abstractC0955eJ == c1278jJ) {
                                    textView.setEnabled(c1470mJ.d(c1278jJ));
                                    imageView.setEnabled(c1470mJ.d(c1278jJ));
                                    imageView2.setEnabled(c1470mJ.d(c1278jJ));
                                    return;
                                }
                                C1342kJ c1342kJ3 = AbstractC1192hz.l;
                                if (abstractC0955eJ == c1342kJ3) {
                                    if (c1470mJ.b(c1342kJ3) != 0) {
                                        imageView.setImageTintList(AbstractC0810c3.a(view2.getContext(), c1470mJ.b(c1342kJ3)));
                                        imageView2.setImageTintList(AbstractC0810c3.a(view2.getContext(), c1470mJ.b(c1342kJ3)));
                                        return;
                                    } else {
                                        imageView.setImageTintList(null);
                                        imageView2.setImageTintList(null);
                                        return;
                                    }
                                }
                                C1150hJ c1150hJ = AbstractC1192hz.m;
                                if (abstractC0955eJ == c1150hJ) {
                                    textView.setTextAppearance(c1470mJ.b(c1150hJ));
                                    return;
                                }
                                C1085gJ c1085gJ2 = AbstractC1192hz.n;
                                if (abstractC0955eJ == c1085gJ2) {
                                    if (c1470mJ.d(c1085gJ2)) {
                                        textView.setMaxLines(1);
                                        textView.setEllipsize(TextUtils.TruncateAt.END);
                                        return;
                                    } else {
                                        textView.setEllipsize(null);
                                        return;
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        int b4 = c1470mJ.b((C1150hJ) abstractC0955eJ);
                        if (b4 == 0) {
                            b = null;
                        } else {
                            b = AbstractC0810c3.b(view2.getContext(), b4);
                        }
                        boolean d3 = c1470mJ.d(c1085gJ);
                        if (abstractC0955eJ == c1342kJ2) {
                            if (b != null) {
                                imageView.setImageDrawable(b);
                                imageView.setVisibility(0);
                                imageView2.setImageDrawable(null);
                                imageView2.setVisibility(8);
                                return;
                            }
                            imageView.setImageDrawable(null);
                            if (!d3) {
                                i22 = 8;
                            }
                            imageView.setVisibility(i22);
                            return;
                        }
                        if (b != null) {
                            imageView2.setImageDrawable(b);
                            imageView2.setVisibility(0);
                            imageView.setImageDrawable(null);
                            if (!d3) {
                                i22 = 8;
                            }
                            imageView.setVisibility(i22);
                            return;
                        }
                        imageView2.setImageDrawable(null);
                        imageView2.setVisibility(8);
                        return;
                    default:
                        C1342kJ c1342kJ4 = AbstractC1576nz.a;
                        if (abstractC0955eJ == c1342kJ4) {
                            int b5 = c1470mJ.b(c1342kJ4);
                            if (b5 != 0) {
                                view2.setPadding(view2.getContext().getResources().getDimensionPixelSize(b5), view2.getPaddingTop(), view2.getPaddingRight(), view2.getPaddingBottom());
                                return;
                            }
                            return;
                        }
                        C1342kJ c1342kJ5 = AbstractC1576nz.b;
                        if (abstractC0955eJ == c1342kJ5 && (b2 = c1470mJ.b(c1342kJ5)) != 0) {
                            view2.setPadding(view2.getPaddingLeft(), view2.getPaddingTop(), view2.getContext().getResources().getDimensionPixelSize(b2), view2.getPaddingBottom());
                            return;
                        }
                        return;
                }
            }
        });
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        int i2;
        Object obj;
        C1470mJ c1470mJ = ((PA) this.b.a.b.get(i)).b;
        VN vn = this.e.a;
        int i3 = SelectionPopupControllerImpl.O;
        SelectionPopupControllerImpl selectionPopupControllerImpl = vn.a;
        selectionPopupControllerImpl.getClass();
        vn.b.getClass();
        C1342kJ c1342kJ = AbstractC1192hz.g;
        HashMap hashMap = c1470mJ.b;
        int i4 = 0;
        if (hashMap.containsKey(c1342kJ)) {
            i2 = c1470mJ.b(c1342kJ);
        } else {
            i2 = 0;
        }
        C1342kJ c1342kJ2 = AbstractC1192hz.h;
        if (hashMap.containsKey(c1342kJ2)) {
            i4 = c1470mJ.b(c1342kJ2);
        }
        selectionPopupControllerImpl.y(i2, i4);
        H0 h0 = selectionPopupControllerImpl.f;
        C1406lJ c1406lJ = AbstractC1192hz.j;
        Object obj2 = null;
        if (hashMap.containsKey(c1406lJ)) {
            obj = c1470mJ.c(c1406lJ);
        } else {
            obj = null;
        }
        Intent intent = (Intent) obj;
        C1406lJ c1406lJ2 = AbstractC1192hz.i;
        if (hashMap.containsKey(c1406lJ2)) {
            obj2 = c1470mJ.c(c1406lJ2);
        }
        h0.a(i2, i4, intent, (View.OnClickListener) obj2);
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }
}

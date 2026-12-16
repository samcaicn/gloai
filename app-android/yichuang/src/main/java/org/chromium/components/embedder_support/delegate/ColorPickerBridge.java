package org.chromium.components.embedder_support.delegate;

import WV.AbstractC0191Hj;
import WV.AbstractC0721ah;
import WV.AbstractC2003uf;
import WV.AbstractC2067vf;
import WV.AlertDialogC1939tf;
import WV.C0826cJ;
import WV.C1085gJ;
import WV.C1150hJ;
import WV.C1278jJ;
import WV.C1364kf;
import WV.C1470mJ;
import WV.C1620of;
import WV.C1662pJ;
import WV.C2323zf;
import WV.InterfaceC1598oJ;
import WV.PA;
import WV.QA;
import WV.QD;
import android.content.Context;
import android.view.View;
import android.widget.ListAdapter;
import java.util.ArrayList;
import java.util.HashMap;
import org.chromium.base.Callback;
import org.chromium.components.embedder_support.delegate.ColorPickerAdvanced;
import org.chromium.components.embedder_support.delegate.ColorPickerSuggestionsView;
import org.chromium.ui.base.WindowAndroid;
import org.chromium.ui.widget.ButtonCompat;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ColorPickerBridge {
    public final long a;
    public final C1620of b;

    public ColorPickerBridge(long j, Context context) {
        this.a = j;
        C1364kf c1364kf = new C1364kf(this);
        int[] iArr = C1620of.i;
        this.b = new C1620of(context, c1364kf, new AlertDialogC1939tf(context));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ColorPickerBridge create(long j, WindowAndroid windowAndroid) {
        if (windowAndroid != null) {
            Context context = (Context) windowAndroid.d.get();
            if (AbstractC0721ah.a(context) == null) {
                return null;
            }
            return new ColorPickerBridge(j, context);
        }
        return null;
    }

    public final void addColorSuggestion(int i, String str) {
        C1620of c1620of = this.b;
        if (c1620of != null) {
            c1620of.e.add(new C2323zf(i, str));
        }
    }

    public final void closeColorPicker() {
        this.b.d.dismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [WV.bJ, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, WV.RA] */
    /* JADX WARN: Type inference failed for: r5v4, types: [WV.bJ, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v0, types: [WV.dJ, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v2, types: [WV.fJ, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v4, types: [WV.fJ, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0, types: [WV.dJ, java.lang.Object] */
    public final void showColorPicker(int i) {
        int min;
        final C1620of c1620of = this.b;
        c1620of.a = i;
        ArrayList arrayList = c1620of.e;
        if (arrayList.isEmpty()) {
            for (int i2 = 0; i2 < 8; i2++) {
                arrayList.add(new C2323zf(C1620of.i[i2], c1620of.b.getString(C1620of.j[i2])));
            }
        }
        c1620of.g = new QA();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            C2323zf c2323zf = (C2323zf) arrayList.get(i3);
            HashMap a = C1470mJ.a(AbstractC2067vf.f);
            C1150hJ c1150hJ = AbstractC2067vf.a;
            ?? obj = new Object();
            obj.a = i3;
            a.put(c1150hJ, obj);
            C1150hJ c1150hJ2 = AbstractC2067vf.b;
            int i4 = c2323zf.a;
            ?? obj2 = new Object();
            obj2.a = i4;
            a.put(c1150hJ2, obj2);
            C1085gJ c1085gJ = AbstractC2067vf.c;
            ?? obj3 = new Object();
            obj3.a = c2323zf.b;
            a.put(c1085gJ, obj3);
            C1278jJ c1278jJ = AbstractC2067vf.d;
            ?? obj4 = new Object();
            obj4.a = false;
            a.put(c1278jJ, obj4);
            C1085gJ c1085gJ2 = AbstractC2067vf.e;
            final int i5 = 3;
            Callback callback = new Callback() { // from class: WV.nf
                @Override // org.chromium.base.Callback
                /* renamed from: onResult */
                public final void a(Object obj5) {
                    switch (i5) {
                        case 0:
                            int intValue = ((Integer) obj5).intValue();
                            C1620of c1620of2 = c1620of;
                            C1470mJ c1470mJ = c1620of2.f;
                            C1342kJ c1342kJ = AbstractC2003uf.b;
                            if (c1470mJ.b(c1342kJ) != -1) {
                                ((PA) c1620of2.g.b.get(c1620of2.f.b(c1342kJ))).b.f(AbstractC2067vf.d, false);
                                c1620of2.f.g(c1342kJ, -1);
                            }
                            c1620of2.f.g(AbstractC2003uf.a, intValue);
                            return;
                        case 1:
                            c1620of.f.f(AbstractC2003uf.e, !r5.d(r6));
                            return;
                        case 2:
                            boolean booleanValue = ((Boolean) obj5).booleanValue();
                            C1620of c1620of3 = c1620of;
                            C1364kf c1364kf = c1620of3.c;
                            if (booleanValue) {
                                c1364kf.a(Integer.valueOf(c1620of3.f.b(AbstractC2003uf.a)));
                                return;
                            } else {
                                c1364kf.a(Integer.valueOf(c1620of3.a));
                                return;
                            }
                        default:
                            int intValue2 = ((Integer) obj5).intValue();
                            C1620of c1620of4 = c1620of;
                            C1470mJ c1470mJ2 = c1620of4.f;
                            C1342kJ c1342kJ2 = AbstractC2003uf.b;
                            int b = c1470mJ2.b(c1342kJ2);
                            C1278jJ c1278jJ2 = AbstractC2067vf.d;
                            if (b != -1) {
                                ((PA) c1620of4.g.b.get(c1620of4.f.b(c1342kJ2))).b.f(c1278jJ2, false);
                            }
                            ((PA) c1620of4.g.b.get(intValue2)).b.f(c1278jJ2, true);
                            c1620of4.f.g(c1342kJ2, intValue2);
                            c1620of4.f.g(AbstractC2003uf.a, ((PA) c1620of4.g.b.get(intValue2)).b.b(AbstractC2067vf.b));
                            return;
                    }
                }
            };
            ?? obj5 = new Object();
            obj5.a = callback;
            a.put(c1085gJ2, obj5);
            c1620of.g.b(new PA(0, new C1470mJ(a)));
        }
        QD qd = new QD(c1620of.g);
        c1620of.h = qd;
        final int i6 = 0;
        qd.a(0, new Object(), new InterfaceC1598oJ() { // from class: WV.mf
            @Override // WV.InterfaceC1598oJ
            public final void a(final C1470mJ c1470mJ, Object obj6, Object obj7) {
                switch (i6) {
                    case 0:
                        View view = (View) obj6;
                        AbstractC0955eJ abstractC0955eJ = (AbstractC0955eJ) obj7;
                        C1150hJ c1150hJ3 = AbstractC2067vf.b;
                        if (c1150hJ3 == abstractC0955eJ) {
                            view.findViewById(WJ.o).setBackgroundColor(c1470mJ.b(c1150hJ3));
                            return;
                        } else {
                            if (AbstractC2067vf.e == abstractC0955eJ) {
                                view.setOnClickListener(new View.OnClickListener() { // from class: WV.wf
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        C1085gJ c1085gJ3 = AbstractC2067vf.e;
                                        C1470mJ c1470mJ2 = C1470mJ.this;
                                        ((Callback) c1470mJ2.c(c1085gJ3)).a(Integer.valueOf(c1470mJ2.b(AbstractC2067vf.a)));
                                    }
                                });
                                return;
                            }
                            view.setContentDescription((CharSequence) c1470mJ.c(AbstractC2067vf.c));
                            view.setSelected(c1470mJ.d(AbstractC2067vf.d));
                            view.setAccessibilityDelegate(new C2195xf(c1470mJ));
                            return;
                        }
                    default:
                        AlertDialogC1939tf alertDialogC1939tf = (AlertDialogC1939tf) obj6;
                        AbstractC0955eJ abstractC0955eJ2 = (AbstractC0955eJ) obj7;
                        C1342kJ c1342kJ = AbstractC2003uf.a;
                        if (c1342kJ == abstractC0955eJ2) {
                            int b = c1470mJ.b(c1342kJ);
                            alertDialogC1939tf.f.setBackgroundColor(b);
                            alertDialogC1939tf.g.setContentDescription(AbstractC1960u.a(alertDialogC1939tf.getContext().getString(AbstractC0763bK.G), String.format("#%06X", Integer.valueOf(b & 16777215))));
                            return;
                        }
                        C1150hJ c1150hJ4 = AbstractC2003uf.c;
                        if (c1150hJ4 == abstractC0955eJ2) {
                            alertDialogC1939tf.e.setNumColumns(c1470mJ.b(c1150hJ4));
                            return;
                        }
                        C1085gJ c1085gJ3 = AbstractC2003uf.d;
                        if (c1085gJ3 == abstractC0955eJ2) {
                            QD qd2 = (QD) c1470mJ.c(c1085gJ3);
                            ColorPickerSuggestionsView colorPickerSuggestionsView = alertDialogC1939tf.e;
                            colorPickerSuggestionsView.setAdapter((ListAdapter) qd2);
                            colorPickerSuggestionsView.setAccessibilityDelegate(new C1875sf(alertDialogC1939tf, qd2));
                            return;
                        }
                        C1278jJ c1278jJ2 = AbstractC2003uf.e;
                        if (c1278jJ2 == abstractC0955eJ2) {
                            boolean d = c1470mJ.d(c1278jJ2);
                            ColorPickerAdvanced colorPickerAdvanced = alertDialogC1939tf.i;
                            ColorPickerSuggestionsView colorPickerSuggestionsView2 = alertDialogC1939tf.e;
                            ButtonCompat buttonCompat = alertDialogC1939tf.h;
                            if (d) {
                                buttonCompat.setText(AbstractC0763bK.B);
                                colorPickerSuggestionsView2.setVisibility(8);
                                colorPickerAdvanced.setVisibility(0);
                                return;
                            } else {
                                buttonCompat.setText(AbstractC0763bK.v);
                                colorPickerSuggestionsView2.setVisibility(0);
                                colorPickerAdvanced.setVisibility(8);
                                return;
                            }
                        }
                        C1085gJ c1085gJ4 = AbstractC2003uf.f;
                        if (c1085gJ4 == abstractC0955eJ2) {
                            alertDialogC1939tf.a = (Callback) c1470mJ.c(c1085gJ4);
                            return;
                        }
                        C1085gJ c1085gJ5 = AbstractC2003uf.g;
                        if (c1085gJ5 == abstractC0955eJ2) {
                            alertDialogC1939tf.b = (Callback) c1470mJ.c(c1085gJ5);
                            return;
                        }
                        C1085gJ c1085gJ6 = AbstractC2003uf.h;
                        if (c1085gJ6 == abstractC0955eJ2) {
                            alertDialogC1939tf.c = (Callback) c1470mJ.c(c1085gJ6);
                            return;
                        }
                        C1085gJ c1085gJ7 = AbstractC2003uf.i;
                        if (c1085gJ7 == abstractC0955eJ2) {
                            alertDialogC1939tf.d = (Callback) c1470mJ.c(c1085gJ7);
                            return;
                        }
                        return;
                }
            }
        });
        C0826cJ c0826cJ = new C0826cJ(AbstractC2003uf.j);
        c0826cJ.b(AbstractC2003uf.a, i);
        c0826cJ.b(AbstractC2003uf.b, -1);
        C1150hJ c1150hJ3 = AbstractC2003uf.c;
        if (arrayList.size() <= 5) {
            min = arrayList.size();
        } else {
            min = Math.min(5, (arrayList.size() % 2) + (arrayList.size() / 2));
        }
        c0826cJ.b(c1150hJ3, min);
        c0826cJ.a(AbstractC2003uf.d, c1620of.h);
        C1278jJ c1278jJ2 = AbstractC2003uf.e;
        ?? obj6 = new Object();
        obj6.a = false;
        HashMap hashMap = c0826cJ.a;
        hashMap.put(c1278jJ2, obj6);
        final int i7 = 0;
        c0826cJ.a(AbstractC2003uf.f, new Callback() { // from class: WV.nf
            @Override // org.chromium.base.Callback
            /* renamed from: onResult */
            public final void a(Object obj52) {
                switch (i7) {
                    case 0:
                        int intValue = ((Integer) obj52).intValue();
                        C1620of c1620of2 = c1620of;
                        C1470mJ c1470mJ = c1620of2.f;
                        C1342kJ c1342kJ = AbstractC2003uf.b;
                        if (c1470mJ.b(c1342kJ) != -1) {
                            ((PA) c1620of2.g.b.get(c1620of2.f.b(c1342kJ))).b.f(AbstractC2067vf.d, false);
                            c1620of2.f.g(c1342kJ, -1);
                        }
                        c1620of2.f.g(AbstractC2003uf.a, intValue);
                        return;
                    case 1:
                        c1620of.f.f(AbstractC2003uf.e, !r5.d(r6));
                        return;
                    case 2:
                        boolean booleanValue = ((Boolean) obj52).booleanValue();
                        C1620of c1620of3 = c1620of;
                        C1364kf c1364kf = c1620of3.c;
                        if (booleanValue) {
                            c1364kf.a(Integer.valueOf(c1620of3.f.b(AbstractC2003uf.a)));
                            return;
                        } else {
                            c1364kf.a(Integer.valueOf(c1620of3.a));
                            return;
                        }
                    default:
                        int intValue2 = ((Integer) obj52).intValue();
                        C1620of c1620of4 = c1620of;
                        C1470mJ c1470mJ2 = c1620of4.f;
                        C1342kJ c1342kJ2 = AbstractC2003uf.b;
                        int b = c1470mJ2.b(c1342kJ2);
                        C1278jJ c1278jJ22 = AbstractC2067vf.d;
                        if (b != -1) {
                            ((PA) c1620of4.g.b.get(c1620of4.f.b(c1342kJ2))).b.f(c1278jJ22, false);
                        }
                        ((PA) c1620of4.g.b.get(intValue2)).b.f(c1278jJ22, true);
                        c1620of4.f.g(c1342kJ2, intValue2);
                        c1620of4.f.g(AbstractC2003uf.a, ((PA) c1620of4.g.b.get(intValue2)).b.b(AbstractC2067vf.b));
                        return;
                }
            }
        });
        final int i8 = 1;
        c0826cJ.a(AbstractC2003uf.g, new Callback() { // from class: WV.nf
            @Override // org.chromium.base.Callback
            /* renamed from: onResult */
            public final void a(Object obj52) {
                switch (i8) {
                    case 0:
                        int intValue = ((Integer) obj52).intValue();
                        C1620of c1620of2 = c1620of;
                        C1470mJ c1470mJ = c1620of2.f;
                        C1342kJ c1342kJ = AbstractC2003uf.b;
                        if (c1470mJ.b(c1342kJ) != -1) {
                            ((PA) c1620of2.g.b.get(c1620of2.f.b(c1342kJ))).b.f(AbstractC2067vf.d, false);
                            c1620of2.f.g(c1342kJ, -1);
                        }
                        c1620of2.f.g(AbstractC2003uf.a, intValue);
                        return;
                    case 1:
                        c1620of.f.f(AbstractC2003uf.e, !r5.d(r6));
                        return;
                    case 2:
                        boolean booleanValue = ((Boolean) obj52).booleanValue();
                        C1620of c1620of3 = c1620of;
                        C1364kf c1364kf = c1620of3.c;
                        if (booleanValue) {
                            c1364kf.a(Integer.valueOf(c1620of3.f.b(AbstractC2003uf.a)));
                            return;
                        } else {
                            c1364kf.a(Integer.valueOf(c1620of3.a));
                            return;
                        }
                    default:
                        int intValue2 = ((Integer) obj52).intValue();
                        C1620of c1620of4 = c1620of;
                        C1470mJ c1470mJ2 = c1620of4.f;
                        C1342kJ c1342kJ2 = AbstractC2003uf.b;
                        int b = c1470mJ2.b(c1342kJ2);
                        C1278jJ c1278jJ22 = AbstractC2067vf.d;
                        if (b != -1) {
                            ((PA) c1620of4.g.b.get(c1620of4.f.b(c1342kJ2))).b.f(c1278jJ22, false);
                        }
                        ((PA) c1620of4.g.b.get(intValue2)).b.f(c1278jJ22, true);
                        c1620of4.f.g(c1342kJ2, intValue2);
                        c1620of4.f.g(AbstractC2003uf.a, ((PA) c1620of4.g.b.get(intValue2)).b.b(AbstractC2067vf.b));
                        return;
                }
            }
        });
        final int i9 = 2;
        c0826cJ.a(AbstractC2003uf.h, new Callback() { // from class: WV.nf
            @Override // org.chromium.base.Callback
            /* renamed from: onResult */
            public final void a(Object obj52) {
                switch (i9) {
                    case 0:
                        int intValue = ((Integer) obj52).intValue();
                        C1620of c1620of2 = c1620of;
                        C1470mJ c1470mJ = c1620of2.f;
                        C1342kJ c1342kJ = AbstractC2003uf.b;
                        if (c1470mJ.b(c1342kJ) != -1) {
                            ((PA) c1620of2.g.b.get(c1620of2.f.b(c1342kJ))).b.f(AbstractC2067vf.d, false);
                            c1620of2.f.g(c1342kJ, -1);
                        }
                        c1620of2.f.g(AbstractC2003uf.a, intValue);
                        return;
                    case 1:
                        c1620of.f.f(AbstractC2003uf.e, !r5.d(r6));
                        return;
                    case 2:
                        boolean booleanValue = ((Boolean) obj52).booleanValue();
                        C1620of c1620of3 = c1620of;
                        C1364kf c1364kf = c1620of3.c;
                        if (booleanValue) {
                            c1364kf.a(Integer.valueOf(c1620of3.f.b(AbstractC2003uf.a)));
                            return;
                        } else {
                            c1364kf.a(Integer.valueOf(c1620of3.a));
                            return;
                        }
                    default:
                        int intValue2 = ((Integer) obj52).intValue();
                        C1620of c1620of4 = c1620of;
                        C1470mJ c1470mJ2 = c1620of4.f;
                        C1342kJ c1342kJ2 = AbstractC2003uf.b;
                        int b = c1470mJ2.b(c1342kJ2);
                        C1278jJ c1278jJ22 = AbstractC2067vf.d;
                        if (b != -1) {
                            ((PA) c1620of4.g.b.get(c1620of4.f.b(c1342kJ2))).b.f(c1278jJ22, false);
                        }
                        ((PA) c1620of4.g.b.get(intValue2)).b.f(c1278jJ22, true);
                        c1620of4.f.g(c1342kJ2, intValue2);
                        c1620of4.f.g(AbstractC2003uf.a, ((PA) c1620of4.g.b.get(intValue2)).b.b(AbstractC2067vf.b));
                        return;
                }
            }
        });
        c0826cJ.a(AbstractC2003uf.i, c1620of.c);
        C1470mJ c1470mJ = new C1470mJ(hashMap);
        c1620of.f = c1470mJ;
        final int i10 = 1;
        InterfaceC1598oJ interfaceC1598oJ = new InterfaceC1598oJ() { // from class: WV.mf
            @Override // WV.InterfaceC1598oJ
            public final void a(final C1470mJ c1470mJ2, Object obj62, Object obj7) {
                switch (i10) {
                    case 0:
                        View view = (View) obj62;
                        AbstractC0955eJ abstractC0955eJ = (AbstractC0955eJ) obj7;
                        C1150hJ c1150hJ32 = AbstractC2067vf.b;
                        if (c1150hJ32 == abstractC0955eJ) {
                            view.findViewById(WJ.o).setBackgroundColor(c1470mJ2.b(c1150hJ32));
                            return;
                        } else {
                            if (AbstractC2067vf.e == abstractC0955eJ) {
                                view.setOnClickListener(new View.OnClickListener() { // from class: WV.wf
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        C1085gJ c1085gJ3 = AbstractC2067vf.e;
                                        C1470mJ c1470mJ22 = C1470mJ.this;
                                        ((Callback) c1470mJ22.c(c1085gJ3)).a(Integer.valueOf(c1470mJ22.b(AbstractC2067vf.a)));
                                    }
                                });
                                return;
                            }
                            view.setContentDescription((CharSequence) c1470mJ2.c(AbstractC2067vf.c));
                            view.setSelected(c1470mJ2.d(AbstractC2067vf.d));
                            view.setAccessibilityDelegate(new C2195xf(c1470mJ2));
                            return;
                        }
                    default:
                        AlertDialogC1939tf alertDialogC1939tf = (AlertDialogC1939tf) obj62;
                        AbstractC0955eJ abstractC0955eJ2 = (AbstractC0955eJ) obj7;
                        C1342kJ c1342kJ = AbstractC2003uf.a;
                        if (c1342kJ == abstractC0955eJ2) {
                            int b = c1470mJ2.b(c1342kJ);
                            alertDialogC1939tf.f.setBackgroundColor(b);
                            alertDialogC1939tf.g.setContentDescription(AbstractC1960u.a(alertDialogC1939tf.getContext().getString(AbstractC0763bK.G), String.format("#%06X", Integer.valueOf(b & 16777215))));
                            return;
                        }
                        C1150hJ c1150hJ4 = AbstractC2003uf.c;
                        if (c1150hJ4 == abstractC0955eJ2) {
                            alertDialogC1939tf.e.setNumColumns(c1470mJ2.b(c1150hJ4));
                            return;
                        }
                        C1085gJ c1085gJ3 = AbstractC2003uf.d;
                        if (c1085gJ3 == abstractC0955eJ2) {
                            QD qd2 = (QD) c1470mJ2.c(c1085gJ3);
                            ColorPickerSuggestionsView colorPickerSuggestionsView = alertDialogC1939tf.e;
                            colorPickerSuggestionsView.setAdapter((ListAdapter) qd2);
                            colorPickerSuggestionsView.setAccessibilityDelegate(new C1875sf(alertDialogC1939tf, qd2));
                            return;
                        }
                        C1278jJ c1278jJ22 = AbstractC2003uf.e;
                        if (c1278jJ22 == abstractC0955eJ2) {
                            boolean d = c1470mJ2.d(c1278jJ22);
                            ColorPickerAdvanced colorPickerAdvanced = alertDialogC1939tf.i;
                            ColorPickerSuggestionsView colorPickerSuggestionsView2 = alertDialogC1939tf.e;
                            ButtonCompat buttonCompat = alertDialogC1939tf.h;
                            if (d) {
                                buttonCompat.setText(AbstractC0763bK.B);
                                colorPickerSuggestionsView2.setVisibility(8);
                                colorPickerAdvanced.setVisibility(0);
                                return;
                            } else {
                                buttonCompat.setText(AbstractC0763bK.v);
                                colorPickerSuggestionsView2.setVisibility(0);
                                colorPickerAdvanced.setVisibility(8);
                                return;
                            }
                        }
                        C1085gJ c1085gJ4 = AbstractC2003uf.f;
                        if (c1085gJ4 == abstractC0955eJ2) {
                            alertDialogC1939tf.a = (Callback) c1470mJ2.c(c1085gJ4);
                            return;
                        }
                        C1085gJ c1085gJ5 = AbstractC2003uf.g;
                        if (c1085gJ5 == abstractC0955eJ2) {
                            alertDialogC1939tf.b = (Callback) c1470mJ2.c(c1085gJ5);
                            return;
                        }
                        C1085gJ c1085gJ6 = AbstractC2003uf.h;
                        if (c1085gJ6 == abstractC0955eJ2) {
                            alertDialogC1939tf.c = (Callback) c1470mJ2.c(c1085gJ6);
                            return;
                        }
                        C1085gJ c1085gJ7 = AbstractC2003uf.i;
                        if (c1085gJ7 == abstractC0955eJ2) {
                            alertDialogC1939tf.d = (Callback) c1470mJ2.c(c1085gJ7);
                            return;
                        }
                        return;
                }
            }
        };
        AlertDialogC1939tf alertDialogC1939tf = c1620of.d;
        new C1662pJ(c1470mJ, alertDialogC1939tf, interfaceC1598oJ, true);
        alertDialogC1939tf.show();
        AbstractC0191Hj.a(5);
    }
}

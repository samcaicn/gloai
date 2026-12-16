package org.chromium.components.autofill;

import J.N;
import WV.AbstractC0721ah;
import WV.AbstractC1663pK;
import WV.C0192Hk;
import WV.C1251iv;
import WV.C1299je;
import WV.C1670pR;
import WV.C5;
import WV.E5;
import WV.I5;
import WV.InterfaceC0842cZ;
import WV.K5;
import WV.KI;
import WV.L5;
import WV.LI;
import WV.O5;
import WV.P5;
import WV.Q5;
import WV.R5;
import WV.S5;
import WV.T5;
import WV.X5;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.autofill.VirtualViewFillInfo;
import android.widget.ListAdapter;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import org.chromium.components.autofill_public.ViewType;
import org.chromium.content.browser.accessibility.WebContentsAccessibilityImpl;
import org.chromium.content.browser.webcontents.WebContentsImpl;
import org.chromium.content_public.browser.WebContents;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import org.chromium.ui.base.ViewAndroidDelegate;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class AutofillProvider {
    public I5 a;
    public ViewGroup b;
    public WebContents c;
    public T5 d;
    public long e;
    public R5 f;
    public long g;
    public C1299je h;
    public L5 i;
    public X5[] j;
    public WebContentsAccessibilityImpl k;
    public View l;
    public LI m;
    public boolean n;

    public final boolean a(int i) {
        if (((FormFieldData) this.d.a.d.get((short) i)).i == 3) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0025, code lost:
    
        if (r1 != 3) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(int r6, boolean r7) {
        /*
            r5 = this;
            if (r7 != 0) goto La
            boolean r7 = r5.a(r6)
            if (r7 == 0) goto La
            goto L7e
        La:
            WV.T5 r7 = r5.d
            org.chromium.components.autofill.FormData r7 = r7.a
            java.util.List r7 = r7.d
            java.lang.Object r7 = r7.get(r6)
            org.chromium.components.autofill.FormFieldData r7 = (org.chromium.components.autofill.FormFieldData) r7
            r0 = 0
            if (r7 != 0) goto L1a
            goto L57
        L1a:
            int r1 = r7.i
            if (r1 == 0) goto L51
            r2 = 1
            if (r1 == r2) goto L4a
            r2 = 2
            if (r1 == r2) goto L28
            r2 = 3
            if (r1 == r2) goto L51
            goto L57
        L28:
            java.lang.String r1 = r7.p
            r2 = -1
            java.lang.String[] r7 = r7.g
            if (r7 == 0) goto L41
            if (r1 == 0) goto L41
            r3 = 0
        L32:
            int r4 = r7.length
            if (r3 >= r4) goto L41
            r4 = r7[r3]
            boolean r4 = r1.equals(r4)
            if (r4 == 0) goto L3e
            goto L42
        L3e:
            int r3 = r3 + 1
            goto L32
        L41:
            r3 = r2
        L42:
            if (r3 != r2) goto L45
            goto L57
        L45:
            android.view.autofill.AutofillValue r0 = android.view.autofill.AutofillValue.forList(r3)
            goto L57
        L4a:
            boolean r7 = r7.o
            android.view.autofill.AutofillValue r0 = android.view.autofill.AutofillValue.forToggle(r7)
            goto L57
        L51:
            java.lang.String r7 = r7.p
            android.view.autofill.AutofillValue r0 = android.view.autofill.AutofillValue.forText(r7)
        L57:
            if (r0 != 0) goto L5a
            goto L7e
        L5a:
            android.view.ViewGroup r7 = r5.b
            WV.T5 r1 = r5.d
            short r6 = (short) r6
            int r6 = r1.a(r6)
            WV.I5 r5 = r5.a
            boolean r1 = r5.f
            if (r1 != 0) goto L7e
            boolean r1 = r5.a()
            if (r1 == 0) goto L70
            goto L7e
        L70:
            boolean r1 = WV.I5.i
            if (r1 == 0) goto L79
            java.lang.String r1 = "notifyVirtualValueChanged"
            WV.I5.b(r1)
        L79:
            android.view.autofill.AutofillManager r5 = r5.b
            r5.notifyValueChanged(r7, r6, r0)
        L7e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.chromium.components.autofill.AutofillProvider.b(int, boolean):void");
    }

    public final void c(View view, int i, Rect rect) {
        if (!a(i)) {
            int a = this.d.a((short) i);
            I5 i5 = this.a;
            if (i5.f) {
                Log.w("cr_AwAutofillManager", "Autofill is disabled: AutofillManager isn't available in given Context.");
            } else {
                if (i5.a()) {
                    return;
                }
                if (I5.i) {
                    I5.b("notifyVirtualViewEntered");
                }
                i5.b.notifyViewEntered(view, a, rect);
            }
        }
    }

    public final void cancelSession() {
        I5 i5 = this.a;
        if (!i5.f && !i5.a()) {
            if (I5.i) {
                I5.b("cancel");
            }
            i5.b.cancel();
        }
        this.m = null;
        this.d = null;
    }

    public final void d(View view, int i) {
        if (!a(i)) {
            int a = this.d.a((short) i);
            I5 i5 = this.a;
            if (!i5.f && !i5.a()) {
                if (I5.i) {
                    I5.b("notifyVirtualViewExited");
                }
                i5.b.notifyViewExited(view, a);
            }
        }
    }

    public final void e(boolean z, int i, float f, float f2, float f3, float f4, boolean z2) {
        T5 t5 = this.d;
        if (t5 != null) {
            S5 s5 = t5.b;
            if (z) {
                Rect h = h(new RectF(f, f2, f3 + f, f4 + f2));
                if (s5 == null || s5.a != i || !h.equals(s5.b)) {
                    if (s5 != null) {
                        d(this.b, s5.a);
                    }
                    c(this.b, i, h);
                    if (!z2) {
                        b(i, false);
                        this.g = System.currentTimeMillis();
                    }
                    this.d.b = new S5((short) i, h);
                    return;
                }
                return;
            }
            if (s5 == null) {
                return;
            }
            d(this.b, s5.a);
            this.d.b = null;
        }
    }

    public final boolean f() {
        boolean z;
        T5 t5 = this.d;
        if (t5 != null && t5.b != null) {
            I5 i5 = this.a;
            if (!i5.f && !i5.a()) {
                if (I5.i) {
                    I5.b("isAutofillInputUiShowing: " + i5.c);
                }
                z = i5.c;
            } else {
                z = false;
            }
            if (!z) {
                return true;
            }
        }
        return false;
    }

    public final void g(FormData formData) {
        float f = this.c.O().c.f;
        Matrix matrix = new Matrix();
        matrix.setScale(f, f);
        matrix.postTranslate(this.b.getScrollX(), this.b.getScrollY());
        for (FormFieldData formFieldData : formData.d) {
            RectF rectF = new RectF();
            matrix.mapRect(rectF, formFieldData.m);
            formFieldData.n = rectF;
        }
    }

    public final Rect h(RectF rectF) {
        int floor = (int) Math.floor(((WebContentsImpl) this.c).h.k);
        float f = this.c.O().c.f;
        RectF rectF2 = new RectF(rectF);
        Matrix matrix = new Matrix();
        matrix.setScale(f, f);
        this.b.getLocationOnScreen(r1);
        int i = r1[1] + floor;
        int[] iArr = {0, i};
        matrix.postTranslate(iArr[0], i);
        matrix.mapRect(rectF2);
        return new Rect((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
    }

    public final void hideDatalistPopup() {
        L5 l5 = this.i;
        if (l5 != null) {
            l5.a.g.f.dismiss();
            this.i = null;
            this.j = null;
            WebContentsAccessibilityImpl webContentsAccessibilityImpl = this.k;
            if (webContentsAccessibilityImpl != null && webContentsAccessibilityImpl.m()) {
                N.VJ(51, webContentsAccessibilityImpl.f);
                webContentsAccessibilityImpl.r = null;
            }
        }
    }

    public final void onDidFillAutofillFormData() {
        if (this.d != null) {
            for (int i = 0; i < this.d.a.d.size(); i++) {
                b(i, true);
            }
        }
    }

    public final void onFocusChanged(boolean z, int i, float f, float f2, float f3, float f4) {
        e(z, i, f, f2, f3, f4, false);
    }

    public final void onFormFieldDidChange(int i, float f, float f2, float f3, float f4) {
        short s;
        T5 t5 = this.d;
        if (t5 != null) {
            short s2 = (short) i;
            S5 s5 = t5.b;
            if (s5 != null && s2 == (s = s5.a)) {
                Rect h = h(new RectF(f, f2, f + f3, f2 + f4));
                if (!s5.b.equals(h)) {
                    d(this.b, i);
                    c(this.b, i, h);
                    this.d.b = new S5(s, h);
                }
            } else {
                e(true, i, f, f2, f3, f4, true);
            }
            b(i, false);
            boolean z = ((FormFieldData) this.d.a.d.get(s2)).s;
            Q5 q5 = this.f.a;
            if (q5 == null) {
                return;
            }
            if (z) {
                q5.a(16);
            } else {
                q5.a(8);
            }
        }
    }

    public final void onFormFieldVisibilitiesDidChange(int[] iArr) {
        if (this.d != null && iArr.length != 0) {
            Q5 q5 = this.f.a;
            if (q5 != null) {
                q5.a(32);
            }
            for (int i : iArr) {
                short s = (short) i;
                boolean z = ((FormFieldData) this.d.a.d.get(s)).q;
                if (!a(i)) {
                    ViewGroup viewGroup = this.b;
                    int a = this.d.a(s);
                    I5 i5 = this.a;
                    if (!i5.f && !i5.a()) {
                        if (I5.i) {
                            I5.b("notifyVirtualViewVisibilityChanged");
                        }
                        i5.b.notifyViewVisibilityChanged(viewGroup, a, z);
                    }
                }
            }
        }
    }

    public final void onFormSubmitted(int i) {
        int i2;
        int i3 = 0;
        if (this.d != null) {
            for (int i4 = 0; i4 < this.d.a.d.size(); i4++) {
                b(i4, true);
            }
        }
        I5 i5 = this.a;
        if (!i5.f && !i5.a()) {
            if (I5.i) {
                I5.b("commit source:" + i);
            }
            i5.b.commit();
        }
        this.d = null;
        R5 r5 = this.f;
        Q5 q5 = r5.a;
        if (q5 != null) {
            q5.a(64);
        }
        r5.b();
        P5 p5 = r5.d;
        if (p5 != null && !p5.c) {
            p5.c = true;
            if (p5.a) {
                if (p5.b) {
                    i2 = 2;
                } else {
                    i2 = 1;
                }
            } else {
                i2 = 0;
            }
            AbstractC1663pK.h(i2, 3, "Autofill.WebView.ServerPrediction.AwGSuggestionAvailability");
        }
        switch (i) {
            case 1:
                break;
            case 2:
                i3 = 1;
                break;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                i3 = 2;
                break;
            case 4:
                i3 = 4;
                break;
            case 5:
                i3 = 5;
                break;
            case 6:
                i3 = 6;
                break;
            default:
                i3 = 7;
                break;
        }
        AbstractC1663pK.h(i3, 7, "Autofill.WebView.SubmissionSource");
    }

    public final void onServerPredictionsAvailable() {
        T5 t5 = this.d;
        if (t5 == null) {
            return;
        }
        E5 e5 = t5.c;
        if (e5 != null) {
            ArrayList arrayList = new ArrayList();
            for (FormFieldData formFieldData : t5.a.d) {
                arrayList.add(new ViewType(formFieldData.w, formFieldData.t, formFieldData.u, formFieldData.v));
            }
            if (e5.c == null) {
                e5.c = arrayList;
                C1251iv c1251iv = e5.b;
                if (c1251iv != null) {
                    try {
                        c1251iv.n(arrayList);
                    } catch (Exception e) {
                        Log.e("cr_AutofillHintsService", "onViewTypeAvailable ", e);
                    }
                }
            }
        }
        this.a.getClass();
        if (I5.i) {
            I5.b("Server predictions available");
        }
        this.f.a(this.d.a, true);
    }

    public final void onTextFieldDidScroll(int i, float f, float f2, float f3, float f4) {
        T5 t5 = this.d;
        if (t5 != null) {
            FormFieldData formFieldData = (FormFieldData) t5.a.d.get((short) i);
            if (formFieldData != null) {
                formFieldData.m = new RectF(f, f2, f3 + f, f4 + f2);
            }
        }
    }

    public final void reset() {
        hideDatalistPopup();
        this.m = null;
        this.d = null;
    }

    public final void sendPrefillRequest(FormData formData) {
        SparseArray sparseArray;
        String str;
        VirtualViewFillInfo.Builder autofillHints;
        VirtualViewFillInfo build;
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            T5 t5 = this.d;
            if (t5 == null || t5.b == null) {
                g(formData);
                LI li = new LI(formData);
                this.m = li;
                short s = 0;
                this.n = false;
                ViewGroup viewGroup = this.b;
                if (i == 34 && N.ZJ(2, N.JI(0, 0))) {
                    sparseArray = new SparseArray();
                } else {
                    sparseArray = new SparseArray();
                }
                while (true) {
                    FormData formData2 = li.a;
                    List list = formData2.d;
                    if (s >= list.size()) {
                        break;
                    }
                    int i2 = (formData2.a << 16) | s;
                    String[] strArr = ((FormFieldData) list.get(s)).v;
                    if (strArr != null && strArr.length > 0) {
                        str = String.join(",", strArr);
                    } else {
                        str = "NO_SERVER_DATA";
                    }
                    autofillHints = KI.a().setAutofillHints(str.toLowerCase(Locale.getDefault()));
                    build = autofillHints.build();
                    sparseArray.append(i2, build);
                    s = (short) (s + 1);
                }
                int i3 = Build.VERSION.SDK_INT;
                I5 i5 = this.a;
                if (i3 < 34) {
                    i5.getClass();
                } else if (!i5.f && !i5.a()) {
                    if (I5.i) {
                        I5.b("notifyVirtualViewsReady");
                    }
                    i5.b.notifyVirtualViewsReady(viewGroup, sparseArray);
                }
            }
        }
    }

    public final void setNativeAutofillProvider(long j) {
        long j2 = this.e;
        if (j == j2) {
            return;
        }
        if (j2 != 0) {
            this.d = null;
        }
        this.e = j;
    }

    public final void showDatalistPopup(String[] strArr, String[] strArr2, boolean z) {
        S5 s5;
        T5 t5 = this.d;
        if (t5 != null && (s5 = t5.b) != null) {
            RectF rectF = ((FormFieldData) t5.a.d.get(s5.a)).m;
            this.j = new X5[strArr.length];
            int i = 0;
            while (true) {
                X5[] x5Arr = this.j;
                if (i >= x5Arr.length) {
                    break;
                }
                x5Arr[i] = new X5(strArr[i], strArr2[i]);
                i++;
            }
            if (this.k == null) {
                this.k = InterfaceC0842cZ.b(this.c);
            }
            if (this.i == null) {
                C1299je c1299je = this.h;
                if (AbstractC0721ah.a(c1299je) != null) {
                    ViewAndroidDelegate H = this.c.H();
                    if (this.l == null) {
                        this.l = H.acquireView();
                    }
                    long j = this.e;
                    if (j != 0) {
                        N.VFFFFJO(0, rectF.left, rectF.top, rectF.width(), rectF.height(), j, this.l);
                    }
                    try {
                        C1670pR c = C1670pR.c();
                        try {
                            this.i = new L5(c1299je, this.l, new O5(this));
                            c.close();
                        } finally {
                        }
                    } catch (RuntimeException unused) {
                        ViewAndroidDelegate H2 = this.c.H();
                        if (H2 != null) {
                            H2.removeView(this.l);
                        }
                        this.l = null;
                        return;
                    }
                } else {
                    return;
                }
            }
            L5 l5 = this.i;
            X5[] x5Arr2 = this.j;
            l5.getClass();
            l5.d = new ArrayList(Arrays.asList(x5Arr2));
            ArrayList arrayList = new ArrayList();
            HashSet hashSet = new HashSet();
            for (X5 x5 : x5Arr2) {
                x5.getClass();
                arrayList.add(x5);
            }
            C5 c5 = new C5(l5.b, arrayList, hashSet);
            C0192Hk c0192Hk = l5.a;
            c0192Hk.h = c5;
            c0192Hk.i.setAdapter((ListAdapter) c5);
            c0192Hk.g.e();
            C0192Hk c0192Hk2 = l5.a;
            c0192Hk2.c = z;
            c0192Hk2.a();
            l5.a.i.setOnItemLongClickListener(l5);
            l5.a.i.setAccessibilityDelegate(new K5(l5));
            WebContentsAccessibilityImpl webContentsAccessibilityImpl = this.k;
            if (webContentsAccessibilityImpl != null) {
                ListView listView = this.i.a.i;
                if (webContentsAccessibilityImpl.m()) {
                    webContentsAccessibilityImpl.r = listView;
                    N.VJ(52, webContentsAccessibilityImpl.f);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ca  */
    /* JADX WARN: Type inference failed for: r10v13, types: [WV.P5, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v5, types: [WV.Q5, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v7, types: [WV.T5, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, WV.E5] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void startAutofillSession(org.chromium.components.autofill.FormData r5, int r6, float r7, float r8, float r9, float r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.chromium.components.autofill.AutofillProvider.startAutofillSession(org.chromium.components.autofill.FormData, int, float, float, float, float, boolean):void");
    }
}

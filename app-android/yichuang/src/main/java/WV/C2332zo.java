package WV;

import android.widget.AdapterView;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.zo, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2332zo implements AdapterView.OnItemSelectedListener {
    public final C1693po a;
    public final /* synthetic */ C0092Do b;

    public C2332zo(C0092Do c0092Do, C1693po c1693po) {
        this.b = c0092Do;
        this.a = c1693po;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004e, code lost:
    
        if (r2.equals("Disabled") == false) goto L15;
     */
    @Override // android.widget.AdapterView.OnItemSelectedListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onItemSelected(android.widget.AdapterView r8, android.view.View r9, int r10, long r11) {
        /*
            r7 = this;
            java.lang.String r9 = "Enabled"
            java.lang.String r11 = "Default"
            r12 = 2
            r0 = 0
            r1 = 1
            WV.po r2 = r7.a
            java.lang.String r3 = r2.a
            boolean r2 = r2.d
            WV.Do r7 = r7.b
            if (r2 == 0) goto L27
            java.util.HashMap r4 = r7.a0
            java.lang.Object r4 = r4.get(r3)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            if (r4 != 0) goto L1d
            r4 = r0
            goto L35
        L1d:
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L25
            r4 = r1
            goto L35
        L25:
            r4 = r12
            goto L35
        L27:
            java.util.HashMap r4 = r7.a0
            java.lang.Object r4 = r4.get(r3)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            boolean r4 = r5.equals(r4)
        L35:
            if (r2 == 0) goto L7c
            java.lang.String[] r2 = WV.C0092Do.e0
            r2 = r2[r10]
            r2.getClass()
            r5 = -1
            int r6 = r2.hashCode()
            switch(r6) {
                case -1085510111: goto L5a;
                case 55059233: goto L51;
                case 335584924: goto L48;
                default: goto L46;
            }
        L46:
            r12 = r5
            goto L62
        L48:
            java.lang.String r9 = "Disabled"
            boolean r9 = r2.equals(r9)
            if (r9 != 0) goto L62
            goto L46
        L51:
            boolean r9 = r2.equals(r9)
            if (r9 != 0) goto L58
            goto L46
        L58:
            r12 = r1
            goto L62
        L5a:
            boolean r9 = r2.equals(r11)
            if (r9 != 0) goto L61
            goto L46
        L61:
            r12 = r0
        L62:
            switch(r12) {
                case 0: goto L76;
                case 1: goto L6e;
                case 2: goto L66;
                default: goto L65;
            }
        L65:
            goto L9d
        L66:
            java.util.HashMap r9 = r7.a0
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
            r9.put(r3, r11)
            goto L9d
        L6e:
            java.util.HashMap r9 = r7.a0
            java.lang.Boolean r11 = java.lang.Boolean.TRUE
            r9.put(r3, r11)
            goto L9d
        L76:
            java.util.HashMap r9 = r7.a0
            r9.remove(r3)
            goto L9d
        L7c:
            java.lang.String[] r12 = WV.C0092Do.f0
            r12 = r12[r10]
            r12.getClass()
            boolean r11 = r12.equals(r11)
            if (r11 != 0) goto L98
            boolean r9 = r12.equals(r9)
            if (r9 != 0) goto L90
            goto L9d
        L90:
            java.util.HashMap r9 = r7.a0
            java.lang.Boolean r11 = java.lang.Boolean.TRUE
            r9.put(r3, r11)
            goto L9d
        L98:
            java.util.HashMap r9 = r7.a0
            r9.remove(r3)
        L9d:
            if (r4 == r10) goto Ld3
            r7.N()
            android.view.ViewParent r8 = r8.getParent()
            boolean r9 = r8 instanceof android.view.View
            if (r9 == 0) goto Lbf
            android.view.View r8 = (android.view.View) r8
            int r9 = WV.WJ.b0
            android.view.View r8 = r8.findViewById(r9)
            android.widget.TextView r8 = (android.widget.TextView) r8
            if (r10 != 0) goto Lba
            r8.setCompoundDrawablesRelativeWithIntrinsicBounds(r0, r0, r0, r0)
            goto Lbf
        Lba:
            int r9 = WV.VJ.T
            r8.setCompoundDrawablesRelativeWithIntrinsicBounds(r9, r0, r0, r0)
        Lbf:
            android.widget.EditText r7 = r7.d0
            android.text.Editable r7 = r7.getText()
            java.lang.String r7 = r7.toString()
            boolean r7 = r7.isEmpty()
            r7 = r7 ^ r1
            java.lang.String r8 = "Android.WebView.DevUi.FlagsUi.ToggledFromSearch"
            WV.AbstractC1663pK.c(r8, r7)
        Ld3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.C2332zo.onItemSelected(android.widget.AdapterView, android.view.View, int, long):void");
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
    }
}

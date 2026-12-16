package org.chromium.ui;

import WV.C0826cJ;
import WV.C1406lJ;
import WV.OD;
import org.chromium.ui.base.WindowAndroid;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ModalDialogWrapper {
    public final C0826cJ a;

    public ModalDialogWrapper(WindowAndroid windowAndroid) {
        windowAndroid.getClass();
        C0826cJ c0826cJ = new C0826cJ(OD.g);
        c0826cJ.a(OD.a, this);
        this.a = c0826cJ;
    }

    public static ModalDialogWrapper create(long j, WindowAndroid windowAndroid) {
        return new ModalDialogWrapper(windowAndroid);
    }

    public final void withParagraph1(String str) {
        this.a.a(OD.c, str);
    }

    public final void withTitleAndButtons(String str, String str2, String str3, int i) {
        C1406lJ c1406lJ = OD.b;
        C0826cJ c0826cJ = this.a;
        c0826cJ.a(c1406lJ, str);
        c0826cJ.a(OD.d, str2);
        c0826cJ.a(OD.e, str3);
        c0826cJ.b(OD.f, i);
    }
}

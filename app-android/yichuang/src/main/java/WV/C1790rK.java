package WV;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.rK, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1790rK implements WM {
    public final LinkedHashSet a = new LinkedHashSet();

    public C1790rK(XM xm) {
        xm.c("androidx.savedstate.Restarter", this);
    }

    @Override // WV.WM
    public final Bundle a() {
        ArrayList<String> arrayList;
        Bundle a = AbstractC0572Wb.a((C1532nH[]) Arrays.copyOf(new C1532nH[0], 0));
        List b = AbstractC0784bf.b(this.a);
        if (b instanceof ArrayList) {
            arrayList = (ArrayList) b;
        } else {
            arrayList = new ArrayList<>(b);
        }
        a.putStringArrayList("classes_to_restore", arrayList);
        return a;
    }
}

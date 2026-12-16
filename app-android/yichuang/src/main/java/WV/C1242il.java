package WV;

import android.text.Editable;
import androidx.appcompat.widget.SearchView$SearchAutoComplete;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.il, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1242il {
    public final SearchView$SearchAutoComplete a;
    public final C2073vl b;

    /* JADX WARN: Type inference failed for: r0v2, types: [WV.jl, android.text.Editable$Factory] */
    public C1242il(SearchView$SearchAutoComplete searchView$SearchAutoComplete) {
        this.a = searchView$SearchAutoComplete;
        C2073vl c2073vl = new C2073vl(searchView$SearchAutoComplete);
        this.b = c2073vl;
        searchView$SearchAutoComplete.addTextChangedListener(c2073vl);
        if (C1306jl.b == null) {
            synchronized (C1306jl.a) {
                try {
                    if (C1306jl.b == null) {
                        ?? factory = new Editable.Factory();
                        try {
                            C1306jl.c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, C1306jl.class.getClassLoader());
                        } catch (Throwable unused) {
                        }
                        C1306jl.b = factory;
                    }
                } finally {
                }
            }
        }
        searchView$SearchAutoComplete.setEditableFactory(C1306jl.b);
    }
}

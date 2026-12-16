package WV;

import android.webkit.WebBackForwardList;
import android.webkit.WebHistoryItem;
import java.util.ArrayList;
import org.chromium.content_public.browser.NavigationEntry;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.bZ, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0778bZ extends WebBackForwardList {
    public final ArrayList a;
    public final int b;

    public C0778bZ(C1529nE c1529nE) {
        ArrayList arrayList = c1529nE.a;
        if (arrayList.size() == 1 && ((NavigationEntry) arrayList.get(0)).e) {
            this.b = -1;
            this.a = new ArrayList(0);
            return;
        }
        this.b = c1529nE.b;
        this.a = new ArrayList(arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            this.a.add(new C1805rZ((NavigationEntry) arrayList.get(i)));
        }
    }

    @Override // android.webkit.WebBackForwardList
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final synchronized C0778bZ clone() {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList(getSize());
            for (int i = 0; i < getSize(); i++) {
                arrayList.add(((C1805rZ) this.a.get(i)).clone());
            }
        } catch (Throwable th) {
            throw th;
        }
        return new C0778bZ(arrayList, this.b);
    }

    @Override // android.webkit.WebBackForwardList
    public final synchronized int getCurrentIndex() {
        return this.b;
    }

    @Override // android.webkit.WebBackForwardList
    public final synchronized WebHistoryItem getCurrentItem() {
        if (getSize() == 0) {
            return null;
        }
        return getItemAtIndex(getCurrentIndex());
    }

    @Override // android.webkit.WebBackForwardList
    public final synchronized WebHistoryItem getItemAtIndex(int i) {
        if (i >= 0) {
            if (i < getSize()) {
                return (WebHistoryItem) this.a.get(i);
            }
        }
        return null;
    }

    @Override // android.webkit.WebBackForwardList
    public final synchronized int getSize() {
        return this.a.size();
    }

    public C0778bZ(ArrayList arrayList, int i) {
        this.a = arrayList;
        this.b = i;
    }
}

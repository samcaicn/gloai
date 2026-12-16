package com.bytedance.e.c.a.a;

import android.webkit.WebBackForwardList;
import android.webkit.WebHistoryItem;
import android.webkit.WebView;
import com.bytedance.e.c.a.c;
import com.bytedance.e.c.e.d;
import com.bytedance.e.c.e.e;

/* compiled from: AbsSecStrategy.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class a implements c {
    public boolean c(String str) {
        com.bytedance.e.c.e.b.a("AbsSecStrategy", "needBuildSecLink : " + str);
        if (!com.bytedance.e.c.a.b()) {
            com.bytedance.e.c.e.b.a("AbsSecStrategy", "needBuildSecLink : seclink switch is off.");
            return false;
        }
        if (!e.b(str)) {
            com.bytedance.e.c.e.b.a("AbsSecStrategy", "needBuildSecLink : url is invalid.");
            return false;
        }
        if (com.bytedance.e.c.a.a(str)) {
            com.bytedance.e.c.e.b.a("AbsSecStrategy", "needBuildSecLink : url is in allowList.");
            return false;
        }
        com.bytedance.e.c.d.b c = com.bytedance.e.c.b.a.a().c(str);
        if (c != null && !c.c()) {
            d.a(str);
            com.bytedance.e.c.e.b.a("AbsSecStrategy", "needBuildSecLink : has cache and show safely");
            return false;
        }
        if (!com.bytedance.e.c.d.c.a().b()) {
            return true;
        }
        com.bytedance.e.c.e.b.a("AbsSecStrategy", "needBuildSecLink : seclink is shielding");
        return false;
    }

    public boolean a(WebView webView, boolean z) {
        WebBackForwardList copyBackForwardList;
        WebHistoryItem currentItem;
        if (com.bytedance.e.c.a.b() && (copyBackForwardList = webView.copyBackForwardList()) != null && (currentItem = copyBackForwardList.getCurrentItem()) != null && com.bytedance.e.c.a.c() != null) {
            if (currentItem.getUrl().startsWith(com.bytedance.e.c.a.c().c())) {
                return webView.canGoBackOrForward(-2);
            }
            if (copyBackForwardList.getSize() == 2 && e.a(copyBackForwardList.getItemAtIndex(copyBackForwardList.getCurrentIndex() - 1).getUrl())) {
                return webView.canGoBackOrForward(-2);
            }
        }
        return z;
    }
}

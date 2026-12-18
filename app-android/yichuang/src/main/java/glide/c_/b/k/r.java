package glide.c_.b.k;

import com.alipay.sdk.widget.WebViewWindow;
import java.util.Iterator;
import java.util.Stack;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class r {
    public Stack<WebViewWindow> a = new Stack<>();

    public WebViewWindow a() {
        return this.a.pop();
    }

    public void b(WebViewWindow webViewWindow) {
        this.a.push(webViewWindow);
    }

    public boolean c() {
        return this.a.isEmpty();
    }

    public void d() {
        if (c()) {
            return;
        }
        Iterator<WebViewWindow> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().c();
        }
        this.a.clear();
    }
}

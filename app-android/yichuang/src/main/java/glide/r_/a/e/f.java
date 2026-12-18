package glide.r_.a.e;

import android.app.Activity;
import android.webkit.JavascriptInterface;

/* compiled from: JSAndroid.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class f {
    public Activity a;
    public a b;

    public f(Activity activity) {
        this.a = activity;
    }

    @JavascriptInterface
    public String giveInformation(String str) {
        a a = a.a(this.a);
        this.b = a;
        return a.c("js");
    }

    @JavascriptInterface
    public void openAndroid(String str) {
        this.a.finish();
    }

    @JavascriptInterface
    public void writeData(String str) {
        a a = a.a(this.a);
        this.b = a;
        a.d("js", str);
    }
}

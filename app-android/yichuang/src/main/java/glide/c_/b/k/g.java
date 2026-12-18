package glide.c_.b.k;

import android.content.Intent;
import android.net.Uri;
import android.webkit.DownloadListener;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class g implements DownloadListener {
    public final /* synthetic */ com.alipay.sdk.widget.h a;

    public g(com.alipay.sdk.widget.h hVar) {
        this.a = hVar;
    }

    @Override // android.webkit.DownloadListener
    public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.setFlags(268435456);
            ((com.alipay.sdk.widget.g) this.a).a.startActivity(intent);
        } catch (Throwable unused) {
        }
    }
}

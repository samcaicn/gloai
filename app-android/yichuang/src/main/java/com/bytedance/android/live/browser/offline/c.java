package com.bytedance.android.live.browser.offline;

import android.net.Uri;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.android.live.browser.LiveExternalService;
import com.bytedance.android.livesdk.i.b.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* compiled from: LiveOfflineResourceInterceptor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f2473a = new c();

    /* renamed from: b, reason: collision with root package name */
    private List<a> f2474b;

    public c() {
        LinkedList linkedList = new LinkedList();
        this.f2474b = linkedList;
        linkedList.add(new OfflineResourceInterceptor());
        this.f2474b.add(new ImageResourceInterceptor());
        this.f2474b.add(new a());
    }

    public void a(String str) {
        Iterator<a> it = this.f2474b.iterator();
        while (it.hasNext()) {
            a aVar = (a) ZeusTransformUtils.preCheckCast(it.next(), a.class, "com.byted.broadcast.lite");
            if (ZeusTransformUtils.instanceOf(aVar, a.class)) {
                ((a) ZeusTransformUtils.preCheckCast(aVar, a.class, "com.byted.broadcast.lite")).a(str);
            }
        }
        LiveExternalService.f3145a.a(str);
    }

    public WebResourceResponse a(String str, WebView webView) {
        Uri parse = Uri.parse(str);
        Iterator<a> it = this.f2474b.iterator();
        while (it.hasNext()) {
            WebResourceResponse a2 = ((a) ZeusTransformUtils.preCheckCast(it.next(), a.class, "com.byted.broadcast.lite")).a(parse, webView);
            if (a2 != null) {
                return a2;
            }
        }
        return null;
    }

    public String b(String str) {
        Uri.Builder buildUpon = Uri.parse("liveresource://file").buildUpon();
        buildUpon.scheme("liveresource").appendQueryParameter("path", str);
        return buildUpon.build().toString();
    }
}

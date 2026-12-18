package com.bytedance.e.c.a_.a_;

import android.os.Handler;
import android.os.Looper;
import android.webkit.WebView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.e.c.a_.d;
import com.bytedance.e.c.e.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.TimeUnit;

/* compiled from: AsyncSecStrategy.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b extends a {
    private WebView a;
    private String b;
    private String d;
    private String e;
    private String f;
    private d g;
    private boolean c = true;
    private Handler h = new Handler(Looper.getMainLooper());
    private com.bytedance.e.c.d.a i = new com.bytedance.e.c.d.a() { // from class: com.bytedance.e.c.a_.a_.b.2
        @Override // com.bytedance.e.c.d.a
        public void a(final String str, com.bytedance.e.c.d.b bVar) {
            if (bVar != null && b.this.g != null) {
                b.this.g.a(b.this.a, bVar);
            }
            if (bVar != null && bVar.c()) {
                b.this.h.post(new Runnable() { // from class: com.bytedance.e.c.a_.a_.b.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            if (b.this.a != null && b.this.a != null && str.equals(b.this.e)) {
                                b.this.a.loadUrl(e.a(str, b.this.b));
                            } else {
                                com.bytedance.e.c.e.b.b("AsyncSecStrategy", "onSuccess url is not same with current，task url: " + str + " urlFromOverride : " + b.this.e);
                            }
                        } catch (Exception e) {
                            com.bytedance.e.c.e.b.a("AsyncSecStrategy", "onSuccess Runnable ", e);
                            com.bytedance.e.c.e.a.a(e);
                        }
                    }
                });
            }
            b.this.f = str;
            com.bytedance.e.c.e.b.b("AsyncSecStrategy", "onSuccess url : " + str + ", response : " + bVar);
        }
    };

    public b(WebView webView, String str) {
        this.a = webView;
        this.b = str;
    }

    @Override // com.bytedance.e.c.a_.c
    public void a(d dVar) {
        this.g = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.e.c.a_.c
    public String a(String str) {
        this.d = str;
        this.f = str;
        if (c(str)) {
            str = e.a(str, this.b);
            com.bytedance.e.c.e.b.a("AsyncSecStrategy", "handleLoadUrl : first force check :" + str);
        }
        this.c = true;
        return str;
    }

    @Override // com.bytedance.e.c.a_.c
    public void b(String str) {
        com.bytedance.e.c.e.b.a("AsyncSecStrategy", "handleOverrideUrlLoading :" + str);
        try {
            d(str);
            if (e.b(this.f, str)) {
                return;
            }
            b(str, e(str));
        } catch (Exception e) {
            com.bytedance.e.c.e.a.a(e);
        }
    }

    private void d(String str) {
        if (e.b(this.f, str) && e.b(this.d, str)) {
            com.bytedance.e.c.d.b bVar = new com.bytedance.e.c.d.b();
            bVar.b(false);
            bVar.a(0);
            com.bytedance.e.c.b.a.a().a(str, bVar);
            com.bytedance.e.c.e.b.a("AsyncSecStrategy", "handleLoadUrl save first check in cache :" + str);
        }
        if (e.b(str)) {
            this.e = str;
        }
    }

    @Override // com.bytedance.e.c.a_.c
    public boolean a() {
        return a(this.a, true);
    }

    @Override // com.bytedance.e.c.a_.c
    public boolean b() {
        if (!a(this.a, false)) {
            return false;
        }
        this.a.goBackOrForward(-2);
        com.bytedance.e.c.e.b.a("AsyncSecStrategy", "goBack skip two step");
        this.f = null;
        return true;
    }

    private boolean a(String str, int i) {
        try {
            com.bytedance.e.c.d.b bVar = (com.bytedance.e.c.d.b) ZeusTransformUtils.preCheckCast(e.a(str, this.b, i, true).get(com.bytedance.e.c.a_.c().d(), TimeUnit.MILLISECONDS), com.bytedance.e.c.d.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            d dVar = this.g;
            if (dVar != null && bVar != null) {
                dVar.a(this.a, bVar);
            }
            if (bVar.a() && bVar.c()) {
                this.a.loadUrl(e.a(str, this.b, bVar.b()));
                this.f = str;
                com.bytedance.e.c.e.b.b("AsyncSecStrategy", "onSuccess url : " + str + ", response : " + bVar);
                return true;
            }
            com.bytedance.e.c.e.b.c("AsyncSecStrategy", "onFail url : " + str);
            return false;
        } catch (Exception e) {
            com.bytedance.e.c.e.a.a(e);
            return false;
        }
    }

    private boolean b(String str, int i) {
        return a(str, i, false);
    }

    private boolean a(String str, int i, boolean z) {
        com.bytedance.e.c.d.b c = com.bytedance.e.c.b.a.a().c(str);
        if (c == null && c(str)) {
            if (z) {
                return a(str, i);
            }
            c(str, i);
            return false;
        }
        if (c != null) {
            d dVar = this.g;
            if (dVar != null) {
                dVar.a(this.a, c);
            }
            if (c.c()) {
                com.bytedance.e.c.e.b.a("AsyncSecStrategy", "checkUrlSafely : jump seclink page directly : " + str);
                this.a.loadUrl(e.a(str, this.b));
                return true;
            }
            com.bytedance.e.c.e.b.a("AsyncSecStrategy", "checkUrlSafely : safe url : " + str);
        }
        return false;
    }

    private void c(final String str, final int i) {
        this.h.postDelayed(new Runnable() { // from class: com.bytedance.e.c.a_.a_.b.1
            @Override // java.lang.Runnable
            public void run() {
                if (str != null && b.this.a != null && str.equals(b.this.e)) {
                    com.bytedance.e.c.e.b.a("AsyncSecStrategy", "checkUrlSafely : send seclink request :" + str);
                    e.a(str, b.this.b, i, b.this.i);
                    return;
                }
                com.bytedance.e.c.e.b.b("AsyncSecStrategy", "checkUrlSafely url is not same with current task: " + str + "  urlFromOverride : " + b.this.e);
            }
        }, 100L);
    }

    private int e(String str) {
        if (e.b(this.d, str)) {
            return 1;
        }
        if (!this.c) {
            return 3;
        }
        this.c = false;
        return 2;
    }
}

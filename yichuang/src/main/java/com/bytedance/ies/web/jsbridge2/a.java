package com.bytedance.ies.web.jsbridge2;

import android.view.View;
import android.webkit.WebView;

/* compiled from: AbsHybridViewLazy.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class a {
    private volatile boolean a = false;
    private volatile View b = null;

    public abstract View a();

    public final View b() {
        if (!this.a) {
            synchronized (this) {
                if (!this.a) {
                    this.a = true;
                    this.b = a();
                }
            }
        }
        return this.b;
    }

    /* compiled from: AbsHybridViewLazy.java */
    /* renamed from: com.bytedance.ies.web.jsbridge2.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class C0069a extends a {
        private final WebView a;

        public C0069a(WebView webView) {
            this.a = webView;
        }

        @Override // com.bytedance.ies.web.jsbridge2.a
        public View a() {
            return this.a;
        }
    }
}

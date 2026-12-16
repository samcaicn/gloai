package com.bytedance.android.annie.service.pia;

import android.webkit.WebView;
import com.bytedance.ies.web.jsbridge2.y;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: DefaultPiaService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"Lcom/bytedance/android/annie/service/pia/DefaultPiaService;", "Lcom/bytedance/android/annie/service/pia/IPiaService;", "()V", "bindJSB", "", "webview", "Landroid/webkit/WebView;", "jsbridge", "Lcom/bytedance/ies/web/jsbridge2/JsBridge2;", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.k.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class DefaultPiaService implements IPiaService {
    @Override // com.bytedance.android.annie.service.pia.IPiaService
    public void a(WebView webView, y yVar) {
        l.d(webView, "webview");
        l.d(yVar, "jsbridge");
    }
}

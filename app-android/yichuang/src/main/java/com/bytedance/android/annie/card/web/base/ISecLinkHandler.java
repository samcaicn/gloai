package com.bytedance.android.annie.card.web.base;

import android.webkit.WebView;
import com.bytedance.e.c.a_.d;
import kotlin.Metadata;

/* compiled from: ISecLinkHandler.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001c\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH&¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/annie/card/web/base/ISecLinkHandler;", "", "setCallback", "", "callback", "Lcom/bytedance/webx/seclink/base/SecLinkCheckCallback;", "shouldOverrideUrlLoadingSecProcess", "view", "Landroid/webkit/WebView;", "url", "", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.card.web.a.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface ISecLinkHandler {
    void a(WebView webView, String str);

    void setCallback(d dVar);
}

package com.bytedance.android.annie.card.web.security;

import android.webkit.WebView;
import com.bytedance.android.annie.card.web.base.ISafeUrlHandler;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* compiled from: SecurityHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0007¨\u0006\t"}, d2 = {"Lcom/bytedance/android/annie/card/web/security/SecurityHelper;", "", "()V", "fixJsbPassWhiteList", "", "view", "Landroid/webkit/WebView;", "safeUrl", "", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.card.web.d.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class SecurityHelper {

    /* renamed from: a, reason: collision with root package name */
    public static final SecurityHelper f1416a = new SecurityHelper();

    private SecurityHelper() {
    }

    @JvmStatic
    public static final void a(WebView webView, String str) {
        if (!ZeusTransformUtils.instanceOf(webView, ISafeUrlHandler.class) || str == null) {
            return;
        }
        ((ISafeUrlHandler) ZeusTransformUtils.preCheckCast(webView, ISafeUrlHandler.class, "com.byted.broadcast.lite")).setSafeUrl(str);
    }
}

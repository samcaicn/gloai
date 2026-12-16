package com.bytedance.android.live.browser.offline;

import android.net.Uri;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.x;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.i.b.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.internal.l;

/* compiled from: ImageResourceInterceptor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/browser/offline/ImageResourceInterceptor;", "Lcom/bytedance/android/livesdk/browser/offline/IResourceInterceptor;", "()V", "intercept", "Landroid/webkit/WebResourceResponse;", "uri", "Landroid/net/Uri;", "webView", "Landroid/webkit/WebView;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.e.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class ImageResourceInterceptor implements a {
    public WebResourceResponse a(Uri uri, WebView webView) {
        String path;
        String str;
        l.d(uri, "uri");
        l.d(webView, "webView");
        SettingKey settingKey = LiveConfigSettingKeys.WEBVIEW_NATIVE_IMAGE_LOADING;
        l.b(settingKey, "LiveConfigSettingKeys.WEBVIEW_NATIVE_IMAGE_LOADING");
        if (!((Boolean) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() || (path = uri.getPath()) == null) {
            return null;
        }
        l.b(path, "uri.path ?: return null");
        if (n.c(path, "jpg", false, 2, (Object) null) || n.c(path, "jpeg", false, 2, (Object) null)) {
            str = "image/jpeg";
        } else if (n.c(path, "png", false, 2, (Object) null)) {
            str = "image/png";
        } else if (n.c(path, "gif", false, 2, (Object) null)) {
            str = "image/gif";
        } else {
            if (!n.c(path, "ico", false, 2, (Object) null)) {
                return null;
            }
            str = "image/x-icon";
        }
        InputStream a2 = x.a(uri);
        if (a2 != null) {
            return new WebResourceResponse(str, "", a2);
        }
        return null;
    }
}

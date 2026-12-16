package com.bytedance.android.live.browser.di;

import androidx.core.app.NotificationCompat;
import com.bytedance.android.live.browser.H5Service;
import com.bytedance.android.live.browser.webview.FullScreenWebPageBuilder;
import com.bytedance.android.live.browser.webview.SSWebView;
import com.bytedance.android.live.browser.webview.WebViewRecord;
import com.bytedance.android.live.browser.webview.fragment.l;
import com.bytedance.android.live.browser.webview.fragment.n;
import com.bytedance.android.live.browser.webview.fragment.r;
import dagger.Subcomponent;
import kotlin.Metadata;

/* compiled from: H5SubComponent.kt */
@Subcomponent
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0013H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0015H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0017H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0018H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u001aH&¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/live/browser/di/H5SubComponent;", "", "inject", "", NotificationCompat.CATEGORY_SERVICE, "Lcom/bytedance/android/live/browser/H5Service;", "encryptedUploadMethod", "Lcom/bytedance/android/live/browser/jsbridge/upload/EncryptedUploadMethod;", "uploadPhotoMethod", "Lcom/bytedance/android/live/browser/jsbridge/upload/UploadPhotoMethod;", "uploadPhotoV2Method", "Lcom/bytedance/android/live/browser/jsbridge/upload/UploadPhotoV2Method;", "uploadVideoMethod", "Lcom/bytedance/android/live/browser/jsbridge/upload/UploadVideoMethod;", "builder", "Lcom/bytedance/android/live/browser/webview/FullScreenWebPageBuilder;", "webView", "Lcom/bytedance/android/live/browser/webview/SSWebView;", "record", "Lcom/bytedance/android/live/browser/webview/WebViewRecord;", "fullWebDialogFragment", "Lcom/bytedance/android/live/browser/webview/fragment/FullWebDialogFragment;", "browserFragment", "Lcom/bytedance/android/live/browser/webview/fragment/SimpleBrowserFragment;", "Lcom/bytedance/android/live/browser/webview/fragment/TTLiveBrowserFragment;", "webDialogFragment", "Lcom/bytedance/android/live/browser/webview/fragment/WebDialogFragment;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.di.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface H5SubComponent {
    void a(H5Service h5Service);

    void a(SSWebView sSWebView);

    void a(FullScreenWebPageBuilder fullScreenWebPageBuilder);

    void a(com.bytedance.android.live.browser.webview.fragment.f fVar);

    void a(l lVar);

    void a(n nVar);

    void a(r rVar);

    void a(WebViewRecord webViewRecord);
}

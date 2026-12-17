package com.bytedance.android.livesdk.schema.interfaces;

import android.net.Uri;
import com.bytedance.android.livesdkapi.app.AppConstants;
import kotlin.Metadata;

/* compiled from: IWebViewActionHandler.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/livesdk/schema/interfaces/IWebViewActionHandler;", "", "createPopupFragment", "Lcom/bytedance/android/live/browser/webview/fragment/BaseWebDialogFragment;", AppConstants.BUNDLE_URI, "Landroid/net/Uri;", "liveroom-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.schema.interfaces.IWebViewActionHandler, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IWebViewActionHandler {
    com.bytedance.android.live.browser.webview.fragment.BaseWebDialogFragment a(Uri uri);
}

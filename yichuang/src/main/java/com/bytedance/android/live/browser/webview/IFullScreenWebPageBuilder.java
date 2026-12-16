package com.bytedance.android.live.browser.webview;

import com.bytedance.android.live.schema.vo.WebHybridParamVo;
import kotlin.Metadata;

/* compiled from: IFullScreenWebPageBuilder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0013\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bH'J\u0010\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\bH'J\u0010\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\bH'J\u0010\u0010\r\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\bH'J\u001a\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H'J\u0010\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0012H'J\u0010\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0017H'J\u0010\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\bH'J\u0010\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\bH'J\u0010\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\bH'J\u0012\u0010\u001e\u001a\u00020\u00002\b\u0010\u001f\u001a\u0004\u0018\u00010\u0012H'J\u0012\u0010 \u001a\u00020\u00002\b\u0010!\u001a\u0004\u0018\u00010\u0012H'J\u0010\u0010\"\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\bH'J\u0012\u0010$\u001a\u00020\u00002\b\u0010%\u001a\u0004\u0018\u00010\u0012H'J\u0010\u0010&\u001a\u00020\u00002\u0006\u0010'\u001a\u00020\bH'J\u0010\u0010(\u001a\u00020\u00002\u0006\u0010)\u001a\u00020\bH'¨\u0006*"}, d2 = {"Lcom/bytedance/android/live/browser/webview/IFullScreenWebPageBuilder;", "", "jump", "", "params", "Lcom/bytedance/android/live/schema/vo/WebHybridParamVo;", "setEnableShare", "enableShare", "", "setHideNavBar", "hideNavBar", "setHidePoster", "hidePoster", "setHideStatusBar", "hideStatusBar", "setIsOutUrlAndScene", "isOutUrl", "scene", "", "setOriginalScheme", "oriScheme", "setRequestCode", "code", "", "setRotate", "rotate", "setShowBack", "showBack", "setShowProgress", "showProgress", "setStatusBarBgColor", "statusBarBgColor", "setStatusBarTextColor", "statusBarTextColor", "setSupportExchangeTheme", "autoTheme", "setTitle", "title", "setTransparentStatusBar", "isTransparent", "setUseAnnie", "useAnnie", "livehybrid-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.webview.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface IFullScreenWebPageBuilder {
    IFullScreenWebPageBuilder a(int i);

    void a();

    void a(WebHybridParamVo webHybridParamVo);

    IFullScreenWebPageBuilder b(String str);

    IFullScreenWebPageBuilder b(boolean z);

    IFullScreenWebPageBuilder d(String str);

    IFullScreenWebPageBuilder d(boolean z);

    IFullScreenWebPageBuilder e(boolean z);

    IFullScreenWebPageBuilder f(String str);

    IFullScreenWebPageBuilder f(boolean z);

    IFullScreenWebPageBuilder g(boolean z);

    IFullScreenWebPageBuilder h(boolean z);
}

package com.bytedance.android.live.browser.webview.fragment;

import android.os.Parcelable;
import com.bytedance.android.live.browser.LynxCallback;
import com.bytedance.android.live.browser.n;
import kotlin.Metadata;

/* compiled from: IWebDialogBuilder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b.\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H'J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H'J\u0010\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bH'J\u0010\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\bH'J\u0010\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\rH'J\u0010\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\bH'J\u0010\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\bH'J\u0010\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\rH'J\u0012\u0010\u0014\u001a\u00020\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H'J\u0010\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\bH'J\u0010\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\bH'J\u0010\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\bH'J\u0010\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001fH'J\u0010\u0010 \u001a\u00020\u00002\u0006\u0010!\u001a\u00020\u001fH'J\u0010\u0010\"\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\rH'J\u0010\u0010$\u001a\u00020\u00002\u0006\u0010%\u001a\u00020\rH'J\u0010\u0010&\u001a\u00020\u00002\u0006\u0010'\u001a\u00020\rH'J\u0010\u0010(\u001a\u00020\u00002\u0006\u0010)\u001a\u00020\bH'J\u0010\u0010*\u001a\u00020\u00002\u0006\u0010%\u001a\u00020\rH'J\u0010\u0010+\u001a\u00020\u00002\u0006\u0010,\u001a\u00020\rH'J\u0012\u0010-\u001a\u00020\u00002\b\u0010.\u001a\u0004\u0018\u00010\u001fH'J\u0010\u0010/\u001a\u00020\u00002\u0006\u00100\u001a\u00020\bH'J\u0010\u00101\u001a\u00020\u00002\u0006\u00102\u001a\u00020\bH'J\u0010\u00103\u001a\u00020\u00002\u0006\u00104\u001a\u00020\bH'J\u0012\u00105\u001a\u00020\u00002\b\u00106\u001a\u0004\u0018\u000107H'J\u0010\u00108\u001a\u00020\u00002\u0006\u00109\u001a\u00020\rH'J\u0010\u0010:\u001a\u00020\u00002\u0006\u0010;\u001a\u00020\rH'J\u0010\u0010<\u001a\u00020\u00002\u0006\u0010=\u001a\u00020>H&J\u0012\u0010?\u001a\u00020\u00002\b\u0010@\u001a\u0004\u0018\u00010\u001fH'J\u0010\u0010A\u001a\u00020\u00002\u0006\u0010B\u001a\u00020\bH'J\u0010\u0010C\u001a\u00020\u00002\u0006\u0010D\u001a\u00020\u001fH'J\u0012\u0010E\u001a\u00020\u00002\b\u0010F\u001a\u0004\u0018\u00010\u001fH'J\u0010\u0010G\u001a\u00020\u00002\u0006\u0010H\u001a\u00020\bH'J\u0010\u0010I\u001a\u00020\u00002\u0006\u0010J\u001a\u00020\rH'J\u0010\u0010K\u001a\u00020\u00002\u0006\u0010L\u001a\u00020\bH'J\u0010\u0010M\u001a\u00020\u00002\u0006\u0010N\u001a\u00020\rH'J(\u0010M\u001a\u00020\u00002\u0006\u0010O\u001a\u00020\r2\u0006\u0010P\u001a\u00020\r2\u0006\u0010Q\u001a\u00020\r2\u0006\u0010R\u001a\u00020\rH'J\u0010\u0010S\u001a\u00020\u00002\u0006\u0010T\u001a\u00020\rH'J\u0010\u0010U\u001a\u00020\u00002\u0006\u0010V\u001a\u00020\bH'J\u0010\u0010W\u001a\u00020\u00002\u0006\u0010X\u001a\u00020\bH'J\u0010\u0010Y\u001a\u00020\u00002\u0006\u0010Z\u001a\u00020\bH'J\u0010\u0010[\u001a\u00020\u00002\u0006\u0010\\u001a\u00020\rH'J\u0010\u0010]\u001a\u00020\u00002\u0006\u0010^\u001a\u00020\rH'J\u0012\u0010_\u001a\u00020\u00002\b\u0010`\u001a\u0004\u0018\u00010\u001fH'J\u0012\u0010a\u001a\u00020\u00002\b\u0010b\u001a\u0004\u0018\u00010\u001fH'J\u0010\u0010c\u001a\u00020\u00002\u0006\u0010d\u001a\u00020\u001fH'J\u0010\u0010e\u001a\u00020\u00002\u0006\u0010f\u001a\u00020\bH'J\u0010\u0010g\u001a\u00020\u00002\u0006\u0010,\u001a\u00020\rH'J\u0010\u0010h\u001a\u00020\u00002\u0006\u0010i\u001a\u00020\rH'J\u0010\u0010j\u001a\u00020\u00002\u0006\u0010k\u001a\u00020\bH'¨\u0006l"}, d2 = {"Lcom/bytedance/android/live/browser/webview/fragment/IWebDialogBuilder;", "", "build", "Lcom/bytedance/android/live/browser/webview/fragment/BaseWebDialogFragment;", "params", "Landroid/os/Parcelable;", "setAbandonCoordinate", "abandonCoordinate", "", "setAutoShowNavBar", "autoShowNavBar", "setBackground", "backgroundRes", "", "setCanceledOnTouchOutside", "canceledOnTouchOutside", "setCloseIconPosition", "right", "setCloseType", "closeType", "setCustomMonitor", "customMonitor", "Lcom/bytedance/android/live/browser/ICustomWebViewMonitor;", "setEnableLynxBackground", "enable", "setEnablePullUp", "enablePullUp", "setEnableShare", "enableShare", "setFallbackSchema", "fallbackSchema", "", "setFromLabel", "fromLabel", "setGravity", "gravity", "setHeight", "height", "setHeightPercent", "heightPercent", "setHidePoster", "hidePoster", "setHorizontalHeight", "setHorizontalWidth", "width", "setIndicatorColor", "color", "setLandScapeCustomGravity", "landScapeCustomGravity", "setLandScapeCustomHeight", "landScapeCustomHeight", "setLandScapeCustomWidth", "landScapeCustomWidth", "setLynxCallback", "lynxCallback", "Lcom/bytedance/android/live/browser/LynxCallback;", "setLynxThreadStrategy", "threadStrategy", "setMargin", "margin", "setMaskAlpha", "maskAlpha", "", "setMonitorPageService", "monitorPageService", "setNeedAnimation", "needAnimation", "setOriginalScheme", "oriScheme", "setPopUpType", "type", "setPullDownClose", "pullDownClose", "setPullDownHeight", "pullDownHeight", "setPullDownIndicatorNotShow", "pullDownIndicatorNotShow", "setRadius", "radius", "radiusTopLeft", "radiusTopRight", "radiusBottomRight", "radiusBottomLeft", "setRateHeight", "rateHeight", "setShowBack", "showBack", "setShowClose", "showClose", "setShowDim", "showDim", "setUpCloseIconPosition", "position", "setUpOffsetHeight", "upOffsetHeight", "setUpStatusBarBgColor", "upStatusBarBgColor", "setUpStatusBarColor", "upStatusBarColor", "setUrl", "url", "setUseBottomClose", "useBottomClose", "setWidth", "setWidthPercent", "widthPercent", "setWindowFloating", "windowFloating", "livehybrid-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface IWebDialogBuilder {
    BaseWebDialogFragment a();

    BaseWebDialogFragment a(Parcelable parcelable);

    IWebDialogBuilder a(int i);

    IWebDialogBuilder a(int i, int i2, int i3, int i4);

    IWebDialogBuilder a(n nVar);

    IWebDialogBuilder a(LynxCallback lynxCallback);

    IWebDialogBuilder a(String str);

    IWebDialogBuilder a(boolean z);

    IWebDialogBuilder b(int i);

    IWebDialogBuilder b(String str);

    IWebDialogBuilder b(boolean z);

    IWebDialogBuilder c(int i);

    IWebDialogBuilder c(String str);

    IWebDialogBuilder c(boolean z);

    IWebDialogBuilder d(int i);

    IWebDialogBuilder d(String str);

    IWebDialogBuilder d(boolean z);

    IWebDialogBuilder e(int i);

    IWebDialogBuilder e(boolean z);

    IWebDialogBuilder f(int i);

    IWebDialogBuilder f(boolean z);

    IWebDialogBuilder g(int i);

    IWebDialogBuilder g(boolean z);

    IWebDialogBuilder h(int i);

    IWebDialogBuilder h(boolean z);

    IWebDialogBuilder i(int i);

    IWebDialogBuilder i(boolean z);

    IWebDialogBuilder j(int i);

    IWebDialogBuilder j(boolean z);

    IWebDialogBuilder k(int i);

    IWebDialogBuilder k(boolean z);

    IWebDialogBuilder l(boolean z);

    IWebDialogBuilder m(boolean z);

    IWebDialogBuilder n(boolean z);
}

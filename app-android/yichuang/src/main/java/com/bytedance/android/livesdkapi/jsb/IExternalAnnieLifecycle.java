package com.bytedance.android.livesdkapi.jsb;

import android.view.View;
import com.bytedance.android.monitor.lynx.jsb.LynxMonitorModule;
import java.util.Set;
import kotlin.Metadata;

/* compiled from: IExternalAnnieLifecycle.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0017\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0005H&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH&J\b\u0010\u0010\u001a\u00020\u0003H&J\"\u0010\u0011\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0007H&J\b\u0010\u0015\u001a\u00020\u0003H&J\b\u0010\u0016\u001a\u00020\u0003H&J\u001e\u0010\u0017\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00052\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u0019H&J\u0018\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0007H&J\b\u0010\u001b\u001a\u00020\u0003H&J\b\u0010\u001c\u001a\u00020\u0003H&J\u0018\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0007H&J\b\u0010\u001e\u001a\u00020\u0003H&J&\u0010\u001f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010 \u001a\u0004\u0018\u00010\u00072\b\u0010!\u001a\u0004\u0018\u00010\u0007H&J\u001a\u0010\"\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010#\u001a\u00020\u000fH&J\u0012\u0010$\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\b\u0010%\u001a\u00020\u0003H&J\b\u0010&\u001a\u00020\u0003H&J\b\u0010'\u001a\u00020\u0003H&J\b\u0010(\u001a\u00020\u0003H&J \u0010)\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u00072\u0006\u0010+\u001a\u00020\u00072\u0006\u0010,\u001a\u00020\u000fH&J\b\u0010-\u001a\u00020\u0003H&J\b\u0010.\u001a\u00020\u0003H&J\b\u0010/\u001a\u00020\u0003H&¨\u00060"}, d2 = {"Lcom/bytedance/android/livesdkapi/jsb/IExternalAnnieLifecycle;", "", "onAttachView", "", "view", "Landroid/view/View;", "hybridType", "", "onBeforeCreateRenderData", "hybridView", "onBeforeGlobalPropsInitialize", "onBeforeInitialPropsInitialize", "onBeforeJsbRegister", "onBeforeLynxEnvInitialize", "coldInit", "", "onBeforeOpenContainer", "onContainerError", LynxMonitorModule.ERROR_CODE, "", LynxMonitorModule.ERROR_MESSAGE, "onContainerInitEnd", "onContainerInitStart", "onCreateRenderData", "stateKeys", "", "onFallback", "onGlobalPropsInitialized", "onInitialPropsInitialized", "onInnerFallback", "onJsbRegistered", "onLoadFail", "url", "reason", "onLoadStart", "isOffline", "onLoadSuccess", "onLynxEnvInitialized", "onPrepareComponentEnd", "onPrepareComponentStart", "onPrepareInitDataEnd", "onPrepareInitDataStart", "scheme", "fallbackUrl", "isFallback", "onPrepareTemplateEnd", "onPrepareTemplateStart", "onRelease", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IExternalAnnieLifecycle {
    void onAttachView(View view, String hybridType);

    void onBeforeCreateRenderData(View hybridView);

    void onBeforeGlobalPropsInitialize();

    void onBeforeInitialPropsInitialize();

    void onBeforeJsbRegister();

    void onBeforeLynxEnvInitialize(boolean coldInit);

    void onBeforeOpenContainer();

    void onContainerError(View view, int errorCode, String errorMessage);

    void onContainerInitEnd();

    void onContainerInitStart();

    void onCreateRenderData(View hybridView, Set<String> stateKeys);

    boolean onFallback(int errorCode, String errorMessage);

    void onGlobalPropsInitialized();

    void onInitialPropsInitialized();

    void onInnerFallback(int errorCode, String errorMessage);

    void onJsbRegistered();

    void onLoadFail(View view, String url, String reason);

    void onLoadStart(View view, boolean isOffline);

    void onLoadSuccess(View view);

    void onLynxEnvInitialized();

    void onPrepareComponentEnd();

    void onPrepareComponentStart();

    void onPrepareInitDataEnd();

    void onPrepareInitDataStart(String scheme, String fallbackUrl, boolean isFallback);

    void onPrepareTemplateEnd();

    void onPrepareTemplateStart();

    void onRelease();
}

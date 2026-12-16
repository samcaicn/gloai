package com.bytedance.android.livesdk.provideservices.wrapper;

import android.view.View;
import com.bytedance.android.live.browser.w;
import com.bytedance.android.livesdkapi.roomplayer.PlayerMonitorEvent;
import com.bytedance.android.livesdkapi.service.IExternalLiveLynxCallback;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LynxCallbackProxy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0016J\u001a\u0010\n\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\u0010\u0010\r\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0016J\u001a\u0010\u000e\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0016J\u001a\u0010\u0010\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\fH\u0016J\u0010\u0010\u0012\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/livesdk/provideservices/wrapper/LynxCallbackProxy;", "Lcom/bytedance/android/live/browser/LynxCallback;", "callback", "Lcom/bytedance/android/livesdkapi/service/IExternalLiveLynxCallback;", "(Lcom/bytedance/android/livesdkapi/service/IExternalLiveLynxCallback;)V", "onFallback", "", "onFirstScreen", "lynxView", "Landroid/view/View;", "onLoadFailed", "errMsg", "", "onLoadSuccess", "onPageStart", "url", "onReceivedError", PlayerMonitorEvent.LEVEL_INFO, "onRuntimeReady", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.provideservices.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LynxCallbackProxy extends w {
    private final IExternalLiveLynxCallback a;

    public LynxCallbackProxy(IExternalLiveLynxCallback iExternalLiveLynxCallback) {
        this.a = (IExternalLiveLynxCallback) ZeusTransformUtils.wrapperContextForParams(iExternalLiveLynxCallback, IExternalLiveLynxCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void a() {
        IExternalLiveLynxCallback iExternalLiveLynxCallback = this.a;
        if (iExternalLiveLynxCallback != null) {
            iExternalLiveLynxCallback.onFallback();
        }
    }

    public void a(View view) {
        l.d(view, "lynxView");
        IExternalLiveLynxCallback iExternalLiveLynxCallback = this.a;
        if (iExternalLiveLynxCallback != null) {
            iExternalLiveLynxCallback.onFirstScreen(view);
        }
    }

    public void b(View view) {
        l.d(view, "lynxView");
        IExternalLiveLynxCallback iExternalLiveLynxCallback = this.a;
        if (iExternalLiveLynxCallback != null) {
            iExternalLiveLynxCallback.onLoadSuccess(view);
        }
    }

    public void c(View view) {
        l.d(view, "lynxView");
        IExternalLiveLynxCallback iExternalLiveLynxCallback = this.a;
        if (iExternalLiveLynxCallback != null) {
            iExternalLiveLynxCallback.onRuntimeReady(view);
        }
    }

    public void b(View view, String str) {
        l.d(view, "lynxView");
        IExternalLiveLynxCallback iExternalLiveLynxCallback = this.a;
        if (iExternalLiveLynxCallback != null) {
            iExternalLiveLynxCallback.onPageStart(view, str);
        }
    }

    public void c(View view, String str) {
        l.d(view, "lynxView");
        IExternalLiveLynxCallback iExternalLiveLynxCallback = this.a;
        if (iExternalLiveLynxCallback != null) {
            iExternalLiveLynxCallback.onReceivedError(view, str);
        }
    }

    public void a(View view, String str) {
        l.d(view, "lynxView");
        IExternalLiveLynxCallback iExternalLiveLynxCallback = this.a;
        if (iExternalLiveLynxCallback != null) {
            iExternalLiveLynxCallback.onLoadFailed(view, str);
        }
    }
}

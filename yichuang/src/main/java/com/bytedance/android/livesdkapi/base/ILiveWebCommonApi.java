package com.bytedance.android.livesdkapi.base;

import com.bytedance.android.monitor.lynx.jsb.LynxMonitorModule;
import kotlin.Metadata;

/* compiled from: ILiveWebCommonApi.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0006J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdkapi/base/ILiveWebCommonApi;", "", "setOnPageLoadListener", "", "listener", "Lcom/bytedance/android/livesdkapi/base/ILiveWebCommonApi$OnPageLoadListener;", "OnPageLoadListener", "liveplugin-api_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ILiveWebCommonApi {

    /* compiled from: ILiveWebCommonApi.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\u0003H&¨\u0006\b"}, d2 = {"Lcom/bytedance/android/livesdkapi/base/ILiveWebCommonApi$OnPageLoadListener;", "", "onPageFinished", "", "onPageReceivedError", LynxMonitorModule.ERROR_CODE, "", "onPageStarted", "liveplugin-api_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface OnPageLoadListener {
        void onPageFinished();

        void onPageReceivedError(int errorCode);

        void onPageStarted();
    }

    void setOnPageLoadListener(OnPageLoadListener listener);
}

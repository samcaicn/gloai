package com.bytedance.android.live.innertool;

import com.bytedance.android.live.browser.IInnerToolService;
import com.bytedance.android.live.browser.webview.monitor.ILiveWebViewMonitorHelperWrapper;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: InnerToolService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/innertool/InnerToolService;", "Lcom/bytedance/android/live/browser/IInnerToolService;", "()V", "getLiveWebViewMonitorHelperWrapper", "Lcom/bytedance/android/live/browser/webview/monitor/ILiveWebViewMonitorHelperWrapper;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.innertool.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class InnerToolService implements IInnerToolService {
    @Override // com.bytedance.android.live.browser.IInnerToolService
    public ILiveWebViewMonitorHelperWrapper a() {
        return (ILiveWebViewMonitorHelperWrapper) ZeusTransformUtils.preCheckCast(LiveWebViewMonitorHelperDelegate.f4301a, ILiveWebViewMonitorHelperWrapper.class, "com.byted.broadcast.lite");
    }
}

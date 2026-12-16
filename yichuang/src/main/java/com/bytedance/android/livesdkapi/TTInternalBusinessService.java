package com.bytedance.android.livesdkapi;

import com.bytedance.android.livesdkapi.service.IInternalBusinessService;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: TTInternalBusinessService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/bytedance/android/livesdkapi/TTInternalBusinessService;", "", "()V", "Companion", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class TTInternalBusinessService {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static volatile ITTLiveSDKProxy sLiveSDKProxy;

    @JvmStatic
    public static final IInternalBusinessService getBusinessService() {
        return INSTANCE.getBusinessService();
    }

    public static final /* synthetic */ void access$setSLiveSDKProxy$cp(ITTLiveSDKProxy iTTLiveSDKProxy) {
        sLiveSDKProxy = (ITTLiveSDKProxy) ZeusTransformUtils.wrapperContextForParams(iTTLiveSDKProxy, ITTLiveSDKProxy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* compiled from: TTInternalBusinessService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdkapi/TTInternalBusinessService$Companion;", "", "()V", "sLiveSDKProxy", "Lcom/bytedance/android/livesdkapi/ITTLiveSDKProxy;", "getBusinessService", "Lcom/bytedance/android/livesdkapi/service/IInternalBusinessService;", "setSDKContext", "", "liveContext", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        public final void setSDKContext(ITTLiveSDKProxy liveContext) {
            ITTLiveSDKProxy iTTLiveSDKProxy = (ITTLiveSDKProxy) ZeusTransformUtils.wrapperContextForParams(liveContext, ITTLiveSDKProxy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.d(iTTLiveSDKProxy, "liveContext");
            TTInternalBusinessService.access$setSLiveSDKProxy$cp(iTTLiveSDKProxy);
        }

        @JvmStatic
        public final IInternalBusinessService getBusinessService() {
            if (TTInternalBusinessService.sLiveSDKProxy == null) {
                return null;
            }
            ITTLiveSDKProxy iTTLiveSDKProxy = TTInternalBusinessService.sLiveSDKProxy;
            if (iTTLiveSDKProxy == null) {
                l.a();
            }
            return (IInternalBusinessService) ZeusTransformUtils.preCheckCast(iTTLiveSDKProxy.getService(IInternalBusinessService.class), IInternalBusinessService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }
}

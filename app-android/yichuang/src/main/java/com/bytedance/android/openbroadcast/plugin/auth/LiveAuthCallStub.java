package com.bytedance.android.openbroadcast.plugin.auth;

import android.app.Activity;
import android.content.Intent;
import android.util.Pair;
import com.bytedance.android.live.base.api.ILiveHostContextParamWrapper;
import com.bytedance.android.live.base.api.ILiveInitCallbackWrapper;
import com.bytedance.android.live.base.api.param.IUserIdGetterWrapper;
import com.bytedance.android.livehostapi.platform.TokenInfoWrapper;
import com.bytedance.android.openbroadcast.plugin.auth.utils.ServiceTransformer;
import com.bytedance.android.openlive.IHostServiceTransformer;
import com.bytedance.sdk.open.douyin.a_;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LiveAuthCallStub {
    public static ClassLoader classLoader = LiveAuthCallStub.class.getClassLoader();

    public static IHostServiceTransformer getTransformer() {
        return ServiceTransformer.INSTANCE;
    }

    public static void onAuthActivityBack(Intent intent, Activity activity) {
        a.a(activity).a(intent, (com.bytedance.sdk.open.aweme.a_.a.a) new com.bytedance.android.dy.saas.auth.handler.a(activity));
    }

    public static Pair<ILiveHostContextParamWrapper, ILiveInitCallbackWrapper> wrap(final ILiveHostContextParamWrapper iLiveHostContextParamWrapper, final ILiveInitCallbackWrapper iLiveInitCallbackWrapper, final boolean z) {
        if (iLiveHostContextParamWrapper.injectAccount() != null) {
            return new Pair<>(iLiveHostContextParamWrapper, iLiveInitCallbackWrapper);
        }
        ILiveHostContextParamWrapper.BuilderWrapper builder = iLiveHostContextParamWrapper.toBuilder();
        builder.setInjectionAuth(IntegratedLiveAuth.INSTANCE);
        builder.setUserIdGetter(new IUserIdGetterWrapper() { // from class: com.bytedance.android.openbroadcast.plugin.auth.-$$Lambda$LiveAuthCallStub$Ga3yB4d2xPQiCoJ0qNms9J_1Zt4
            public final String getUserId() {
                return LiveAuthCallStub.lambda$wrap$0();
            }
        });
        return new Pair<>(builder.build(), new ILiveInitCallbackWrapper() { // from class: com.bytedance.android.openbroadcast.plugin.auth.LiveAuthCallStub.1
            public void onLiveInitFinish() {
                IntegratedLiveAuth.INSTANCE.init(iLiveHostContextParamWrapper.getContext(), iLiveHostContextParamWrapper.getClientKey(), z);
                iLiveInitCallbackWrapper.onLiveInitFinish();
            }

            public void onLiveInitFailed(String str) {
                iLiveInitCallbackWrapper.onLiveInitFailed(str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ String lambda$wrap$0() {
        TokenInfoWrapper tokenInfo = IntegratedLiveAuth.INSTANCE.getTokenInfo();
        if (tokenInfo != null) {
            return tokenInfo.getOpenId();
        }
        return null;
    }
}

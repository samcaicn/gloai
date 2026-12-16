package com.bytedance.android.livehostapi.platform;

import android.app.Activity;
import com.bytedance.android.live.base.api.callback.CallbackWrapper;
import com.bytedance.android.live.l.a;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.g;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.l;
import kotlinx.coroutines.ak;
import kotlinx.coroutines.at;
import kotlinx.coroutines.c;
import kotlinx.coroutines.y;
import kotlinx.coroutines.z;

/* compiled from: LiveOneKeyAuthRoutineImpl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\t\u001a\u00020\n2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\fH\u0016J\n\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u000f\u001a\u00020\bH\u0016J:\u0010\u0010\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016H\u0016J\b\u0010\u0018\u001a\u00020\nH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/livehostapi/platform/LiveOneKeyAuthRoutineImpl;", "Lcom/bytedance/android/livehostapi/platform/IHostTokenInjectionAuthWrapper;", "Lcom/bytedance/android/livehostapi/platform/IAuthRoutineHandler;", "Lcom/bytedance/android/livehostapi/platform/IOneKeyAuth;", "authFunction", "Lcom/bytedance/android/livehostapi/platform/IHostAuthFunction;", "(Lcom/bytedance/android/livehostapi/platform/IHostAuthFunction;)V", "inAuthRoutine", "", "checkAuthFlowHasDialog", "", "callback", "Lcom/bytedance/android/live/base/api/callback/CallbackWrapper;", "getTokenInfo", "Lcom/bytedance/android/livehostapi/platform/TokenInfoWrapper;", "isLogin", "onTokenInvalid", "tokenInfo", "Lcom/bytedance/android/livehostapi/platform/TokenRefreshCallbackWrapper;", "activity", "Landroid/app/Activity;", "extra", "", "", "releaseRoutineLock", "livehostadapter_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveOneKeyAuthRoutineImpl implements IAuthRoutineHandler, IHostTokenInjectionAuthWrapper, IOneKeyAuth {
    private final IHostAuthFunction authFunction;
    private boolean inAuthRoutine;

    @Override // com.bytedance.android.livehostapi.platform.IHostTokenInjectionAuthWrapper
    public boolean isLogin() {
        return true;
    }

    public LiveOneKeyAuthRoutineImpl(IHostAuthFunction iHostAuthFunction) {
        IHostAuthFunction iHostAuthFunction2 = (IHostAuthFunction) ZeusTransformUtils.wrapperContextForParams(iHostAuthFunction, IHostAuthFunction.class, "com.byted.broadcast.lite");
        l.d(iHostAuthFunction2, "authFunction");
        this.authFunction = iHostAuthFunction2;
        a.a.a(iHostAuthFunction2);
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostTokenInjectionAuthWrapper
    public TokenInfoWrapper getTokenInfo() {
        return this.authFunction.getTokenInfo();
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostTokenInjectionAuthWrapper
    public void onTokenInvalid(TokenInfoWrapper tokenInfo, TokenRefreshCallbackWrapper callback, Activity activity, Map<String, String> extra) {
        final TokenRefreshCallbackWrapper tokenRefreshCallbackWrapper = (TokenRefreshCallbackWrapper) ZeusTransformUtils.wrapperContextForParams(callback, TokenRefreshCallbackWrapper.class, "com.byted.broadcast.lite");
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        Map<String, String> map = (Map) ZeusTransformUtils.wrapperContextForParams(extra, Map.class, "com.byted.broadcast.lite");
        l.d(tokenRefreshCallbackWrapper, "callback");
        if (this.inAuthRoutine) {
            return;
        }
        this.inAuthRoutine = true;
        this.authFunction.onAuthRoutineStart(tokenInfo, activity2, map, (IAuthRoutineHandler) ZeusTransformUtils.preCheckCast(this, IAuthRoutineHandler.class, "com.byted.broadcast.lite"));
        a.a.a(tokenInfo, (TokenRefreshCallbackWrapper) ZeusTransformUtils.preCheckCast(new TokenRefreshCallbackWrapper(this, tokenRefreshCallbackWrapper) { // from class: com.bytedance.android.livehostapi.platform.LiveOneKeyAuthRoutineImpl$onTokenInvalid$1
            final /* synthetic */ TokenRefreshCallbackWrapper $callback;
            final /* synthetic */ LiveOneKeyAuthRoutineImpl this$0;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                TokenRefreshCallbackWrapper tokenRefreshCallbackWrapper2 = (TokenRefreshCallbackWrapper) ZeusTransformUtils.wrapperContextForParams(tokenRefreshCallbackWrapper, TokenRefreshCallbackWrapper.class, "com.byted.broadcast.lite");
                this.this$0 = this;
                this.$callback = tokenRefreshCallbackWrapper2;
            }

            @Override // com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper
            public void onSuccess(TokenInfoWrapper tokenInfo2) {
                IHostAuthFunction iHostAuthFunction;
                l.d(tokenInfo2, "tokenInfo");
                this.$callback.onSuccess(tokenInfo2);
                this.this$0.inAuthRoutine = false;
                iHostAuthFunction = this.this$0.authFunction;
                iHostAuthFunction.onAuthRoutineEnd(tokenInfo2, null);
            }

            @Override // com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper
            public void onFailed(Throwable throwable) {
                IHostAuthFunction iHostAuthFunction;
                l.d(throwable, "throwable");
                this.$callback.onFailed(throwable);
                this.this$0.inAuthRoutine = false;
                iHostAuthFunction = this.this$0.authFunction;
                iHostAuthFunction.onAuthRoutineEnd(null, throwable);
            }
        }, TokenRefreshCallbackWrapper.class, "com.byted.broadcast.lite"), activity2, map);
    }

    @Override // com.bytedance.android.livehostapi.platform.IAuthRoutineHandler
    public void releaseRoutineLock() {
        this.inAuthRoutine = false;
    }

    @Override // com.bytedance.android.livehostapi.platform.IOneKeyAuth
    public void checkAuthFlowHasDialog(CallbackWrapper<Boolean> callback) {
        c.a((y) ZeusTransformUtils.preCheckCast(at.a, y.class, "com.byted.broadcast.lite"), (g) ZeusTransformUtils.preCheckCast(ak.b(), g.class, "com.byted.broadcast.lite"), (z) null, (Function2) ZeusTransformUtils.preCheckCast(new LiveOneKeyAuthRoutineImpl$checkAuthFlowHasDialog$1((CallbackWrapper) ZeusTransformUtils.wrapperContextForParams(callback, CallbackWrapper.class, "com.byted.broadcast.lite"), null), Function2.class, "com.byted.broadcast.lite"), 2, (Object) null);
    }
}

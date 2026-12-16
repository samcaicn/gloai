package com.bytedance.android.live.saas.middleware.login;

import com.bytedance.android.live.saas.middleware.base.BaseFunction;
import com.bytedance.android.live.saas.middleware.base.IConfiguration;
import com.bytedance.android.live.saas.middleware.base.ISdkInitTask;
import com.bytedance.android.live.saas.middleware.login.imp.LoginInitTask;
import com.bytedance.android.live.saas.middleware.login.imp.LoginStatusStub;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LoginProxy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J \u0010\u0005\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0002\u0012\u0004\u0012\u00020\u00030\u00062\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¨\u0006\b"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/login/LoginProxy;", "Lcom/bytedance/android/live/saas/middleware/base/IConfiguration;", "Lcom/bytedance/android/live/saas/middleware/login/ILogin;", "Lcom/bytedance/android/live/saas/middleware/login/LoginConfig;", "()V", "create", "Lcom/bytedance/android/live/saas/middleware/base/BaseFunction;", "conf", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LoginProxy implements IConfiguration<ILogin<?>, LoginConfig> {
    @Override // com.bytedance.android.live.saas.middleware.base.IConfiguration
    public /* synthetic */ BaseFunction<ILogin<?>, LoginConfig> create(LoginConfig loginConfig) {
        return create2((LoginConfig) ZeusTransformUtils.preCheckCast(loginConfig, LoginConfig.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: create, reason: avoid collision after fix types in other method */
    public BaseFunction<ILogin<?>, LoginConfig> create2(LoginConfig conf) {
        l.d(conf, "conf");
        return (BaseFunction) ZeusTransformUtils.preCheckCast(new BaseFunction<ILogin<?>, LoginConfig>() { // from class: com.bytedance.android.live.saas.middleware.login.LoginProxy$create$1
            @Override // com.bytedance.android.live.saas.middleware.base.BaseFunction, com.bytedance.android.live.saas.middleware.base.IFunction
            public ISdkInitTask<LoginConfig> getTask() {
                return (ISdkInitTask) ZeusTransformUtils.preCheckCast(new LoginInitTask(), ISdkInitTask.class, "com.byted.broadcast.lite");
            }

            @Override // com.bytedance.android.live.saas.middleware.base.BaseFunction, com.bytedance.android.live.saas.middleware.base.IFunction
            public ILogin<?> getImpl() {
                return (ILogin) ZeusTransformUtils.preCheckCast(LoginStatusStub.INSTANCE, ILogin.class, "com.byted.broadcast.lite");
            }
        }, BaseFunction.class, "com.byted.broadcast.lite");
    }
}

package com.bytedance.android.openbroadcast.wrapper;

import android.app.Activity;
import com.bytedance.android.openbroadcast.wrapper.model.AccountInfoRespWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.TokenWrapper;
import com.bytedance.geckox.Constants;
import kotlin.Metadata;

/* compiled from: IBroadcastAuthWrapper.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\n\u0010\b\u001a\u0004\u0018\u00010\tH&J\b\u0010\n\u001a\u00020\u000bH&J\u0018\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H'J(\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0010H'J0\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0010H'J\b\u0010\u0014\u001a\u00020\u0003H&J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H&¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/openbroadcast/wrapper/IBroadcastAuthWrapper;", "", "fetchAccountInfo", "", "callback", "Lcom/bytedance/android/openbroadcast/wrapper/IAccountInfoCallbackWrapper;", "getAccessToken", "Lcom/bytedance/android/openbroadcast/wrapper/model/TokenWrapper;", "getAccountInfo", "Lcom/bytedance/android/openbroadcast/wrapper/model/AccountInfoRespWrapper;", "isAuthorized", "", "login", "activity", "Landroid/app/Activity;", "accountAuthCallback", "Lcom/bytedance/android/openbroadcast/wrapper/AccountAuthCallbackWrapper;", "requireDataScope", "defaultAgree", "requireGameLinkScope", "quitLogin", "refreshToken", "Companion", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IBroadcastAuthWrapper {
    public static final String BASE_CLASS_NAME = "com.bytedance.android.openlive.broadcast.api.IBroadcastAuth";

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final int USER_UNAUTHORIZED = 4019002;

    void fetchAccountInfo(IAccountInfoCallbackWrapper callback);

    TokenWrapper getAccessToken();

    AccountInfoRespWrapper getAccountInfo();

    boolean isAuthorized();

    void login(Activity activity, AccountAuthCallbackWrapper accountAuthCallback);

    void login(Activity activity, boolean requireDataScope, boolean defaultAgree, AccountAuthCallbackWrapper accountAuthCallback);

    void login(Activity activity, boolean requireDataScope, boolean defaultAgree, boolean requireGameLinkScope, AccountAuthCallbackWrapper accountAuthCallback);

    void quitLogin();

    void refreshToken(AccountAuthCallbackWrapper accountAuthCallback);

    /* compiled from: IBroadcastAuthWrapper.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/openbroadcast/wrapper/IBroadcastAuthWrapper$Companion;", "", "()V", "BASE_CLASS_NAME", "", "USER_UNAUTHORIZED", "", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String BASE_CLASS_NAME = "com.bytedance.android.openlive.broadcast.api.IBroadcastAuth";
        public static final int USER_UNAUTHORIZED = 4019002;

        private Companion() {
        }
    }
}

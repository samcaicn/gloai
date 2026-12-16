package com.bytedance.android.openbroadcast.wrapper;

import com.bytedance.android.monitor.lynx.jsb.LynxMonitorModule;
import com.bytedance.geckox.Constants;
import kotlin.Metadata;

/* compiled from: AccountAuthCallbackWrapper.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bg\u0018\u0000 \t2\u00020\u0001:\u0001\tJ\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\b\u0010\b\u001a\u00020\u0003H&¨\u0006\n"}, d2 = {"Lcom/bytedance/android/openbroadcast/wrapper/AccountAuthCallbackWrapper;", "", "onFailed", "", LynxMonitorModule.ERROR_CODE, "", "errorMsg", "", "onSuccess", "Companion", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface AccountAuthCallbackWrapper {
    public static final String BASE_CLASS_NAME = "com.bytedance.android.openlive.broadcast.api.AccountAuthCallback";

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    void onFailed(int errorCode, String errorMsg);

    void onSuccess();

    /* compiled from: AccountAuthCallbackWrapper.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/openbroadcast/wrapper/AccountAuthCallbackWrapper$Companion;", "", "()V", "BASE_CLASS_NAME", "", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String BASE_CLASS_NAME = "com.bytedance.android.openlive.broadcast.api.AccountAuthCallback";

        private Companion() {
        }
    }
}

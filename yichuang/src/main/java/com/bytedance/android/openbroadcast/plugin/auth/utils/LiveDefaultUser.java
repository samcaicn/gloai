package com.bytedance.android.openbroadcast.plugin.auth.utils;

import com.bytedance.android.livehostapi.platform.LiveHostUser;
import com.bytedance.android.livehostapi.platform.depend.user.UserChangedCallback;
import com.bytedance.geckox.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: ServiceTransformer.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0004H\u0016J\u0010\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0004H\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\r"}, d2 = {"Lcom/bytedance/android/openbroadcast/plugin/auth/utils/LiveDefaultUser;", "Lcom/bytedance/android/livehostapi/platform/LiveHostUser;", "()V", "currentCallback", "Lcom/bytedance/android/livehostapi/platform/depend/user/UserChangedCallback;", "getCurrentCallback", "()Lcom/bytedance/android/livehostapi/platform/depend/user/UserChangedCallback;", "setCurrentCallback", "(Lcom/bytedance/android/livehostapi/platform/depend/user/UserChangedCallback;)V", "registerCurrentUserUpdateListener", "", "callback", "unRegisterCurrentUserUpdateListener", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LiveDefaultUser extends LiveHostUser {
    public static final LiveDefaultUser INSTANCE = new LiveDefaultUser();
    private static UserChangedCallback currentCallback;

    private LiveDefaultUser() {
    }

    public final UserChangedCallback getCurrentCallback() {
        return currentCallback;
    }

    public final void setCurrentCallback(UserChangedCallback userChangedCallback) {
        currentCallback = userChangedCallback;
    }

    public void registerCurrentUserUpdateListener(UserChangedCallback callback) {
        l.e(callback, "callback");
        currentCallback = callback;
    }

    public void unRegisterCurrentUserUpdateListener(UserChangedCallback callback) {
        l.e(callback, "callback");
        currentCallback = null;
    }
}

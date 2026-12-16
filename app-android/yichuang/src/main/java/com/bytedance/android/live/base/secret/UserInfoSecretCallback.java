package com.bytedance.android.live.base.secret;

import com.bytedance.android.live.base.model.user.HostInfo;
import com.bytedance.android.live.base.model.user.User;
import kotlin.Metadata;

/* compiled from: UserInfoSecretCallback.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/base/secret/UserInfoSecretCallback;", "", "getProtectedName", "", "user", "Lcom/bytedance/android/live/base/model/user/HostInfo;", "Lcom/bytedance/android/live/base/model/user/User;", "nameProtected", "", "liveplugin-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.base.d.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface UserInfoSecretCallback {
    String a(HostInfo hostInfo);

    String a(User user);

    boolean a();
}

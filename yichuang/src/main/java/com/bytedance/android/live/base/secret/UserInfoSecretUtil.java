package com.bytedance.android.live.base.secret;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: UserInfoSecretUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0004H\u0007J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0007J\b\u0010\b\u001a\u00020\u0006H\u0007R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/base/secret/UserInfoSecretUtil;", "", "()V", "userInfoSecretCallback", "Lcom/bytedance/android/live/base/secret/UserInfoSecretCallback;", "bindUserInfoSecretCallback", "", "getUserInfoSecretCallback", "unbind", "liveplugin-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.base.d.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class UserInfoSecretUtil {

    /* renamed from: a, reason: collision with root package name */
    public static final UserInfoSecretUtil f2152a = new UserInfoSecretUtil();

    /* renamed from: b, reason: collision with root package name */
    private static UserInfoSecretCallback f2153b;

    private UserInfoSecretUtil() {
    }

    @JvmStatic
    public static final void a(UserInfoSecretCallback userInfoSecretCallback) {
        UserInfoSecretCallback userInfoSecretCallback2 = (UserInfoSecretCallback) ZeusTransformUtils.wrapperContextForParams(userInfoSecretCallback, UserInfoSecretCallback.class, "com.byted.broadcast.lite");
        l.d(userInfoSecretCallback2, "userInfoSecretCallback");
        f2153b = userInfoSecretCallback2;
    }

    @JvmStatic
    public static final void a() {
        f2153b = (UserInfoSecretCallback) ZeusTransformUtils.preCheckCast((Object) null, UserInfoSecretCallback.class, "com.byted.broadcast.lite");
    }

    @JvmStatic
    public static final UserInfoSecretCallback b() {
        return f2153b;
    }
}

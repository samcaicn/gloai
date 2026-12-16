package com.bytedance.android.dy.saas.auth;

import com.android.ttcjpaysdk.integrated.counter.outerpay.CJOuterPayManager;
import kotlin.Metadata;

/* compiled from: AuthCallback.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0007H&J\b\u0010\n\u001a\u00020\u0003H&¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/dy/saas/auth/AuthCallback;", "", "onAuth", "", CJOuterPayManager.KEY_TOKEN, "Lcom/bytedance/android/dy/saas/auth/Token;", "authChannel", "", "onCancel", "reason", "onRefreshTokenExpired", "ds_douyin_auth_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.dy.saas.auth.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface AuthCallback {
    void onAuth(Token token, String str);

    void onCancel(String reason);

    void onRefreshTokenExpired();
}

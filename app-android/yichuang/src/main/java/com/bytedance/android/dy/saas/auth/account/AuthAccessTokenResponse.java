package com.bytedance.android.dy.saas.auth.account;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* compiled from: ResponseDef.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/dy/saas/auth/account/AuthAccessTokenResponse;", "", "data", "Lcom/google/gson/JsonObject;", "message", "", "(Lcom/google/gson/JsonObject;Ljava/lang/String;)V", "getData", "()Lcom/google/gson/JsonObject;", "getMessage", "()Ljava/lang/String;", "ds_douyin_auth_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.dy.saas.auth.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AuthAccessTokenResponse {

    /* renamed from: a, reason: collision with root package name */
    @SerializedName("data")
    private final JsonObject f1989a;

    /* renamed from: b, reason: collision with root package name */
    @SerializedName("message")
    private final String f1990b;

    /* renamed from: a, reason: from getter */
    public final JsonObject getF1989a() {
        return this.f1989a;
    }
}

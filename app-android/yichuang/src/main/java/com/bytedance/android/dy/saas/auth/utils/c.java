package com.bytedance.android.dy.saas.auth.utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: SecStorage.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u001a$\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004H\u0000¨\u0006\b"}, d2 = {"getSecStorage", "Lcom/bytedance/android/dy/saas/auth/utils/SecStorage;", "Landroid/content/Context;", "spName", "", "modePrivate", "", "secKey", "ds_douyin_auth_release"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class c {
    public static final SecStorage a(Context context, String str, int i, String str2) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "$this$getSecStorage");
        l.d(str, "spName");
        l.d(str2, "secKey");
        SharedPreferences sharedPreferences = context2.getSharedPreferences(str, i);
        l.b(sharedPreferences, "getSharedPreferences(spName, modePrivate)");
        return new SecStorage(sharedPreferences, str2);
    }
}

package com.bytedance.android.annie.util;

import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.bytedance.android.annie.AnnieEnv;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: DebugUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/bytedance/android/annie/util/DebugUtils;", "", "()V", "SCHEME_CONSTRUCTION_ERROR", "", "SCHEME_TYPE_ERROR", "TAG", "throwException", "", NotificationCompat.CATEGORY_MESSAGE, "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.j.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class DebugUtils {

    /* renamed from: a, reason: collision with root package name */
    public static final DebugUtils f1580a = new DebugUtils();

    private DebugUtils() {
    }

    public final void a(String str) {
        l.d(str, NotificationCompat.CATEGORY_MESSAGE);
        if (AnnieEnv.f1249c.a().getF977b()) {
            Log.d("ANNIE_DEBUG", str);
        }
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new Exception(str), Throwable.class, "com.byted.broadcast.lite"));
    }
}

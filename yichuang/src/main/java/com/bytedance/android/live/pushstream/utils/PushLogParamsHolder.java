package com.bytedance.android.live.pushstream.utils;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: PushLogParamsHolder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/pushstream/utils/PushLogParamsHolder;", "", "()V", "cpuDevice", "", "getCpuDevice", "()Ljava/lang/String;", "setCpuDevice", "(Ljava/lang/String;)V", "livepushstream-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.pushstream.f.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PushLogParamsHolder {
    public static final PushLogParamsHolder a = new PushLogParamsHolder();
    private static String b = "";

    private PushLogParamsHolder() {
    }

    public final String a() {
        return b;
    }

    public final void a(String str) {
        l.d(str, "<set-?>");
        b = str;
    }
}

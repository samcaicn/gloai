package com.bytedance.android.live.pushstream.monitor;

import com.bytedance.android.live.core.b_.a;
import com.bytedance.android.live.pushstream.c.b;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.common.utility.Logger;
import kotlin.Metadata;

/* compiled from: PushStreamLoggerImpl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\t\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\n"}, d2 = {"Lcom/bytedance/android/live/pushstream/monitor/PushStreamLoggerImpl;", "Lcom/bytedance/android/live/pushstream/log/ILogger;", "()V", "e", "", "msg", "", "throwable", "", "i", "livepushstream-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.pushstream.e.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PushStreamLoggerImpl implements b {
    @Override // com.bytedance.android.live.pushstream.c.b
    public void a(String str) {
        Logger.i("live-stream-sdk", str);
    }

    @Override // com.bytedance.android.live.pushstream.c.b
    public void a(String str, Throwable th) {
        a.b("live-stream-sdk", str, th);
    }
}

package com.bytedance.android.livesdk.player;

import com.bytedance.android.livesdkapi.host.ILivePlayerALogger;
import kotlin.Metadata;

/* compiled from: LivePlayerALog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\u001a\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\u001a\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdk/player/LivePlayerALog;", "Lcom/bytedance/android/livesdkapi/host/ILivePlayerALogger;", "()V", "d", "", "tag", "", "msg", "e", "w", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.player.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LivePlayerALog implements ILivePlayerALogger {
    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerALogger
    public void d(String tag, String msg) {
        kotlin.jvm.internal.l.d(tag, "tag");
        com.bytedance.android.live.core.b.a.b(tag, msg);
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerALogger
    public void e(String tag, String msg) {
        kotlin.jvm.internal.l.d(tag, "tag");
        com.bytedance.android.live.core.b.a.e(tag, msg);
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerALogger
    public void w(String tag, String msg) {
        kotlin.jvm.internal.l.d(tag, "tag");
        com.bytedance.android.live.core.b.a.d(tag, msg);
    }
}

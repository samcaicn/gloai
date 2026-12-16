package com.bytedance.android.livesdk.log.model;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: ClickSourceLog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\b\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\u0004R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdk/log/model/ClickSourceLog;", "", "()V", "<set-?>", "", "clickUserPosition", "getClickUserPosition", "()Ljava/lang/String;", "setClickUserPosition", "value", "livelogger_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.u.c.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class ClickSourceLog {
    private String a;

    /* renamed from: a, reason: from getter */
    public final String getA() {
        return this.a;
    }

    public final ClickSourceLog a(String str) {
        ((ClickSourceLog) ZeusTransformUtils.preCheckCast(this, ClickSourceLog.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a = str;
        return (ClickSourceLog) ZeusTransformUtils.preCheckCast(this, ClickSourceLog.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}

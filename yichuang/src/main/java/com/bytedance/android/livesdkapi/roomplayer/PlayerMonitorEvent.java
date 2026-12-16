package com.bytedance.android.livesdkapi.roomplayer;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Date;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: PlayerMonitorEvent.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012(\b\u0002\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\bj\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\t¢\u0006\u0002\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR1\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\bj\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\t¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/PlayerMonitorEvent;", "", "name", "", "time", "Ljava/util/Date;", "logLevel", Api.COL_PARAM, "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "(Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;Ljava/util/HashMap;)V", "getLogLevel", "()Ljava/lang/String;", "getName", "getParams", "()Ljava/util/HashMap;", "getTime", "()Ljava/util/Date;", "Companion", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class PlayerMonitorEvent {
    public static final String LEVEL_ERROR = "error";
    public static final String LEVEL_INFO = "info";
    private final String logLevel;
    private final String name;
    private final HashMap<String, Object> params;
    private final Date time;

    public PlayerMonitorEvent(String str, Date date, String str2, HashMap<String, Object> hashMap) {
        l.e(str, "name");
        l.e(str2, "logLevel");
        this.name = str;
        this.time = date;
        this.logLevel = str2;
        this.params = hashMap;
    }

    public final String getName() {
        return this.name;
    }

    public /* synthetic */ PlayerMonitorEvent(String str, Date date, String str2, HashMap hashMap, int i, g gVar) {
        this(str, (i & 2) != 0 ? new Date() : date, (i & 4) != 0 ? LEVEL_INFO : str2, (i & 8) != 0 ? (HashMap) ZeusTransformUtils.preCheckCast((Object) null, HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : hashMap);
    }

    public final Date getTime() {
        return this.time;
    }

    public final String getLogLevel() {
        return this.logLevel;
    }

    public final HashMap<String, Object> getParams() {
        return this.params;
    }
}

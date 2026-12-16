package com.bytedance.android.livesdk.log.filter;

import android.text.TextUtils;
import com.bytedance.android.livesdk.log.model.LiveSearchLog;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LiveSearchFilter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\"\u0010\b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u000b\u001a\u00020\fJ(\u0010\b\u001a\u00020\t2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002H\u0016J\u001c\u0010\u000f\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005H\u0002J\u0012\u0010\u0010\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002H\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0002X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/livesdk/log/filter/LiveSearchFilter;", "Lcom/bytedance/android/livesdk/log/filter/AbsLiveLogFilter;", "Lcom/bytedance/android/livesdk/log/model/LiveSearchLog;", "()V", "commonLog", "", "", "searchLog", "filter", "", "roomMap", "roomId", "", "map", "data", "removeSearchLog", "setData", "livelogger_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.u.b.q, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LiveSearchFilter extends a<LiveSearchLog> {
    private LiveSearchLog a;
    private Map<String, String> b = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);

    @Override // com.bytedance.android.livesdk.log.filter.a, com.bytedance.android.livesdk.log.filter.i
    public /* synthetic */ void a(Object obj) {
        a((LiveSearchLog) ZeusTransformUtils.preCheckCast(obj, LiveSearchLog.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdk.log.filter.a, com.bytedance.android.livesdk.log.filter.i
    public /* synthetic */ void a(Map map, Object obj) {
        a((Map<String, String>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (LiveSearchLog) ZeusTransformUtils.preCheckCast(obj, LiveSearchLog.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void a(Map<String, String> map, LiveSearchLog liveSearchLog) {
        String str;
        HashMap<Long, String> b;
        LiveSearchLog liveSearchLog2;
        HashMap<Long, String> b2;
        String str2;
        HashMap<Long, String> c;
        LiveSearchLog liveSearchLog3;
        HashMap<Long, String> c2;
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        long b3 = liveSearchLog != null ? liveSearchLog.getB() : 0L;
        LiveSearchLog liveSearchLog4 = this.a;
        String str3 = "";
        if (liveSearchLog4 == null || (c = liveSearchLog4.c()) == null || !c.containsKey(Long.valueOf(b3)) || (liveSearchLog3 = this.a) == null || (c2 = liveSearchLog3.c()) == null || (str = (String) ZeusTransformUtils.preCheckCast(c2.get(Long.valueOf(b3)), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
            str = "";
        }
        l.b(str, "if(searchLog?.searchIds?…et(roomId) ?: \"\") else \"\"");
        LiveSearchLog liveSearchLog5 = this.a;
        if (liveSearchLog5 != null && (b = liveSearchLog5.b()) != null && b.containsKey(Long.valueOf(b3)) && (liveSearchLog2 = this.a) != null && (b2 = liveSearchLog2.b()) != null && (str2 = (String) ZeusTransformUtils.preCheckCast(b2.get(Long.valueOf(b3)), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
            str3 = str2;
        }
        l.b(str3, "if (searchLog?.searchRes…et(roomId) ?: \"\") else \"\"");
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) && map2 != null) {
        }
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str3, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) && map2 != null) {
        }
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            return;
        }
        super.a(map2, (Map<String, String>) liveSearchLog);
    }

    private final void b(Map<String, String> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        for (String str : LiveSearchLog.a.a()) {
            if (map2.containsKey(str)) {
                map2.remove(str);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(Map<String, String> map, long j) {
        HashMap<Long, String> c;
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(map2, "roomMap");
        b(map2);
        LiveSearchLog liveSearchLog = this.a;
        if (liveSearchLog == null || (c = liveSearchLog.c()) == null || !c.containsKey(Long.valueOf(j))) {
            return;
        }
        Map<String, String> a = a();
        l.b(a, "this.map");
        Iterator<Map.Entry<String, String>> it = a.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!map2.containsKey(entry.getKey())) {
                Object key = entry.getKey();
                l.b(key, "it.key");
                Object value = entry.getValue();
                l.b(value, "it.value");
                map2.put(key, value);
            }
        }
    }

    public void a(LiveSearchLog liveSearchLog) {
        super.a((LiveSearchFilter) liveSearchLog);
        this.a = liveSearchLog;
    }
}

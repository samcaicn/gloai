package com.bytedance.applog.sampling;

import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class AbsSamplingStrategy {
    public static final int MAX_SAMPLING_RATE = 10000;
    public static final int MIN_SAMPLING_RATE = 0;
    public static boolean perfOptSwitch = true;
    private final Map<String, List<Set<String>>> mSamplingEventParamKeyMap;
    private final Map<String, List<Map<String, Object>>> mSamplingEventParamKeyValueMap;
    private final Set<String> mSamplingEventSet;
    final int mSamplingRate;

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract boolean isHitSamplingDrop(AbsSamplingUser absSamplingUser);

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbsSamplingStrategy(int i, Set<String> set, Map<String, List<Set<String>>> map, Map<String, List<Map<String, Object>>> map2) {
        Set<String> set2 = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map<String, List<Set<String>>> map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map<String, List<Map<String, Object>>> map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.mSamplingRate = i;
        this.mSamplingEventSet = set2;
        this.mSamplingEventParamKeyMap = map3;
        this.mSamplingEventParamKeyValueMap = map4;
    }

    public static void setPerfOptSwitch(boolean z) {
        perfOptSwitch = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int checkSamplingRate() {
        int i = this.mSamplingRate;
        if (i <= 0) {
            return -1;
        }
        return i >= 10000 ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean isEventMatch(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Set<String> set = this.mSamplingEventSet;
        if (set != null && set.contains(str)) {
            return true;
        }
        if (jSONObject == null) {
            return false;
        }
        return isEventMatchWithJsonParams(str, jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean isEventMatchString(String str, String str2) {
        Map<String, List<Map<String, Object>>> map;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Set<String> set = this.mSamplingEventSet;
        if (set != null && set.contains(str)) {
            return true;
        }
        if (TextUtils.isEmpty(str2)) {
            return false;
        }
        Map<String, List<Set<String>>> map2 = this.mSamplingEventParamKeyMap;
        if ((map2 != null && map2.containsKey(str)) || ((map = this.mSamplingEventParamKeyValueMap) != null && map.containsKey(str))) {
            try {
                return isEventMatchWithJsonParams(str, new JSONObject(str2));
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0107 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0093 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean isEventMatchWithJsonParams(java.lang.String r9, org.json.JSONObject r10) {
        /*
            r8 = this;
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            boolean r1 = com.bytedance.applog.sampling.AbsSamplingStrategy.perfOptSwitch
            if (r1 != 0) goto L1b
            java.util.Iterator r1 = r10.keys()
        Ld:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L1b
            java.lang.Object r2 = r1.next()
            r0.add(r2)
            goto Ld
        L1b:
            java.util.Map<java.lang.String, java.util.List<java.util.Set<java.lang.String>>> r1 = r8.mSamplingEventParamKeyMap
            r2 = 1
            java.lang.String r3 = "com.byted.broadcast.lite"
            if (r1 == 0) goto L6e
            boolean r1 = r1.containsKey(r9)
            if (r1 == 0) goto L6e
            java.util.Map<java.lang.String, java.util.List<java.util.Set<java.lang.String>>> r1 = r8.mSamplingEventParamKeyMap
            java.lang.Object r1 = r1.get(r9)
            java.lang.Class<java.util.List> r4 = java.util.List.class
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r4, r3)
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto L6e
            boolean r4 = r1.isEmpty()
            if (r4 != 0) goto L6e
            java.util.Iterator r1 = r1.iterator()
        L42:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L6e
            java.lang.Object r4 = r1.next()
            java.lang.Class<java.util.Set> r5 = java.util.Set.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r3)
            java.util.Set r4 = (java.util.Set) r4
            if (r4 == 0) goto L42
            boolean r5 = r4.isEmpty()
            if (r5 != 0) goto L42
            boolean r5 = com.bytedance.applog.sampling.AbsSamplingStrategy.perfOptSwitch
            if (r5 != 0) goto L67
            boolean r4 = r0.containsAll(r4)
            if (r4 == 0) goto L42
            goto L6d
        L67:
            boolean r4 = r8.jsonContainsAll(r10, r4)
            if (r4 == 0) goto L42
        L6d:
            return r2
        L6e:
            java.util.Map<java.lang.String, java.util.List<java.util.Map<java.lang.String, java.lang.Object>>> r1 = r8.mSamplingEventParamKeyValueMap
            r4 = 0
            if (r1 == 0) goto L108
            boolean r1 = r1.containsKey(r9)
            if (r1 == 0) goto L108
            java.util.Map<java.lang.String, java.util.List<java.util.Map<java.lang.String, java.lang.Object>>> r1 = r8.mSamplingEventParamKeyValueMap
            java.lang.Object r9 = r1.get(r9)
            java.lang.Class<java.util.List> r1 = java.util.List.class
            java.lang.Object r9 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r9, r1, r3)
            java.util.List r9 = (java.util.List) r9
            if (r9 == 0) goto L108
            boolean r1 = r9.isEmpty()
            if (r1 != 0) goto L108
            java.util.Iterator r9 = r9.iterator()
        L93:
            boolean r1 = r9.hasNext()
            if (r1 == 0) goto L108
            java.lang.Object r1 = r9.next()
            java.lang.Class<java.util.Map> r5 = java.util.Map.class
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r5, r3)
            java.util.Map r1 = (java.util.Map) r1
            if (r1 == 0) goto L93
            boolean r5 = r1.isEmpty()
            if (r5 != 0) goto L93
            boolean r5 = com.bytedance.applog.sampling.AbsSamplingStrategy.perfOptSwitch
            if (r5 != 0) goto Lbc
            java.util.Set r5 = r1.keySet()
            boolean r5 = r0.containsAll(r5)
            if (r5 == 0) goto L93
            goto Lc6
        Lbc:
            java.util.Set r5 = r1.keySet()
            boolean r5 = r8.jsonContainsAll(r10, r5)
            if (r5 == 0) goto L93
        Lc6:
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        Lce:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L104
            java.lang.Object r5 = r1.next()
            java.lang.Class<java.util.Map$Entry> r6 = java.util.Map.Entry.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r6, r3)
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            java.lang.Object r6 = r5.getKey()
            java.lang.Class<java.lang.String> r7 = java.lang.String.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, r7, r3)
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r5 = r5.getValue()
            boolean r7 = android.text.TextUtils.isEmpty(r6)
            if (r7 != 0) goto L102
            if (r5 == 0) goto L102
            java.lang.Object r6 = r10.opt(r6)
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto Lce
        L102:
            r1 = 0
            goto L105
        L104:
            r1 = 1
        L105:
            if (r1 == 0) goto L93
            return r2
        L108:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.applog.sampling.AbsSamplingStrategy.isEventMatchWithJsonParams(java.lang.String, org.json.JSONObject):boolean");
    }

    private boolean jsonContainsAll(JSONObject jSONObject, Set<String> set) {
        Iterator it = ((Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it.hasNext()) {
            if (!jSONObject.has((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                return false;
            }
        }
        return true;
    }
}

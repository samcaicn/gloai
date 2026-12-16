package com.bytedance.applog.sampling;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class EventSampling {
    public static final String KEY_SAMPLING_ENABLE = "event_sampling";
    public static final String KEY_SAMPLING_LOG_DATA = "log_data";
    public static final String KEY_SAMPLING_VERSION = "event_sampling_version";
    public static final int SAMPLING_METHOD_MODULO_CRC32_DID = 2;
    public static final int SAMPLING_METHOD_MODULO_DID = 3;
    public static final int SAMPLING_METHOD_RANDOM = 1;
    public static final int SAMPLING_METHOD_TEA_HASH_DID = 4;
    public static final int SAMPLING_METHOD_TEA_HASH_UUID = 5;
    private JSONArray configJson;
    private final List<AbsSamplingStrategy> mSamplingStrategyList = new ArrayList();
    private int mSamplingVersion;

    public int getSamplingVersion() {
        return this.mSamplingVersion;
    }

    public void setSamplingVersion(int i) {
        this.mSamplingVersion = i;
    }

    public void setConfigJson(JSONArray jSONArray) {
        this.configJson = jSONArray;
    }

    public JSONArray getConfigJson() {
        return this.configJson;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void addSamplingStrategy(int r3, int r4, java.util.Set<java.lang.String> r5, java.util.Map<java.lang.String, java.util.List<java.util.Set<java.lang.String>>> r6, java.util.Map<java.lang.String, java.util.List<java.util.Map<java.lang.String, java.lang.Object>>> r7) {
        /*
            r2 = this;
            java.lang.Class<java.util.Set> r0 = java.util.Set.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            java.util.Set r5 = (java.util.Set) r5
            java.lang.Class<java.util.Map> r0 = java.util.Map.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            java.util.Map r6 = (java.util.Map) r6
            java.lang.Class<java.util.Map> r0 = java.util.Map.class
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r7, r0, r1)
            java.util.Map r7 = (java.util.Map) r7
            r0 = 1
            if (r4 == r0) goto L43
            r0 = 2
            if (r4 == r0) goto L3d
            r0 = 3
            if (r4 == r0) goto L37
            r0 = 4
            if (r4 == r0) goto L31
            r0 = 5
            if (r4 == r0) goto L2b
            r3 = 0
            goto L49
        L2b:
            com.bytedance.applog.sampling.SamplingTeaHashUuid r4 = new com.bytedance.applog.sampling.SamplingTeaHashUuid
            r4.<init>(r3, r5, r6, r7)
            goto L48
        L31:
            com.bytedance.applog.sampling.SamplingTeaHashDid r4 = new com.bytedance.applog.sampling.SamplingTeaHashDid
            r4.<init>(r3, r5, r6, r7)
            goto L48
        L37:
            com.bytedance.applog.sampling.SamplingModDid r4 = new com.bytedance.applog.sampling.SamplingModDid
            r4.<init>(r3, r5, r6, r7)
            goto L48
        L3d:
            com.bytedance.applog.sampling.SamplingCrc32Did r4 = new com.bytedance.applog.sampling.SamplingCrc32Did
            r4.<init>(r3, r5, r6, r7)
            goto L48
        L43:
            com.bytedance.applog.sampling.SamplingRandom r4 = new com.bytedance.applog.sampling.SamplingRandom
            r4.<init>(r3, r5, r6, r7)
        L48:
            r3 = r4
        L49:
            if (r3 == 0) goto L50
            java.util.List<com.bytedance.applog.sampling.AbsSamplingStrategy> r4 = r2.mSamplingStrategyList
            r4.add(r3)
        L50:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.applog.sampling.EventSampling.addSamplingStrategy(int, int, java.util.Set, java.util.Map, java.util.Map):void");
    }

    public boolean isHitSamplingDrop(AbsSamplingUser absSamplingUser, String str) {
        return isHitSamplingDropString((AbsSamplingUser) ZeusTransformUtils.wrapperContextForParams(absSamplingUser, AbsSamplingUser.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str, "");
    }

    public boolean isHitSamplingDropString(AbsSamplingUser absSamplingUser, String str, String str2) {
        AbsSamplingUser absSamplingUser2 = (AbsSamplingUser) ZeusTransformUtils.wrapperContextForParams(absSamplingUser, AbsSamplingUser.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Iterator<AbsSamplingStrategy> it = this.mSamplingStrategyList.iterator();
        while (it.hasNext()) {
            AbsSamplingStrategy absSamplingStrategy = (AbsSamplingStrategy) ZeusTransformUtils.preCheckCast(it.next(), AbsSamplingStrategy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (absSamplingStrategy.isEventMatchString(str, str2)) {
                return absSamplingStrategy.isHitSamplingDrop(absSamplingUser2);
            }
        }
        return false;
    }

    public boolean isHitSamplingDrop(AbsSamplingUser absSamplingUser, String str, JSONObject jSONObject) {
        AbsSamplingUser absSamplingUser2 = (AbsSamplingUser) ZeusTransformUtils.wrapperContextForParams(absSamplingUser, AbsSamplingUser.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Iterator<AbsSamplingStrategy> it = this.mSamplingStrategyList.iterator();
        while (it.hasNext()) {
            AbsSamplingStrategy absSamplingStrategy = (AbsSamplingStrategy) ZeusTransformUtils.preCheckCast(it.next(), AbsSamplingStrategy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (absSamplingStrategy.isEventMatch(str, jSONObject)) {
                return absSamplingStrategy.isHitSamplingDrop(absSamplingUser2);
            }
        }
        return false;
    }

    public boolean hasStrategy() {
        return !this.mSamplingStrategyList.isEmpty();
    }
}

package com.bytedance.applog.monitor;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public enum MonitorKey {
    monitor_default,
    event,
    event_v3,
    log_data,
    item_impression,
    launch,
    terminate,
    real_event,
    pack,
    database,
    register,
    active,
    config,
    ab_config,
    engine,
    log_send,
    migrate_old,
    f_cache_event,
    filtered_event,
    f_db_insert_event,
    f_to_pack_event,
    sampling_event,
    f_to_bytes_event,
    f_to_bytes_encrypt_event,
    large_event,
    f_expire_event,
    f_oom_event;

    public static MonitorKey valueOf(String str) {
        return (MonitorKey) ZeusTransformUtils.preCheckCast(Enum.valueOf(MonitorKey.class, str), MonitorKey.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}

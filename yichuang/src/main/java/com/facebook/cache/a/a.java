package com.facebook.cache.a;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.annotation.Nullable;

/* compiled from: CacheErrorLogger.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface a {
    void a(EnumC0114a enumC0114a, Class<?> cls, String str, @Nullable Throwable th);

    /* compiled from: CacheErrorLogger.java */
    /* renamed from: com.facebook.cache.a.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum EnumC0114a {
        READ_DECODE,
        READ_FILE,
        READ_FILE_NOT_FOUND,
        READ_INVALID_ENTRY,
        WRITE_ENCODE,
        WRITE_CREATE_TEMPFILE,
        WRITE_UPDATE_FILE_NOT_FOUND,
        WRITE_RENAME_FILE_TEMPFILE_NOT_FOUND,
        WRITE_RENAME_FILE_TEMPFILE_PARENT_NOT_FOUND,
        WRITE_RENAME_FILE_OTHER,
        WRITE_CREATE_DIR,
        WRITE_CALLBACK_ERROR,
        WRITE_INVALID_ENTRY,
        DELETE_FILE,
        EVICTION,
        GENERIC_IO,
        OTHER;

        public static EnumC0114a valueOf(String str) {
            return (EnumC0114a) ZeusTransformUtils.preCheckCast(Enum.valueOf(EnumC0114a.class, str), EnumC0114a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }
}

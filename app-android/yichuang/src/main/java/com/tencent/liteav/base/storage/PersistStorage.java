package com.tencent.liteav.base.storage;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import com.tencent.liteav.base.ContextUtils;
import com.tencent.liteav.base.annotations.CalledByNative;
import com.tencent.liteav.base.annotations.JNINamespace;
import java.util.Map;
import java.util.Set;

@JNINamespace("liteav")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public class PersistStorage {
    public static final String GLOBAL_DOMAIN = "com.liteav.storage.global";
    private final SharedPreferences.Editor mEditor;
    private final SharedPreferences mSharedPreferences;

    @CalledByNative
    @SuppressLint({"CommitPrefEdits"})
    public PersistStorage(String str) {
        SharedPreferences sharedPreferences = ContextUtils.getApplicationContext().getSharedPreferences(str, 0);
        this.mSharedPreferences = sharedPreferences;
        this.mEditor = sharedPreferences.edit();
    }

    @CalledByNative
    public static int integerToBase(Integer num) {
        return num.intValue();
    }

    @CalledByNative
    public static long longToBase(Long l) {
        return l.longValue();
    }

    @CalledByNative
    public void clear(String str) {
        this.mEditor.remove(str);
    }

    @CalledByNative
    public void commit() {
        this.mEditor.commit();
    }

    @CalledByNative
    public String[] getAllKeys() {
        Map<String, ?> all = this.mSharedPreferences.getAll();
        if (all == null || all.isEmpty()) {
            return new String[0];
        }
        Set<String> keySet = all.keySet();
        return (String[]) keySet.toArray(new String[keySet.size()]);
    }

    @CalledByNative
    public Integer getInt(String str) {
        if (!this.mSharedPreferences.contains(str)) {
            return null;
        }
        try {
            return Integer.valueOf(this.mSharedPreferences.getInt(str, -1));
        } catch (ClassCastException unused) {
            return null;
        }
    }

    @CalledByNative
    public Long getLong(String str) {
        if (!this.mSharedPreferences.contains(str)) {
            return null;
        }
        try {
            return Long.valueOf(this.mSharedPreferences.getLong(str, -1L));
        } catch (ClassCastException unused) {
            return null;
        }
    }

    @CalledByNative
    public String getString(String str) {
        if (!this.mSharedPreferences.contains(str)) {
            return null;
        }
        try {
            return this.mSharedPreferences.getString(str, null);
        } catch (ClassCastException unused) {
            return null;
        }
    }

    @CalledByNative
    public void put(String str, int i) {
        this.mEditor.putInt(str, i);
    }

    @CalledByNative
    public void put(String str, long j) {
        this.mEditor.putLong(str, j);
    }

    @CalledByNative
    public void put(String str, String str2) {
        this.mEditor.putString(str, str2);
    }
}

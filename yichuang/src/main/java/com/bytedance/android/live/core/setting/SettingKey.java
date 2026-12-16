package com.bytedance.android.live.core.setting;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Type;
import java.util.concurrent.TimeUnit;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class SettingKey<T> {
    private final T debugValue;
    private final T defaultValue;
    private final String description;
    private boolean isOnlyRemote;
    private final String name;
    private final String[] option;
    private final boolean sticky;
    private final Type type;
    private T value;

    @Deprecated
    public SettingKey(String str, T t) {
        this(str, t, "");
    }

    @Deprecated
    public SettingKey(String str, T t, String str2) {
        this(str, str2, t, t);
    }

    public SettingKey(String str, Class<T> cls, String str2, boolean z) {
        this.isOnlyRemote = false;
        this.name = str;
        this.description = str2;
        this.isOnlyRemote = z;
        this.type = cls;
        this.defaultValue = null;
        this.debugValue = null;
        this.option = null;
        this.sticky = false;
    }

    public SettingKey(String str, String str2, T t, Type type, boolean z, boolean z2) {
        Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite");
        this.isOnlyRemote = false;
        this.name = str;
        this.description = str2;
        this.isOnlyRemote = z;
        this.type = type2;
        this.defaultValue = t;
        this.debugValue = null;
        this.option = null;
        this.sticky = z2;
    }

    public SettingKey(String str, String str2, T t, T t2) {
        this(str, t.getClass(), str2, t, t2, false, null);
    }

    public SettingKey(String str, String str2, T t, T t2, boolean z) {
        this(str, t.getClass(), str2, t, t2, z, null);
    }

    @Deprecated
    public SettingKey(String str, T t, String str2, String... strArr) {
        this(str, str2, t, t, strArr);
    }

    public SettingKey(String str, String str2, T t, T t2, String... strArr) {
        this(str, t.getClass(), str2, t, t2, false, strArr);
    }

    public SettingKey(String str, String str2, T t, T t2, boolean z, String... strArr) {
        this(str, t.getClass(), str2, t, t2, z, strArr);
    }

    @Deprecated
    public SettingKey(String str, Class<T> cls) {
        this(str, (Class) cls, "");
    }

    @Deprecated
    public SettingKey(String str, Class<T> cls, String str2) {
        this(str, cls, str2, (Object) null, (Object) null);
    }

    public SettingKey(String str, Class<T> cls, String str2, T t, T t2) {
        this(str, cls, str2, t, t2, false, null);
    }

    public SettingKey(String str, Class<T> cls, String str2, T t, T t2, boolean z) {
        this(str, cls, str2, t, t2, z, null);
    }

    private SettingKey(String str, Class<T> cls, String str2, T t, T t2, boolean z, String[] strArr) {
        this.isOnlyRemote = false;
        this.name = str;
        this.description = str2;
        this.defaultValue = t;
        this.debugValue = t2;
        this.type = cls;
        this.option = strArr;
        this.sticky = z;
    }

    public SettingKey(String str, Type type, T t) {
        Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite");
        this.isOnlyRemote = false;
        this.name = str;
        this.defaultValue = t;
        this.debugValue = t;
        this.type = type2;
        this.description = null;
        this.option = null;
        this.sticky = false;
    }

    public String getName() {
        return this.name;
    }

    public String getDescription() {
        return this.description;
    }

    public String[] getOption() {
        return this.option;
    }

    public T getDefaultValue() {
        return this.defaultValue;
    }

    public T getDebugValue() {
        return this.debugValue;
    }

    public Type getType() {
        return this.type;
    }

    public boolean isSticky() {
        return this.sticky;
    }

    public boolean isOnlyRemote() {
        return this.isOnlyRemote;
    }

    public T getValue() {
        return getSpValue();
    }

    public T getSpValue() {
        if (n.f3581a == null) {
            T t = (T) n.a("key_ttlive_sdk_setting", this.name, this.type, this.defaultValue, this.value, this.sticky, this.isOnlyRemote);
            this.value = t;
            return t;
        }
        return getWarlockSpValue();
    }

    private T getWarlockSpValue() {
        long nanoTime = System.nanoTime();
        if (n.b()) {
            return this.debugValue;
        }
        this.value = (T) n.a("key_ttlive_sdk_setting", this.name, this.type, this.defaultValue, this.value, this.sticky, this.isOnlyRemote);
        long convert = TimeUnit.MICROSECONDS.convert(System.nanoTime() - nanoTime, TimeUnit.NANOSECONDS);
        if (LiveSettingOldContext.b()) {
            n.f3581a.a(this.name, convert, this.type, this.value);
        }
        return this.value;
    }
}

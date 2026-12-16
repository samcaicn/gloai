package com.bytedance.android.livesdkapi.depend.prefs;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class Property<T> {
    static final String LIVE_SP_KEY = "tt_live_sdk";
    private T defaultValue;
    private String name;
    private String spName;
    private Class<T> type;

    public Property(String str, T t) {
        this(LIVE_SP_KEY, str, t.getClass(), t);
    }

    public Property(String str, String str2, T t) {
        this(str, str2, t.getClass(), t);
    }

    public Property(String str, Class<T> cls) {
        this(LIVE_SP_KEY, str, cls, null);
    }

    public Property(String str, String str2, Class<T> cls) {
        this(str, str2, cls, null);
    }

    private Property(String str, String str2, Class<T> cls, T t) {
        this.spName = str;
        this.name = str2;
        this.defaultValue = t;
        this.type = cls;
        if (t == null) {
            if (cls == Integer.class || cls == Short.class) {
                this.defaultValue = (T) 0;
                return;
            }
            if (cls == Long.class) {
                this.defaultValue = (T) 0L;
                return;
            }
            if (cls == Double.class) {
                this.defaultValue = (T) Double.valueOf(0.0d);
            } else if (cls == Float.class) {
                this.defaultValue = (T) Float.valueOf(0.0f);
            } else if (cls == Boolean.class) {
                this.defaultValue = (T) false;
            }
        }
    }

    public String getName() {
        return this.name;
    }

    public T getDefaultValue() {
        return this.defaultValue;
    }

    public Class<T> getType() {
        return this.type;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String getSpName() {
        return this.spName;
    }

    public T getValue() {
        return (T) PropertyCache.getValue(this);
    }

    public void setValue(T t) {
        PropertyCache.setValue(this, t);
    }
}

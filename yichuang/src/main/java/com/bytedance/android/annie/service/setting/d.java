package com.bytedance.android.annie.service.setting;

import java.lang.reflect.Type;

/* compiled from: AnnieSettingKey.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class d<T> {

    /* renamed from: a, reason: collision with root package name */
    private final String f1887a;

    /* renamed from: b, reason: collision with root package name */
    private final String f1888b;

    /* renamed from: c, reason: collision with root package name */
    private T f1889c;
    private final T d;
    private final Type e;
    private final String f;

    public d(String str, T t) {
        this(str, "", t);
    }

    public d(String str, String str2, T t) {
        this(str, t.getClass(), str2, t);
    }

    private d(String str, Class<T> cls, String str2, T t) {
        this.f = "annie_setting_from_server_key";
        this.f1887a = str;
        this.f1888b = str2;
        this.d = t;
        this.e = cls;
    }

    public Type getType() {
        return this.e;
    }

    public T a() {
        T t = (T) c.a("annie_setting_from_server_key", this.f1887a, this.e, this.d);
        this.f1889c = t;
        return t == null ? this.d : t;
    }
}

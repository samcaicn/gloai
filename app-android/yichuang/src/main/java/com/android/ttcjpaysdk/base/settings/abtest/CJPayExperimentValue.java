package com.android.ttcjpaysdk.base.settings.abtest;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;

/* compiled from: CJPayExperimentValue.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B%\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0002\u0010\bB+\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0010\t\u001a\u00028\u0000\u0012\u0006\u0010\n\u001a\u00028\u0000¢\u0006\u0002\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0004HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006HÆ\u0003J\u000e\u0010\u0016\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\rJ\u000e\u0010\u0017\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\rJB\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\b\b\u0002\u0010\t\u001a\u00028\u00002\b\b\u0002\u0010\n\u001a\u00028\u0000HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0004HÖ\u0001J\u0015\u0010 \u001a\u00028\u00002\b\b\u0002\u0010!\u001a\u00020\u001b¢\u0006\u0002\u0010\"R\u0013\u0010\t\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0013\u0010\n\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006#"}, d2 = {"Lcom/android/ttcjpaysdk/base/settings/abtest/CJPayExperimentValue;", "T", "", "key", "", "type", "Ljava/lang/Class;", "defaultValue", "(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;)V", "defaultValue1", "defaultValue2", "(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;Ljava/lang/Object;)V", "getDefaultValue1", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getDefaultValue2", "getKey", "()Ljava/lang/String;", "getType", "()Ljava/lang/Class;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;Ljava/lang/Object;)Lcom/android/ttcjpaysdk/base/settings/abtest/CJPayExperimentValue;", "equals", "", "other", "hashCode", "", "toString", "value", "isExposure", "(Z)Ljava/lang/Object;", "base-settings_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final /* data */ class CJPayExperimentValue<T> {
    private final T defaultValue1;
    private final T defaultValue2;
    private final String key;
    private final Class<T> type;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CJPayExperimentValue copy$default(CJPayExperimentValue cJPayExperimentValue, String str, Class cls, Object obj, Object obj2, int i, Object obj3) {
        if ((i & 1) != 0) {
            str = cJPayExperimentValue.key;
        }
        if ((i & 2) != 0) {
            cls = cJPayExperimentValue.type;
        }
        if ((i & 4) != 0) {
            obj = cJPayExperimentValue.defaultValue1;
        }
        if ((i & 8) != 0) {
            obj2 = cJPayExperimentValue.defaultValue2;
        }
        return cJPayExperimentValue.copy(str, cls, obj, obj2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    public final Class<T> component2() {
        return this.type;
    }

    public final T component3() {
        return this.defaultValue1;
    }

    public final T component4() {
        return this.defaultValue2;
    }

    public final CJPayExperimentValue<T> copy(String key, Class<T> type, T defaultValue1, T defaultValue2) {
        l.d(key, "key");
        l.d(type, "type");
        return new CJPayExperimentValue<>(key, type, defaultValue1, defaultValue2);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, CJPayExperimentValue.class)) {
            return false;
        }
        CJPayExperimentValue cJPayExperimentValue = (CJPayExperimentValue) ZeusTransformUtils.preCheckCast(other, CJPayExperimentValue.class, "com.byted.broadcast.lite");
        return l.a(this.key, cJPayExperimentValue.key) && l.a(this.type, cJPayExperimentValue.type) && l.a(this.defaultValue1, cJPayExperimentValue.defaultValue1) && l.a(this.defaultValue2, cJPayExperimentValue.defaultValue2);
    }

    public int hashCode() {
        String str = this.key;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        Class<T> cls = this.type;
        int hashCode2 = (hashCode + (cls != null ? cls.hashCode() : 0)) * 31;
        T t = this.defaultValue1;
        int hashCode3 = (hashCode2 + (t != null ? t.hashCode() : 0)) * 31;
        T t2 = this.defaultValue2;
        return hashCode3 + (t2 != null ? t2.hashCode() : 0);
    }

    public String toString() {
        return "CJPayExperimentValue(key=" + this.key + ", type=" + this.type + ", defaultValue1=" + this.defaultValue1 + ", defaultValue2=" + this.defaultValue2 + ")";
    }

    public CJPayExperimentValue(String str, Class<T> cls, T t, T t2) {
        l.d(str, "key");
        l.d(cls, "type");
        this.key = str;
        this.type = cls;
        this.defaultValue1 = t;
        this.defaultValue2 = t2;
    }

    public final String getKey() {
        return this.key;
    }

    public final Class<T> getType() {
        return this.type;
    }

    public final T getDefaultValue1() {
        return this.defaultValue1;
    }

    public final T getDefaultValue2() {
        return this.defaultValue2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CJPayExperimentValue(String str, Class<T> cls, T t) {
        this(str, cls, CJPayABExperimentUtils.INSTANCE.getABValueFromSettings(str, cls, t), CJPayABExperimentUtils.INSTANCE.getABValueFromSettings(str, cls, t));
        l.d(str, "key");
        l.d(cls, "type");
    }

    public static /* synthetic */ Object value$default(CJPayExperimentValue cJPayExperimentValue, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return cJPayExperimentValue.value(z);
    }

    public final T value(boolean isExposure) {
        T t = (T) CJPayABExperimentKt.tryGetWithNoClassDefCatch((Function0) ZeusTransformUtils.preCheckCast(new CJPayExperimentValue$value$1(this, isExposure), Function0.class, "com.byted.broadcast.lite"));
        return t != null ? t : this.defaultValue2;
    }
}

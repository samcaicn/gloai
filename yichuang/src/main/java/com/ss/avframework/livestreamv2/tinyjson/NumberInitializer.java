package com.ss.avframework.livestreamv2.tinyjson;

import kotlin.Metadata;

/* compiled from: definition.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u00048\u0006X\u0087D¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u00078\u0006X\u0087D¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R \u0010\n\u001a\u00020\u000b*\u0004\u0018\u00010\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000eR \u0010\n\u001a\u00020\u000b*\u0004\u0018\u00010\u00078FX\u0087\u0004¢\u0006\f\u0012\u0004\b\f\u0010\u000f\u001a\u0004\b\n\u0010\u0010R \u0010\n\u001a\u00020\u000b*\u0004\u0018\u00010\t8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\f\u0010\u0011\u001a\u0004\b\n\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/ss/avframework/livestreamv2/tinyjson/NumberInitializer;", "", "()V", "EPSILON", "", "UNDEFINED_DOUBLE_VALUE", "UNDEFINED_FLOAT_VALUE", "", "UNDEFINED_INT_VALUE", "", "isDefined", "", "isDefined$annotations", "(Ljava/lang/Double;)V", "(Ljava/lang/Double;)Z", "(Ljava/lang/Float;)V", "(Ljava/lang/Float;)Z", "(Ljava/lang/Integer;)V", "(Ljava/lang/Integer;)Z", "velive_release"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.ss.avframework.livestreamv2.tinyjson.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class NumberInitializer {
    public static final NumberInitializer c = new NumberInitializer();
    public static final float a = Float.MAX_VALUE;
    public static final double b = Double.MAX_VALUE;

    private NumberInitializer() {
    }

    public static final boolean a(Double d2) {
        return d2 != null && Math.abs(d2.doubleValue() - b) > 1.0E-6d;
    }

    public static final boolean a(Integer num) {
        return num == null || num.intValue() != Integer.MAX_VALUE;
    }
}

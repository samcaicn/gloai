package com.android.ttcjpaysdk.base.service.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.FIELD})
@Retention(RetentionPolicy.CLASS)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public @interface CJPayAutoWired {
    boolean autoKeep() default false;

    boolean autoWired() default true;

    String defaultValue() default "";

    String value() default "";
}

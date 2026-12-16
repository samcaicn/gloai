package android.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.FIELD})
@Retention(RetentionPolicy.SOURCE)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public @interface BroadcastBehavior {
    boolean explicitOnly() default false;

    boolean includeBackground() default false;

    boolean protectedBroadcast() default false;

    boolean registeredOnly() default false;
}

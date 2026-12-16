package java.lang.invoke;

import java.lang.reflect.Field;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
final class StaticFieldVarHandle extends FieldVarHandle {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final Class declaringClass;

    private StaticFieldVarHandle(Field staticField) {
        super(staticField);
        this.declaringClass = staticField.getDeclaringClass();
    }

    static StaticFieldVarHandle create(Field staticField) {
        return new StaticFieldVarHandle(staticField);
    }
}

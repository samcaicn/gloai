package java.lang.invoke;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
class FieldVarHandle extends VarHandle {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final long artField;

    private FieldVarHandle(Field field, Class<?> coordinateType0) {
        super(field.getType(), Modifier.isFinal(field.getModifiers()), coordinateType0);
        this.artField = field.getArtField();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public FieldVarHandle(Field field) {
        super(field.getType(), Modifier.isFinal(field.getModifiers()));
        this.artField = field.getArtField();
    }

    static FieldVarHandle create(Field field) {
        return new FieldVarHandle(field, field.getDeclaringClass());
    }
}

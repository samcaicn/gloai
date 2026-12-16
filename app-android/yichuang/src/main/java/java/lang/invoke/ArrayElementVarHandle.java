package java.lang.invoke;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
final class ArrayElementVarHandle extends VarHandle {
    private ArrayElementVarHandle(Class<?> arrayClass) {
        super(arrayClass.getComponentType(), arrayClass, false, arrayClass, Integer.TYPE);
    }

    static ArrayElementVarHandle create(Class<?> arrayClass) {
        return new ArrayElementVarHandle(arrayClass);
    }
}

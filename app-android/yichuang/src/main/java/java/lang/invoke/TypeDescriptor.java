package java.lang.invoke;

import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public interface TypeDescriptor {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public interface OfField<F extends OfField<F>> extends TypeDescriptor {
        F arrayType();

        F componentType();

        boolean isArray();

        boolean isPrimitive();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public interface OfMethod<F extends OfField<F>, M extends OfMethod<F, M>> extends TypeDescriptor {
        M changeParameterType(int i, F f);

        M changeReturnType(F f);

        M dropParameterTypes(int i, int i2);

        M insertParameterTypes(int i, F... fArr);

        F[] parameterArray();

        int parameterCount();

        List<F> parameterList();

        F parameterType(int i);

        F returnType();
    }

    String descriptorString();
}

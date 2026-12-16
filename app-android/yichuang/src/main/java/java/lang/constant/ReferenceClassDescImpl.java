package java.lang.constant;

import java.lang.invoke.MethodHandles;
import java.util.Objects;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public final class ReferenceClassDescImpl implements ClassDesc {
    private final String descriptor;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ReferenceClassDescImpl(String descriptor) {
        Objects.requireNonNull(descriptor);
        int len = ConstantUtils.skipOverFieldSignature(descriptor, 0, descriptor.length(), false);
        if (len == 0 || len == 1 || len != descriptor.length()) {
            throw new IllegalArgumentException(String.format("not a valid reference type descriptor: %s", descriptor));
        }
        this.descriptor = descriptor;
    }

    @Override // java.lang.constant.ClassDesc, java.lang.invoke.TypeDescriptor
    public String descriptorString() {
        return this.descriptor;
    }

    @Override // java.lang.constant.ConstantDesc
    public Class<?> resolveConstantDesc(MethodHandles.Lookup lookup) throws ReflectiveOperationException {
        ClassDesc c = this;
        int depth = ConstantUtils.arrayDepth(descriptorString());
        for (int i = 0; i < depth; i++) {
            c = c.componentType();
        }
        if (c.isPrimitive()) {
            return lookup.findClass(descriptorString());
        }
        Class<?> clazz = lookup.findClass(ConstantUtils.internalToBinary(ConstantUtils.dropFirstAndLastChar(c.descriptorString())));
        for (int i2 = 0; i2 < depth; i2++) {
            clazz = clazz.arrayType();
        }
        return clazz;
    }

    @Override // java.lang.constant.ClassDesc
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        ClassDesc constant = (ClassDesc) o;
        return this.descriptor.equals(constant.descriptorString());
    }

    public int hashCode() {
        return this.descriptor.hashCode();
    }

    public String toString() {
        return String.format("ClassDesc[%s]", displayName());
    }
}

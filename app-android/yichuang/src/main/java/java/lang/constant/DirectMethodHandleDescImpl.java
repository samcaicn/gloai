package java.lang.constant;

import java.lang.constant.DirectMethodHandleDesc;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.util.Objects;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public final class DirectMethodHandleDescImpl implements DirectMethodHandleDesc {
    private final MethodTypeDesc invocationType;
    private final DirectMethodHandleDesc.Kind kind;
    private final String name;
    private final ClassDesc owner;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DirectMethodHandleDescImpl(DirectMethodHandleDesc.Kind kind, ClassDesc owner, String name, MethodTypeDesc type) {
        name = kind == DirectMethodHandleDesc.Kind.CONSTRUCTOR ? "<init>" : name;
        Objects.requireNonNull(kind);
        ConstantUtils.validateClassOrInterface((ClassDesc) Objects.requireNonNull(owner));
        ConstantUtils.validateMemberName((String) Objects.requireNonNull(name), true);
        Objects.requireNonNull(type);
        switch (kind) {
            case CONSTRUCTOR:
                validateConstructor(type);
                break;
            case GETTER:
                validateFieldType(type, false, true);
                break;
            case SETTER:
                validateFieldType(type, true, true);
                break;
            case STATIC_GETTER:
                validateFieldType(type, false, false);
                break;
            case STATIC_SETTER:
                validateFieldType(type, true, false);
                break;
        }
        this.kind = kind;
        this.owner = owner;
        this.name = name;
        if (!kind.isVirtualMethod()) {
            if (kind == DirectMethodHandleDesc.Kind.CONSTRUCTOR) {
                this.invocationType = type.changeReturnType(owner);
                return;
            } else {
                this.invocationType = type;
                return;
            }
        }
        this.invocationType = type.insertParameterTypes(0, owner);
    }

    private static void validateFieldType(MethodTypeDesc methodTypeDesc, boolean z, boolean z2) {
        boolean equals = methodTypeDesc.returnType().descriptorString().equals("V");
        int i = (z ? 1 : 0) + (z2 ? 1 : 0);
        if (equals != z || methodTypeDesc.parameterCount() != i || (z2 && methodTypeDesc.parameterType(0).isPrimitive())) {
            String str = String.EMPTY;
            String str2 = z2 ? "R" : String.EMPTY;
            if (z) {
                str = "T";
            }
            throw new IllegalArgumentException(String.format("Expected type of %s for getter, found %s", String.format("(%s%s)%s", str2, str, z ? "V" : "T"), methodTypeDesc));
        }
    }

    private static void validateConstructor(MethodTypeDesc type) {
        if (!type.returnType().descriptorString().equals("V")) {
            throw new IllegalArgumentException(String.format("Expected type of (T*)V for constructor, found %s", type));
        }
    }

    @Override // java.lang.constant.DirectMethodHandleDesc
    public DirectMethodHandleDesc.Kind kind() {
        return this.kind;
    }

    @Override // java.lang.constant.DirectMethodHandleDesc
    public int refKind() {
        return this.kind.refKind;
    }

    @Override // java.lang.constant.DirectMethodHandleDesc
    public boolean isOwnerInterface() {
        return this.kind.isInterface;
    }

    @Override // java.lang.constant.DirectMethodHandleDesc
    public ClassDesc owner() {
        return this.owner;
    }

    @Override // java.lang.constant.DirectMethodHandleDesc
    public String methodName() {
        return this.name;
    }

    @Override // java.lang.constant.MethodHandleDesc
    public MethodTypeDesc invocationType() {
        return this.invocationType;
    }

    @Override // java.lang.constant.DirectMethodHandleDesc
    public String lookupDescriptor() {
        switch (this.kind) {
            case CONSTRUCTOR:
                return this.invocationType.changeReturnType(ConstantDescs.CD_void).descriptorString();
            case GETTER:
            case STATIC_GETTER:
                return this.invocationType.returnType().descriptorString();
            case SETTER:
                return this.invocationType.parameterType(1).descriptorString();
            case STATIC_SETTER:
                return this.invocationType.parameterType(0).descriptorString();
            case VIRTUAL:
            case SPECIAL:
            case INTERFACE_VIRTUAL:
            case INTERFACE_SPECIAL:
                return this.invocationType.dropParameterTypes(0, 1).descriptorString();
            case STATIC:
            case INTERFACE_STATIC:
                return this.invocationType.descriptorString();
            default:
                throw new IllegalStateException(this.kind.toString());
        }
    }

    @Override // java.lang.constant.ConstantDesc
    public MethodHandle resolveConstantDesc(MethodHandles.Lookup lookup) throws ReflectiveOperationException {
        Class<?> resolvedOwner = (Class) this.owner.resolveConstantDesc(lookup);
        MethodType invocationType = (MethodType) invocationType().resolveConstantDesc(lookup);
        switch (this.kind) {
            case CONSTRUCTOR:
                return lookup.findConstructor(resolvedOwner, invocationType.changeReturnType((Class<?>) Void.TYPE));
            case GETTER:
                return lookup.findGetter(resolvedOwner, this.name, invocationType.returnType());
            case SETTER:
                return lookup.findSetter(resolvedOwner, this.name, invocationType.parameterType(1));
            case STATIC_GETTER:
                return lookup.findStaticGetter(resolvedOwner, this.name, invocationType.returnType());
            case STATIC_SETTER:
                return lookup.findStaticSetter(resolvedOwner, this.name, invocationType.parameterType(0));
            case VIRTUAL:
            case INTERFACE_VIRTUAL:
                return lookup.findVirtual(resolvedOwner, this.name, invocationType.dropParameterTypes(0, 1));
            case SPECIAL:
            case INTERFACE_SPECIAL:
                return lookup.findSpecial(resolvedOwner, this.name, invocationType.dropParameterTypes(0, 1), lookup.lookupClass());
            case STATIC:
            case INTERFACE_STATIC:
                return lookup.findStatic(resolvedOwner, this.name, invocationType);
            default:
                throw new IllegalStateException(this.kind.name());
        }
    }

    @Override // java.lang.constant.MethodHandleDesc
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        DirectMethodHandleDescImpl desc = (DirectMethodHandleDescImpl) o;
        if (this.kind == desc.kind && Objects.equals(this.owner, desc.owner) && Objects.equals(this.name, desc.name) && Objects.equals(this.invocationType, desc.invocationType)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.kind, this.owner, this.name, this.invocationType);
    }

    public String toString() {
        return String.format("MethodHandleDesc[%s/%s::%s%s]", this.kind, this.owner.displayName(), this.name, this.invocationType.displayDescriptor());
    }
}

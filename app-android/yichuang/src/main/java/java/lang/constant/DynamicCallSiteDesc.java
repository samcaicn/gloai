package java.lang.constant;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.util.Arrays;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class DynamicCallSiteDesc {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final ConstantDesc[] bootstrapArgs;
    private final DirectMethodHandleDesc bootstrapMethod;
    private final String invocationName;
    private final MethodTypeDesc invocationType;

    private DynamicCallSiteDesc(DirectMethodHandleDesc bootstrapMethod, String invocationName, MethodTypeDesc invocationType, ConstantDesc[] bootstrapArgs) {
        this.invocationName = ConstantUtils.validateMemberName((String) Objects.requireNonNull(invocationName), true);
        this.invocationType = (MethodTypeDesc) Objects.requireNonNull(invocationType);
        this.bootstrapMethod = (DirectMethodHandleDesc) Objects.requireNonNull(bootstrapMethod);
        this.bootstrapArgs = (ConstantDesc[]) Objects.requireNonNull((ConstantDesc[]) bootstrapArgs.clone());
        for (int i = 0; i < this.bootstrapArgs.length; i++) {
            Objects.requireNonNull(this.bootstrapArgs[i]);
        }
        int i2 = invocationName.length();
        if (i2 == 0) {
            throw new IllegalArgumentException("Illegal invocation name: " + invocationName);
        }
    }

    public static DynamicCallSiteDesc of(DirectMethodHandleDesc bootstrapMethod, String invocationName, MethodTypeDesc invocationType, ConstantDesc... bootstrapArgs) {
        return new DynamicCallSiteDesc(bootstrapMethod, invocationName, invocationType, bootstrapArgs);
    }

    public static DynamicCallSiteDesc of(DirectMethodHandleDesc bootstrapMethod, String invocationName, MethodTypeDesc invocationType) {
        return new DynamicCallSiteDesc(bootstrapMethod, invocationName, invocationType, ConstantUtils.EMPTY_CONSTANTDESC);
    }

    public static DynamicCallSiteDesc of(DirectMethodHandleDesc bootstrapMethod, MethodTypeDesc invocationType) {
        return of(bootstrapMethod, "_", invocationType);
    }

    public DynamicCallSiteDesc withArgs(ConstantDesc... bootstrapArgs) {
        return new DynamicCallSiteDesc(this.bootstrapMethod, this.invocationName, this.invocationType, bootstrapArgs);
    }

    public DynamicCallSiteDesc withNameAndType(String invocationName, MethodTypeDesc invocationType) {
        return new DynamicCallSiteDesc(this.bootstrapMethod, invocationName, invocationType, this.bootstrapArgs);
    }

    public String invocationName() {
        return this.invocationName;
    }

    public MethodTypeDesc invocationType() {
        return this.invocationType;
    }

    public MethodHandleDesc bootstrapMethod() {
        return this.bootstrapMethod;
    }

    public ConstantDesc[] bootstrapArgs() {
        return (ConstantDesc[]) this.bootstrapArgs.clone();
    }

    public CallSite resolveCallSiteDesc(MethodHandles.Lookup lookup) throws Throwable {
        MethodHandle bsm = (MethodHandle) this.bootstrapMethod.resolveConstantDesc(lookup);
        Object[] args = new Object[this.bootstrapArgs.length + 3];
        args[0] = lookup;
        args[1] = this.invocationName;
        args[2] = this.invocationType.resolveConstantDesc(lookup);
        System.arraycopy(this.bootstrapArgs, 0, args, 3, this.bootstrapArgs.length);
        return (CallSite) bsm.invokeWithArguments(args);
    }

    public final boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        DynamicCallSiteDesc specifier = (DynamicCallSiteDesc) o;
        if (Objects.equals(this.bootstrapMethod, specifier.bootstrapMethod) && Arrays.equals(this.bootstrapArgs, specifier.bootstrapArgs) && Objects.equals(this.invocationName, specifier.invocationName) && Objects.equals(this.invocationType, specifier.invocationType)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int result = Objects.hash(this.bootstrapMethod, this.invocationName, this.invocationType);
        return (result * 31) + Arrays.hashCode(this.bootstrapArgs);
    }

    public String toString() {
        return String.format("DynamicCallSiteDesc[%s::%s(%s%s):%s]", this.bootstrapMethod.owner().displayName(), this.bootstrapMethod.methodName(), this.invocationName.equals("_") ? String.EMPTY : this.invocationName + "/", Stream.of((Object[]) this.bootstrapArgs).map(new Function() { // from class: java.lang.constant.DynamicCallSiteDesc$$ExternalSyntheticLambda0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                String obj2;
                obj2 = ((ConstantDesc) obj).toString();
                return obj2;
            }
        }).collect(Collectors.joining(",")), this.invocationType.displayDescriptor());
    }
}

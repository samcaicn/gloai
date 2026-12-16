package io.reactivex.exceptions;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.internal.util.ExceptionHelper;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class Exceptions {
    private Exceptions() {
        throw new IllegalStateException("No instances!");
    }

    public static RuntimeException propagate(Throwable th) {
        throw ExceptionHelper.wrapOrThrow(th);
    }

    public static void throwIfFatal(Throwable th) {
        if (ZeusTransformUtils.instanceOf(th, VirtualMachineError.class)) {
            throw ((VirtualMachineError) ZeusTransformUtils.preCheckCast(th, VirtualMachineError.class, "com.byted.broadcast.lite"));
        }
        if (ZeusTransformUtils.instanceOf(th, ThreadDeath.class)) {
            throw ((ThreadDeath) ZeusTransformUtils.preCheckCast(th, ThreadDeath.class, "com.byted.broadcast.lite"));
        }
        if (ZeusTransformUtils.instanceOf(th, LinkageError.class)) {
            throw ((LinkageError) ZeusTransformUtils.preCheckCast(th, LinkageError.class, "com.byted.broadcast.lite"));
        }
    }
}

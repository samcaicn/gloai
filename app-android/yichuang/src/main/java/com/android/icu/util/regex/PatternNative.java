package com.android.icu.util.regex;

import dalvik.annotation.optimization.ReachabilitySensitive;
import libcore.util.NativeAllocationRegistry;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class PatternNative {
    private static final NativeAllocationRegistry REGISTRY = NativeAllocationRegistry.createMalloced(PatternNative.class.getClassLoader(), getNativeFinalizer());

    @ReachabilitySensitive
    private final long address;

    private static native long compileImpl(String str, int i);

    private static native int getMatchedGroupIndexImpl(long j, String str);

    private static native long getNativeFinalizer();

    private static native long openMatcherImpl(long j);

    public static PatternNative create(String pattern, int flags) {
        return new PatternNative(pattern, flags);
    }

    private PatternNative(String pattern, int flags) {
        this.address = compileImpl(pattern, flags);
        REGISTRY.registerNativeAllocation(this, this.address);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getMatchedGroupIndex(String groupName) {
        return getMatchedGroupIndexImpl(this.address, groupName);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long openMatcher() {
        return openMatcherImpl(this.address);
    }
}

package com.android.icu.util.regex;

import dalvik.annotation.optimization.ReachabilitySensitive;
import libcore.util.NativeAllocationRegistry;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class MatcherNative {
    private static final NativeAllocationRegistry REGISTRY = NativeAllocationRegistry.createMalloced(MatcherNative.class.getClassLoader(), getNativeFinalizer());

    @ReachabilitySensitive
    private final long address;
    private final PatternNative nativePattern;

    private static native boolean findImpl(long j, int i, int[] iArr);

    private static native boolean findNextImpl(long j, int[] iArr);

    private static native long getNativeFinalizer();

    private static native int groupCountImpl(long j);

    private static native boolean hitEndImpl(long j);

    private static native boolean lookingAtImpl(long j, int[] iArr);

    private static native boolean matchesImpl(long j, int[] iArr);

    private static native boolean requireEndImpl(long j);

    private static native void setInputImpl(long j, String str, int i, int i2);

    private static native void useAnchoringBoundsImpl(long j, boolean z);

    private static native void useTransparentBoundsImpl(long j, boolean z);

    public static MatcherNative create(PatternNative pattern) {
        return new MatcherNative(pattern);
    }

    private MatcherNative(PatternNative pattern) {
        this.nativePattern = pattern;
        this.address = pattern.openMatcher();
        REGISTRY.registerNativeAllocation(this, this.address);
    }

    public int getMatchedGroupIndex(String groupName) {
        return this.nativePattern.getMatchedGroupIndex(groupName);
    }

    public boolean find(int startIndex, int[] offsets) {
        return findImpl(this.address, startIndex, offsets);
    }

    public boolean findNext(int[] offsets) {
        return findNextImpl(this.address, offsets);
    }

    public int groupCount() {
        return groupCountImpl(this.address);
    }

    public boolean hitEnd() {
        return hitEndImpl(this.address);
    }

    public boolean lookingAt(int[] offsets) {
        return lookingAtImpl(this.address, offsets);
    }

    public boolean matches(int[] offsets) {
        return matchesImpl(this.address, offsets);
    }

    public boolean requireEnd() {
        return requireEndImpl(this.address);
    }

    public void setInput(String input, int start, int end) {
        setInputImpl(this.address, input, start, end);
    }

    public void useAnchoringBounds(boolean value) {
        useAnchoringBoundsImpl(this.address, value);
    }

    public void useTransparentBounds(boolean value) {
        useTransparentBoundsImpl(this.address, value);
    }
}

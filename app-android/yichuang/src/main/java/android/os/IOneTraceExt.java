package android.os;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public interface IOneTraceExt {
    public static final long TRACE_TAG_BINDER = 8589934592L;
    public static final long TRACE_TAG_LOOPER = 4294967296L;
    public static final long TRACE_TAG_UAF = 17179869184L;
    public static final long TRACE_TAG_VIP_BINDER = 34359738368L;

    default boolean isEnable(long traceTag) {
        return false;
    }

    default void setActiveState(boolean isActive) {
    }

    default void begin(long traceTag, String methodName) {
    }

    default void end(long traceTag) {
    }

    default void beginAsync(long traceTag, String methodName, int cookie) {
    }

    default void endAsync(long traceTag, String methodName, int cookie) {
    }

    default String matchDescriptor(String descriptor) {
        return descriptor;
    }
}

package android.os;

import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class BinderExtImpl implements IBinderExt {
    private static final AtomicInteger COOKIE_PRODUCER = new AtomicInteger(0);
    private final Binder mBinderObj;
    private String mCachedDescriptor;
    private final VipTrace mVipTrace;

    public BinderExtImpl(Object base) {
        this.mBinderObj = (Binder) base;
        this.mVipTrace = new VipTrace(this.mBinderObj);
    }

    public int onTransactStart(int code, int flags) {
        return onTransactStart(code, flags, false);
    }

    public int onTransactStart(int code, int flags, boolean isRpc) {
        int cookie = COOKIE_PRODUCER.incrementAndGet();
        if (this.mCachedDescriptor == null) {
            this.mCachedDescriptor = this.mBinderObj.getInterfaceDescriptor();
        }
        OneTraceUtils.onStart(this.mCachedDescriptor, code, flags, isRpc);
        this.mVipTrace.onCallStart(this.mCachedDescriptor, code, flags, cookie);
        return cookie;
    }

    public void onTransactEnded(int cookie, int flags, int parcelRequestSize, int parcelReplySize) {
        this.mVipTrace.onCallEnded(cookie, flags);
        OneTraceUtils.onStop();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class OneTraceUtils {
        private static final char NORMAL_MARKER = 'Z';
        private static final char SEPARATOR = ',';
        private static final char TYPE_BLOCK = '0';
        private static final char TYPE_ONEWAY = '1';
        private static final char VIP_REQUEST_THREAD = 'V';
        private static final char VIP_REQUEST_UX = 'X';

        private OneTraceUtils() {
        }

        public static void onStart(String descriptor, int code, int flags, boolean isRpc) {
            if (!OneTraceExtImpl.INSTANCE.isEnable(8589934592L)) {
                return;
            }
            boolean isOneWayTransaction = (flags & 1) == 1;
            StringBuilder contentBuilder = new StringBuilder("N<-").append(OneTraceExtImpl.INSTANCE.matchDescriptor(descriptor)).append(',').append(isOneWayTransaction ? TYPE_ONEWAY : TYPE_BLOCK).append(',').append(code - 1);
            if (!isOneWayTransaction) {
                int pid = isRpc ? -1 : Binder.getCallingPid();
                contentBuilder.append(',').append(pid).append(',');
            }
            if (BinderExtImpl.isVipRequest(flags)) {
                if (BinderExtImpl.isVipThreadRequest(flags)) {
                    contentBuilder.append(VIP_REQUEST_THREAD);
                }
                if (BinderExtImpl.isVipUxRequest(flags)) {
                    contentBuilder.append(VIP_REQUEST_UX);
                }
            } else {
                contentBuilder.append(NORMAL_MARKER);
            }
            OneTraceExtImpl.INSTANCE.begin(8589934592L, contentBuilder.toString());
        }

        public static void onStop() {
            OneTraceExtImpl.INSTANCE.end(8589934592L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class VipTrace {
        private static final String PREFIX_VIP = "VIP";
        private static final char SEPARATOR = ':';
        private static final char SUB_SEPARATOR = '#';
        private static final String TRACK_NAME = "VIP_TRACK";
        private static final long VIP_TRACE_TAG = 16777216;
        private final Binder mBinder;

        public VipTrace(Binder obj) {
            this.mBinder = obj;
        }

        public void onCallStart(String descriptor, int code, int flags, int cookie) {
            if (!BinderExtImpl.isVipRequest(flags) || !isVipBinderTraceEnable()) {
                return;
            }
            StringBuilder stringBuilder = new StringBuilder(PREFIX_VIP).append(SEPARATOR).append(Process.myTid()).append(SEPARATOR).append(descriptor).append(SEPARATOR).append(code);
            String methodName = this.mBinder.getTransactionName(code);
            if (methodName != null) {
                stringBuilder.append(SUB_SEPARATOR).append(methodName);
            }
            stringBuilder.append(SEPARATOR).append(Integer.toHexString(flags));
            Trace.asyncTraceForTrackBegin(VIP_TRACE_TAG, TRACK_NAME, stringBuilder.toString(), cookie);
        }

        public void onCallEnded(int cookie, int flags) {
            if (!BinderExtImpl.isVipRequest(flags) || !isVipBinderTraceEnable()) {
                return;
            }
            Trace.asyncTraceForTrackEnd(VIP_TRACE_TAG, TRACK_NAME, cookie);
        }

        private static boolean isVipBinderTraceEnable() {
            return OneTraceExtImpl.INSTANCE.isEnable(34359738368L) && Trace.isTagEnabled(VIP_TRACE_TAG);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isVipThreadRequest(int flags) {
        return (flags & 4096) == 4096;
    }

    public static boolean isVipUxRequest(int flags) {
        return (flags & 8192) == 8192;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isVipRequest(int flags) {
        return (flags & 12288) != 0;
    }
}

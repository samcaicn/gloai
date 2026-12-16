package android.os;

import java.util.function.IntBinaryOperator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class BinderProxyExtImpl implements IBinderProxyExt {
    private static final boolean DEBUG_SWITCH = SystemProperties.getBoolean("persist.sys.assert.panic", false);
    private static final char SEPARATOR = ',';
    private static final String TAG = "BinderProxyExtImpl";
    private static final char TYPE_BLOCK = '0';
    private static final char TYPE_ONEWAY = '1';
    private final BinderProxy mBinderProxy;
    private IBinderTransactProxy mBinderTransactProxy = null;
    private String mCachedDescriptor;
    private IntBinaryOperator mFlagMapFunction;

    public BinderProxyExtImpl(Object base) {
        this.mBinderProxy = (BinderProxy) base;
    }

    public int overrideFlags(int code, int flags) {
        IntBinaryOperator mappingFunction;
        synchronized (this) {
            mappingFunction = this.mFlagMapFunction;
        }
        if (mappingFunction != null) {
            return mappingFunction.applyAsInt(code, flags);
        }
        return flags;
    }

    public void setFlagOverrideFunction(IntBinaryOperator flagMapping) {
        synchronized (this) {
            this.mFlagMapFunction = flagMapping;
        }
    }

    public boolean transact(IBinder iBinder, int code, Parcel data, Parcel reply, int flags) {
        JankFactorTracker.getInstance().binderStart();
        if (this.mBinderTransactProxy == null) {
            return false;
        }
        return this.mBinderTransactProxy.transact(this.mBinderProxy, code, data, reply, flags);
    }

    public void setBinderTransactProxy(IBinderTransactProxy proxy) {
        this.mBinderTransactProxy = proxy;
    }

    public IBinderTransactProxy getBinderTransactProxy() {
        return this.mBinderTransactProxy;
    }

    public void onBinderCall(int flags, Throwable tr) {
        Binder.getTransactionTracker().addTrace(tr);
        StackTraceElement stackTraceElement = tr.getStackTrace()[1];
        if (stackTraceElement != null && "handleApplicationStrictModeViolation".equals(stackTraceElement.getMethodName())) {
            return;
        }
        StrictMode.mStrictModeExt.onBinderCall();
    }

    public boolean isPerfMonitorEnable() {
        return StrictMode.isPerfMonitorEnable();
    }

    public void transactEnd(int code, int flags) {
        if ((flags & 1) == 1) {
            return;
        }
        JankFactorTracker.getInstance().binderEnd(code);
    }

    public void traceBegin(int code, int flags) throws RemoteException {
        if (OneTraceExtImpl.INSTANCE.isEnable(8589934592L)) {
            boolean isOneWayTransaction = (flags & 1) == 1;
            if (this.mCachedDescriptor == null) {
                String descriptor = null;
                if (!isOneWayTransaction) {
                    descriptor = this.mBinderProxy.getInterfaceDescriptor();
                }
                if (descriptor == null) {
                    StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
                    String descriptor2 = stackTraceElement.getClassName();
                    int index = descriptor2.indexOf(36);
                    descriptor = index >= 0 ? descriptor2.substring(0, index) : descriptor2;
                }
                this.mCachedDescriptor = OneTraceExtImpl.INSTANCE.matchDescriptor(descriptor.trim());
            }
            String content = "P->" + this.mCachedDescriptor + ',' + (isOneWayTransaction ? TYPE_ONEWAY : TYPE_BLOCK) + ',' + (code - 1);
            OneTraceExtImpl.INSTANCE.begin(8589934592L, content);
        }
    }

    public void traceEnd(int flags) {
        OneTraceExtImpl.INSTANCE.end(8589934592L);
    }
}

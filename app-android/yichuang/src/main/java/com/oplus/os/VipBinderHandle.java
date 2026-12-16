package com.oplus.os;

import android.os.BinderProxy;
import android.os.Build;
import android.os.IBinder;
import android.os.IBinderProxyExt;
import android.util.Log;
import android.util.SparseIntArray;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.IntBinaryOperator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class VipBinderHandle {
    private static final boolean DEBUG = false;
    private static final String TAG = "VipBinderHandle";
    private final IBinderProxyExt mProxyExt;
    private final Lock mLock = new ReentrantLock();
    private SparseIntArray mFlagsMap = new SparseIntArray();

    public VipBinderHandle(IBinder remote) {
        if (remote instanceof BinderProxy) {
            this.mProxyExt = ((BinderProxy) remote).getWrapper().getExtImpl();
        } else {
            this.mProxyExt = null;
        }
        if (this.mProxyExt != null) {
            this.mProxyExt.setFlagOverrideFunction(new IntBinaryOperator() { // from class: com.oplus.os.VipBinderHandle$$ExternalSyntheticLambda0
                @Override // java.util.function.IntBinaryOperator
                public final int applyAsInt(int i, int i2) {
                    int lambda$new$0;
                    lambda$new$0 = VipBinderHandle.this.lambda$new$0(i, i2);
                    return lambda$new$0;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ int lambda$new$0(int code, int flags) {
        int finalFlags = flags;
        if (this.mLock.tryLock()) {
            try {
                finalFlags = flags | this.mFlagsMap.get(code, 0);
                if (Build.IS_USERDEBUG | false) {
                    Log.v(TAG, String.format("Override flags for code=%d, request_flags=%d, override_flags=%d", Integer.valueOf(code), Integer.valueOf(flags), Integer.valueOf(finalFlags)));
                }
            } finally {
                this.mLock.unlock();
            }
        } else {
            Log.d(TAG, "Skip override flags, failed to hold sync lock. code=" + code + "flags=" + flags);
        }
        return finalFlags;
    }

    public void setTransactFlags(int transCode, int vipFlags) {
        this.mLock.lock();
        try {
            this.mFlagsMap.put(transCode, flagMask(vipFlags));
        } finally {
            this.mLock.unlock();
        }
    }

    public SparseIntArray getTransactFlagsMap() {
        this.mLock.lock();
        try {
            int size = this.mFlagsMap.size();
            SparseIntArray copiedMap = new SparseIntArray(size);
            for (int i = 0; i < size; i++) {
                copiedMap.append(this.mFlagsMap.keyAt(i), this.mFlagsMap.valueAt(i));
            }
            return copiedMap;
        } finally {
            this.mLock.unlock();
        }
    }

    public void setTransactFlagsMap(SparseIntArray transactFlagsMap) {
        int size = transactFlagsMap.size();
        SparseIntArray copiedMap = new SparseIntArray(size);
        for (int i = 0; i < size; i++) {
            copiedMap.append(transactFlagsMap.keyAt(i), flagMask(transactFlagsMap.valueAt(i)));
        }
        this.mLock.lock();
        try {
            this.mFlagsMap = copiedMap;
        } finally {
            this.mLock.unlock();
        }
    }

    private static int flagMask(int requestFlags) {
        return requestFlags & 12288;
    }
}

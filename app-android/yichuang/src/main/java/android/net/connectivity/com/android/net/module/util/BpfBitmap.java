package android.net.connectivity.com.android.net.module.util;

import android.net.connectivity.com.android.net.module.util.IBpfMap;
import android.net.connectivity.com.android.net.module.util.Struct;
import android.system.ErrnoException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class BpfBitmap {
    private BpfMap<Struct.S32, Struct.S64> mBpfMap;

    public BpfBitmap(String path) throws ErrnoException {
        this.mBpfMap = new BpfMap<>(path, Struct.S32.class, Struct.S64.class);
    }

    private long getBpfMapValue(Struct.S32 key) throws ErrnoException {
        Struct.S64 curVal = this.mBpfMap.getValue(key);
        if (curVal != null) {
            return curVal.val;
        }
        return 0L;
    }

    public boolean get(int index) throws ErrnoException {
        if (index < 0) {
            return false;
        }
        Struct.S32 key = new Struct.S32(index >> 6);
        return ((getBpfMapValue(key) >>> (index & 63)) & 1) != 0;
    }

    public void set(int index) throws ErrnoException {
        set(index, true);
    }

    public void unset(int index) throws ErrnoException {
        set(index, false);
    }

    public void set(int index, boolean set) throws ErrnoException {
        if (index < 0) {
            throw new IllegalArgumentException("Index out of bounds.");
        }
        Struct.S32 key = new Struct.S32(index >> 6);
        long mask = 1 << (index & 63);
        long val = getBpfMapValue(key);
        this.mBpfMap.updateEntry(key, new Struct.S64(set ? val | mask : val & (~mask)));
    }

    public void clear() throws ErrnoException {
        this.mBpfMap.forEach(new IBpfMap.ThrowingBiConsumer() { // from class: android.net.connectivity.com.android.net.module.util.BpfBitmap$$ExternalSyntheticLambda0
            @Override // android.net.connectivity.com.android.net.module.util.IBpfMap.ThrowingBiConsumer
            public final void accept(Object obj, Object obj2) {
                BpfBitmap.this.lambda$clear$0((Struct.S32) obj, (Struct.S64) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$clear$0(Struct.S32 key, Struct.S64 value) throws ErrnoException {
        this.mBpfMap.updateEntry(key, new Struct.S64(0L));
    }

    public boolean isEmpty() throws ErrnoException {
        Struct.S32 key = this.mBpfMap.getFirstKey();
        while (key != null) {
            if (getBpfMapValue(key) != 0) {
                return false;
            }
            key = this.mBpfMap.getNextKey(key);
        }
        return true;
    }
}

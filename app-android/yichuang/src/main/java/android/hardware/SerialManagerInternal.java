package android.hardware;

import android.os.ParcelFileDescriptor;
import java.util.function.Supplier;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
public abstract class SerialManagerInternal {
    public abstract void addVirtualSerialPortForTest(String str, Supplier<ParcelFileDescriptor> supplier);

    public abstract void removeVirtualSerialPortForTest(String str);
}

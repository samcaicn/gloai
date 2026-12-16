package android.debug;

import java.io.File;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public abstract class AdbManagerInternal {
    public abstract File getAdbKeysFile();

    public abstract File getAdbTempKeysFile();

    public abstract boolean isAdbEnabled(byte b);

    public abstract void notifyKeyFilesUpdated();

    public abstract void registerTransport(IAdbTransport iAdbTransport);

    public abstract void startAdbdForTransport(byte b);

    public abstract void stopAdbdForTransport(byte b);

    public abstract void unregisterTransport(IAdbTransport iAdbTransport);
}

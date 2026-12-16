package com.oplus.wrapper.system;

import android.system.ErrnoException;
import android.system.Os;
import java.io.FileDescriptor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class NetlinkSocketAddress {
    private FileDescriptor mFileDescriptor;

    public NetlinkSocketAddress(FileDescriptor fd) {
        this.mFileDescriptor = null;
        this.mFileDescriptor = fd;
    }

    public static int getPortId(FileDescriptor fd) throws ErrnoException {
        android.system.NetlinkSocketAddress localAddr = Os.getsockname(fd);
        return localAddr.getPortId();
    }
}

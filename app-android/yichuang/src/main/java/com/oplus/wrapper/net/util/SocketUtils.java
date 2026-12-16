package com.oplus.wrapper.net.util;

import android.system.ErrnoException;
import java.io.FileDescriptor;
import java.io.IOException;
import java.net.SocketAddress;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class SocketUtils {
    public static void bindSocketToInterface(FileDescriptor socket, String iface) throws ErrnoException {
        android.net.util.SocketUtils.bindSocketToInterface(socket, iface);
    }

    public static void closeSocket(FileDescriptor fd) throws IOException {
        android.net.util.SocketUtils.closeSocket(fd);
    }

    public static SocketAddress makeNetlinkSocketAddress(int portId, int groupsMask) {
        return android.net.util.SocketUtils.makeNetlinkSocketAddress(portId, groupsMask);
    }

    public static SocketAddress makePacketSocketAddress(int protocol, int ifIndex) {
        return android.net.util.SocketUtils.makePacketSocketAddress(protocol, ifIndex);
    }
}

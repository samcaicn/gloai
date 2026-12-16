package android.system;

import java.net.SocketAddress;
import java.nio.ByteBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public final class StructMsghdr {
    public StructCmsghdr[] msg_control;
    public int msg_flags;
    public final ByteBuffer[] msg_iov;
    public SocketAddress msg_name;

    public StructMsghdr(SocketAddress msg_name, ByteBuffer[] msg_iov, StructCmsghdr[] msg_control, int msg_flags) {
        this.msg_name = msg_name;
        this.msg_iov = msg_iov;
        this.msg_control = msg_control;
        this.msg_flags = msg_flags;
    }
}

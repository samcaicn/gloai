package android.system;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public final class StructCmsghdr {
    public final byte[] cmsg_data;
    public final int cmsg_level;
    public final int cmsg_type;

    public StructCmsghdr(int cmsg_level, int cmsg_type, short value) {
        ByteBuffer buf = ByteBuffer.allocate(2);
        buf.order(ByteOrder.nativeOrder());
        buf.putShort(value);
        this.cmsg_level = cmsg_level;
        this.cmsg_type = cmsg_type;
        this.cmsg_data = buf.array();
    }

    public StructCmsghdr(int cmsg_level, int cmsg_type, byte[] value) {
        this.cmsg_level = cmsg_level;
        this.cmsg_type = cmsg_type;
        this.cmsg_data = value;
    }
}

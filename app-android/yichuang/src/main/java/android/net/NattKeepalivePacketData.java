package android.net;

import android.annotation.SystemApi;
import android.net.connectivity.com.android.net.module.util.IpUtils;
import android.os.Parcel;
import android.os.Parcelable;
import android.system.OsConstants;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Objects;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public final class NattKeepalivePacketData extends KeepalivePacketData implements Parcelable {
    public static final Parcelable.Creator<NattKeepalivePacketData> CREATOR = new Parcelable.Creator<NattKeepalivePacketData>() { // from class: android.net.NattKeepalivePacketData.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NattKeepalivePacketData createFromParcel(Parcel in) {
            InetAddress srcAddress = InetAddresses.parseNumericAddress(in.readString());
            InetAddress dstAddress = InetAddresses.parseNumericAddress(in.readString());
            int srcPort = in.readInt();
            int dstPort = in.readInt();
            try {
                return NattKeepalivePacketData.nattKeepalivePacket(srcAddress, srcPort, dstAddress, dstPort);
            } catch (InvalidPacketException e) {
                throw new IllegalArgumentException("Invalid NAT-T keepalive data: " + e.getError());
            }
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NattKeepalivePacketData[] newArray(int size) {
            return new NattKeepalivePacketData[size];
        }
    };
    private static final int IPV4_HEADER_LENGTH = 20;
    private static final int IPV6_HEADER_LENGTH = 40;
    private static final int UDP_HEADER_LENGTH = 8;

    public NattKeepalivePacketData(InetAddress srcAddress, int srcPort, InetAddress dstAddress, int dstPort, byte[] data) throws InvalidPacketException {
        super(srcAddress, srcPort, dstAddress, dstPort, data);
    }

    public static NattKeepalivePacketData nattKeepalivePacket(InetAddress srcAddress, int srcPort, InetAddress dstAddress, int dstPort) throws InvalidPacketException {
        if (dstPort != 4500) {
            throw new InvalidPacketException(-22);
        }
        try {
            InetAddress srcAddr = InetAddress.getByAddress(srcAddress.getAddress());
            InetAddress dstAddr = InetAddress.getByAddress(dstAddress.getAddress());
            if ((srcAddr instanceof Inet4Address) && (dstAddr instanceof Inet4Address)) {
                return nattKeepalivePacketv4((Inet4Address) srcAddr, srcPort, (Inet4Address) dstAddr, dstPort);
            }
            if ((srcAddr instanceof Inet6Address) && (dstAddr instanceof Inet6Address)) {
                return nattKeepalivePacketv6((Inet6Address) srcAddr, srcPort, (Inet6Address) dstAddr, dstPort);
            }
            throw new InvalidPacketException(-21);
        } catch (UnknownHostException e) {
            throw new InvalidPacketException(-21);
        }
    }

    private static NattKeepalivePacketData nattKeepalivePacketv4(Inet4Address srcAddress, int srcPort, Inet4Address dstAddress, int dstPort) throws InvalidPacketException {
        ByteBuffer buf = ByteBuffer.allocate(29);
        buf.order(ByteOrder.BIG_ENDIAN);
        buf.putShort((short) 17664);
        buf.putShort((short) 29);
        buf.putShort((short) 0);
        buf.putShort((short) 16384);
        buf.put((byte) 64);
        buf.put((byte) OsConstants.IPPROTO_UDP);
        int ipChecksumOffset = buf.position();
        buf.putShort((short) 0);
        buf.put(srcAddress.getAddress());
        buf.put(dstAddress.getAddress());
        buf.putShort((short) srcPort);
        buf.putShort((short) dstPort);
        buf.putShort((short) 9);
        int udpChecksumOffset = buf.position();
        buf.putShort((short) 0);
        buf.put((byte) -1);
        buf.putShort(ipChecksumOffset, IpUtils.ipChecksum(buf, 0));
        buf.putShort(udpChecksumOffset, IpUtils.udpChecksum(buf, 0, 20));
        return new NattKeepalivePacketData(srcAddress, srcPort, dstAddress, dstPort, buf.array());
    }

    private static NattKeepalivePacketData nattKeepalivePacketv6(Inet6Address srcAddress, int srcPort, Inet6Address dstAddress, int dstPort) throws InvalidPacketException {
        ByteBuffer buf = ByteBuffer.allocate(49);
        buf.order(ByteOrder.BIG_ENDIAN);
        buf.putInt(1610612736);
        buf.putShort((short) 9);
        buf.put((byte) OsConstants.IPPROTO_UDP);
        buf.put((byte) 64);
        buf.put(srcAddress.getAddress());
        buf.put(dstAddress.getAddress());
        buf.putShort((short) srcPort);
        buf.putShort((short) dstPort);
        buf.putShort((short) 9);
        int udpChecksumOffset = buf.position();
        buf.putShort((short) 0);
        buf.put((byte) -1);
        buf.putShort(udpChecksumOffset, IpUtils.udpChecksum(buf, 0, 40));
        return new NattKeepalivePacketData(srcAddress, srcPort, dstAddress, dstPort, buf.array());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        out.writeString(getSrcAddress().getHostAddress());
        out.writeString(getDstAddress().getHostAddress());
        out.writeInt(getSrcPort());
        out.writeInt(getDstPort());
    }

    public boolean equals(Object o) {
        if (!(o instanceof NattKeepalivePacketData)) {
            return false;
        }
        NattKeepalivePacketData other = (NattKeepalivePacketData) o;
        InetAddress srcAddress = getSrcAddress();
        InetAddress dstAddress = getDstAddress();
        return srcAddress.equals(other.getSrcAddress()) && dstAddress.equals(other.getDstAddress()) && getSrcPort() == other.getSrcPort() && getDstPort() == other.getDstPort();
    }

    public int hashCode() {
        return Objects.hash(getSrcAddress(), getDstAddress(), Integer.valueOf(getSrcPort()), Integer.valueOf(getDstPort()));
    }
}

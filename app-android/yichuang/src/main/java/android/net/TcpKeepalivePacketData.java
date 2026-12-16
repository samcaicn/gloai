package android.net;

import android.annotation.SystemApi;
import android.os.Parcel;
import android.os.Parcelable;
import java.net.InetAddress;
import java.util.Objects;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public final class TcpKeepalivePacketData extends KeepalivePacketData implements Parcelable {
    public static final Parcelable.Creator<TcpKeepalivePacketData> CREATOR = new Parcelable.Creator<TcpKeepalivePacketData>() { // from class: android.net.TcpKeepalivePacketData.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TcpKeepalivePacketData createFromParcel(Parcel in) {
            try {
                return TcpKeepalivePacketData.readFromParcel(in);
            } catch (InvalidPacketException e) {
                throw new IllegalArgumentException("Invalid TCP keepalive data: " + e.getError());
            }
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TcpKeepalivePacketData[] newArray(int size) {
            return new TcpKeepalivePacketData[size];
        }
    };
    private static final String TAG = "TcpKeepalivePacketData";
    public final int ipTos;
    public final int ipTtl;
    public final int tcpAck;
    public final int tcpSeq;
    public final int tcpWindow;
    public final int tcpWindowScale;

    public TcpKeepalivePacketData(InetAddress srcAddress, int srcPort, InetAddress dstAddress, int dstPort, byte[] data, int tcpSeq, int tcpAck, int tcpWindow, int tcpWindowScale, int ipTos, int ipTtl) throws InvalidPacketException {
        super(srcAddress, srcPort, dstAddress, dstPort, data);
        this.tcpSeq = tcpSeq;
        this.tcpAck = tcpAck;
        this.tcpWindow = tcpWindow;
        this.tcpWindowScale = tcpWindowScale;
        this.ipTos = ipTos;
        this.ipTtl = ipTtl;
    }

    public int getTcpSeq() {
        return this.tcpSeq;
    }

    public int getTcpAck() {
        return this.tcpAck;
    }

    public int getTcpWindow() {
        return this.tcpWindow;
    }

    public int getTcpWindowScale() {
        return this.tcpWindowScale;
    }

    public int getIpTos() {
        return this.ipTos;
    }

    public int getIpTtl() {
        return this.ipTtl;
    }

    public boolean equals(Object o) {
        if (!(o instanceof TcpKeepalivePacketData)) {
            return false;
        }
        TcpKeepalivePacketData other = (TcpKeepalivePacketData) o;
        InetAddress srcAddress = getSrcAddress();
        InetAddress dstAddress = getDstAddress();
        return srcAddress.equals(other.getSrcAddress()) && dstAddress.equals(other.getDstAddress()) && getSrcPort() == other.getSrcPort() && getDstPort() == other.getDstPort() && this.tcpAck == other.tcpAck && this.tcpSeq == other.tcpSeq && this.tcpWindow == other.tcpWindow && this.tcpWindowScale == other.tcpWindowScale && this.ipTos == other.ipTos && this.ipTtl == other.ipTtl;
    }

    public int hashCode() {
        return Objects.hash(getSrcAddress(), getDstAddress(), Integer.valueOf(getSrcPort()), Integer.valueOf(getDstPort()), Integer.valueOf(this.tcpAck), Integer.valueOf(this.tcpSeq), Integer.valueOf(this.tcpWindow), Integer.valueOf(this.tcpWindowScale), Integer.valueOf(this.ipTos), Integer.valueOf(this.ipTtl));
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
        out.writeByteArray(getPacket());
        out.writeInt(this.tcpSeq);
        out.writeInt(this.tcpAck);
        out.writeInt(this.tcpWindow);
        out.writeInt(this.tcpWindowScale);
        out.writeInt(this.ipTos);
        out.writeInt(this.ipTtl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static TcpKeepalivePacketData readFromParcel(Parcel in) throws InvalidPacketException {
        InetAddress srcAddress = InetAddresses.parseNumericAddress(in.readString());
        InetAddress dstAddress = InetAddresses.parseNumericAddress(in.readString());
        int srcPort = in.readInt();
        int dstPort = in.readInt();
        byte[] packet = in.createByteArray();
        int tcpSeq = in.readInt();
        int tcpAck = in.readInt();
        int tcpWnd = in.readInt();
        int tcpWndScale = in.readInt();
        int ipTos = in.readInt();
        int ipTtl = in.readInt();
        return new TcpKeepalivePacketData(srcAddress, srcPort, dstAddress, dstPort, packet, tcpSeq, tcpAck, tcpWnd, tcpWndScale, ipTos, ipTtl);
    }

    @Override // android.net.KeepalivePacketData
    public String toString() {
        return "saddr: " + getSrcAddress() + " daddr: " + getDstAddress() + " sport: " + getSrcPort() + " dport: " + getDstPort() + " seq: " + this.tcpSeq + " ack: " + this.tcpAck + " window: " + this.tcpWindow + " windowScale: " + this.tcpWindowScale + " tos: " + this.ipTos + " ttl: " + this.ipTtl;
    }
}

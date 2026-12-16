package java.net;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class InterfaceAddress {
    private InetAddress address;
    private Inet4Address broadcast;
    private short maskLength;

    InterfaceAddress() {
        this.address = null;
        this.broadcast = null;
        this.maskLength = (short) 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public InterfaceAddress(InetAddress address, Inet4Address broadcast, InetAddress netmask) {
        this.address = null;
        this.broadcast = null;
        this.maskLength = (short) 0;
        this.address = address;
        this.broadcast = broadcast;
        this.maskLength = countPrefixLength(netmask);
    }

    private short countPrefixLength(InetAddress netmask) {
        short count = 0;
        for (byte b : netmask.getAddress()) {
            while (b != 0) {
                b = (byte) (b << 1);
                count = (short) (count + 1);
            }
        }
        return count;
    }

    public InetAddress getAddress() {
        return this.address;
    }

    public InetAddress getBroadcast() {
        return this.broadcast;
    }

    public short getNetworkPrefixLength() {
        return this.maskLength;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof InterfaceAddress)) {
            return false;
        }
        InterfaceAddress cmp = (InterfaceAddress) obj;
        if (this.address != null ? !this.address.equals(cmp.address) : cmp.address != null) {
            return false;
        }
        if (this.broadcast != null ? this.broadcast.equals(cmp.broadcast) : cmp.broadcast == null) {
            return this.maskLength == cmp.maskLength;
        }
        return false;
    }

    public int hashCode() {
        return this.address.hashCode() + (this.broadcast != null ? this.broadcast.hashCode() : 0) + this.maskLength;
    }

    public String toString() {
        return ((Object) this.address) + "/" + ((int) this.maskLength) + " [" + ((Object) this.broadcast) + "]";
    }
}

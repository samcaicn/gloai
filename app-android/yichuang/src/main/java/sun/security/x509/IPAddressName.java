package sun.security.x509;

import java.io.IOException;
import java.net.InetAddress;
import java.util.Arrays;
import sun.misc.HexDumpEncoder;
import sun.security.util.BitArray;
import sun.security.util.DerOutputStream;
import sun.security.util.DerValue;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class IPAddressName implements GeneralNameInterface {
    private static final int MASKSIZE = 16;
    private byte[] address;
    private boolean isIPv4;
    private String name;

    public IPAddressName(DerValue derValue) throws IOException {
        this(derValue.getOctetString());
    }

    public IPAddressName(byte[] address) throws IOException {
        if (address.length == 4 || address.length == 8) {
            this.isIPv4 = true;
        } else if (address.length == 16 || address.length == 32) {
            this.isIPv4 = false;
        } else {
            throw new IOException("Invalid IPAddressName");
        }
        this.address = address;
    }

    public IPAddressName(String name) throws IOException {
        if (name == null || name.length() == 0) {
            throw new IOException("IPAddress cannot be null or empty");
        }
        if (name.charAt(name.length() - 1) == '/') {
            throw new IOException("Invalid IPAddress: " + name);
        }
        if (name.indexOf(58) >= 0) {
            parseIPv6(name);
            this.isIPv4 = false;
        } else {
            if (name.indexOf(46) >= 0) {
                parseIPv4(name);
                this.isIPv4 = true;
                return;
            }
            throw new IOException("Invalid IPAddress: " + name);
        }
    }

    private void parseIPv4(String name) throws IOException {
        int slashNdx = name.indexOf(47);
        if (slashNdx == -1) {
            this.address = InetAddress.getByName(name).getAddress();
            return;
        }
        this.address = new byte[8];
        byte[] mask = InetAddress.getByName(name.substring(slashNdx + 1)).getAddress();
        byte[] host = InetAddress.getByName(name.substring(0, slashNdx)).getAddress();
        System.arraycopy((Object) host, 0, (Object) this.address, 0, 4);
        System.arraycopy((Object) mask, 0, (Object) this.address, 4, 4);
    }

    private void parseIPv6(String name) throws IOException {
        int slashNdx = name.indexOf(47);
        if (slashNdx == -1) {
            this.address = InetAddress.getByName(name).getAddress();
            return;
        }
        this.address = new byte[32];
        byte[] base = InetAddress.getByName(name.substring(0, slashNdx)).getAddress();
        System.arraycopy((Object) base, 0, (Object) this.address, 0, 16);
        int prefixLen = Integer.parseInt(name.substring(slashNdx + 1));
        if (prefixLen < 0 || prefixLen > 128) {
            throw new IOException("IPv6Address prefix length (" + prefixLen + ") in out of valid range [0,128]");
        }
        BitArray bitArray = new BitArray(128);
        for (int i = 0; i < prefixLen; i++) {
            bitArray.set(i, true);
        }
        byte[] maskArray = bitArray.toByteArray();
        for (int i2 = 0; i2 < 16; i2++) {
            this.address[i2 + 16] = maskArray[i2];
        }
    }

    @Override // sun.security.x509.GeneralNameInterface
    public int getType() {
        return 7;
    }

    @Override // sun.security.x509.GeneralNameInterface
    public void encode(DerOutputStream out) throws IOException {
        out.putOctetString(this.address);
    }

    public String toString() {
        try {
            return "IPAddress: " + getName();
        } catch (IOException e) {
            HexDumpEncoder enc = new HexDumpEncoder();
            return "IPAddress: " + enc.encodeBuffer(this.address);
        }
    }

    public String getName() throws IOException {
        if (this.name != null) {
            return this.name;
        }
        if (this.isIPv4) {
            byte[] host = new byte[4];
            System.arraycopy((Object) this.address, 0, (Object) host, 0, 4);
            this.name = InetAddress.getByAddress(host).getHostAddress();
            if (this.address.length == 8) {
                byte[] mask = new byte[4];
                System.arraycopy((Object) this.address, 4, (Object) mask, 0, 4);
                this.name += "/" + InetAddress.getByAddress(mask).getHostAddress();
            }
        } else {
            byte[] host2 = new byte[16];
            System.arraycopy((Object) this.address, 0, (Object) host2, 0, 16);
            this.name = InetAddress.getByAddress(host2).getHostAddress();
            if (this.address.length == 32) {
                byte[] maskBytes = new byte[16];
                for (int i = 16; i < 32; i++) {
                    maskBytes[i - 16] = this.address[i];
                }
                BitArray ba = new BitArray(128, maskBytes);
                int i2 = 0;
                while (i2 < 128 && ba.get(i2)) {
                    i2++;
                }
                this.name += "/" + i2;
                while (i2 < 128) {
                    if (!ba.get(i2)) {
                        i2++;
                    } else {
                        throw new IOException("Invalid IPv6 subdomain - set bit " + i2 + " not contiguous");
                    }
                }
            }
        }
        return this.name;
    }

    public byte[] getBytes() {
        return (byte[]) this.address.clone();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IPAddressName)) {
            return false;
        }
        IPAddressName otherName = (IPAddressName) obj;
        byte[] other = otherName.address;
        if (other.length != this.address.length) {
            return false;
        }
        if (this.address.length == 8 || this.address.length == 32) {
            int maskLen = this.address.length / 2;
            for (int i = 0; i < maskLen; i++) {
                byte maskedThis = (byte) (this.address[i] & this.address[i + maskLen]);
                byte maskedOther = (byte) (other[i] & other[i + maskLen]);
                if (maskedThis != maskedOther) {
                    return false;
                }
            }
            for (int i2 = maskLen; i2 < this.address.length; i2++) {
                if (this.address[i2] != other[i2]) {
                    return false;
                }
            }
            return true;
        }
        return Arrays.equals(other, this.address);
    }

    public int hashCode() {
        int retval = 0;
        for (int i = 0; i < this.address.length; i++) {
            retval += this.address[i] * i;
        }
        return retval;
    }

    @Override // sun.security.x509.GeneralNameInterface
    public int constrains(GeneralNameInterface inputName) throws UnsupportedOperationException {
        int constraintType;
        int constraintType2;
        int constraintType3;
        if (inputName == null) {
            return -1;
        }
        int constraintType4 = inputName.getType();
        if (constraintType4 != 7) {
            return -1;
        }
        if (((IPAddressName) inputName).equals(this)) {
            return 0;
        }
        IPAddressName otherName = (IPAddressName) inputName;
        byte[] otherAddress = otherName.address;
        if (otherAddress.length == 4 && this.address.length == 4) {
            return 3;
        }
        int constraintType5 = otherAddress.length;
        if ((constraintType5 != 8 || this.address.length != 8) && (otherAddress.length != 32 || this.address.length != 32)) {
            if (otherAddress.length == 8 || otherAddress.length == 32) {
                int i = 0;
                int maskOffset = otherAddress.length / 2;
                while (i < maskOffset && (this.address[i] & otherAddress[i + maskOffset]) == otherAddress[i]) {
                    i++;
                }
                if (i == maskOffset) {
                    constraintType = 2;
                } else {
                    constraintType = 3;
                }
                return constraintType;
            }
            if (this.address.length == 8 || this.address.length == 32) {
                int i2 = 0;
                int maskOffset2 = this.address.length / 2;
                while (i2 < maskOffset2 && (otherAddress[i2] & this.address[i2 + maskOffset2]) == this.address[i2]) {
                    i2++;
                }
                if (i2 == maskOffset2) {
                    constraintType2 = 1;
                } else {
                    constraintType2 = 3;
                }
                return constraintType2;
            }
            return 3;
        }
        boolean otherSubsetOfThis = true;
        boolean thisSubsetOfOther = true;
        boolean thisEmpty = false;
        boolean otherEmpty = false;
        int maskOffset3 = this.address.length / 2;
        for (int i3 = 0; i3 < maskOffset3; i3++) {
            if (((byte) (this.address[i3] & this.address[i3 + maskOffset3])) != this.address[i3]) {
                thisEmpty = true;
            }
            if (((byte) (otherAddress[i3] & otherAddress[i3 + maskOffset3])) != otherAddress[i3]) {
                otherEmpty = true;
            }
            if (((byte) (this.address[i3 + maskOffset3] & otherAddress[i3 + maskOffset3])) != this.address[i3 + maskOffset3] || ((byte) (this.address[i3] & this.address[i3 + maskOffset3])) != ((byte) (otherAddress[i3] & this.address[i3 + maskOffset3]))) {
                otherSubsetOfThis = false;
            }
            if (((byte) (otherAddress[i3 + maskOffset3] & this.address[i3 + maskOffset3])) != otherAddress[i3 + maskOffset3] || ((byte) (otherAddress[i3] & otherAddress[i3 + maskOffset3])) != ((byte) (this.address[i3] & otherAddress[i3 + maskOffset3]))) {
                thisSubsetOfOther = false;
            }
        }
        if (thisEmpty || otherEmpty) {
            if (thisEmpty && otherEmpty) {
                constraintType3 = 0;
            } else if (thisEmpty) {
                constraintType3 = 2;
            } else {
                constraintType3 = 1;
            }
        } else if (otherSubsetOfThis) {
            constraintType3 = 1;
        } else if (thisSubsetOfOther) {
            constraintType3 = 2;
        } else {
            constraintType3 = 3;
        }
        return constraintType3;
    }

    @Override // sun.security.x509.GeneralNameInterface
    public int subtreeDepth() throws UnsupportedOperationException {
        throw new UnsupportedOperationException("subtreeDepth() not defined for IPAddressName");
    }
}

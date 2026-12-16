package android.net;

import android.annotation.SystemApi;
import android.net.connectivity.com.android.net.module.util.ConnectivityUtils;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.system.OsConstants;
import android.util.Pair;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InterfaceAddress;
import java.net.UnknownHostException;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class LinkAddress implements Parcelable {
    public static final Parcelable.Creator<LinkAddress> CREATOR = new Parcelable.Creator<LinkAddress>() { // from class: android.net.LinkAddress.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LinkAddress createFromParcel(Parcel in) {
            InetAddress address = null;
            try {
                address = InetAddress.getByAddress(in.createByteArray());
            } catch (UnknownHostException e) {
            }
            int prefixLength = in.readInt();
            int flags = in.readInt();
            int scope = in.readInt();
            long deprecationTime = in.readLong();
            long expirationTime = in.readLong();
            return new LinkAddress(address, prefixLength, flags, scope, deprecationTime, expirationTime);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LinkAddress[] newArray(int size) {
            return new LinkAddress[size];
        }
    };

    @SystemApi
    public static final long LIFETIME_PERMANENT = Long.MAX_VALUE;

    @SystemApi
    public static final long LIFETIME_UNKNOWN = -1;
    private InetAddress address;
    private long deprecationTime;
    private long expirationTime;
    private int flags;
    private int prefixLength;
    private int scope;

    private static int scopeForUnicastAddress(InetAddress addr) {
        if (addr.isAnyLocalAddress()) {
            return OsConstants.RT_SCOPE_HOST;
        }
        if (addr.isLoopbackAddress() || addr.isLinkLocalAddress()) {
            return OsConstants.RT_SCOPE_LINK;
        }
        if (!(addr instanceof Inet4Address) && addr.isSiteLocalAddress()) {
            return OsConstants.RT_SCOPE_SITE;
        }
        return OsConstants.RT_SCOPE_UNIVERSE;
    }

    private boolean isIpv6ULA() {
        return ConnectivityUtils.isIPv6ULA(this.address);
    }

    @SystemApi
    public boolean isIpv6() {
        return this.address instanceof Inet6Address;
    }

    public boolean isIPv6() {
        return isIpv6();
    }

    @SystemApi
    public boolean isIpv4() {
        return this.address instanceof Inet4Address;
    }

    private void init(InetAddress address, int prefixLength, int flags, int scope, long deprecationTime, long expirationTime) {
        if (address == null || address.isMulticastAddress() || prefixLength < 0 || (((address instanceof Inet4Address) && prefixLength > 32) || prefixLength > 128)) {
            throw new IllegalArgumentException("Bad LinkAddress params " + address + "/" + prefixLength);
        }
        if ((deprecationTime == -1) != (expirationTime == -1)) {
            throw new IllegalArgumentException("Must not specify only one of deprecation time and expiration time");
        }
        if (deprecationTime != -1 && deprecationTime < 0) {
            throw new IllegalArgumentException("invalid deprecation time " + deprecationTime);
        }
        if (expirationTime != -1 && expirationTime < 0) {
            throw new IllegalArgumentException("invalid expiration time " + expirationTime);
        }
        if (deprecationTime != -1 && expirationTime != -1 && expirationTime < deprecationTime) {
            throw new IllegalArgumentException("expiration earlier than deprecation (" + deprecationTime + ", " + expirationTime + ")");
        }
        this.address = address;
        this.prefixLength = prefixLength;
        this.flags = flags;
        this.scope = scope;
        this.deprecationTime = deprecationTime;
        this.expirationTime = expirationTime;
    }

    @SystemApi
    public LinkAddress(InetAddress address, int prefixLength, int flags, int scope) {
        init(address, prefixLength, flags, scope, -1L, -1L);
    }

    @SystemApi
    public LinkAddress(InetAddress address, int prefixLength, int flags, int scope, long deprecationTime, long expirationTime) {
        init(address, prefixLength, flags, scope, deprecationTime, expirationTime);
    }

    @SystemApi
    public LinkAddress(InetAddress address, int prefixLength) {
        this(address, prefixLength, 0, 0);
        this.scope = scopeForUnicastAddress(address);
    }

    public LinkAddress(InterfaceAddress interfaceAddress) {
        this(interfaceAddress.getAddress(), interfaceAddress.getNetworkPrefixLength());
    }

    @SystemApi
    public LinkAddress(String address) {
        this(address, 0, 0);
        this.scope = scopeForUnicastAddress(this.address);
    }

    @SystemApi
    public LinkAddress(String address, int flags, int scope) {
        Pair<InetAddress, Integer> ipAndMask = NetworkUtils.legacyParseIpAndMask(address);
        init((InetAddress) ipAndMask.first, ((Integer) ipAndMask.second).intValue(), flags, scope, -1L, -1L);
    }

    public String toString() {
        return this.address.getHostAddress() + "/" + this.prefixLength;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof LinkAddress)) {
            return false;
        }
        LinkAddress linkAddress = (LinkAddress) obj;
        return this.address.equals(linkAddress.address) && this.prefixLength == linkAddress.prefixLength && this.flags == linkAddress.flags && this.scope == linkAddress.scope && this.deprecationTime == linkAddress.deprecationTime && this.expirationTime == linkAddress.expirationTime;
    }

    public int hashCode() {
        return Objects.hash(this.address, Integer.valueOf(this.prefixLength), Integer.valueOf(this.flags), Integer.valueOf(this.scope), Long.valueOf(this.deprecationTime), Long.valueOf(this.expirationTime));
    }

    @SystemApi
    public boolean isSameAddressAs(LinkAddress other) {
        return other != null && this.address.equals(other.address) && this.prefixLength == other.prefixLength;
    }

    public InetAddress getAddress() {
        return this.address;
    }

    public int getPrefixLength() {
        return this.prefixLength;
    }

    public int getNetworkPrefixLength() {
        return getPrefixLength();
    }

    public int getFlags() {
        int flags = this.flags;
        if (this.deprecationTime != -1) {
            if (SystemClock.elapsedRealtime() >= this.deprecationTime) {
                flags |= OsConstants.IFA_F_DEPRECATED;
            } else {
                flags &= ~OsConstants.IFA_F_DEPRECATED;
            }
        }
        if (this.expirationTime == LIFETIME_PERMANENT) {
            return flags | OsConstants.IFA_F_PERMANENT;
        }
        if (this.expirationTime != -1) {
            return flags & (~OsConstants.IFA_F_PERMANENT);
        }
        return flags;
    }

    public int getScope() {
        return this.scope;
    }

    @SystemApi
    public long getDeprecationTime() {
        return this.deprecationTime;
    }

    @SystemApi
    public long getExpirationTime() {
        return this.expirationTime;
    }

    @SystemApi
    public boolean isGlobalPreferred() {
        return this.scope == OsConstants.RT_SCOPE_UNIVERSE && !isIpv6ULA() && isPreferred();
    }

    public boolean isPreferred() {
        int flags = getFlags();
        return ((long) ((OsConstants.IFA_F_DADFAILED | OsConstants.IFA_F_DEPRECATED) & flags)) == 0 && (((long) (OsConstants.IFA_F_TENTATIVE & flags)) == 0 || ((long) (OsConstants.IFA_F_OPTIMISTIC & flags)) != 0);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeByteArray(this.address.getAddress());
        dest.writeInt(this.prefixLength);
        dest.writeInt(this.flags);
        dest.writeInt(this.scope);
        dest.writeLong(this.deprecationTime);
        dest.writeLong(this.expirationTime);
    }
}

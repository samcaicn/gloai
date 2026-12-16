package android.net;

import android.annotation.SystemApi;
import android.net.connectivity.com.android.net.module.util.NetUtils;
import android.net.connectivity.com.android.net.module.util.NetworkStackConstants;
import android.os.Parcel;
import android.os.Parcelable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Collection;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public final class RouteInfo implements Parcelable {
    public static final Parcelable.Creator<RouteInfo> CREATOR = new Parcelable.Creator<RouteInfo>() { // from class: android.net.RouteInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RouteInfo createFromParcel(Parcel in) {
            IpPrefix dest = (IpPrefix) in.readParcelable(null);
            InetAddress gateway = null;
            byte[] addr = in.createByteArray();
            try {
                gateway = InetAddress.getByAddress(addr);
            } catch (UnknownHostException e) {
            }
            InetAddress gateway2 = gateway;
            String iface = in.readString();
            int type = in.readInt();
            int mtu = in.readInt();
            return new RouteInfo(dest, gateway2, iface, type, mtu);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RouteInfo[] newArray(int size) {
            return new RouteInfo[size];
        }
    };
    public static final int RTN_THROW = 9;
    public static final int RTN_UNICAST = 1;
    public static final int RTN_UNREACHABLE = 7;
    private final IpPrefix mDestination;
    private final InetAddress mGateway;
    private final boolean mHasGateway;
    private final String mInterface;
    private final boolean mIsHost;
    private final int mMtu;
    private final int mType;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public @interface RouteType {
    }

    @SystemApi
    public RouteInfo(IpPrefix destination, InetAddress gateway, String iface, int type) {
        this(destination, gateway, iface, type, 0);
    }

    @SystemApi
    public RouteInfo(IpPrefix destination, InetAddress gateway, String iface, int type, int mtu) {
        switch (type) {
            case 1:
            case 7:
            case 9:
                if (destination == null) {
                    if (gateway != null) {
                        if (gateway instanceof Inet4Address) {
                            destination = new IpPrefix(NetworkStackConstants.IPV4_ADDR_ANY, 0);
                        } else {
                            destination = new IpPrefix(NetworkStackConstants.IPV6_ADDR_ANY, 0);
                        }
                    } else {
                        throw new IllegalArgumentException("Invalid arguments passed in: " + gateway + "," + destination);
                    }
                }
                if (gateway == null) {
                    if (destination.getAddress() instanceof Inet4Address) {
                        gateway = NetworkStackConstants.IPV4_ADDR_ANY;
                    } else {
                        gateway = NetworkStackConstants.IPV6_ADDR_ANY;
                    }
                }
                this.mHasGateway = !gateway.isAnyLocalAddress();
                if (((destination.getAddress() instanceof Inet4Address) && !(gateway instanceof Inet4Address)) || ((destination.getAddress() instanceof Inet6Address) && !(gateway instanceof Inet6Address))) {
                    throw new IllegalArgumentException("address family mismatch in RouteInfo constructor");
                }
                this.mDestination = destination;
                this.mGateway = gateway;
                this.mInterface = iface;
                this.mType = type;
                this.mIsHost = isHost();
                this.mMtu = mtu;
                return;
            default:
                throw new IllegalArgumentException("Unknown route type " + type);
        }
    }

    public RouteInfo(IpPrefix destination, InetAddress gateway, String iface) {
        this(destination, gateway, iface, 1);
    }

    public RouteInfo(LinkAddress destination, InetAddress gateway, String iface) {
        this(destination == null ? null : new IpPrefix(destination.getAddress(), destination.getPrefixLength()), gateway, iface);
    }

    public RouteInfo(IpPrefix destination, InetAddress gateway) {
        this(destination, gateway, (String) null);
    }

    public RouteInfo(LinkAddress destination, InetAddress gateway) {
        this(destination, gateway, (String) null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RouteInfo(InetAddress gateway) {
        this((IpPrefix) null, gateway, (String) null);
    }

    public RouteInfo(IpPrefix destination) {
        this(destination, (InetAddress) null, (String) null);
    }

    public RouteInfo(LinkAddress destination) {
        this(destination, (InetAddress) null, (String) null);
    }

    public RouteInfo(IpPrefix destination, int type) {
        this(destination, null, null, type);
    }

    public static RouteInfo makeHostRoute(InetAddress host, String iface) {
        return makeHostRoute(host, null, iface);
    }

    public static RouteInfo makeHostRoute(InetAddress host, InetAddress gateway, String iface) {
        if (host == null) {
            return null;
        }
        if (host instanceof Inet4Address) {
            return new RouteInfo(new IpPrefix(host, 32), gateway, iface);
        }
        return new RouteInfo(new IpPrefix(host, 128), gateway, iface);
    }

    private boolean isHost() {
        return ((this.mDestination.getAddress() instanceof Inet4Address) && this.mDestination.getPrefixLength() == 32) || ((this.mDestination.getAddress() instanceof Inet6Address) && this.mDestination.getPrefixLength() == 128);
    }

    public IpPrefix getDestination() {
        return this.mDestination;
    }

    public LinkAddress getDestinationLinkAddress() {
        return new LinkAddress(this.mDestination.getAddress(), this.mDestination.getPrefixLength());
    }

    public InetAddress getGateway() {
        return this.mGateway;
    }

    public String getInterface() {
        return this.mInterface;
    }

    public int getType() {
        return this.mType;
    }

    @SystemApi
    public int getMtu() {
        return this.mMtu;
    }

    public boolean isDefaultRoute() {
        return this.mType == 1 && this.mDestination.getPrefixLength() == 0;
    }

    private boolean isUnreachableDefaultRoute() {
        return this.mType == 7 && this.mDestination.getPrefixLength() == 0;
    }

    public boolean isIPv4Default() {
        return isDefaultRoute() && (this.mDestination.getAddress() instanceof Inet4Address);
    }

    public boolean isIPv4UnreachableDefault() {
        return isUnreachableDefaultRoute() && (this.mDestination.getAddress() instanceof Inet4Address);
    }

    public boolean isIPv6Default() {
        return isDefaultRoute() && (this.mDestination.getAddress() instanceof Inet6Address);
    }

    public boolean isIPv6UnreachableDefault() {
        return isUnreachableDefaultRoute() && (this.mDestination.getAddress() instanceof Inet6Address);
    }

    public boolean isHostRoute() {
        return this.mIsHost;
    }

    public boolean hasGateway() {
        return this.mHasGateway;
    }

    public boolean matches(InetAddress destination) {
        return this.mDestination.contains(destination);
    }

    public static RouteInfo selectBestRoute(Collection<RouteInfo> routes, InetAddress dest) {
        return NetUtils.selectBestRoute(routes, dest);
    }

    public String toString() {
        String val;
        String val2 = ProxyInfo.LOCAL_EXCL_LIST;
        if (this.mDestination != null) {
            val2 = this.mDestination.toString();
        }
        if (this.mType == 7) {
            val = val2 + " unreachable";
        } else if (this.mType == 9) {
            val = val2 + " throw";
        } else {
            val = val2 + " ->";
            if (this.mGateway != null) {
                val = val + " " + this.mGateway.getHostAddress();
            }
            if (this.mInterface != null) {
                val = val + " " + this.mInterface;
            }
            if (this.mType != 1) {
                val = val + " unknown type " + this.mType;
            }
        }
        return val + " mtu " + this.mMtu;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RouteInfo)) {
            return false;
        }
        RouteInfo target = (RouteInfo) obj;
        return Objects.equals(this.mDestination, target.getDestination()) && Objects.equals(this.mGateway, target.getGateway()) && Objects.equals(this.mInterface, target.getInterface()) && this.mType == target.getType() && this.mMtu == target.getMtu();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static class RouteKey {
        private final IpPrefix mDestination;
        private final InetAddress mGateway;
        private final String mInterface;

        RouteKey(IpPrefix destination, InetAddress gateway, String iface) {
            this.mDestination = destination;
            this.mGateway = gateway;
            this.mInterface = iface;
        }

        public boolean equals(Object o) {
            if (!(o instanceof RouteKey)) {
                return false;
            }
            RouteKey p = (RouteKey) o;
            return Objects.equals(p.mDestination, this.mDestination) && Objects.equals(p.mGateway, this.mGateway) && Objects.equals(p.mInterface, this.mInterface);
        }

        public int hashCode() {
            return Objects.hash(this.mDestination, this.mGateway, this.mInterface);
        }
    }

    public RouteKey getRouteKey() {
        return new RouteKey(this.mDestination, this.mGateway, this.mInterface);
    }

    public int hashCode() {
        return (this.mDestination.hashCode() * 41) + (this.mGateway == null ? 0 : this.mGateway.hashCode() * 47) + (this.mInterface != null ? this.mInterface.hashCode() * 67 : 0) + (this.mType * 71) + (this.mMtu * 89);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.mDestination, flags);
        byte[] gatewayBytes = this.mGateway == null ? null : this.mGateway.getAddress();
        dest.writeByteArray(gatewayBytes);
        dest.writeString(this.mInterface);
        dest.writeInt(this.mType);
        dest.writeInt(this.mMtu);
    }
}

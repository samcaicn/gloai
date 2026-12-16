package android.net;

import android.annotation.SystemApi;
import android.app.compat.CompatChanges;
import android.net.connectivity.ConnectivityCompatChanges;
import android.net.connectivity.com.android.modules.utils.build.SdkLevel;
import android.net.connectivity.com.android.net.module.util.CollectionUtils;
import android.net.connectivity.com.android.net.module.util.LinkPropertiesUtils;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.StringJoiner;
import java.util.function.Predicate;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public final class LinkProperties implements Parcelable {
    public static final Parcelable.Creator<LinkProperties> CREATOR = new Parcelable.Creator<LinkProperties>() { // from class: android.net.LinkProperties.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LinkProperties createFromParcel(Parcel in) {
            LinkProperties netProp = new LinkProperties();
            String iface = in.readString();
            if (iface != null) {
                netProp.setInterfaceName(iface);
            }
            int addressCount = in.readInt();
            for (int i = 0; i < addressCount; i++) {
                netProp.addLinkAddress((LinkAddress) in.readParcelable(null));
            }
            int addressCount2 = in.readInt();
            for (int i2 = 0; i2 < addressCount2; i2++) {
                try {
                    netProp.addDnsServer(LinkProperties.readAddress(in));
                } catch (UnknownHostException e) {
                }
            }
            int addressCount3 = in.readInt();
            for (int i3 = 0; i3 < addressCount3; i3++) {
                try {
                    netProp.addValidatedPrivateDnsServer(LinkProperties.readAddress(in));
                } catch (UnknownHostException e2) {
                }
            }
            netProp.setUsePrivateDns(in.readBoolean());
            netProp.setPrivateDnsServerName(in.readString());
            int addressCount4 = in.readInt();
            for (int i4 = 0; i4 < addressCount4; i4++) {
                try {
                    netProp.addPcscfServer(LinkProperties.readAddress(in));
                } catch (UnknownHostException e3) {
                }
            }
            netProp.setDomains(in.readString());
            try {
                netProp.setDhcpServerAddress((Inet4Address) InetAddress.getByAddress(in.createByteArray()));
            } catch (UnknownHostException e4) {
            }
            netProp.setMtu(in.readInt());
            netProp.setTcpBufferSizes(in.readString());
            int addressCount5 = in.readInt();
            for (int i5 = 0; i5 < addressCount5; i5++) {
                netProp.addRoute((RouteInfo) in.readParcelable(null));
            }
            int i6 = in.readByte();
            if (i6 == 1) {
                netProp.setHttpProxy((ProxyInfo) in.readParcelable(null));
            }
            netProp.setNat64Prefix((IpPrefix) in.readParcelable(null));
            ArrayList<LinkProperties> stackedLinks = new ArrayList<>();
            in.readList(stackedLinks, LinkProperties.class.getClassLoader());
            Iterator<LinkProperties> it = stackedLinks.iterator();
            while (it.hasNext()) {
                LinkProperties stackedLink = it.next();
                netProp.addStackedLink(stackedLink);
            }
            netProp.setWakeOnLanSupported(in.readBoolean());
            netProp.setCaptivePortalApiUrl((Uri) in.readParcelable(null));
            netProp.setCaptivePortalData((CaptivePortalData) in.readParcelable(null));
            return netProp;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LinkProperties[] newArray(int size) {
            return new LinkProperties[size];
        }
    };
    private static final int INET6_ADDR_LENGTH = 16;
    private static final int MAX_MTU = 10000;
    private static final int MIN_MTU = 68;
    private static final int MIN_MTU_V6 = 1280;
    private Uri mCaptivePortalApiUrl;
    private CaptivePortalData mCaptivePortalData;
    private Inet4Address mDhcpServerAddress;
    private final ArrayList<InetAddress> mDnses;
    private String mDomains;
    private ProxyInfo mHttpProxy;
    private String mIfaceName;
    private final ArrayList<LinkAddress> mLinkAddresses;
    private int mMtu;
    private IpPrefix mNat64Prefix;
    private final transient boolean mParcelSensitiveFields;
    private final ArrayList<InetAddress> mPcscfs;
    private String mPrivateDnsServerName;
    private ArrayList<RouteInfo> mRoutes;
    private Hashtable<String, LinkProperties> mStackedLinks;
    private String mTcpBufferSizes;
    private boolean mUsePrivateDns;
    private final ArrayList<InetAddress> mValidatedPrivateDnses;
    private boolean mWakeOnLanSupported;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public enum ProvisioningChange {
        STILL_NOT_PROVISIONED,
        LOST_PROVISIONING,
        GAINED_PROVISIONING,
        STILL_PROVISIONED
    }

    public static ProvisioningChange compareProvisioning(LinkProperties before, LinkProperties after) {
        if (before.isProvisioned() && after.isProvisioned()) {
            if ((before.isIpv4Provisioned() && !after.isIpv4Provisioned()) || (before.isIpv6Provisioned() && !after.isIpv6Provisioned())) {
                return ProvisioningChange.LOST_PROVISIONING;
            }
            return ProvisioningChange.STILL_PROVISIONED;
        }
        if (before.isProvisioned() && !after.isProvisioned()) {
            return ProvisioningChange.LOST_PROVISIONING;
        }
        if (!before.isProvisioned() && after.isProvisioned()) {
            return ProvisioningChange.GAINED_PROVISIONING;
        }
        return ProvisioningChange.STILL_NOT_PROVISIONED;
    }

    public LinkProperties() {
        this.mLinkAddresses = new ArrayList<>();
        this.mDnses = new ArrayList<>();
        this.mPcscfs = new ArrayList<>();
        this.mValidatedPrivateDnses = new ArrayList<>();
        this.mRoutes = new ArrayList<>();
        this.mStackedLinks = new Hashtable<>();
        this.mParcelSensitiveFields = false;
    }

    @SystemApi
    public LinkProperties(LinkProperties source) {
        this(source, false);
    }

    @SystemApi
    public LinkProperties(LinkProperties source, boolean parcelSensitiveFields) {
        this.mLinkAddresses = new ArrayList<>();
        this.mDnses = new ArrayList<>();
        this.mPcscfs = new ArrayList<>();
        this.mValidatedPrivateDnses = new ArrayList<>();
        this.mRoutes = new ArrayList<>();
        this.mStackedLinks = new Hashtable<>();
        this.mParcelSensitiveFields = parcelSensitiveFields;
        if (source == null) {
            return;
        }
        this.mIfaceName = source.mIfaceName;
        this.mLinkAddresses.addAll(source.mLinkAddresses);
        this.mDnses.addAll(source.mDnses);
        this.mValidatedPrivateDnses.addAll(source.mValidatedPrivateDnses);
        this.mUsePrivateDns = source.mUsePrivateDns;
        this.mPrivateDnsServerName = source.mPrivateDnsServerName;
        this.mPcscfs.addAll(source.mPcscfs);
        this.mDomains = source.mDomains;
        this.mRoutes.addAll(source.mRoutes);
        this.mHttpProxy = source.mHttpProxy == null ? null : new ProxyInfo(source.mHttpProxy);
        for (LinkProperties l : source.mStackedLinks.values()) {
            addStackedLink(l);
        }
        setMtu(source.mMtu);
        setDhcpServerAddress(source.getDhcpServerAddress());
        this.mTcpBufferSizes = source.mTcpBufferSizes;
        this.mNat64Prefix = source.mNat64Prefix;
        this.mWakeOnLanSupported = source.mWakeOnLanSupported;
        this.mCaptivePortalApiUrl = source.mCaptivePortalApiUrl;
        this.mCaptivePortalData = source.mCaptivePortalData;
    }

    public void setInterfaceName(String iface) {
        this.mIfaceName = iface;
        ArrayList<RouteInfo> newRoutes = new ArrayList<>(this.mRoutes.size());
        Iterator<RouteInfo> it = this.mRoutes.iterator();
        while (it.hasNext()) {
            RouteInfo route = it.next();
            newRoutes.add(routeWithInterface(route));
        }
        this.mRoutes = newRoutes;
    }

    public String getInterfaceName() {
        return this.mIfaceName;
    }

    @SystemApi
    public List<String> getAllInterfaceNames() {
        List<String> interfaceNames = new ArrayList<>(this.mStackedLinks.size() + 1);
        if (this.mIfaceName != null) {
            interfaceNames.add(this.mIfaceName);
        }
        for (LinkProperties stacked : this.mStackedLinks.values()) {
            interfaceNames.addAll(stacked.getAllInterfaceNames());
        }
        return interfaceNames;
    }

    @SystemApi
    public List<InetAddress> getAddresses() {
        List<InetAddress> addresses = new ArrayList<>();
        Iterator<LinkAddress> it = this.mLinkAddresses.iterator();
        while (it.hasNext()) {
            LinkAddress linkAddress = it.next();
            addresses.add(linkAddress.getAddress());
        }
        return Collections.unmodifiableList(addresses);
    }

    public List<InetAddress> getAllAddresses() {
        List<InetAddress> addresses = new ArrayList<>();
        Iterator<LinkAddress> it = this.mLinkAddresses.iterator();
        while (it.hasNext()) {
            LinkAddress linkAddress = it.next();
            addresses.add(linkAddress.getAddress());
        }
        for (LinkProperties stacked : this.mStackedLinks.values()) {
            addresses.addAll(stacked.getAllAddresses());
        }
        return addresses;
    }

    private int findLinkAddressIndex(LinkAddress address) {
        for (int i = 0; i < this.mLinkAddresses.size(); i++) {
            if (this.mLinkAddresses.get(i).isSameAddressAs(address)) {
                return i;
            }
        }
        return -1;
    }

    @SystemApi
    public boolean addLinkAddress(LinkAddress address) {
        if (address == null) {
            return false;
        }
        int i = findLinkAddressIndex(address);
        if (i < 0) {
            this.mLinkAddresses.add(address);
            return true;
        }
        if (this.mLinkAddresses.get(i).equals(address)) {
            return false;
        }
        this.mLinkAddresses.set(i, address);
        return true;
    }

    @SystemApi
    public boolean removeLinkAddress(LinkAddress toRemove) {
        int i = findLinkAddressIndex(toRemove);
        if (i >= 0) {
            this.mLinkAddresses.remove(i);
            return true;
        }
        return false;
    }

    public List<LinkAddress> getLinkAddresses() {
        return Collections.unmodifiableList(this.mLinkAddresses);
    }

    @SystemApi
    public List<LinkAddress> getAllLinkAddresses() {
        List<LinkAddress> addresses = new ArrayList<>(this.mLinkAddresses);
        for (LinkProperties stacked : this.mStackedLinks.values()) {
            addresses.addAll(stacked.getAllLinkAddresses());
        }
        return addresses;
    }

    public void setLinkAddresses(Collection<LinkAddress> addresses) {
        this.mLinkAddresses.clear();
        for (LinkAddress address : addresses) {
            addLinkAddress(address);
        }
    }

    @SystemApi
    public boolean addDnsServer(InetAddress dnsServer) {
        if (dnsServer != null && !this.mDnses.contains(dnsServer)) {
            this.mDnses.add(dnsServer);
            return true;
        }
        return false;
    }

    @SystemApi
    public boolean removeDnsServer(InetAddress dnsServer) {
        return this.mDnses.remove(dnsServer);
    }

    public void setDnsServers(Collection<InetAddress> dnsServers) {
        this.mDnses.clear();
        for (InetAddress dnsServer : dnsServers) {
            addDnsServer(dnsServer);
        }
    }

    public List<InetAddress> getDnsServers() {
        return Collections.unmodifiableList(this.mDnses);
    }

    @SystemApi
    public void setUsePrivateDns(boolean usePrivateDns) {
        this.mUsePrivateDns = usePrivateDns;
    }

    public boolean isPrivateDnsActive() {
        return this.mUsePrivateDns;
    }

    @SystemApi
    public void setPrivateDnsServerName(String privateDnsServerName) {
        this.mPrivateDnsServerName = privateDnsServerName;
    }

    public void setDhcpServerAddress(Inet4Address serverAddress) {
        this.mDhcpServerAddress = serverAddress;
    }

    public Inet4Address getDhcpServerAddress() {
        return this.mDhcpServerAddress;
    }

    public String getPrivateDnsServerName() {
        return this.mPrivateDnsServerName;
    }

    public boolean addValidatedPrivateDnsServer(InetAddress dnsServer) {
        if (dnsServer != null && !this.mValidatedPrivateDnses.contains(dnsServer)) {
            this.mValidatedPrivateDnses.add(dnsServer);
            return true;
        }
        return false;
    }

    public boolean removeValidatedPrivateDnsServer(InetAddress dnsServer) {
        return this.mValidatedPrivateDnses.remove(dnsServer);
    }

    @SystemApi
    public void setValidatedPrivateDnsServers(Collection<InetAddress> dnsServers) {
        this.mValidatedPrivateDnses.clear();
        for (InetAddress dnsServer : dnsServers) {
            addValidatedPrivateDnsServer(dnsServer);
        }
    }

    @SystemApi
    public List<InetAddress> getValidatedPrivateDnsServers() {
        return Collections.unmodifiableList(this.mValidatedPrivateDnses);
    }

    @SystemApi
    public boolean addPcscfServer(InetAddress pcscfServer) {
        if (pcscfServer != null && !this.mPcscfs.contains(pcscfServer)) {
            this.mPcscfs.add(pcscfServer);
            return true;
        }
        return false;
    }

    public boolean removePcscfServer(InetAddress pcscfServer) {
        return this.mPcscfs.remove(pcscfServer);
    }

    @SystemApi
    public void setPcscfServers(Collection<InetAddress> pcscfServers) {
        this.mPcscfs.clear();
        for (InetAddress pcscfServer : pcscfServers) {
            addPcscfServer(pcscfServer);
        }
    }

    @SystemApi
    public List<InetAddress> getPcscfServers() {
        return Collections.unmodifiableList(this.mPcscfs);
    }

    public void setDomains(String domains) {
        this.mDomains = domains;
    }

    public String getDomains() {
        return this.mDomains;
    }

    public void setMtu(int mtu) {
        this.mMtu = mtu;
    }

    public int getMtu() {
        return this.mMtu;
    }

    @SystemApi
    public void setTcpBufferSizes(String tcpBufferSizes) {
        this.mTcpBufferSizes = tcpBufferSizes;
    }

    @SystemApi
    public String getTcpBufferSizes() {
        return this.mTcpBufferSizes;
    }

    private RouteInfo routeWithInterface(RouteInfo route) {
        return new RouteInfo(route.getDestination(), route.getGateway(), this.mIfaceName, route.getType(), route.getMtu());
    }

    private int findRouteIndexByRouteKey(RouteInfo route) {
        for (int i = 0; i < this.mRoutes.size(); i++) {
            if (this.mRoutes.get(i).getRouteKey().equals(route.getRouteKey())) {
                return i;
            }
        }
        return -1;
    }

    public boolean addRoute(RouteInfo route) {
        String routeIface = route.getInterface();
        if (routeIface != null && !routeIface.equals(this.mIfaceName)) {
            throw new IllegalArgumentException("Route added with non-matching interface: " + routeIface + " vs. " + this.mIfaceName);
        }
        RouteInfo route2 = routeWithInterface(route);
        int i = findRouteIndexByRouteKey(route2);
        if (i == -1) {
            this.mRoutes.add(route2);
            return true;
        }
        if (this.mRoutes.get(i).equals(route2)) {
            return false;
        }
        this.mRoutes.set(i, route2);
        return true;
    }

    @SystemApi
    public boolean removeRoute(RouteInfo route) {
        return Objects.equals(this.mIfaceName, route.getInterface()) && this.mRoutes.remove(route);
    }

    public List<RouteInfo> getRoutes() {
        if (CompatChanges.isChangeEnabled(ConnectivityCompatChanges.EXCLUDED_ROUTES) || !SdkLevel.isAtLeastT()) {
            return Collections.unmodifiableList(this.mRoutes);
        }
        return Collections.unmodifiableList(getUnicastRoutes());
    }

    private List<RouteInfo> getUnicastRoutes() {
        return CollectionUtils.filter(this.mRoutes, new Predicate() { // from class: android.net.LinkProperties$$ExternalSyntheticLambda0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return LinkProperties.lambda$getUnicastRoutes$0((RouteInfo) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ boolean lambda$getUnicastRoutes$0(RouteInfo route) {
        return route.getType() == 1;
    }

    public void ensureDirectlyConnectedRoutes() {
        Iterator<LinkAddress> it = this.mLinkAddresses.iterator();
        while (it.hasNext()) {
            LinkAddress addr = it.next();
            addRoute(new RouteInfo(addr, (InetAddress) null, this.mIfaceName));
        }
    }

    @SystemApi
    public List<RouteInfo> getAllRoutes() {
        List<RouteInfo> routes = new ArrayList<>(getRoutes());
        for (LinkProperties stacked : this.mStackedLinks.values()) {
            routes.addAll(stacked.getAllRoutes());
        }
        return routes;
    }

    public void setHttpProxy(ProxyInfo proxy) {
        this.mHttpProxy = proxy;
    }

    public ProxyInfo getHttpProxy() {
        return this.mHttpProxy;
    }

    public IpPrefix getNat64Prefix() {
        return this.mNat64Prefix;
    }

    public void setNat64Prefix(IpPrefix prefix) {
        if (prefix != null && prefix.getPrefixLength() != 96) {
            throw new IllegalArgumentException("Only 96-bit prefixes are supported: " + prefix);
        }
        this.mNat64Prefix = prefix;
    }

    public boolean addStackedLink(LinkProperties link) {
        if (link.getInterfaceName() != null) {
            this.mStackedLinks.put(link.getInterfaceName(), link);
            return true;
        }
        return false;
    }

    public boolean removeStackedLink(String iface) {
        LinkProperties removed = this.mStackedLinks.remove(iface);
        return removed != null;
    }

    public List<LinkProperties> getStackedLinks() {
        if (this.mStackedLinks.isEmpty()) {
            return Collections.emptyList();
        }
        List<LinkProperties> stacked = new ArrayList<>();
        for (LinkProperties link : this.mStackedLinks.values()) {
            stacked.add(new LinkProperties(link));
        }
        return Collections.unmodifiableList(stacked);
    }

    public void clear() {
        if (this.mParcelSensitiveFields) {
            throw new UnsupportedOperationException("Cannot clear LinkProperties when parcelSensitiveFields is set");
        }
        this.mIfaceName = null;
        this.mLinkAddresses.clear();
        this.mDnses.clear();
        this.mUsePrivateDns = false;
        this.mPrivateDnsServerName = null;
        this.mPcscfs.clear();
        this.mDomains = null;
        this.mRoutes.clear();
        this.mHttpProxy = null;
        this.mStackedLinks.clear();
        this.mMtu = 0;
        this.mDhcpServerAddress = null;
        this.mTcpBufferSizes = null;
        this.mNat64Prefix = null;
        this.mWakeOnLanSupported = false;
        this.mCaptivePortalApiUrl = null;
        this.mCaptivePortalData = null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringJoiner resultJoiner = new StringJoiner(" ", "{", "}");
        if (this.mIfaceName != null) {
            resultJoiner.add("InterfaceName:");
            resultJoiner.add(this.mIfaceName);
        }
        resultJoiner.add("LinkAddresses: [");
        if (!this.mLinkAddresses.isEmpty()) {
            resultJoiner.add(TextUtils.join(",", this.mLinkAddresses));
        }
        resultJoiner.add("]");
        resultJoiner.add("DnsAddresses: [");
        if (!this.mDnses.isEmpty()) {
            resultJoiner.add(TextUtils.join(",", this.mDnses));
        }
        resultJoiner.add("]");
        if (this.mUsePrivateDns) {
            resultJoiner.add("UsePrivateDns: true");
        }
        if (this.mPrivateDnsServerName != null) {
            resultJoiner.add("PrivateDnsServerName:");
            resultJoiner.add(this.mPrivateDnsServerName);
        }
        if (!this.mPcscfs.isEmpty()) {
            resultJoiner.add("PcscfAddresses: [");
            resultJoiner.add(TextUtils.join(",", this.mPcscfs));
            resultJoiner.add("]");
        }
        if (!this.mValidatedPrivateDnses.isEmpty()) {
            StringJoiner validatedPrivateDnsesJoiner = new StringJoiner(",", "ValidatedPrivateDnsAddresses: [", "]");
            Iterator<InetAddress> it = this.mValidatedPrivateDnses.iterator();
            while (it.hasNext()) {
                InetAddress addr = it.next();
                validatedPrivateDnsesJoiner.add(addr.getHostAddress());
            }
            resultJoiner.add(validatedPrivateDnsesJoiner.toString());
        }
        resultJoiner.add("Domains:");
        resultJoiner.add(this.mDomains);
        resultJoiner.add("MTU:");
        resultJoiner.add(Integer.toString(this.mMtu));
        if (this.mWakeOnLanSupported) {
            resultJoiner.add("WakeOnLanSupported: true");
        }
        if (this.mDhcpServerAddress != null) {
            resultJoiner.add("ServerAddress:");
            resultJoiner.add(this.mDhcpServerAddress.toString());
        }
        if (this.mCaptivePortalApiUrl != null) {
            resultJoiner.add("CaptivePortalApiUrl: " + this.mCaptivePortalApiUrl);
        }
        if (this.mCaptivePortalData != null) {
            resultJoiner.add("CaptivePortalData: " + this.mCaptivePortalData);
        }
        if (this.mTcpBufferSizes != null) {
            resultJoiner.add("TcpBufferSizes:");
            resultJoiner.add(this.mTcpBufferSizes);
        }
        resultJoiner.add("Routes: [");
        if (!this.mRoutes.isEmpty()) {
            resultJoiner.add(TextUtils.join(",", this.mRoutes));
        }
        resultJoiner.add("]");
        if (this.mHttpProxy != null) {
            resultJoiner.add("HttpProxy:");
            resultJoiner.add(this.mHttpProxy.toString());
        }
        if (this.mNat64Prefix != null) {
            resultJoiner.add("Nat64Prefix:");
            resultJoiner.add(this.mNat64Prefix.toString());
        }
        Collection<LinkProperties> stackedLinksValues = this.mStackedLinks.values();
        if (!stackedLinksValues.isEmpty()) {
            StringJoiner stackedLinksJoiner = new StringJoiner(",", "Stacked: [", "]");
            for (LinkProperties lp : stackedLinksValues) {
                stackedLinksJoiner.add("[ " + lp + " ]");
            }
            resultJoiner.add(stackedLinksJoiner.toString());
        }
        return resultJoiner.toString();
    }

    @SystemApi
    public boolean hasIpv4Address() {
        Iterator<LinkAddress> it = this.mLinkAddresses.iterator();
        while (it.hasNext()) {
            LinkAddress address = it.next();
            if (address.getAddress() instanceof Inet4Address) {
                return true;
            }
        }
        return false;
    }

    public boolean hasIPv4Address() {
        return hasIpv4Address();
    }

    private boolean hasIpv4AddressOnInterface(String iface) {
        return (Objects.equals(iface, this.mIfaceName) && hasIpv4Address()) || (iface != null && this.mStackedLinks.containsKey(iface) && this.mStackedLinks.get(iface).hasIpv4Address());
    }

    @SystemApi
    public boolean hasGlobalIpv6Address() {
        Iterator<LinkAddress> it = this.mLinkAddresses.iterator();
        while (it.hasNext()) {
            LinkAddress address = it.next();
            if ((address.getAddress() instanceof Inet6Address) && address.isGlobalPreferred()) {
                return true;
            }
        }
        return false;
    }

    public boolean hasIpv4UnreachableDefaultRoute() {
        Iterator<RouteInfo> it = this.mRoutes.iterator();
        while (it.hasNext()) {
            RouteInfo r = it.next();
            if (r.isIPv4UnreachableDefault()) {
                return true;
            }
        }
        return false;
    }

    public boolean hasGlobalIPv6Address() {
        return hasGlobalIpv6Address();
    }

    @SystemApi
    public boolean hasIpv4DefaultRoute() {
        Iterator<RouteInfo> it = this.mRoutes.iterator();
        while (it.hasNext()) {
            RouteInfo r = it.next();
            if (r.isIPv4Default()) {
                return true;
            }
        }
        return false;
    }

    public boolean hasIpv6UnreachableDefaultRoute() {
        Iterator<RouteInfo> it = this.mRoutes.iterator();
        while (it.hasNext()) {
            RouteInfo r = it.next();
            if (r.isIPv6UnreachableDefault()) {
                return true;
            }
        }
        return false;
    }

    public boolean hasIPv4DefaultRoute() {
        return hasIpv4DefaultRoute();
    }

    @SystemApi
    public boolean hasIpv6DefaultRoute() {
        Iterator<RouteInfo> it = this.mRoutes.iterator();
        while (it.hasNext()) {
            RouteInfo r = it.next();
            if (r.isIPv6Default()) {
                return true;
            }
        }
        return false;
    }

    public boolean hasIPv6DefaultRoute() {
        return hasIpv6DefaultRoute();
    }

    @SystemApi
    public boolean hasIpv4DnsServer() {
        Iterator<InetAddress> it = this.mDnses.iterator();
        while (it.hasNext()) {
            InetAddress ia = it.next();
            if (ia instanceof Inet4Address) {
                return true;
            }
        }
        return false;
    }

    public boolean hasIPv4DnsServer() {
        return hasIpv4DnsServer();
    }

    @SystemApi
    public boolean hasIpv6DnsServer() {
        Iterator<InetAddress> it = this.mDnses.iterator();
        while (it.hasNext()) {
            InetAddress ia = it.next();
            if (ia instanceof Inet6Address) {
                return true;
            }
        }
        return false;
    }

    public boolean hasIPv6DnsServer() {
        return hasIpv6DnsServer();
    }

    public boolean hasIpv4PcscfServer() {
        Iterator<InetAddress> it = this.mPcscfs.iterator();
        while (it.hasNext()) {
            InetAddress ia = it.next();
            if (ia instanceof Inet4Address) {
                return true;
            }
        }
        return false;
    }

    public boolean hasIpv6PcscfServer() {
        Iterator<InetAddress> it = this.mPcscfs.iterator();
        while (it.hasNext()) {
            InetAddress ia = it.next();
            if (ia instanceof Inet6Address) {
                return true;
            }
        }
        return false;
    }

    @SystemApi
    public boolean isIpv4Provisioned() {
        return hasIpv4Address() && hasIpv4DefaultRoute() && hasIpv4DnsServer();
    }

    @SystemApi
    public boolean isIpv6Provisioned() {
        return hasGlobalIpv6Address() && hasIpv6DefaultRoute() && hasIpv6DnsServer();
    }

    public boolean isIPv6Provisioned() {
        return isIpv6Provisioned();
    }

    @SystemApi
    public boolean isProvisioned() {
        return isIpv4Provisioned() || isIpv6Provisioned();
    }

    @SystemApi
    public boolean isReachable(InetAddress ip) {
        List<RouteInfo> allRoutes = getAllRoutes();
        RouteInfo bestRoute = RouteInfo.selectBestRoute(allRoutes, ip);
        if (bestRoute == null) {
            return false;
        }
        if (ip instanceof Inet4Address) {
            return hasIpv4AddressOnInterface(bestRoute.getInterface());
        }
        if (ip instanceof Inet6Address) {
            return ip.isLinkLocalAddress() ? ((Inet6Address) ip).getScopeId() != 0 : !bestRoute.hasGateway() || hasGlobalIpv6Address();
        }
        return false;
    }

    public boolean hasExcludeRoute() {
        Iterator<RouteInfo> it = this.mRoutes.iterator();
        while (it.hasNext()) {
            RouteInfo r = it.next();
            if (r.getType() == 9) {
                return true;
            }
        }
        return false;
    }

    public boolean isIdenticalInterfaceName(LinkProperties target) {
        return LinkPropertiesUtils.isIdenticalInterfaceName(target, this);
    }

    public boolean isIdenticalDhcpServerAddress(LinkProperties target) {
        return Objects.equals(this.mDhcpServerAddress, target.mDhcpServerAddress);
    }

    public boolean isIdenticalAddresses(LinkProperties target) {
        return LinkPropertiesUtils.isIdenticalAddresses(target, this);
    }

    public boolean isIdenticalDnses(LinkProperties target) {
        return LinkPropertiesUtils.isIdenticalDnses(target, this);
    }

    public boolean isIdenticalPrivateDns(LinkProperties target) {
        return isPrivateDnsActive() == target.isPrivateDnsActive() && TextUtils.equals(getPrivateDnsServerName(), target.getPrivateDnsServerName());
    }

    public boolean isIdenticalValidatedPrivateDnses(LinkProperties target) {
        Collection<InetAddress> targetDnses = target.getValidatedPrivateDnsServers();
        if (this.mValidatedPrivateDnses.size() == targetDnses.size()) {
            return this.mValidatedPrivateDnses.containsAll(targetDnses);
        }
        return false;
    }

    public boolean isIdenticalPcscfs(LinkProperties target) {
        if (SdkLevel.isAtLeastU()) {
            return target.getPcscfServers().equals(this.mPcscfs);
        }
        Collection<InetAddress> targetPcscfs = target.getPcscfServers();
        if (this.mPcscfs.size() == targetPcscfs.size()) {
            return this.mPcscfs.containsAll(targetPcscfs);
        }
        return false;
    }

    public boolean isIdenticalRoutes(LinkProperties target) {
        return LinkPropertiesUtils.isIdenticalRoutes(target, this);
    }

    public boolean isIdenticalHttpProxy(LinkProperties target) {
        return LinkPropertiesUtils.isIdenticalHttpProxy(target, this);
    }

    public boolean isIdenticalStackedLinks(LinkProperties target) {
        if (!this.mStackedLinks.keySet().equals(target.mStackedLinks.keySet())) {
            return false;
        }
        for (LinkProperties stacked : this.mStackedLinks.values()) {
            String iface = stacked.getInterfaceName();
            if (!stacked.equals(target.mStackedLinks.get(iface))) {
                return false;
            }
        }
        return true;
    }

    public boolean isIdenticalMtu(LinkProperties target) {
        return getMtu() == target.getMtu();
    }

    public boolean isIdenticalTcpBufferSizes(LinkProperties target) {
        return Objects.equals(this.mTcpBufferSizes, target.mTcpBufferSizes);
    }

    public boolean isIdenticalNat64Prefix(LinkProperties target) {
        return Objects.equals(this.mNat64Prefix, target.mNat64Prefix);
    }

    public boolean isIdenticalWakeOnLan(LinkProperties target) {
        return isWakeOnLanSupported() == target.isWakeOnLanSupported();
    }

    public boolean isIdenticalCaptivePortalApiUrl(LinkProperties target) {
        return Objects.equals(this.mCaptivePortalApiUrl, target.mCaptivePortalApiUrl);
    }

    public boolean isIdenticalCaptivePortalData(LinkProperties target) {
        return Objects.equals(this.mCaptivePortalData, target.mCaptivePortalData);
    }

    public void setWakeOnLanSupported(boolean supported) {
        this.mWakeOnLanSupported = supported;
    }

    public boolean isWakeOnLanSupported() {
        return this.mWakeOnLanSupported;
    }

    @SystemApi
    public void setCaptivePortalApiUrl(Uri url) {
        this.mCaptivePortalApiUrl = url;
    }

    @SystemApi
    public Uri getCaptivePortalApiUrl() {
        return this.mCaptivePortalApiUrl;
    }

    @SystemApi
    public void setCaptivePortalData(CaptivePortalData data) {
        this.mCaptivePortalData = data;
    }

    @SystemApi
    public CaptivePortalData getCaptivePortalData() {
        return this.mCaptivePortalData;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LinkProperties)) {
            return false;
        }
        LinkProperties target = (LinkProperties) obj;
        return isIdenticalInterfaceName(target) && isIdenticalAddresses(target) && isIdenticalDhcpServerAddress(target) && isIdenticalDnses(target) && isIdenticalPrivateDns(target) && isIdenticalValidatedPrivateDnses(target) && isIdenticalPcscfs(target) && isIdenticalRoutes(target) && isIdenticalHttpProxy(target) && isIdenticalStackedLinks(target) && isIdenticalMtu(target) && isIdenticalTcpBufferSizes(target) && isIdenticalNat64Prefix(target) && isIdenticalWakeOnLan(target) && isIdenticalCaptivePortalApiUrl(target) && isIdenticalCaptivePortalData(target);
    }

    public int hashCode() {
        int hashCode;
        if (this.mIfaceName == null) {
            hashCode = 0;
        } else {
            hashCode = this.mIfaceName.hashCode() + (this.mLinkAddresses.size() * 31) + (this.mDnses.size() * 37) + (this.mValidatedPrivateDnses.size() * 61) + (this.mDomains == null ? 0 : this.mDomains.hashCode()) + (this.mRoutes.size() * 41) + (this.mHttpProxy == null ? 0 : this.mHttpProxy.hashCode()) + (this.mStackedLinks.hashCode() * 47);
        }
        return hashCode + (this.mMtu * 51) + (this.mTcpBufferSizes == null ? 0 : this.mTcpBufferSizes.hashCode()) + (this.mUsePrivateDns ? 57 : 0) + (this.mDhcpServerAddress == null ? 0 : this.mDhcpServerAddress.hashCode()) + (this.mPcscfs.size() * 67) + (this.mPrivateDnsServerName == null ? 0 : this.mPrivateDnsServerName.hashCode()) + Objects.hash(this.mNat64Prefix) + (this.mWakeOnLanSupported ? 71 : 0) + Objects.hash(this.mCaptivePortalApiUrl, this.mCaptivePortalData);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(getInterfaceName());
        dest.writeInt(this.mLinkAddresses.size());
        Iterator<LinkAddress> it = this.mLinkAddresses.iterator();
        while (it.hasNext()) {
            LinkAddress linkAddress = it.next();
            dest.writeParcelable(linkAddress, flags);
        }
        writeAddresses(dest, this.mDnses);
        writeAddresses(dest, this.mValidatedPrivateDnses);
        dest.writeBoolean(this.mUsePrivateDns);
        dest.writeString(this.mPrivateDnsServerName);
        writeAddresses(dest, this.mPcscfs);
        dest.writeString(this.mDomains);
        writeAddress(dest, this.mDhcpServerAddress);
        dest.writeInt(this.mMtu);
        dest.writeString(this.mTcpBufferSizes);
        dest.writeInt(this.mRoutes.size());
        Iterator<RouteInfo> it2 = this.mRoutes.iterator();
        while (it2.hasNext()) {
            RouteInfo route = it2.next();
            dest.writeParcelable(route, flags);
        }
        if (this.mHttpProxy != null) {
            dest.writeByte((byte) 1);
            dest.writeParcelable(this.mHttpProxy, flags);
        } else {
            dest.writeByte((byte) 0);
        }
        dest.writeParcelable(this.mNat64Prefix, 0);
        ArrayList<LinkProperties> stackedLinks = new ArrayList<>(this.mStackedLinks.values());
        dest.writeList(stackedLinks);
        dest.writeBoolean(this.mWakeOnLanSupported);
        dest.writeParcelable(this.mParcelSensitiveFields ? this.mCaptivePortalApiUrl : null, 0);
        dest.writeParcelable(this.mParcelSensitiveFields ? this.mCaptivePortalData : null, 0);
    }

    private static void writeAddresses(Parcel dest, List<InetAddress> list) {
        dest.writeInt(list.size());
        for (InetAddress d : list) {
            writeAddress(dest, d);
        }
    }

    private static void writeAddress(Parcel dest, InetAddress addr) {
        byte[] addressBytes = addr == null ? null : addr.getAddress();
        dest.writeByteArray(addressBytes);
        if (addr instanceof Inet6Address) {
            Inet6Address v6Addr = (Inet6Address) addr;
            boolean hasScopeId = v6Addr.getScopeId() != 0;
            dest.writeBoolean(hasScopeId);
            if (hasScopeId) {
                dest.writeInt(v6Addr.getScopeId());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static InetAddress readAddress(Parcel p) throws UnknownHostException {
        byte[] addr = p.createByteArray();
        if (addr == null) {
            return null;
        }
        if (addr.length == 16) {
            boolean hasScopeId = p.readBoolean();
            int scopeId = hasScopeId ? p.readInt() : 0;
            return Inet6Address.getByAddress((String) null, addr, scopeId);
        }
        return InetAddress.getByAddress(addr);
    }

    public static boolean isValidMtu(int mtu, boolean ipv6) {
        return ipv6 ? mtu >= 1280 && mtu <= MAX_MTU : mtu >= 68 && mtu <= MAX_MTU;
    }
}

package android.net;

import java.net.InetAddress;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class LinkPropertiesWrapper {
    public static LinkProperties copyLinkProperties(LinkProperties source) {
        return new LinkProperties(source);
    }

    public static boolean hasIpv6DefaultRoute(LinkProperties linkProperties) {
        return linkProperties.hasIpv6DefaultRoute();
    }

    public static boolean hasGlobalIpv6Address(LinkProperties linkProperties) {
        return linkProperties.hasGlobalIpv6Address();
    }

    public static boolean removeLinkAddress(LinkProperties linkProperties, LinkAddress toRemove) {
        return linkProperties.removeLinkAddress(toRemove);
    }

    public static boolean addLinkAddress(LinkProperties linkProperties, LinkAddress address) {
        return linkProperties.addLinkAddress(address);
    }

    public static boolean addDnsServer(LinkProperties linkProperties, InetAddress dnsServer) {
        return linkProperties.addDnsServer(dnsServer);
    }

    public static boolean removeRoute(LinkProperties linkProperties, RouteInfo route) {
        return linkProperties.removeRoute(route);
    }

    public static boolean hasIpv6DnsServer(LinkProperties linkProperties) {
        return linkProperties.hasIpv6DnsServer();
    }

    public static List<RouteInfo> getAllRoutes(LinkProperties linkProperties) {
        return linkProperties.getAllRoutes();
    }

    public static List<InetAddress> getAddresses(LinkProperties linkProperties) {
        return linkProperties.getAddresses();
    }

    public static List<LinkAddress> getAllLinkAddresses(LinkProperties linkProperties) {
        return linkProperties.getAllLinkAddresses();
    }

    public static List<InetAddress> getPcscfServers(LinkProperties linkProperties) {
        return linkProperties.getPcscfServers();
    }

    public static List<InetAddress> getValidatedPrivateDnsServers(LinkProperties linkProperties) {
        return linkProperties.getValidatedPrivateDnsServers();
    }

    public static Uri getCaptivePortalApiUrl(LinkProperties linkProperties) {
        return linkProperties.getCaptivePortalApiUrl();
    }

    public static String getTcpBufferSizes(LinkProperties linkProperties) {
        return linkProperties.getTcpBufferSizes();
    }

    public static List<LinkProperties> getStackedLinks(LinkProperties linkProperties) {
        return linkProperties.getStackedLinks();
    }

    public static boolean hasIpv4Address(LinkProperties linkProperties) {
        return linkProperties.hasIpv4Address();
    }

    public static boolean hasGlobalIPv6Address(LinkProperties linkProperties) {
        return linkProperties.hasGlobalIPv6Address();
    }
}

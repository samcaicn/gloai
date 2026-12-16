package sun.security.x509;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import sun.security.util.DerOutputStream;
import sun.security.util.DerValue;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class URIName implements GeneralNameInterface {
    private String host;
    private DNSName hostDNS;
    private IPAddressName hostIP;
    private URI uri;

    public URIName(DerValue derValue) throws IOException {
        this(derValue.getIA5String());
    }

    public URIName(String name) throws IOException {
        try {
            this.uri = new URI(name);
            if (this.uri.getScheme() == null) {
                throw new IOException("URI name must include scheme:" + name);
            }
            this.host = this.uri.getHost();
            if (this.host != null) {
                if (this.host.charAt(0) == '[') {
                    String ipV6Host = this.host.substring(1, this.host.length() - 1);
                    try {
                        this.hostIP = new IPAddressName(ipV6Host);
                    } catch (IOException e) {
                        throw new IOException("invalid URI name (host portion is not a valid IPv6 address):" + name);
                    }
                } else {
                    try {
                        this.hostDNS = new DNSName(this.host);
                    } catch (IOException e2) {
                        try {
                            this.hostIP = new IPAddressName(this.host);
                        } catch (Exception e3) {
                            throw new IOException("invalid URI name (host portion is not a valid DNS name, IPv4 address, or IPv6 address):" + name);
                        }
                    }
                }
            }
        } catch (URISyntaxException use) {
            throw new IOException("invalid URI name:" + name, use);
        }
    }

    public static URIName nameConstraint(DerValue value) throws IOException {
        DNSName hostDNS;
        String name = value.getIA5String();
        try {
            URI uri = new URI(name);
            if (uri.getScheme() == null) {
                String host = uri.getSchemeSpecificPart();
                try {
                    if (host.startsWith(".")) {
                        hostDNS = new DNSName(host.substring(1));
                    } else {
                        hostDNS = new DNSName(host);
                    }
                    return new URIName(uri, host, hostDNS);
                } catch (IOException ioe) {
                    throw new IOException("invalid URI name constraint:" + name, ioe);
                }
            }
            throw new IOException("invalid URI name constraint (should not include scheme):" + name);
        } catch (URISyntaxException use) {
            throw new IOException("invalid URI name constraint:" + name, use);
        }
    }

    URIName(URI uri, String host, DNSName hostDNS) {
        this.uri = uri;
        this.host = host;
        this.hostDNS = hostDNS;
    }

    @Override // sun.security.x509.GeneralNameInterface
    public int getType() {
        return 6;
    }

    @Override // sun.security.x509.GeneralNameInterface
    public void encode(DerOutputStream out) throws IOException {
        out.putIA5String(this.uri.toASCIIString());
    }

    public String toString() {
        return "URIName: " + this.uri.toString();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof URIName)) {
            return false;
        }
        URIName other = (URIName) obj;
        return this.uri.equals(other.getURI());
    }

    public URI getURI() {
        return this.uri;
    }

    public String getName() {
        return this.uri.toString();
    }

    public String getScheme() {
        return this.uri.getScheme();
    }

    public String getHost() {
        return this.host;
    }

    public Object getHostObject() {
        if (this.hostIP != null) {
            return this.hostIP;
        }
        return this.hostDNS;
    }

    public int hashCode() {
        return this.uri.hashCode();
    }

    @Override // sun.security.x509.GeneralNameInterface
    public int constrains(GeneralNameInterface inputName) throws UnsupportedOperationException {
        int constraintType;
        if (inputName == null || inputName.getType() != 6) {
            return -1;
        }
        String otherHost = ((URIName) inputName).getHost();
        if (otherHost.equalsIgnoreCase(this.host)) {
            return 0;
        }
        Object otherHostObject = ((URIName) inputName).getHostObject();
        if (this.hostDNS == null || !(otherHostObject instanceof DNSName)) {
            return 3;
        }
        boolean thisDomain = this.host.charAt(0) == '.';
        boolean otherDomain = otherHost.charAt(0) == '.';
        DNSName otherDNS = (DNSName) otherHostObject;
        int constraintType2 = this.hostDNS.constrains(otherDNS);
        if (!thisDomain && !otherDomain && (constraintType2 == 2 || constraintType2 == 1)) {
            constraintType = 3;
        } else {
            constraintType = constraintType2;
        }
        if (thisDomain != otherDomain && constraintType == 0) {
            if (thisDomain) {
                return 2;
            }
            return 1;
        }
        return constraintType;
    }

    @Override // sun.security.x509.GeneralNameInterface
    public int subtreeDepth() throws UnsupportedOperationException {
        try {
            DNSName dnsName = new DNSName(this.host);
            return dnsName.subtreeDepth();
        } catch (IOException ioe) {
            throw new UnsupportedOperationException(ioe.getMessage());
        }
    }
}

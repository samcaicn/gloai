package gov.nist.javax.sip.address;

import gov.nist.core.Debug;
import gov.nist.core.GenericObject;
import gov.nist.core.Host;
import gov.nist.core.HostPort;
import gov.nist.core.NameValue;
import gov.nist.core.NameValueList;
import gov.nist.core.Separators;
import java.text.ParseException;
import java.util.Iterator;
import javax.sip.ListeningPoint;
import javax.sip.PeerUnavailableException;
import javax.sip.SipFactory;
import javax.sip.address.SipURI;
import javax.sip.header.HeaderFactory;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public class SipUri extends GenericURI implements SipURI, SipURIExt {
    private static final long serialVersionUID = 7749781076218987044L;
    protected Authority authority;
    protected NameValueList qheaders;
    protected TelephoneNumber telephoneSubscriber;
    protected NameValueList uriParms;

    public SipUri() {
        this.scheme = "sip";
        this.uriParms = new NameValueList();
        this.qheaders = new NameValueList();
        this.qheaders.setSeparator(Separators.AND);
    }

    public void clearPassword() {
        UserInfo userInfo;
        if (this.authority == null || (userInfo = this.authority.getUserInfo()) == null) {
            return;
        }
        userInfo.clearPassword();
    }

    public void clearQheaders() {
        this.qheaders = new NameValueList();
    }

    public void clearUriParms() {
        this.uriParms = new NameValueList();
    }

    @Override // gov.nist.core.GenericObject
    public Object clone() {
        SipUri sipUri = (SipUri) super.clone();
        if (this.authority != null) {
            sipUri.authority = (Authority) this.authority.clone();
        }
        if (this.uriParms != null) {
            sipUri.uriParms = (NameValueList) this.uriParms.clone();
        }
        if (this.qheaders != null) {
            sipUri.qheaders = (NameValueList) this.qheaders.clone();
        }
        if (this.telephoneSubscriber != null) {
            sipUri.telephoneSubscriber = (TelephoneNumber) this.telephoneSubscriber.clone();
        }
        return sipUri;
    }

    @Override // gov.nist.javax.sip.address.GenericURI, gov.nist.core.GenericObject
    public String encode() {
        return encode(new StringBuffer()).toString();
    }

    @Override // gov.nist.javax.sip.address.GenericURI, gov.nist.core.GenericObject
    public StringBuffer encode(StringBuffer stringBuffer) {
        stringBuffer.append(this.scheme).append(":");
        if (this.authority != null) {
            this.authority.encode(stringBuffer);
        }
        if (!this.uriParms.isEmpty()) {
            stringBuffer.append(";");
            this.uriParms.encode(stringBuffer);
        }
        if (!this.qheaders.isEmpty()) {
            stringBuffer.append(Separators.QUESTION);
            this.qheaders.encode(stringBuffer);
        }
        return stringBuffer;
    }

    @Override // gov.nist.javax.sip.address.GenericURI, gov.nist.javax.sip.address.NetObject, gov.nist.core.GenericObject
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SipURI)) {
            return false;
        }
        SipURI sipURI = (SipURI) obj;
        if (isSecure() ^ sipURI.isSecure()) {
            return false;
        }
        if ((getUser() == null) ^ (sipURI.getUser() == null)) {
            return false;
        }
        if ((getUserPassword() == null) ^ (sipURI.getUserPassword() == null)) {
            return false;
        }
        if (getUser() != null && !RFC2396UrlDecoder.decode(getUser()).equals(RFC2396UrlDecoder.decode(sipURI.getUser()))) {
            return false;
        }
        if (getUserPassword() != null && !RFC2396UrlDecoder.decode(getUserPassword()).equals(RFC2396UrlDecoder.decode(sipURI.getUserPassword()))) {
            return false;
        }
        if ((getHost() == null) ^ (sipURI.getHost() == null)) {
            return false;
        }
        if ((getHost() != null && !getHost().equalsIgnoreCase(sipURI.getHost())) || getPort() != sipURI.getPort()) {
            return false;
        }
        Iterator parameterNames = getParameterNames();
        while (parameterNames.getHasNext()) {
            String str = (String) parameterNames.next();
            String parameter = getParameter(str);
            String parameter2 = sipURI.getParameter(str);
            if (parameter != null && parameter2 != null && !RFC2396UrlDecoder.decode(parameter).equalsIgnoreCase(RFC2396UrlDecoder.decode(parameter2))) {
                return false;
            }
        }
        if ((getTransportParam() == null) ^ (sipURI.getTransportParam() == null)) {
            return false;
        }
        if ((getUserParam() == null) ^ (sipURI.getUserParam() == null)) {
            return false;
        }
        if ((getTTLParam() == -1) ^ (sipURI.getTTLParam() == -1)) {
            return false;
        }
        if ((getMethodParam() == null) ^ (sipURI.getMethodParam() == null)) {
            return false;
        }
        if ((getMAddrParam() == null) ^ (sipURI.getMAddrParam() == null)) {
            return false;
        }
        if (getHeaderNames().getHasNext() && !sipURI.getHeaderNames().getHasNext()) {
            return false;
        }
        if (!getHeaderNames().getHasNext() && sipURI.getHeaderNames().getHasNext()) {
            return false;
        }
        if (getHeaderNames().getHasNext() && sipURI.getHeaderNames().getHasNext()) {
            try {
                HeaderFactory createHeaderFactory = SipFactory.getInstance().createHeaderFactory();
                Iterator headerNames = getHeaderNames();
                while (headerNames.getHasNext()) {
                    String str2 = (String) headerNames.next();
                    String header = getHeader(str2);
                    String header2 = sipURI.getHeader(str2);
                    if (header == null && header2 != null) {
                        return false;
                    }
                    if (header2 == null && header != null) {
                        return false;
                    }
                    if (header != null || header2 != null) {
                        try {
                            if (!createHeaderFactory.createHeader(str2, RFC2396UrlDecoder.decode(header)).equals(createHeaderFactory.createHeader(str2, RFC2396UrlDecoder.decode(header2)))) {
                                return false;
                            }
                        } catch (ParseException e2) {
                            Debug.logError("Cannot parse one of the header of the sip uris to compare " + ((Object) this) + " " + ((Object) sipURI), e2);
                            return false;
                        }
                    }
                }
            } catch (PeerUnavailableException e3) {
                Debug.logError("Cannot get the header factory to parse the header of the sip uris to compare", e3);
                return false;
            }
        }
        return true;
    }

    public Authority getAuthority() {
        return this.authority;
    }

    public String getGrParam() {
        return (String) this.uriParms.getValue("gr");
    }

    @Override // javax.sip.address.SipURI
    public String getHeader(String str) {
        if (this.qheaders.getValue(str) != null) {
            return this.qheaders.getValue(str).toString();
        }
        return null;
    }

    @Override // javax.sip.address.SipURI
    public Iterator<String> getHeaderNames() {
        return this.qheaders.getNames();
    }

    @Override // javax.sip.address.SipURI
    public String getHost() {
        if (this.authority == null || this.authority.getHost() == null) {
            return null;
        }
        return this.authority.getHost().encode();
    }

    public HostPort getHostPort() {
        if (this.authority == null || this.authority.getHost() == null) {
            return null;
        }
        return this.authority.getHostPort();
    }

    @Override // javax.sip.address.SipURI
    public String getLrParam() {
        if (hasParameter("lr")) {
            return "true";
        }
        return null;
    }

    @Override // javax.sip.address.SipURI
    public String getMAddrParam() {
        NameValue nameValue = this.uriParms.getNameValue("maddr");
        if (nameValue == null) {
            return null;
        }
        return (String) nameValue.getValueAsObject();
    }

    public String getMethod() {
        return (String) getParm("method");
    }

    @Override // javax.sip.address.SipURI
    public String getMethodParam() {
        return getParameter("method");
    }

    @Override // javax.sip.header.Parameters
    public String getParameter(String str) {
        Object value = this.uriParms.getValue(str);
        if (value == null) {
            return null;
        }
        return value instanceof GenericObject ? ((GenericObject) value).encode() : value.toString();
    }

    @Override // javax.sip.header.Parameters
    public Iterator<String> getParameterNames() {
        return this.uriParms.getNames();
    }

    public NameValueList getParameters() {
        return this.uriParms;
    }

    public Object getParm(String str) {
        return this.uriParms.getValue(str);
    }

    @Override // javax.sip.address.SipURI
    public int getPort() {
        HostPort hostPort = getHostPort();
        if (hostPort == null) {
            return -1;
        }
        return hostPort.getPort();
    }

    public NameValueList getQheaders() {
        return this.qheaders;
    }

    @Override // gov.nist.javax.sip.address.GenericURI, javax.sip.address.URI
    public String getScheme() {
        return this.scheme;
    }

    @Override // javax.sip.address.SipURI
    public int getTTLParam() {
        Integer num = (Integer) this.uriParms.getValue("ttl");
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    public TelephoneNumber getTelephoneSubscriber() {
        if (this.telephoneSubscriber == null) {
            this.telephoneSubscriber = new TelephoneNumber();
        }
        return this.telephoneSubscriber;
    }

    @Override // javax.sip.address.SipURI
    public String getTransportParam() {
        if (this.uriParms != null) {
            return (String) this.uriParms.getValue("transport");
        }
        return null;
    }

    @Override // javax.sip.address.SipURI
    public String getUser() {
        return this.authority.getUser();
    }

    @Override // javax.sip.address.SipURI
    public String getUserAtHost() {
        String user = this.authority.getUserInfo() != null ? this.authority.getUserInfo().getUser() : "";
        return (user.equals("") ? new StringBuffer() : new StringBuffer(user).append(Separators.AT)).append(this.authority.getHost().encode()).toString();
    }

    @Override // javax.sip.address.SipURI
    public String getUserAtHostPort() {
        String user = this.authority.getUserInfo() != null ? this.authority.getUserInfo().getUser() : "";
        String encode = this.authority.getHost().encode();
        int port = this.authority.getPort();
        StringBuffer stringBuffer = user.equals("") ? new StringBuffer() : new StringBuffer(user).append(Separators.AT);
        return port != -1 ? stringBuffer.append(encode).append(":").append(port).toString() : stringBuffer.append(encode).toString();
    }

    @Override // javax.sip.address.SipURI
    public String getUserParam() {
        return getParameter("user");
    }

    @Override // javax.sip.address.SipURI
    public String getUserPassword() {
        if (this.authority == null) {
            return null;
        }
        return this.authority.getPassword();
    }

    @Override // javax.sip.address.SipURI
    public String getUserType() {
        return (String) this.uriParms.getValue("user");
    }

    @Override // gov.nist.javax.sip.address.SipURIExt
    public boolean hasGrParam() {
        return this.uriParms.getNameValue("gr") != null;
    }

    @Override // javax.sip.address.SipURI
    public boolean hasLrParam() {
        return this.uriParms.getNameValue("lr") != null;
    }

    public boolean hasParameter(String str) {
        return this.uriParms.getValue(str) != null;
    }

    @Override // javax.sip.address.SipURI
    public boolean hasTransport() {
        return hasParameter("transport");
    }

    @Override // javax.sip.address.SipURI
    public boolean isSecure() {
        return getScheme().equalsIgnoreCase("sips");
    }

    @Override // gov.nist.javax.sip.address.GenericURI, javax.sip.address.URI
    public boolean isSipURI() {
        return true;
    }

    public boolean isUserTelephoneSubscriber() {
        String str = (String) this.uriParms.getValue("user");
        if (str == null) {
            return false;
        }
        return str.equalsIgnoreCase("phone");
    }

    @Override // gov.nist.javax.sip.address.SipURIExt
    public void removeHeader(String str) {
        if (this.qheaders != null) {
            this.qheaders.delete(str);
        }
    }

    @Override // gov.nist.javax.sip.address.SipURIExt
    public void removeHeaders() {
        this.qheaders = new NameValueList();
    }

    public void removeMAddr() {
        if (this.uriParms != null) {
            this.uriParms.delete("maddr");
        }
    }

    public void removeMethod() {
        if (this.uriParms != null) {
            this.uriParms.delete("method");
        }
    }

    @Override // javax.sip.header.Parameters
    public void removeParameter(String str) {
        this.uriParms.delete(str);
    }

    public void removeParameters() {
        this.uriParms = new NameValueList();
    }

    public void removePort() {
        this.authority.removePort();
    }

    public void removeTTL() {
        if (this.uriParms != null) {
            this.uriParms.delete("ttl");
        }
    }

    public void removeTransport() {
        if (this.uriParms != null) {
            this.uriParms.delete("transport");
        }
    }

    public void removeUser() {
        this.authority.removeUserInfo();
    }

    @Override // javax.sip.address.SipURI
    public void removeUserType() {
        if (this.uriParms != null) {
            this.uriParms.delete("user");
        }
    }

    public void setAuthority(Authority authority) {
        this.authority = authority;
    }

    public void setDefaultParm(String str, Object obj) {
        if (this.uriParms.getValue(str) == null) {
            this.uriParms.set(new NameValue(str, obj));
        }
    }

    @Override // gov.nist.javax.sip.address.SipURIExt
    public void setGrParam(String str) {
        this.uriParms.set("gr", str);
    }

    @Override // javax.sip.address.SipURI
    public void setHeader(String str, String str2) {
        this.qheaders.set(new NameValue(str, str2));
    }

    public void setHost(Host host) {
        if (this.authority == null) {
            this.authority = new Authority();
        }
        this.authority.setHost(host);
    }

    @Override // javax.sip.address.SipURI
    public void setHost(String str) throws ParseException {
        setHost(new Host(str));
    }

    public void setHostPort(HostPort hostPort) {
        if (this.authority == null) {
            this.authority = new Authority();
        }
        this.authority.setHostPort(hostPort);
    }

    public void setIsdnSubAddress(String str) {
        if (this.telephoneSubscriber == null) {
            this.telephoneSubscriber = new TelephoneNumber();
        }
        this.telephoneSubscriber.setIsdnSubaddress(str);
    }

    @Override // javax.sip.address.SipURI
    public void setLrParam() {
        this.uriParms.set("lr", null);
    }

    public void setMAddr(String str) {
        NameValue nameValue = this.uriParms.getNameValue("maddr");
        Host host = new Host();
        host.setAddress(str);
        if (nameValue != null) {
            nameValue.setValueAsObject(host);
        } else {
            this.uriParms.set(new NameValue("maddr", host));
        }
    }

    @Override // javax.sip.address.SipURI
    public void setMAddrParam(String str) throws ParseException {
        if (str == null) {
            throw new NullPointerException("bad maddr");
        }
        setParameter("maddr", str);
    }

    public void setMethod(String str) {
        this.uriParms.set("method", str);
    }

    @Override // javax.sip.address.SipURI
    public void setMethodParam(String str) throws ParseException {
        setParameter("method", str);
    }

    @Override // javax.sip.header.Parameters
    public void setParameter(String str, String str2) throws ParseException {
        if (str.equalsIgnoreCase("ttl")) {
            try {
                Integer.parseInt(str2);
            } catch (NumberFormatException e2) {
                throw new ParseException("bad parameter " + str2, 0);
            }
        }
        this.uriParms.set(str, str2);
    }

    @Override // javax.sip.address.SipURI
    public void setPort(int i2) {
        if (this.authority == null) {
            this.authority = new Authority();
        }
        this.authority.setPort(i2);
    }

    public void setQHeader(NameValue nameValue) {
        this.qheaders.set(nameValue);
    }

    public void setQheaders(NameValueList nameValueList) {
        this.qheaders = nameValueList;
    }

    public void setScheme(String str) {
        if (str.compareToIgnoreCase("sip") != 0 && str.compareToIgnoreCase("sips") != 0) {
            throw new IllegalArgumentException("bad scheme " + str);
        }
        this.scheme = str.toLowerCase();
    }

    @Override // javax.sip.address.SipURI
    public void setSecure(boolean z) {
        if (z) {
            this.scheme = "sips";
        } else {
            this.scheme = "sip";
        }
    }

    @Override // javax.sip.address.SipURI
    public void setTTLParam(int i2) {
        if (i2 <= 0) {
            throw new IllegalArgumentException("Bad ttl value");
        }
        if (this.uriParms != null) {
            this.uriParms.set(new NameValue("ttl", Integer.valueOf(i2)));
        }
    }

    public void setTelephoneSubscriber(TelephoneNumber telephoneNumber) {
        this.telephoneSubscriber = telephoneNumber;
    }

    @Override // javax.sip.address.SipURI
    public void setTransportParam(String str) throws ParseException {
        if (str == null) {
            throw new NullPointerException("null arg");
        }
        if (str.compareToIgnoreCase("UDP") != 0 && str.compareToIgnoreCase("TLS") != 0 && str.compareToIgnoreCase("TCP") != 0 && str.compareToIgnoreCase(ListeningPoint.SCTP) != 0) {
            throw new ParseException("bad transport " + str, 0);
        }
        this.uriParms.set(new NameValue("transport", str.toLowerCase()));
    }

    public void setUriParameter(NameValue nameValue) {
        this.uriParms.set(nameValue);
    }

    public void setUriParm(String str, Object obj) {
        this.uriParms.set(new NameValue(str, obj));
    }

    public void setUriParms(NameValueList nameValueList) {
        this.uriParms = nameValueList;
    }

    @Override // javax.sip.address.SipURI
    public void setUser(String str) {
        if (this.authority == null) {
            this.authority = new Authority();
        }
        this.authority.setUser(str);
    }

    @Override // javax.sip.address.SipURI
    public void setUserParam(String str) {
        this.uriParms.set("user", str);
    }

    @Override // javax.sip.address.SipURI
    public void setUserPassword(String str) {
        if (this.authority == null) {
            this.authority = new Authority();
        }
        this.authority.setPassword(str);
    }

    @Override // gov.nist.javax.sip.address.GenericURI, gov.nist.javax.sip.address.NetObject, javax.sip.address.URI
    public String toString() {
        return encode();
    }
}

package gov.nist.javax.sip.header;

import java.text.ParseException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public class Protocol extends SIPObject {
    private static final long serialVersionUID = 2216758055974073280L;
    protected String protocolName = "SIP";
    protected String protocolVersion = "2.0";
    protected String transport = "UDP";

    @Override // gov.nist.javax.sip.header.SIPObject, gov.nist.core.GenericObject
    public String encode() {
        return encode(new StringBuffer()).toString();
    }

    @Override // gov.nist.javax.sip.header.SIPObject, gov.nist.core.GenericObject
    public StringBuffer encode(StringBuffer stringBuffer) {
        stringBuffer.append(this.protocolName.toUpperCase()).append("/").append(this.protocolVersion).append("/").append(this.transport.toUpperCase());
        return stringBuffer;
    }

    public String getProtocol() {
        return this.protocolName + '/' + this.protocolVersion;
    }

    public String getProtocolName() {
        return this.protocolName;
    }

    public String getProtocolVersion() {
        return this.protocolVersion;
    }

    public String getTransport() {
        return this.transport;
    }

    public void setProtocol(String str) throws ParseException {
        int indexOf = str.indexOf(47);
        if (indexOf <= 0) {
            throw new ParseException("Missing '/' in protocol", 0);
        }
        this.protocolName = str.substring(0, indexOf);
        this.protocolVersion = str.substring(indexOf + 1);
    }

    public void setProtocolName(String str) {
        this.protocolName = str;
    }

    public void setProtocolVersion(String str) {
        this.protocolVersion = str;
    }

    public void setTransport(String str) {
        this.transport = str;
    }
}

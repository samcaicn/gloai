package gov.nist.javax.sip.header;

import gov.nist.core.Separators;
import javax.sip.header.ExtensionHeader;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public class ExtensionHeaderImpl extends SIPHeader implements ExtensionHeader {
    private static final long serialVersionUID = -8693922839612081849L;
    protected String value;

    public ExtensionHeaderImpl() {
    }

    public ExtensionHeaderImpl(String str) {
        super(str);
    }

    @Override // gov.nist.javax.sip.header.SIPHeader, gov.nist.javax.sip.header.SIPObject, gov.nist.core.GenericObject
    public String encode() {
        return new StringBuffer(this.headerName).append(":").append(" ").append(this.value).append(Separators.NEWLINE).toString();
    }

    @Override // gov.nist.javax.sip.header.SIPHeader
    public String encodeBody() {
        return getHeaderValue();
    }

    @Override // gov.nist.javax.sip.header.SIPHeader
    public String getHeaderValue() {
        if (this.value != null) {
            return this.value;
        }
        try {
            StringBuffer stringBuffer = new StringBuffer(encode());
            while (stringBuffer.length() > 0 && stringBuffer.charAt(0) != ':') {
                stringBuffer.deleteCharAt(0);
            }
            stringBuffer.deleteCharAt(0);
            this.value = stringBuffer.toString().trim();
            return this.value;
        } catch (Exception e2) {
            return null;
        }
    }

    public void setName(String str) {
        this.headerName = str;
    }

    @Override // javax.sip.header.ExtensionHeader
    public void setValue(String str) {
        this.value = str;
    }
}

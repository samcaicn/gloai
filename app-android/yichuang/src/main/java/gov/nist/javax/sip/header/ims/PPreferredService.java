package gov.nist.javax.sip.header.ims;

import gov.nist.javax.sip.header.SIPHeader;
import java.text.ParseException;
import javax.sip.header.ExtensionHeader;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public class PPreferredService extends SIPHeader implements PPreferredServiceHeader, SIPHeaderNamesIms, ExtensionHeader {
    private String subAppIds;
    private String subServiceIds;

    public PPreferredService() {
        super("P-Preferred-Service");
    }

    protected PPreferredService(String str) {
        super("P-Preferred-Service");
    }

    @Override // gov.nist.core.GenericObject
    public Object clone() {
        return (PPreferredService) super.clone();
    }

    @Override // gov.nist.javax.sip.header.SIPHeader
    protected String encodeBody() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(ParameterNamesIms.SERVICE_ID);
        if (this.subServiceIds != null) {
            stringBuffer.append(ParameterNamesIms.SERVICE_ID_LABEL).append(".");
            stringBuffer.append(getSubserviceIdentifiers());
        } else if (this.subAppIds != null) {
            stringBuffer.append(ParameterNamesIms.APPLICATION_ID_LABEL).append(".");
            stringBuffer.append(getApplicationIdentifiers());
        }
        return stringBuffer.toString();
    }

    @Override // gov.nist.javax.sip.header.SIPObject, gov.nist.core.GenericObject
    public boolean equals(Object obj) {
        return (obj instanceof PPreferredServiceHeader) && super.equals(obj);
    }

    @Override // gov.nist.javax.sip.header.ims.PPreferredServiceHeader
    public String getApplicationIdentifiers() {
        return this.subAppIds.charAt(0) == '.' ? this.subAppIds.substring(1) : this.subAppIds;
    }

    @Override // gov.nist.javax.sip.header.ims.PPreferredServiceHeader
    public String getSubserviceIdentifiers() {
        return this.subServiceIds.charAt(0) == '.' ? this.subServiceIds.substring(1) : this.subServiceIds;
    }

    @Override // gov.nist.javax.sip.header.ims.PPreferredServiceHeader
    public void setApplicationIdentifiers(String str) {
        this.subAppIds = str;
    }

    @Override // gov.nist.javax.sip.header.ims.PPreferredServiceHeader
    public void setSubserviceIdentifiers(String str) {
        this.subServiceIds = ".".concat(str);
    }

    @Override // javax.sip.header.ExtensionHeader
    public void setValue(String str) throws ParseException {
        throw new ParseException(str, 0);
    }
}

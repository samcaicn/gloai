package gov.nist.javax.sip.address;

import gov.nist.core.GenericObject;
import gov.nist.core.NameValue;
import gov.nist.core.NameValueList;
import java.util.Iterator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public class TelephoneNumber extends NetObject {
    public static final String ISUB = "isub";
    public static final String PHONE_CONTEXT_TAG = "context-tag";
    public static final String POSTDIAL = "postdial";
    public static final String PROVIDER_TAG = "provider-tag";
    protected boolean isglobal;
    protected NameValueList parameters = new NameValueList();
    protected String phoneNumber;

    @Override // gov.nist.core.GenericObject
    public Object clone() {
        TelephoneNumber telephoneNumber = (TelephoneNumber) super.clone();
        if (this.parameters != null) {
            telephoneNumber.parameters = (NameValueList) this.parameters.clone();
        }
        return telephoneNumber;
    }

    public void deleteParm(String str) {
        this.parameters.delete(str);
    }

    @Override // gov.nist.core.GenericObject
    public String encode() {
        return encode(new StringBuffer()).toString();
    }

    @Override // gov.nist.core.GenericObject
    public StringBuffer encode(StringBuffer stringBuffer) {
        if (this.isglobal) {
            stringBuffer.append('+');
        }
        stringBuffer.append(this.phoneNumber);
        if (!this.parameters.isEmpty()) {
            stringBuffer.append(";");
            this.parameters.encode(stringBuffer);
        }
        return stringBuffer;
    }

    public String getIsdnSubaddress() {
        return (String) this.parameters.getValue("isub");
    }

    public String getParameter(String str) {
        Object value = this.parameters.getValue(str);
        if (value == null) {
            return null;
        }
        return value instanceof GenericObject ? ((GenericObject) value).encode() : value.toString();
    }

    public Iterator<String> getParameterNames() {
        return this.parameters.getNames();
    }

    public NameValueList getParameters() {
        return this.parameters;
    }

    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    public String getPostDial() {
        return (String) this.parameters.getValue("postdial");
    }

    public boolean hasIsdnSubaddress() {
        return hasParm("isub");
    }

    public boolean hasParm(String str) {
        return this.parameters.hasNameValue(str);
    }

    public boolean hasPostDial() {
        return this.parameters.getValue("postdial") != null;
    }

    public boolean isGlobal() {
        return this.isglobal;
    }

    public void removeIsdnSubaddress() {
        deleteParm("isub");
    }

    public void removeParameter(String str) {
        this.parameters.delete(str);
    }

    public void removePostDial() {
        this.parameters.delete("postdial");
    }

    public void setGlobal(boolean z) {
        this.isglobal = z;
    }

    public void setIsdnSubaddress(String str) {
        setParm("isub", str);
    }

    public void setParameter(String str, String str2) {
        this.parameters.set(new NameValue(str, str2));
    }

    public void setParameters(NameValueList nameValueList) {
        this.parameters = nameValueList;
    }

    public void setParm(String str, Object obj) {
        this.parameters.set(new NameValue(str, obj));
    }

    public void setPhoneNumber(String str) {
        this.phoneNumber = str;
    }

    public void setPostDial(String str) {
        this.parameters.set(new NameValue("postdial", str));
    }
}

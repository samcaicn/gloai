package gov.nist.javax.sip.header;

import java.text.ParseException;
import javax.sip.header.CallIdHeader;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public class CallID extends SIPHeader implements CallIdHeader {
    private static final long serialVersionUID = -6463630258703731156L;
    protected CallIdentifier callIdentifier;

    public CallID() {
        super("Call-ID");
    }

    public CallID(String str) throws IllegalArgumentException {
        super("Call-ID");
        this.callIdentifier = new CallIdentifier(str);
    }

    @Override // gov.nist.core.GenericObject
    public Object clone() {
        CallID callID = (CallID) super.clone();
        if (this.callIdentifier != null) {
            callID.callIdentifier = (CallIdentifier) this.callIdentifier.clone();
        }
        return callID;
    }

    @Override // gov.nist.javax.sip.header.SIPHeader
    public String encodeBody() {
        return encodeBody(new StringBuffer()).toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gov.nist.javax.sip.header.SIPHeader
    public StringBuffer encodeBody(StringBuffer stringBuffer) {
        if (this.callIdentifier != null) {
            this.callIdentifier.encode(stringBuffer);
        }
        return stringBuffer;
    }

    @Override // gov.nist.javax.sip.header.SIPObject, gov.nist.core.GenericObject
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CallIdHeader) {
            return getCallId().equalsIgnoreCase(((CallIdHeader) obj).getCallId());
        }
        return false;
    }

    @Override // javax.sip.header.CallIdHeader
    public String getCallId() {
        return encodeBody();
    }

    public CallIdentifier getCallIdentifer() {
        return this.callIdentifier;
    }

    @Override // javax.sip.header.CallIdHeader
    public void setCallId(String str) throws ParseException {
        try {
            this.callIdentifier = new CallIdentifier(str);
        } catch (IllegalArgumentException e2) {
            throw new ParseException(str, 0);
        }
    }

    public void setCallIdentifier(CallIdentifier callIdentifier) {
        this.callIdentifier = callIdentifier;
    }
}

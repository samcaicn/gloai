package gov.nist.javax.sip.header;

import javax.sip.InvalidArgumentException;
import javax.sip.header.AcceptHeader;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public final class Accept extends ParametersHeader implements AcceptHeader {
    private static final long serialVersionUID = -7866187924308658151L;
    protected MediaRange mediaRange;

    public Accept() {
        super("Accept");
    }

    @Override // javax.sip.header.AcceptHeader
    public boolean allowsAllContentSubTypes() {
        return this.mediaRange != null && this.mediaRange.getSubtype().compareTo("*") == 0;
    }

    @Override // javax.sip.header.AcceptHeader
    public boolean allowsAllContentTypes() {
        return this.mediaRange != null && this.mediaRange.type.compareTo("*") == 0;
    }

    @Override // gov.nist.javax.sip.header.ParametersHeader, gov.nist.core.GenericObject
    public Object clone() {
        Accept accept = (Accept) super.clone();
        if (this.mediaRange != null) {
            accept.mediaRange = (MediaRange) this.mediaRange.clone();
        }
        return accept;
    }

    @Override // gov.nist.javax.sip.header.ParametersHeader, gov.nist.javax.sip.header.SIPHeader
    protected String encodeBody() {
        return encodeBody(new StringBuffer()).toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gov.nist.javax.sip.header.SIPHeader
    public StringBuffer encodeBody(StringBuffer stringBuffer) {
        if (this.mediaRange != null) {
            this.mediaRange.encode(stringBuffer);
        }
        if (this.parameters != null && !this.parameters.isEmpty()) {
            stringBuffer.append(';');
            this.parameters.encode(stringBuffer);
        }
        return stringBuffer;
    }

    @Override // javax.sip.header.MediaType
    public String getContentSubType() {
        if (this.mediaRange == null) {
            return null;
        }
        return this.mediaRange.getSubtype();
    }

    @Override // javax.sip.header.MediaType
    public String getContentType() {
        if (this.mediaRange == null) {
            return null;
        }
        return this.mediaRange.getType();
    }

    public MediaRange getMediaRange() {
        return this.mediaRange;
    }

    @Override // javax.sip.header.AcceptHeader
    public float getQValue() {
        return getParameterAsFloat("q");
    }

    @Override // javax.sip.header.AcceptHeader
    public boolean hasQValue() {
        return super.hasParameter("q");
    }

    @Override // javax.sip.header.AcceptHeader
    public void removeQValue() {
        super.removeParameter("q");
    }

    @Override // javax.sip.header.MediaType
    public void setContentSubType(String str) {
        if (this.mediaRange == null) {
            this.mediaRange = new MediaRange();
        }
        this.mediaRange.setSubtype(str);
    }

    @Override // javax.sip.header.MediaType
    public void setContentType(String str) {
        if (this.mediaRange == null) {
            this.mediaRange = new MediaRange();
        }
        this.mediaRange.setType(str);
    }

    public void setMediaRange(MediaRange mediaRange) {
        this.mediaRange = mediaRange;
    }

    @Override // javax.sip.header.AcceptHeader
    public void setQValue(float f2) throws InvalidArgumentException {
        if (f2 == -1.0f) {
            super.removeParameter("q");
        }
        super.setParameter("q", f2);
    }
}

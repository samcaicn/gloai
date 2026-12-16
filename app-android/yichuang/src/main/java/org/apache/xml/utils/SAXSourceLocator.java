package org.apache.xml.utils;

import java.io.Serializable;
import javax.xml.transform.SourceLocator;
import org.xml.sax.Locator;
import org.xml.sax.SAXParseException;
import org.xml.sax.helpers.LocatorImpl;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class SAXSourceLocator extends LocatorImpl implements SourceLocator, Serializable {
    static final long serialVersionUID = 3181680946321164112L;
    Locator m_locator;

    public SAXSourceLocator() {
    }

    public SAXSourceLocator(Locator locator) {
        this.m_locator = locator;
        setColumnNumber(locator.getColumnNumber());
        setLineNumber(locator.getLineNumber());
        setPublicId(locator.getPublicId());
        setSystemId(locator.getSystemId());
    }

    public SAXSourceLocator(SourceLocator locator) {
        this.m_locator = null;
        setColumnNumber(locator.getColumnNumber());
        setLineNumber(locator.getLineNumber());
        setPublicId(locator.getPublicId());
        setSystemId(locator.getSystemId());
    }

    public SAXSourceLocator(SAXParseException spe) {
        setLineNumber(spe.getLineNumber());
        setColumnNumber(spe.getColumnNumber());
        setPublicId(spe.getPublicId());
        setSystemId(spe.getSystemId());
    }

    @Override // org.xml.sax.helpers.LocatorImpl, org.xml.sax.Locator, javax.xml.transform.SourceLocator
    public String getPublicId() {
        return this.m_locator == null ? super.getPublicId() : this.m_locator.getPublicId();
    }

    @Override // org.xml.sax.helpers.LocatorImpl, org.xml.sax.Locator, javax.xml.transform.SourceLocator
    public String getSystemId() {
        return this.m_locator == null ? super.getSystemId() : this.m_locator.getSystemId();
    }

    @Override // org.xml.sax.helpers.LocatorImpl, org.xml.sax.Locator, javax.xml.transform.SourceLocator
    public int getLineNumber() {
        return this.m_locator == null ? super.getLineNumber() : this.m_locator.getLineNumber();
    }

    @Override // org.xml.sax.helpers.LocatorImpl, org.xml.sax.Locator, javax.xml.transform.SourceLocator
    public int getColumnNumber() {
        return this.m_locator == null ? super.getColumnNumber() : this.m_locator.getColumnNumber();
    }
}

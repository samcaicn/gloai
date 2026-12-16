package org.apache.xml.utils;

import java.util.EmptyStackException;
import java.util.Enumeration;
import org.xml.sax.helpers.NamespaceSupport;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class NamespaceSupport2 extends NamespaceSupport {
    public static final String XMLNS = "http://www.w3.org/XML/1998/namespace";
    private Context2 currentContext;

    public NamespaceSupport2() {
        reset();
    }

    @Override // org.xml.sax.helpers.NamespaceSupport
    public void reset() {
        this.currentContext = new Context2(null);
        this.currentContext.declarePrefix("xml", "http://www.w3.org/XML/1998/namespace");
    }

    @Override // org.xml.sax.helpers.NamespaceSupport
    public void pushContext() {
        Context2 parentContext = this.currentContext;
        this.currentContext = parentContext.getChild();
        if (this.currentContext == null) {
            this.currentContext = new Context2(parentContext);
        } else {
            this.currentContext.setParent(parentContext);
        }
    }

    @Override // org.xml.sax.helpers.NamespaceSupport
    public void popContext() {
        Context2 parentContext = this.currentContext.getParent();
        if (parentContext == null) {
            throw new EmptyStackException();
        }
        this.currentContext = parentContext;
    }

    @Override // org.xml.sax.helpers.NamespaceSupport
    public boolean declarePrefix(String prefix, String uri) {
        if (prefix.equals("xml") || prefix.equals("xmlns")) {
            return false;
        }
        this.currentContext.declarePrefix(prefix, uri);
        return true;
    }

    @Override // org.xml.sax.helpers.NamespaceSupport
    public String[] processName(String qName, String[] parts, boolean isAttribute) {
        String[] name = this.currentContext.processName(qName, isAttribute);
        if (name == null) {
            return null;
        }
        System.arraycopy(name, 0, parts, 0, 3);
        return parts;
    }

    @Override // org.xml.sax.helpers.NamespaceSupport
    public String getURI(String prefix) {
        return this.currentContext.getURI(prefix);
    }

    @Override // org.xml.sax.helpers.NamespaceSupport
    public Enumeration getPrefixes() {
        return this.currentContext.getPrefixes();
    }

    @Override // org.xml.sax.helpers.NamespaceSupport
    public String getPrefix(String uri) {
        return this.currentContext.getPrefix(uri);
    }

    @Override // org.xml.sax.helpers.NamespaceSupport
    public Enumeration getPrefixes(String uri) {
        return new PrefixForUriEnumerator(this, uri, getPrefixes());
    }

    @Override // org.xml.sax.helpers.NamespaceSupport
    public Enumeration getDeclaredPrefixes() {
        return this.currentContext.getDeclaredPrefixes();
    }
}

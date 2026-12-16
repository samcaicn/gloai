package org.apache.xml.utils;

import java.util.Enumeration;
import java.util.NoSuchElementException;

/* compiled from: NamespaceSupport2.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
class PrefixForUriEnumerator implements Enumeration {
    private Enumeration allPrefixes;
    private String lookahead = null;
    private NamespaceSupport2 nsup;
    private String uri;

    /* JADX INFO: Access modifiers changed from: package-private */
    public PrefixForUriEnumerator(NamespaceSupport2 nsup, String uri, Enumeration allPrefixes) {
        this.nsup = nsup;
        this.uri = uri;
        this.allPrefixes = allPrefixes;
    }

    @Override // java.util.Enumeration
    public boolean hasMoreElements() {
        if (this.lookahead != null) {
            return true;
        }
        while (this.allPrefixes.hasMoreElements()) {
            String prefix = (String) this.allPrefixes.nextElement();
            if (this.uri.equals(this.nsup.getURI(prefix))) {
                this.lookahead = prefix;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Enumeration
    public Object nextElement() {
        if (hasMoreElements()) {
            String tmp = this.lookahead;
            this.lookahead = null;
            return tmp;
        }
        throw new NoSuchElementException();
    }
}

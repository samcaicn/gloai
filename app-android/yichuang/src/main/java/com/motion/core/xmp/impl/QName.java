package com.motion.core.xmp.impl;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class QName {
    private String localName;
    private String prefix;

    public QName(String qname) {
        int colon = qname.indexOf(58);
        if (colon >= 0) {
            this.prefix = qname.substring(0, colon);
            this.localName = qname.substring(colon + 1);
        } else {
            this.prefix = "";
            this.localName = qname;
        }
    }

    public QName(String prefix, String localName) {
        this.prefix = prefix;
        this.localName = localName;
    }

    public boolean hasPrefix() {
        return this.prefix != null && this.prefix.length() > 0;
    }

    public String getLocalName() {
        return this.localName;
    }

    public String getPrefix() {
        return this.prefix;
    }
}

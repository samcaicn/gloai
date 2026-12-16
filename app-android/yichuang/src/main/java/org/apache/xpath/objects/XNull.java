package org.apache.xpath.objects;

import org.apache.xpath.XPath;
import org.apache.xpath.XPathContext;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class XNull extends XNodeSet {
    static final long serialVersionUID = -6841683711458983005L;

    @Override // org.apache.xpath.objects.XNodeSet, org.apache.xpath.objects.XObject
    public int getType() {
        return -1;
    }

    @Override // org.apache.xpath.objects.XNodeSet, org.apache.xpath.objects.XObject
    public String getTypeString() {
        return "#CLASS_NULL";
    }

    @Override // org.apache.xpath.objects.XNodeSet, org.apache.xpath.objects.XObject
    public double num() {
        return XPath.MATCH_SCORE_QNAME;
    }

    @Override // org.apache.xpath.objects.XNodeSet, org.apache.xpath.objects.XObject
    public boolean bool() {
        return false;
    }

    @Override // org.apache.xpath.objects.XNodeSet, org.apache.xpath.objects.XObject
    public String str() {
        return "";
    }

    @Override // org.apache.xpath.objects.XObject
    public int rtf(XPathContext support) {
        return -1;
    }

    @Override // org.apache.xpath.objects.XNodeSet, org.apache.xpath.objects.XObject
    public boolean equals(XObject obj2) {
        return obj2.getType() == -1;
    }
}

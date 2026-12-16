package org.apache.xpath.objects;

import org.apache.xml.utils.XMLString;

/* compiled from: XNodeSet.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
class GreaterThanOrEqualComparator extends Comparator {
    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.apache.xpath.objects.Comparator
    public boolean compareStrings(XMLString s1, XMLString s2) {
        return s1.toDouble() >= s2.toDouble();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.apache.xpath.objects.Comparator
    public boolean compareNumbers(double n1, double n2) {
        return n1 >= n2;
    }
}

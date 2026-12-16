package org.apache.xalan.templates;

import org.apache.xpath.functions.Function2Args;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class FuncKey extends Function2Args {
    private static Boolean ISTRUE = new Boolean(true);
    static final long serialVersionUID = 9089293100115347340L;

    /* JADX WARN: Removed duplicated region for block: B:10:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00cc  */
    @Override // org.apache.xpath.functions.Function, org.apache.xpath.Expression
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.apache.xpath.objects.XObject execute(org.apache.xpath.XPathContext r24) throws javax.xml.transform.TransformerException {
        /*
            r23 = this;
            r10 = r24
            java.lang.Object r0 = r24.getOwnerObject()
            r11 = r0
            org.apache.xalan.transformer.TransformerImpl r11 = (org.apache.xalan.transformer.TransformerImpl) r11
            r12 = 0
            int r13 = r24.getCurrentNode()
            org.apache.xml.dtm.DTM r0 = r10.getDTM(r13)
            int r14 = r0.getDocumentRoot(r13)
            org.apache.xpath.Expression r1 = r23.getArg0()
            org.apache.xpath.objects.XObject r1 = r1.execute(r10)
            java.lang.String r15 = r1.str()
            org.apache.xml.utils.QName r3 = new org.apache.xml.utils.QName
            org.apache.xml.utils.PrefixResolver r1 = r24.getNamespaceContext()
            r3.<init>(r15, r1)
            org.apache.xpath.Expression r1 = r23.getArg1()
            org.apache.xpath.objects.XObject r16 = r1.execute(r10)
            r1 = 4
            int r2 = r16.getType()
            r4 = 1
            if (r1 != r2) goto L3e
            r1 = r4
            goto L3f
        L3e:
            r1 = 0
        L3f:
            org.apache.xalan.transformer.KeyManager r17 = r11.getKeyManager()
            if (r1 == 0) goto L56
            r2 = r16
            org.apache.xpath.objects.XNodeSet r2 = (org.apache.xpath.objects.XNodeSet) r2
            r2.setShouldCacheNodes(r4)
            int r5 = r2.getLength()
            if (r5 > r4) goto L56
            r1 = 0
            r18 = r1
            goto L58
        L56:
            r18 = r1
        L58:
            if (r18 == 0) goto Lcc
            r1 = 0
            org.apache.xml.dtm.DTMIterator r6 = r16.iter()
            org.apache.xpath.axes.UnionPathIterator r2 = new org.apache.xpath.axes.UnionPathIterator
            r2.<init>()
            r7 = r2
            r9 = r23
            r7.exprSetParent(r9)
        L6a:
            int r2 = r6.nextNode()
            r8 = r2
            r4 = -1
            if (r4 == r2) goto Lbe
            org.apache.xml.dtm.DTM r5 = r10.getDTM(r8)
            org.apache.xml.utils.XMLString r4 = r5.getStringValue(r8)
            if (r4 != 0) goto L7e
            r0 = r5
            goto L6a
        L7e:
            if (r1 != 0) goto L87
            java.util.Hashtable r0 = new java.util.Hashtable
            r0.<init>()
            r2 = r0
            goto L88
        L87:
            r2 = r1
        L88:
            java.lang.Object r0 = r2.get(r4)
            if (r0 == 0) goto L93
            r20 = r2
            r22 = r5
            goto Lb9
        L93:
            java.lang.Boolean r0 = org.apache.xalan.templates.FuncKey.ISTRUE
            r2.put(r4, r0)
            org.apache.xml.utils.PrefixResolver r19 = r24.getNamespaceContext()
            r0 = r17
            r1 = r24
            r20 = r2
            r2 = r14
            r21 = r4
            r22 = r5
            r5 = r19
            org.apache.xpath.objects.XNodeSet r0 = r0.getNodeSetDTMByKey(r1, r2, r3, r4, r5)
            int r1 = r24.getCurrentNode()
            r0.setRoot(r1, r10)
            r7.addIterator(r0)
        Lb9:
            r1 = r20
            r0 = r22
            goto L6a
        Lbe:
            int r2 = r24.getCurrentNode()
            r7.setRoot(r2, r10)
            org.apache.xpath.objects.XNodeSet r4 = new org.apache.xpath.objects.XNodeSet
            r4.<init>(r7)
            r1 = r4
            goto Leb
        Lcc:
            r9 = r23
            org.apache.xml.utils.XMLString r1 = r16.xstr()
            org.apache.xml.utils.PrefixResolver r2 = r24.getNamespaceContext()
            r4 = r17
            r5 = r24
            r6 = r14
            r7 = r3
            r8 = r1
            r9 = r2
            org.apache.xpath.objects.XNodeSet r2 = r4.getNodeSetDTMByKey(r5, r6, r7, r8, r9)
            int r4 = r24.getCurrentNode()
            r2.setRoot(r4, r10)
            r1 = r2
        Leb:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.xalan.templates.FuncKey.execute(org.apache.xpath.XPathContext):org.apache.xpath.objects.XObject");
    }
}

package org.apache.xalan.transformer;

import javax.xml.transform.TransformerException;
import org.apache.xalan.templates.ElemNumber;
import org.apache.xml.dtm.DTM;
import org.apache.xpath.NodeSetDTM;
import org.apache.xpath.XPathContext;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class Counter {
    static final int MAXCOUNTNODES = 500;
    NodeSetDTM m_countNodes;
    int m_countResult;
    ElemNumber m_numberElem;
    int m_countNodesStartCount = 0;
    int m_fromNode = -1;

    /* JADX INFO: Access modifiers changed from: package-private */
    public Counter(ElemNumber numberElem, NodeSetDTM countNodes) throws TransformerException {
        this.m_countNodes = countNodes;
        this.m_numberElem = numberElem;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getPreviouslyCounted(XPathContext support, int node) {
        int n = this.m_countNodes.size();
        this.m_countResult = 0;
        int i = n - 1;
        while (true) {
            if (i < 0) {
                break;
            }
            int countedNode = this.m_countNodes.elementAt(i);
            if (node == countedNode) {
                this.m_countResult = i + 1 + this.m_countNodesStartCount;
                break;
            }
            DTM dtm = support.getDTM(countedNode);
            if (dtm.isNodeAfter(countedNode, node)) {
                break;
            }
            i--;
        }
        int i2 = this.m_countResult;
        return i2;
    }

    int getLast() {
        int size = this.m_countNodes.size();
        if (size > 0) {
            return this.m_countNodes.elementAt(size - 1);
        }
        return -1;
    }
}

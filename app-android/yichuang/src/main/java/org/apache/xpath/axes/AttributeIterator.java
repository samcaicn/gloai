package org.apache.xpath.axes;

import javax.xml.transform.TransformerException;
import org.apache.xpath.compiler.Compiler;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class AttributeIterator extends ChildTestIterator {
    static final long serialVersionUID = -8417986700712229686L;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AttributeIterator(Compiler compiler, int opPos, int analysis) throws TransformerException {
        super(compiler, opPos, analysis);
    }

    @Override // org.apache.xpath.axes.ChildTestIterator, org.apache.xpath.axes.BasicTestIterator
    protected int getNextNode() {
        int nextAttribute;
        if (-1 == this.m_lastFetched) {
            nextAttribute = this.m_cdtm.getFirstAttribute(this.m_context);
        } else {
            nextAttribute = this.m_cdtm.getNextAttribute(this.m_lastFetched);
        }
        this.m_lastFetched = nextAttribute;
        return this.m_lastFetched;
    }

    @Override // org.apache.xpath.axes.ChildTestIterator, org.apache.xpath.axes.LocPathIterator, org.apache.xml.dtm.DTMIterator
    public int getAxis() {
        return 2;
    }
}

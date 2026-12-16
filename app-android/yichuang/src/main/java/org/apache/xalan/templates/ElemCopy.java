package org.apache.xalan.templates;

import javax.xml.transform.TransformerException;
import org.apache.xalan.serialize.SerializerUtils;
import org.apache.xalan.transformer.ClonerToResultTree;
import org.apache.xalan.transformer.TransformerImpl;
import org.apache.xml.dtm.DTM;
import org.apache.xml.serializer.SerializationHandler;
import org.apache.xpath.XPathContext;
import org.xml.sax.SAXException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class ElemCopy extends ElemUse {
    static final long serialVersionUID = 5478580783896941384L;

    @Override // org.apache.xalan.templates.ElemTemplateElement
    public int getXSLToken() {
        return 9;
    }

    @Override // org.apache.xalan.templates.ElemTemplateElement, org.apache.xml.utils.UnImplNode, org.w3c.dom.Node
    public String getNodeName() {
        return Constants.ELEMNAME_COPY_STRING;
    }

    @Override // org.apache.xalan.templates.ElemUse, org.apache.xalan.templates.ElemTemplateElement
    public void execute(TransformerImpl transformer) throws TransformerException {
        XPathContext xctxt = transformer.getXPathContext();
        try {
            try {
                int sourceNode = xctxt.getCurrentNode();
                xctxt.pushCurrentNode(sourceNode);
                DTM dtm = xctxt.getDTM(sourceNode);
                short nodeType = dtm.getNodeType(sourceNode);
                if (9 != nodeType && 11 != nodeType) {
                    SerializationHandler rthandler = transformer.getSerializationHandler();
                    ClonerToResultTree.cloneToResultTree(sourceNode, nodeType, dtm, rthandler, false);
                    if (1 == nodeType) {
                        super.execute(transformer);
                        SerializerUtils.processNSDecls(rthandler, sourceNode, nodeType, dtm);
                        transformer.executeChildTemplates((ElemTemplateElement) this, true);
                        String ns = dtm.getNamespaceURI(sourceNode);
                        String localName = dtm.getLocalName(sourceNode);
                        transformer.getResultTreeHandler().endElement(ns, localName, dtm.getNodeName(sourceNode));
                    }
                } else {
                    super.execute(transformer);
                    transformer.executeChildTemplates((ElemTemplateElement) this, true);
                }
            } catch (SAXException se) {
                throw new TransformerException(se);
            }
        } finally {
            xctxt.popCurrentNode();
        }
    }
}

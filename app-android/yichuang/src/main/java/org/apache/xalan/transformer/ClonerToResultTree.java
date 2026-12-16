package org.apache.xalan.transformer;

import javax.xml.transform.TransformerException;
import org.apache.xalan.serialize.SerializerUtils;
import org.apache.xml.dtm.DTM;
import org.apache.xml.serializer.SerializationHandler;
import org.apache.xml.utils.XMLString;
import org.xml.sax.SAXException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class ClonerToResultTree {
    public static void cloneToResultTree(int node, int nodeType, DTM dtm, SerializationHandler rth, boolean shouldCloneAttributes) throws TransformerException {
        try {
            switch (nodeType) {
                case 1:
                    String ns = dtm.getNamespaceURI(node);
                    if (ns == null) {
                        ns = "";
                    }
                    String localName = dtm.getLocalName(node);
                    rth.startElement(ns, localName, dtm.getNodeNameX(node));
                    if (shouldCloneAttributes) {
                        SerializerUtils.addAttributes(rth, node);
                        SerializerUtils.processNSDecls(rth, node, nodeType, dtm);
                        return;
                    }
                    return;
                case 2:
                    SerializerUtils.addAttribute(rth, node);
                    return;
                case 3:
                    dtm.dispatchCharactersEvents(node, rth, false);
                    return;
                case 4:
                    rth.startCDATA();
                    dtm.dispatchCharactersEvents(node, rth, false);
                    rth.endCDATA();
                    return;
                case 5:
                    rth.entityReference(dtm.getNodeNameX(node));
                    return;
                case 6:
                case 10:
                case 12:
                default:
                    throw new TransformerException("Can't clone node: " + dtm.getNodeName(node));
                case 7:
                    rth.processingInstruction(dtm.getNodeNameX(node), dtm.getNodeValue(node));
                    return;
                case 8:
                    XMLString xstr = dtm.getStringValue(node);
                    xstr.dispatchAsComment(rth);
                    return;
                case 9:
                case 11:
                    return;
                case 13:
                    SerializerUtils.processNSDecls(rth, node, 13, dtm);
                    return;
            }
        } catch (SAXException se) {
            throw new TransformerException(se);
        }
    }
}

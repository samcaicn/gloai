package org.apache.xalan.processor;

import java.util.Vector;
import org.apache.xalan.templates.Stylesheet;
import org.apache.xalan.templates.WhiteSpaceInfo;
import org.apache.xpath.XPath;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class ProcessorStripSpace extends ProcessorPreserveSpace {
    static final long serialVersionUID = -5594493198637899591L;

    @Override // org.apache.xalan.processor.ProcessorPreserveSpace, org.apache.xalan.processor.XSLTElementProcessor
    public void startElement(StylesheetHandler handler, String uri, String localName, String rawName, Attributes attributes) throws SAXException {
        Stylesheet thisSheet = handler.getStylesheet();
        WhitespaceInfoPaths paths = new WhitespaceInfoPaths(thisSheet);
        setPropertiesFromAttributes(handler, rawName, attributes, paths);
        Vector xpaths = paths.getElements();
        for (int i = 0; i < xpaths.size(); i++) {
            WhiteSpaceInfo wsi = new WhiteSpaceInfo((XPath) xpaths.elementAt(i), true, thisSheet);
            wsi.setUid(handler.nextUid());
            thisSheet.setStripSpaces(wsi);
        }
        paths.clearElements();
    }
}

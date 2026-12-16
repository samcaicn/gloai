package org.apache.xalan.processor;

import org.apache.xalan.templates.ElemTemplateElement;
import org.apache.xalan.templates.ElemText;
import org.xml.sax.SAXException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class ProcessorText extends ProcessorTemplateElem {
    static final long serialVersionUID = 5170229307201307523L;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.xalan.processor.ProcessorTemplateElem
    public void appendAndPush(StylesheetHandler handler, ElemTemplateElement elem) throws SAXException {
        ProcessorCharacters charProcessor = (ProcessorCharacters) handler.getProcessorFor(null, "text()", "text");
        charProcessor.setXslTextElement((ElemText) elem);
        ElemTemplateElement parent = handler.getElemTemplateElement();
        parent.appendChild(elem);
        elem.setDOMBackPointer(handler.getOriginatingNode());
    }

    @Override // org.apache.xalan.processor.ProcessorTemplateElem, org.apache.xalan.processor.XSLTElementProcessor
    public void endElement(StylesheetHandler handler, String uri, String localName, String rawName) throws SAXException {
        ProcessorCharacters charProcessor = (ProcessorCharacters) handler.getProcessorFor(null, "text()", "text");
        charProcessor.setXslTextElement(null);
    }
}

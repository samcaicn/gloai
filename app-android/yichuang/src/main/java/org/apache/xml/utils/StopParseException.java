package org.apache.xml.utils;

import org.xml.sax.SAXException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class StopParseException extends SAXException {
    static final long serialVersionUID = 210102479218258961L;

    /* JADX INFO: Access modifiers changed from: package-private */
    public StopParseException() {
        super("Stylesheet PIs found, stop the parse");
    }
}

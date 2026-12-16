package org.apache.xml.serializer.dom3;

import org.w3c.dom.DOMError;
import org.w3c.dom.DOMErrorHandler;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
final class DOMErrorHandlerImpl implements DOMErrorHandler {
    DOMErrorHandlerImpl() {
    }

    @Override // org.w3c.dom.DOMErrorHandler
    public boolean handleError(DOMError error) {
        boolean fail = true;
        String severity = null;
        if (error.getSeverity() == 1) {
            fail = false;
            severity = "[Warning]";
        } else if (error.getSeverity() == 2) {
            severity = "[Error]";
        } else if (error.getSeverity() == 3) {
            severity = "[Fatal Error]";
        }
        System.err.println(severity + ": " + error.getMessage() + "\t");
        System.err.println("Type : " + error.getType() + "\tRelated Data: " + error.getRelatedData() + "\tRelated Exception: " + error.getRelatedException());
        return fail;
    }
}

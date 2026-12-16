package org.apache.xalan.processor;

import java.util.Vector;
import org.apache.xalan.templates.Stylesheet;
import org.apache.xalan.templates.WhiteSpaceInfo;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class WhitespaceInfoPaths extends WhiteSpaceInfo {
    static final long serialVersionUID = 5954766719577516723L;
    private Vector m_elements;

    public void setElements(Vector elems) {
        this.m_elements = elems;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Vector getElements() {
        return this.m_elements;
    }

    public void clearElements() {
        this.m_elements = null;
    }

    public WhitespaceInfoPaths(Stylesheet thisSheet) {
        super(thisSheet);
        setStylesheet(thisSheet);
    }
}

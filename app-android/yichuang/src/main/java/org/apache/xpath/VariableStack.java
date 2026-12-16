package org.apache.xpath;

import javax.xml.transform.TransformerException;
import org.apache.xalan.res.XSLMessages;
import org.apache.xml.dtm.DTMFilter;
import org.apache.xpath.axes.WalkerFactory;
import org.apache.xpath.objects.XObject;
import org.apache.xpath.res.XPATHErrorResources;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class VariableStack implements Cloneable {
    public static final int CLEARLIMITATION = 1024;
    private static XObject[] m_nulls = new XObject[1024];
    private int _currentFrameBottom;
    int _frameTop;
    int[] _links;
    int _linksTop;
    XObject[] _stackFrames;

    public VariableStack() {
        reset();
    }

    public VariableStack(int initStackSize) {
        reset(initStackSize, initStackSize * 2);
    }

    public synchronized Object clone() throws CloneNotSupportedException {
        VariableStack vs;
        vs = (VariableStack) super.clone();
        vs._stackFrames = (XObject[]) this._stackFrames.clone();
        vs._links = (int[]) this._links.clone();
        return vs;
    }

    public XObject elementAt(int i) {
        return this._stackFrames[i];
    }

    public int size() {
        return this._frameTop;
    }

    public void reset() {
        int linksSize = this._links == null ? 4096 : this._links.length;
        int varArraySize = this._stackFrames == null ? WalkerFactory.BIT_ANCESTOR : this._stackFrames.length;
        reset(linksSize, varArraySize);
    }

    protected void reset(int linksSize, int varArraySize) {
        this._frameTop = 0;
        this._linksTop = 0;
        if (this._links == null) {
            this._links = new int[linksSize];
        }
        int[] iArr = this._links;
        int i = this._linksTop;
        this._linksTop = i + 1;
        iArr[i] = 0;
        this._stackFrames = new XObject[varArraySize];
    }

    public void setStackFrame(int sf) {
        this._currentFrameBottom = sf;
    }

    public int getStackFrame() {
        return this._currentFrameBottom;
    }

    public int link(int size) {
        this._currentFrameBottom = this._frameTop;
        this._frameTop += size;
        if (this._frameTop >= this._stackFrames.length) {
            XObject[] newsf = new XObject[this._stackFrames.length + 4096 + size];
            System.arraycopy(this._stackFrames, 0, newsf, 0, this._stackFrames.length);
            this._stackFrames = newsf;
        }
        if (this._linksTop + 1 >= this._links.length) {
            int[] newlinks = new int[this._links.length + DTMFilter.SHOW_NOTATION];
            System.arraycopy(this._links, 0, newlinks, 0, this._links.length);
            this._links = newlinks;
        }
        int[] newlinks2 = this._links;
        int i = this._linksTop;
        this._linksTop = i + 1;
        newlinks2[i] = this._currentFrameBottom;
        return this._currentFrameBottom;
    }

    public void unlink() {
        int[] iArr = this._links;
        int i = this._linksTop - 1;
        this._linksTop = i;
        this._frameTop = iArr[i];
        this._currentFrameBottom = this._links[this._linksTop - 1];
    }

    public void unlink(int currentFrame) {
        int[] iArr = this._links;
        int i = this._linksTop - 1;
        this._linksTop = i;
        this._frameTop = iArr[i];
        this._currentFrameBottom = currentFrame;
    }

    public void setLocalVariable(int index, XObject val) {
        this._stackFrames[this._currentFrameBottom + index] = val;
    }

    public void setLocalVariable(int index, XObject val, int stackFrame) {
        this._stackFrames[index + stackFrame] = val;
    }

    public XObject getLocalVariable(XPathContext xctxt, int index) throws TransformerException {
        int index2 = index + this._currentFrameBottom;
        XObject val = this._stackFrames[index2];
        if (val == null) {
            throw new TransformerException(XSLMessages.createXPATHMessage(XPATHErrorResources.ER_VARIABLE_ACCESSED_BEFORE_BIND, null), xctxt.getSAXLocator());
        }
        if (val.getType() == 600) {
            XObject[] xObjectArr = this._stackFrames;
            XObject execute = val.execute(xctxt);
            xObjectArr[index2] = execute;
            return execute;
        }
        return val;
    }

    public XObject getLocalVariable(int index, int frame) throws TransformerException {
        XObject val = this._stackFrames[index + frame];
        return val;
    }

    public XObject getLocalVariable(XPathContext xctxt, int index, boolean destructiveOK) throws TransformerException {
        int index2 = index + this._currentFrameBottom;
        XObject val = this._stackFrames[index2];
        if (val == null) {
            throw new TransformerException(XSLMessages.createXPATHMessage(XPATHErrorResources.ER_VARIABLE_ACCESSED_BEFORE_BIND, null), xctxt.getSAXLocator());
        }
        if (val.getType() != 600) {
            return destructiveOK ? val : val.getFresh();
        }
        XObject[] xObjectArr = this._stackFrames;
        XObject execute = val.execute(xctxt);
        xObjectArr[index2] = execute;
        return execute;
    }

    public boolean isLocalSet(int index) throws TransformerException {
        return this._stackFrames[this._currentFrameBottom + index] != null;
    }

    public void clearLocalSlots(int start, int len) {
        System.arraycopy(m_nulls, 0, this._stackFrames, start + this._currentFrameBottom, len);
    }

    public void setGlobalVariable(int index, XObject val) {
        this._stackFrames[index] = val;
    }

    public XObject getGlobalVariable(XPathContext xctxt, int index) throws TransformerException {
        XObject val = this._stackFrames[index];
        if (val.getType() == 600) {
            XObject[] xObjectArr = this._stackFrames;
            XObject execute = val.execute(xctxt);
            xObjectArr[index] = execute;
            return execute;
        }
        return val;
    }

    public XObject getGlobalVariable(XPathContext xctxt, int index, boolean destructiveOK) throws TransformerException {
        XObject val = this._stackFrames[index];
        if (val.getType() != 600) {
            return destructiveOK ? val : val.getFresh();
        }
        XObject[] xObjectArr = this._stackFrames;
        XObject execute = val.execute(xctxt);
        xObjectArr[index] = execute;
        return execute;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x003a, code lost:
    
        r1 = r2.getParentElem();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.apache.xpath.objects.XObject getVariableOrParam(org.apache.xpath.XPathContext r6, org.apache.xml.utils.QName r7) throws javax.xml.transform.TransformerException {
        /*
            r5 = this;
            org.apache.xml.utils.PrefixResolver r0 = r6.getNamespaceContext()
            boolean r1 = r0 instanceof org.apache.xalan.templates.ElemTemplateElement
            if (r1 == 0) goto L52
            r1 = r0
            org.apache.xalan.templates.ElemTemplateElement r1 = (org.apache.xalan.templates.ElemTemplateElement) r1
            boolean r2 = r1 instanceof org.apache.xalan.templates.Stylesheet
            if (r2 != 0) goto L3f
        L10:
            org.w3c.dom.Node r2 = r1.getParentNode()
            boolean r2 = r2 instanceof org.apache.xalan.templates.Stylesheet
            if (r2 != 0) goto L3f
            r2 = r1
        L19:
            org.apache.xalan.templates.ElemTemplateElement r3 = r1.getPreviousSiblingElem()
            r1 = r3
            if (r3 == 0) goto L3a
            boolean r3 = r1 instanceof org.apache.xalan.templates.ElemVariable
            if (r3 == 0) goto L19
            r3 = r1
            org.apache.xalan.templates.ElemVariable r3 = (org.apache.xalan.templates.ElemVariable) r3
            org.apache.xml.utils.QName r4 = r3.getName()
            boolean r4 = r4.equals(r7)
            if (r4 == 0) goto L19
            int r4 = r3.getIndex()
            org.apache.xpath.objects.XObject r4 = r5.getLocalVariable(r6, r4)
            return r4
        L3a:
            org.apache.xalan.templates.ElemTemplateElement r1 = r2.getParentElem()
            goto L10
        L3f:
            org.apache.xalan.templates.StylesheetRoot r2 = r1.getStylesheetRoot()
            org.apache.xalan.templates.ElemVariable r2 = r2.getVariableOrParamComposed(r7)
            if (r2 == 0) goto L52
            int r3 = r2.getIndex()
            org.apache.xpath.objects.XObject r3 = r5.getGlobalVariable(r6, r3)
            return r3
        L52:
            javax.xml.transform.TransformerException r1 = new javax.xml.transform.TransformerException
            java.lang.String r2 = r7.toString()
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r3 = "ER_VAR_NOT_RESOLVABLE"
            java.lang.String r2 = org.apache.xalan.res.XSLMessages.createXPATHMessage(r3, r2)
            r1.<init>(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.xpath.VariableStack.getVariableOrParam(org.apache.xpath.XPathContext, org.apache.xml.utils.QName):org.apache.xpath.objects.XObject");
    }
}

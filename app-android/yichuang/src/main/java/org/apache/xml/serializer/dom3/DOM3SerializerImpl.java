package org.apache.xml.serializer.dom3;

import java.io.IOException;
import org.apache.xml.serializer.DOM3Serializer;
import org.apache.xml.serializer.SerializationHandler;
import org.apache.xml.serializer.utils.WrappedRuntimeException;
import org.w3c.dom.DOMErrorHandler;
import org.w3c.dom.Node;
import org.w3c.dom.ls.LSSerializerFilter;
import org.xml.sax.SAXException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public final class DOM3SerializerImpl implements DOM3Serializer {
    private DOMErrorHandler fErrorHandler;
    private String fNewLine;
    private SerializationHandler fSerializationHandler;
    private LSSerializerFilter fSerializerFilter;

    public DOM3SerializerImpl(SerializationHandler handler) {
        this.fSerializationHandler = handler;
    }

    @Override // org.apache.xml.serializer.DOM3Serializer
    public DOMErrorHandler getErrorHandler() {
        return this.fErrorHandler;
    }

    @Override // org.apache.xml.serializer.DOM3Serializer
    public LSSerializerFilter getNodeFilter() {
        return this.fSerializerFilter;
    }

    public char[] getNewLine() {
        if (this.fNewLine != null) {
            return this.fNewLine.toCharArray();
        }
        return null;
    }

    @Override // org.apache.xml.serializer.DOM3Serializer
    public void serializeDOM3(Node node) throws IOException {
        try {
            DOM3TreeWalker walker = new DOM3TreeWalker(this.fSerializationHandler, this.fErrorHandler, this.fSerializerFilter, this.fNewLine);
            walker.traverse(node);
        } catch (SAXException se) {
            throw new WrappedRuntimeException(se);
        }
    }

    @Override // org.apache.xml.serializer.DOM3Serializer
    public void setErrorHandler(DOMErrorHandler handler) {
        this.fErrorHandler = handler;
    }

    @Override // org.apache.xml.serializer.DOM3Serializer
    public void setNodeFilter(LSSerializerFilter filter) {
        this.fSerializerFilter = filter;
    }

    public void setSerializationHandler(SerializationHandler handler) {
        this.fSerializationHandler = handler;
    }

    @Override // org.apache.xml.serializer.DOM3Serializer
    public void setNewLine(char[] newLine) {
        this.fNewLine = newLine != null ? new String(newLine) : null;
    }
}

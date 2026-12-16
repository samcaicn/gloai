package org.apache.xml.serializer.dom3;

import java.io.OutputStream;
import java.io.Writer;
import org.w3c.dom.ls.LSOutput;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
final class DOMOutputImpl implements LSOutput {
    private Writer fCharStream = null;
    private OutputStream fByteStream = null;
    private String fSystemId = null;
    private String fEncoding = null;

    DOMOutputImpl() {
    }

    @Override // org.w3c.dom.ls.LSOutput
    public Writer getCharacterStream() {
        return this.fCharStream;
    }

    @Override // org.w3c.dom.ls.LSOutput
    public void setCharacterStream(Writer characterStream) {
        this.fCharStream = characterStream;
    }

    @Override // org.w3c.dom.ls.LSOutput
    public OutputStream getByteStream() {
        return this.fByteStream;
    }

    @Override // org.w3c.dom.ls.LSOutput
    public void setByteStream(OutputStream byteStream) {
        this.fByteStream = byteStream;
    }

    @Override // org.w3c.dom.ls.LSOutput
    public String getSystemId() {
        return this.fSystemId;
    }

    @Override // org.w3c.dom.ls.LSOutput
    public void setSystemId(String systemId) {
        this.fSystemId = systemId;
    }

    @Override // org.w3c.dom.ls.LSOutput
    public String getEncoding() {
        return this.fEncoding;
    }

    @Override // org.w3c.dom.ls.LSOutput
    public void setEncoding(String encoding) {
        this.fEncoding = encoding;
    }
}

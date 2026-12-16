package org.apache.xml.serializer;

import java.io.IOException;
import java.io.OutputStream;
import java.io.Writer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
class WriterToASCI extends Writer implements WriterChain {
    private final OutputStream m_os;

    public WriterToASCI(OutputStream os) {
        this.m_os = os;
    }

    @Override // java.io.Writer, org.apache.xml.serializer.WriterChain
    public void write(char[] chars, int start, int length) throws IOException {
        int n = length + start;
        for (int i = start; i < n; i++) {
            this.m_os.write(chars[i]);
        }
    }

    @Override // java.io.Writer, org.apache.xml.serializer.WriterChain
    public void write(int c) throws IOException {
        this.m_os.write(c);
    }

    @Override // java.io.Writer, org.apache.xml.serializer.WriterChain
    public void write(String s) throws IOException {
        int n = s.length();
        for (int i = 0; i < n; i++) {
            this.m_os.write(s.charAt(i));
        }
    }

    @Override // java.io.Writer, java.io.Flushable, org.apache.xml.serializer.WriterChain
    public void flush() throws IOException {
        this.m_os.flush();
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable, org.apache.xml.serializer.WriterChain
    public void close() throws IOException {
        this.m_os.close();
    }

    @Override // org.apache.xml.serializer.WriterChain
    public OutputStream getOutputStream() {
        return this.m_os;
    }

    @Override // org.apache.xml.serializer.WriterChain
    public Writer getWriter() {
        return null;
    }
}

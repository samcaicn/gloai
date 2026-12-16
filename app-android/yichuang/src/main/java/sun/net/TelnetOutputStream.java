package sun.net;

import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class TelnetOutputStream extends BufferedOutputStream {
    public boolean binaryMode;
    boolean seenCR;
    boolean stickyCRLF;

    public TelnetOutputStream(OutputStream fd, boolean binary) {
        super(fd);
        this.stickyCRLF = false;
        this.seenCR = false;
        this.binaryMode = false;
        this.binaryMode = binary;
    }

    public void setStickyCRLF(boolean on) {
        this.stickyCRLF = on;
    }

    @Override // java.io.BufferedOutputStream, java.io.FilterOutputStream, java.io.OutputStream
    public void write(int c) throws IOException {
        if (this.binaryMode) {
            super.write(c);
            return;
        }
        if (this.seenCR) {
            if (c != 10) {
                super.write(0);
            }
            super.write(c);
            if (c != 13) {
                this.seenCR = false;
                return;
            }
            return;
        }
        if (c == 10) {
            super.write(13);
            super.write(10);
            return;
        }
        if (c == 13) {
            if (this.stickyCRLF) {
                this.seenCR = true;
            } else {
                super.write(13);
                c = 0;
            }
        }
        super.write(c);
    }

    @Override // java.io.BufferedOutputStream, java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bytes, int off, int length) throws IOException {
        if (this.binaryMode) {
            super.write(bytes, off, length);
            return;
        }
        while (true) {
            length--;
            if (length >= 0) {
                write(bytes[off]);
                off++;
            } else {
                return;
            }
        }
    }
}

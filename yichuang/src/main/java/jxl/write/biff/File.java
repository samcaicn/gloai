package jxl.write.biff;

import common.Logger;
import java.io.OutputStream;
import jxl.WorkbookSettings;
import jxl.biff.ByteData;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class File {
    public static /* synthetic */ Class class$jxl$write$biff$File;
    private static Logger logger;
    private int arrayGrowSize;
    private byte[] data;
    private int initialFileSize;
    private OutputStream outputStream;
    private int pos = 0;
    public jxl.read.biff.CompoundFile readCompoundFile;
    private WorkbookSettings workbookSettings;

    static {
        Class cls = class$jxl$write$biff$File;
        if (cls == null) {
            cls = class$("jxl.write.biff.File");
            class$jxl$write$biff$File = cls;
        }
        logger = Logger.getLogger(cls);
    }

    public File(OutputStream outputStream, WorkbookSettings workbookSettings, jxl.read.biff.CompoundFile compoundFile) {
        this.initialFileSize = workbookSettings.getInitialFileSize();
        this.arrayGrowSize = workbookSettings.getArrayGrowSize();
        this.data = new byte[this.initialFileSize];
        this.outputStream = outputStream;
        this.workbookSettings = workbookSettings;
        this.readCompoundFile = compoundFile;
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw new NoClassDefFoundError(e.getMessage());
        }
    }

    public void close(boolean z) {
        new CompoundFile(this.data, this.pos, this.outputStream, this.readCompoundFile).write();
        this.outputStream.flush();
        if (z) {
            this.outputStream.close();
        }
        this.data = null;
        if (this.workbookSettings.getGCDisabled()) {
            return;
        }
        System.gc();
    }

    public int getPos() {
        return this.pos;
    }

    public void setData(byte[] bArr, int i2) {
        System.arraycopy(bArr, 0, this.data, i2, bArr.length);
    }

    public void setOutputFile(OutputStream outputStream) {
        if (this.data != null) {
            logger.warn("Rewriting a workbook with non-empty data");
        }
        this.outputStream = outputStream;
        this.data = new byte[this.initialFileSize];
        this.pos = 0;
    }

    public void write(ByteData byteData) {
        try {
            byte[] bytes = byteData.getBytes();
            while (true) {
                int i2 = this.pos;
                int length = bytes.length + i2;
                byte[] bArr = this.data;
                if (length > bArr.length) {
                    byte[] bArr2 = new byte[bArr.length + this.arrayGrowSize];
                    System.arraycopy(bArr, 0, bArr2, 0, i2);
                    this.data = bArr2;
                } else {
                    System.arraycopy(bytes, 0, bArr, i2, bytes.length);
                    this.pos += bytes.length;
                    return;
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
            throw new RuntimeException(th);
        }
    }
}

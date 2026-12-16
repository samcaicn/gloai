package jxl.write.biff;

import jxl.biff.IntegerHelper;
import jxl.biff.Type;
import jxl.biff.WritableRecordData;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class BookboolRecord extends WritableRecordData {
    private byte[] data;
    private boolean externalLink;

    public BookboolRecord(boolean z) {
        super(Type.BOOKBOOL);
        this.externalLink = z;
        byte[] bArr = new byte[2];
        this.data = bArr;
        if (z) {
            return;
        }
        IntegerHelper.getTwoBytes(1, bArr, 0);
    }

    @Override // jxl.biff.WritableRecordData
    public byte[] getData() {
        return this.data;
    }
}

package jxl.write.biff;

import jxl.biff.IntegerHelper;
import jxl.biff.StringHelper;
import jxl.biff.Type;
import jxl.biff.WritableRecordData;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class FooterRecord extends WritableRecordData {
    private byte[] data;
    private String footer;

    public FooterRecord(String str) {
        super(Type.FOOTER);
        this.footer = str;
    }

    @Override // jxl.biff.WritableRecordData
    public byte[] getData() {
        String str = this.footer;
        if (str != null && str.length() != 0) {
            this.data = new byte[(this.footer.length() * 2) + 3];
            IntegerHelper.getTwoBytes(this.footer.length(), this.data, 0);
            byte[] bArr = this.data;
            bArr[2] = 1;
            StringHelper.getUnicodeBytes(this.footer, bArr, 3);
            return this.data;
        }
        byte[] bArr2 = new byte[0];
        this.data = bArr2;
        return bArr2;
    }

    public FooterRecord(FooterRecord footerRecord) {
        super(Type.FOOTER);
        this.footer = footerRecord.footer;
    }
}

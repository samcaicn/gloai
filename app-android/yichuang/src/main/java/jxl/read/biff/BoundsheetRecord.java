package jxl.read.biff;

import java.io.UnsupportedEncodingException;
import jxl.biff.IntegerHelper;
import jxl.biff.RecordData;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class BoundsheetRecord extends RecordData {
    public static Biff7 biff7 = new Biff7();
    private int length;
    private String name;
    private int offset;
    private byte typeFlag;
    private byte visibilityFlag;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class Biff7 {
        private Biff7() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BoundsheetRecord(Record record) {
        super(record);
        byte[] data = getRecord().getData();
        this.offset = IntegerHelper.getInt(data[0], data[1], data[2], data[3]);
        this.typeFlag = data[5];
        this.visibilityFlag = data[4];
        int i2 = data[6];
        this.length = i2;
        if (data[7] == 0) {
            byte[] bArr = new byte[i2];
            System.arraycopy(data, 8, bArr, 0, i2);
            this.name = new String(bArr);
        } else {
            byte[] bArr2 = new byte[i2 * 2];
            System.arraycopy(data, 8, bArr2, 0, i2 * 2);
            try {
                this.name = new String(bArr2, "UnicodeLittle");
            } catch (UnsupportedEncodingException unused) {
                this.name = "Error";
            }
        }
    }

    public String getName() {
        return this.name;
    }

    public boolean isChart() {
        return this.typeFlag == 2;
    }

    public boolean isHidden() {
        return this.visibilityFlag != 0;
    }

    public boolean isSheet() {
        return this.typeFlag == 0;
    }

    public BoundsheetRecord(Record record, Biff7 biff72) {
        super(record);
        byte[] data = getRecord().getData();
        this.offset = IntegerHelper.getInt(data[0], data[1], data[2], data[3]);
        this.typeFlag = data[5];
        this.visibilityFlag = data[4];
        int i2 = data[6];
        this.length = i2;
        byte[] bArr = new byte[i2];
        System.arraycopy(data, 7, bArr, 0, i2);
        this.name = new String(bArr);
    }
}

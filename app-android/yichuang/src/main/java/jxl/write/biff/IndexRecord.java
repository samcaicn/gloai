package jxl.write.biff;

import jxl.biff.IntegerHelper;
import jxl.biff.Type;
import jxl.biff.WritableRecordData;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class IndexRecord extends WritableRecordData {
    private int blocks;
    private int bofPosition;
    private byte[] data;
    private int dataPos;
    private int rows;

    public IndexRecord(int i2, int i3, int i4) {
        super(Type.INDEX);
        this.bofPosition = i2;
        this.rows = i3;
        this.blocks = i4;
        this.data = new byte[(i4 * 4) + 16];
        this.dataPos = 16;
    }

    public void addBlockPosition(int i2) {
        IntegerHelper.getFourBytes(i2 - this.bofPosition, this.data, this.dataPos);
        this.dataPos += 4;
    }

    @Override // jxl.biff.WritableRecordData
    public byte[] getData() {
        IntegerHelper.getFourBytes(this.rows, this.data, 8);
        return this.data;
    }

    public void setDataStartPosition(int i2) {
        IntegerHelper.getFourBytes(i2 - this.bofPosition, this.data, 12);
    }
}

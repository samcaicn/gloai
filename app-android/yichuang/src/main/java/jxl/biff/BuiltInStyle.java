package jxl.biff;

import io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheRequest;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class BuiltInStyle extends WritableRecordData {
    private int styleNumber;
    private int xfIndex;

    public BuiltInStyle(int i2, int i3) {
        super(Type.STYLE);
        this.xfIndex = i2;
        this.styleNumber = i3;
    }

    @Override // jxl.biff.WritableRecordData
    public byte[] getData() {
        IntegerHelper.getTwoBytes(this.xfIndex, r0, 0);
        byte[] bArr = {0, (byte) (bArr[1] | DefaultBinaryMemcacheRequest.REQUEST_MAGIC_BYTE), (byte) this.styleNumber, -1};
        return bArr;
    }
}

package jxl.biff.formula;

import jxl.biff.IntegerHelper;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class Name extends Operand implements ParsedThing {
    @Override // jxl.biff.formula.ParseItem
    public byte[] getBytes() {
        return new byte[6];
    }

    @Override // jxl.biff.formula.ParseItem
    public void getString(StringBuffer stringBuffer) {
        stringBuffer.append("[Name record not implemented]");
    }

    @Override // jxl.biff.formula.ParsedThing
    public int read(byte[] bArr, int i2) {
        IntegerHelper.getInt(bArr[i2], bArr[i2 + 1]);
        IntegerHelper.getInt(bArr[i2 + 2], bArr[i2 + 3]);
        return 6;
    }
}

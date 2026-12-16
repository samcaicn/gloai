package jxl.biff.formula;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class BooleanValue extends Operand implements ParsedThing {
    private boolean value;

    public BooleanValue() {
    }

    @Override // jxl.biff.formula.ParseItem
    public byte[] getBytes() {
        byte[] bArr = new byte[2];
        bArr[0] = Token.BOOL.getCode();
        bArr[1] = (byte) (this.value ? 1 : 0);
        return bArr;
    }

    @Override // jxl.biff.formula.ParseItem
    public void getString(StringBuffer stringBuffer) {
        stringBuffer.append(new Boolean(this.value).toString());
    }

    @Override // jxl.biff.formula.ParsedThing
    public int read(byte[] bArr, int i2) {
        this.value = bArr[i2] == 1;
        return 1;
    }

    public BooleanValue(String str) {
        this.value = Boolean.valueOf(str).booleanValue();
    }
}

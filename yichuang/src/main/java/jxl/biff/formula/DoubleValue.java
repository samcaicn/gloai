package jxl.biff.formula;

import common.Logger;
import jxl.biff.DoubleHelper;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class DoubleValue extends NumberValue implements ParsedThing {
    public static /* synthetic */ Class class$jxl$biff$formula$DoubleValue;
    private static Logger logger;
    private double value;

    static {
        Class cls = class$jxl$biff$formula$DoubleValue;
        if (cls == null) {
            cls = class$("jxl.biff.formula.DoubleValue");
            class$jxl$biff$formula$DoubleValue = cls;
        }
        logger = Logger.getLogger(cls);
    }

    public DoubleValue() {
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw new NoClassDefFoundError(e.getMessage());
        }
    }

    @Override // jxl.biff.formula.ParseItem
    public byte[] getBytes() {
        byte[] bArr = new byte[9];
        bArr[0] = Token.DOUBLE.getCode();
        DoubleHelper.getIEEEBytes(this.value, bArr, 1);
        return bArr;
    }

    @Override // jxl.biff.formula.NumberValue
    public double getValue() {
        return this.value;
    }

    @Override // jxl.biff.formula.ParsedThing
    public int read(byte[] bArr, int i2) {
        this.value = DoubleHelper.getIEEEDouble(bArr, i2);
        return 8;
    }

    public DoubleValue(double d) {
        this.value = d;
    }

    public DoubleValue(String str) {
        try {
            this.value = Double.parseDouble(str);
        } catch (NumberFormatException e) {
            logger.warn(e, e);
            this.value = 0.0d;
        }
    }
}

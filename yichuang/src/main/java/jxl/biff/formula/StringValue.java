package jxl.biff.formula;

import common.Logger;
import jxl.WorkbookSettings;
import jxl.biff.IntegerHelper;
import jxl.biff.StringHelper;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class StringValue extends Operand implements ParsedThing {
    public static /* synthetic */ Class class$jxl$biff$formula$StringValue;
    private static final Logger logger;
    private WorkbookSettings settings;
    private String value;

    static {
        Class cls = class$jxl$biff$formula$StringValue;
        if (cls == null) {
            cls = class$("jxl.biff.formula.StringValue");
            class$jxl$biff$formula$StringValue = cls;
        }
        logger = Logger.getLogger(cls);
    }

    public StringValue(WorkbookSettings workbookSettings) {
        this.settings = workbookSettings;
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
        byte[] bArr = new byte[(this.value.length() * 2) + 3];
        bArr[0] = Token.STRING.getCode();
        bArr[1] = (byte) this.value.length();
        bArr[2] = 1;
        StringHelper.getUnicodeBytes(this.value, bArr, 3);
        return bArr;
    }

    @Override // jxl.biff.formula.ParseItem
    public void getString(StringBuffer stringBuffer) {
        stringBuffer.append("\"");
        stringBuffer.append(this.value);
        stringBuffer.append("\"");
    }

    @Override // jxl.biff.formula.ParsedThing
    public int read(byte[] bArr, int i2) {
        int i3 = i2 + 1;
        int i4 = IntegerHelper.getInt(bArr[i2], bArr[i3]);
        if ((bArr[i3] & 1) == 0) {
            this.value = StringHelper.getString(bArr, i4, i2 + 2, this.settings);
        } else {
            this.value = StringHelper.getUnicodeString(bArr, i4, i2 + 2);
            i4 *= 2;
        }
        return i4 + 2;
    }

    public StringValue(String str) {
        this.value = str;
    }
}

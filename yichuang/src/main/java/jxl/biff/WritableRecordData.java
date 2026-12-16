package jxl.biff;

import common.Logger;
import jxl.read.biff.Record;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public abstract class WritableRecordData extends RecordData implements ByteData {
    public static /* synthetic */ Class class$jxl$biff$WritableRecordData = null;
    private static Logger logger = null;
    public static final int maxRecordLength = 8228;

    static {
        Class cls = class$jxl$biff$WritableRecordData;
        if (cls == null) {
            cls = class$("jxl.biff.WritableRecordData");
            class$jxl$biff$WritableRecordData = cls;
        }
        logger = Logger.getLogger(cls);
    }

    public WritableRecordData(Type type) {
        super(type);
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw new NoClassDefFoundError(e.getMessage());
        }
    }

    private byte[] handleContinueRecords(byte[] bArr) {
        int length = ((bArr.length - 8224) / 8224) + 1;
        byte[] bArr2 = new byte[bArr.length + (length * 4)];
        System.arraycopy(bArr, 0, bArr2, 0, 8224);
        int i2 = 8224;
        int i3 = 8224;
        for (int i4 = 0; i4 < length; i4++) {
            int min = Math.min(bArr.length - i2, 8224);
            IntegerHelper.getTwoBytes(Type.CONTINUE.value, bArr2, i3);
            IntegerHelper.getTwoBytes(min, bArr2, i3 + 2);
            System.arraycopy(bArr, i2, bArr2, i3 + 4, min);
            i2 += min;
            i3 += min + 4;
        }
        return bArr2;
    }

    @Override // jxl.biff.ByteData
    public final byte[] getBytes() {
        byte[] data = getData();
        int length = data.length;
        if (data.length > 8224) {
            data = handleContinueRecords(data);
            length = 8224;
        }
        byte[] bArr = new byte[data.length + 4];
        System.arraycopy(data, 0, bArr, 4, data.length);
        IntegerHelper.getTwoBytes(getCode(), bArr, 0);
        IntegerHelper.getTwoBytes(length, bArr, 2);
        return bArr;
    }

    public abstract byte[] getData();

    public WritableRecordData(Record record) {
        super(record);
    }
}

package jxl.write.biff;

import jxl.biff.CountryCode;
import jxl.biff.IntegerHelper;
import jxl.biff.Type;
import jxl.biff.WritableRecordData;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class CountryRecord extends WritableRecordData {
    private int language;
    private int regionalSettings;

    public CountryRecord(CountryCode countryCode, CountryCode countryCode2) {
        super(Type.COUNTRY);
        this.language = countryCode.getValue();
        this.regionalSettings = countryCode2.getValue();
    }

    @Override // jxl.biff.WritableRecordData
    public byte[] getData() {
        byte[] bArr = new byte[4];
        IntegerHelper.getTwoBytes(this.language, bArr, 0);
        IntegerHelper.getTwoBytes(this.regionalSettings, bArr, 2);
        return bArr;
    }

    public CountryRecord(jxl.read.biff.CountryRecord countryRecord) {
        super(Type.COUNTRY);
        this.language = countryRecord.getLanguageCode();
        this.regionalSettings = countryRecord.getRegionalSettingsCode();
    }
}

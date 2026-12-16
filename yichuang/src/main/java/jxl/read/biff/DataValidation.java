package jxl.read.biff;

import common.Assert;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class DataValidation {
    private int pos = 0;
    private DataValidityListRecord validityList;
    private DataValiditySettingsRecord[] validitySettings;

    public DataValidation(DataValidityListRecord dataValidityListRecord) {
        this.validityList = dataValidityListRecord;
        this.validitySettings = new DataValiditySettingsRecord[dataValidityListRecord.getNumberOfSettings()];
    }

    public void add(DataValiditySettingsRecord dataValiditySettingsRecord) {
        Assert.verify(this.pos < this.validitySettings.length);
        DataValiditySettingsRecord[] dataValiditySettingsRecordArr = this.validitySettings;
        int i2 = this.pos;
        dataValiditySettingsRecordArr[i2] = dataValiditySettingsRecord;
        this.pos = i2 + 1;
    }

    public DataValidityListRecord getDataValidityList() {
        return this.validityList;
    }

    public DataValiditySettingsRecord[] getDataValiditySettings() {
        return this.validitySettings;
    }
}

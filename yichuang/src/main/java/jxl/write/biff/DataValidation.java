package jxl.write.biff;

import common.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import jxl.WorkbookSettings;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class DataValidation {
    public static /* synthetic */ Class class$jxl$write$biff$DataValidation;
    private static final Logger logger;
    private int pos;
    private DataValidityListRecord validityList;
    private ArrayList validitySettings;
    private WritableWorkbookImpl workbook;
    private WorkbookSettings workbookSettings;

    static {
        Class cls = class$jxl$write$biff$DataValidation;
        if (cls == null) {
            cls = class$("jxl.write.biff.DataValidation");
            class$jxl$write$biff$DataValidation = cls;
        }
        logger = Logger.getLogger(cls);
    }

    public DataValidation(jxl.read.biff.DataValidation dataValidation, WritableWorkbookImpl writableWorkbookImpl, WorkbookSettings workbookSettings) {
        this.workbook = writableWorkbookImpl;
        this.workbookSettings = workbookSettings;
        this.validityList = new DataValidityListRecord(dataValidation.getDataValidityList());
        jxl.read.biff.DataValiditySettingsRecord[] dataValiditySettings = dataValidation.getDataValiditySettings();
        this.validitySettings = new ArrayList(dataValiditySettings.length);
        for (jxl.read.biff.DataValiditySettingsRecord dataValiditySettingsRecord : dataValiditySettings) {
            this.validitySettings.add(new DataValiditySettingsRecord(dataValiditySettingsRecord, this.workbook, this.workbookSettings));
        }
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw new NoClassDefFoundError(e.getMessage());
        }
    }

    public void insertColumn(int i2) {
        Iterator it = this.validitySettings.iterator();
        while (it.hasNext()) {
            ((DataValiditySettingsRecord) it.next()).insertColumn(i2);
        }
    }

    public void insertRow(int i2) {
        Iterator it = this.validitySettings.iterator();
        while (it.hasNext()) {
            ((DataValiditySettingsRecord) it.next()).insertRow(i2);
        }
    }

    public void removeColumn(int i2) {
        Iterator it = this.validitySettings.iterator();
        while (it.hasNext()) {
            DataValiditySettingsRecord dataValiditySettingsRecord = (DataValiditySettingsRecord) it.next();
            if (dataValiditySettingsRecord.getFirstColumn() == i2 && dataValiditySettingsRecord.getLastColumn() == i2) {
                it.remove();
                this.validityList.dvRemoved();
            } else {
                dataValiditySettingsRecord.removeColumn(i2);
            }
        }
    }

    public void removeRow(int i2) {
        Iterator it = this.validitySettings.iterator();
        while (it.hasNext()) {
            DataValiditySettingsRecord dataValiditySettingsRecord = (DataValiditySettingsRecord) it.next();
            if (dataValiditySettingsRecord.getFirstRow() == i2 && dataValiditySettingsRecord.getLastRow() == i2) {
                it.remove();
                this.validityList.dvRemoved();
            } else {
                dataValiditySettingsRecord.removeRow(i2);
            }
        }
    }

    public void write(File file) {
        if (this.validityList.hasDVRecords()) {
            file.write(this.validityList);
            Iterator it = this.validitySettings.iterator();
            while (it.hasNext()) {
                file.write((DataValiditySettingsRecord) it.next());
            }
        }
    }

    public DataValidation(DataValidation dataValidation, WritableWorkbookImpl writableWorkbookImpl, WorkbookSettings workbookSettings) {
        this.workbook = writableWorkbookImpl;
        this.workbookSettings = workbookSettings;
        this.validityList = new DataValidityListRecord(dataValidation.validityList);
        this.validitySettings = new ArrayList(dataValidation.validitySettings.size());
        Iterator it = dataValidation.validitySettings.iterator();
        while (it.hasNext()) {
            this.validitySettings.add(new DataValiditySettingsRecord((DataValiditySettingsRecord) it.next(), this.workbook, this.workbookSettings));
        }
    }
}

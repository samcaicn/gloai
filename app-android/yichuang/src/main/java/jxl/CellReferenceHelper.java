package jxl;

import jxl.biff.formula.ExternalSheet;
import jxl.write.WritableWorkbook;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class CellReferenceHelper {
    private CellReferenceHelper() {
    }

    public static void getCellReference(int i2, int i3, StringBuffer stringBuffer) {
        jxl.biff.CellReferenceHelper.getCellReference(i2, i3, stringBuffer);
    }

    public static int getColumn(String str) {
        return jxl.biff.CellReferenceHelper.getColumn(str);
    }

    public static String getColumnReference(int i2) {
        return jxl.biff.CellReferenceHelper.getColumnReference(i2);
    }

    public static int getRow(String str) {
        return jxl.biff.CellReferenceHelper.getRow(str);
    }

    public static boolean isColumnRelative(String str) {
        return jxl.biff.CellReferenceHelper.isColumnRelative(str);
    }

    public static boolean isRowRelative(String str) {
        return jxl.biff.CellReferenceHelper.isRowRelative(str);
    }

    public static void getCellReference(int i2, boolean z, int i3, boolean z2, StringBuffer stringBuffer) {
        jxl.biff.CellReferenceHelper.getCellReference(i2, z, i3, z2, stringBuffer);
    }

    public static String getCellReference(int i2, int i3) {
        return jxl.biff.CellReferenceHelper.getCellReference(i2, i3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void getCellReference(int i2, int i3, int i4, Workbook workbook, StringBuffer stringBuffer) {
        jxl.biff.CellReferenceHelper.getCellReference(i2, i3, i4, (ExternalSheet) workbook, stringBuffer);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void getCellReference(int i2, int i3, int i4, WritableWorkbook writableWorkbook, StringBuffer stringBuffer) {
        jxl.biff.CellReferenceHelper.getCellReference(i2, i3, i4, (ExternalSheet) writableWorkbook, stringBuffer);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void getCellReference(int i2, int i3, boolean z, int i4, boolean z2, Workbook workbook, StringBuffer stringBuffer) {
        jxl.biff.CellReferenceHelper.getCellReference(i2, i3, z, i4, z2, (ExternalSheet) workbook, stringBuffer);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String getCellReference(int i2, int i3, int i4, Workbook workbook) {
        return jxl.biff.CellReferenceHelper.getCellReference(i2, i3, i4, (ExternalSheet) workbook);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String getCellReference(int i2, int i3, int i4, WritableWorkbook writableWorkbook) {
        return jxl.biff.CellReferenceHelper.getCellReference(i2, i3, i4, (ExternalSheet) writableWorkbook);
    }
}

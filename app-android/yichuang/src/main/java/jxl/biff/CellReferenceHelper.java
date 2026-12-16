package jxl.biff;

import common.Logger;
import jxl.biff.formula.ExternalSheet;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class CellReferenceHelper {
    public static /* synthetic */ Class class$jxl$biff$CellReferenceHelper = null;
    private static final char fixedInd = '$';
    private static Logger logger;

    static {
        Class cls = class$jxl$biff$CellReferenceHelper;
        if (cls == null) {
            cls = class$("jxl.biff.CellReferenceHelper");
            class$jxl$biff$CellReferenceHelper = cls;
        }
        logger = Logger.getLogger(cls);
    }

    private CellReferenceHelper() {
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw new NoClassDefFoundError(e.getMessage());
        }
    }

    public static void getCellReference(int i2, int i3, StringBuffer stringBuffer) {
        getColumnReference(i2, stringBuffer);
        stringBuffer.append(Integer.toString(i3 + 1));
    }

    public static int getColumn(String str) {
        int numberIndex = getNumberIndex(str);
        String upperCase = str.toUpperCase();
        int i2 = 0;
        int i3 = str.charAt(0) == '$' ? 1 : 0;
        if (str.charAt(numberIndex - 1) == '$') {
            numberIndex--;
        }
        for (int i4 = i3; i4 < numberIndex; i4++) {
            if (i4 != i3) {
                i2 = (i2 + 1) * 26;
            }
            i2 += upperCase.charAt(i4) - 'A';
        }
        return i2;
    }

    public static String getColumnReference(int i2) {
        StringBuffer stringBuffer = new StringBuffer();
        getColumnReference(i2, stringBuffer);
        return stringBuffer.toString();
    }

    private static int getNumberIndex(String str) {
        boolean z = false;
        int i2 = 0;
        while (!z && i2 < str.length()) {
            char charAt = str.charAt(i2);
            if (charAt < '0' || charAt > '9') {
                i2++;
            } else {
                z = true;
            }
        }
        return i2;
    }

    public static int getRow(String str) {
        try {
            return Integer.parseInt(str.substring(getNumberIndex(str))) - 1;
        } catch (NumberFormatException e) {
            logger.warn(e, e);
            return 65535;
        }
    }

    public static boolean isColumnRelative(String str) {
        return str.charAt(0) != '$';
    }

    public static boolean isRowRelative(String str) {
        return str.charAt(getNumberIndex(str) - 1) != '$';
    }

    public static void getCellReference(int i2, boolean z, int i3, boolean z2, StringBuffer stringBuffer) {
        if (z) {
            stringBuffer.append(fixedInd);
        }
        getColumnReference(i2, stringBuffer);
        if (z2) {
            stringBuffer.append(fixedInd);
        }
        stringBuffer.append(Integer.toString(i3 + 1));
    }

    public static void getColumnReference(int i2, StringBuffer stringBuffer) {
        int i3 = i2 % 26;
        StringBuffer stringBuffer2 = new StringBuffer();
        for (int i4 = i2 / 26; i4 != 0; i4 /= 26) {
            stringBuffer2.append((char) (i3 + 65));
            i3 = (i4 % 26) - 1;
        }
        stringBuffer2.append((char) (i3 + 65));
        for (int length = stringBuffer2.length() - 1; length >= 0; length--) {
            stringBuffer.append(stringBuffer2.charAt(length));
        }
    }

    public static void getCellReference(int i2, int i3, int i4, ExternalSheet externalSheet, StringBuffer stringBuffer) {
        stringBuffer.append('\'');
        stringBuffer.append(externalSheet.getExternalSheetName(i2));
        stringBuffer.append('\'');
        stringBuffer.append('!');
        getCellReference(i3, i4, stringBuffer);
    }

    public static void getCellReference(int i2, int i3, boolean z, int i4, boolean z2, ExternalSheet externalSheet, StringBuffer stringBuffer) {
        stringBuffer.append('\'');
        stringBuffer.append(externalSheet.getExternalSheetName(i2));
        stringBuffer.append('\'');
        stringBuffer.append('!');
        getCellReference(i3, z, i4, z2, stringBuffer);
    }

    public static String getCellReference(int i2, int i3, int i4, ExternalSheet externalSheet) {
        StringBuffer stringBuffer = new StringBuffer();
        getCellReference(i2, i3, i4, externalSheet, stringBuffer);
        return stringBuffer.toString();
    }

    public static String getCellReference(int i2, int i3) {
        StringBuffer stringBuffer = new StringBuffer();
        getCellReference(i2, i3, stringBuffer);
        return stringBuffer.toString();
    }
}

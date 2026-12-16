package jxl.biff;

import common.Logger;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import jxl.WorkbookSettings;
import jxl.format.Format;
import jxl.read.biff.Record;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class FormatRecord extends WritableRecordData implements DisplayFormat, Format {
    public static final BiffType biff7;
    public static final BiffType biff8;
    public static /* synthetic */ Class class$jxl$biff$FormatRecord;
    private static String[] dateStrings;
    public static Logger logger;
    private byte[] data;
    private boolean date;
    private java.text.Format format;
    private String formatString;
    private int indexCode;
    private boolean initialized;
    private boolean number;
    private WorkbookSettings settings;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class BiffType {
        private BiffType() {
        }
    }

    static {
        Class cls = class$jxl$biff$FormatRecord;
        if (cls == null) {
            cls = class$("jxl.biff.FormatRecord");
            class$jxl$biff$FormatRecord = cls;
        }
        logger = Logger.getLogger(cls);
        dateStrings = new String[]{"dd", "mm", "yy", "hh", "ss", "m/", "/d"};
        biff8 = new BiffType();
        biff7 = new BiffType();
    }

    public FormatRecord(String str, int i2) {
        super(Type.FORMAT);
        this.formatString = str;
        this.indexCode = i2;
        this.initialized = true;
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw new NoClassDefFoundError(e.getMessage());
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FormatRecord)) {
            return false;
        }
        FormatRecord formatRecord = (FormatRecord) obj;
        if (this.initialized && formatRecord.initialized) {
            if (this.date == formatRecord.date && this.number == formatRecord.number) {
                return this.formatString.equals(formatRecord.formatString);
            }
            return false;
        }
        return this.formatString.equals(formatRecord.formatString);
    }

    @Override // jxl.biff.WritableRecordData
    public byte[] getData() {
        byte[] bArr = new byte[(this.formatString.length() * 2) + 3 + 2];
        this.data = bArr;
        IntegerHelper.getTwoBytes(this.indexCode, bArr, 0);
        IntegerHelper.getTwoBytes(this.formatString.length(), this.data, 2);
        byte[] bArr2 = this.data;
        bArr2[4] = 1;
        StringHelper.getUnicodeBytes(this.formatString, bArr2, 5);
        return this.data;
    }

    public final DateFormat getDateFormat() {
        int i2;
        int i3;
        int i4;
        char c;
        int indexOf;
        java.text.Format format = this.format;
        if (format != null && (format instanceof DateFormat)) {
            return (DateFormat) format;
        }
        String str = this.formatString;
        int indexOf2 = str.indexOf("AM/PM");
        while (true) {
            if (indexOf2 == -1) {
                break;
            }
            StringBuffer stringBuffer = new StringBuffer(str.substring(0, indexOf2));
            stringBuffer.append('a');
            stringBuffer.append(str.substring(indexOf2 + 5));
            str = stringBuffer.toString();
            indexOf2 = str.indexOf("AM/PM");
        }
        int indexOf3 = str.indexOf("ss.0");
        while (indexOf3 != -1) {
            StringBuffer stringBuffer2 = new StringBuffer(str.substring(0, indexOf3));
            stringBuffer2.append("ss.SSS");
            int i5 = indexOf3 + 4;
            while (i5 < str.length() && str.charAt(i5) == '0') {
                i5++;
            }
            stringBuffer2.append(str.substring(i5));
            str = stringBuffer2.toString();
            indexOf3 = str.indexOf("ss.0");
        }
        StringBuffer stringBuffer3 = new StringBuffer();
        for (int i6 = 0; i6 < str.length(); i6++) {
            if (str.charAt(i6) != '\\') {
                stringBuffer3.append(str.charAt(i6));
            }
        }
        String stringBuffer4 = stringBuffer3.toString();
        if (stringBuffer4.charAt(0) == '[' && (indexOf = stringBuffer4.indexOf(93)) != -1) {
            stringBuffer4 = stringBuffer4.substring(indexOf + 1);
        }
        char[] charArray = replace(stringBuffer4, ";@", "").toCharArray();
        for (i2 = 0; i2 < charArray.length; i2++) {
            if (charArray[i2] == 'm') {
                if (i2 > 0) {
                    int i7 = i2 - 1;
                    if (charArray[i7] == 'm' || charArray[i7] == 'M') {
                        charArray[i2] = charArray[i7];
                    }
                }
                int i8 = i2 - 1;
                int i9 = i8;
                while (true) {
                    if (i9 <= 0) {
                        i3 = Integer.MAX_VALUE;
                        break;
                    }
                    if (charArray[i9] == 'h') {
                        i3 = i2 - i9;
                        break;
                    }
                    i9--;
                }
                int i10 = i2 + 1;
                int i11 = i10;
                while (true) {
                    if (i11 >= charArray.length) {
                        break;
                    }
                    if (charArray[i11] == 'h') {
                        i3 = Math.min(i3, i11 - i2);
                        break;
                    }
                    i11++;
                }
                int i12 = i8;
                while (true) {
                    if (i12 <= 0) {
                        break;
                    }
                    if (charArray[i12] == 'H') {
                        i3 = i2 - i12;
                        break;
                    }
                    i12--;
                }
                int i13 = i10;
                while (true) {
                    if (i13 >= charArray.length) {
                        break;
                    }
                    if (charArray[i13] == 'H') {
                        i3 = Math.min(i3, i13 - i2);
                        break;
                    }
                    i13++;
                }
                int i14 = i8;
                while (true) {
                    if (i14 <= 0) {
                        break;
                    }
                    if (charArray[i14] == 's') {
                        i3 = Math.min(i3, i2 - i14);
                        break;
                    }
                    i14--;
                }
                int i15 = i10;
                while (true) {
                    if (i15 >= charArray.length) {
                        break;
                    }
                    if (charArray[i15] == 's') {
                        i3 = Math.min(i3, i15 - i2);
                        break;
                    }
                    i15++;
                }
                int i16 = i8;
                while (true) {
                    if (i16 <= 0) {
                        i4 = Integer.MAX_VALUE;
                        break;
                    }
                    if (charArray[i16] == 'd') {
                        i4 = i2 - i16;
                        break;
                    }
                    i16--;
                }
                int i17 = i10;
                while (true) {
                    if (i17 >= charArray.length) {
                        break;
                    }
                    if (charArray[i17] == 'd') {
                        i4 = Math.min(i4, i17 - i2);
                        break;
                    }
                    i17++;
                }
                while (true) {
                    if (i8 <= 0) {
                        break;
                    }
                    if (charArray[i8] == 'y') {
                        i4 = Math.min(i4, i2 - i8);
                        break;
                    }
                    i8--;
                }
                while (true) {
                    if (i10 >= charArray.length) {
                        break;
                    }
                    if (charArray[i10] == 'y') {
                        i4 = Math.min(i4, i10 - i2);
                        break;
                    }
                    i10++;
                }
                if (i4 < i3) {
                    charArray[i2] = Character.toUpperCase(charArray[i2]);
                } else if (i4 == i3 && i4 != Integer.MAX_VALUE && ((c = charArray[i2 - i4]) == 'y' || c == 'd')) {
                    charArray[i2] = Character.toUpperCase(charArray[i2]);
                }
            }
        }
        try {
            this.format = new SimpleDateFormat(new String(charArray));
        } catch (IllegalArgumentException unused) {
            this.format = new SimpleDateFormat("dd MM yyyy hh:mm:ss");
        }
        return (DateFormat) this.format;
    }

    @Override // jxl.biff.DisplayFormat
    public int getFormatIndex() {
        return this.indexCode;
    }

    @Override // jxl.format.Format
    public String getFormatString() {
        return this.formatString;
    }

    public int getIndexCode() {
        return this.indexCode;
    }

    public final NumberFormat getNumberFormat() {
        java.text.Format format = this.format;
        if (format != null && (format instanceof NumberFormat)) {
            return (NumberFormat) format;
        }
        try {
            this.format = new DecimalFormat(replace(replace(replace(replace(replace(this.formatString, "E+", "E"), "_)", ""), "_", ""), "[Red]", ""), "\\", ""));
        } catch (IllegalArgumentException unused) {
            this.format = new DecimalFormat("#.###");
        }
        return (NumberFormat) this.format;
    }

    public int hashCode() {
        return this.formatString.hashCode();
    }

    @Override // jxl.biff.DisplayFormat
    public void initialize(int i2) {
        this.indexCode = i2;
        this.initialized = true;
    }

    @Override // jxl.biff.DisplayFormat
    public boolean isBuiltIn() {
        return false;
    }

    public final boolean isDate() {
        return this.date;
    }

    @Override // jxl.biff.DisplayFormat
    public boolean isInitialized() {
        return this.initialized;
    }

    public final boolean isNumber() {
        return this.number;
    }

    public final String replace(String str, String str2, String str3) {
        int indexOf = str.indexOf(str2);
        while (indexOf != -1) {
            StringBuffer stringBuffer = new StringBuffer(str.substring(0, indexOf));
            stringBuffer.append(str3);
            stringBuffer.append(str.substring(indexOf + str2.length()));
            str = stringBuffer.toString();
            indexOf = str.indexOf(str2);
        }
        return str;
    }

    public final void setFormatString(String str) {
        this.formatString = str;
    }

    public FormatRecord() {
        super(Type.FORMAT);
        this.initialized = false;
    }

    public FormatRecord(FormatRecord formatRecord) {
        super(Type.FORMAT);
        this.initialized = false;
        this.formatString = formatRecord.formatString;
        this.date = formatRecord.date;
        this.number = formatRecord.number;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FormatRecord(Record record, WorkbookSettings workbookSettings, BiffType biffType) {
        super(record);
        byte[] data = getRecord().getData();
        int i2 = 0;
        this.indexCode = IntegerHelper.getInt(data[0], data[1]);
        this.initialized = true;
        if (biffType == biff8) {
            int i3 = IntegerHelper.getInt(data[2], data[3]);
            if (data[4] == 0) {
                this.formatString = StringHelper.getString(data, i3, 5, workbookSettings);
            } else {
                this.formatString = StringHelper.getUnicodeString(data, i3, 5);
            }
        } else {
            int i4 = data[2];
            byte[] bArr = new byte[i4];
            System.arraycopy(data, 3, bArr, 0, i4);
            this.formatString = new String(bArr);
        }
        this.date = false;
        this.number = false;
        while (true) {
            String[] strArr = dateStrings;
            if (i2 >= strArr.length) {
                break;
            }
            String str = strArr[i2];
            if (this.formatString.indexOf(str) != -1 || this.formatString.indexOf(str.toUpperCase()) != -1) {
                break;
            } else {
                i2++;
            }
        }
        this.date = true;
        if (this.date) {
            return;
        }
        if (this.formatString.indexOf(35) == -1 && this.formatString.indexOf(48) == -1) {
            return;
        }
        this.number = true;
    }
}

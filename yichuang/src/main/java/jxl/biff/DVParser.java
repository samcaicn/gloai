package jxl.biff;

import common.Logger;
import jxl.WorkbookSettings;
import jxl.biff.formula.ExternalSheet;
import jxl.biff.formula.FormulaParser;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class DVParser {
    public static final DVType ANY;
    public static final Condition BETWEEN;
    public static final DVType DATE;
    public static final DVType DECIMAL;
    private static int EMPTY_CELLS_ALLOWED_MASK;
    public static final Condition EQUAL;
    public static final DVType FORMULA;
    public static final Condition GREATER_EQUAL;
    public static final Condition GREATER_THAN;
    public static final ErrorStyle INFO;
    public static final DVType INTEGER;
    public static final Condition LESS_EQUAL;
    public static final Condition LESS_THAN;
    public static final DVType LIST;
    public static final Condition NOT_BETWEEN;
    public static final Condition NOT_EQUAL;
    private static int SHOW_ERROR_MASK;
    private static int SHOW_PROMPT_MASK;
    public static final ErrorStyle STOP;
    private static int STRING_LIST_GIVEN_MASK;
    private static int SUPPRESS_ARROW_MASK;
    public static final DVType TEXT_LENGTH;
    public static final DVType TIME;
    public static final ErrorStyle WARNING;
    public static /* synthetic */ Class class$jxl$biff$DVParser;
    private static Logger logger;
    private int column1;
    private int column2;
    private Condition condition;
    private boolean emptyCellsAllowed;
    private ErrorStyle errorStyle;
    private String errorText;
    private String errorTitle;
    private FormulaParser formula1;
    private FormulaParser formula2;
    private String promptText;
    private String promptTitle;
    private int row1;
    private int row2;
    private boolean showError;
    private boolean showPrompt;
    private boolean stringListGiven;
    private boolean suppressArrow;
    private DVType type;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class Condition {
        private static Condition[] types = new Condition[0];
        private int value;

        public Condition(int i2) {
            this.value = i2;
            Condition[] conditionArr = types;
            Condition[] conditionArr2 = new Condition[conditionArr.length + 1];
            types = conditionArr2;
            System.arraycopy(conditionArr, 0, conditionArr2, 0, conditionArr.length);
            types[conditionArr.length] = this;
        }

        public static Condition getCondition(int i2) {
            Condition condition = null;
            int i3 = 0;
            while (true) {
                Condition[] conditionArr = types;
                if (i3 >= conditionArr.length || condition != null) {
                    break;
                }
                if (conditionArr[i3].value == i2) {
                    condition = conditionArr[i3];
                }
                i3++;
            }
            return condition;
        }

        public int getValue() {
            return this.value;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class DVType {
        private static DVType[] types = new DVType[0];
        private int value;

        public DVType(int i2) {
            this.value = i2;
            DVType[] dVTypeArr = types;
            DVType[] dVTypeArr2 = new DVType[dVTypeArr.length + 1];
            types = dVTypeArr2;
            System.arraycopy(dVTypeArr, 0, dVTypeArr2, 0, dVTypeArr.length);
            types[dVTypeArr.length] = this;
        }

        public static DVType getType(int i2) {
            DVType dVType = null;
            int i3 = 0;
            while (true) {
                DVType[] dVTypeArr = types;
                if (i3 >= dVTypeArr.length || dVType != null) {
                    break;
                }
                if (dVTypeArr[i3].value == i2) {
                    dVType = dVTypeArr[i3];
                }
                i3++;
            }
            return dVType;
        }

        public int getValue() {
            return this.value;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class ErrorStyle {
        private static ErrorStyle[] types = new ErrorStyle[0];
        private int value;

        public ErrorStyle(int i2) {
            this.value = i2;
            ErrorStyle[] errorStyleArr = types;
            ErrorStyle[] errorStyleArr2 = new ErrorStyle[errorStyleArr.length + 1];
            types = errorStyleArr2;
            System.arraycopy(errorStyleArr, 0, errorStyleArr2, 0, errorStyleArr.length);
            types[errorStyleArr.length] = this;
        }

        public static ErrorStyle getErrorStyle(int i2) {
            ErrorStyle errorStyle = null;
            int i3 = 0;
            while (true) {
                ErrorStyle[] errorStyleArr = types;
                if (i3 >= errorStyleArr.length || errorStyle != null) {
                    break;
                }
                if (errorStyleArr[i3].value == i2) {
                    errorStyle = errorStyleArr[i3];
                }
                i3++;
            }
            return errorStyle;
        }

        public int getValue() {
            return this.value;
        }
    }

    static {
        Class cls = class$jxl$biff$DVParser;
        if (cls == null) {
            cls = class$("jxl.biff.DVParser");
            class$jxl$biff$DVParser = cls;
        }
        logger = Logger.getLogger(cls);
        ANY = new DVType(0);
        INTEGER = new DVType(1);
        DECIMAL = new DVType(2);
        LIST = new DVType(3);
        DATE = new DVType(4);
        TIME = new DVType(5);
        TEXT_LENGTH = new DVType(6);
        FORMULA = new DVType(7);
        STOP = new ErrorStyle(0);
        WARNING = new ErrorStyle(1);
        INFO = new ErrorStyle(2);
        BETWEEN = new Condition(0);
        NOT_BETWEEN = new Condition(1);
        EQUAL = new Condition(2);
        NOT_EQUAL = new Condition(3);
        GREATER_THAN = new Condition(4);
        LESS_THAN = new Condition(5);
        GREATER_EQUAL = new Condition(6);
        LESS_EQUAL = new Condition(7);
        STRING_LIST_GIVEN_MASK = BaseCompoundFile.PROPERTY_STORAGE_BLOCK_SIZE;
        EMPTY_CELLS_ALLOWED_MASK = 256;
        SUPPRESS_ARROW_MASK = BaseCompoundFile.BIG_BLOCK_SIZE;
        SHOW_PROMPT_MASK = 262144;
        SHOW_ERROR_MASK = 524288;
    }

    public DVParser(byte[] bArr, ExternalSheet externalSheet, WorkbookMethods workbookMethods, WorkbookSettings workbookSettings) {
        int i2 = IntegerHelper.getInt(bArr[0], bArr[1], bArr[2], bArr[3]);
        this.type = DVType.getType(i2 & 15);
        this.errorStyle = ErrorStyle.getErrorStyle((i2 & 112) >> 4);
        this.condition = Condition.getCondition((15728640 & i2) >> 20);
        this.stringListGiven = (STRING_LIST_GIVEN_MASK & i2) != 0;
        this.emptyCellsAllowed = (EMPTY_CELLS_ALLOWED_MASK & i2) != 0;
        this.suppressArrow = (SUPPRESS_ARROW_MASK & i2) != 0;
        this.showPrompt = (SHOW_PROMPT_MASK & i2) != 0;
        this.showError = (i2 & SHOW_ERROR_MASK) != 0;
        int i3 = IntegerHelper.getInt(bArr[4], bArr[5]);
        this.promptTitle = StringHelper.getUnicodeString(bArr, i3, 6);
        int i4 = (i3 * 2) + 2 + 4;
        int i5 = IntegerHelper.getInt(bArr[i4], bArr[i4 + 1]);
        this.errorTitle = StringHelper.getUnicodeString(bArr, i5, i4 + 2);
        int i6 = i4 + (i5 * 2) + 2;
        int i7 = IntegerHelper.getInt(bArr[i6], bArr[i6 + 1]);
        this.promptText = StringHelper.getUnicodeString(bArr, i7, i6 + 2);
        int i8 = i6 + (i7 * 2) + 2;
        int i9 = IntegerHelper.getInt(bArr[i8], bArr[i8 + 1]);
        this.errorText = StringHelper.getUnicodeString(bArr, i9, i8 + 2);
        int i10 = i8 + (i9 * 2) + 2;
        int i11 = IntegerHelper.getInt(bArr[i10], bArr[i10 + 1]);
        int i12 = i10 + 4;
        if (i11 != 0) {
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, i12, bArr2, 0, i11);
            FormulaParser formulaParser = new FormulaParser(bArr2, null, externalSheet, workbookMethods, workbookSettings);
            this.formula1 = formulaParser;
            formulaParser.parse();
            i12 += i11;
        }
        int i13 = IntegerHelper.getInt(bArr[i12], bArr[i12 + 1]);
        int i14 = i12 + 4;
        if (i13 != 0) {
            byte[] bArr3 = new byte[i13];
            System.arraycopy(bArr, i14, bArr3, 0, i13);
            FormulaParser formulaParser2 = new FormulaParser(bArr3, null, externalSheet, workbookMethods, workbookSettings);
            this.formula2 = formulaParser2;
            formulaParser2.parse();
            i14 += i13;
        }
        int i15 = i14 + 2;
        this.row1 = IntegerHelper.getInt(bArr[i15], bArr[i15 + 1]);
        int i16 = i15 + 2;
        this.row2 = IntegerHelper.getInt(bArr[i16], bArr[i16 + 1]);
        int i17 = i16 + 2;
        this.column1 = IntegerHelper.getInt(bArr[i17], bArr[i17 + 1]);
        int i18 = i17 + 2;
        this.column2 = IntegerHelper.getInt(bArr[i18], bArr[i18 + 1]);
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw new NoClassDefFoundError(e.getMessage());
        }
    }

    public byte[] getData() {
        FormulaParser formulaParser = this.formula1;
        byte[] bytes = formulaParser != null ? formulaParser.getBytes() : new byte[0];
        FormulaParser formulaParser2 = this.formula2;
        byte[] bytes2 = formulaParser2 != null ? formulaParser2.getBytes() : new byte[0];
        byte[] bArr = new byte[(this.promptTitle.length() * 2) + 4 + 2 + (this.errorTitle.length() * 2) + 2 + (this.promptText.length() * 2) + 2 + (this.errorText.length() * 2) + 2 + bytes.length + 2 + bytes2.length + 2 + 4 + 10];
        int value = this.type.getValue() | 0 | (this.errorStyle.getValue() << 4) | (this.condition.getValue() << 20);
        if (this.stringListGiven) {
            value |= STRING_LIST_GIVEN_MASK;
        }
        if (this.emptyCellsAllowed) {
            value |= EMPTY_CELLS_ALLOWED_MASK;
        }
        if (this.suppressArrow) {
            value |= SUPPRESS_ARROW_MASK;
        }
        if (this.showPrompt) {
            value |= SHOW_PROMPT_MASK;
        }
        if (this.showError) {
            value |= SHOW_ERROR_MASK;
        }
        IntegerHelper.getFourBytes(value, bArr, 0);
        IntegerHelper.getTwoBytes(this.promptTitle.length(), bArr, 4);
        StringHelper.getUnicodeBytes(this.promptTitle, bArr, 6);
        int length = 6 + (this.promptTitle.length() * 2);
        IntegerHelper.getTwoBytes(this.errorTitle.length(), bArr, length);
        int i2 = length + 2;
        StringHelper.getUnicodeBytes(this.errorTitle, bArr, i2);
        int length2 = i2 + (this.errorTitle.length() * 2);
        IntegerHelper.getTwoBytes(this.promptText.length(), bArr, length2);
        int i3 = length2 + 2;
        StringHelper.getUnicodeBytes(this.promptText, bArr, i3);
        int length3 = i3 + (this.promptText.length() * 2);
        IntegerHelper.getTwoBytes(this.errorText.length(), bArr, length3);
        int i4 = length3 + 2;
        StringHelper.getUnicodeBytes(this.errorText, bArr, i4);
        int length4 = i4 + (this.errorText.length() * 2);
        IntegerHelper.getTwoBytes(bytes.length, bArr, length4);
        int i5 = length4 + 4;
        System.arraycopy(bytes, 0, bArr, i5, bytes.length);
        int length5 = i5 + bytes.length;
        IntegerHelper.getTwoBytes(bytes2.length, bArr, length5);
        int i6 = length5 + 2;
        System.arraycopy(bytes2, 0, bArr, i6, bytes2.length);
        int length6 = i6 + bytes2.length + 2;
        IntegerHelper.getTwoBytes(1, bArr, length6);
        int i7 = length6 + 2;
        IntegerHelper.getTwoBytes(this.row1, bArr, i7);
        int i8 = i7 + 2;
        IntegerHelper.getTwoBytes(this.row2, bArr, i8);
        int i9 = i8 + 2;
        IntegerHelper.getTwoBytes(this.column1, bArr, i9);
        IntegerHelper.getTwoBytes(this.column2, bArr, i9 + 2);
        return bArr;
    }

    public int getFirstColumn() {
        return this.column1;
    }

    public int getFirstRow() {
        return this.row1;
    }

    public int getLastColumn() {
        return this.column2;
    }

    public int getLastRow() {
        return this.row2;
    }

    public void insertColumn(int i2) {
        FormulaParser formulaParser = this.formula1;
        if (formulaParser != null) {
            formulaParser.columnInserted(0, i2, true);
        }
        FormulaParser formulaParser2 = this.formula2;
        if (formulaParser2 != null) {
            formulaParser2.columnInserted(0, i2, true);
        }
        int i3 = this.column1;
        if (i3 >= i2) {
            this.column1 = i3 + 1;
        }
        int i4 = this.column2;
        if (i4 >= i2) {
            this.column2 = i4 + 1;
        }
    }

    public void insertRow(int i2) {
        FormulaParser formulaParser = this.formula1;
        if (formulaParser != null) {
            formulaParser.rowInserted(0, i2, true);
        }
        FormulaParser formulaParser2 = this.formula2;
        if (formulaParser2 != null) {
            formulaParser2.rowInserted(0, i2, true);
        }
        int i3 = this.row1;
        if (i3 >= i2) {
            this.row1 = i3 + 1;
        }
        int i4 = this.row2;
        if (i4 >= i2) {
            this.row2 = i4 + 1;
        }
    }

    public void removeColumn(int i2) {
        FormulaParser formulaParser = this.formula1;
        if (formulaParser != null) {
            formulaParser.columnRemoved(0, i2, true);
        }
        FormulaParser formulaParser2 = this.formula2;
        if (formulaParser2 != null) {
            formulaParser2.columnRemoved(0, i2, true);
        }
        int i3 = this.column1;
        if (i3 > i2) {
            this.column1 = i3 - 1;
        }
        int i4 = this.column2;
        if (i4 >= i2) {
            this.column2 = i4 - 1;
        }
    }

    public void removeRow(int i2) {
        FormulaParser formulaParser = this.formula1;
        if (formulaParser != null) {
            formulaParser.rowRemoved(0, i2, true);
        }
        FormulaParser formulaParser2 = this.formula2;
        if (formulaParser2 != null) {
            formulaParser2.rowRemoved(0, i2, true);
        }
        int i3 = this.row1;
        if (i3 > i2) {
            this.row1 = i3 - 1;
        }
        int i4 = this.row2;
        if (i4 >= i2) {
            this.row2 = i4 - 1;
        }
    }
}

package jxl;

import common.Logger;
import java.util.HashMap;
import java.util.Locale;
import jxl.biff.CountryCode;
import jxl.biff.formula.FunctionNames;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class WorkbookSettings {
    public static /* synthetic */ Class class$jxl$WorkbookSettings = null;
    private static final int defaultArrayGrowSize = 1048576;
    private static final int defaultInitialFileSize = 5242880;
    private static Logger logger;
    private int characterSet;
    private boolean drawingsDisabled;
    private String encoding;
    private boolean formulaReferenceAdjustDisabled;
    private FunctionNames functionNames;
    private boolean gcDisabled;
    private boolean ignoreBlankCells;
    private Locale locale;
    private boolean namesDisabled;
    private boolean propertySetsDisabled;
    private boolean rationalizationDisabled;
    private int initialFileSize = defaultInitialFileSize;
    private int arrayGrowSize = defaultArrayGrowSize;
    private HashMap localeFunctionNames = new HashMap();
    private String excelDisplayLanguage = CountryCode.USA.getCode();
    private String excelRegionalSettings = CountryCode.UK.getCode();

    static {
        Class cls = class$jxl$WorkbookSettings;
        if (cls == null) {
            cls = class$("jxl.WorkbookSettings");
            class$jxl$WorkbookSettings = cls;
        }
        logger = Logger.getLogger(cls);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00a3 A[Catch: SecurityException -> 0x00aa, TRY_LEAVE, TryCatch #1 {SecurityException -> 0x00aa, blocks: (B:6:0x007a, B:8:0x0080, B:11:0x0087, B:12:0x009d, B:14:0x00a3, B:19:0x0097), top: B:5:0x007a }] */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public WorkbookSettings() {
        /*
            r6 = this;
            java.lang.String r0 = "jxl.encoding"
            java.lang.String r1 = "jxl.country"
            java.lang.String r2 = "jxl.lang"
            java.lang.String r3 = "Error accessing system properties."
            r6.<init>()
            r4 = 5242880(0x500000, float:7.34684E-39)
            r6.initialFileSize = r4
            r4 = 1048576(0x100000, float:1.469368E-39)
            r6.arrayGrowSize = r4
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            r6.localeFunctionNames = r4
            jxl.biff.CountryCode r4 = jxl.biff.CountryCode.USA
            java.lang.String r4 = r4.getCode()
            r6.excelDisplayLanguage = r4
            jxl.biff.CountryCode r4 = jxl.biff.CountryCode.UK
            java.lang.String r4 = r4.getCode()
            r6.excelRegionalSettings = r4
            java.lang.String r4 = "jxl.nowarnings"
            boolean r4 = java.lang.Boolean.getBoolean(r4)     // Catch: java.lang.SecurityException -> L74
            r6.setSuppressWarnings(r4)     // Catch: java.lang.SecurityException -> L74
            java.lang.String r4 = "jxl.nodrawings"
            boolean r4 = java.lang.Boolean.getBoolean(r4)     // Catch: java.lang.SecurityException -> L74
            r6.drawingsDisabled = r4     // Catch: java.lang.SecurityException -> L74
            java.lang.String r4 = "jxl.nonames"
            boolean r4 = java.lang.Boolean.getBoolean(r4)     // Catch: java.lang.SecurityException -> L74
            r6.namesDisabled = r4     // Catch: java.lang.SecurityException -> L74
            java.lang.String r4 = "jxl.nogc"
            boolean r4 = java.lang.Boolean.getBoolean(r4)     // Catch: java.lang.SecurityException -> L74
            r6.gcDisabled = r4     // Catch: java.lang.SecurityException -> L74
            java.lang.String r4 = "jxl.norat"
            boolean r4 = java.lang.Boolean.getBoolean(r4)     // Catch: java.lang.SecurityException -> L74
            r6.rationalizationDisabled = r4     // Catch: java.lang.SecurityException -> L74
            java.lang.String r4 = "jxl.noformulaadjust"
            boolean r4 = java.lang.Boolean.getBoolean(r4)     // Catch: java.lang.SecurityException -> L74
            r6.formulaReferenceAdjustDisabled = r4     // Catch: java.lang.SecurityException -> L74
            java.lang.String r4 = "jxl.nopropertysets"
            boolean r4 = java.lang.Boolean.getBoolean(r4)     // Catch: java.lang.SecurityException -> L74
            r6.propertySetsDisabled = r4     // Catch: java.lang.SecurityException -> L74
            java.lang.String r4 = "jxl.ignoreblanks"
            boolean r4 = java.lang.Boolean.getBoolean(r4)     // Catch: java.lang.SecurityException -> L74
            r6.ignoreBlankCells = r4     // Catch: java.lang.SecurityException -> L74
            java.lang.String r4 = "file.encoding"
            java.lang.String r4 = java.lang.System.getProperty(r4)     // Catch: java.lang.SecurityException -> L74
            r6.encoding = r4     // Catch: java.lang.SecurityException -> L74
            goto L7a
        L74:
            r4 = move-exception
            common.Logger r5 = jxl.WorkbookSettings.logger
            r5.warn(r3, r4)
        L7a:
            java.lang.String r4 = java.lang.System.getProperty(r2)     // Catch: java.lang.SecurityException -> Laa
            if (r4 == 0) goto L97
            java.lang.String r4 = java.lang.System.getProperty(r1)     // Catch: java.lang.SecurityException -> Laa
            if (r4 != 0) goto L87
            goto L97
        L87:
            java.util.Locale r4 = new java.util.Locale     // Catch: java.lang.SecurityException -> Laa
            java.lang.String r2 = java.lang.System.getProperty(r2)     // Catch: java.lang.SecurityException -> Laa
            java.lang.String r1 = java.lang.System.getProperty(r1)     // Catch: java.lang.SecurityException -> Laa
            r4.<init>(r2, r1)     // Catch: java.lang.SecurityException -> Laa
            r6.locale = r4     // Catch: java.lang.SecurityException -> Laa
            goto L9d
        L97:
            java.util.Locale r1 = java.util.Locale.getDefault()     // Catch: java.lang.SecurityException -> Laa
            r6.locale = r1     // Catch: java.lang.SecurityException -> Laa
        L9d:
            java.lang.String r1 = java.lang.System.getProperty(r0)     // Catch: java.lang.SecurityException -> Laa
            if (r1 == 0) goto Lb6
            java.lang.String r0 = java.lang.System.getProperty(r0)     // Catch: java.lang.SecurityException -> Laa
            r6.encoding = r0     // Catch: java.lang.SecurityException -> Laa
            goto Lb6
        Laa:
            r0 = move-exception
            common.Logger r1 = jxl.WorkbookSettings.logger
            r1.warn(r3, r0)
            java.util.Locale r0 = java.util.Locale.getDefault()
            r6.locale = r0
        Lb6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jxl.WorkbookSettings.<init>():void");
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw new NoClassDefFoundError(e.getMessage());
        }
    }

    public int getArrayGrowSize() {
        return this.arrayGrowSize;
    }

    public int getCharacterSet() {
        return this.characterSet;
    }

    public boolean getDrawingsDisabled() {
        return this.drawingsDisabled;
    }

    public String getEncoding() {
        return this.encoding;
    }

    public String getExcelDisplayLanguage() {
        return this.excelDisplayLanguage;
    }

    public String getExcelRegionalSettings() {
        return this.excelRegionalSettings;
    }

    public boolean getFormulaAdjust() {
        return !this.formulaReferenceAdjustDisabled;
    }

    public FunctionNames getFunctionNames() {
        if (this.functionNames == null) {
            FunctionNames functionNames = (FunctionNames) this.localeFunctionNames.get(this.locale);
            this.functionNames = functionNames;
            if (functionNames == null) {
                FunctionNames functionNames2 = new FunctionNames(this.locale);
                this.functionNames = functionNames2;
                this.localeFunctionNames.put(this.locale, functionNames2);
            }
        }
        return this.functionNames;
    }

    public boolean getGCDisabled() {
        return this.gcDisabled;
    }

    public boolean getIgnoreBlanks() {
        return this.ignoreBlankCells;
    }

    public int getInitialFileSize() {
        return this.initialFileSize;
    }

    public Locale getLocale() {
        return this.locale;
    }

    public boolean getNamesDisabled() {
        return this.namesDisabled;
    }

    public boolean getPropertySetsDisabled() {
        return this.propertySetsDisabled;
    }

    public boolean getRationalizationDisabled() {
        return this.rationalizationDisabled;
    }

    public void setArrayGrowSize(int i2) {
        this.arrayGrowSize = i2;
    }

    public void setCharacterSet(int i2) {
        this.characterSet = i2;
    }

    public void setDrawingsDisabled(boolean z) {
        this.drawingsDisabled = z;
    }

    public void setEncoding(String str) {
        this.encoding = str;
    }

    public void setExcelDisplayLanguage(String str) {
        this.excelDisplayLanguage = str;
    }

    public void setExcelRegionalSettings(String str) {
        this.excelRegionalSettings = str;
    }

    public void setFormulaAdjust(boolean z) {
        this.formulaReferenceAdjustDisabled = !z;
    }

    public void setGCDisabled(boolean z) {
        this.gcDisabled = z;
    }

    public void setIgnoreBlanks(boolean z) {
        this.ignoreBlankCells = z;
    }

    public void setInitialFileSize(int i2) {
        this.initialFileSize = i2;
    }

    public void setLocale(Locale locale) {
        this.locale = locale;
    }

    public void setNamesDisabled(boolean z) {
        this.namesDisabled = z;
    }

    public void setPropertySets(boolean z) {
        this.propertySetsDisabled = !z;
    }

    public void setRationalization(boolean z) {
        this.rationalizationDisabled = !z;
    }

    public void setSuppressWarnings(boolean z) {
        logger.setSuppressWarnings(z);
    }
}

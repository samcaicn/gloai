package jxl;

import common.Assert;
import jxl.format.PageOrientation;
import jxl.format.PaperSize;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class SheetSettings {
    public static final int DEFAULT_DEFAULT_ROW_HEIGHT = 255;
    private static final int defaultDefaultColumnWidth = 8;
    private static final double defaultFooterMargin = 0.5d;
    private static final double defaultHeaderMargin = 0.5d;
    private static final double defaultHeightMargin = 1.0d;
    private static final PageOrientation defaultOrientation = PageOrientation.PORTRAIT;
    private static final PaperSize defaultPaperSize = PaperSize.A4;
    private static final int defaultPrintResolution = 300;
    private static final double defaultWidthMargin = 0.75d;
    private static final int defaultZoomFactor = 100;
    private double bottomMargin;
    private int copies;
    private int defaultColumnWidth;
    private int defaultRowHeight;
    private boolean displayZeroValues;
    private int fitHeight;
    private boolean fitToPages;
    private int fitWidth;
    private HeaderFooter footer;
    private double footerMargin;
    private HeaderFooter header;
    private double headerMargin;
    private boolean hidden;
    private boolean horizontalCentre;
    private int horizontalFreeze;
    private int horizontalPrintResolution;
    private double leftMargin;
    private PageOrientation orientation;
    private int pageStart;
    private PaperSize paperSize;
    private String password;
    private int passwordHash;
    private boolean printGridLines;
    private boolean printHeaders;
    private double rightMargin;
    private int scaleFactor;
    private boolean selected;
    private boolean sheetProtected;
    private boolean showGridLines;
    private double topMargin;
    private boolean verticalCentre;
    private int verticalFreeze;
    private int verticalPrintResolution;
    private int zoomFactor;

    public SheetSettings() {
        this.orientation = defaultOrientation;
        this.paperSize = defaultPaperSize;
        this.sheetProtected = false;
        this.hidden = false;
        this.selected = false;
        this.headerMargin = 0.5d;
        this.footerMargin = 0.5d;
        this.horizontalPrintResolution = defaultPrintResolution;
        this.verticalPrintResolution = defaultPrintResolution;
        this.leftMargin = defaultWidthMargin;
        this.rightMargin = defaultWidthMargin;
        this.topMargin = defaultHeightMargin;
        this.bottomMargin = defaultHeightMargin;
        this.fitToPages = false;
        this.showGridLines = true;
        this.printGridLines = false;
        this.printHeaders = false;
        this.displayZeroValues = true;
        this.defaultColumnWidth = 8;
        this.defaultRowHeight = 255;
        this.zoomFactor = 100;
        this.horizontalFreeze = 0;
        this.verticalFreeze = 0;
        this.copies = 1;
        this.header = new HeaderFooter();
        this.footer = new HeaderFooter();
    }

    public double getBottomMargin() {
        return this.bottomMargin;
    }

    public int getCopies() {
        return this.copies;
    }

    public int getDefaultColumnWidth() {
        return this.defaultColumnWidth;
    }

    public double getDefaultHeightMargin() {
        return defaultHeightMargin;
    }

    public int getDefaultRowHeight() {
        return this.defaultRowHeight;
    }

    public double getDefaultWidthMargin() {
        return defaultWidthMargin;
    }

    public boolean getDisplayZeroValues() {
        return this.displayZeroValues;
    }

    public int getFitHeight() {
        return this.fitHeight;
    }

    public boolean getFitToPages() {
        return this.fitToPages;
    }

    public int getFitWidth() {
        return this.fitWidth;
    }

    public HeaderFooter getFooter() {
        return this.footer;
    }

    public double getFooterMargin() {
        return this.footerMargin;
    }

    public HeaderFooter getHeader() {
        return this.header;
    }

    public double getHeaderMargin() {
        return this.headerMargin;
    }

    public int getHorizontalFreeze() {
        return this.horizontalFreeze;
    }

    public int getHorizontalPrintResolution() {
        return this.horizontalPrintResolution;
    }

    public double getLeftMargin() {
        return this.leftMargin;
    }

    public PageOrientation getOrientation() {
        return this.orientation;
    }

    public int getPageStart() {
        return this.pageStart;
    }

    public PaperSize getPaperSize() {
        return this.paperSize;
    }

    public String getPassword() {
        return this.password;
    }

    public int getPasswordHash() {
        return this.passwordHash;
    }

    public boolean getPrintGridLines() {
        return this.printGridLines;
    }

    public boolean getPrintHeaders() {
        return this.printHeaders;
    }

    public double getRightMargin() {
        return this.rightMargin;
    }

    public int getScaleFactor() {
        return this.scaleFactor;
    }

    public boolean getShowGridLines() {
        return this.showGridLines;
    }

    public double getTopMargin() {
        return this.topMargin;
    }

    public int getVerticalFreeze() {
        return this.verticalFreeze;
    }

    public int getVerticalPrintResolution() {
        return this.verticalPrintResolution;
    }

    public int getZoomFactor() {
        return this.zoomFactor;
    }

    public boolean isHidden() {
        return this.hidden;
    }

    public boolean isHorizontalCentre() {
        return this.horizontalCentre;
    }

    public boolean isProtected() {
        return this.sheetProtected;
    }

    public boolean isSelected() {
        return this.selected;
    }

    public boolean isVerticalCentre() {
        return this.verticalCentre;
    }

    public void setBottomMargin(double d) {
        this.bottomMargin = d;
    }

    public void setCopies(int i2) {
        this.copies = i2;
    }

    public void setDefaultColumnWidth(int i2) {
        this.defaultColumnWidth = i2;
    }

    public void setDefaultRowHeight(int i2) {
        this.defaultRowHeight = i2;
    }

    public void setDisplayZeroValues(boolean z) {
        this.displayZeroValues = z;
    }

    public void setFitHeight(int i2) {
        this.fitHeight = i2;
        this.fitToPages = true;
    }

    public void setFitToPages(boolean z) {
        this.fitToPages = z;
    }

    public void setFitWidth(int i2) {
        this.fitWidth = i2;
        this.fitToPages = true;
    }

    public void setFooter(HeaderFooter headerFooter) {
        this.footer = headerFooter;
    }

    public void setFooterMargin(double d) {
        this.footerMargin = d;
    }

    public void setHeader(HeaderFooter headerFooter) {
        this.header = headerFooter;
    }

    public void setHeaderMargin(double d) {
        this.headerMargin = d;
    }

    public void setHidden(boolean z) {
        this.hidden = z;
    }

    public void setHorizontalCentre(boolean z) {
        this.horizontalCentre = z;
    }

    public void setHorizontalFreeze(int i2) {
        this.horizontalFreeze = Math.max(i2, 0);
    }

    public void setHorizontalPrintResolution(int i2) {
        this.horizontalPrintResolution = i2;
    }

    public void setLeftMargin(double d) {
        this.leftMargin = d;
    }

    public void setOrientation(PageOrientation pageOrientation) {
        this.orientation = pageOrientation;
    }

    public void setPageStart(int i2) {
        this.pageStart = i2;
    }

    public void setPaperSize(PaperSize paperSize) {
        this.paperSize = paperSize;
    }

    public void setPassword(String str) {
        this.password = str;
    }

    public void setPasswordHash(int i2) {
        this.passwordHash = i2;
    }

    public void setPrintGridLines(boolean z) {
        this.printGridLines = z;
    }

    public void setPrintHeaders(boolean z) {
        this.printHeaders = z;
    }

    public void setProtected(boolean z) {
        this.sheetProtected = z;
    }

    public void setRightMargin(double d) {
        this.rightMargin = d;
    }

    public void setScaleFactor(int i2) {
        this.scaleFactor = i2;
        this.fitToPages = false;
    }

    public void setSelected() {
        setSelected(true);
    }

    public void setShowGridLines(boolean z) {
        this.showGridLines = z;
    }

    public void setTopMargin(double d) {
        this.topMargin = d;
    }

    public void setVerticalCentre(boolean z) {
        this.verticalCentre = z;
    }

    public void setVerticalFreeze(int i2) {
        this.verticalFreeze = Math.max(i2, 0);
    }

    public void setVerticalPrintResolution(int i2) {
        this.verticalPrintResolution = i2;
    }

    public void setZoomFactor(int i2) {
        this.zoomFactor = i2;
    }

    public void setSelected(boolean z) {
        this.selected = z;
    }

    public SheetSettings(SheetSettings sheetSettings) {
        Assert.verify(sheetSettings != null);
        this.orientation = sheetSettings.orientation;
        this.paperSize = sheetSettings.paperSize;
        this.sheetProtected = sheetSettings.sheetProtected;
        this.hidden = sheetSettings.hidden;
        this.selected = false;
        this.headerMargin = sheetSettings.headerMargin;
        this.footerMargin = sheetSettings.footerMargin;
        this.scaleFactor = sheetSettings.scaleFactor;
        this.pageStart = sheetSettings.pageStart;
        this.fitWidth = sheetSettings.fitWidth;
        this.fitHeight = sheetSettings.fitHeight;
        this.horizontalPrintResolution = sheetSettings.horizontalPrintResolution;
        this.verticalPrintResolution = sheetSettings.verticalPrintResolution;
        this.leftMargin = sheetSettings.leftMargin;
        this.rightMargin = sheetSettings.rightMargin;
        this.topMargin = sheetSettings.topMargin;
        this.bottomMargin = sheetSettings.bottomMargin;
        this.fitToPages = sheetSettings.fitToPages;
        this.password = sheetSettings.password;
        this.passwordHash = sheetSettings.passwordHash;
        this.defaultColumnWidth = sheetSettings.defaultColumnWidth;
        this.defaultRowHeight = sheetSettings.defaultRowHeight;
        this.zoomFactor = sheetSettings.zoomFactor;
        this.showGridLines = sheetSettings.showGridLines;
        this.displayZeroValues = sheetSettings.displayZeroValues;
        this.horizontalFreeze = sheetSettings.horizontalFreeze;
        this.verticalFreeze = sheetSettings.verticalFreeze;
        this.horizontalCentre = sheetSettings.horizontalCentre;
        this.verticalCentre = sheetSettings.verticalCentre;
        this.copies = sheetSettings.copies;
        this.header = new HeaderFooter(sheetSettings.header);
        this.footer = new HeaderFooter(sheetSettings.footer);
    }
}

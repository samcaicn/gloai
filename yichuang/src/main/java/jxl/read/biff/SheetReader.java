package jxl.read.biff;

import common.Assert;
import common.Logger;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import jxl.Cell;
import jxl.CellFeatures;
import jxl.CellReferenceHelper;
import jxl.CellType;
import jxl.HeaderFooter;
import jxl.Range;
import jxl.SheetSettings;
import jxl.WorkbookSettings;
import jxl.biff.ContinueRecord;
import jxl.biff.FormattingRecords;
import jxl.biff.Type;
import jxl.biff.WorkspaceInformationRecord;
import jxl.biff.drawing.Button;
import jxl.biff.drawing.Chart;
import jxl.biff.drawing.Comment;
import jxl.biff.drawing.Drawing;
import jxl.biff.drawing.DrawingData;
import jxl.biff.drawing.MsoDrawingRecord;
import jxl.biff.drawing.NoteRecord;
import jxl.biff.drawing.ObjRecord;
import jxl.biff.drawing.TextObjectRecord;
import jxl.biff.formula.FormulaException;
import jxl.format.PageOrientation;
import jxl.format.PaperSize;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class SheetReader {
    public static /* synthetic */ Class class$jxl$read$biff$SheetReader;
    private static Logger logger;
    private ButtonPropertySetRecord buttonPropertySet;
    private Cell[][] cells;
    private DataValidation dataValidation;
    private DrawingData drawingData;
    private File excelFile;
    private FormattingRecords formattingRecords;
    private Range[] mergedCells;
    private boolean nineteenFour;
    private int numCols;
    private int numRows;
    private PLSRecord plsRecord;
    private int[] rowBreaks;
    private SSTRecord sharedStrings;
    private SheetImpl sheet;
    private BOFRecord sheetBof;
    private int startPosition;
    private WorkbookParser workbook;
    private BOFRecord workbookBof;
    private WorkbookSettings workbookSettings;
    private WorkspaceInformationRecord workspaceOptions;
    private ArrayList columnInfosArray = new ArrayList();
    private ArrayList sharedFormulas = new ArrayList();
    private ArrayList hyperlinks = new ArrayList();
    private ArrayList rowProperties = new ArrayList(10);
    private ArrayList charts = new ArrayList();
    private ArrayList drawings = new ArrayList();
    private SheetSettings settings = new SheetSettings();

    static {
        Class cls = class$jxl$read$biff$SheetReader;
        if (cls == null) {
            cls = class$("jxl.read.biff.SheetReader");
            class$jxl$read$biff$SheetReader = cls;
        }
        logger = Logger.getLogger(cls);
    }

    public SheetReader(File file, SSTRecord sSTRecord, FormattingRecords formattingRecords, BOFRecord bOFRecord, BOFRecord bOFRecord2, boolean z, WorkbookParser workbookParser, int i2, SheetImpl sheetImpl) {
        this.excelFile = file;
        this.sharedStrings = sSTRecord;
        this.formattingRecords = formattingRecords;
        this.sheetBof = bOFRecord;
        this.workbookBof = bOFRecord2;
        this.nineteenFour = z;
        this.workbook = workbookParser;
        this.startPosition = i2;
        this.sheet = sheetImpl;
        this.workbookSettings = this.workbook.getSettings();
    }

    private void addCell(Cell cell) {
        if (cell.getRow() < this.numRows && cell.getColumn() < this.numCols) {
            if (this.cells[cell.getRow()][cell.getColumn()] != null) {
                StringBuffer stringBuffer = new StringBuffer();
                CellReferenceHelper.getCellReference(cell.getColumn(), cell.getRow(), stringBuffer);
                Logger logger2 = logger;
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append("Cell ");
                stringBuffer2.append(stringBuffer.toString());
                stringBuffer2.append(" already contains data");
                logger2.warn(stringBuffer2.toString());
            }
            this.cells[cell.getRow()][cell.getColumn()] = cell;
            return;
        }
        Logger logger3 = logger;
        StringBuffer stringBuffer3 = new StringBuffer();
        stringBuffer3.append("Cell ");
        stringBuffer3.append(CellReferenceHelper.getCellReference(cell.getColumn(), cell.getRow()));
        stringBuffer3.append(" exceeds defined cell boundaries in Dimension record ");
        stringBuffer3.append("(");
        stringBuffer3.append(this.numCols);
        stringBuffer3.append("x");
        stringBuffer3.append(this.numRows);
        stringBuffer3.append(")");
        logger3.warn(stringBuffer3.toString());
    }

    private void addCellComment(int i2, int i3, String str, double d, double d2) {
        Cell cell = this.cells[i3][i2];
        if (cell == null) {
            Logger logger2 = logger;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Cell at ");
            stringBuffer.append(CellReferenceHelper.getCellReference(i2, i3));
            stringBuffer.append(" not present - adding a blank");
            logger2.warn(stringBuffer.toString());
            MulBlankCell mulBlankCell = new MulBlankCell(i3, i2, 0, this.formattingRecords, this.sheet);
            CellFeatures cellFeatures = new CellFeatures();
            cellFeatures.setReadComment(str, d, d2);
            mulBlankCell.setCellFeatures(cellFeatures);
            addCell(mulBlankCell);
            return;
        }
        if (cell instanceof CellFeaturesAccessor) {
            CellFeaturesAccessor cellFeaturesAccessor = (CellFeaturesAccessor) cell;
            CellFeatures cellFeatures2 = cellFeaturesAccessor.getCellFeatures();
            if (cellFeatures2 == null) {
                cellFeatures2 = new CellFeatures();
                cellFeaturesAccessor.setCellFeatures(cellFeatures2);
            }
            cellFeatures2.setReadComment(str, d, d2);
            return;
        }
        Logger logger3 = logger;
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append("Not able to add comment to cell type ");
        stringBuffer2.append(cell.getClass().getName());
        stringBuffer2.append(" at ");
        stringBuffer2.append(CellReferenceHelper.getCellReference(i2, i3));
        logger3.warn(stringBuffer2.toString());
    }

    private boolean addToSharedFormulas(BaseSharedFormulaRecord baseSharedFormulaRecord) {
        Iterator it = this.sharedFormulas.iterator();
        boolean z = false;
        while (it.hasNext() && !z) {
            z = ((SharedFormulaRecord) it.next()).add(baseSharedFormulaRecord);
        }
        return z;
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw new NoClassDefFoundError(e.getMessage());
        }
    }

    private void handleObjectRecord(ObjRecord objRecord, MsoDrawingRecord msoDrawingRecord, HashMap hashMap) {
        if (msoDrawingRecord == null) {
            logger.warn("Object record is not associated with a drawing  record - ignoring");
            return;
        }
        if (objRecord.getType() == ObjRecord.PICTURE) {
            if (this.drawingData == null) {
                this.drawingData = new DrawingData();
            }
            this.drawings.add(new Drawing(msoDrawingRecord, objRecord, this.drawingData, this.workbook.getDrawingGroup()));
            return;
        }
        if (objRecord.getType() == ObjRecord.EXCELNOTE) {
            if (this.drawingData == null) {
                this.drawingData = new DrawingData();
            }
            Comment comment = new Comment(msoDrawingRecord, objRecord, this.drawingData, this.workbook.getDrawingGroup(), this.workbookSettings);
            Record next = this.excelFile.next();
            if (next.getType() == Type.MSODRAWING) {
                comment.addMso(new MsoDrawingRecord(next));
                next = this.excelFile.next();
            }
            Assert.verify(next.getType() == Type.TXO);
            comment.setTextObject(new TextObjectRecord(next));
            Record next2 = this.excelFile.next();
            Type type = next2.getType();
            Type type2 = Type.CONTINUE;
            Assert.verify(type == type2);
            comment.setText(new ContinueRecord(next2));
            Record next3 = this.excelFile.next();
            if (next3.getType() == type2) {
                comment.setFormatting(new ContinueRecord(next3));
            }
            hashMap.put(new Integer(comment.getObjectId()), comment);
            return;
        }
        if (objRecord.getType() == ObjRecord.BUTTON) {
            if (this.drawingData == null) {
                this.drawingData = new DrawingData();
            }
            Button button = new Button(msoDrawingRecord, objRecord, this.drawingData, this.workbook.getDrawingGroup(), this.workbookSettings);
            Record next4 = this.excelFile.next();
            if (next4.getType() == Type.MSODRAWING) {
                button.addMso(new MsoDrawingRecord(next4));
                next4 = this.excelFile.next();
            }
            Assert.verify(next4.getType() == Type.TXO);
            button.setTextObject(new TextObjectRecord(next4));
            Record next5 = this.excelFile.next();
            Type type3 = next5.getType();
            Type type4 = Type.CONTINUE;
            Assert.verify(type3 == type4);
            button.setText(new ContinueRecord(next5));
            Record next6 = this.excelFile.next();
            if (next6.getType() == type4) {
                button.setFormatting(new ContinueRecord(next6));
            }
            this.drawings.add(button);
            return;
        }
        if (objRecord.getType() != ObjRecord.CHART) {
            Logger logger2 = logger;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(objRecord.getType());
            stringBuffer.append(" on sheet \"");
            stringBuffer.append(this.sheet.getName());
            stringBuffer.append("\" not supported - omitting");
            logger2.warn(stringBuffer.toString());
            if (this.drawingData == null) {
                this.drawingData = new DrawingData();
            }
            this.drawingData.addData(msoDrawingRecord.getData());
            if (this.workbook.getDrawingGroup() != null) {
                this.workbook.getDrawingGroup().setDrawingsOmitted(msoDrawingRecord, objRecord);
            }
        }
    }

    private Cell revertSharedFormula(BaseSharedFormulaRecord baseSharedFormulaRecord) {
        int pos = this.excelFile.getPos();
        this.excelFile.setPos(baseSharedFormulaRecord.getFilePos());
        Record record = baseSharedFormulaRecord.getRecord();
        File file = this.excelFile;
        FormattingRecords formattingRecords = this.formattingRecords;
        WorkbookParser workbookParser = this.workbook;
        FormulaRecord formulaRecord = new FormulaRecord(record, file, formattingRecords, workbookParser, workbookParser, FormulaRecord.ignoreSharedFormula, this.sheet, this.workbookSettings);
        try {
            Cell formula = formulaRecord.getFormula();
            if (formulaRecord.getFormula().getType() == CellType.NUMBER_FORMULA) {
                NumberFormulaRecord numberFormulaRecord = (NumberFormulaRecord) formulaRecord.getFormula();
                if (this.formattingRecords.isDate(formulaRecord.getXFIndex())) {
                    FormattingRecords formattingRecords2 = this.formattingRecords;
                    WorkbookParser workbookParser2 = this.workbook;
                    formula = new DateFormulaRecord(numberFormulaRecord, formattingRecords2, workbookParser2, workbookParser2, this.nineteenFour, this.sheet);
                }
            }
            this.excelFile.setPos(pos);
            return formula;
        } catch (FormulaException e) {
            Logger logger2 = logger;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(CellReferenceHelper.getCellReference(formulaRecord.getColumn(), formulaRecord.getRow()));
            stringBuffer.append(" ");
            stringBuffer.append(e.getMessage());
            logger2.warn(stringBuffer.toString());
            return null;
        }
    }

    public final ButtonPropertySetRecord getButtonPropertySet() {
        return this.buttonPropertySet;
    }

    public final Cell[][] getCells() {
        return this.cells;
    }

    public final ArrayList getCharts() {
        return this.charts;
    }

    public final ArrayList getColumnInfosArray() {
        return this.columnInfosArray;
    }

    public final DataValidation getDataValidation() {
        return this.dataValidation;
    }

    public final ArrayList getDrawings() {
        return this.drawings;
    }

    public final ArrayList getHyperlinks() {
        return this.hyperlinks;
    }

    public final Range[] getMergedCells() {
        return this.mergedCells;
    }

    public final int getNumCols() {
        return this.numCols;
    }

    public final int getNumRows() {
        return this.numRows;
    }

    public final PLSRecord getPLS() {
        return this.plsRecord;
    }

    public final int[] getRowBreaks() {
        return this.rowBreaks;
    }

    public final ArrayList getRowProperties() {
        return this.rowProperties;
    }

    public final SheetSettings getSettings() {
        return this.settings;
    }

    public final WorkspaceInformationRecord getWorkspaceOptions() {
        return this.workspaceOptions;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v55, types: [jxl.read.biff.DateFormulaRecord] */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r27v0, types: [jxl.read.biff.SheetReader] */
    public final void read() {
        DimensionRecord dimensionRecord;
        MsoDrawingRecord msoDrawingRecord;
        ObjRecord objRecord;
        LabelRecord labelRecord;
        HeaderRecord headerRecord;
        FooterRecord footerRecord;
        HorizontalPageBreaksRecord horizontalPageBreaksRecord;
        this.excelFile.setPos(this.startPosition);
        HashMap hashMap = new HashMap();
        boolean z = true;
        int i2 = 0;
        MsoDrawingRecord msoDrawingRecord2 = null;
        ObjRecord objRecord2 = null;
        boolean z2 = true;
        BaseSharedFormulaRecord baseSharedFormulaRecord = null;
        boolean z3 = false;
        Window2Record window2Record = null;
        boolean z4 = true;
        while (z2) {
            Record next = this.excelFile.next();
            if (next.getType() == Type.UNKNOWN && next.getCode() == 0) {
                logger.warn("Biff code zero found");
                if (next.getLength() == 10) {
                    logger.warn("Biff code zero found - trying a dimension record.");
                    next.setType(Type.DIMENSION);
                } else {
                    logger.warn("Biff code zero found - Ignoring.");
                }
            }
            if (next.getType() == Type.DIMENSION) {
                if (this.workbookBof.isBiff8()) {
                    dimensionRecord = new DimensionRecord(next);
                } else {
                    dimensionRecord = new DimensionRecord(next, DimensionRecord.biff7);
                }
                this.numRows = dimensionRecord.getNumberOfRows();
                int numberOfColumns = dimensionRecord.getNumberOfColumns();
                this.numCols = numberOfColumns;
                int i3 = this.numRows;
                int[] iArr = new int[2];
                iArr[z ? 1 : 0] = numberOfColumns;
                iArr[i2] = i3;
                this.cells = (Cell[][]) Array.newInstance((Class<?>) Cell.class, iArr);
            } else if (next.getType() == Type.LABELSST) {
                addCell(new LabelSSTRecord(next, this.sharedStrings, this.formattingRecords, this.sheet));
            } else {
                if (next.getType() != Type.RK && next.getType() != Type.RK2) {
                    if (next.getType() == Type.HLINK) {
                        this.hyperlinks.add(new HyperlinkRecord(next, this.sheet, this.workbookSettings));
                    } else if (next.getType() == Type.MERGEDCELLS) {
                        MergedCellsRecord mergedCellsRecord = new MergedCellsRecord(next, this.sheet);
                        Range[] rangeArr = this.mergedCells;
                        if (rangeArr == null) {
                            this.mergedCells = mergedCellsRecord.getRanges();
                        } else {
                            Range[] rangeArr2 = new Range[rangeArr.length + mergedCellsRecord.getRanges().length];
                            Range[] rangeArr3 = this.mergedCells;
                            System.arraycopy(rangeArr3, i2, rangeArr2, i2, rangeArr3.length);
                            System.arraycopy(mergedCellsRecord.getRanges(), i2, rangeArr2, this.mergedCells.length, mergedCellsRecord.getRanges().length);
                            this.mergedCells = rangeArr2;
                        }
                    } else if (next.getType() == Type.MULRK) {
                        MulRKRecord mulRKRecord = new MulRKRecord(next);
                        int numberOfColumns2 = mulRKRecord.getNumberOfColumns();
                        for (int i4 = 0; i4 < numberOfColumns2; i4++) {
                            int xFIndex = mulRKRecord.getXFIndex(i4);
                            NumberValue numberValue = new NumberValue(mulRKRecord.getRow(), mulRKRecord.getFirstColumn() + i4, RKHelper.getDouble(mulRKRecord.getRKNumber(i4)), xFIndex, this.formattingRecords, this.sheet);
                            if (this.formattingRecords.isDate(xFIndex)) {
                                addCell(new DateRecord(numberValue, xFIndex, this.formattingRecords, this.nineteenFour, this.sheet));
                            } else {
                                numberValue.setNumberFormat(this.formattingRecords.getNumberFormat(xFIndex));
                                addCell(numberValue);
                            }
                        }
                    } else if (next.getType() == Type.NUMBER) {
                        NumberRecord numberRecord = new NumberRecord(next, this.formattingRecords, this.sheet);
                        if (this.formattingRecords.isDate(numberRecord.getXFIndex())) {
                            addCell(new DateRecord(numberRecord, numberRecord.getXFIndex(), this.formattingRecords, this.nineteenFour, this.sheet));
                        } else {
                            addCell(numberRecord);
                        }
                    } else if (next.getType() == Type.BOOLERR) {
                        BooleanRecord booleanRecord = new BooleanRecord(next, this.formattingRecords, this.sheet);
                        if (booleanRecord.isError()) {
                            addCell(new ErrorRecord(booleanRecord.getRecord(), this.formattingRecords, this.sheet));
                        } else {
                            addCell(booleanRecord);
                        }
                    } else if (next.getType() == Type.PRINTGRIDLINES) {
                        this.settings.setPrintGridLines(new PrintGridLinesRecord(next).getPrintGridLines());
                    } else if (next.getType() == Type.PRINTHEADERS) {
                        this.settings.setPrintHeaders(new PrintHeadersRecord(next).getPrintHeaders());
                    } else if (next.getType() == Type.WINDOW2) {
                        Window2Record window2Record2 = new Window2Record(next);
                        this.settings.setShowGridLines(window2Record2.getShowGridLines());
                        this.settings.setDisplayZeroValues(window2Record2.getDisplayZeroValues());
                        this.settings.setSelected(z);
                        window2Record = window2Record2;
                        i2 = 0;
                    } else if (next.getType() == Type.PANE) {
                        PaneRecord paneRecord = new PaneRecord(next);
                        if (window2Record != null && window2Record.getFrozen()) {
                            this.settings.setVerticalFreeze(paneRecord.getRowsVisible());
                            this.settings.setHorizontalFreeze(paneRecord.getColumnsVisible());
                        }
                    } else if (next.getType() != Type.CONTINUE) {
                        if (next.getType() == Type.NOTE) {
                            if (!this.workbookSettings.getDrawingsDisabled()) {
                                NoteRecord noteRecord = new NoteRecord(next);
                                Comment comment = (Comment) hashMap.remove(new Integer(noteRecord.getObjectId()));
                                if (comment == null) {
                                    Logger logger2 = logger;
                                    StringBuffer stringBuffer = new StringBuffer();
                                    stringBuffer.append(" cannot find comment for note id ");
                                    stringBuffer.append(noteRecord.getObjectId());
                                    stringBuffer.append("...ignoring");
                                    logger2.warn(stringBuffer.toString());
                                } else {
                                    comment.setNote(noteRecord);
                                    this.drawings.add(comment);
                                    msoDrawingRecord = msoDrawingRecord2;
                                    objRecord = objRecord2;
                                    addCellComment(comment.getColumn(), comment.getRow(), comment.getText(), comment.getWidth(), comment.getHeight());
                                }
                            }
                        } else {
                            msoDrawingRecord = msoDrawingRecord2;
                            objRecord = objRecord2;
                            if (next.getType() != Type.ARRAY) {
                                if (next.getType() == Type.PROTECT) {
                                    this.settings.setProtected(new ProtectRecord(next).isProtected());
                                } else if (next.getType() == Type.SHAREDFORMULA) {
                                    if (baseSharedFormulaRecord == null) {
                                        logger.warn("Shared template formula is null - trying most recent formula template");
                                        ArrayList arrayList = this.sharedFormulas;
                                        SharedFormulaRecord sharedFormulaRecord = (SharedFormulaRecord) arrayList.get(arrayList.size() - (z ? 1 : 0));
                                        if (sharedFormulaRecord != null) {
                                            baseSharedFormulaRecord = sharedFormulaRecord.getTemplateFormula();
                                        }
                                    }
                                    WorkbookParser workbookParser = this.workbook;
                                    this.sharedFormulas.add(new SharedFormulaRecord(next, baseSharedFormulaRecord, workbookParser, workbookParser, this.sheet));
                                    msoDrawingRecord2 = msoDrawingRecord;
                                    objRecord2 = objRecord;
                                    i2 = 0;
                                    baseSharedFormulaRecord = null;
                                } else if (next.getType() != Type.FORMULA && next.getType() != Type.FORMULA2) {
                                    if (next.getType() == Type.LABEL) {
                                        if (this.workbookBof.isBiff8()) {
                                            labelRecord = new LabelRecord(next, this.formattingRecords, this.sheet, this.workbookSettings);
                                        } else {
                                            labelRecord = new LabelRecord(next, this.formattingRecords, this.sheet, this.workbookSettings, LabelRecord.biff7);
                                        }
                                        addCell(labelRecord);
                                    } else if (next.getType() == Type.RSTRING) {
                                        Assert.verify((this.workbookBof.isBiff8() ? 1 : 0) ^ (z ? 1 : 0));
                                        addCell(new RStringRecord(next, this.formattingRecords, this.sheet, this.workbookSettings, RStringRecord.biff7));
                                    } else if (next.getType() != Type.NAME) {
                                        if (next.getType() == Type.PASSWORD) {
                                            this.settings.setPasswordHash(new PasswordRecord(next).getPasswordHash());
                                        } else if (next.getType() == Type.ROW) {
                                            RowRecord rowRecord = new RowRecord(next);
                                            if (!rowRecord.isDefaultHeight() || !rowRecord.matchesDefaultFontHeight() || rowRecord.isCollapsed() || rowRecord.hasDefaultFormat()) {
                                                this.rowProperties.add(rowRecord);
                                            }
                                        } else if (next.getType() == Type.BLANK) {
                                            if (!this.workbookSettings.getIgnoreBlanks()) {
                                                addCell(new BlankCell(next, this.formattingRecords, this.sheet));
                                            }
                                        } else if (next.getType() == Type.MULBLANK) {
                                            if (!this.workbookSettings.getIgnoreBlanks()) {
                                                MulBlankRecord mulBlankRecord = new MulBlankRecord(next);
                                                int numberOfColumns3 = mulBlankRecord.getNumberOfColumns();
                                                for (int i5 = 0; i5 < numberOfColumns3; i5++) {
                                                    addCell(new MulBlankCell(mulBlankRecord.getRow(), mulBlankRecord.getFirstColumn() + i5, mulBlankRecord.getXFIndex(i5), this.formattingRecords, this.sheet));
                                                }
                                            }
                                        } else if (next.getType() == Type.SCL) {
                                            this.settings.setZoomFactor(new SCLRecord(next).getZoomFactor());
                                        } else if (next.getType() == Type.COLINFO) {
                                            this.columnInfosArray.add(new ColumnInfoRecord(next));
                                        } else if (next.getType() == Type.HEADER) {
                                            if (this.workbookBof.isBiff8()) {
                                                headerRecord = new HeaderRecord(next, this.workbookSettings);
                                            } else {
                                                headerRecord = new HeaderRecord(next, this.workbookSettings, HeaderRecord.biff7);
                                            }
                                            this.settings.setHeader(new HeaderFooter(headerRecord.getHeader()));
                                        } else if (next.getType() == Type.FOOTER) {
                                            if (this.workbookBof.isBiff8()) {
                                                footerRecord = new FooterRecord(next, this.workbookSettings);
                                            } else {
                                                footerRecord = new FooterRecord(next, this.workbookSettings, FooterRecord.biff7);
                                            }
                                            this.settings.setFooter(new HeaderFooter(footerRecord.getFooter()));
                                        } else if (next.getType() == Type.SETUP) {
                                            SetupRecord setupRecord = new SetupRecord(next);
                                            if (setupRecord.isPortrait()) {
                                                this.settings.setOrientation(PageOrientation.PORTRAIT);
                                            } else {
                                                this.settings.setOrientation(PageOrientation.LANDSCAPE);
                                            }
                                            this.settings.setPaperSize(PaperSize.getPaperSize(setupRecord.getPaperSize()));
                                            this.settings.setHeaderMargin(setupRecord.getHeaderMargin());
                                            this.settings.setFooterMargin(setupRecord.getFooterMargin());
                                            this.settings.setScaleFactor(setupRecord.getScaleFactor());
                                            this.settings.setPageStart(setupRecord.getPageStart());
                                            this.settings.setFitWidth(setupRecord.getFitWidth());
                                            this.settings.setFitHeight(setupRecord.getFitHeight());
                                            this.settings.setHorizontalPrintResolution(setupRecord.getHorizontalPrintResolution());
                                            this.settings.setVerticalPrintResolution(setupRecord.getVerticalPrintResolution());
                                            this.settings.setCopies(setupRecord.getCopies());
                                            WorkspaceInformationRecord workspaceInformationRecord = this.workspaceOptions;
                                            if (workspaceInformationRecord != null) {
                                                this.settings.setFitToPages(workspaceInformationRecord.getFitToPages());
                                            }
                                        } else if (next.getType() == Type.WSBOOL) {
                                            this.workspaceOptions = new WorkspaceInformationRecord(next);
                                        } else if (next.getType() == Type.DEFCOLWIDTH) {
                                            this.settings.setDefaultColumnWidth(new DefaultColumnWidthRecord(next).getWidth());
                                        } else if (next.getType() == Type.DEFAULTROWHEIGHT) {
                                            DefaultRowHeightRecord defaultRowHeightRecord = new DefaultRowHeightRecord(next);
                                            if (defaultRowHeightRecord.getHeight() != 0) {
                                                this.settings.setDefaultRowHeight(defaultRowHeightRecord.getHeight());
                                            }
                                        } else if (next.getType() == Type.LEFTMARGIN) {
                                            this.settings.setLeftMargin(new LeftMarginRecord(next).getMargin());
                                        } else if (next.getType() == Type.RIGHTMARGIN) {
                                            this.settings.setRightMargin(new RightMarginRecord(next).getMargin());
                                        } else if (next.getType() == Type.TOPMARGIN) {
                                            this.settings.setTopMargin(new TopMarginRecord(next).getMargin());
                                        } else if (next.getType() == Type.BOTTOMMARGIN) {
                                            this.settings.setBottomMargin(new BottomMarginRecord(next).getMargin());
                                        } else if (next.getType() == Type.HORIZONTALPAGEBREAKS) {
                                            if (this.workbookBof.isBiff8()) {
                                                horizontalPageBreaksRecord = new HorizontalPageBreaksRecord(next);
                                            } else {
                                                horizontalPageBreaksRecord = new HorizontalPageBreaksRecord(next, HorizontalPageBreaksRecord.biff7);
                                            }
                                            this.rowBreaks = horizontalPageBreaksRecord.getRowBreaks();
                                        } else if (next.getType() == Type.PLS) {
                                            this.plsRecord = new PLSRecord(next);
                                        } else if (next.getType() != Type.DVAL) {
                                            if (next.getType() == Type.HCENTER) {
                                                this.settings.setHorizontalCentre(new CentreRecord(next).isCentre());
                                            } else if (next.getType() == Type.VCENTER) {
                                                this.settings.setVerticalCentre(new CentreRecord(next).isCentre());
                                            } else if (next.getType() != Type.DV) {
                                                if (next.getType() == Type.OBJ) {
                                                    objRecord2 = new ObjRecord(next);
                                                    if (!this.workbookSettings.getDrawingsDisabled()) {
                                                        handleObjectRecord(objRecord2, msoDrawingRecord, hashMap);
                                                    }
                                                    if (objRecord2.getType() != ObjRecord.CHART) {
                                                        msoDrawingRecord2 = null;
                                                        objRecord2 = null;
                                                    } else {
                                                        msoDrawingRecord2 = msoDrawingRecord;
                                                    }
                                                    z = true;
                                                    i2 = 0;
                                                } else {
                                                    if (next.getType() == Type.MSODRAWING) {
                                                        if (!this.workbookSettings.getDrawingsDisabled()) {
                                                            if (msoDrawingRecord != null) {
                                                                this.drawingData.addRawData(msoDrawingRecord.getData());
                                                            }
                                                            msoDrawingRecord2 = new MsoDrawingRecord(next);
                                                            if (z4) {
                                                                msoDrawingRecord2.setFirst();
                                                                objRecord2 = objRecord;
                                                                z = true;
                                                                i2 = 0;
                                                                z4 = false;
                                                            } else {
                                                                objRecord2 = objRecord;
                                                            }
                                                        }
                                                    } else if (next.getType() == Type.BUTTONPROPERTYSET) {
                                                        this.buttonPropertySet = new ButtonPropertySetRecord(next);
                                                    } else if (next.getType() == Type.BOF) {
                                                        BOFRecord bOFRecord = new BOFRecord(next);
                                                        Assert.verify(!bOFRecord.isWorksheet());
                                                        int pos = (this.excelFile.getPos() - next.getLength()) - 4;
                                                        Record next2 = this.excelFile.next();
                                                        while (next2.getCode() != Type.EOF.value) {
                                                            next2 = this.excelFile.next();
                                                        }
                                                        if (bOFRecord.isChart()) {
                                                            if (!this.workbook.getWorkbookBof().isBiff8()) {
                                                                logger.warn("only biff8 charts are supported");
                                                            } else {
                                                                if (this.drawingData == null) {
                                                                    this.drawingData = new DrawingData();
                                                                }
                                                                if (!this.workbookSettings.getDrawingsDisabled()) {
                                                                    Chart chart = new Chart(msoDrawingRecord, objRecord, this.drawingData, pos, this.excelFile.getPos(), this.excelFile, this.workbookSettings);
                                                                    this.charts.add(chart);
                                                                    if (this.workbook.getDrawingGroup() != null) {
                                                                        this.workbook.getDrawingGroup().add(chart);
                                                                    }
                                                                }
                                                            }
                                                            msoDrawingRecord2 = null;
                                                            objRecord = null;
                                                        } else {
                                                            msoDrawingRecord2 = msoDrawingRecord;
                                                        }
                                                        if (this.sheetBof.isChart()) {
                                                            z2 = false;
                                                        }
                                                        objRecord2 = objRecord;
                                                    } else if (next.getType() == Type.EOF) {
                                                        msoDrawingRecord2 = msoDrawingRecord;
                                                        objRecord2 = objRecord;
                                                        z = true;
                                                        i2 = 0;
                                                        z2 = false;
                                                    }
                                                    z = true;
                                                    i2 = 0;
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    File file = this.excelFile;
                                    FormattingRecords formattingRecords = this.formattingRecords;
                                    WorkbookParser workbookParser2 = this.workbook;
                                    FormulaRecord formulaRecord = new FormulaRecord(next, file, formattingRecords, workbookParser2, workbookParser2, this.sheet, this.workbookSettings);
                                    if (formulaRecord.isShared()) {
                                        BaseSharedFormulaRecord baseSharedFormulaRecord2 = (BaseSharedFormulaRecord) formulaRecord.getFormula();
                                        z3 = addToSharedFormulas(baseSharedFormulaRecord2);
                                        if (z3) {
                                            baseSharedFormulaRecord2 = baseSharedFormulaRecord;
                                        }
                                        if (!z3 && baseSharedFormulaRecord != null) {
                                            addCell(revertSharedFormula(baseSharedFormulaRecord));
                                        }
                                        baseSharedFormulaRecord = baseSharedFormulaRecord2;
                                    } else {
                                        CellValue formula = formulaRecord.getFormula();
                                        try {
                                            if (formulaRecord.getFormula().getType() == CellType.NUMBER_FORMULA) {
                                                NumberFormulaRecord numberFormulaRecord = (NumberFormulaRecord) formulaRecord.getFormula();
                                                if (this.formattingRecords.isDate(numberFormulaRecord.getXFIndex())) {
                                                    FormattingRecords formattingRecords2 = this.formattingRecords;
                                                    WorkbookParser workbookParser3 = this.workbook;
                                                    formula = new DateFormulaRecord(numberFormulaRecord, formattingRecords2, workbookParser3, workbookParser3, this.nineteenFour, this.sheet);
                                                }
                                            }
                                            addCell(formula);
                                        } catch (FormulaException e) {
                                            Logger logger3 = logger;
                                            StringBuffer stringBuffer2 = new StringBuffer();
                                            stringBuffer2.append(CellReferenceHelper.getCellReference(formula.getColumn(), formula.getRow()));
                                            stringBuffer2.append(" ");
                                            stringBuffer2.append(e.getMessage());
                                            logger3.warn(stringBuffer2.toString());
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    msoDrawingRecord = msoDrawingRecord2;
                    objRecord = objRecord2;
                    RKRecord rKRecord = new RKRecord(next, this.formattingRecords, this.sheet);
                    if (this.formattingRecords.isDate(rKRecord.getXFIndex())) {
                        addCell(new DateRecord(rKRecord, rKRecord.getXFIndex(), this.formattingRecords, this.nineteenFour, this.sheet));
                    } else {
                        addCell(rKRecord);
                    }
                }
                msoDrawingRecord2 = msoDrawingRecord;
                objRecord2 = objRecord;
                z = true;
                i2 = 0;
            }
            msoDrawingRecord = msoDrawingRecord2;
            objRecord = objRecord2;
            msoDrawingRecord2 = msoDrawingRecord;
            objRecord2 = objRecord;
            z = true;
            i2 = 0;
        }
        MsoDrawingRecord msoDrawingRecord3 = msoDrawingRecord2;
        ObjRecord objRecord3 = objRecord2;
        this.excelFile.restorePos();
        Iterator it = this.sharedFormulas.iterator();
        while (it.hasNext()) {
            for (Cell cell : ((SharedFormulaRecord) it.next()).getFormulas(this.formattingRecords, this.nineteenFour)) {
                addCell(cell);
            }
        }
        if (!z3 && baseSharedFormulaRecord != null) {
            addCell(revertSharedFormula(baseSharedFormulaRecord));
        }
        if (msoDrawingRecord3 != null && this.workbook.getDrawingGroup() != null) {
            this.workbook.getDrawingGroup().setDrawingsOmitted(msoDrawingRecord3, objRecord3);
        }
        if (hashMap.isEmpty()) {
            return;
        }
        logger.warn("Not all comments have a corresponding Note record");
    }
}

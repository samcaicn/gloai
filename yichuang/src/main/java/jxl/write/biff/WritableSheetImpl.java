package jxl.write.biff;

import common.Assert;
import common.Logger;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.TreeSet;
import jxl.BooleanCell;
import jxl.Cell;
import jxl.CellType;
import jxl.CellView;
import jxl.DateCell;
import jxl.HeaderFooter;
import jxl.Hyperlink;
import jxl.Image;
import jxl.LabelCell;
import jxl.NumberCell;
import jxl.Range;
import jxl.Sheet;
import jxl.SheetSettings;
import jxl.WorkbookSettings;
import jxl.biff.EmptyCell;
import jxl.biff.FormattingRecords;
import jxl.biff.FormulaData;
import jxl.biff.IndexMapping;
import jxl.biff.NumFormatRecordsException;
import jxl.biff.SheetRangeImpl;
import jxl.biff.WorkspaceInformationRecord;
import jxl.biff.XFRecord;
import jxl.biff.drawing.Button;
import jxl.biff.drawing.Chart;
import jxl.biff.drawing.Comment;
import jxl.biff.drawing.Drawing;
import jxl.biff.drawing.DrawingGroupObject;
import jxl.format.CellFormat;
import jxl.format.PageOrientation;
import jxl.format.PaperSize;
import jxl.read.biff.SheetImpl;
import jxl.write.Blank;
import jxl.write.Boolean;
import jxl.write.DateTime;
import jxl.write.Label;
import jxl.write.Number;
import jxl.write.WritableCell;
import jxl.write.WritableHyperlink;
import jxl.write.WritableImage;
import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;
import jxl.write.WriteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class WritableSheetImpl implements WritableSheet {
    public static /* synthetic */ Class class$jxl$write$biff$WritableSheetImpl = null;
    private static final char[] illegalSheetNameCharacters;
    private static final String[] imageTypes;
    private static Logger logger = null;
    private static final int maxSheetNameLength = 31;
    private static final int numRowsPerSheet = 65536;
    private static final int rowGrowSize = 10;
    private ButtonPropertySetRecord buttonPropertySet;
    private DataValidation dataValidation;
    private FormattingRecords formatRecords;
    private String name;
    private File outputFile;
    private PLSRecord plsRecord;
    private SharedStrings sharedStrings;
    private SheetWriter sheetWriter;
    private WritableWorkbookImpl workbook;
    private WorkbookSettings workbookSettings;
    private RowRecord[] rows = new RowRecord[0];
    private int numRows = 0;
    private int numColumns = 0;
    private boolean chartOnly = false;
    private boolean drawingsModified = false;
    private TreeSet columnFormats = new TreeSet(new ColumnInfoComparator());
    private ArrayList hyperlinks = new ArrayList();
    private MergedCells mergedCells = new MergedCells(this);
    private ArrayList rowBreaks = new ArrayList();
    private ArrayList drawings = new ArrayList();
    private ArrayList images = new ArrayList();
    private SheetSettings settings = new SheetSettings();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class ColumnInfoComparator implements Comparator {
        private ColumnInfoComparator() {
        }

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            if (obj == obj2) {
                return 0;
            }
            Assert.verify(obj instanceof ColumnInfoRecord);
            Assert.verify(obj2 instanceof ColumnInfoRecord);
            return ((ColumnInfoRecord) obj).getColumn() - ((ColumnInfoRecord) obj2).getColumn();
        }

        @Override // java.util.Comparator
        public boolean equals(Object obj) {
            return obj == this;
        }
    }

    static {
        Class cls = class$jxl$write$biff$WritableSheetImpl;
        if (cls == null) {
            cls = class$("jxl.write.biff.WritableSheetImpl");
            class$jxl$write$biff$WritableSheetImpl = cls;
        }
        logger = Logger.getLogger(cls);
        illegalSheetNameCharacters = new char[]{'*', ':', '?', '\\'};
        imageTypes = new String[]{"png"};
    }

    public WritableSheetImpl(String str, File file, FormattingRecords formattingRecords, SharedStrings sharedStrings, WorkbookSettings workbookSettings, WritableWorkbookImpl writableWorkbookImpl) {
        this.name = validateName(str);
        this.outputFile = file;
        this.workbook = writableWorkbookImpl;
        this.formatRecords = formattingRecords;
        this.sharedStrings = sharedStrings;
        this.workbookSettings = workbookSettings;
        this.sheetWriter = new SheetWriter(this.outputFile, this, this.workbookSettings);
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw new NoClassDefFoundError(e.getMessage());
        }
    }

    private void copyCells(Sheet sheet) {
        int rows = sheet.getRows();
        for (int i2 = 0; i2 < rows; i2++) {
            for (Cell cell : sheet.getRow(i2)) {
                CellType type = cell.getType();
                try {
                    if (type == CellType.LABEL) {
                        addCell(new Label((LabelCell) cell));
                    } else if (type == CellType.NUMBER) {
                        addCell(new Number((NumberCell) cell));
                    } else if (type == CellType.DATE) {
                        addCell(new DateTime((DateCell) cell));
                    } else if (type == CellType.BOOLEAN) {
                        addCell(new Boolean((BooleanCell) cell));
                    } else if (type == CellType.NUMBER_FORMULA) {
                        addCell(new ReadNumberFormulaRecord((FormulaData) cell));
                    } else if (type == CellType.STRING_FORMULA) {
                        addCell(new ReadStringFormulaRecord((FormulaData) cell));
                    } else if (type == CellType.BOOLEAN_FORMULA) {
                        addCell(new ReadBooleanFormulaRecord((FormulaData) cell));
                    } else if (type == CellType.DATE_FORMULA) {
                        addCell(new ReadDateFormulaRecord((FormulaData) cell));
                    } else if (type == CellType.FORMULA_ERROR) {
                        addCell(new ReadErrorFormulaRecord((FormulaData) cell));
                    } else if (type == CellType.EMPTY && cell.getCellFormat() != null) {
                        addCell(new Blank(cell));
                    }
                } catch (WriteException unused) {
                    Assert.verify(false);
                }
            }
        }
    }

    private Chart[] getCharts() {
        return this.sheetWriter.getCharts();
    }

    private DrawingGroupObject[] getDrawings() {
        return (DrawingGroupObject[]) this.drawings.toArray(new DrawingGroupObject[this.drawings.size()]);
    }

    private RowRecord getRowRecord(int i2) {
        if (i2 < 65536) {
            RowRecord[] rowRecordArr = this.rows;
            if (i2 >= rowRecordArr.length) {
                RowRecord[] rowRecordArr2 = new RowRecord[Math.max(rowRecordArr.length + 10, i2 + 1)];
                this.rows = rowRecordArr2;
                System.arraycopy(rowRecordArr, 0, rowRecordArr2, 0, rowRecordArr.length);
            }
            RowRecord rowRecord = this.rows[i2];
            if (rowRecord != null) {
                return rowRecord;
            }
            RowRecord rowRecord2 = new RowRecord(i2);
            this.rows[i2] = rowRecord2;
            return rowRecord2;
        }
        throw new RowsExceededException();
    }

    private WorkspaceInformationRecord getWorkspaceOptions() {
        return this.sheetWriter.getWorkspaceOptions();
    }

    private String validateName(String str) {
        int i2 = 0;
        if (str.length() > 31) {
            Logger logger2 = logger;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Sheet name ");
            stringBuffer.append(str);
            stringBuffer.append(" too long - truncating");
            logger2.warn(stringBuffer.toString());
            str = str.substring(0, 31);
        }
        if (str.charAt(0) == '\'') {
            logger.warn("Sheet naming cannot start with ' - removing");
            str = str.substring(1);
        }
        while (true) {
            char[] cArr = illegalSheetNameCharacters;
            if (i2 >= cArr.length) {
                return str;
            }
            String replace = str.replace(cArr[i2], '@');
            if (str != replace) {
                Logger logger3 = logger;
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append(cArr[i2]);
                stringBuffer2.append(" is not a valid character within a sheet name - replacing");
                logger3.warn(stringBuffer2.toString());
            }
            i2++;
            str = replace;
        }
    }

    @Override // jxl.write.WritableSheet
    public void addCell(WritableCell writableCell) {
        if (writableCell.getType() == CellType.EMPTY && writableCell != null && writableCell.getCellFormat() == null) {
            return;
        }
        CellValue cellValue = (CellValue) writableCell;
        if (!cellValue.isReferenced()) {
            int row = writableCell.getRow();
            RowRecord rowRecord = getRowRecord(row);
            rowRecord.addCell(cellValue);
            this.numRows = Math.max(row + 1, this.numRows);
            this.numColumns = Math.max(this.numColumns, rowRecord.getMaxColumn());
            cellValue.setCellDetails(this.formatRecords, this.sharedStrings, this);
            return;
        }
        throw new JxlWriteException(JxlWriteException.cellReferenced);
    }

    public void addDrawing(DrawingGroupObject drawingGroupObject) {
        this.drawings.add(drawingGroupObject);
        Assert.verify(!(drawingGroupObject instanceof Drawing));
    }

    @Override // jxl.write.WritableSheet
    public void addHyperlink(WritableHyperlink writableHyperlink) {
        String contents;
        Cell cell = getCell(writableHyperlink.getColumn(), writableHyperlink.getRow());
        if (!writableHyperlink.isFile() && !writableHyperlink.isUNC()) {
            if (writableHyperlink.isURL()) {
                contents = writableHyperlink.getContents();
                if (contents == null) {
                    contents = writableHyperlink.getURL().toString();
                }
            } else {
                contents = writableHyperlink.isLocation() ? writableHyperlink.getContents() : null;
            }
        } else {
            contents = writableHyperlink.getContents();
            if (contents == null) {
                contents = writableHyperlink.getFile().getPath();
            }
        }
        if (cell.getType() == CellType.LABEL) {
            Label label = (Label) cell;
            label.setString(contents);
            label.setCellFormat(WritableWorkbook.HYPERLINK_STYLE);
        } else {
            addCell(new Label(writableHyperlink.getColumn(), writableHyperlink.getRow(), contents, WritableWorkbook.HYPERLINK_STYLE));
        }
        for (int row = writableHyperlink.getRow(); row <= writableHyperlink.getLastRow(); row++) {
            for (int column = writableHyperlink.getColumn(); column <= writableHyperlink.getLastColumn(); column++) {
                if (row != writableHyperlink.getRow() && column != writableHyperlink.getColumn()) {
                    RowRecord[] rowRecordArr = this.rows;
                    if (rowRecordArr[row] != null) {
                        rowRecordArr[row].removeCell(column);
                    }
                }
            }
        }
        writableHyperlink.initialize(this);
        this.hyperlinks.add(writableHyperlink);
    }

    @Override // jxl.write.WritableSheet
    public void addImage(WritableImage writableImage) {
        String str;
        boolean z;
        java.io.File imageFile = writableImage.getImageFile();
        int i2 = 1;
        if (imageFile != null) {
            String name = imageFile.getName();
            int lastIndexOf = name.lastIndexOf(46);
            str = lastIndexOf != -1 ? name.substring(lastIndexOf + 1) : "";
            int i3 = 0;
            z = false;
            while (true) {
                String[] strArr = imageTypes;
                if (i3 >= strArr.length || z) {
                    break;
                }
                if (str.equalsIgnoreCase(strArr[i3])) {
                    z = true;
                }
                i3++;
            }
        } else {
            str = "?";
            z = true;
        }
        if (z) {
            this.workbook.addDrawing(writableImage);
            this.drawings.add(writableImage);
            this.images.add(writableImage);
            return;
        }
        StringBuffer stringBuffer = new StringBuffer("Image type ");
        stringBuffer.append(str);
        stringBuffer.append(" not supported.  Supported types are ");
        stringBuffer.append(imageTypes[0]);
        while (true) {
            String[] strArr2 = imageTypes;
            if (i2 < strArr2.length) {
                stringBuffer.append(", ");
                stringBuffer.append(strArr2[i2]);
                i2++;
            } else {
                logger.warn(stringBuffer.toString());
                return;
            }
        }
    }

    @Override // jxl.write.WritableSheet
    public void addRowPageBreak(int i2) {
        Iterator it = this.rowBreaks.iterator();
        boolean z = false;
        while (it.hasNext() && !z) {
            if (((Integer) it.next()).intValue() == i2) {
                z = true;
            }
        }
        if (z) {
            return;
        }
        this.rowBreaks.add(new Integer(i2));
    }

    public void checkMergedBorders() {
        this.sheetWriter.setWriteData(this.rows, this.rowBreaks, this.hyperlinks, this.mergedCells, this.columnFormats);
        this.sheetWriter.setDimensions(getRows(), getColumns());
        this.sheetWriter.checkMergedBorders();
    }

    public void copy(Sheet sheet) {
        this.settings = new SheetSettings(sheet.getSettings());
        copyCells(sheet);
        SheetImpl sheetImpl = (SheetImpl) sheet;
        for (jxl.read.biff.ColumnInfoRecord columnInfoRecord : sheetImpl.getColumnInfos()) {
            for (int startColumn = columnInfoRecord.getStartColumn(); startColumn <= columnInfoRecord.getEndColumn(); startColumn++) {
                ColumnInfoRecord columnInfoRecord2 = new ColumnInfoRecord(columnInfoRecord, startColumn, this.formatRecords);
                columnInfoRecord2.setHidden(columnInfoRecord.getHidden());
                this.columnFormats.add(columnInfoRecord2);
            }
        }
        for (Hyperlink hyperlink : sheet.getHyperlinks()) {
            this.hyperlinks.add(new WritableHyperlink(hyperlink, this));
        }
        for (Range range : sheet.getMergedCells()) {
            this.mergedCells.add(new SheetRangeImpl((SheetRangeImpl) range, this));
        }
        try {
            jxl.read.biff.RowRecord[] rowProperties = sheetImpl.getRowProperties();
            for (int i2 = 0; i2 < rowProperties.length; i2++) {
                getRowRecord(rowProperties[i2].getRowNumber()).setRowDetails(rowProperties[i2].getRowHeight(), rowProperties[i2].matchesDefaultFontHeight(), rowProperties[i2].isCollapsed(), rowProperties[i2].hasDefaultFormat() ? this.formatRecords.getXFRecord(rowProperties[i2].getXFIndex()) : null);
            }
        } catch (RowsExceededException unused) {
            Assert.verify(false);
        }
        int[] rowPageBreaks = sheetImpl.getRowPageBreaks();
        if (rowPageBreaks != null) {
            for (int i3 : rowPageBreaks) {
                this.rowBreaks.add(new Integer(i3));
            }
        }
        jxl.read.biff.DataValidation dataValidation = sheetImpl.getDataValidation();
        if (dataValidation != null) {
            this.dataValidation = new DataValidation(dataValidation, this.workbook, this.workbookSettings);
        }
        this.sheetWriter.setCharts(sheetImpl.getCharts());
        DrawingGroupObject[] drawings = sheetImpl.getDrawings();
        int i4 = 0;
        while (true) {
            if (i4 >= drawings.length) {
                break;
            }
            if (drawings[i4] instanceof Drawing) {
                WritableImage writableImage = new WritableImage(drawings[i4], this.workbook.getDrawingGroup());
                this.drawings.add(writableImage);
                this.images.add(writableImage);
            } else if (drawings[i4] instanceof Comment) {
                Comment comment = new Comment(drawings[i4], this.workbook.getDrawingGroup(), this.workbookSettings);
                this.drawings.add(comment);
                CellValue cellValue = (CellValue) getWritableCell(comment.getColumn(), comment.getRow());
                Assert.verify(cellValue.getCellFeatures() != null);
                cellValue.getWritableCellFeatures().setCommentDrawing(comment);
            } else if (drawings[i4] instanceof Button) {
                this.drawings.add(new Button(drawings[i4], this.workbook.getDrawingGroup(), this.workbookSettings));
            }
            i4++;
        }
        this.sheetWriter.setWorkspaceOptions(sheetImpl.getWorkspaceOptions());
        if (sheetImpl.getSheetBof().isChart()) {
            this.chartOnly = true;
            this.sheetWriter.setChartOnly();
        }
        if (sheetImpl.getPLS() != null) {
            if (sheetImpl.getWorkbookBof().isBiff7()) {
                logger.warn("Cannot copy Biff7 print settings record - ignoring");
            } else {
                this.plsRecord = new PLSRecord(sheetImpl.getPLS());
            }
        }
        if (sheetImpl.getButtonPropertySet() != null) {
            this.buttonPropertySet = new ButtonPropertySetRecord(sheetImpl.getButtonPropertySet());
        }
    }

    @Override // jxl.Sheet
    public Cell findCell(String str) {
        Cell cell = null;
        boolean z = false;
        for (int i2 = 0; i2 < getRows() && !z; i2++) {
            Cell[] row = getRow(i2);
            for (int i3 = 0; i3 < row.length && !z; i3++) {
                if (row[i3].getContents().equals(str)) {
                    cell = row[i3];
                    z = true;
                }
            }
        }
        return cell;
    }

    @Override // jxl.Sheet
    public LabelCell findLabelCell(String str) {
        LabelCell labelCell = null;
        boolean z = false;
        for (int i2 = 0; i2 < getRows() && !z; i2++) {
            Cell[] row = getRow(i2);
            for (int i3 = 0; i3 < row.length && !z; i3++) {
                if ((row[i3].getType() == CellType.LABEL || row[i3].getType() == CellType.STRING_FORMULA) && row[i3].getContents().equals(str)) {
                    labelCell = (LabelCell) row[i3];
                    z = true;
                }
            }
        }
        return labelCell;
    }

    @Override // jxl.Sheet
    public Cell getCell(int i2, int i3) {
        return getWritableCell(i2, i3);
    }

    @Override // jxl.Sheet
    public Cell[] getColumn(int i2) {
        int i3 = this.numRows - 1;
        boolean z = false;
        while (i3 >= 0 && !z) {
            if (getCell(i2, i3).getType() != CellType.EMPTY) {
                z = true;
            } else {
                i3--;
            }
        }
        Cell[] cellArr = new Cell[i3 + 1];
        for (int i4 = 0; i4 <= i3; i4++) {
            cellArr[i4] = getCell(i2, i4);
        }
        return cellArr;
    }

    @Override // jxl.Sheet
    public CellFormat getColumnFormat(int i2) {
        return getColumnView(i2).getFormat();
    }

    public ColumnInfoRecord getColumnInfo(int i2) {
        Iterator it = this.columnFormats.iterator();
        boolean z = false;
        ColumnInfoRecord columnInfoRecord = null;
        while (it.hasNext() && !z) {
            columnInfoRecord = (ColumnInfoRecord) it.next();
            if (columnInfoRecord.getColumn() >= i2) {
                z = true;
            }
        }
        if (z && columnInfoRecord.getColumn() == i2) {
            return columnInfoRecord;
        }
        return null;
    }

    @Override // jxl.Sheet
    public CellView getColumnView(int i2) {
        ColumnInfoRecord columnInfo = getColumnInfo(i2);
        CellView cellView = new CellView();
        if (columnInfo != null) {
            cellView.setDimension(columnInfo.getWidth() / 256);
            cellView.setSize(columnInfo.getWidth());
            cellView.setHidden(columnInfo.getHidden());
            cellView.setFormat(columnInfo.getCellFormat());
        } else {
            cellView.setDimension(this.settings.getDefaultColumnWidth() / 256);
            cellView.setSize(this.settings.getDefaultColumnWidth());
        }
        return cellView;
    }

    @Override // jxl.Sheet
    public int getColumnWidth(int i2) {
        return getColumnView(i2).getDimension();
    }

    @Override // jxl.Sheet
    public int getColumns() {
        return this.numColumns;
    }

    @Override // jxl.Sheet
    public Image getDrawing(int i2) {
        return (Image) this.images.get(i2);
    }

    public final FooterRecord getFooter() {
        return this.sheetWriter.getFooter();
    }

    public final HeaderRecord getHeader() {
        return this.sheetWriter.getHeader();
    }

    @Override // jxl.Sheet
    public Hyperlink[] getHyperlinks() {
        Hyperlink[] hyperlinkArr = new Hyperlink[this.hyperlinks.size()];
        for (int i2 = 0; i2 < this.hyperlinks.size(); i2++) {
            hyperlinkArr[i2] = (Hyperlink) this.hyperlinks.get(i2);
        }
        return hyperlinkArr;
    }

    @Override // jxl.write.WritableSheet
    public WritableImage getImage(int i2) {
        return (WritableImage) this.images.get(i2);
    }

    @Override // jxl.Sheet
    public Range[] getMergedCells() {
        return this.mergedCells.getMergedCells();
    }

    @Override // jxl.Sheet
    public String getName() {
        return this.name;
    }

    @Override // jxl.write.WritableSheet, jxl.Sheet
    public int getNumberOfImages() {
        return this.images.size();
    }

    @Override // jxl.Sheet
    public Cell[] getRow(int i2) {
        int i3 = this.numColumns - 1;
        boolean z = false;
        while (i3 >= 0 && !z) {
            if (getCell(i3, i2).getType() != CellType.EMPTY) {
                z = true;
            } else {
                i3--;
            }
        }
        Cell[] cellArr = new Cell[i3 + 1];
        for (int i4 = 0; i4 <= i3; i4++) {
            cellArr[i4] = getCell(i4, i2);
        }
        return cellArr;
    }

    @Override // jxl.Sheet
    public int getRowHeight(int i2) {
        return getRowView(i2).getDimension();
    }

    public RowRecord getRowInfo(int i2) {
        if (i2 < 0) {
            return null;
        }
        RowRecord[] rowRecordArr = this.rows;
        if (i2 > rowRecordArr.length) {
            return null;
        }
        return rowRecordArr[i2];
    }

    @Override // jxl.Sheet
    public CellView getRowView(int i2) {
        CellView cellView = new CellView();
        try {
            RowRecord rowRecord = getRowRecord(i2);
            if (rowRecord != null && !rowRecord.isDefaultHeight()) {
                if (rowRecord.isCollapsed()) {
                    cellView.setHidden(true);
                } else {
                    cellView.setDimension(rowRecord.getRowHeight());
                    cellView.setSize(rowRecord.getRowHeight());
                }
                return cellView;
            }
            cellView.setDimension(this.settings.getDefaultRowHeight());
            cellView.setSize(this.settings.getDefaultRowHeight());
            return cellView;
        } catch (RowsExceededException unused) {
            cellView.setDimension(this.settings.getDefaultRowHeight());
            cellView.setSize(this.settings.getDefaultRowHeight());
            return cellView;
        }
    }

    @Override // jxl.Sheet
    public int getRows() {
        return this.numRows;
    }

    @Override // jxl.Sheet
    public SheetSettings getSettings() {
        return this.settings;
    }

    public WritableWorkbookImpl getWorkbook() {
        return this.workbook;
    }

    public WorkbookSettings getWorkbookSettings() {
        return this.workbookSettings;
    }

    @Override // jxl.write.WritableSheet
    public WritableCell getWritableCell(int i2, int i3) {
        RowRecord[] rowRecordArr = this.rows;
        CellValue cell = (i3 >= rowRecordArr.length || rowRecordArr[i3] == null) ? null : rowRecordArr[i3].getCell(i2);
        return cell == null ? new EmptyCell(i2, i3) : cell;
    }

    @Override // jxl.write.WritableSheet
    public WritableHyperlink[] getWritableHyperlinks() {
        WritableHyperlink[] writableHyperlinkArr = new WritableHyperlink[this.hyperlinks.size()];
        for (int i2 = 0; i2 < this.hyperlinks.size(); i2++) {
            writableHyperlinkArr[i2] = (WritableHyperlink) this.hyperlinks.get(i2);
        }
        return writableHyperlinkArr;
    }

    @Override // jxl.write.WritableSheet
    public void insertColumn(int i2) {
        if (i2 < 0 || i2 >= this.numColumns) {
            return;
        }
        for (int i3 = 0; i3 < this.numRows; i3++) {
            RowRecord[] rowRecordArr = this.rows;
            if (rowRecordArr[i3] != null) {
                rowRecordArr[i3].insertColumn(i2);
            }
        }
        Iterator it = this.hyperlinks.iterator();
        while (it.hasNext()) {
            ((HyperlinkRecord) it.next()).insertColumn(i2);
        }
        Iterator it2 = this.columnFormats.iterator();
        while (it2.hasNext()) {
            ColumnInfoRecord columnInfoRecord = (ColumnInfoRecord) it2.next();
            if (columnInfoRecord.getColumn() >= i2) {
                columnInfoRecord.incrementColumn();
            }
        }
        DataValidation dataValidation = this.dataValidation;
        if (dataValidation != null) {
            dataValidation.insertColumn(i2);
        }
        this.mergedCells.insertColumn(i2);
        if (this.workbookSettings.getFormulaAdjust()) {
            this.workbook.columnInserted(this, i2);
        }
        this.numColumns++;
    }

    @Override // jxl.write.WritableSheet
    public void insertRow(int i2) {
        int i3;
        if (i2 < 0 || i2 >= (i3 = this.numRows)) {
            return;
        }
        RowRecord[] rowRecordArr = this.rows;
        if (i3 == rowRecordArr.length) {
            this.rows = new RowRecord[rowRecordArr.length + 10];
        } else {
            this.rows = new RowRecord[rowRecordArr.length];
        }
        System.arraycopy(rowRecordArr, 0, this.rows, 0, i2);
        int i4 = i2 + 1;
        System.arraycopy(rowRecordArr, i2, this.rows, i4, this.numRows - i2);
        while (i4 <= this.numRows) {
            RowRecord[] rowRecordArr2 = this.rows;
            if (rowRecordArr2[i4] != null) {
                rowRecordArr2[i4].incrementRow();
            }
            i4++;
        }
        Iterator it = this.hyperlinks.iterator();
        while (it.hasNext()) {
            ((HyperlinkRecord) it.next()).insertRow(i2);
        }
        DataValidation dataValidation = this.dataValidation;
        if (dataValidation != null) {
            dataValidation.insertRow(i2);
        }
        this.mergedCells.insertRow(i2);
        ArrayList arrayList = new ArrayList();
        Iterator it2 = this.rowBreaks.iterator();
        while (it2.hasNext()) {
            int intValue = ((Integer) it2.next()).intValue();
            if (intValue >= i2) {
                intValue++;
            }
            arrayList.add(new Integer(intValue));
        }
        this.rowBreaks = arrayList;
        if (this.workbookSettings.getFormulaAdjust()) {
            this.workbook.rowInserted(this, i2);
        }
        this.numRows++;
    }

    public boolean isChartOnly() {
        return this.chartOnly;
    }

    @Override // jxl.Sheet
    public boolean isHidden() {
        return this.settings.isHidden();
    }

    @Override // jxl.Sheet
    public boolean isProtected() {
        return this.settings.isProtected();
    }

    @Override // jxl.write.WritableSheet
    public Range mergeCells(int i2, int i3, int i4, int i5) {
        if (i4 < i2 || i5 < i3) {
            logger.warn("Cannot merge cells - top left and bottom right incorrectly specified");
        }
        if (i4 >= this.numColumns || i5 >= this.numRows) {
            addCell(new Blank(i4, i5));
        }
        SheetRangeImpl sheetRangeImpl = new SheetRangeImpl(this, i2, i3, i4, i5);
        this.mergedCells.add(sheetRangeImpl);
        return sheetRangeImpl;
    }

    public void rationalize(IndexMapping indexMapping, IndexMapping indexMapping2, IndexMapping indexMapping3) {
        Iterator it = this.columnFormats.iterator();
        while (it.hasNext()) {
            ((ColumnInfoRecord) it.next()).rationalize(indexMapping);
        }
        int i2 = 0;
        while (true) {
            RowRecord[] rowRecordArr = this.rows;
            if (i2 >= rowRecordArr.length) {
                break;
            }
            if (rowRecordArr[i2] != null) {
                rowRecordArr[i2].rationalize(indexMapping);
            }
            i2++;
        }
        for (Chart chart : getCharts()) {
            chart.rationalize(indexMapping, indexMapping2, indexMapping3);
        }
    }

    @Override // jxl.write.WritableSheet
    public void removeColumn(int i2) {
        if (i2 < 0 || i2 >= this.numColumns) {
            return;
        }
        for (int i3 = 0; i3 < this.numRows; i3++) {
            RowRecord[] rowRecordArr = this.rows;
            if (rowRecordArr[i3] != null) {
                rowRecordArr[i3].removeColumn(i2);
            }
        }
        Iterator it = this.hyperlinks.iterator();
        while (it.hasNext()) {
            HyperlinkRecord hyperlinkRecord = (HyperlinkRecord) it.next();
            if (hyperlinkRecord.getColumn() == i2 && hyperlinkRecord.getLastColumn() == i2) {
                ArrayList arrayList = this.hyperlinks;
                arrayList.remove(arrayList.indexOf(hyperlinkRecord));
            } else {
                hyperlinkRecord.removeColumn(i2);
            }
        }
        DataValidation dataValidation = this.dataValidation;
        if (dataValidation != null) {
            dataValidation.removeColumn(i2);
        }
        this.mergedCells.removeColumn(i2);
        Iterator it2 = this.columnFormats.iterator();
        ColumnInfoRecord columnInfoRecord = null;
        while (it2.hasNext()) {
            ColumnInfoRecord columnInfoRecord2 = (ColumnInfoRecord) it2.next();
            if (columnInfoRecord2.getColumn() == i2) {
                columnInfoRecord = columnInfoRecord2;
            } else if (columnInfoRecord2.getColumn() > i2) {
                columnInfoRecord2.decrementColumn();
            }
        }
        if (columnInfoRecord != null) {
            this.columnFormats.remove(columnInfoRecord);
        }
        if (this.workbookSettings.getFormulaAdjust()) {
            this.workbook.columnRemoved(this, i2);
        }
        this.numColumns--;
    }

    public void removeDrawing(DrawingGroupObject drawingGroupObject) {
        int size = this.drawings.size();
        this.drawings.remove(drawingGroupObject);
        int size2 = this.drawings.size();
        this.drawingsModified = true;
        Assert.verify(size2 == size - 1);
    }

    @Override // jxl.write.WritableSheet
    public void removeHyperlink(WritableHyperlink writableHyperlink) {
        removeHyperlink(writableHyperlink, false);
    }

    @Override // jxl.write.WritableSheet
    public void removeImage(WritableImage writableImage) {
        this.drawings.remove(writableImage);
        this.images.remove(writableImage);
        this.drawingsModified = true;
        this.workbook.removeDrawing(writableImage);
    }

    @Override // jxl.write.WritableSheet
    public void removeRow(int i2) {
        if (i2 < 0 || i2 >= this.numRows) {
            return;
        }
        RowRecord[] rowRecordArr = this.rows;
        RowRecord[] rowRecordArr2 = new RowRecord[rowRecordArr.length];
        this.rows = rowRecordArr2;
        System.arraycopy(rowRecordArr, 0, rowRecordArr2, 0, i2);
        int i3 = i2 + 1;
        System.arraycopy(rowRecordArr, i3, this.rows, i2, this.numRows - i3);
        for (int i4 = i2; i4 < this.numRows; i4++) {
            RowRecord[] rowRecordArr3 = this.rows;
            if (rowRecordArr3[i4] != null) {
                rowRecordArr3[i4].decrementRow();
            }
        }
        Iterator it = this.hyperlinks.iterator();
        while (it.hasNext()) {
            HyperlinkRecord hyperlinkRecord = (HyperlinkRecord) it.next();
            if (hyperlinkRecord.getRow() == i2 && hyperlinkRecord.getLastRow() == i2) {
                it.remove();
            } else {
                hyperlinkRecord.removeRow(i2);
            }
        }
        DataValidation dataValidation = this.dataValidation;
        if (dataValidation != null) {
            dataValidation.removeRow(i2);
        }
        this.mergedCells.removeRow(i2);
        ArrayList arrayList = new ArrayList();
        Iterator it2 = this.rowBreaks.iterator();
        while (it2.hasNext()) {
            int intValue = ((Integer) it2.next()).intValue();
            if (intValue != i2) {
                if (intValue > i2) {
                    intValue--;
                }
                arrayList.add(new Integer(intValue));
            }
        }
        this.rowBreaks = arrayList;
        if (this.workbookSettings.getFormulaAdjust()) {
            this.workbook.rowRemoved(this, i2);
        }
        this.numRows--;
    }

    @Override // jxl.write.WritableSheet
    public void setColumnView(int i2, int i3) {
        CellView cellView = new CellView();
        cellView.setSize(i3 * 256);
        setColumnView(i2, cellView);
    }

    @Override // jxl.write.WritableSheet
    public void setFooter(String str, String str2, String str3) {
        HeaderFooter headerFooter = new HeaderFooter();
        headerFooter.getLeft().append(str);
        headerFooter.getCentre().append(str2);
        headerFooter.getRight().append(str3);
        this.settings.setFooter(headerFooter);
    }

    @Override // jxl.write.WritableSheet
    public void setHeader(String str, String str2, String str3) {
        HeaderFooter headerFooter = new HeaderFooter();
        headerFooter.getLeft().append(str);
        headerFooter.getCentre().append(str2);
        headerFooter.getRight().append(str3);
        this.settings.setHeader(headerFooter);
    }

    @Override // jxl.write.WritableSheet
    public void setHidden(boolean z) {
        this.settings.setHidden(z);
    }

    @Override // jxl.write.WritableSheet
    public void setName(String str) {
        this.name = str;
    }

    @Override // jxl.write.WritableSheet
    public void setPageSetup(PageOrientation pageOrientation) {
        this.settings.setOrientation(pageOrientation);
    }

    @Override // jxl.write.WritableSheet
    public void setProtected(boolean z) {
        this.settings.setProtected(z);
    }

    @Override // jxl.write.WritableSheet
    public void setRowView(int i2, int i3) {
        setRowView(i2, i3, false);
    }

    public void setSelected() {
        this.settings.setSelected();
    }

    @Override // jxl.write.WritableSheet
    public void unmergeCells(Range range) {
        this.mergedCells.unmergeCells(range);
    }

    public void write() {
        boolean z = this.drawingsModified;
        if (this.workbook.getDrawingGroup() != null) {
            z |= this.workbook.getDrawingGroup().hasDrawingsOmitted();
        }
        this.sheetWriter.setWriteData(this.rows, this.rowBreaks, this.hyperlinks, this.mergedCells, this.columnFormats);
        this.sheetWriter.setDimensions(getRows(), getColumns());
        this.sheetWriter.setSettings(this.settings);
        this.sheetWriter.setPLS(this.plsRecord);
        this.sheetWriter.setDrawings(this.drawings, z);
        this.sheetWriter.setButtonPropertySet(this.buttonPropertySet);
        this.sheetWriter.setDataValidation(this.dataValidation);
        this.sheetWriter.write();
    }

    @Override // jxl.write.WritableSheet
    public void removeHyperlink(WritableHyperlink writableHyperlink, boolean z) {
        ArrayList arrayList = this.hyperlinks;
        arrayList.remove(arrayList.indexOf(writableHyperlink));
        if (z) {
            return;
        }
        Assert.verify(this.rows.length > writableHyperlink.getRow() && this.rows[writableHyperlink.getRow()] != null);
        this.rows[writableHyperlink.getRow()].removeCell(writableHyperlink.getColumn());
    }

    @Override // jxl.write.WritableSheet
    public void setPageSetup(PageOrientation pageOrientation, double d, double d2) {
        this.settings.setOrientation(pageOrientation);
        this.settings.setHeaderMargin(d);
        this.settings.setFooterMargin(d2);
    }

    @Override // jxl.write.WritableSheet
    public void setRowView(int i2, boolean z) {
        getRowRecord(i2).setCollapsed(z);
    }

    @Override // jxl.write.WritableSheet
    public void setColumnView(int i2, int i3, CellFormat cellFormat) {
        CellView cellView = new CellView();
        cellView.setSize(i3 * 256);
        cellView.setFormat(cellFormat);
        setColumnView(i2, cellView);
    }

    @Override // jxl.write.WritableSheet
    public void setRowView(int i2, int i3, boolean z) {
        RowRecord rowRecord = getRowRecord(i2);
        rowRecord.setRowHeight(i3);
        rowRecord.setCollapsed(z);
    }

    @Override // jxl.write.WritableSheet
    public void setPageSetup(PageOrientation pageOrientation, PaperSize paperSize, double d, double d2) {
        this.settings.setPaperSize(paperSize);
        this.settings.setOrientation(pageOrientation);
        this.settings.setHeaderMargin(d);
        this.settings.setFooterMargin(d2);
    }

    @Override // jxl.write.WritableSheet
    public void setColumnView(int i2, CellView cellView) {
        XFRecord xFRecord = (XFRecord) cellView.getFormat();
        if (xFRecord == null) {
            xFRecord = getWorkbook().getStyles().getNormalStyle();
        }
        try {
            if (!xFRecord.isInitialized()) {
                this.formatRecords.addStyle(xFRecord);
            }
            ColumnInfoRecord columnInfoRecord = new ColumnInfoRecord(i2, cellView.depUsed() ? cellView.getDimension() * 256 : cellView.getSize(), xFRecord);
            if (cellView.isHidden()) {
                columnInfoRecord.setHidden(true);
            }
            if (!this.columnFormats.contains(columnInfoRecord)) {
                this.columnFormats.add(columnInfoRecord);
            } else {
                this.columnFormats.remove(columnInfoRecord);
                this.columnFormats.add(columnInfoRecord);
            }
        } catch (NumFormatRecordsException unused) {
            logger.warn("Maximum number of format records exceeded.  Using default format.");
            ColumnInfoRecord columnInfoRecord2 = new ColumnInfoRecord(i2, cellView.getDimension() * 256, WritableWorkbook.NORMAL_STYLE);
            if (this.columnFormats.contains(columnInfoRecord2)) {
                return;
            }
            this.columnFormats.add(columnInfoRecord2);
        }
    }

    public void copy(WritableSheet writableSheet) {
        this.settings = new SheetSettings(writableSheet.getSettings());
        copyCells(writableSheet);
        WritableSheetImpl writableSheetImpl = (WritableSheetImpl) writableSheet;
        this.columnFormats = writableSheetImpl.columnFormats;
        for (Range range : writableSheet.getMergedCells()) {
            this.mergedCells.add(new SheetRangeImpl((SheetRangeImpl) range, this));
        }
        try {
            RowRecord[] rowRecordArr = ((WritableSheetImpl) writableSheet).rows;
            for (int i2 = 0; i2 < rowRecordArr.length; i2++) {
                RowRecord rowRecord = rowRecordArr[i2];
                if (rowRecord != null && (!rowRecord.isDefaultHeight() || rowRecord.isCollapsed())) {
                    getRowRecord(i2).setRowDetails(rowRecord.getRowHeight(), rowRecord.matchesDefaultFontHeight(), rowRecord.isCollapsed(), rowRecord.getStyle());
                }
            }
        } catch (RowsExceededException unused) {
            Assert.verify(false);
        }
        this.rowBreaks = new ArrayList(writableSheetImpl.rowBreaks);
        DataValidation dataValidation = writableSheetImpl.dataValidation;
        if (dataValidation != null) {
            this.dataValidation = new DataValidation(dataValidation, this.workbook, this.workbookSettings);
        }
        this.sheetWriter.setCharts(writableSheetImpl.getCharts());
        DrawingGroupObject[] drawings = writableSheetImpl.getDrawings();
        for (int i3 = 0; i3 < drawings.length; i3++) {
            if (drawings[i3] instanceof Drawing) {
                WritableImage writableImage = new WritableImage(drawings[i3], this.workbook.getDrawingGroup());
                this.drawings.add(writableImage);
                this.images.add(writableImage);
            } else if (drawings[i3] instanceof Comment) {
                this.drawings.add(new Comment(drawings[i3], this.workbook.getDrawingGroup(), this.workbookSettings));
            }
        }
        this.sheetWriter.setWorkspaceOptions(writableSheetImpl.getWorkspaceOptions());
        if (writableSheetImpl.plsRecord != null) {
            this.plsRecord = new PLSRecord(writableSheetImpl.plsRecord);
        }
        if (writableSheetImpl.buttonPropertySet != null) {
            this.buttonPropertySet = new ButtonPropertySetRecord(writableSheetImpl.buttonPropertySet);
        }
    }
}

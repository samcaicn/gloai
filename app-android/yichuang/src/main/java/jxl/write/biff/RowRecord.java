package jxl.write.biff;

import common.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import jxl.biff.BaseCompoundFile;
import jxl.biff.CellReferenceHelper;
import jxl.biff.IndexMapping;
import jxl.biff.IntegerHelper;
import jxl.biff.Type;
import jxl.biff.WritableRecordData;
import jxl.biff.XFRecord;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class RowRecord extends WritableRecordData {
    public static /* synthetic */ Class class$jxl$write$biff$RowRecord = null;
    private static int defaultHeightIndicator = 0;
    private static final int growSize = 10;
    private static final Logger logger;
    private static int maxColumns = 0;
    private static final int maxRKValue = 536870911;
    private static final int minRKValue = -536870912;
    private CellValue[] cells;
    private boolean collapsed;
    private byte[] data;
    private boolean defaultFormat;
    private boolean matchesDefFontHeight;
    private int numColumns;
    private int rowHeight;
    private int rowNumber;
    private XFRecord style;
    private int xfIndex;

    static {
        Class cls = class$jxl$write$biff$RowRecord;
        if (cls == null) {
            cls = class$("jxl.write.biff.RowRecord");
            class$jxl$write$biff$RowRecord = cls;
        }
        logger = Logger.getLogger(cls);
        defaultHeightIndicator = 255;
        maxColumns = 256;
    }

    public RowRecord(int i2) {
        super(Type.ROW);
        this.rowNumber = i2;
        this.cells = new CellValue[0];
        this.numColumns = 0;
        this.rowHeight = defaultHeightIndicator;
        this.collapsed = false;
        this.matchesDefFontHeight = true;
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw new NoClassDefFoundError(e.getMessage());
        }
    }

    private void writeIntegerValues(ArrayList arrayList, File file) {
        if (arrayList.size() == 0) {
            return;
        }
        if (arrayList.size() >= 3) {
            file.write(new MulRKRecord(arrayList));
        } else {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                file.write((CellValue) it.next());
            }
        }
        arrayList.clear();
    }

    public void addCell(CellValue cellValue) {
        int column = cellValue.getColumn();
        if (column >= maxColumns) {
            Logger logger2 = logger;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Could not add cell at ");
            stringBuffer.append(CellReferenceHelper.getCellReference(cellValue.getRow(), cellValue.getColumn()));
            stringBuffer.append(" because it exceeds the maximum column limit");
            logger2.warn(stringBuffer.toString());
            return;
        }
        CellValue[] cellValueArr = this.cells;
        if (column >= cellValueArr.length) {
            CellValue[] cellValueArr2 = new CellValue[Math.max(cellValueArr.length + 10, column + 1)];
            this.cells = cellValueArr2;
            System.arraycopy(cellValueArr, 0, cellValueArr2, 0, cellValueArr.length);
        }
        this.cells[column] = cellValue;
        this.numColumns = Math.max(column + 1, this.numColumns);
    }

    public void decrementRow() {
        this.rowNumber--;
        int i2 = 0;
        while (true) {
            CellValue[] cellValueArr = this.cells;
            if (i2 >= cellValueArr.length) {
                return;
            }
            if (cellValueArr[i2] != null) {
                cellValueArr[i2].decrementRow();
            }
            i2++;
        }
    }

    public CellValue getCell(int i2) {
        if (i2 < 0 || i2 >= this.numColumns) {
            return null;
        }
        return this.cells[i2];
    }

    @Override // jxl.biff.WritableRecordData
    public byte[] getData() {
        byte[] bArr = new byte[16];
        IntegerHelper.getTwoBytes(this.rowNumber, bArr, 0);
        IntegerHelper.getTwoBytes(this.numColumns, bArr, 4);
        IntegerHelper.getTwoBytes(this.rowHeight, bArr, 6);
        int i2 = this.collapsed ? 288 : 256;
        if (!this.matchesDefFontHeight) {
            i2 |= 64;
        }
        if (this.defaultFormat) {
            i2 = i2 | BaseCompoundFile.PROPERTY_STORAGE_BLOCK_SIZE | (this.xfIndex << 16);
        }
        IntegerHelper.getFourBytes(i2, bArr, 12);
        return bArr;
    }

    public int getMaxColumn() {
        return this.numColumns;
    }

    public int getRowHeight() {
        return this.rowHeight;
    }

    public int getRowNumber() {
        return this.rowNumber;
    }

    public XFRecord getStyle() {
        return this.style;
    }

    public boolean hasDefaultFormat() {
        return this.defaultFormat;
    }

    public void incrementRow() {
        this.rowNumber++;
        int i2 = 0;
        while (true) {
            CellValue[] cellValueArr = this.cells;
            if (i2 >= cellValueArr.length) {
                return;
            }
            if (cellValueArr[i2] != null) {
                cellValueArr[i2].incrementRow();
            }
            i2++;
        }
    }

    public void insertColumn(int i2) {
        int i3 = this.numColumns;
        if (i2 >= i3) {
            return;
        }
        if (i3 >= maxColumns) {
            logger.warn("Could not insert column because maximum column limit has been reached");
            return;
        }
        CellValue[] cellValueArr = this.cells;
        if (i3 >= cellValueArr.length - 1) {
            this.cells = new CellValue[cellValueArr.length + 10];
        } else {
            this.cells = new CellValue[cellValueArr.length];
        }
        System.arraycopy(cellValueArr, 0, this.cells, 0, i2);
        int i4 = i2 + 1;
        System.arraycopy(cellValueArr, i2, this.cells, i4, this.numColumns - i2);
        while (true) {
            int i5 = this.numColumns;
            if (i4 <= i5) {
                CellValue[] cellValueArr2 = this.cells;
                if (cellValueArr2[i4] != null) {
                    cellValueArr2[i4].incrementColumn();
                }
                i4++;
            } else {
                this.numColumns = i5 + 1;
                return;
            }
        }
    }

    public boolean isCollapsed() {
        return this.collapsed;
    }

    public boolean isDefaultHeight() {
        return this.rowHeight == defaultHeightIndicator;
    }

    public boolean matchesDefaultFontHeight() {
        return this.matchesDefFontHeight;
    }

    public void rationalize(IndexMapping indexMapping) {
        if (this.defaultFormat) {
            this.xfIndex = indexMapping.getNewIndex(this.xfIndex);
        }
    }

    public void removeCell(int i2) {
        if (i2 >= this.numColumns) {
            return;
        }
        this.cells[i2] = null;
    }

    public void removeColumn(int i2) {
        if (i2 >= this.numColumns) {
            return;
        }
        CellValue[] cellValueArr = this.cells;
        CellValue[] cellValueArr2 = new CellValue[cellValueArr.length];
        this.cells = cellValueArr2;
        System.arraycopy(cellValueArr, 0, cellValueArr2, 0, i2);
        int i3 = i2 + 1;
        System.arraycopy(cellValueArr, i3, this.cells, i2, this.numColumns - i3);
        while (true) {
            int i4 = this.numColumns;
            if (i2 < i4) {
                CellValue[] cellValueArr3 = this.cells;
                if (cellValueArr3[i2] != null) {
                    cellValueArr3[i2].decrementColumn();
                }
                i2++;
            } else {
                this.numColumns = i4 - 1;
                return;
            }
        }
    }

    public void setCollapsed(boolean z) {
        this.collapsed = z;
    }

    public void setRowDetails(int i2, boolean z, boolean z2, XFRecord xFRecord) {
        this.rowHeight = i2;
        this.collapsed = z2;
        this.matchesDefFontHeight = z;
        if (xFRecord != null) {
            this.defaultFormat = true;
            this.style = xFRecord;
            this.xfIndex = xFRecord.getXFIndex();
        }
    }

    public void setRowHeight(int i2) {
        if (i2 == 0) {
            setCollapsed(true);
            this.matchesDefFontHeight = false;
        } else {
            this.rowHeight = i2;
            this.matchesDefFontHeight = false;
        }
    }

    public void write(File file) {
        file.write(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void writeCells(jxl.write.biff.File r10) {
        /*
            r9 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
            r2 = 0
        L7:
            int r3 = r9.numColumns
            if (r2 >= r3) goto L86
            jxl.write.biff.CellValue[] r3 = r9.cells
            r4 = r3[r2]
            if (r4 == 0) goto L80
            r3 = r3[r2]
            jxl.CellType r3 = r3.getType()
            jxl.CellType r4 = jxl.CellType.NUMBER
            if (r3 != r4) goto L4e
            jxl.write.biff.CellValue[] r3 = r9.cells
            r3 = r3[r2]
            jxl.write.Number r3 = (jxl.write.Number) r3
            double r4 = r3.getValue()
            double r6 = r3.getValue()
            int r6 = (int) r6
            double r6 = (double) r6
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 != 0) goto L4e
            double r4 = r3.getValue()
            r6 = 4737786807976984576(0x41bfffffff000000, double:5.36870911E8)
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 >= 0) goto L4e
            double r4 = r3.getValue()
            r6 = -4485585228861014016(0xc1c0000000000000, double:-5.36870912E8)
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 <= 0) goto L4e
            jxl.CellFeatures r3 = r3.getCellFeatures()
            if (r3 != 0) goto L4e
            r3 = 1
            goto L4f
        L4e:
            r3 = 0
        L4f:
            if (r3 == 0) goto L59
            jxl.write.biff.CellValue[] r3 = r9.cells
            r3 = r3[r2]
            r0.add(r3)
            goto L83
        L59:
            r9.writeIntegerValues(r0, r10)
            jxl.write.biff.CellValue[] r3 = r9.cells
            r3 = r3[r2]
            r10.write(r3)
            jxl.write.biff.CellValue[] r3 = r9.cells
            r3 = r3[r2]
            jxl.CellType r3 = r3.getType()
            jxl.CellType r4 = jxl.CellType.STRING_FORMULA
            if (r3 != r4) goto L83
            jxl.write.biff.StringRecord r3 = new jxl.write.biff.StringRecord
            jxl.write.biff.CellValue[] r4 = r9.cells
            r4 = r4[r2]
            java.lang.String r4 = r4.getContents()
            r3.<init>(r4)
            r10.write(r3)
            goto L83
        L80:
            r9.writeIntegerValues(r0, r10)
        L83:
            int r2 = r2 + 1
            goto L7
        L86:
            r9.writeIntegerValues(r0, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jxl.write.biff.RowRecord.writeCells(jxl.write.biff.File):void");
    }
}

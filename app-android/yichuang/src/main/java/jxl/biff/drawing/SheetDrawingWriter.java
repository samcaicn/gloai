package jxl.biff.drawing;

import common.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import jxl.WorkbookSettings;
import jxl.biff.IntegerHelper;
import jxl.write.biff.File;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class SheetDrawingWriter {
    public static /* synthetic */ Class class$jxl$biff$drawing$SheetDrawingWriter;
    private static Logger logger;
    private Chart[] charts = new Chart[0];
    private ArrayList drawings;
    private boolean drawingsModified;
    private WorkbookSettings workbookSettings;

    static {
        Class cls = class$jxl$biff$drawing$SheetDrawingWriter;
        if (cls == null) {
            cls = class$("jxl.biff.drawing.SheetDrawingWriter");
            class$jxl$biff$drawing$SheetDrawingWriter = cls;
        }
        logger = Logger.getLogger(cls);
    }

    public SheetDrawingWriter(WorkbookSettings workbookSettings) {
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw new NoClassDefFoundError(e.getMessage());
        }
    }

    private void writeUnmodified(File file) {
        if (this.charts.length == 0 && this.drawings.size() == 0) {
            return;
        }
        if (this.charts.length == 0 && this.drawings.size() != 0) {
            Iterator it = this.drawings.iterator();
            while (it.hasNext()) {
                DrawingGroupObject drawingGroupObject = (DrawingGroupObject) it.next();
                file.write(drawingGroupObject.getMsoDrawingRecord());
                drawingGroupObject.writeAdditionalRecords(file);
            }
            Iterator it2 = this.drawings.iterator();
            while (it2.hasNext()) {
                ((DrawingGroupObject) it2.next()).writeTailRecords(file);
            }
            return;
        }
        int i2 = 0;
        if (this.drawings.size() != 0 || this.charts.length == 0) {
            int size = this.drawings.size();
            Chart[] chartArr = this.charts;
            int length = chartArr.length + size;
            EscherContainer[] escherContainerArr = new EscherContainer[length];
            boolean[] zArr = new boolean[chartArr.length + size];
            int i3 = 0;
            for (int i4 = 0; i4 < size; i4++) {
                DrawingGroupObject drawingGroupObject2 = (DrawingGroupObject) this.drawings.get(i4);
                escherContainerArr[i4] = drawingGroupObject2.getSpContainer();
                if (i4 > 0) {
                    i3 += escherContainerArr[i4].getLength();
                }
                if (drawingGroupObject2.isFormObject()) {
                    zArr[i4] = true;
                }
            }
            int i5 = 0;
            while (true) {
                Chart[] chartArr2 = this.charts;
                if (i5 >= chartArr2.length) {
                    break;
                }
                int i6 = i5 + size;
                escherContainerArr[i6] = chartArr2[i5].getSpContainer();
                i3 += escherContainerArr[i6].getLength();
                i5++;
            }
            DgContainer dgContainer = new DgContainer();
            dgContainer.add(new Dg(this.charts.length + size));
            SpgrContainer spgrContainer = new SpgrContainer();
            SpContainer spContainer = new SpContainer();
            spContainer.add(new Spgr());
            spContainer.add(new Sp(ShapeType.MIN, 1024, 5));
            spgrContainer.add(spContainer);
            spgrContainer.add(escherContainerArr[0]);
            dgContainer.add(spgrContainer);
            byte[] data = dgContainer.getData();
            IntegerHelper.getFourBytes(IntegerHelper.getInt(data[4], data[5], data[6], data[7]) + i3, data, 4);
            IntegerHelper.getFourBytes(IntegerHelper.getInt(data[28], data[29], data[30], data[31]) + i3, data, 28);
            if (zArr[0]) {
                int length2 = data.length - 8;
                byte[] bArr = new byte[length2];
                System.arraycopy(data, 0, bArr, 0, length2);
                data = bArr;
            }
            file.write(new MsoDrawingRecord(data));
            ((DrawingGroupObject) this.drawings.get(0)).writeAdditionalRecords(file);
            for (int i7 = 1; i7 < length; i7++) {
                byte[] headerData = escherContainerArr[i7].setHeaderData(escherContainerArr[i7].getBytes());
                if (zArr[i7]) {
                    int length3 = headerData.length - 8;
                    byte[] bArr2 = new byte[length3];
                    System.arraycopy(headerData, 0, bArr2, 0, length3);
                    headerData = bArr2;
                }
                file.write(new MsoDrawingRecord(headerData));
                if (i7 < size) {
                    ((DrawingGroupObject) this.drawings.get(i7)).writeAdditionalRecords(file);
                } else {
                    Chart chart = this.charts[i7 - size];
                    file.write(chart.getObjRecord());
                    file.write(chart);
                }
            }
            Iterator it3 = this.drawings.iterator();
            while (it3.hasNext()) {
                ((DrawingGroupObject) it3.next()).writeTailRecords(file);
            }
            return;
        }
        while (true) {
            Chart[] chartArr3 = this.charts;
            if (i2 >= chartArr3.length) {
                return;
            }
            Chart chart2 = chartArr3[i2];
            if (chart2.getMsoDrawingRecord() != null) {
                file.write(chart2.getMsoDrawingRecord());
            }
            if (chart2.getObjRecord() != null) {
                file.write(chart2.getObjRecord());
            }
            file.write(chart2);
            i2++;
        }
    }

    public Chart[] getCharts() {
        return this.charts;
    }

    public void setCharts(Chart[] chartArr) {
        this.charts = chartArr;
    }

    public void setDrawings(ArrayList arrayList, boolean z) {
        this.drawings = arrayList;
        this.drawingsModified = z;
    }

    public void write(File file) {
        int i2;
        if (this.drawings.size() == 0 && this.charts.length == 0) {
            return;
        }
        boolean z = this.drawingsModified;
        int size = this.drawings.size();
        Iterator it = this.drawings.iterator();
        while (true) {
            if (!it.hasNext() || z) {
                break;
            } else if (((DrawingGroupObject) it.next()).getOrigin() != Origin.READ) {
                z = true;
            }
        }
        if (size > 0 && !z && !((DrawingGroupObject) this.drawings.get(0)).isFirst()) {
            z = true;
        }
        if (size == 0) {
            Chart[] chartArr = this.charts;
            if (chartArr.length == 1 && chartArr[0].getMsoDrawingRecord() == null) {
                z = false;
            }
        }
        if (!z) {
            writeUnmodified(file);
            return;
        }
        int length = this.charts.length + size;
        Object[] objArr = new Object[length];
        EscherContainer escherContainer = null;
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            EscherContainer spContainer = ((DrawingGroupObject) this.drawings.get(i4)).getSpContainer();
            byte[] data = spContainer.getData();
            objArr[i4] = data;
            if (i4 == 0) {
                escherContainer = spContainer;
            } else {
                i3 += data.length;
            }
        }
        int i5 = 0;
        while (true) {
            Chart[] chartArr2 = this.charts;
            if (i5 >= chartArr2.length) {
                break;
            }
            EscherContainer spContainer2 = chartArr2[i5].getSpContainer();
            byte[] headerData = spContainer2.setHeaderData(spContainer2.getBytes());
            objArr[i5 + size] = headerData;
            if (i5 == 0 && size == 0) {
                escherContainer = spContainer2;
            } else {
                i3 += headerData.length;
            }
            i5++;
        }
        DgContainer dgContainer = new DgContainer();
        dgContainer.add(new Dg(this.charts.length + size));
        SpgrContainer spgrContainer = new SpgrContainer();
        SpContainer spContainer3 = new SpContainer();
        spContainer3.add(new Spgr());
        spContainer3.add(new Sp(ShapeType.MIN, 1024, 5));
        spgrContainer.add(spContainer3);
        spgrContainer.add(escherContainer);
        dgContainer.add(spgrContainer);
        byte[] data2 = dgContainer.getData();
        IntegerHelper.getFourBytes(IntegerHelper.getInt(data2[4], data2[5], data2[6], data2[7]) + i3, data2, 4);
        IntegerHelper.getFourBytes(IntegerHelper.getInt(data2[28], data2[29], data2[30], data2[31]) + i3, data2, 28);
        if (size > 0 && ((DrawingGroupObject) this.drawings.get(0)).isFormObject()) {
            int length2 = data2.length - 8;
            byte[] bArr = new byte[length2];
            System.arraycopy(data2, 0, bArr, 0, length2);
            data2 = bArr;
        }
        file.write(new MsoDrawingRecord(data2));
        if (size > 0) {
            ((DrawingGroupObject) this.drawings.get(0)).writeAdditionalRecords(file);
        } else {
            Chart chart = this.charts[0];
            file.write(chart.getObjRecord());
            file.write(chart);
        }
        for (i2 = 1; i2 < length; i2++) {
            byte[] bArr2 = (byte[]) objArr[i2];
            if (i2 < size && ((DrawingGroupObject) this.drawings.get(i2)).isFormObject()) {
                int length3 = bArr2.length - 8;
                byte[] bArr3 = new byte[length3];
                System.arraycopy(bArr2, 0, bArr3, 0, length3);
                bArr2 = bArr3;
            }
            file.write(new MsoDrawingRecord(bArr2));
            if (i2 < size) {
                ((DrawingGroupObject) this.drawings.get(i2)).writeAdditionalRecords(file);
            } else {
                Chart chart2 = this.charts[i2 - size];
                file.write(chart2.getObjRecord());
                file.write(chart2);
            }
        }
        Iterator it2 = this.drawings.iterator();
        while (it2.hasNext()) {
            ((DrawingGroupObject) it2.next()).writeTailRecords(file);
        }
    }
}

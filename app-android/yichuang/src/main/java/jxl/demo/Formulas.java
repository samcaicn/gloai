package jxl.demo;

import java.io.BufferedWriter;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Iterator;
import jxl.Cell;
import jxl.CellType;
import jxl.FormulaCell;
import jxl.Sheet;
import jxl.Workbook;
import jxl.biff.CellReferenceHelper;
import jxl.biff.formula.FormulaException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class Formulas {
    public Formulas(Workbook workbook, OutputStream outputStream, String str) {
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, (str == null || !str.equals("UnicodeBig")) ? "UTF8" : str));
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < workbook.getNumberOfSheets(); i2++) {
                Sheet sheet = workbook.getSheet(i2);
                bufferedWriter.write(sheet.getName());
                bufferedWriter.newLine();
                for (int i3 = 0; i3 < sheet.getRows(); i3++) {
                    for (Cell cell : sheet.getRow(i3)) {
                        if (cell.getType() == CellType.NUMBER_FORMULA || cell.getType() == CellType.STRING_FORMULA || cell.getType() == CellType.BOOLEAN_FORMULA || cell.getType() == CellType.DATE_FORMULA || cell.getType() == CellType.FORMULA_ERROR) {
                            PrintStream printStream = System.out;
                            StringBuffer stringBuffer = new StringBuffer();
                            stringBuffer.append("cell type ");
                            stringBuffer.append(cell.getClass().getName());
                            printStream.println(stringBuffer.toString());
                            FormulaCell formulaCell = (FormulaCell) cell;
                            StringBuffer stringBuffer2 = new StringBuffer();
                            CellReferenceHelper.getCellReference(cell.getColumn(), cell.getRow(), stringBuffer2);
                            try {
                                StringBuffer stringBuffer3 = new StringBuffer();
                                stringBuffer3.append("Formula in ");
                                stringBuffer3.append(stringBuffer2.toString());
                                stringBuffer3.append(" value:  ");
                                stringBuffer3.append(cell.getContents());
                                bufferedWriter.write(stringBuffer3.toString());
                                bufferedWriter.flush();
                                StringBuffer stringBuffer4 = new StringBuffer();
                                stringBuffer4.append(" formula: ");
                                stringBuffer4.append(formulaCell.getFormula());
                                bufferedWriter.write(stringBuffer4.toString());
                                bufferedWriter.flush();
                                bufferedWriter.newLine();
                            } catch (FormulaException e) {
                                bufferedWriter.newLine();
                                StringBuffer stringBuffer5 = new StringBuffer();
                                stringBuffer5.append(sheet.getName());
                                stringBuffer5.append('!');
                                stringBuffer5.append(stringBuffer2.toString());
                                stringBuffer5.append(": ");
                                stringBuffer5.append(e.getMessage());
                                arrayList.add(stringBuffer5.toString());
                            }
                        }
                    }
                }
            }
            bufferedWriter.flush();
            bufferedWriter.close();
            if (arrayList.size() > 0) {
                System.err.println();
                PrintStream printStream2 = System.err;
                StringBuffer stringBuffer6 = new StringBuffer();
                stringBuffer6.append("There were ");
                stringBuffer6.append(arrayList.size());
                stringBuffer6.append(" errors");
                printStream2.println(stringBuffer6.toString());
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    System.err.println(it.next());
                }
            }
        } catch (UnsupportedEncodingException e2) {
            System.err.println(e2.toString());
        }
    }
}

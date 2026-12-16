package jxl.biff.formula;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.reflect.Array;
import jxl.biff.BaseCompoundFile;
import jxl.biff.WorkbookMethods;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class Yylex {
    private final int YYINITIAL;
    private final int YYSTRING;
    private final int YY_BOL;
    private final int YY_BUFFER_SIZE;
    private final int YY_END;
    private final int YY_EOF;
    private final int YY_E_INTERNAL;
    private final int YY_E_MATCH;
    private final int YY_F;
    private final int YY_NOT_ACCEPT;
    private final int YY_NO_ANCHOR;
    private final int YY_NO_STATE;
    private final int YY_START;
    private boolean emptyString;
    private ExternalSheet externalSheet;
    private WorkbookMethods nameTable;
    private int[] yy_acpt;
    private boolean yy_at_bol;
    private char[] yy_buffer;
    private int yy_buffer_end;
    private int yy_buffer_index;
    private int yy_buffer_read;
    private int yy_buffer_start;
    private int[] yy_cmap;
    private boolean yy_eof_done;
    private String[] yy_error_string;
    private boolean yy_last_was_cr;
    private int yy_lexical_state;
    private int[][] yy_nxt;
    private BufferedReader yy_reader;
    private int[] yy_rmap;
    private final int[] yy_state_dtrans;
    private int yychar;
    private int yyline;

    public Yylex(Reader reader) {
        this();
        if (reader != null) {
            this.yy_reader = new BufferedReader(reader);
            return;
        }
        throw new Error("Error: Bad input stream initializer.");
    }

    private int[][] unpackFromString(int i2, int i3, String str) {
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, i2, i3);
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < i2; i6++) {
            for (int i7 = 0; i7 < i3; i7++) {
                if (i4 != 0) {
                    iArr[i6][i7] = i5;
                    i4--;
                } else {
                    int indexOf = str.indexOf(44);
                    String substring = indexOf == -1 ? str : str.substring(0, indexOf);
                    str = str.substring(indexOf + 1);
                    int indexOf2 = substring.indexOf(58);
                    if (indexOf2 == -1) {
                        iArr[i6][i7] = Integer.parseInt(substring);
                    } else {
                        int parseInt = Integer.parseInt(substring.substring(indexOf2 + 1));
                        i5 = Integer.parseInt(substring.substring(0, indexOf2));
                        iArr[i6][i7] = i5;
                        i4 = parseInt - 1;
                    }
                }
            }
        }
        return iArr;
    }

    private int yy_advance() {
        int i2 = this.yy_buffer_index;
        if (i2 < this.yy_buffer_read) {
            char[] cArr = this.yy_buffer;
            this.yy_buffer_index = i2 + 1;
            return cArr[i2];
        }
        int i3 = this.yy_buffer_start;
        if (i3 != 0) {
            int i4 = 0;
            while (i3 < this.yy_buffer_read) {
                char[] cArr2 = this.yy_buffer;
                cArr2[i4] = cArr2[i3];
                i3++;
                i4++;
            }
            this.yy_buffer_end -= this.yy_buffer_start;
            this.yy_buffer_start = 0;
            this.yy_buffer_read = i4;
            this.yy_buffer_index = i4;
            BufferedReader bufferedReader = this.yy_reader;
            char[] cArr3 = this.yy_buffer;
            int read = bufferedReader.read(cArr3, i4, cArr3.length - i4);
            if (-1 == read) {
                return 65537;
            }
            this.yy_buffer_read += read;
        }
        while (true) {
            int i5 = this.yy_buffer_index;
            if (i5 >= this.yy_buffer_read) {
                char[] cArr4 = this.yy_buffer;
                if (i5 >= cArr4.length) {
                    this.yy_buffer = yy_double(cArr4);
                }
                BufferedReader bufferedReader2 = this.yy_reader;
                char[] cArr5 = this.yy_buffer;
                int i6 = this.yy_buffer_read;
                int read2 = bufferedReader2.read(cArr5, i6, cArr5.length - i6);
                if (-1 == read2) {
                    return 65537;
                }
                this.yy_buffer_read += read2;
            } else {
                char[] cArr6 = this.yy_buffer;
                this.yy_buffer_index = i5 + 1;
                return cArr6[i5];
            }
        }
    }

    private char[] yy_double(char[] cArr) {
        char[] cArr2 = new char[cArr.length * 2];
        for (int i2 = 0; i2 < cArr.length; i2++) {
            cArr2[i2] = cArr[i2];
        }
        return cArr2;
    }

    private void yy_error(int i2, boolean z) {
        System.out.print(this.yy_error_string[i2]);
        System.out.flush();
        if (z) {
            throw new Error("Fatal Error.\n");
        }
    }

    private void yy_mark_end() {
        this.yy_buffer_end = this.yy_buffer_index;
    }

    private void yy_mark_start() {
        int i2 = this.yy_buffer_start;
        while (true) {
            int i3 = this.yy_buffer_index;
            if (i2 < i3) {
                char[] cArr = this.yy_buffer;
                if ('\n' == cArr[i2] && !this.yy_last_was_cr) {
                    this.yyline++;
                }
                if ('\r' == cArr[i2]) {
                    this.yyline++;
                    this.yy_last_was_cr = true;
                } else {
                    this.yy_last_was_cr = false;
                }
                i2++;
            } else {
                this.yychar = (this.yychar + i3) - this.yy_buffer_start;
                this.yy_buffer_start = i3;
                return;
            }
        }
    }

    private void yy_move_end() {
        int i2 = this.yy_buffer_end;
        int i3 = this.yy_buffer_start;
        if (i2 > i3 && '\n' == this.yy_buffer[i2 - 1]) {
            this.yy_buffer_end = i2 - 1;
        }
        int i4 = this.yy_buffer_end;
        if (i4 <= i3 || '\r' != this.yy_buffer[i4 - 1]) {
            return;
        }
        this.yy_buffer_end = i4 - 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        if (2029 != r3[r0 - 1]) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void yy_to_mark() {
        /*
            r5 = this;
            int r0 = r5.yy_buffer_end
            r5.yy_buffer_index = r0
            int r1 = r5.yy_buffer_start
            r2 = 1
            if (r0 <= r1) goto L2b
            r1 = 13
            char[] r3 = r5.yy_buffer
            int r4 = r0 + (-1)
            char r4 = r3[r4]
            if (r1 == r4) goto L2c
            r1 = 10
            int r4 = r0 + (-1)
            char r4 = r3[r4]
            if (r1 == r4) goto L2c
            r1 = 2028(0x7ec, float:2.842E-42)
            int r4 = r0 + (-1)
            char r4 = r3[r4]
            if (r1 == r4) goto L2c
            r1 = 2029(0x7ed, float:2.843E-42)
            int r0 = r0 - r2
            char r0 = r3[r0]
            if (r1 != r0) goto L2b
            goto L2c
        L2b:
            r2 = 0
        L2c:
            r5.yy_at_bol = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jxl.biff.formula.Yylex.yy_to_mark():void");
    }

    private void yybegin(int i2) {
        this.yy_lexical_state = i2;
    }

    private int yylength() {
        return this.yy_buffer_end - this.yy_buffer_start;
    }

    private String yytext() {
        char[] cArr = this.yy_buffer;
        int i2 = this.yy_buffer_start;
        return new String(cArr, i2, this.yy_buffer_end - i2);
    }

    public int getPos() {
        return this.yychar;
    }

    public void setExternalSheet(ExternalSheet externalSheet) {
        this.externalSheet = externalSheet;
    }

    public void setNameTable(WorkbookMethods workbookMethods) {
        this.nameTable = workbookMethods;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x0018, code lost:
    
        r1 = -1;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:40:0x0073. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:41:0x0076. Please report as an issue. */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public jxl.biff.formula.ParseItem yylex() {
        /*
            Method dump skipped, instructions count: 676
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: jxl.biff.formula.Yylex.yylex():jxl.biff.formula.ParseItem");
    }

    public Yylex(InputStream inputStream) {
        this();
        if (inputStream != null) {
            this.yy_reader = new BufferedReader(new InputStreamReader(inputStream));
            return;
        }
        throw new Error("Error: Bad input stream initializer.");
    }

    private Yylex() {
        this.YY_BUFFER_SIZE = BaseCompoundFile.BIG_BLOCK_SIZE;
        this.YY_F = -1;
        this.YY_NO_STATE = -1;
        this.YY_NOT_ACCEPT = 0;
        this.YY_START = 1;
        this.YY_END = 2;
        this.YY_NO_ANCHOR = 4;
        this.YY_BOL = 65536;
        this.YY_EOF = 65537;
        this.yy_eof_done = false;
        this.YYSTRING = 1;
        this.YYINITIAL = 0;
        this.yy_state_dtrans = new int[]{0, 28};
        this.yy_last_was_cr = false;
        this.YY_E_INTERNAL = 0;
        this.YY_E_MATCH = 1;
        this.yy_error_string = new String[]{"Error: Internal error.\n", "Error: Unmatched input.\n"};
        this.yy_acpt = new int[]{0, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 0, 4, 4, 4, 4, 4, 0, 4, 0, 4, 0, 4, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4, 0, 4, 0, 0, 4, 0};
        this.yy_cmap = unpackFromString(1, 65538, "29:8,14:3,29:21,14,16,28,15,11,15:2,13,26,27,3,1,8,2,10,4,9:10,17,15,7,6,5,15:2,23,12:3,21,22,12:5,24,12:5,19,25,18,20,12:5,15:5,29,12:26,29,15,29,15,29:65409,0:2")[0];
        this.yy_rmap = unpackFromString(1, 77, "0,1,2,1,2:2,3,2,4,2,5,2:2,1:3,2:3,6,7,1,8,9,10,11,10,12,13,1,14,15,10,16,17,18,19,20,21,22,23,24,8,25,26,27,28,29,30,31,32,33,34,35,36,37,38,39,40,41,11,42,43,44,45,46,47,12,48,17,49,50,51,2,52,53,54")[0];
        this.yy_nxt = unpackFromString(55, 30, "1,2,3,4,5,6,7,8,9,10,30,36,30,38,11,73:2,12,71,30:3,76,30:3,13,14,15,-1:32,73,-1,73:10,40,73:2,74,73:9,-1:5,73,-1,73:3,16,73:6,40,73:2,74,73:9,-1:5,73,-1,73:2,17,18,73:6,40,73:2,74,73:9,-1:5,73,-1,73:6,10,42,73:2,40,73:2,74,73:9,-1:5,73,-1,73:6,19,73:3,40,73:2,74,48,73:8,-1:5,73,-1,73:6,31,32,43,32,40,73:2,74,73,32:8,21,-1:4,73,-1,73:6,22,73:3,40,73:2,74,73:9,-1:5,73,-1,73:6,23,73:3,40,73:2,74,58,73:8,-1:5,73,-1,73:6,39,32,73,32,40,73:2,74,73,32:8,21,-1:4,73,-1,73:6,25,73:3,40,73:2,74,73:9,-1:5,73,-1,73:6,27,73:3,40,73:2,74,73:9,-1:4,1,35:27,29,35,-1,73,-1,73:6,19,20,43,20,40,73:2,74,73,20:8,21,-1:4,73,-1,73:6,31,39,73,39,40,73:2,74,48,39:8,-1:13,33,-1:7,61,-1:21,34,-1:21,35:27,-1,35,-1,73,-1,73:7,44,73,44,40,73:2,74,73,44:8,-1:5,73,-1,73:6,39,32,73,32,40,73:2,74,73,32:3,24,32:4,21,-1:4,73,-1,73:10,-1,73:12,-1:5,73,-1,73:6,39:2,73,39,40,73:2,74,73,39:8,-1:20,45,-1:14,73,-1,73:6,39,32,73,32,40,73:2,74,73,32:3,26,32:4,21,-1:4,73,-1,73:6,19,73:3,40,73:2,74,73:9,-1:5,73,-1,73:6,19,49,43,49,40,73:2,74,73,49:8,-1:14,50,51,50,-1:5,50:8,-1:5,73,-1,73:6,23,52,53,52,40,73:2,74,73,52:8,-1:5,73,-1,73:7,46,73,46,40,73:2,74,73,46:8,-1:5,73,-1,73:7,54,55,54,40,73:2,74,73,54:8,-1:5,73,-1,73:6,19,73,43,73,40,73:2,74,73:9,-1:13,33,56,57,56,-1:5,56:8,-1:14,50,-1,50,-1:5,50:8,-1:5,73,-1,73:6,23,73,53,73,40,73:2,74,73:9,-1:5,73,-1,73:6,23,73:3,40,73:2,74,73:9,-1:5,73,-1,73:6,25,59,60,59,40,73:2,74,73,59:8,-1:5,73,-1,73:7,54,73,54,40,73:2,74,73,54:8,-1:13,33,-1,57,-1:27,33,-1:21,73,-1,73:7,62,63,62,40,73:2,74,73,62:8,-1:5,73,-1,73:6,25,73,60,73,40,73:2,74,73:9,-1:14,64,65,64,-1:5,64:8,-1:5,73,-1,73:6,27,66,67,66,40,73:2,74,73,66:8,-1:5,73,-1,73:7,62,73,62,40,73:2,74,73,62:8,-1:13,34,68,69,68,-1:5,68:8,-1:14,64,-1,64,-1:5,64:8,-1:5,73,-1,73:6,27,73,67,73,40,73:2,74,73:9,-1:13,34,-1,69,-1:19,73,-1,73:6,31,32,43,32,40,73:2,74,73,32:2,37,32:5,21,-1:4,73,-1,73:6,19,20,43,20,40,73:2,74,73,20,70,20:6,21,-1:4,73,-1,73:6,39,32,73,32,40,73:2,74,73,32:7,41,21,-1:4,73,-1,73:7,46,47,46,40,73:2,74,73,46:8,-1:5,73,-1,73:6,31,32,43,32,40,73:2,74,73,32:6,72,32,21,-1:4,73,-1,73:6,19,20,43,20,40,73:2,74,73,20:5,75,20:2,21,-1:3");
        this.yy_buffer = new char[BaseCompoundFile.BIG_BLOCK_SIZE];
        this.yy_buffer_read = 0;
        this.yy_buffer_index = 0;
        this.yy_buffer_start = 0;
        this.yy_buffer_end = 0;
        this.yychar = 0;
        this.yyline = 0;
        this.yy_at_bol = true;
        this.yy_lexical_state = 0;
    }
}

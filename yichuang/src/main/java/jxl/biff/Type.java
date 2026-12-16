package jxl.biff;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class Type {
    public final int value;
    private static Type[] types = new Type[0];
    private static ArbitraryType arbitrary = new ArbitraryType();
    public static final Type BOF = new Type(2057);
    public static final Type EOF = new Type(10);
    public static final Type BOUNDSHEET = new Type(133);
    public static final Type SUPBOOK = new Type(430);
    public static final Type EXTERNSHEET = new Type(23);
    public static final Type DIMENSION = new Type(BaseCompoundFile.BIG_BLOCK_SIZE);
    public static final Type BLANK = new Type(513);
    public static final Type MULBLANK = new Type(190);
    public static final Type ROW = new Type(520);
    public static final Type NOTE = new Type(28);
    public static final Type TXO = new Type(438);
    public static final Type RK = new Type(126);
    public static final Type RK2 = new Type(638);
    public static final Type MULRK = new Type(189);
    public static final Type INDEX = new Type(523);
    public static final Type DBCELL = new Type(215);
    public static final Type SST = new Type(252);
    public static final Type COLINFO = new Type(125);
    public static final Type EXTSST = new Type(255);
    public static final Type CONTINUE = new Type(60);
    public static final Type LABEL = new Type(516);
    public static final Type RSTRING = new Type(214);
    public static final Type LABELSST = new Type(253);
    public static final Type NUMBER = new Type(515);
    public static final Type NAME = new Type(24);
    public static final Type TABID = new Type(317);
    public static final Type ARRAY = new Type(545);
    public static final Type STRING = new Type(519);
    public static final Type FORMULA = new Type(1030);
    public static final Type FORMULA2 = new Type(6);
    public static final Type SHAREDFORMULA = new Type(1212);
    public static final Type FORMAT = new Type(1054);
    public static final Type XF = new Type(224);
    public static final Type BOOLERR = new Type(517);
    public static final Type INTERFACEHDR = new Type(225);
    public static final Type SAVERECALC = new Type(95);
    public static final Type INTERFACEEND = new Type(226);
    public static final Type XCT = new Type(89);
    public static final Type CRN = new Type(90);
    public static final Type DEFCOLWIDTH = new Type(85);
    public static final Type DEFAULTROWHEIGHT = new Type(549);
    public static final Type WRITEACCESS = new Type(92);
    public static final Type WSBOOL = new Type(129);
    public static final Type CODEPAGE = new Type(66);
    public static final Type DSF = new Type(353);
    public static final Type FNGROUPCOUNT = new Type(156);
    public static final Type COUNTRY = new Type(140);
    public static final Type PROTECT = new Type(18);
    public static final Type SCENPROTECT = new Type(221);
    public static final Type OBJPROTECT = new Type(99);
    public static final Type PRINTHEADERS = new Type(42);
    public static final Type HEADER = new Type(20);
    public static final Type FOOTER = new Type(21);
    public static final Type HCENTER = new Type(131);
    public static final Type VCENTER = new Type(132);
    public static final Type FILEPASS = new Type(47);
    public static final Type SETUP = new Type(161);
    public static final Type PRINTGRIDLINES = new Type(43);
    public static final Type GRIDSET = new Type(130);
    public static final Type GUTS = new Type(BaseCompoundFile.PROPERTY_STORAGE_BLOCK_SIZE);
    public static final Type WINDOWPROTECT = new Type(25);
    public static final Type PROT4REV = new Type(431);
    public static final Type PROT4REVPASS = new Type(444);
    public static final Type PASSWORD = new Type(19);
    public static final Type REFRESHALL = new Type(439);
    public static final Type WINDOW1 = new Type(61);
    public static final Type WINDOW2 = new Type(574);
    public static final Type BACKUP = new Type(64);
    public static final Type HIDEOBJ = new Type(141);
    public static final Type NINETEENFOUR = new Type(34);
    public static final Type PRECISION = new Type(14);
    public static final Type BOOKBOOL = new Type(218);
    public static final Type FONT = new Type(49);
    public static final Type MMS = new Type(193);
    public static final Type CALCMODE = new Type(13);
    public static final Type CALCCOUNT = new Type(12);
    public static final Type REFMODE = new Type(15);
    public static final Type TEMPLATE = new Type(96);
    public static final Type OBJPROJ = new Type(211);
    public static final Type DELTA = new Type(16);
    public static final Type MERGEDCELLS = new Type(229);
    public static final Type ITERATION = new Type(17);
    public static final Type STYLE = new Type(659);
    public static final Type USESELFS = new Type(352);
    public static final Type HORIZONTALPAGEBREAKS = new Type(27);
    public static final Type SELECTION = new Type(29);
    public static final Type HLINK = new Type(440);
    public static final Type OBJ = new Type(93);
    public static final Type MSODRAWING = new Type(236);
    public static final Type MSODRAWINGGROUP = new Type(235);
    public static final Type LEFTMARGIN = new Type(38);
    public static final Type RIGHTMARGIN = new Type(39);
    public static final Type TOPMARGIN = new Type(40);
    public static final Type BOTTOMMARGIN = new Type(41);
    public static final Type EXTERNNAME = new Type(35);
    public static final Type PALETTE = new Type(146);
    public static final Type PLS = new Type(77);
    public static final Type SCL = new Type(160);
    public static final Type PANE = new Type(65);
    public static final Type WEIRD1 = new Type(239);
    public static final Type SORT = new Type(144);
    public static final Type DV = new Type(446);
    public static final Type DVAL = new Type(434);
    public static final Type BUTTONPROPERTYSET = new Type(442);
    public static final Type FONTX = new Type(4134);
    public static final Type IFMT = new Type(4174);
    public static final Type FBI = new Type(4192);
    public static final Type ALRUNS = new Type(4176);
    public static final Type UNKNOWN = new Type(65535);
    public static final Type U1C0 = new Type(448);
    public static final Type U1C1 = new Type(449);

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class ArbitraryType {
        private ArbitraryType() {
        }
    }

    private Type(int i2) {
        this.value = i2;
        Type[] typeArr = types;
        Type[] typeArr2 = new Type[typeArr.length + 1];
        System.arraycopy(typeArr, 0, typeArr2, 0, typeArr.length);
        typeArr2[types.length] = this;
        types = typeArr2;
    }

    public static Type createType(int i2) {
        return new Type(i2, arbitrary);
    }

    public static Type getType(int i2) {
        int i3 = 0;
        while (true) {
            Type[] typeArr = types;
            if (i3 < typeArr.length) {
                if (typeArr[i3].value == i2) {
                    return typeArr[i3];
                }
                i3++;
            } else {
                return UNKNOWN;
            }
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof Type) && this.value == ((Type) obj).value;
    }

    public int hashCode() {
        return this.value;
    }

    private Type(int i2, ArbitraryType arbitraryType) {
        this.value = i2;
    }
}

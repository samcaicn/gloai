package jxl.biff;

import common.Logger;
import io.netty.util.internal.StringUtil;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public abstract class HeaderFooter {
    private static final String BOLD_TOGGLE = "&B";
    private static final String CENTRE = "&C";
    private static final String DATE = "&D";
    private static final String DOUBLE_UNDERLINE_TOGGLE = "&E";
    private static final String ITALICS_TOGGLE = "&I";
    private static final String LEFT_ALIGN = "&L";
    private static final String OUTLINE_TOGGLE = "&O";
    private static final String PAGENUM = "&P";
    private static final String RIGHT_ALIGN = "&R";
    private static final String SHADOW_TOGGLE = "&H";
    private static final String STRIKETHROUGH_TOGGLE = "&S";
    private static final String SUBSCRIPT_TOGGLE = "&Y";
    private static final String SUPERSCRIPT_TOGGLE = "&X";
    private static final String TIME = "&T";
    private static final String TOTAL_PAGENUM = "&N";
    private static final String UNDERLINE_TOGGLE = "&U";
    private static final String WORKBOOK_NAME = "&F";
    private static final String WORKSHEET_NAME = "&A";
    public static /* synthetic */ Class class$jxl$biff$HeaderFooter;
    private static Logger logger;
    private Contents centre;
    private Contents left;
    private Contents right;

    static {
        Class cls = class$jxl$biff$HeaderFooter;
        if (cls == null) {
            cls = class$("jxl.biff.HeaderFooter");
            class$jxl$biff$HeaderFooter = cls;
        }
        logger = Logger.getLogger(cls);
    }

    public HeaderFooter() {
        this.left = createContents();
        this.right = createContents();
        this.centre = createContents();
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw new NoClassDefFoundError(e.getMessage());
        }
    }

    public void clear() {
        this.left.clear();
        this.right.clear();
        this.centre.clear();
    }

    public abstract Contents createContents();

    public abstract Contents createContents(String str);

    public abstract Contents createContents(Contents contents);

    public Contents getCentreText() {
        return this.centre;
    }

    public Contents getLeftText() {
        return this.left;
    }

    public Contents getRightText() {
        return this.right;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        if (!this.left.empty()) {
            stringBuffer.append(LEFT_ALIGN);
            stringBuffer.append(this.left.getContents());
        }
        if (!this.centre.empty()) {
            stringBuffer.append(CENTRE);
            stringBuffer.append(this.centre.getContents());
        }
        if (!this.right.empty()) {
            stringBuffer.append(RIGHT_ALIGN);
            stringBuffer.append(this.right.getContents());
        }
        return stringBuffer.toString();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class Contents {
        private StringBuffer contents;

        public Contents() {
            this.contents = new StringBuffer();
        }

        private void appendInternal(String str) {
            if (this.contents == null) {
                this.contents = new StringBuffer();
            }
            this.contents.append(str);
        }

        public void append(String str) {
            appendInternal(str);
        }

        public void appendDate() {
            appendInternal(HeaderFooter.DATE);
        }

        public void appendPageNumber() {
            appendInternal(HeaderFooter.PAGENUM);
        }

        public void appendTime() {
            appendInternal(HeaderFooter.TIME);
        }

        public void appendTotalPages() {
            appendInternal(HeaderFooter.TOTAL_PAGENUM);
        }

        public void appendWorkSheetName() {
            appendInternal(HeaderFooter.WORKSHEET_NAME);
        }

        public void appendWorkbookName() {
            appendInternal(HeaderFooter.WORKBOOK_NAME);
        }

        public void clear() {
            this.contents = null;
        }

        public boolean empty() {
            StringBuffer stringBuffer = this.contents;
            return stringBuffer == null || stringBuffer.length() == 0;
        }

        public String getContents() {
            StringBuffer stringBuffer = this.contents;
            return stringBuffer != null ? stringBuffer.toString() : "";
        }

        public void setFontName(String str) {
            appendInternal("&\"");
            appendInternal(str);
            appendInternal(StringUtil.DOUBLE_QUOTE);
        }

        public boolean setFontSize(int i2) {
            String num;
            if (i2 < 1 || i2 > 99) {
                return false;
            }
            if (i2 < 10) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("0");
                stringBuffer.append(i2);
                num = stringBuffer.toString();
            } else {
                num = Integer.toString(i2);
            }
            appendInternal('&');
            appendInternal(num);
            return true;
        }

        public void toggleBold() {
            appendInternal(HeaderFooter.BOLD_TOGGLE);
        }

        public void toggleDoubleUnderline() {
            appendInternal(HeaderFooter.DOUBLE_UNDERLINE_TOGGLE);
        }

        public void toggleItalics() {
            appendInternal(HeaderFooter.ITALICS_TOGGLE);
        }

        public void toggleOutline() {
            appendInternal(HeaderFooter.OUTLINE_TOGGLE);
        }

        public void toggleShadow() {
            appendInternal(HeaderFooter.SHADOW_TOGGLE);
        }

        public void toggleStrikethrough() {
            appendInternal(HeaderFooter.STRIKETHROUGH_TOGGLE);
        }

        public void toggleSubScript() {
            appendInternal(HeaderFooter.SUBSCRIPT_TOGGLE);
        }

        public void toggleSuperScript() {
            appendInternal(HeaderFooter.SUPERSCRIPT_TOGGLE);
        }

        public void toggleUnderline() {
            appendInternal(HeaderFooter.UNDERLINE_TOGGLE);
        }

        public Contents(String str) {
            this.contents = new StringBuffer(str);
        }

        private void appendInternal(char c) {
            if (this.contents == null) {
                this.contents = new StringBuffer();
            }
            this.contents.append(c);
        }

        public Contents(Contents contents) {
            this.contents = new StringBuffer(contents.getContents());
        }
    }

    public HeaderFooter(HeaderFooter headerFooter) {
        this.left = createContents(headerFooter.left);
        this.right = createContents(headerFooter.right);
        this.centre = createContents(headerFooter.centre);
    }

    public HeaderFooter(String str) {
        if (str != null && str.length() != 0) {
            int i2 = 0;
            int indexOf = str.indexOf(LEFT_ALIGN);
            int indexOf2 = str.indexOf(RIGHT_ALIGN);
            int indexOf3 = str.indexOf(CENTRE);
            if (indexOf == 0) {
                if (indexOf3 != -1) {
                    this.left = createContents(str.substring(2, indexOf3));
                    i2 = indexOf3;
                } else if (indexOf2 != -1) {
                    this.left = createContents(str.substring(2, indexOf2));
                    i2 = indexOf2;
                } else {
                    this.left = createContents(str.substring(2));
                    i2 = str.length();
                }
            }
            if (i2 == indexOf3 || (indexOf == -1 && indexOf2 == -1 && indexOf3 == -1)) {
                if (indexOf2 != -1) {
                    this.centre = createContents(str.substring(i2 + 2, indexOf2));
                    i2 = indexOf2;
                } else {
                    this.centre = createContents(str.substring(i2 + 2));
                    i2 = str.length();
                }
            }
            if (i2 == indexOf2) {
                this.right = createContents(str.substring(i2 + 2));
                str.length();
            }
            if (this.left == null) {
                this.left = createContents();
            }
            if (this.centre == null) {
                this.centre = createContents();
            }
            if (this.right == null) {
                this.right = createContents();
                return;
            }
            return;
        }
        this.left = createContents();
        this.right = createContents();
        this.centre = createContents();
    }
}

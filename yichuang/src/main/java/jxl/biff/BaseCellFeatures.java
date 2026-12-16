package jxl.biff;

import common.Logger;
import jxl.biff.drawing.Comment;
import jxl.write.biff.CellValue;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class BaseCellFeatures {
    public static /* synthetic */ Class class$jxl$biff$BaseCellFeatures = null;
    private static final double defaultCommentHeight = 4.0d;
    private static final double defaultCommentWidth = 3.0d;
    public static Logger logger;
    private String comment;
    private Comment commentDrawing;
    private double commentHeight;
    private double commentWidth;
    private CellValue writableCell;

    static {
        Class cls = class$jxl$biff$BaseCellFeatures;
        if (cls == null) {
            cls = class$("jxl.biff.BaseCellFeatures");
            class$jxl$biff$BaseCellFeatures = cls;
        }
        logger = Logger.getLogger(cls);
    }

    public BaseCellFeatures() {
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw new NoClassDefFoundError(e.getMessage());
        }
    }

    public String getComment() {
        return this.comment;
    }

    public final Comment getCommentDrawing() {
        return this.commentDrawing;
    }

    public double getCommentHeight() {
        return this.commentHeight;
    }

    public double getCommentWidth() {
        return this.commentWidth;
    }

    public void removeComment() {
        this.comment = null;
        Comment comment = this.commentDrawing;
        if (comment != null) {
            this.writableCell.removeComment(comment);
            this.commentDrawing = null;
        }
    }

    public void setComment(String str) {
        setComment(str, defaultCommentWidth, defaultCommentHeight);
    }

    public final void setCommentDrawing(Comment comment) {
        this.commentDrawing = comment;
    }

    public void setReadComment(String str, double d, double d2) {
        this.comment = str;
        this.commentWidth = d;
        this.commentHeight = d2;
    }

    public final void setWritableCell(CellValue cellValue) {
        this.writableCell = cellValue;
    }

    public BaseCellFeatures(BaseCellFeatures baseCellFeatures) {
        this.comment = baseCellFeatures.comment;
        this.commentWidth = baseCellFeatures.commentWidth;
        this.commentHeight = baseCellFeatures.commentHeight;
    }

    public void setComment(String str, double d, double d2) {
        this.comment = str;
        this.commentWidth = d;
        this.commentHeight = d2;
        Comment comment = this.commentDrawing;
        if (comment != null) {
            comment.setCommentText(str);
            this.commentDrawing.setWidth(d);
            this.commentDrawing.setWidth(d2);
        }
    }
}

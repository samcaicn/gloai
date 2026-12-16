package com.cdv.text;

import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.TypefaceSpan;
import android.util.Log;
import cn.sharesdk.onekeyshare.BuildConfig;
import com.cdv.utils.NvAndroidEncryptStringUtil;
import com.faceunity.param.MakeupParamHelper;
import java.lang.Character;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class NvAndroidTextLayout {
    public static final int AlignBottom = 64;
    public static final int AlignHCenter = 4;
    public static final int AlignJustify = 8;
    public static final int AlignLeft = 1;
    public static final int AlignRight = 2;
    public static final int AlignTop = 32;
    public static final int AlignVCenter = 128;
    private static final String TAG = "NvAndroidTextLayout";
    private static final boolean m_verbose = false;
    private int m_align;
    private TextPaint m_defaultPaint;
    private String m_fontFamilyName;
    private ArrayList<ArrayList<GlyphInfo>> m_glyphLines;
    private RectF[] m_glyphLinesBounding;
    private float m_hozUnderlineInterval;
    private int m_innerAlign;
    private StaticLayout m_layout;
    private ArrayList<LayoutSpanSegment> m_layoutSpanSegments;
    private float m_lineSpacing;
    private boolean m_measureBoundingOnly;
    private String m_plainText;
    private boolean m_strikeOut;
    private ArrayList<StrikeOutSegment> m_strikeOutSegments;
    private float m_strikeOutWidth;
    private SpannableString m_text;
    private RectF m_textBounding;
    private boolean m_underline;
    private float m_underlineWidth;
    private boolean m_verticalText;
    private ArrayList<VisualSpanSegment> m_visualSpanSegments;
    private float m_yOffset = 0.0f;
    private boolean m_glyphInfoPrepared = false;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class CustomTypefaceSpan extends TypefaceSpan {
        private int m_italic;
        private Typeface m_typeface;
        private int m_weight;

        public CustomTypefaceSpan(Typeface typeface, int i, int i2) {
            super(BuildConfig.FLAVOR);
            this.m_typeface = typeface;
            this.m_weight = i;
            this.m_italic = i2;
        }

        @Override // android.text.style.TypefaceSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            textPaint.setTypeface(this.m_typeface);
            NvAndroidTextLayout.this.amendSpanPaint(textPaint, this.m_weight, this.m_italic);
        }

        @Override // android.text.style.TypefaceSpan, android.text.style.MetricAffectingSpan
        public void updateMeasureState(TextPaint textPaint) {
            textPaint.setTypeface(this.m_typeface);
            NvAndroidTextLayout.this.amendSpanPaint(textPaint, this.m_weight, this.m_italic);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class GlyphInfo {
        public RectF bounding;
        public Path glyphPath;
        public Paint paint;
        public PointF pos;
        public StrikeOutSegment strikeOutSegment;
        public VisualSpanSegment visualSpanSegment;
        public boolean colorGlyph = false;
        public boolean noShape = false;
        public boolean decorativeGlyph = false;
        public boolean mayHaveContextualForm = false;
        public boolean isRtl = false;
        public int startCharIdx = 0;
        public int endCharIdx = 0;
        public int lineStart = 0;
        public int lineEnd = 0;
        public boolean underline = false;
        public boolean strikeOut = false;
        public float fontAscent = -1.0f;
        public float fontDescent = -1.0f;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class InternalGlyphInfo {
        public float advance;
        public int endCharIdx;
        public boolean isRtl;
        public Paint paint;
        public float primaryHorizontal;
        public float secondaryHorizontal;
        public int startCharIdx;
        public boolean strikeOut;
        public boolean underline;

        private InternalGlyphInfo() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class LayoutSpanSegment {
        public int end;
        public Paint paint;
        public int start;
        public Typeface typeface;
        public float fontSizeRatio = 1.0f;
        public int weight = -1;
        public int italic = -1;
        public int underline = -1;
        public int strikeOut = -1;

        public LayoutSpanSegment(int i, int i2) {
            this.start = i;
            this.end = i2;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class LineGlyphPositioner {
        public boolean allLtr;
        public int glyphIndexInLine = 0;
        public ArrayList<InternalGlyphInfo> lineInternalGlyphInfoArray;
        public int paragraphDirection;

        public LineGlyphPositioner(ArrayList<InternalGlyphInfo> arrayList, int i, boolean z) {
            this.paragraphDirection = -1;
            this.lineInternalGlyphInfoArray = arrayList;
            this.paragraphDirection = i;
            this.allLtr = z;
        }

        private float internalNextGlyphPosition() {
            InternalGlyphInfo internalGlyphInfo = this.lineInternalGlyphInfoArray.get(this.glyphIndexInLine);
            if (this.allLtr) {
                return internalGlyphInfo.primaryHorizontal;
            }
            float f2 = internalGlyphInfo.primaryHorizontal;
            float f3 = internalGlyphInfo.secondaryHorizontal;
            if (f2 == f3) {
                return !internalGlyphInfo.isRtl ? f2 : f2 - internalGlyphInfo.advance;
            }
            if (!internalGlyphInfo.isRtl) {
                return this.paragraphDirection == 1 ? f2 : f3;
            }
            int i = this.paragraphDirection;
            float f4 = internalGlyphInfo.advance;
            return i == 1 ? f3 - f4 : f2 - f4;
        }

        public float nextGlyphPosition() {
            if (this.glyphIndexInLine >= this.lineInternalGlyphInfoArray.size()) {
                Log.e(NvAndroidTextLayout.TAG, "LineGlyphPositioner: glyph index out of range!");
                return 0.0f;
            }
            float internalNextGlyphPosition = internalNextGlyphPosition();
            this.glyphIndexInLine++;
            return internalNextGlyphPosition;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class StrikeOutSegment {
        public int end;
        public int start;

        public StrikeOutSegment(int i, int i2) {
            this.start = i;
            this.end = i2;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class VerticalLayoutContext {
        public int currentGlyphCountInLine;
        public float currentLineHeight;
        public boolean firstLine;
        public float glyphTopLine;
        public float height;
        public ArrayList<LineInfo> lineInfoArray;
        public float lineRight;
        public float width;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
        public static class LineInfo {
            public float lineLeft = 0.0f;
            public float lineRight = 0.0f;
        }

        private VerticalLayoutContext() {
            this.lineInfoArray = new ArrayList<>();
        }

        private float calcGlyphLineSpacingForVerticalLayout(GlyphInfo glyphInfo) {
            float max = Math.max(glyphInfo.bounding.width(), glyphInfo.paint.measureText("X") * 2.0f);
            return ((double) max) == MakeupParamHelper.MakeupParam.BROW_WARP_TYPE_WILLOW ? (-glyphInfo.fontAscent) + glyphInfo.fontDescent : max;
        }

        public void moveToNextLine(ArrayList<GlyphInfo> arrayList, float f2, Paint paint) {
            float measureText;
            if (arrayList.isEmpty()) {
                measureText = paint.measureText("X") * 2.0f;
            } else {
                Iterator<GlyphInfo> it = arrayList.iterator();
                measureText = 0.0f;
                while (it.hasNext()) {
                    measureText = Math.max(measureText, calcGlyphLineSpacingForVerticalLayout(it.next()));
                }
            }
            float f3 = this.lineRight;
            float f4 = f3 - measureText;
            float f5 = (f3 + f4) / 2.0f;
            Iterator<GlyphInfo> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                GlyphInfo next = it2.next();
                RectF rectF = next.bounding;
                float f6 = f5 - ((rectF.left + rectF.right) / 2.0f);
                PointF pointF = next.pos;
                pointF.x = f6;
                rectF.offset(f6, pointF.y);
                if (next.glyphPath != null) {
                    if (NvAndroidTextLayout.shouldWorkaroundPathOffsetIssue()) {
                        Matrix matrix = new Matrix();
                        PointF pointF2 = next.pos;
                        matrix.setTranslate(pointF2.x, pointF2.y);
                        next.glyphPath.transform(matrix);
                    } else {
                        Path path = next.glyphPath;
                        PointF pointF3 = next.pos;
                        path.offset(pointF3.x, pointF3.y);
                    }
                }
            }
            LineInfo lineInfo = new LineInfo();
            lineInfo.lineLeft = f4;
            lineInfo.lineRight = this.lineRight;
            this.lineInfoArray.add(lineInfo);
            float f7 = this.width + measureText;
            this.width = f7;
            if (!this.firstLine) {
                this.width = f7 + f2;
            }
            this.height = Math.max(this.height, this.currentLineHeight);
            this.lineRight = f4 - f2;
            this.currentLineHeight = 0.0f;
            this.currentGlyphCountInLine = 0;
            this.glyphTopLine = 0.0f;
            this.firstLine = false;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class VisualSpanSegment {
        public int end;
        public int start;

        public VisualSpanSegment(int i, int i2) {
            this.start = i;
            this.end = i2;
        }
    }

    public NvAndroidTextLayout(String str, String str2, TextPaint textPaint, float f2, boolean z, float f3, int i, int i2, boolean z2, int i3, int i4, boolean z3, boolean z4, boolean z5, boolean z6, ArrayList<LayoutSpanSegment> arrayList, ArrayList<VisualSpanSegment> arrayList2, ArrayList<StrikeOutSegment> arrayList3) {
        this.m_verticalText = false;
        this.m_underline = false;
        this.m_strikeOut = false;
        this.m_measureBoundingOnly = false;
        this.m_align = 129;
        this.m_innerAlign = 1;
        this.m_underlineWidth = 0.0f;
        this.m_hozUnderlineInterval = 0.0f;
        this.m_strikeOutWidth = 0.0f;
        this.m_defaultPaint = textPaint;
        this.m_verticalText = z3;
        this.m_underline = z4;
        this.m_strikeOut = z5;
        this.m_measureBoundingOnly = z6;
        if (str == null) {
            return;
        }
        this.m_plainText = str;
        this.m_text = new SpannableString(str);
        this.m_align = i;
        this.m_innerAlign = i2;
        this.m_layoutSpanSegments = arrayList;
        this.m_visualSpanSegments = arrayList2;
        this.m_strikeOutSegments = arrayList3;
        this.m_fontFamilyName = str2;
        try {
            createPaintForLayoutSpanSegments();
            setupSpansToText();
            this.m_underlineWidth = textPaint.getTextSize() * 0.05f;
            this.m_hozUnderlineInterval = textPaint.measureText("X") * 0.05f;
            this.m_strikeOutWidth = textPaint.getTextSize() * 0.05f;
            initLayout(f2, z, f3, z2, i3, i4);
            this.m_lineSpacing = f3;
        } catch (Exception e2) {
            Log.e(TAG, BuildConfig.FLAVOR + e2.getMessage());
            e2.printStackTrace();
        }
    }

    private void addStrikeOutGlyphs(ArrayList<ArrayList<GlyphInfo>> arrayList) {
        int i;
        ArrayList<LayoutSpanSegment> arrayList2;
        if (this.m_strikeOut || !((arrayList2 = this.m_layoutSpanSegments) == null || arrayList2.isEmpty())) {
            finalizeStrikeOutSegmentInfo();
            Comparator<GlyphInfo> comparator = new Comparator<GlyphInfo>() { // from class: com.cdv.text.NvAndroidTextLayout.2
                @Override // java.util.Comparator
                public int compare(GlyphInfo glyphInfo, GlyphInfo glyphInfo2) {
                    boolean z = NvAndroidTextLayout.this.m_verticalText;
                    PointF pointF = glyphInfo.pos;
                    if (z) {
                        float f2 = pointF.y;
                        float f3 = glyphInfo2.pos.y;
                        if (f2 < f3) {
                            return -1;
                        }
                        return f2 > f3 ? 1 : 0;
                    }
                    float f4 = pointF.x;
                    float f5 = glyphInfo2.pos.x;
                    if (f4 < f5) {
                        return -1;
                    }
                    return f4 > f5 ? 1 : 0;
                }
            };
            int size = this.m_glyphLines.size();
            int i2 = 0;
            while (i2 < size) {
                ArrayList<GlyphInfo> arrayList3 = this.m_glyphLines.get(i2);
                ArrayList<GlyphInfo> arrayList4 = arrayList.get(i2);
                if (!arrayList3.isEmpty()) {
                    ArrayList<GlyphInfo> arrayList5 = new ArrayList<>(arrayList3);
                    Collections.sort(arrayList5, comparator);
                    int size2 = arrayList3.size();
                    int i3 = -1;
                    int i4 = 0;
                    while (i4 < size2) {
                        if (arrayList5.get(i4).strikeOut) {
                            if (i3 < 0) {
                                i3 = i4;
                                i = i3;
                            }
                            i = i4;
                        } else {
                            if (i3 >= 0) {
                                i = i4;
                                emitStrikeOutGlyph(arrayList4, i2 == size + (-1), this.m_glyphLinesBounding[i2], arrayList5, i3, i4);
                                i3 = -1;
                            }
                            i = i4;
                        }
                        i4 = i + 1;
                    }
                    if (i3 >= 0) {
                        emitStrikeOutGlyph(arrayList4, i2 == size + (-1), this.m_glyphLinesBounding[i2], arrayList5, i3, size2);
                    }
                }
                i2++;
            }
        }
    }

    private boolean addUnderlineGlyphs(ArrayList<ArrayList<GlyphInfo>> arrayList) {
        int i;
        int i2;
        ArrayList<LayoutSpanSegment> arrayList2;
        if (!this.m_underline && ((arrayList2 = this.m_layoutSpanSegments) == null || arrayList2.isEmpty())) {
            return false;
        }
        finalizeVisualSegmentInfo();
        Comparator<GlyphInfo> comparator = new Comparator<GlyphInfo>() { // from class: com.cdv.text.NvAndroidTextLayout.1
            @Override // java.util.Comparator
            public int compare(GlyphInfo glyphInfo, GlyphInfo glyphInfo2) {
                boolean z = NvAndroidTextLayout.this.m_verticalText;
                PointF pointF = glyphInfo.pos;
                if (z) {
                    float f2 = pointF.y;
                    float f3 = glyphInfo2.pos.y;
                    if (f2 < f3) {
                        return -1;
                    }
                    return f2 > f3 ? 1 : 0;
                }
                float f4 = pointF.x;
                float f5 = glyphInfo2.pos.x;
                if (f4 < f5) {
                    return -1;
                }
                return f4 > f5 ? 1 : 0;
            }
        };
        int size = this.m_glyphLines.size();
        boolean z = false;
        int i3 = 0;
        while (i3 < size) {
            ArrayList<GlyphInfo> arrayList3 = this.m_glyphLines.get(i3);
            ArrayList<GlyphInfo> arrayList4 = arrayList.get(i3);
            if (!arrayList3.isEmpty()) {
                ArrayList<GlyphInfo> arrayList5 = new ArrayList<>(arrayList3);
                Collections.sort(arrayList5, comparator);
                int size2 = arrayList3.size();
                int i4 = 0;
                int i5 = -1;
                while (i4 < size2) {
                    if (arrayList5.get(i4).underline) {
                        if (i5 < 0) {
                            i5 = i4;
                            i = i5;
                            i2 = size2;
                            i4 = i + 1;
                            size2 = i2;
                        }
                    } else if (i5 >= 0) {
                        i = i4;
                        i2 = size2;
                        emitUnderlineGlyph(arrayList4, i3 == size + (-1), this.m_glyphLinesBounding[i3], arrayList5, i5, i);
                        z = true;
                        i5 = -1;
                        i4 = i + 1;
                        size2 = i2;
                    }
                    i = i4;
                    i2 = size2;
                    i4 = i + 1;
                    size2 = i2;
                }
                int i6 = size2;
                if (i5 >= 0) {
                    emitUnderlineGlyph(arrayList4, i3 == size + (-1), this.m_glyphLinesBounding[i3], arrayList5, i5, i6);
                    z = true;
                }
            }
            i3++;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void amendSpanPaint(Paint paint, int i, int i2) {
        Typeface typeface = paint.getTypeface();
        if (typeface == null) {
            return;
        }
        if (i > 0) {
            paint.setFakeBoldText(i > 500 && !typeface.isBold());
        }
        paint.setTextSkewX((i2 <= 0 || typeface.isItalic()) ? 0.0f : -0.25f);
    }

    private void appendDecorativeGlyphs(ArrayList<ArrayList<GlyphInfo>> arrayList, ArrayList<ArrayList<GlyphInfo>> arrayList2) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ArrayList<GlyphInfo> arrayList3 = arrayList2.get(i);
            if (!arrayList3.isEmpty()) {
                arrayList.get(i).addAll(arrayList3);
            }
        }
    }

    private float calcGlyphAdvanceForVericalLayout(GlyphInfo glyphInfo, float f2, boolean z) {
        float f3 = (-glyphInfo.fontAscent) + glyphInfo.fontDescent;
        return (!z || f2 == 0.0f) ? (z || f2 == 100.0f) ? f3 : f3 * (f2 / 100.0f) : f3 + f2;
    }

    private void createPaintForLayoutSpanSegments() {
        ArrayList<LayoutSpanSegment> arrayList = this.m_layoutSpanSegments;
        if (arrayList == null) {
            return;
        }
        Iterator<LayoutSpanSegment> it = arrayList.iterator();
        while (it.hasNext()) {
            LayoutSpanSegment next = it.next();
            next.paint = this.m_defaultPaint;
            if (next.fontSizeRatio != 1.0f) {
                Paint paint = new Paint(this.m_defaultPaint);
                next.paint = paint;
                paint.setTextSize(this.m_defaultPaint.getTextSize() * next.fontSizeRatio);
            }
            if (next.typeface != null) {
                if (next.paint == this.m_defaultPaint) {
                    next.paint = new Paint(this.m_defaultPaint);
                }
                next.paint.setTypeface(next.typeface);
                amendSpanPaint(next.paint, next.weight, next.italic);
            }
        }
    }

    private void emitStrikeOutGlyph(ArrayList<GlyphInfo> arrayList, boolean z, RectF rectF, ArrayList<GlyphInfo> arrayList2, int i, int i2) {
        float f2;
        float f3;
        float f4;
        float f5;
        int size = arrayList2.size();
        ArrayList arrayList3 = new ArrayList();
        StrikeOutSegment strikeOutSegment = null;
        int i3 = -1;
        for (int i4 = i; i4 < i2; i4++) {
            if (i3 >= 0) {
                if (arrayList2.get(i4).strikeOutSegment != strikeOutSegment) {
                    arrayList3.add(Integer.valueOf(i3));
                    arrayList3.add(Integer.valueOf(i4));
                }
            }
            strikeOutSegment = arrayList2.get(i4).strikeOutSegment;
            i3 = i4;
        }
        arrayList3.add(Integer.valueOf(i3));
        arrayList3.add(Integer.valueOf(i2));
        int size2 = arrayList3.size() / 2;
        for (int i5 = 0; i5 < size2; i5++) {
            int i6 = i5 * 2;
            int intValue = ((Integer) arrayList3.get(i6)).intValue();
            int intValue2 = ((Integer) arrayList3.get(i6 + 1)).intValue();
            if (this.m_verticalText) {
                float f6 = rectF.left;
                float width = rectF.width();
                float f7 = this.m_strikeOutWidth;
                float f8 = f6 + ((width + f7) / 2.0f);
                float f9 = f8 - f7;
                float f10 = arrayList2.get(intValue).pos.y + arrayList2.get(intValue).fontAscent;
                f2 = intValue2 < size ? arrayList2.get(intValue2).fontAscent + arrayList2.get(intValue2).pos.y : rectF.bottom;
                f3 = f8;
                f4 = f9;
                f5 = f10;
            } else {
                f4 = arrayList2.get(intValue).pos.x;
                f3 = intValue2 < size ? arrayList2.get(intValue2).pos.x : rectF.right;
                f5 = arrayList2.get(intValue).pos.y + (arrayList2.get(intValue).fontAscent / 3.0f);
                f2 = f5 - this.m_strikeOutWidth;
            }
            GlyphInfo glyphInfo = arrayList2.get(intValue);
            GlyphInfo glyphInfo2 = new GlyphInfo();
            glyphInfo2.decorativeGlyph = true;
            glyphInfo2.startCharIdx = glyphInfo.startCharIdx;
            glyphInfo2.pos = new PointF();
            Path path = new Path();
            glyphInfo2.glyphPath = path;
            path.moveTo(f4, f5);
            glyphInfo2.glyphPath.lineTo(f3, f5);
            glyphInfo2.glyphPath.lineTo(f3, f2);
            glyphInfo2.glyphPath.lineTo(f4, f2);
            glyphInfo2.glyphPath.lineTo(f4, f5);
            glyphInfo2.glyphPath.close();
            RectF rectF2 = new RectF();
            glyphInfo2.bounding = rectF2;
            glyphInfo2.glyphPath.computeBounds(rectF2, true);
            glyphInfo2.paint = this.m_defaultPaint;
            glyphInfo2.visualSpanSegment = glyphInfo.visualSpanSegment;
            glyphInfo2.fontAscent = glyphInfo.fontAscent;
            glyphInfo2.fontDescent = glyphInfo.fontDescent;
            arrayList.add(glyphInfo2);
        }
    }

    private void emitUnderlineGlyph(ArrayList<GlyphInfo> arrayList, boolean z, RectF rectF, ArrayList<GlyphInfo> arrayList2, int i, int i2) {
        float f2;
        float f3;
        float f4;
        float f5;
        int size = arrayList2.size();
        ArrayList arrayList3 = new ArrayList();
        VisualSpanSegment visualSpanSegment = null;
        int i3 = -1;
        for (int i4 = i; i4 < i2; i4++) {
            if (i3 >= 0) {
                if (arrayList2.get(i4).visualSpanSegment != visualSpanSegment) {
                    arrayList3.add(Integer.valueOf(i3));
                    arrayList3.add(Integer.valueOf(i4));
                }
            }
            visualSpanSegment = arrayList2.get(i4).visualSpanSegment;
            i3 = i4;
        }
        arrayList3.add(Integer.valueOf(i3));
        arrayList3.add(Integer.valueOf(i2));
        int size2 = arrayList3.size() / 2;
        for (int i5 = 0; i5 < size2; i5++) {
            int i6 = i5 * 2;
            int intValue = ((Integer) arrayList3.get(i6)).intValue();
            int intValue2 = ((Integer) arrayList3.get(i6 + 1)).intValue();
            if (this.m_verticalText) {
                float f6 = rectF.left - this.m_hozUnderlineInterval;
                float f7 = f6 - this.m_underlineWidth;
                float f8 = arrayList2.get(intValue).pos.y + arrayList2.get(intValue).fontAscent;
                f2 = intValue2 < size ? arrayList2.get(intValue2).fontAscent + arrayList2.get(intValue2).pos.y : rectF.bottom;
                f3 = f6;
                f4 = f7;
                f5 = f8;
            } else {
                f4 = arrayList2.get(intValue).pos.x;
                f3 = intValue2 < size ? arrayList2.get(intValue2).pos.x : rectF.right;
                f5 = rectF.bottom;
                if (!z) {
                    f5 -= this.m_lineSpacing;
                }
                f2 = f5 - this.m_underlineWidth;
            }
            GlyphInfo glyphInfo = arrayList2.get(intValue);
            GlyphInfo glyphInfo2 = new GlyphInfo();
            glyphInfo2.decorativeGlyph = true;
            glyphInfo2.startCharIdx = glyphInfo.startCharIdx;
            glyphInfo2.pos = new PointF();
            Path path = new Path();
            glyphInfo2.glyphPath = path;
            path.moveTo(f4, f5);
            glyphInfo2.glyphPath.lineTo(f3, f5);
            glyphInfo2.glyphPath.lineTo(f3, f2);
            glyphInfo2.glyphPath.lineTo(f4, f2);
            glyphInfo2.glyphPath.lineTo(f4, f5);
            glyphInfo2.glyphPath.close();
            RectF rectF2 = new RectF();
            glyphInfo2.bounding = rectF2;
            glyphInfo2.glyphPath.computeBounds(rectF2, true);
            glyphInfo2.paint = this.m_defaultPaint;
            glyphInfo2.visualSpanSegment = glyphInfo.visualSpanSegment;
            glyphInfo2.fontAscent = glyphInfo.fontAscent;
            glyphInfo2.fontDescent = glyphInfo.fontDescent;
            arrayList.add(glyphInfo2);
        }
    }

    private void finalizeStrikeOutSegmentInfo() {
        ArrayList<StrikeOutSegment> arrayList = this.m_strikeOutSegments;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int i = 0;
        Iterator<ArrayList<GlyphInfo>> it = this.m_glyphLines.iterator();
        while (it.hasNext()) {
            Iterator<GlyphInfo> it2 = it.next().iterator();
            while (it2.hasNext()) {
                GlyphInfo next = it2.next();
                while (true) {
                    if (i < 0) {
                        break;
                    }
                    StrikeOutSegment strikeOutSegment = this.m_strikeOutSegments.get(i);
                    int i2 = next.startCharIdx;
                    if (i2 >= strikeOutSegment.start && i2 < strikeOutSegment.end) {
                        next.strikeOutSegment = strikeOutSegment;
                        break;
                    } else {
                        i++;
                        if (i >= this.m_strikeOutSegments.size()) {
                            i = -1;
                        }
                    }
                }
                if (i < 0) {
                    break;
                }
            }
            if (i < 0) {
                return;
            }
        }
    }

    private void finalizeVisualSegmentInfo() {
        ArrayList<VisualSpanSegment> arrayList = this.m_visualSpanSegments;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int i = 0;
        Iterator<ArrayList<GlyphInfo>> it = this.m_glyphLines.iterator();
        while (it.hasNext()) {
            Iterator<GlyphInfo> it2 = it.next().iterator();
            while (it2.hasNext()) {
                GlyphInfo next = it2.next();
                while (true) {
                    if (i < 0) {
                        break;
                    }
                    VisualSpanSegment visualSpanSegment = this.m_visualSpanSegments.get(i);
                    int i2 = next.startCharIdx;
                    if (i2 >= visualSpanSegment.start && i2 < visualSpanSegment.end) {
                        next.visualSpanSegment = visualSpanSegment;
                        break;
                    } else {
                        i++;
                        if (i >= this.m_visualSpanSegments.size()) {
                            i = -1;
                        }
                    }
                }
                if (i < 0) {
                    break;
                }
            }
            if (i < 0) {
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void initLayout(float r18, boolean r19, float r20, boolean r21, int r22, int r23) {
        /*
            r17 = this;
            r8 = r17
            r0 = r23
            int r1 = android.os.Build.VERSION.SDK_INT
            if (r21 == 0) goto Lf
            boolean r2 = r8.m_verticalText
            if (r2 != 0) goto Lf
            r12 = r22
            goto L2f
        Lf:
            android.text.SpannableString r2 = r8.m_text
            android.text.TextPaint r3 = r8.m_defaultPaint
            float r2 = android.text.Layout.getDesiredWidth(r2, r3)
            double r2 = (double) r2
            double r2 = java.lang.Math.ceil(r2)
            int r2 = (int) r2
            r3 = 21
            if (r1 < r3) goto L2e
            android.text.TextPaint r3 = r8.m_defaultPaint
            float r3 = r3.getLetterSpacing()
            r4 = 0
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 == 0) goto L2e
            int r2 = r2 + 1
        L2e:
            r12 = r2
        L2f:
            android.text.Layout$Alignment r2 = android.text.Layout.Alignment.ALIGN_NORMAL
            int r3 = r8.m_align
            r3 = r3 & 4
            if (r3 == 0) goto L39
            android.text.Layout$Alignment r2 = android.text.Layout.Alignment.ALIGN_CENTER
        L39:
            r13 = r2
            r2 = 23
            if (r1 < r2) goto L5d
            android.text.SpannableString r1 = r8.m_text
            int r2 = r1.length()
            android.text.TextPaint r3 = r8.m_defaultPaint
            r4 = 0
            android.text.StaticLayout$Builder r1 = android.text.StaticLayout.Builder.obtain(r1, r4, r2, r3, r12)
            r1.setAlignment(r13)
            r2 = 1065353216(0x3f800000, float:1.0)
            r5 = r20
            r1.setLineSpacing(r5, r2)
            r1.setIncludePad(r4)
            android.text.StaticLayout r1 = r1.build()
            goto L6f
        L5d:
            r5 = r20
            android.text.StaticLayout r1 = new android.text.StaticLayout
            android.text.SpannableString r10 = r8.m_text
            android.text.TextPaint r11 = r8.m_defaultPaint
            r14 = 1065353216(0x3f800000, float:1.0)
            r16 = 0
            r9 = r1
            r15 = r20
            r9.<init>(r10, r11, r12, r13, r14, r15, r16)
        L6f:
            int r2 = r1.getHeight()
            float r2 = (float) r2
            int r3 = r8.m_align
            r4 = r3 & 64
            if (r4 == 0) goto L7f
            float r3 = (float) r0
            float r3 = r3 - r2
        L7c:
            r8.m_yOffset = r3
            goto L89
        L7f:
            r3 = r3 & 128(0x80, float:1.794E-43)
            if (r3 == 0) goto L89
            float r3 = (float) r0
            float r3 = r3 - r2
            r2 = 1073741824(0x40000000, float:2.0)
            float r3 = r3 / r2
            goto L7c
        L89:
            r8.m_layout = r1
            boolean r1 = r8.m_verticalText
            if (r1 == 0) goto Lc3
            r17.prepareGlyphLines()
            r1 = r22
            float r6 = (float) r1
            float r7 = (float) r0
            r1 = r17
            r2 = r21
            r3 = r18
            r4 = r19
            r5 = r20
            r1.layoutVertically(r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Exception -> La4
            goto Lc3
        La4:
            r0 = move-exception
            r1 = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = ""
            r0.append(r2)
            java.lang.String r2 = r1.getMessage()
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "NvAndroidTextLayout"
            android.util.Log.e(r2, r0)
            r1.printStackTrace()
        Lc3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cdv.text.NvAndroidTextLayout.initLayout(float, boolean, float, boolean, int, int):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:263:0x04f7, code lost:
    
        if (r4 == 4) goto L202;
     */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x047a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0515  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x055c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void internalPrepareGlyphLines() {
        /*
            Method dump skipped, instructions count: 1438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cdv.text.NvAndroidTextLayout.internalPrepareGlyphLines():void");
    }

    private boolean isItalicPaint(Paint paint) {
        if (paint.getTypeface() == null) {
            return false;
        }
        return paint.getTypeface().isItalic() || paint.getTextSkewX() != 0.0f;
    }

    private boolean isSuspectableColorGlyph(String str, int i, int i2) {
        while (i < i2) {
            char charAt = str.charAt(i);
            if (charAt != 8205 && charAt != 8204) {
                if (Character.isHighSurrogate(charAt)) {
                    if (i >= i2 - 1) {
                        return false;
                    }
                    i++;
                    char charAt2 = str.charAt(i);
                    if (!Character.isLowSurrogate(charAt2)) {
                        return false;
                    }
                    int codePoint = Character.toCodePoint(charAt, charAt2);
                    if (Character.isISOControl(codePoint) || Character.isSpaceChar(codePoint)) {
                        return false;
                    }
                } else if (Character.isISOControl(charAt) || Character.isSpaceChar(charAt)) {
                    return false;
                }
            }
            i++;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0211  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void layoutVertically(boolean r18, float r19, boolean r20, float r21, float r22, float r23) {
        /*
            Method dump skipped, instructions count: 627
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cdv.text.NvAndroidTextLayout.layoutVertically(boolean, float, boolean, float, float, float):void");
    }

    private boolean mayHaveContextualForm(String str, int i, int i2) {
        while (i < i2) {
            char charAt = str.charAt(i);
            if (charAt >= 1536 && charAt <= 1791) {
                return true;
            }
            i++;
        }
        return false;
    }

    private boolean mayHaveDubiousLigature(char c2) {
        Character.UnicodeBlock of = Character.UnicodeBlock.of(c2);
        return of == Character.UnicodeBlock.DEVANAGARI || (Build.VERSION.SDK_INT >= 19 && of == Character.UnicodeBlock.DEVANAGARI_EXTENDED);
    }

    private void prepareGlyphLines() {
        try {
            internalPrepareGlyphLines();
            this.m_layout = null;
        } catch (Exception e2) {
            Log.e(TAG, BuildConfig.FLAVOR + e2.getMessage());
            e2.printStackTrace();
        }
    }

    private void setupSpansToText() {
        ArrayList<LayoutSpanSegment> arrayList = this.m_layoutSpanSegments;
        if (arrayList == null) {
            return;
        }
        Iterator<LayoutSpanSegment> it = arrayList.iterator();
        while (it.hasNext()) {
            LayoutSpanSegment next = it.next();
            Paint paint = next.paint;
            if (paint != this.m_defaultPaint) {
                if (paint.getTextSize() != this.m_defaultPaint.getTextSize()) {
                    this.m_text.setSpan(new AbsoluteSizeSpan(Math.max((int) next.paint.getTextSize(), 1)), next.start, next.end, 0);
                }
                if (next.typeface != null) {
                    this.m_text.setSpan(new CustomTypefaceSpan(next.typeface, next.weight, next.italic), next.start, next.end, 0);
                }
            }
        }
    }

    public static boolean shouldWorkaroundPathOffsetIssue() {
        return NvAndroidEncryptStringUtil.equals(Build.MODEL.toUpperCase(), NvAndroidEncryptStringUtil.MZR16_ENCODE);
    }

    public String FontFamilyName() {
        return this.m_fontFamilyName;
    }

    public ByteBuffer createLineInfoByteBuffer() {
        try {
            Iterator<ArrayList<GlyphInfo>> it = this.m_glyphLines.iterator();
            int i = 4;
            while (it.hasNext()) {
                i = i + 16 + 4 + (it.next().size() * 52);
            }
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(i);
            allocateDirect.order(ByteOrder.LITTLE_ENDIAN);
            int size = this.m_glyphLines.size();
            allocateDirect.putInt(size);
            for (int i2 = 0; i2 < size; i2++) {
                RectF rectF = this.m_glyphLinesBounding[i2];
                allocateDirect.putFloat(rectF.left);
                allocateDirect.putFloat(rectF.top);
                allocateDirect.putFloat(rectF.right);
                allocateDirect.putFloat(rectF.bottom);
                ArrayList<GlyphInfo> arrayList = this.m_glyphLines.get(i2);
                allocateDirect.putInt(arrayList.size());
                Iterator<GlyphInfo> it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    GlyphInfo next = it2.next();
                    allocateDirect.putFloat(next.pos.x);
                    allocateDirect.putFloat(next.pos.y);
                    allocateDirect.putFloat(next.bounding.left);
                    allocateDirect.putFloat(next.bounding.top);
                    allocateDirect.putFloat(next.bounding.right);
                    allocateDirect.putFloat(next.bounding.bottom);
                    int i3 = 1;
                    allocateDirect.putInt(next.colorGlyph ? 1 : 0);
                    allocateDirect.putInt(next.noShape ? 1 : 0);
                    if (!next.decorativeGlyph) {
                        i3 = 0;
                    }
                    allocateDirect.putInt(i3);
                    allocateDirect.putInt(next.startCharIdx);
                    allocateDirect.putFloat(next.paint.getTextSize());
                    allocateDirect.putFloat(next.fontAscent);
                    allocateDirect.putFloat(next.fontDescent);
                }
            }
            return allocateDirect;
        } catch (Exception e2) {
            Log.e(TAG, BuildConfig.FLAVOR + e2.getMessage());
            e2.printStackTrace();
            return null;
        }
    }

    public RectF getBoundingRect() {
        prepareGlyphLines();
        RectF rectF = this.m_textBounding;
        return rectF != null ? rectF : new RectF();
    }

    public RectF getBoundingRectAtLine(int i) {
        RectF[] rectFArr;
        prepareGlyphLines();
        return (i < 0 || (rectFArr = this.m_glyphLinesBounding) == null || i >= rectFArr.length || rectFArr[i] == null) ? new RectF() : rectFArr[i];
    }

    public int getGlyphCountInLine(int i) {
        ArrayList<ArrayList<GlyphInfo>> arrayList;
        prepareGlyphLines();
        if (i < 0 || (arrayList = this.m_glyphLines) == null || i >= arrayList.size() || this.m_glyphLines.get(i) == null) {
            return 0;
        }
        return this.m_glyphLines.get(i).size();
    }

    public GlyphInfo getGlyphInfo(int i, int i2) {
        ArrayList<ArrayList<GlyphInfo>> arrayList;
        prepareGlyphLines();
        if (i >= 0 && (arrayList = this.m_glyphLines) != null && i < arrayList.size() && this.m_glyphLines.get(i) != null) {
            ArrayList<GlyphInfo> arrayList2 = this.m_glyphLines.get(i);
            if (i2 >= 0 && i2 < arrayList2.size()) {
                return arrayList2.get(i2);
            }
        }
        return null;
    }

    public int getLineCount() {
        prepareGlyphLines();
        ArrayList<ArrayList<GlyphInfo>> arrayList = this.m_glyphLines;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    public SpannableString getText() {
        return this.m_text;
    }

    public boolean prepareDrawText() {
        prepareGlyphLines();
        return true;
    }
}

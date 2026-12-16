package android.app;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusIconNormalizer {
    private static final float BOUND_RATIO_MARGIN = 0.05f;
    protected static final float CIRCLE_AREA_BY_RECT = 0.7853982f;
    protected static final boolean DEBUG = false;
    public static final float ICON_VISIBLE_AREA_FACTOR = 0.92f;
    private static final float LINEAR_SCALE_SLOPE = 0.040449437f;
    private static final Object LOCK = new Object();
    protected static final float MAX_CIRCLE_AREA_FACTOR = 0.6597222f;
    protected static final float MAX_SQUARE_AREA_FACTOR = 0.6510417f;
    private static final int MIN_VISIBLE_ALPHA = 40;
    private static final float PIXEL_DIFF_PERCENTAGE_THRESHOLD = 0.005f;
    private static final float SCALE_NOT_INITIALIZED = 0.0f;
    private static final String TAG = "IconNormalizer";
    private static volatile OplusIconNormalizer sIconNormalizer;
    private float mAdaptiveIconScale;
    protected final Bitmap mBitmap;
    protected final Canvas mCanvas;
    protected final float[] mLeftBorder;
    protected final int mMaxSize;
    protected final byte[] mPixels;
    protected final float[] mRightBorder;
    protected final Rect mBounds = new Rect();
    private final Rect mAdaptiveIconBounds = new Rect();

    public OplusIconNormalizer(int iconBitmapSize) {
        this.mMaxSize = Math.max(1, iconBitmapSize * 2);
        this.mBitmap = Bitmap.createBitmap(this.mMaxSize, this.mMaxSize, Bitmap.Config.ALPHA_8);
        this.mCanvas = new Canvas(this.mBitmap);
        this.mPixels = new byte[this.mMaxSize * this.mMaxSize];
        this.mLeftBorder = new float[this.mMaxSize];
        this.mRightBorder = new float[this.mMaxSize];
    }

    /* JADX WARN: Code restructure failed: missing block: B:90:0x0049, code lost:
    
        if (r4 <= r22.mMaxSize) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x004c, code lost:
    
        r6 = r4;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00e0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00fa A[Catch: all -> 0x01b3, TryCatch #0 {, blocks: (B:9:0x000c, B:11:0x0010, B:14:0x0018, B:15:0x001d, B:18:0x0021, B:22:0x002e, B:24:0x0032, B:26:0x005d, B:31:0x0096, B:38:0x00a8, B:41:0x00b1, B:46:0x00c5, B:48:0x00d0, B:57:0x00ea, B:59:0x00fa, B:63:0x0110, B:64:0x0105, B:67:0x0113, B:70:0x0133, B:72:0x0145, B:73:0x0179, B:75:0x0182, B:76:0x018f, B:78:0x0197, B:80:0x019e, B:85:0x0128, B:87:0x0036, B:89:0x0047, B:95:0x0053, B:100:0x005a, B:101:0x004e), top: B:8:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0145 A[Catch: all -> 0x01b3, TryCatch #0 {, blocks: (B:9:0x000c, B:11:0x0010, B:14:0x0018, B:15:0x001d, B:18:0x0021, B:22:0x002e, B:24:0x0032, B:26:0x005d, B:31:0x0096, B:38:0x00a8, B:41:0x00b1, B:46:0x00c5, B:48:0x00d0, B:57:0x00ea, B:59:0x00fa, B:63:0x0110, B:64:0x0105, B:67:0x0113, B:70:0x0133, B:72:0x0145, B:73:0x0179, B:75:0x0182, B:76:0x018f, B:78:0x0197, B:80:0x019e, B:85:0x0128, B:87:0x0036, B:89:0x0047, B:95:0x0053, B:100:0x005a, B:101:0x004e), top: B:8:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0182 A[Catch: all -> 0x01b3, TryCatch #0 {, blocks: (B:9:0x000c, B:11:0x0010, B:14:0x0018, B:15:0x001d, B:18:0x0021, B:22:0x002e, B:24:0x0032, B:26:0x005d, B:31:0x0096, B:38:0x00a8, B:41:0x00b1, B:46:0x00c5, B:48:0x00d0, B:57:0x00ea, B:59:0x00fa, B:63:0x0110, B:64:0x0105, B:67:0x0113, B:70:0x0133, B:72:0x0145, B:73:0x0179, B:75:0x0182, B:76:0x018f, B:78:0x0197, B:80:0x019e, B:85:0x0128, B:87:0x0036, B:89:0x0047, B:95:0x0053, B:100:0x005a, B:101:0x004e), top: B:8:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0128 A[Catch: all -> 0x01b3, TryCatch #0 {, blocks: (B:9:0x000c, B:11:0x0010, B:14:0x0018, B:15:0x001d, B:18:0x0021, B:22:0x002e, B:24:0x0032, B:26:0x005d, B:31:0x0096, B:38:0x00a8, B:41:0x00b1, B:46:0x00c5, B:48:0x00d0, B:57:0x00ea, B:59:0x00fa, B:63:0x0110, B:64:0x0105, B:67:0x0113, B:70:0x0133, B:72:0x0145, B:73:0x0179, B:75:0x0182, B:76:0x018f, B:78:0x0197, B:80:0x019e, B:85:0x0128, B:87:0x0036, B:89:0x0047, B:95:0x0053, B:100:0x005a, B:101:0x004e), top: B:8:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01a9 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized float getScale(android.graphics.drawable.Drawable r23, android.graphics.RectF r24) {
        /*
            Method dump skipped, instructions count: 438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: android.app.OplusIconNormalizer.getScale(android.graphics.drawable.Drawable, android.graphics.RectF):float");
    }

    protected static void convertToConvexArray(float[] xCoordinates, int direction, int topY, int bottomY) {
        int start;
        int total = xCoordinates.length;
        float[] angles = new float[total - 1];
        int last = -1;
        float lastAngle = Float.MAX_VALUE;
        for (int i = topY + 1; i <= bottomY; i++) {
            if (xCoordinates[i] > -1.0f) {
                if (lastAngle == Float.MAX_VALUE) {
                    start = topY;
                } else {
                    float currentAngle = (xCoordinates[i] - xCoordinates[last]) / (i - last);
                    int start2 = last;
                    if ((currentAngle - lastAngle) * direction >= 0.0f) {
                        start = start2;
                    } else {
                        start = start2;
                        while (start > topY) {
                            start--;
                            float currentAngle2 = (xCoordinates[i] - xCoordinates[start]) / (i - start);
                            if ((currentAngle2 - angles[start]) * direction >= 0.0f) {
                                break;
                            }
                        }
                    }
                }
                float lastAngle2 = (xCoordinates[i] - xCoordinates[start]) / (i - start);
                for (int j = start; j < i; j++) {
                    angles[j] = lastAngle2;
                    xCoordinates[j] = xCoordinates[start] + ((j - start) * lastAngle2);
                }
                last = i;
                lastAngle = lastAngle2;
            }
        }
    }

    public static int getNormalizedCircleSize(int size) {
        float area = size * size * MAX_CIRCLE_AREA_FACTOR;
        return (int) Math.round(Math.sqrt((4.0f * area) / 3.141592653589793d));
    }
}

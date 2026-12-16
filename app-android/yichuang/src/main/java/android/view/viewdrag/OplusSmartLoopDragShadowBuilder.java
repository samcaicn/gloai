package android.view.viewdrag;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import com.oplus.bluetooth.OplusBluetoothClass;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusSmartLoopDragShadowBuilder {
    private static final int DRAG_BORDER = 3;
    private static final int DRAG_HEIGHT = 68;
    private static final int DRAG_INRAD = 8;
    private static final int DRAG_LINEP = 4;
    private static final float DRAG_OUTRAD = 5.7f;
    private static final int DRAG_TEXTSIZE = 10;
    private static final int DRAG_WIDTH = 120;
    private static final float THRESHOLD = 0.5625f;
    protected static int DRAG_FILE_ICON_LEFT = 6;
    protected static int DRAG_FILE_ICON_TOP = 12;
    protected static int DRAG_FILE_ICON_SIZE = 36;
    protected static int DRAG_FILE_TITLE_LEFT = 6;
    protected static int DRAG_FILE_TITLE_TOP = 20;
    protected static int DRAG_FILE_TITLE_WIDTH = 66;
    protected static int DRAG_FILE_TITLE_HEIGHT = 28;
    protected static int DRAG_FILE_TEXT_HEIGHT = 14;
    protected static int sDdfaultHeight = -1;
    protected static int sDefaultSize = -1;
    protected static float sOutRadiusSize = -1.0f;
    protected static int sBorderSize = -1;
    protected static float sInRadiusSize = -1.0f;
    protected static float sTextSize = -1.0f;
    protected static float sLinePadding = -1.0f;
    protected static int sMaxLine = 4;
    protected static int sFileIconLeft = -1;
    protected static int sFileIconTop = -1;
    protected static int sFileIconSize = -1;
    protected static int sFileITileLeft = -1;
    protected static int sFileITileTop = -1;
    protected static int sFileITileWidth = -1;
    protected static int sFileITileHeight = -1;
    protected static int sFileTextHeight = -1;

    public static void init(Resources res) {
        sDefaultSize = (int) TypedValue.applyDimension(1, 120.0f, res.getDisplayMetrics());
        sDdfaultHeight = (int) TypedValue.applyDimension(1, 68.0f, res.getDisplayMetrics());
        sBorderSize = (int) TypedValue.applyDimension(1, 3.0f, res.getDisplayMetrics());
        sOutRadiusSize = TypedValue.applyDimension(1, 8.0f, res.getDisplayMetrics());
        sInRadiusSize = TypedValue.applyDimension(1, DRAG_OUTRAD, res.getDisplayMetrics());
        sTextSize = TypedValue.applyDimension(2, 10.0f, res.getDisplayMetrics());
        sLinePadding = TypedValue.applyDimension(2, 4.0f, res.getDisplayMetrics());
        sFileIconLeft = (int) TypedValue.applyDimension(2, DRAG_FILE_ICON_LEFT, res.getDisplayMetrics());
        sFileIconTop = (int) TypedValue.applyDimension(2, DRAG_FILE_ICON_TOP, res.getDisplayMetrics());
        sFileIconSize = (int) TypedValue.applyDimension(2, DRAG_FILE_ICON_SIZE, res.getDisplayMetrics());
        sFileITileLeft = (int) TypedValue.applyDimension(2, DRAG_FILE_TITLE_LEFT, res.getDisplayMetrics());
        sFileITileTop = (int) TypedValue.applyDimension(2, DRAG_FILE_TITLE_TOP, res.getDisplayMetrics());
        sFileITileWidth = (int) TypedValue.applyDimension(2, DRAG_FILE_TITLE_WIDTH, res.getDisplayMetrics());
        sFileITileHeight = (int) TypedValue.applyDimension(2, DRAG_FILE_TITLE_HEIGHT, res.getDisplayMetrics());
        sFileTextHeight = (int) TypedValue.applyDimension(2, DRAG_FILE_TEXT_HEIGHT, res.getDisplayMetrics());
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class SmartLoopDragBuilder extends View.DragShadowBuilder {
        Bitmap mNewBitmap;

        public SmartLoopDragBuilder(Bitmap bitmap) {
            float proportion;
            this.mNewBitmap = null;
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            if (width > height) {
                proportion = height / width;
            } else {
                float proportion2 = width;
                proportion = proportion2 / height;
            }
            if (proportion < OplusSmartLoopDragShadowBuilder.THRESHOLD) {
                if (height > width) {
                    int newHeight = (int) ((OplusSmartLoopDragShadowBuilder.sDefaultSize / OplusSmartLoopDragShadowBuilder.sDdfaultHeight) * width);
                    this.mNewBitmap = Bitmap.createBitmap(bitmap, 0, (height - newHeight) / 2, width, newHeight);
                } else {
                    int newWidth = (int) ((OplusSmartLoopDragShadowBuilder.sDefaultSize / OplusSmartLoopDragShadowBuilder.sDdfaultHeight) * height);
                    this.mNewBitmap = Bitmap.createBitmap(bitmap, (width - newWidth) / 2, 0, newWidth, height);
                }
            } else if (height > width) {
                this.mNewBitmap = Bitmap.createBitmap(bitmap, 0, (height - width) / 2, width, width);
            }
            if (this.mNewBitmap == null) {
                this.mNewBitmap = bitmap;
            }
        }

        @Override // android.view.View.DragShadowBuilder
        public void onProvideShadowMetrics(Point outShadowSize, Point outShadowTouchPoint) {
            int width;
            int height;
            int width2 = this.mNewBitmap.getWidth();
            int height2 = this.mNewBitmap.getHeight();
            if (width2 > height2) {
                width = (int) ((OplusSmartLoopDragShadowBuilder.sDdfaultHeight / height2) * width2);
                height = OplusSmartLoopDragShadowBuilder.sDdfaultHeight;
            } else if (height2 > width2) {
                height = (int) ((OplusSmartLoopDragShadowBuilder.sDdfaultHeight / width2) * height2);
                width = OplusSmartLoopDragShadowBuilder.sDdfaultHeight;
            } else {
                width = OplusSmartLoopDragShadowBuilder.sDdfaultHeight;
                height = OplusSmartLoopDragShadowBuilder.sDdfaultHeight;
            }
            outShadowSize.set(width, height);
            outShadowTouchPoint.set(outShadowSize.x / 2, outShadowSize.y / 2);
        }

        @Override // android.view.View.DragShadowBuilder
        public void onDrawShadow(Canvas canvas) {
            int radius = (int) OplusSmartLoopDragShadowBuilder.sOutRadiusSize;
            Path path = new Path();
            path.addRoundRect(new RectF(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight()), radius, radius, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(path);
            canvas.translate(OplusSmartLoopDragShadowBuilder.sBorderSize, OplusSmartLoopDragShadowBuilder.sBorderSize);
            canvas.drawColor(-1);
            double scale = canvas.getHeight() / OplusSmartLoopDragShadowBuilder.sDdfaultHeight;
            double scale2 = scale <= 1.0d ? scale : 1.0d;
            Bitmap reBitmap = zoomImg(this.mNewBitmap, canvas.getWidth() - ((int) ((OplusSmartLoopDragShadowBuilder.sBorderSize * 2) * scale2)), canvas.getHeight() - ((int) ((OplusSmartLoopDragShadowBuilder.sBorderSize * 2) * scale2)));
            Bitmap rBitmap = getRoundCornerBitmap(reBitmap, OplusSmartLoopDragShadowBuilder.sInRadiusSize);
            Paint paint = new Paint();
            canvas.save();
            canvas.drawBitmap(rBitmap, 0.0f, 0.0f, paint);
            canvas.restore();
            if (!reBitmap.isRecycled()) {
                reBitmap.recycle();
            }
            if (!rBitmap.isRecycled()) {
                rBitmap.recycle();
            }
            if (!this.mNewBitmap.isRecycled()) {
                this.mNewBitmap.recycle();
                this.mNewBitmap = null;
            }
        }

        private static Bitmap getRoundCornerBitmap(Bitmap source, float radius) {
            Bitmap dstBitmap = Bitmap.createBitmap(source.getWidth(), source.getHeight(), Bitmap.Config.ARGB_8888);
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            Rect dst = new Rect(0, 0, source.getWidth(), source.getHeight());
            RectF rectF = new RectF(dst);
            Canvas canvas = new Canvas(dstBitmap);
            canvas.drawARGB(0, 0, 0, 0);
            canvas.drawRoundRect(rectF, radius, radius, paint);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
            canvas.drawBitmap(source, (Rect) null, dst, paint);
            return dstBitmap;
        }

        public static Bitmap zoomImg(Bitmap bm, int newWidth, int newHeight) {
            int width = bm.getWidth();
            int height = bm.getHeight();
            float scaleWidth = newWidth / width;
            float scaleHeight = newHeight / height;
            Matrix matrix = new Matrix();
            matrix.postScale(scaleWidth, scaleHeight);
            Bitmap newbm = Bitmap.createBitmap(bm, 0, 0, width, height, matrix, true);
            return newbm;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class SmartLoopDragTextBuilder extends View.DragShadowBuilder {
        private String mText;

        public SmartLoopDragTextBuilder(String text) {
            this.mText = text;
        }

        @Override // android.view.View.DragShadowBuilder
        public void onProvideShadowMetrics(Point outShadowSize, Point outShadowTouchPoint) {
            outShadowSize.set(OplusSmartLoopDragShadowBuilder.sDefaultSize, OplusSmartLoopDragShadowBuilder.sDdfaultHeight);
            outShadowTouchPoint.set(outShadowSize.x / 2, outShadowSize.y / 2);
        }

        @Override // android.view.View.DragShadowBuilder
        public void onDrawShadow(Canvas canvas) {
            int radius = (int) OplusSmartLoopDragShadowBuilder.sOutRadiusSize;
            Typeface normalTypeface = Typeface.create("sans-serif-medium", 0);
            int pad = OplusSmartLoopDragShadowBuilder.sBorderSize;
            TextPaint tp = new TextPaint();
            tp.setColor(OplusBluetoothClass.Device.UNKNOWN);
            tp.setStyle(Paint.Style.FILL);
            tp.setTextSize(OplusSmartLoopDragShadowBuilder.sTextSize);
            tp.setTextAlign(Paint.Align.LEFT);
            tp.setTypeface(normalTypeface);
            String content = this.mText;
            StaticLayout layout = StaticLayout.Builder.obtain(content, 0, content.length(), tp, OplusSmartLoopDragShadowBuilder.sDefaultSize - (pad * 2)).setLineSpacing(OplusSmartLoopDragShadowBuilder.sLinePadding, 1.0f).build();
            int line = layout.getLineCount();
            if (line > OplusSmartLoopDragShadowBuilder.sMaxLine) {
                int index = layout.getLineEnd(OplusSmartLoopDragShadowBuilder.sMaxLine - 1);
                content = content.substring(0, index - 2) + "...";
            }
            StaticLayout myStaticLayout = StaticLayout.Builder.obtain(content, 0, content.length(), tp, OplusSmartLoopDragShadowBuilder.sDefaultSize - (pad * 2)).setLineSpacing(OplusSmartLoopDragShadowBuilder.sLinePadding, 1.0f).build();
            Path path = new Path();
            path.addRoundRect(new RectF(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight()), radius, radius, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(path);
            canvas.translate(pad * 2, pad);
            canvas.drawColor(-1);
            myStaticLayout.draw(canvas);
            canvas.restore();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class SmartLoopDragFileBuilder extends View.DragShadowBuilder {
        private Drawable mFileIcon;
        private String mFileName;
        private String mFileSize;

        public SmartLoopDragFileBuilder(String fileName, String fileSize, Drawable fileIcon) {
            this.mFileName = fileName;
            this.mFileSize = fileSize;
            this.mFileIcon = fileIcon;
        }

        @Override // android.view.View.DragShadowBuilder
        public void onProvideShadowMetrics(Point outShadowSize, Point outShadowTouchPoint) {
            outShadowSize.set(OplusSmartLoopDragShadowBuilder.sDefaultSize, OplusSmartLoopDragShadowBuilder.sDdfaultHeight);
            outShadowTouchPoint.set(outShadowSize.x, outShadowSize.y);
        }

        @Override // android.view.View.DragShadowBuilder
        public void onDrawShadow(Canvas canvas) {
            String nameContent1;
            String nameContent2;
            int radius = (int) OplusSmartLoopDragShadowBuilder.sOutRadiusSize;
            Typeface normalTypeface = Typeface.create("sans-serif-medium", 0);
            int pad = OplusSmartLoopDragShadowBuilder.sBorderSize;
            Drawable fileIcon = this.mFileIcon;
            fileIcon.getIntrinsicWidth();
            fileIcon.getIntrinsicHeight();
            int right = OplusSmartLoopDragShadowBuilder.sFileIconLeft + OplusSmartLoopDragShadowBuilder.sFileIconSize;
            int bottom = OplusSmartLoopDragShadowBuilder.sFileIconTop + OplusSmartLoopDragShadowBuilder.sFileIconSize;
            fileIcon.setBounds(OplusSmartLoopDragShadowBuilder.sFileIconLeft, OplusSmartLoopDragShadowBuilder.sFileIconTop, right, bottom);
            int textLeft = OplusSmartLoopDragShadowBuilder.sFileITileLeft + right;
            int sizeTop = OplusSmartLoopDragShadowBuilder.sFileITileTop + OplusSmartLoopDragShadowBuilder.sFileITileHeight;
            String nameContent = this.mFileName.toString().replaceAll("[\\t\\n\\r]", " ");
            TextPaint tp = new TextPaint();
            tp.setColor(-452984832);
            tp.setStyle(Paint.Style.FILL);
            tp.setTextSize(OplusSmartLoopDragShadowBuilder.sTextSize);
            tp.setTextAlign(Paint.Align.LEFT);
            tp.setTypeface(normalTypeface);
            int length = nameContent.length();
            int height = OplusSmartLoopDragShadowBuilder.sFileITileWidth - pad;
            StaticLayout layout = StaticLayout.Builder.obtain(nameContent, 0, length, tp, height).setLineSpacing(OplusSmartLoopDragShadowBuilder.sLinePadding, 1.0f).build();
            int line = layout.getLineCount();
            if (line <= 1) {
                nameContent1 = nameContent;
                nameContent2 = null;
            } else {
                int index = layout.getLineEnd(0);
                int index2 = layout.getLineEnd(1);
                String nameContent12 = nameContent.substring(0, index);
                String nameContent22 = line > 2 ? nameContent.substring(index, index2 - 2) + "..." : nameContent.substring(index, index2);
                nameContent1 = nameContent12;
                nameContent2 = nameContent22;
            }
            TextPaint tpsize = new TextPaint();
            tpsize.setColor(1711276032);
            tpsize.setStyle(Paint.Style.FILL);
            tpsize.setTextSize(OplusSmartLoopDragShadowBuilder.sTextSize);
            tpsize.setTextAlign(Paint.Align.LEFT);
            tpsize.setTypeface(normalTypeface);
            String ziseContent = this.mFileSize.toString().replaceAll("[\\t\\n\\r]", " ");
            Path path = new Path();
            path.addRoundRect(new RectF(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight()), radius, radius, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(path);
            canvas.translate(pad * 2, pad);
            canvas.drawColor(-1);
            canvas.drawText(nameContent1, textLeft, OplusSmartLoopDragShadowBuilder.sFileITileTop, tp);
            if (!TextUtils.isEmpty(nameContent2)) {
                canvas.drawText(nameContent2, textLeft, OplusSmartLoopDragShadowBuilder.sFileITileTop + OplusSmartLoopDragShadowBuilder.sFileTextHeight, tp);
            }
            canvas.drawText(ziseContent, textLeft, sizeTop, tpsize);
            fileIcon.draw(canvas);
            canvas.save();
            canvas.restore();
        }
    }
}

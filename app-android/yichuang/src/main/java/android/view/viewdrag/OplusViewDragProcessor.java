package android.view.viewdrag;

import android.app.OplusUxIconConstants;
import android.content.ClipData;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.viewdrag.OplusViewDragManager;
import android.view.viewdrag.OplusViewDragShadowBuilder;
import java.io.File;
import java.io.OutputStream;
import java.util.function.BiConsumer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusViewDragProcessor implements IOplusViewDragProcessor {
    private static final int ALPHA_8 = 1;
    private static final int ARGB_4444 = 4;
    private static final int ARGB_8888 = 5;
    private static final String BITMAP_DIR_NAME = "OplusDragAndDrop";
    private static final String[] BLACK_LIST_VIEW_NAME = {"AnimView"};
    private static final int HARDWARE = 7;
    private static final int LOWER_DEPTH_LIMIT = 5;
    private static final int RGBA_F16 = 6;
    private static final int RGB_565 = 3;
    private static final String TAG = "ViewDragProcessor";

    @Override // android.view.viewdrag.IOplusViewDragProcessor
    public boolean isSupport(View view, OplusViewDragManager.BaseDragConfig dragConfig) {
        boolean isSupported = ((view instanceof ViewGroup) || view.getClass().getSimpleName().equals("View") || getViewDepth(view) <= 5 || viewInBlackList(view) || isViewSuspicious(view) || isInvalidViewId(view) || (dragConfig.getDragType() & 16) == 0) ? false : true;
        Log.d(TAG, "For " + view + " isSupported " + isSupported);
        return isSupported;
    }

    @Override // android.view.viewdrag.IOplusViewDragProcessor
    public void processView(View v, MotionEvent ev, int bitmapConfig, float bitmapScale, BiConsumer<ClipData, View.DragShadowBuilder> dragTask) {
        Bitmap viewBitmap = getBitmapFromView(v, bitmapConfig, bitmapScale);
        ClipData data = getClipData(viewBitmap, v);
        int x = (int) ev.getX();
        int y = (int) ev.getY();
        int width = viewBitmap.getWidth();
        int height = viewBitmap.getHeight();
        int xOffset = (int) Math.min(width * 0.55f, (width * 0.5f) + 48);
        int yOffset = (int) Math.min(height * 1.1f, height + 48);
        dragTask.accept(data, new OplusViewDragShadowBuilder.Image(v).src(viewBitmap).scale(1).touch(x, y).layout(x - xOffset, y - yOffset, width, height));
        Log.d(TAG, "processView " + v);
    }

    protected ClipData getClipData(Bitmap bitmap, View view) {
        OutputStream outputStream = null;
        try {
            try {
                Context context = view.getContext();
                ContentResolver resolver = context.getContentResolver();
                String bitmapStringName = buildBitmapNameStr(view);
                Uri insertedUriFromMediaStore = getMediaStoreUri(view, bitmapStringName);
                outputStream = resolver.openOutputStream(insertedUriFromMediaStore);
                bitmap.compress(Bitmap.CompressFormat.PNG, 0, outputStream);
                ClipData dragData = ClipData.newUri(resolver, "Image", insertedUriFromMediaStore);
                String bitmapDirStr = "/sdcard" + File.separator + buildBitmapDirStr();
                makeNoMediaFile(bitmapDirStr);
                ClipData.Item bitmapPathItem = new ClipData.Item(bitmapDirStr + File.separator + bitmapStringName);
                dragData.addItem(bitmapPathItem);
                return dragData;
            } catch (Exception e) {
                Log.e(TAG, "Failed to getBitmapFromView, errorMsg = " + e.getMessage());
                if (outputStream != null) {
                    try {
                        outputStream.flush();
                        outputStream.close();
                        return null;
                    } catch (Exception e2) {
                        Log.e(TAG, "Failed to close outputStream, errorMsg = " + e2.getMessage());
                        return null;
                    }
                }
                return null;
            }
        } finally {
            if (outputStream != null) {
                try {
                    outputStream.flush();
                    outputStream.close();
                } catch (Exception e3) {
                    Log.e(TAG, "Failed to close outputStream, errorMsg = " + e3.getMessage());
                }
            }
        }
    }

    private Uri getMediaStoreUri(View view, String bitmapNameStr) {
        try {
            Context context = view.getContext();
            Uri mediaUri = MediaStore.Files.getContentUri("external");
            ContentValues contentValues = new ContentValues();
            contentValues.put("relative_path", buildBitmapDirStr());
            contentValues.put("_display_name", bitmapNameStr);
            contentValues.put("title", BITMAP_DIR_NAME);
            Uri insertedUri = context.getContentResolver().insert(mediaUri, contentValues);
            return insertedUri;
        } catch (Exception e) {
            Log.e(TAG, "Failed to getMediaStoreUri, errorMsg = " + e.getMessage());
            return null;
        }
    }

    private String buildBitmapNameStr(View view) {
        Context context = view.getContext();
        StringBuilder stringBuilder = new StringBuilder();
        String packageNameStr = context.getPackageName();
        String viewNameStr = view.getClass().getSimpleName();
        CharSequence timeStr = DateFormat.format("yyyy-MM-dd_HH_mm_ss", System.currentTimeMillis());
        String bitmapNameStr = stringBuilder.append(OplusViewDragManager.FEATURE_NAME).append("_").append(packageNameStr).append("_").append(viewNameStr).append("_").append(timeStr).append(OplusUxIconConstants.IconLoader.PNG_REG).toString();
        return bitmapNameStr;
    }

    private String buildBitmapDirStr() {
        return Environment.DIRECTORY_DOWNLOADS + File.separator + BITMAP_DIR_NAME;
    }

    private void makeNoMediaFile(String dirPath) {
        try {
            File noMediaFile = new File(dirPath + File.separator + ".nomedia");
            if (!noMediaFile.exists()) {
                noMediaFile.mkdirs();
                noMediaFile.createNewFile();
                Log.d(TAG, "makeNoMediaFile success");
            }
        } catch (Exception e) {
            Log.d(TAG, "Failed to makeNoMediaFile " + e.getMessage());
        }
    }

    private Bitmap getBitmapFromView(View view, int bitmapConfig, float bitmapScale) {
        try {
            Log.d(TAG, "getBitmapFromView " + view + " bitmapConfig=" + bitmapConfig + " bitmapScale=" + bitmapScale);
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            switch (bitmapConfig) {
                case 1:
                    config = Bitmap.Config.ALPHA_8;
                    break;
                case 3:
                    config = Bitmap.Config.RGB_565;
                    break;
                case 4:
                    config = Bitmap.Config.ARGB_4444;
                    break;
                case 5:
                    config = Bitmap.Config.ARGB_8888;
                    break;
                case 6:
                    config = Bitmap.Config.RGBA_F16;
                    break;
                case 7:
                    config = Bitmap.Config.HARDWARE;
                    break;
            }
            Bitmap bitmap = Bitmap.createBitmap((int) (view.getWidth() * bitmapScale), (int) (view.getHeight() * bitmapScale), config);
            Canvas canvas = new Canvas(bitmap);
            view.draw(canvas);
            return bitmap;
        } catch (Exception e) {
            Log.e(TAG, "Failed to getBitmapFromView, errorMsg = " + e.getMessage());
            return null;
        }
    }

    private int getViewDepth(View view) {
        int depth = 1;
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            depth++;
        }
        Log.d(TAG, "For " + view + " depth is " + depth);
        return depth;
    }

    private boolean viewInBlackList(View view) {
        String className = view.getClass().getSimpleName();
        for (String blackListName : BLACK_LIST_VIEW_NAME) {
            if (className.endsWith(blackListName)) {
                return true;
            }
        }
        return false;
    }

    private boolean isViewSuspicious(View view) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean isInvalidViewId(View view) {
        if (view == null || view.getContext() == null) {
            return false;
        }
        String packageName = view.getContext().getPackageName();
        return isWechatThumbnail(packageName, view) || isSsAndroidThumbnail(packageName, view) || isGifMakerThumbnail(packageName, view) || isTaobaoThumbnail(packageName, view) || isJingDongThumbnail(packageName, view) || isXhsThumbnail(packageName, view) || isWeworkThumbnail(packageName, view) || isWeiboThumbnail(packageName, view) || isZhihuInvalidId(packageName, view) || isBiliBiliInvalidId(packageName, view);
    }

    private boolean isWechatThumbnail(String packageName, View view) {
        if (!"com.tencent.mm".equals(packageName) || !view.getClass().getSimpleName().equals("ImageView") || !TextUtils.isEmpty(view.getViewWrapper().getContentDescription())) {
            return false;
        }
        Log.d(TAG, "For " + view.getClass().getSimpleName() + " is a thumbnail");
        return true;
    }

    private boolean isSsAndroidThumbnail(String packageName, View view) {
        if (!"com.ss.android.ugc.aweme".equals(packageName) && !"com.ss.android.ugc.aweme.lite".equals(packageName)) {
            return false;
        }
        try {
            String selfEntryName = view.getContext().getResources().getResourceEntryName(view.getId());
            if ("q-s".equals(selfEntryName) || "q-x".equals(selfEntryName) || "jpy".equals(selfEntryName) || "jv1".equals(selfEntryName)) {
                return false;
            }
            Log.d(TAG, "For " + view.getClass().getSimpleName() + " is a thumbnail");
            return true;
        } catch (Exception e) {
            Log.e(TAG, "isTaobaoThumbnail " + e.getMessage());
            return true;
        }
    }

    private boolean isGifMakerThumbnail(String packageName, View view) {
        if (!"com.smile.gifmaker".equals(packageName) && !"com.kuaishou.nebula".equals(packageName)) {
            return false;
        }
        try {
            ViewGroup viewGroup = (ViewGroup) view.getParent().getParent();
            String entryName = view.getContext().getResources().getResourceEntryName(viewGroup.getId());
            boolean parentIsImageRoot = "image_root_view".equals(entryName);
            String selfEntryName = view.getContext().getResources().getResourceEntryName(view.getId());
            boolean selfIsImage = "image_view".equals(selfEntryName);
            return (parentIsImageRoot || selfIsImage) ? false : true;
        } catch (Exception e) {
            Log.e(TAG, "isGifMakerThumbnail " + e.getMessage());
            return true;
        }
    }

    private boolean isTaobaoThumbnail(String packageName, View view) {
        String entryName;
        if (!"com.taobao.taobao".equals(packageName)) {
            return false;
        }
        try {
            entryName = view.getContext().getResources().getResourceEntryName(view.getId());
        } catch (Exception e) {
            Log.e(TAG, "isTaobaoThumbnail " + e.getMessage());
        }
        return "iv_video_img".equals(entryName);
    }

    private boolean isJingDongThumbnail(String packageName, View view) {
        if (!"com.jingdong.app.mall".equals(packageName)) {
            return false;
        }
        try {
            String entryName = view.getContext().getResources().getResourceEntryName(view.getId());
            if (!"da".equals(entryName)) {
                if (!view.getClass().getSimpleName().equals("SimpleTouchImageView")) {
                    return true;
                }
            }
        } catch (Exception e) {
            Log.e(TAG, "isJingDongThumbnail " + e.getMessage());
        }
        return false;
    }

    private boolean isXhsThumbnail(String packageName, View view) {
        String entryName;
        if (!"com.xingin.xhs".equals(packageName)) {
            return false;
        }
        try {
            entryName = view.getContext().getResources().getResourceEntryName(view.getId());
        } catch (Exception e) {
            Log.e(TAG, "isXhsThumbnail " + e.getMessage());
        }
        if ("kdd".equals(entryName) || "jzf".equals(entryName) || "bo4".equals(entryName) || "bo6".equals(entryName) || "k14".equals(entryName)) {
            return true;
        }
        return "kl4".equals(entryName);
    }

    private boolean isWeworkThumbnail(String packageName, View view) {
        String parentName;
        if (!"com.tencent.wework".equals(packageName)) {
            return false;
        }
        try {
            parentName = view.getParent().getClass().getSimpleName();
        } catch (Exception e) {
            Log.e(TAG, "isWeworkThumbnail " + e.getMessage());
        }
        return "MessageListVideoContentView".equals(parentName);
    }

    private boolean isWeiboThumbnail(String packageName, View view) {
        String entryName;
        if (!"com.sina.weibo".equals(packageName)) {
            return false;
        }
        try {
            entryName = view.getContext().getResources().getResourceEntryName(view.getId());
        } catch (Exception e) {
            Log.e(TAG, "isWeiboThumbnail " + e.getMessage());
        }
        if ("preview_pic_iv".equals(entryName) || "ivAnimCover".equals(entryName) || "share_button".equals(entryName) || "ivButton".equals(entryName) || "iv_share_icon".equals(entryName) || "iv_comment_icon".equals(entryName)) {
            return true;
        }
        return "iv_like_icon".equals(entryName);
    }

    private boolean isZhihuInvalidId(String packageName, View view) {
        String entryName;
        if (!"com.zhihu.android".equals(packageName)) {
            return false;
        }
        try {
            entryName = view.getContext().getResources().getResourceEntryName(view.getId());
        } catch (Exception e) {
            Log.e(TAG, "isZhihuInvalidId " + e.getMessage());
        }
        if ("emoji_item".equals(entryName) || "sticker".equals(entryName)) {
            return true;
        }
        return "icon".equals(entryName);
    }

    private boolean isBiliBiliInvalidId(String packageName, View view) {
        String entryName;
        if (!"tv.danmaku.bili".equals(packageName)) {
            return false;
        }
        try {
            entryName = view.getContext().getResources().getResourceEntryName(view.getId());
        } catch (Exception e) {
            Log.e(TAG, "isBiliBiliInvalidId " + e.getMessage());
        }
        if ("opus_author_avatar".equals(entryName)) {
            return true;
        }
        return "emoticon_icon".equals(entryName);
    }
}

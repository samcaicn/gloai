package com.airbnb.lottie.manager;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import com.airbnb.lottie.ImageAssetDelegate;
import com.airbnb.lottie.L;
import com.airbnb.lottie.LottieImageAsset;
import com.airbnb.lottie.LottieManager;
import com.airbnb.lottie.opt.OptConfig;
import com.airbnb.lottie.utils.Utils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class ImageAssetManager {
    private static final Object bitmapHashLock = new Object();
    private final Context context;
    private ImageAssetDelegate delegate;
    private boolean disableRecycleBitmaps;
    private final Map<String, LottieImageAsset> imageAssets;
    private String imagesFolder;

    public ImageAssetManager(Drawable.Callback callback, String str, ImageAssetDelegate imageAssetDelegate, Map<String, LottieImageAsset> map, boolean z) {
        Drawable.Callback callback2 = (Drawable.Callback) ZeusTransformUtils.wrapperContextForParams(callback, Drawable.Callback.class, "com.byted.broadcast.lite");
        ImageAssetDelegate imageAssetDelegate2 = (ImageAssetDelegate) ZeusTransformUtils.wrapperContextForParams(imageAssetDelegate, ImageAssetDelegate.class, "com.byted.broadcast.lite");
        Map<String, LottieImageAsset> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        this.disableRecycleBitmaps = false;
        this.imagesFolder = str;
        this.disableRecycleBitmaps = z;
        if (!TextUtils.isEmpty(str)) {
            if (this.imagesFolder.charAt(r4.length() - 1) != '/') {
                this.imagesFolder += '/';
            }
        }
        if (!ZeusTransformUtils.instanceOf(callback2, View.class)) {
            Log.w(L.TAG, "LottieDrawable must be inside of a view for images to work.");
            this.imageAssets = new HashMap();
            this.context = ZeusTransformUtils.wrapperContext((Object) null, "com.byted.broadcast.lite");
        } else {
            this.context = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((View) ZeusTransformUtils.preCheckCast(callback2, View.class, "com.byted.broadcast.lite")).getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
            this.imageAssets = map2;
            setDelegate(imageAssetDelegate2);
        }
    }

    public void setDelegate(ImageAssetDelegate imageAssetDelegate) {
        this.delegate = (ImageAssetDelegate) ZeusTransformUtils.wrapperContextForParams(imageAssetDelegate, ImageAssetDelegate.class, "com.byted.broadcast.lite");
    }

    public Bitmap updateBitmap(String str, Bitmap bitmap) {
        if (bitmap == null) {
            LottieImageAsset lottieImageAsset = (LottieImageAsset) ZeusTransformUtils.preCheckCast(this.imageAssets.get(str), LottieImageAsset.class, "com.byted.broadcast.lite");
            Bitmap bitmap2 = lottieImageAsset.getBitmap();
            lottieImageAsset.setBitmap(null);
            return bitmap2;
        }
        if (OptConfig.AB.optSwitch) {
            Bitmap bitmap3 = ((LottieImageAsset) ZeusTransformUtils.preCheckCast(this.imageAssets.get(str), LottieImageAsset.class, "com.byted.broadcast.lite")).getBitmap();
            putBitmap(str, bitmap);
            return bitmap3;
        }
        return putBitmap(str, bitmap);
    }

    public Bitmap bitmapForId(String str) {
        Bitmap decodeStream;
        LottieImageAsset lottieImageAsset = (LottieImageAsset) ZeusTransformUtils.preCheckCast(this.imageAssets.get(str), LottieImageAsset.class, "com.byted.broadcast.lite");
        if (lottieImageAsset == null) {
            return null;
        }
        Bitmap bitmap = lottieImageAsset.getBitmap();
        if (bitmap != null) {
            return bitmap;
        }
        lottieImageAsset.bitmapHasBeenOptMemory = false;
        lottieImageAsset.canDownSampleBitmap = false;
        if (OptConfig.AB.optSwitch && OptConfig.AB.optMemory && OptConfig.Settings.isLowPixelsDevice()) {
            int width = lottieImageAsset.getWidth();
            int height = lottieImageAsset.getHeight();
            if (width >= 32 && height >= 32) {
                lottieImageAsset.canDownSampleBitmap = true;
            }
        }
        ImageAssetDelegate imageAssetDelegate = this.delegate;
        if (imageAssetDelegate != null) {
            Bitmap fetchBitmap = imageAssetDelegate.fetchBitmap(lottieImageAsset);
            if (fetchBitmap != null) {
                putBitmap(str, fetchBitmap);
            }
            return fetchBitmap;
        }
        String fileName = lottieImageAsset.getFileName();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = 160;
        if (fileName.startsWith("data:") && fileName.indexOf("base64,") > 0) {
            try {
                byte[] decode = Base64.decode(fileName.substring(fileName.indexOf(44) + 1), 0);
                return putBitmap(str, BitmapFactory.decodeByteArray(decode, 0, decode.length, options));
            } catch (IllegalArgumentException e) {
                Log.w(L.TAG, "data URL did not have correct base64 format.", e);
                return null;
            }
        }
        try {
            if (TextUtils.isEmpty(this.imagesFolder)) {
                LottieManager.getInstance().reportError(new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder"), "fileName=" + fileName + " id=" + str);
                return null;
            }
            Context context = this.context;
            if (context == null) {
                LottieManager.getInstance().reportError(new IllegalStateException("context is null!"), "fileName=" + fileName + " id=" + str);
                return null;
            }
            InputStream open = context.getAssets().open(this.imagesFolder + fileName);
            if (OptConfig.AB.optSwitch) {
                if (lottieImageAsset.canDownSampleBitmap) {
                    options.inSampleSize = 2;
                }
                try {
                    decodeStream = Utils.resizeBitmapIfNeeded(BitmapFactory.decodeStream(open, null, options), lottieImageAsset.getWidth(), lottieImageAsset.getHeight(), lottieImageAsset);
                } catch (IllegalArgumentException e2) {
                    Log.e(L.TAG, "Unable to decode image " + str + " error: ", e2);
                    if (OptConfig.DEBUG) {
                        throw e2;
                    }
                    return null;
                } catch (OutOfMemoryError e3) {
                    Log.e(L.TAG, "Unable to decode image " + str + " OOM: ", e3);
                    if (OptConfig.DEBUG) {
                        throw e3;
                    }
                    return null;
                }
            } else {
                decodeStream = BitmapFactory.decodeStream(open, null, options);
            }
            return putBitmap(str, decodeStream);
        } catch (IOException e4) {
            Log.w(L.TAG, "Unable to open asset.", e4);
            return null;
        }
    }

    public void recycleBitmaps() {
        if (this.disableRecycleBitmaps) {
            return;
        }
        try {
            synchronized (bitmapHashLock) {
                Iterator<Map.Entry<String, LottieImageAsset>> it = this.imageAssets.entrySet().iterator();
                while (it.hasNext()) {
                    LottieImageAsset lottieImageAsset = (LottieImageAsset) ZeusTransformUtils.preCheckCast(((Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite")).getValue(), LottieImageAsset.class, "com.byted.broadcast.lite");
                    Bitmap bitmap = lottieImageAsset.getBitmap();
                    if (bitmap != null) {
                        bitmap.recycle();
                        lottieImageAsset.setBitmap(null);
                    }
                }
            }
        } catch (Throwable th) {
            Log.e(L.TAG, "recycleBitmaps error.", th);
        }
    }

    public void recycleBitmapsAsync() {
        if (this.disableRecycleBitmaps) {
            return;
        }
        try {
            synchronized (bitmapHashLock) {
                Iterator<Map.Entry<String, LottieImageAsset>> it = this.imageAssets.entrySet().iterator();
                while (it.hasNext()) {
                    LottieImageAsset lottieImageAsset = (LottieImageAsset) ZeusTransformUtils.preCheckCast(((Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite")).getValue(), LottieImageAsset.class, "com.byted.broadcast.lite");
                    if (lottieImageAsset.getBitmap() != null) {
                        lottieImageAsset.setBitmap(null);
                    }
                }
            }
        } catch (Throwable th) {
            Log.e(L.TAG, "recycleBitmaps error.", th);
        }
    }

    public boolean hasSameContext(Context context) {
        Context context2;
        Context context3 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        return (context3 == null && this.context == null) || ((context2 = this.context) != null && context2.equals(context3));
    }

    private Bitmap putBitmap(String str, Bitmap bitmap) {
        synchronized (bitmapHashLock) {
            ((LottieImageAsset) ZeusTransformUtils.preCheckCast(this.imageAssets.get(str), LottieImageAsset.class, "com.byted.broadcast.lite")).setBitmap(bitmap);
        }
        return bitmap;
    }
}

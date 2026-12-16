package com.airbnb.lottie.cache;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.util.DisplayMetrics;
import android.util.Log;
import com.airbnb.lottie.L;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.opt.OptConfig;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LBitmapFactory.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u000bR \u0010\u0003\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/airbnb/lottie/cache/LBitmapFactory;", "", "()V", "readyQueue", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Ljava/util/concurrent/LinkedBlockingQueue;", "Landroid/graphics/Bitmap;", "draw", "", "lottieDrawable", "Lcom/airbnb/lottie/LottieDrawable;", "metrics", "Landroid/util/DisplayMetrics;", "first", "recycle", "", "lottie_release"}, k = 1, mv = {1, 1, 15})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LBitmapFactory {
    public static final LBitmapFactory INSTANCE = new LBitmapFactory();
    private static final ConcurrentHashMap<Integer, LinkedBlockingQueue<Bitmap>> readyQueue = new ConcurrentHashMap<>();

    private LBitmapFactory() {
    }

    public final Bitmap first(LottieDrawable lottieDrawable) {
        Bitmap bitmap;
        l.d(lottieDrawable, "lottieDrawable");
        LinkedBlockingQueue linkedBlockingQueue = (LinkedBlockingQueue) ZeusTransformUtils.preCheckCast(readyQueue.get(Integer.valueOf(lottieDrawable.hashCode())), LinkedBlockingQueue.class, "com.byted.broadcast.lite");
        if (linkedBlockingQueue == null) {
            return null;
        }
        synchronized (linkedBlockingQueue) {
            bitmap = (Bitmap) ZeusTransformUtils.preCheckCast(linkedBlockingQueue.poll(), Bitmap.class, "com.byted.broadcast.lite");
        }
        return bitmap;
    }

    public final void recycle(LottieDrawable lottieDrawable) {
        l.d(lottieDrawable, "lottieDrawable");
        readyQueue.remove(Integer.valueOf(lottieDrawable.hashCode()));
    }

    public final boolean draw(LottieDrawable lottieDrawable, DisplayMetrics metrics) {
        l.d(lottieDrawable, "lottieDrawable");
        l.d(metrics, "metrics");
        Bitmap acquire = LBitmapCache.INSTANCE.acquire(lottieDrawable, Bitmap.Config.ARGB_8888, metrics);
        int hashCode = lottieDrawable.hashCode();
        ConcurrentHashMap<Integer, LinkedBlockingQueue<Bitmap>> concurrentHashMap = readyQueue;
        if (concurrentHashMap.get(Integer.valueOf(hashCode)) == null) {
            ((Map) ZeusTransformUtils.preCheckCast(concurrentHashMap, Map.class, "com.byted.broadcast.lite")).put(Integer.valueOf(hashCode), new LinkedBlockingQueue());
        }
        if (acquire == null) {
            return false;
        }
        LottieAnimationView host = lottieDrawable.getHost();
        if (host != null) {
            try {
                Canvas canvas = new Canvas(acquire);
                canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                if (host.getBackground() != null) {
                    host.getBackground().setBounds(0, 0, acquire.getWidth(), acquire.getHeight());
                    if ((host.getScrollX() | host.getScrollY()) == 0) {
                        host.getBackground().draw(canvas);
                    } else {
                        canvas.translate(host.getScrollX(), host.getScrollY());
                        host.getBackground().draw(canvas);
                        canvas.translate(-host.getScrollX(), -host.getScrollY());
                    }
                }
                if (host.getImageMatrix() == null && host.getPaddingTop() == 0 && host.getPaddingLeft() == 0) {
                    lottieDrawable.drawNewVersion(canvas);
                } else {
                    int saveCount = canvas.getSaveCount();
                    canvas.save();
                    if (host.getCropToPadding()) {
                        canvas.clipRect(host.getScrollX() + host.getPaddingLeft(), host.getScrollY() + host.getPaddingTop(), ((host.getScrollX() + host.getRight()) - host.getLeft()) - host.getPaddingRight(), ((host.getScrollY() + host.getBottom()) - host.getTop()) - host.getPaddingBottom());
                    }
                    canvas.translate(host.getPaddingLeft(), host.getPaddingTop());
                    if (host.getImageMatrix() != null) {
                        canvas.concat(host.getImageMatrix());
                    }
                    lottieDrawable.drawNewVersion(canvas);
                    canvas.restoreToCount(saveCount);
                }
                LinkedBlockingQueue linkedBlockingQueue = (LinkedBlockingQueue) ZeusTransformUtils.preCheckCast(concurrentHashMap.get(Integer.valueOf(hashCode)), LinkedBlockingQueue.class, "com.byted.broadcast.lite");
                if (linkedBlockingQueue != null) {
                    synchronized (linkedBlockingQueue) {
                        linkedBlockingQueue.add(acquire);
                    }
                }
            } catch (Exception e) {
                if (OptConfig.DEBUG) {
                    Log.e(L.TAG, "LBitmapFactory draw error", (Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, "com.byted.broadcast.lite"));
                }
            }
        }
        OptConfig.traceAsyncDrawBitmap(lottieDrawable);
        return true;
    }
}

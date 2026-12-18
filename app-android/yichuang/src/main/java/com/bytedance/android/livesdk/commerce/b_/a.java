package com.bytedance.android.livesdk.commerce.b_;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.airbnb.lottie.ImageAssetDelegate;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieImageAsset;
import com.airbnb.lottie.OnCompositionLoadedListener;
import com.bytedance.android.livesdk.livebuild.c;
import com.bytedance.android.livesdk.t.b;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import org.json.JSONObject;

/* compiled from: LiveCouponLottieHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {
    public Map<String, LottieComposition> a = new WeakHashMap();

    public void a(final b bVar, final LottieAnimationView lottieAnimationView, final boolean z) {
        if (bVar == null || bVar.b == null || bVar.c == null || lottieAnimationView == null) {
            return;
        }
        UIUtils.setViewVisibility(lottieAnimationView, 0);
        lottieAnimationView.cancelAnimation();
        lottieAnimationView.setProgress(0.0f);
        a(lottieAnimationView, bVar.e);
        LottieComposition lottieComposition = (LottieComposition) ZeusTransformUtils.preCheckCast(this.a.get(bVar.b), LottieComposition.class, "com.byted.broadcast.lite");
        try {
            if (lottieComposition == null) {
                ((c) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.livebuild.a.a(c.class), c.class, "com.byted.broadcast.lite")).a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(lottieAnimationView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), bVar.d, new OnCompositionLoadedListener() { // from class: com.bytedance.android.livesdk.commerce.b_.a.1
                    public void onCompositionLoaded(LottieComposition lottieComposition2) {
                        if (lottieComposition2 == null) {
                            return;
                        }
                        try {
                            a.this.a.put(bVar.b, lottieComposition2);
                            lottieAnimationView.setComposition(lottieComposition2);
                            if (z) {
                                lottieAnimationView.playAnimation();
                            }
                        } catch (Exception unused) {
                        }
                    }
                });
            } else {
                lottieAnimationView.setComposition(lottieComposition);
                if (z) {
                    lottieAnimationView.playAnimation();
                }
            }
        } catch (Exception unused) {
        }
    }

    public void a(JSONObject jSONObject, final LottieAnimationView lottieAnimationView) {
        if (jSONObject == null || lottieAnimationView == null) {
            return;
        }
        UIUtils.setViewVisibility(lottieAnimationView, 0);
        lottieAnimationView.cancelAnimation();
        lottieAnimationView.setProgress(0.0f);
        try {
            ((c) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.livebuild.a.a(c.class), c.class, "com.byted.broadcast.lite")).a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(lottieAnimationView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), jSONObject, new OnCompositionLoadedListener() { // from class: com.bytedance.android.livesdk.commerce.b_.-$$Lambda$a$qZGhBoMLlMzVL7vLRycmmKSlw8M
                public final void onCompositionLoaded(LottieComposition lottieComposition) {
                    a.a(lottieAnimationView, lottieComposition);
                }
            });
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(LottieAnimationView lottieAnimationView, LottieComposition lottieComposition) {
        if (lottieComposition == null) {
            return;
        }
        try {
            lottieAnimationView.setComposition(lottieComposition);
            lottieAnimationView.loop(true);
            lottieAnimationView.playAnimation();
        } catch (Exception unused) {
        }
    }

    public void a(LottieAnimationView lottieAnimationView, final HashMap<String, Bitmap> hashMap) {
        if (lottieAnimationView == null || hashMap == null) {
            return;
        }
        lottieAnimationView.setImageAssetDelegate(new ImageAssetDelegate() { // from class: com.bytedance.android.livesdk.commerce.b_.a.2
            public Bitmap fetchBitmap(LottieImageAsset lottieImageAsset) {
                Bitmap bitmap;
                if (lottieImageAsset == null) {
                    return null;
                }
                String fileName = lottieImageAsset.getFileName();
                if (TextUtils.isEmpty(fileName) || !hashMap.containsKey(fileName) || (bitmap = (Bitmap) ZeusTransformUtils.preCheckCast(hashMap.get(fileName), Bitmap.class, "com.byted.broadcast.lite")) == null || bitmap.isRecycled()) {
                    return null;
                }
                return bitmap;
            }
        });
    }
}

package com.bytedance.android.livesdk.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.byted.broadcast.lite.R;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.WeakHashMap;

/* compiled from: LocalImageUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class av {
    public static final int a = ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_admin, "drawable", "ttlive_ic_admin");
    public static final int b = ZeusTransformUtils.mapRes(R.drawable.ttlive_user_special_icon, "drawable", "ttlive_user_special_icon");
    private static WeakHashMap<Integer, Bitmap> c = new WeakHashMap<>();

    public static Bitmap a(Context context, int i, int i2, int i3, boolean z) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Bitmap bitmap = (Bitmap) ZeusTransformUtils.preCheckCast(c.get(Integer.valueOf(i)), Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (bitmap != null && !bitmap.isRecycled()) {
            return bitmap;
        }
        Bitmap decodeResource = BitmapFactory.decodeResource(ZeusTransformUtils.getResources(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i);
        if (decodeResource == null) {
            return null;
        }
        if (i2 <= 0 && z) {
            i2 = decodeResource.getWidth();
        }
        if (i3 <= 0 && z) {
            i3 = decodeResource.getHeight();
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(decodeResource, i2, i3, false);
        if (createScaledBitmap == null) {
            return null;
        }
        c.put(Integer.valueOf(i), createScaledBitmap);
        return createScaledBitmap;
    }
}

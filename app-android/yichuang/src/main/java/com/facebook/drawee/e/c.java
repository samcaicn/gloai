package com.facebook.drawee.e;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.drawee.d.q;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.annotation.Nullable;

/* compiled from: GenericDraweeHierarchyInflater.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c {
    public static b a(Context context, @Nullable AttributeSet attributeSet) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        AttributeSet attributeSet2 = (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a("GenericDraweeHierarchyBuilder#inflateBuilder");
        }
        b a = a(new b(ZeusTransformUtils.getResources(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), context2, attributeSet2);
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a();
        }
        return a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x02f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.facebook.drawee.e.b a(com.facebook.drawee.e.b r20, android.content.Context r21, @javax.annotation.Nullable android.util.AttributeSet r22) {
        /*
            Method dump skipped, instructions count: 835
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.drawee.e.c.a(com.facebook.drawee.e.b, android.content.Context, android.util.AttributeSet):com.facebook.drawee.e.b");
    }

    private static e a(b bVar) {
        if (bVar.q() == null) {
            bVar.a(new e());
        }
        return bVar.q();
    }

    @Nullable
    private static Drawable a(Context context, TypedArray typedArray, int i) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int resourceId = typedArray.getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        return ZeusTransformUtils.getResources(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDrawable(resourceId);
    }

    @Nullable
    private static q.b a(TypedArray typedArray, int i) {
        switch (typedArray.getInt(i, -2)) {
            case -1:
                return null;
            case 0:
                return q.b.a;
            case 1:
                return q.b.b;
            case 2:
                return q.b.c;
            case 3:
                return q.b.d;
            case 4:
                return q.b.e;
            case 5:
                return q.b.f;
            case 6:
                return q.b.g;
            case 7:
                return q.b.h;
            case 8:
                return q.b.i;
            default:
                throw new RuntimeException("XML attribute not specified!");
        }
    }
}

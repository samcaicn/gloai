package com.ss.avframework.livestreamv2.h;

import android.content.Context;
import android.util.AndroidRuntimeException;
import android.view.SurfaceView;
import android.view.View;
import com.ss.avframework.livestreamv2.l;
import com.ss.avframework.utils.AVLog;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: RenderViewFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class c {
    public static l a(long j, View view, Context context, a aVar) {
        return a(j, view, (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), aVar, false);
    }

    public static l a(long j, View view, Context context, a aVar, boolean z) {
        l lVar;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if ((256 & j) != 0) {
            try {
                lVar = (l) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.forName("com.ss.avframework.livestreamv2.render.MixerRenderViewForLiveV2Device", "com.byted.broadcast.lite").getConstructor(View.class, Context.class, a.class).newInstance(view, context2, aVar), l.class, "com.byted.broadcast.lite");
            } catch (Exception e2) {
                AVLog.a("RenderViewFactory", "Not found MixerRenderViewForLiveV2Device", e2);
            }
        } else if (j == 1) {
            try {
                if (aVar != null) {
                    lVar = (l) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.forName("com.ss.avframework.livestreamv2.render.MixerRenderViewWithoutCallback", "com.byted.broadcast.lite").getConstructor(View.class, a.class).newInstance(view, aVar), l.class, "com.byted.broadcast.lite");
                } else {
                    lVar = (l) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.forName("com.ss.avframework.livestreamv2.render.RenderViewWithoutCallback", "com.byted.broadcast.lite").getConstructor(View.class).newInstance(view), l.class, "com.byted.broadcast.lite");
                }
            } catch (Exception e3) {
                AVLog.a("RenderViewFactory", "Not found MixerRenderViewWithoutCallback", e3);
            }
        } else {
            if ((16 & j) != 0 || (32 & j) != 0 || (64 & j) != 0 || (j & 128) != 0) {
                if (ZeusTransformUtils.instanceOf(view, SurfaceView.class)) {
                    try {
                        lVar = (l) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.forName("com.ss.avframework.livestreamv2.render.CanvasRenderView", "com.byted.broadcast.lite").getConstructor(SurfaceView.class).newInstance(view), l.class, "com.byted.broadcast.lite");
                    } catch (Exception e4) {
                        AVLog.a("RenderViewFactory", "Not found MixerRenderViewWithoutCallback", e4);
                    }
                } else {
                    throw new AndroidRuntimeException("BUG!Can only support canvas render for SurfaceView");
                }
            }
            lVar = null;
        }
        return lVar == null ? new b(view, aVar) : lVar;
    }

    public static a a(long j) {
        if ((j & 256) != 0) {
            try {
                return (a) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.forName("com.ss.avframework.livestreamv2.render.DirectVideoMixerForLiveV2Device", "com.byted.broadcast.lite").getConstructor(new Class[0]).newInstance(new Object[0]), a.class, "com.byted.broadcast.lite");
            } catch (Exception e2) {
                AVLog.a("RenderViewFactory", "Not found AVPlayer", e2);
            }
        }
        return new a();
    }
}

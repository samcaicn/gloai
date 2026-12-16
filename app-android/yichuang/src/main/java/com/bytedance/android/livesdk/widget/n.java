package com.bytedance.android.livesdk.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: OuterSmoothLinearLayoutManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class n extends com.bytedance.android.livesdk.widget.recyclerview.j {
    private float a;
    private boolean b;

    public n(Context context) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.a = 25.0f;
        this.b = false;
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.j, com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g
    public void a(LiveOuterRecyclerView liveOuterRecyclerView, LiveOuterRecyclerView.s sVar, int i) {
        if (i < 0) {
            i = 0;
        }
        com.bytedance.android.livesdk.widget.recyclerview.k kVar = new com.bytedance.android.livesdk.widget.recyclerview.k(this, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(liveOuterRecyclerView.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) { // from class: com.bytedance.android.livesdk.widget.n.1
            final /* synthetic */ n a;

            /* JADX WARN: Illegal instructions before constructor call */
            {
                /*
                    r2 = this;
                    java.lang.Class<android.content.Context> r0 = android.content.Context.class
                    java.lang.String r1 = "com.byted.broadcast.lite"
                    java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                    android.content.Context r4 = (android.content.Context) r4
                    r2.a = r3
                    r2.<init>(r4)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.n.AnonymousClass1.<init>(com.bytedance.android.livesdk.widget.n, android.content.Context):void");
            }

            @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.r
            public PointF a(int i2) {
                return this.a.d(i2);
            }

            @Override // com.bytedance.android.livesdk.widget.recyclerview.k
            public float a(DisplayMetrics displayMetrics) {
                return this.a.a / displayMetrics.densityDpi;
            }
        };
        kVar.d(i);
        a(kVar);
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.j, com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g
    public boolean a() {
        if (this.b) {
            return true;
        }
        return super.a();
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.j, com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g
    public void a(LiveOuterRecyclerView.n nVar, LiveOuterRecyclerView.s sVar) {
        try {
            super.a(nVar, sVar);
        } catch (IndexOutOfBoundsException e) {
            e.printStackTrace();
        }
    }
}

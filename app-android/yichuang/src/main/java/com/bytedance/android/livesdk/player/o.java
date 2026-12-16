package com.bytedance.android.livesdk.player;

import com.bytedance.android.livesdkapi.roomplayer.PlayerClientType;
import com.bytedance.android.livesdkapi.view.IRenderView;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final /* synthetic */ class o {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[PlayerClientType.values().length];
        a = iArr;
        iArr[PlayerClientType.FIRST_SHOW.ordinal()] = 1;
        int[] iArr2 = new int[IRenderView.RenderViewType.values().length];
        b = iArr2;
        iArr2[IRenderView.RenderViewType.KEEP_TEXTURE_RENDER_VIEW.ordinal()] = 1;
        iArr2[IRenderView.RenderViewType.SURFACE_VIEW.ordinal()] = 2;
    }
}

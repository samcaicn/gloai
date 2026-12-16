package com.bytedance.android.livesdkapi.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.g;

/* compiled from: PlayerSurfaceRenderConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdkapi/model/PlayerSurfaceRenderConfig;", "", "enableClick", "", "hasSurfaceRender", "enableFeed", "(ZZZ)V", "getEnableClick", "()Z", "getEnableFeed", "getHasSurfaceRender", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class PlayerSurfaceRenderConfig {

    @SerializedName("surface_render_click")
    private final boolean enableClick;

    @SerializedName("surface_render_feed")
    private final boolean enableFeed;

    @SerializedName("surface_render_click")
    private final boolean hasSurfaceRender;

    public PlayerSurfaceRenderConfig() {
        this(false, false, false, 7, null);
    }

    public PlayerSurfaceRenderConfig(boolean z, boolean z2, boolean z3) {
        this.enableClick = z;
        this.hasSurfaceRender = z2;
        this.enableFeed = z3;
    }

    public final boolean getEnableClick() {
        return this.enableClick;
    }

    public final boolean getHasSurfaceRender() {
        return this.hasSurfaceRender;
    }

    public /* synthetic */ PlayerSurfaceRenderConfig(boolean z, boolean z2, boolean z3, int i, g gVar) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? false : z3);
    }

    public final boolean getEnableFeed() {
        return this.enableFeed;
    }
}

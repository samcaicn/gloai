package com.bytedance.android.livesdkapi.roomplayer;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: ILivePlayerScene.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b&\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0005¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\u0004H\u0016R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerScene;", "", "()V", "scene", "", "getScene", "()Ljava/lang/String;", "equals", "", "other", "hashCode", "", "toString", "Companion", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class ILivePlayerScene {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final ILivePlayerScene innerDrawScene;
    private static final ILivePlayerScene previewScene;

    public abstract String getScene();

    /* compiled from: ILivePlayerScene.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0006\u001a\u00020\u0004J\u0006\u0010\u0007\u001a\u00020\u0004J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerScene$Companion;", "", "()V", "innerDrawScene", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerScene;", "previewScene", "innerDraw", "preview", "scene", "newScene", "", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        public final ILivePlayerScene preview() {
            return ILivePlayerScene.previewScene;
        }

        public final ILivePlayerScene innerDraw() {
            return ILivePlayerScene.innerDrawScene;
        }

        public final ILivePlayerScene scene(String newScene) {
            l.e(newScene, "newScene");
            return (ILivePlayerScene) ZeusTransformUtils.preCheckCast(new PlayerScene(newScene), ILivePlayerScene.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        previewScene = companion.scene("preview");
        innerDrawScene = companion.scene("inner_draw");
    }

    public boolean equals(Object other) {
        if (((ILivePlayerScene) ZeusTransformUtils.preCheckCast(this, ILivePlayerScene.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == other) {
            return true;
        }
        if (!l.a(getClass(), other != null ? other.getClass() : null)) {
            return false;
        }
        Objects.requireNonNull(other, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.roomplayer.PlayerScene");
        return !(l.a(getScene(), ((PlayerScene) ZeusTransformUtils.preCheckCast(other, PlayerScene.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getScene()) ^ true);
    }

    public String toString() {
        return getScene();
    }

    public int hashCode() {
        return getScene().hashCode();
    }
}

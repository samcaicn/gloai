package com.ss.android.videoshop.controller;

import android.util.Pair;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.ss.android.videoshop.log.VideoLogger;
import com.ss.texturerender.VideoSurface;
import com.ss.ttm.player.PlaybackParams;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.SeekCompletionListener;
import com.ss.ttvideoengine.TTVideoEngine;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;

/* compiled from: TTVideoPlayer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class i extends b {
    private TTVideoEngine b;
    private k c = null;

    /* renamed from: d, reason: collision with root package name */
    private final SeekCompletionListener f375d = new SeekCompletionListener() { // from class: com.ss.android.videoshop.controller.i.1
    };

    @Override // com.ss.android.videoshop.controller.b
    public /* synthetic */ void a(f fVar) {
        super.a((f) ZeusTransformUtils.wrapperContextForParams(fVar, f.class, "com.byted.broadcast.lite"));
    }

    @Override // com.ss.android.videoshop.controller.b
    public /* bridge */ /* synthetic */ boolean a() {
        return super.a();
    }

    @Override // com.ss.android.videoshop.controller.b
    public /* bridge */ /* synthetic */ void b() {
        super.b();
    }

    @Override // com.ss.android.videoshop.controller.b
    public /* bridge */ /* synthetic */ void c() {
        super.c();
    }

    public void a(TTVideoEngine tTVideoEngine) {
        this.b = (TTVideoEngine) ZeusTransformUtils.wrapperContextForParams(tTVideoEngine, TTVideoEngine.class, "com.byted.broadcast.lite");
    }

    public TTVideoEngine e() {
        return this.b;
    }

    public void a(boolean z, boolean z2) {
        g();
        TTVideoEngine tTVideoEngine = this.b;
        if (tTVideoEngine != null && z2) {
            if (z) {
                tTVideoEngine.releaseAsync();
            } else {
                tTVideoEngine.release();
            }
        }
        this.b = null;
        this.c = null;
    }

    public void f() {
        TTVideoEngine tTVideoEngine = this.b;
        if (tTVideoEngine != null) {
            tTVideoEngine.setSurfaceSync((Surface) null);
        }
    }

    public void g() {
        if (this.a == null || this.b == null) {
            return;
        }
        int c = this.a.c();
        if (c == 0 || c == 2) {
            this.b.setSurface((Surface) null);
        } else {
            this.b.setSurfaceHolder((SurfaceHolder) null);
        }
    }

    @Override // com.ss.android.videoshop.controller.b
    public void a(k kVar) {
        this.c = kVar;
        switch (kVar.a()) {
            case 1:
                VideoLogger.d("TTVideoPlayer", "_vid:" + kVar.c() + " title:" + kVar.b());
                this.b.setVideoID(kVar.c());
                return;
            case 2:
                VideoLogger.d("TTVideoPlayer", "_cache_video_model. vid:" + kVar.c() + " title:" + kVar.b());
                this.b.setVideoModel(kVar.d());
                return;
            case 3:
                VideoLogger.d("TTVideoPlayer", "_local_url:" + kVar.e());
                this.b.setLocalURL(kVar.e());
                return;
            case 4:
                VideoLogger.d("TTVideoPlayer", "_direct_url:" + kVar.f());
                this.b.setDirectURL(kVar.f());
                return;
            case 5:
                VideoLogger.d("TTVideoPlayer", "_direct_url_use_data_loader");
                Pair<String, String> g2 = kVar.g();
                this.b.setDirectUrlUseDataLoader((String) ZeusTransformUtils.preCheckCast(g2.first, String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(g2.second, String.class, "com.byted.broadcast.lite"));
                return;
            case 6:
                VideoLogger.d("TTVideoPlayer", "_local_source");
                com.ss.android.videoshop.entity.a h = kVar.h();
                this.b.setDataSource(h.a(), h.b(), h.c());
                return;
            default:
                return;
        }
    }

    @Override // com.ss.android.videoshop.controller.b
    public boolean d() {
        return this.b == null;
    }

    @Override // com.ss.android.videoshop.controller.b
    void a(e eVar) {
        TTVideoEngine tTVideoEngine = this.b;
        if (tTVideoEngine != null) {
            tTVideoEngine.setPlayAPIVersion(eVar.a(), eVar.b());
            this.b.setTag(eVar.c());
            this.b.setSubTag(eVar.d());
            this.b.setDataSource(eVar.g());
            this.b.setEncodedKey(eVar.e());
            this.b.setDecryptionKey(eVar.f());
            this.b.setPlaybackParams(eVar.h());
            this.b.setLooping(eVar.i());
            this.b.setIsMute(eVar.j());
            this.b.setDataSource(eVar.g());
            this.b.setIntOption(4, eVar.k());
            if (eVar.l() != null) {
                this.b.setNetworkClient(eVar.l());
            }
            if (eVar.m() != null && (this.a.c() == 0 || this.a.c() == 2)) {
                a(eVar.m());
            } else if (eVar.n() != null) {
                a(eVar.n());
            }
            this.b.setStartTime(eVar.o());
        }
    }

    public void h() {
        VideoLogger.d("TTVideoPlayer", "play_video vid:" + l() + " hashCode:" + hashCode() + " title:" + m());
        TTVideoEngine tTVideoEngine = this.b;
        if (tTVideoEngine != null) {
            tTVideoEngine.play();
        }
    }

    public void i() {
        VideoLogger.d("TTVideoPlayer", "pause_video vid:" + l() + " hashCode:" + hashCode() + " title:" + m());
        TTVideoEngine tTVideoEngine = this.b;
        if (tTVideoEngine != null) {
            tTVideoEngine.pause();
        }
    }

    public void j() {
        VideoLogger.d("TTVideoPlayer", "prepare_video vid:" + l() + " hashCode:" + hashCode() + " title:" + m());
        TTVideoEngine tTVideoEngine = this.b;
        if (tTVideoEngine != null) {
            tTVideoEngine.prepare();
        }
    }

    public void a(Surface surface) {
        if (this.b == null || this.a == null) {
            return;
        }
        if (this.a.c() == 0) {
            this.b.setSurface(surface);
        } else if (this.a.c() == 2) {
            this.b.setSurfaceSync(surface);
        }
    }

    public void a(SurfaceHolder surfaceHolder) {
        SurfaceHolder surfaceHolder2 = (SurfaceHolder) ZeusTransformUtils.wrapperContextForParams(surfaceHolder, SurfaceHolder.class, "com.byted.broadcast.lite");
        if (this.b != null) {
            if (this.a != null && this.a.d()) {
                this.b.setSurfaceHolderSync(surfaceHolder2);
                VideoSurface textureSurface = this.b.getTextureSurface();
                if (textureSurface != null) {
                    textureSurface.setIntOption(25, 1);
                    return;
                }
                return;
            }
            this.b.setSurfaceHolder(surfaceHolder2);
        }
    }

    public void a(PlaybackParams playbackParams) {
        TTVideoEngine tTVideoEngine = this.b;
        if (tTVideoEngine != null) {
            tTVideoEngine.setPlaybackParams(playbackParams);
        }
    }

    public void a(Resolution resolution) {
        Resolution resolution2 = (Resolution) ZeusTransformUtils.wrapperContextForParams(resolution, Resolution.class, "com.byted.broadcast.lite");
        TTVideoEngine tTVideoEngine = this.b;
        if (tTVideoEngine != null) {
            tTVideoEngine.configResolution(resolution2);
        }
    }

    public void k() {
        TTVideoEngine tTVideoEngine = this.b;
        if (tTVideoEngine != null) {
            tTVideoEngine.setIntOption(29, 1);
        }
    }

    public void a(String str, Resolution resolution) {
        Resolution resolution2 = (Resolution) ZeusTransformUtils.wrapperContextForParams(resolution, Resolution.class, "com.byted.broadcast.lite");
        if (this.b != null) {
            HashMap hashMap = new HashMap();
            hashMap.put(32, str);
            VideoLogger.d("TTVideoPlayer", "configResolutionByQuality:" + str);
            this.b.configParams(resolution2, hashMap);
        }
    }

    public void a(float f2, float f3) {
        if (this.b != null) {
            VideoLogger.d("TTVideoPlayer", "setVolume left:" + f2 + " right:" + f3);
            this.b.setVolume(f2, f3);
        }
    }

    public void a(boolean z) {
        if (this.b != null) {
            VideoLogger.d("TTVideoPlayer", "setMute:" + z);
            this.b.setIsMute(z);
        }
    }

    public void a(int i) {
        TTVideoEngine tTVideoEngine = this.b;
        if (tTVideoEngine != null) {
            tTVideoEngine.setStartTime(i);
        }
    }

    public void b(boolean z) {
        TTVideoEngine tTVideoEngine = this.b;
        if (tTVideoEngine != null) {
            tTVideoEngine.openTextureSR(true, z);
        }
    }

    public void a(long j) {
        TTVideoEngine tTVideoEngine = this.b;
        if (tTVideoEngine != null) {
            tTVideoEngine.seekTo((int) j, this.f375d);
        }
    }

    public void a(int i, Object obj) {
        if (this.b != null) {
            if (ZeusTransformUtils.instanceOf(obj, Integer.class)) {
                this.b.setIntOption(i, ((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, "com.byted.broadcast.lite")).intValue());
            } else if (ZeusTransformUtils.instanceOf(obj, Long.class)) {
                this.b.setLongOption(i, ((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite")).longValue());
            } else if (ZeusTransformUtils.instanceOf(obj, String.class)) {
                this.b.setStringOption(i, (String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
            }
        }
    }

    public void c(boolean z) {
        TTVideoEngine tTVideoEngine = this.b;
        if (tTVideoEngine != null) {
            tTVideoEngine.setLooping(z);
        }
    }

    public void b(int i) {
        TTVideoEngine tTVideoEngine = this.b;
        if (tTVideoEngine != null) {
            tTVideoEngine.setIntOption(4, i);
        }
    }

    private String l() {
        k kVar = this.c;
        return kVar != null ? kVar.c() : "";
    }

    private String m() {
        k kVar = this.c;
        return kVar != null ? kVar.b() : "";
    }
}

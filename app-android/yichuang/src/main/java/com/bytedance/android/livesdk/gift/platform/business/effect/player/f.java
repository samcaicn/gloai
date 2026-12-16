package com.bytedance.android.livesdk.gift.platform.business.effect.player;

import android.view.Surface;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.ss.android.ugc.aweme.live.alphaplayer.c.d;
import com.ss.android.ugc.aweme.live.alphaplayer.d.a;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineListener;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;

/* compiled from: TTEnginePlayerImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class f extends a<f> {
    private TTVideoEngine g;
    private VideoEngineListener h;

    public void b(boolean z) {
    }

    public void f() {
    }

    public String i() {
        return "TTEnginePlayerImpl";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public f(android.content.Context r3) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            r2.<init>(r3)
            com.bytedance.android.livesdk.gift.platform.business.effect.b.f$1 r0 = new com.bytedance.android.livesdk.gift.platform.business.effect.b.f$1
            r0.<init>()
            r2.h = r0
            android.content.Context r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r3, r1)
            r2.b = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.effect.player.f.<init>(android.content.Context):void");
    }

    public void a() throws Exception {
        com.bytedance.android.live.core.b.a.b("Alpha-TTEngine", "initMediaPlayer() called");
        l();
    }

    private void l() throws Exception {
        TTVideoEngine tTVideoEngine = new TTVideoEngine(this.b, 0);
        this.g = tTVideoEngine;
        if (tTVideoEngine.isSystemPlayer()) {
            throw new Exception("create ttVideoEngine failure");
        }
        this.g.setIntOption(4, 1);
        this.g.setIntOption(3, 1);
        this.g.setListener(this.h);
        if (((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_GIFT_TTPLAYER_USE_HARDCORE.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 1) {
            this.g.setIntOption(7, 1);
        }
    }

    public void a(Surface surface) {
        com.bytedance.android.live.core.b.a.b("Alpha-TTEngine", "setSurface() called with player : [" + this.g + "]");
        this.g.setSurface(surface);
    }

    public void a(String str) throws IOException {
        com.bytedance.android.live.core.b.a.b("Alpha-TTEngine", "setDataSource() called with player : [" + this.g + "]");
        this.g.setLocalURL(str);
    }

    public void b() {
        com.bytedance.android.live.core.b.a.b("Alpha-TTEngine", "prepareAsync() called with player : [" + this.g + "]");
        this.g.play();
    }

    public void c() {
        com.bytedance.android.live.core.b.a.b("Alpha-TTEngine", "start() called with player : [" + this.g + "]");
        if (this.g.isStarted()) {
            return;
        }
        this.g.play();
    }

    public void d() {
        com.bytedance.android.live.core.b.a.b("Alpha-TTEngine", "pause() called with player : [" + this.g + "]");
        this.g.pause();
    }

    public void e() {
        com.bytedance.android.live.core.b.a.b("Alpha-TTEngine", "stop() called with player : [" + this.g + "]");
        this.g.stop();
    }

    public void g() {
        com.bytedance.android.live.core.b.a.b("Alpha-TTEngine", "release() called with player : [" + this.g + "]");
        this.g.release();
    }

    public void a(boolean z) {
        this.g.setLooping(z);
    }

    public d h() throws Exception {
        return new d(this.g.getVideoWidth(), this.g.getVideoHeight());
    }
}

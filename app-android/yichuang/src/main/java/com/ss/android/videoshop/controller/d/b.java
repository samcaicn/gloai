package com.ss.android.videoshop.controller.d;

import com.ss.android.videoshop.controller.VideoSnapshotInfo;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.utils.Error;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: VideoPlayStatusQuery.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class b {
    private TTVideoEngine a;
    private boolean b = false;
    private boolean c = false;

    /* renamed from: d, reason: collision with root package name */
    private boolean f358d = false;

    /* renamed from: e, reason: collision with root package name */
    private boolean f359e = false;

    /* renamed from: f, reason: collision with root package name */
    private boolean f360f = false;

    /* renamed from: g, reason: collision with root package name */
    private boolean f361g = false;
    private Error h = null;
    private int i;

    public void a(TTVideoEngine tTVideoEngine) {
        this.a = (TTVideoEngine) ZeusTransformUtils.wrapperContextForParams(tTVideoEngine, TTVideoEngine.class, "com.byted.broadcast.lite");
    }

    public void a(int i, Object obj) {
        switch (i) {
            case 1:
                this.f358d = true;
                c();
                this.f360f = false;
                return;
            case 2:
                this.f361g = false;
                this.b = true;
                return;
            case 3:
                this.c = true;
                return;
            case 4:
                this.f359e = true;
                this.h = null;
                this.f361g = false;
                return;
            case 5:
                this.f360f = true;
                return;
            case 6:
                this.f360f = false;
                return;
            case 7:
                if (ZeusTransformUtils.instanceOf(obj, Error.class)) {
                    this.h = (Error) ZeusTransformUtils.preCheckCast(obj, Error.class, "com.byted.broadcast.lite");
                }
                this.f361g = true;
                this.f360f = false;
                this.c = false;
                this.b = false;
                this.f358d = false;
                return;
            default:
                return;
        }
    }

    public void a(VideoSnapshotInfo videoSnapshotInfo) {
        this.f360f = videoSnapshotInfo.isPlayCompleted();
    }

    public void a() {
        this.c = false;
        this.f359e = false;
        this.f360f = false;
        this.f358d = false;
        this.a = null;
        this.h = null;
        this.f361g = false;
        this.b = false;
        this.i = 1;
    }

    public boolean b() {
        return this.f361g;
    }

    public void c() {
        if (n()) {
            this.i = 3;
            return;
        }
        if (m()) {
            this.i = 2;
            return;
        }
        if (j()) {
            this.i = 5;
        } else if (this.c) {
            this.i = 4;
        } else {
            this.i = 1;
        }
    }

    public int d() {
        return this.i;
    }

    public boolean e() {
        TTVideoEngine tTVideoEngine = this.a;
        return tTVideoEngine != null && tTVideoEngine.isShouldPlay();
    }

    public boolean f() {
        TTVideoEngine tTVideoEngine = this.a;
        return tTVideoEngine != null && tTVideoEngine.isStarted();
    }

    public boolean g() {
        return this.f358d;
    }

    public boolean h() {
        return this.b;
    }

    public boolean i() {
        return this.c;
    }

    public boolean j() {
        return this.b && !this.c;
    }

    public boolean k() {
        return this.f359e;
    }

    public boolean l() {
        TTVideoEngine tTVideoEngine = this.a;
        return tTVideoEngine != null && tTVideoEngine.getPlaybackState() == 1;
    }

    public boolean m() {
        TTVideoEngine tTVideoEngine = this.a;
        return tTVideoEngine != null && tTVideoEngine.getPlaybackState() == 2;
    }

    public boolean n() {
        return this.a != null && this.f360f;
    }

    public boolean o() {
        return this.a == null;
    }

    public boolean p() {
        TTVideoEngine tTVideoEngine = this.a;
        return tTVideoEngine != null && tTVideoEngine.getLoadState() == 2;
    }

    public boolean q() {
        TTVideoEngine tTVideoEngine = this.a;
        return tTVideoEngine != null && tTVideoEngine.getPlaybackState() == 3;
    }

    public boolean r() {
        return this.f358d;
    }
}

package com.ss.android.videoshop.controller;

import android.text.TextUtils;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.ttm.player.PlaybackParams;
import com.ss.ttvideoengine.DataSource;
import com.ss.ttvideoengine.net.TTVNetClient;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: EngineParams.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class e {
    private int a;
    private String b;
    private String c;

    /* renamed from: d, reason: collision with root package name */
    private String f362d;

    /* renamed from: e, reason: collision with root package name */
    private String f363e;

    /* renamed from: f, reason: collision with root package name */
    private String f364f;

    /* renamed from: g, reason: collision with root package name */
    private DataSource f365g;
    private PlaybackParams h;
    private boolean i;
    private boolean j;
    private int k;
    private TTVNetClient l;
    private Surface m;
    private SurfaceHolder n;
    private int o;

    static /* synthetic */ SurfaceHolder a(e eVar, SurfaceHolder surfaceHolder) {
        SurfaceHolder surfaceHolder2 = (SurfaceHolder) ZeusTransformUtils.wrapperContextForParams(surfaceHolder, SurfaceHolder.class, "com.byted.broadcast.lite");
        eVar.n = surfaceHolder2;
        return surfaceHolder2;
    }

    static /* synthetic */ DataSource a(e eVar, DataSource dataSource) {
        DataSource dataSource2 = (DataSource) ZeusTransformUtils.wrapperContextForParams(dataSource, DataSource.class, "com.byted.broadcast.lite");
        eVar.f365g = dataSource2;
        return dataSource2;
    }

    static /* synthetic */ TTVNetClient a(e eVar, TTVNetClient tTVNetClient) {
        TTVNetClient tTVNetClient2 = (TTVNetClient) ZeusTransformUtils.wrapperContextForParams(tTVNetClient, TTVNetClient.class, "com.byted.broadcast.lite");
        eVar.l = tTVNetClient2;
        return tTVNetClient2;
    }

    private e() {
        this.a = 0;
    }

    public int a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public String c() {
        return this.c;
    }

    public String d() {
        return this.f362d;
    }

    public String e() {
        return this.f363e;
    }

    public String f() {
        return this.f364f;
    }

    public DataSource g() {
        return this.f365g;
    }

    public PlaybackParams h() {
        return this.h;
    }

    public boolean i() {
        return this.i;
    }

    public boolean j() {
        return this.j;
    }

    public int k() {
        return this.k;
    }

    public TTVNetClient l() {
        return this.l;
    }

    public Surface m() {
        return this.m;
    }

    public SurfaceHolder n() {
        return this.n;
    }

    public int o() {
        return this.o;
    }

    /* compiled from: EngineParams.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class a {
        private boolean a;
        private boolean b;
        private int c;

        /* renamed from: d, reason: collision with root package name */
        private DataSource f366d;

        /* renamed from: e, reason: collision with root package name */
        private PlaybackParams f367e;

        /* renamed from: f, reason: collision with root package name */
        private PlayEntity f368f;

        /* renamed from: g, reason: collision with root package name */
        private TTVNetClient f369g;
        private Surface h;
        private SurfaceHolder i;
        private int j;

        public a a(PlaybackParams playbackParams) {
            this.f367e = playbackParams;
            return this;
        }

        public a a(DataSource dataSource) {
            this.f366d = (DataSource) ZeusTransformUtils.wrapperContextForParams(dataSource, DataSource.class, "com.byted.broadcast.lite");
            return this;
        }

        public a a(boolean z) {
            this.a = z;
            return this;
        }

        public a b(boolean z) {
            this.b = z;
            return this;
        }

        public a a(int i) {
            this.c = i;
            return this;
        }

        public a a(PlayEntity playEntity) {
            this.f368f = playEntity;
            return this;
        }

        public a a(TTVNetClient tTVNetClient) {
            this.f369g = (TTVNetClient) ZeusTransformUtils.wrapperContextForParams(tTVNetClient, TTVNetClient.class, "com.byted.broadcast.lite");
            return this;
        }

        public a a(Surface surface) {
            this.h = surface;
            return this;
        }

        public a a(SurfaceHolder surfaceHolder) {
            this.i = (SurfaceHolder) ZeusTransformUtils.wrapperContextForParams(surfaceHolder, SurfaceHolder.class, "com.byted.broadcast.lite");
            return this;
        }

        public a b(int i) {
            this.j = i;
            return this;
        }

        public e a() {
            e eVar = new e();
            if (this.f368f.getPlayApiVersion() == 2) {
                eVar.a = 2;
                eVar.b = this.f368f.getPlayAuthToken();
            } else if (!TextUtils.isEmpty(this.f368f.getAuthorization())) {
                eVar.a = 1;
                eVar.b = this.f368f.getAuthorization();
            } else {
                eVar.a = 0;
                eVar.b = "";
            }
            eVar.c = !TextUtils.isEmpty(this.f368f.getTag()) ? this.f368f.getTag() : "";
            eVar.f362d = !TextUtils.isEmpty(this.f368f.getSubTag()) ? this.f368f.getSubTag() : "";
            eVar.f363e = !TextUtils.isEmpty(this.f368f.getEnCodedKey()) ? this.f368f.getEnCodedKey() : "";
            eVar.f364f = TextUtils.isEmpty(this.f368f.getDecryptionKey()) ? "" : this.f368f.getDecryptionKey();
            e.a(eVar, this.f369g);
            e.a(eVar, this.f366d);
            eVar.h = this.f367e;
            eVar.i = this.a;
            eVar.j = this.b;
            eVar.k = this.c;
            eVar.m = this.h;
            e.a(eVar, this.i);
            eVar.o = this.j;
            return eVar;
        }
    }
}

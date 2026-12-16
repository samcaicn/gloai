package com.ss.android.videoshop.controller;

import android.util.Pair;
import com.ss.ttvideoengine.model.VideoModel;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: VideoSourceInfo.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class k {
    private int a;
    private String b;
    private VideoModel c;

    /* renamed from: d, reason: collision with root package name */
    private String f380d;

    /* renamed from: e, reason: collision with root package name */
    private String f381e;

    /* renamed from: f, reason: collision with root package name */
    private Pair<String, String> f382f;

    /* renamed from: g, reason: collision with root package name */
    private com.ss.android.videoshop.entity.a f383g;
    private String h;

    static /* synthetic */ VideoModel a(k kVar, VideoModel videoModel) {
        VideoModel videoModel2 = (VideoModel) ZeusTransformUtils.wrapperContextForParams(videoModel, VideoModel.class, "com.byted.broadcast.lite");
        kVar.c = videoModel2;
        return videoModel2;
    }

    private k() {
        this.a = 0;
    }

    public int a() {
        return this.a;
    }

    public String b() {
        return this.h;
    }

    public String c() {
        return this.b;
    }

    public VideoModel d() {
        return this.c;
    }

    public String e() {
        return this.f380d;
    }

    public String f() {
        return this.f381e;
    }

    public Pair<String, String> g() {
        return this.f382f;
    }

    public com.ss.android.videoshop.entity.a h() {
        return this.f383g;
    }

    /* compiled from: VideoSourceInfo.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class a {
        private int a = 0;
        private String b;
        private VideoModel c;

        /* renamed from: d, reason: collision with root package name */
        private String f384d;

        /* renamed from: e, reason: collision with root package name */
        private String f385e;

        /* renamed from: f, reason: collision with root package name */
        private Pair<String, String> f386f;

        /* renamed from: g, reason: collision with root package name */
        private com.ss.android.videoshop.entity.a f387g;
        private String h;

        public a a(int i) {
            this.a = i;
            return this;
        }

        public a a(String str) {
            this.b = str;
            return this;
        }

        public a a(VideoModel videoModel) {
            this.c = (VideoModel) ZeusTransformUtils.wrapperContextForParams(videoModel, VideoModel.class, "com.byted.broadcast.lite");
            return this;
        }

        public a b(String str) {
            this.f384d = str;
            return this;
        }

        public a c(String str) {
            this.f385e = str;
            return this;
        }

        public a a(Pair<String, String> pair) {
            this.f386f = pair;
            return this;
        }

        public a a(com.ss.android.videoshop.entity.a aVar) {
            this.f387g = aVar;
            return this;
        }

        public a d(String str) {
            this.h = str;
            return this;
        }

        public k a() {
            k kVar = new k();
            kVar.a = this.a;
            kVar.b = this.b;
            k.a(kVar, this.c);
            kVar.f380d = this.f384d;
            kVar.f381e = this.f385e;
            kVar.f382f = this.f386f;
            kVar.f383g = this.f387g;
            kVar.h = this.h;
            return kVar;
        }
    }
}

package com.ss.android.videoshop.controller;

import android.os.Handler;
import com.ss.ttvideoengine.ABRListener;
import com.ss.ttvideoengine.MaskInfoListener;
import com.ss.ttvideoengine.SubInfoSimpleCallBack;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineInfoListener;
import com.ss.ttvideoengine.VideoEngineSimpleCallback;
import com.ss.ttvideoengine.VideoInfoListener;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: EngineCallback.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class d {
    private VideoEngineSimpleCallback a;
    private MaskInfoListener b;
    private SubInfoSimpleCallBack c;

    /* renamed from: d, reason: collision with root package name */
    private VideoInfoListener f350d;

    /* renamed from: e, reason: collision with root package name */
    private VideoEngineInfoListener f351e;

    /* renamed from: f, reason: collision with root package name */
    private TTVideoEngine f352f;

    /* renamed from: g, reason: collision with root package name */
    private f f353g;
    private Handler h;

    public d() {
        b();
        c();
        d();
        e();
        f();
    }

    private void b() {
        this.a = new VideoEngineSimpleCallback() { // from class: com.ss.android.videoshop.controller.d.1
        };
    }

    private void c() {
        this.b = new MaskInfoListener() { // from class: com.ss.android.videoshop.controller.d.2
        };
    }

    private void d() {
        this.c = new SubInfoSimpleCallBack() { // from class: com.ss.android.videoshop.controller.d.3
        };
    }

    private void e() {
        this.f350d = new VideoInfoListener() { // from class: com.ss.android.videoshop.controller.d.4
        };
    }

    private void f() {
        this.f351e = new VideoEngineInfoListener() { // from class: com.ss.android.videoshop.controller.d.5
        };
    }

    public void a(TTVideoEngine tTVideoEngine) {
        TTVideoEngine tTVideoEngine2 = (TTVideoEngine) ZeusTransformUtils.wrapperContextForParams(tTVideoEngine, TTVideoEngine.class, "com.byted.broadcast.lite");
        this.f352f = tTVideoEngine2;
        if (tTVideoEngine2 != null) {
            tTVideoEngine2.setVideoEngineSimpleCallback(this.a);
            this.f352f.setVideoInfoListener(this.f350d);
            this.f352f.setVideoEngineInfoListener(this.f351e);
            this.f352f.setMaskInfoListener(this.b);
            this.f352f.setSubInfoCallBack(this.c);
        }
    }

    public void a(f fVar) {
        this.f353g = (f) ZeusTransformUtils.wrapperContextForParams(fVar, f.class, "com.byted.broadcast.lite");
    }

    public void a(Handler handler) {
        this.h = handler;
    }

    public void a() {
        TTVideoEngine tTVideoEngine = this.f352f;
        if (tTVideoEngine != null) {
            tTVideoEngine.setVideoEngineSimpleCallback((VideoEngineSimpleCallback) null);
            this.f352f.setVideoInfoListener((VideoInfoListener) null);
            this.f352f.setVideoEngineInfoListener((VideoEngineInfoListener) null);
            this.f352f.setMaskInfoListener((MaskInfoListener) null);
            this.f352f.setSubInfoCallBack((SubInfoSimpleCallBack) null);
            this.f352f.setABRListener((ABRListener) null);
        }
        this.f352f = null;
    }
}

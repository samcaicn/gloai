package com.ss.android.videoshop.controller.c;

import com.ss.android.videoshop.controller.VideoSnapshotInfo;
import com.ss.ttvideoengine.model.VideoModel;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: VideoInfoBean.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class b {
    private c a = new c();
    private e b;
    private a c;

    public void a(VideoModel videoModel) {
        this.a.a((VideoModel) ZeusTransformUtils.wrapperContextForParams(videoModel, VideoModel.class, "com.byted.broadcast.lite"));
    }

    public void a(VideoSnapshotInfo videoSnapshotInfo) {
        this.a.a(videoSnapshotInfo);
    }

    public void a() {
        this.a.e();
        this.b = null;
        this.c = null;
    }

    public c b() {
        return this.a;
    }

    public e c() {
        return this.b;
    }

    public a d() {
        return this.c;
    }
}

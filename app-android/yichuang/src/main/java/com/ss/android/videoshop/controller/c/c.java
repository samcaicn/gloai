package com.ss.android.videoshop.controller.c;

import android.text.TextUtils;
import android.util.SparseArray;
import com.ss.android.videoshop.controller.VideoSnapshotInfo;
import com.ss.android.videoshop.utils.VideoClarityUtils;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: VideoModelInfo.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class c {
    private VideoModel a;
    private SparseArray<VideoInfo> b = new SparseArray<>();
    private List<VideoInfo> c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    private int f349d;

    public void a(VideoModel videoModel) {
        VideoModel videoModel2 = (VideoModel) ZeusTransformUtils.wrapperContextForParams(videoModel, VideoModel.class, "com.byted.broadcast.lite");
        this.a = videoModel2;
        if (videoModel2 == null) {
            return;
        }
        VideoRef videoRef = videoModel2.getVideoRef();
        this.b = VideoClarityUtils.getSupportVideoInfos(videoRef);
        this.c = a(videoRef);
        b(videoRef);
    }

    public void a(VideoSnapshotInfo videoSnapshotInfo) {
        this.b = videoSnapshotInfo.getVideoInfos();
        this.f349d = videoSnapshotInfo.getResolutionCount();
    }

    public VideoModel a() {
        return this.a;
    }

    public SparseArray<VideoInfo> b() {
        return this.b;
    }

    public List<VideoInfo> c() {
        return this.c;
    }

    public int d() {
        return this.f349d;
    }

    public void e() {
        this.a = null;
        this.f349d = 0;
        this.b.clear();
        this.c.clear();
    }

    private List<VideoInfo> a(VideoRef videoRef) {
        VideoRef videoRef2 = (VideoRef) ZeusTransformUtils.wrapperContextForParams(videoRef, VideoRef.class, "com.byted.broadcast.lite");
        ArrayList arrayList = new ArrayList();
        if (videoRef2 != null && videoRef2.getVideoInfoList() != null) {
            Iterator it = videoRef2.getVideoInfoList().iterator();
            while (it.hasNext()) {
                VideoInfo videoInfo = (VideoInfo) ZeusTransformUtils.preCheckCast(it.next(), VideoInfo.class, "com.byted.broadcast.lite");
                if (!TextUtils.isEmpty(videoInfo.getValueStr(7))) {
                    arrayList.add(videoInfo);
                }
            }
        }
        return arrayList;
    }

    private void b(VideoRef videoRef) {
        SparseArray<VideoInfo> supportVideoInfos = VideoClarityUtils.getSupportVideoInfos((VideoRef) ZeusTransformUtils.wrapperContextForParams(videoRef, VideoRef.class, "com.byted.broadcast.lite"));
        int i = 0;
        for (int size = supportVideoInfos.size() - 1; size >= 0; size--) {
            if (((VideoInfo) ZeusTransformUtils.preCheckCast(supportVideoInfos.valueAt(size), VideoInfo.class, "com.byted.broadcast.lite")) != null) {
                i++;
            }
        }
        this.f349d = i;
    }

    public boolean f() {
        return d.a(this.a);
    }

    public boolean g() {
        VideoModel videoModel = this.a;
        if (videoModel == null || videoModel.getVideoInfoList() == null) {
            return true;
        }
        Iterator it = this.a.getVideoInfoList().iterator();
        while (it.hasNext()) {
            VideoInfo videoInfo = (VideoInfo) ZeusTransformUtils.preCheckCast(it.next(), VideoInfo.class, "com.byted.broadcast.lite");
            if (videoInfo != null && !TextUtils.isEmpty(videoInfo.getValueStr(32))) {
                return false;
            }
        }
        return true;
    }

    public Resolution a(String str) {
        if (TextUtils.isEmpty(str)) {
            return Resolution.Standard;
        }
        Iterator<Map.Entry<Resolution, String>> it = com.ss.android.videoshop.g.a.a.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            if (entry != null && str.equals(entry.getValue())) {
                return (Resolution) ZeusTransformUtils.preCheckCast(entry.getKey(), Resolution.class, "com.byted.broadcast.lite");
            }
        }
        return Resolution.Standard;
    }
}

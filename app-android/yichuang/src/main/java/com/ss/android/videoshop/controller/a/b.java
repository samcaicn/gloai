package com.ss.android.videoshop.controller.a;

import android.content.Context;
import android.text.TextUtils;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.android.videoshop.log.VideoLogger;
import com.ss.ttvideoengine.TTVideoEngine;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;

/* compiled from: EnginePools.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
class b {
    private String a;
    private Queue<a> b;
    private HashSet<a> c;

    /* renamed from: d, reason: collision with root package name */
    private int f348d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a a(Context context, int i, Map map, int i2, VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        a aVar;
        boolean z;
        String str;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        int size = this.b.size();
        String codec = (playEntity == null || playEntity.getVideoModel() == null) ? "" : playEntity.getVideoModel().getCodec();
        if (!this.b.isEmpty() && !TextUtils.isEmpty(codec)) {
            Iterator<a> it = this.b.iterator();
            while (it.hasNext()) {
                aVar = (a) ZeusTransformUtils.preCheckCast(it.next(), a.class, "com.byted.broadcast.lite");
                if (aVar != null && aVar.a.getPlaybackState() == 0 && codec.equals(aVar.f347e)) {
                    aVar.f346d = 2;
                    str = "resue ";
                    z = true;
                    break;
                }
            }
        }
        aVar = null;
        z = false;
        str = "";
        if (!z) {
            aVar = new a(new TTVideoEngine(context2, i, map2), i2, codec);
            aVar.f346d = 1;
            this.c.add(aVar);
            str = "create ";
        } else {
            this.b.remove(aVar);
        }
        String videoId = playEntity != null ? playEntity.getVideoId() : "";
        String title = playEntity != null ? playEntity.getTitle() : "";
        VideoLogger.d(this.a, " EnginePools getTTVideoEngine from  " + str + " " + aVar.a + " old size " + size + " new size " + this.b.size() + " vid  " + videoId + " title " + title + " codec:" + codec);
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(TTVideoEngine tTVideoEngine, VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        TTVideoEngine tTVideoEngine2 = (TTVideoEngine) ZeusTransformUtils.wrapperContextForParams(tTVideoEngine, TTVideoEngine.class, "com.byted.broadcast.lite");
        if (tTVideoEngine2 == null) {
            return false;
        }
        boolean a = a(tTVideoEngine2, true);
        String videoId = playEntity != null ? playEntity.getVideoId() : "";
        String title = playEntity != null ? playEntity.getTitle() : "";
        VideoLogger.d(this.a, " EnginePools releaseTTVideoEngineOnError  " + tTVideoEngine2 + " size " + this.b.size() + " vid  " + videoId + " title " + title);
        return a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(TTVideoEngine tTVideoEngine, VideoStateInquirer videoStateInquirer, PlayEntity playEntity, boolean z) {
        TTVideoEngine tTVideoEngine2 = (TTVideoEngine) ZeusTransformUtils.wrapperContextForParams(tTVideoEngine, TTVideoEngine.class, "com.byted.broadcast.lite");
        if (tTVideoEngine2 == null) {
            return false;
        }
        boolean a = a(tTVideoEngine2, Boolean.valueOf(!z));
        String videoId = playEntity != null ? playEntity.getVideoId() : "";
        String title = playEntity != null ? playEntity.getTitle() : "";
        VideoLogger.d(this.a, " EnginePools stopAndPushTTVideoEngine  " + tTVideoEngine2 + " size " + this.b.size() + " vid  " + videoId + " title " + title);
        return a;
    }

    private boolean a(TTVideoEngine tTVideoEngine, Boolean bool) {
        a a;
        a aVar;
        TTVideoEngine tTVideoEngine2 = (TTVideoEngine) ZeusTransformUtils.wrapperContextForParams(tTVideoEngine, TTVideoEngine.class, "com.byted.broadcast.lite");
        if (tTVideoEngine2 == null || (a = a(tTVideoEngine2)) == null) {
            return false;
        }
        if (TextUtils.isEmpty(a.f347e)) {
            bool = true;
        } else if (this.f348d == 1 && !"bytevc1".equals(a.f347e)) {
            bool = true;
        } else if (a(a.f347e) && (aVar = (a) ZeusTransformUtils.preCheckCast(this.b.poll(), a.class, "com.byted.broadcast.lite")) != null && aVar.a != null) {
            aVar.a.release();
        }
        if (this.b.size() >= this.f348d || bool.booleanValue()) {
            this.c.remove(a);
            return false;
        }
        tTVideoEngine2.stop();
        this.b.offer(a);
        return true;
    }

    private boolean a(String str) {
        if (this.b.size() < this.f348d || !"bytevc1".equals(str)) {
            return false;
        }
        Iterator<a> it = this.b.iterator();
        while (it.hasNext()) {
            a aVar = (a) ZeusTransformUtils.preCheckCast(it.next(), a.class, "com.byted.broadcast.lite");
            if (aVar != null && !"h264".equals(aVar.f347e)) {
                return false;
            }
        }
        return true;
    }

    private a a(TTVideoEngine tTVideoEngine) {
        TTVideoEngine tTVideoEngine2 = (TTVideoEngine) ZeusTransformUtils.wrapperContextForParams(tTVideoEngine, TTVideoEngine.class, "com.byted.broadcast.lite");
        Iterator<a> it = this.c.iterator();
        while (it.hasNext()) {
            a aVar = (a) ZeusTransformUtils.preCheckCast(it.next(), a.class, "com.byted.broadcast.lite");
            if (aVar != null && aVar.a.equals(tTVideoEngine2)) {
                return aVar;
            }
        }
        return null;
    }
}

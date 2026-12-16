package com.ss.android.videoshop.controller.d;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.model.VideoInfo;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: VideoInfoQuery.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a {
    private TTVideoEngine a;
    private int b;
    private int c;

    /* renamed from: d, reason: collision with root package name */
    private int f354d;

    /* renamed from: e, reason: collision with root package name */
    private int f355e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f356f;

    /* renamed from: g, reason: collision with root package name */
    private Resolution f357g = null;
    private String h = null;
    private long i = 0;

    public void a(TTVideoEngine tTVideoEngine) {
        this.a = (TTVideoEngine) ZeusTransformUtils.wrapperContextForParams(tTVideoEngine, TTVideoEngine.class, "com.byted.broadcast.lite");
    }

    public void a() {
        this.a = null;
        this.b = 0;
        this.c = 0;
        this.f354d = 0;
        this.f355e = 0;
        this.f357g = null;
        this.h = null;
        this.f356f = false;
        this.i = 0L;
    }

    public void a(int i) {
        if (i == 5) {
            b(true);
            return;
        }
        if (i == 7) {
            this.b = 0;
            this.f354d = 0;
        } else {
            if (i != 8) {
                return;
            }
            b(false);
        }
    }

    private void b(boolean z) {
        TTVideoEngine tTVideoEngine = this.a;
        if (tTVideoEngine != null) {
            int intOption = tTVideoEngine.getIntOption(83) + this.a.getIntOption(84);
            this.c = this.a.getWatchedDuration() - this.b;
            this.f355e = intOption - this.f354d;
            if (z) {
                if (n()) {
                    this.b = this.a.getWatchedDuration();
                    this.f354d = intOption;
                } else {
                    this.b = 0;
                    this.f354d = 0;
                }
            }
        }
    }

    public void a(boolean z, boolean z2, PlayEntity playEntity) {
        long startPosition;
        if (z) {
            Long a = com.ss.android.videoshop.f.a.a(playEntity.getVideoId(), z2);
            startPosition = a != null ? a.longValue() : 0L;
        } else {
            startPosition = playEntity.getStartPosition();
        }
        if (startPosition > 0) {
            this.i = startPosition;
        } else {
            this.i = 0L;
        }
    }

    public int b() {
        return (int) this.i;
    }

    public void a(Resolution resolution) {
        Resolution resolution2 = (Resolution) ZeusTransformUtils.wrapperContextForParams(resolution, Resolution.class, "com.byted.broadcast.lite");
        if (resolution2 == Resolution.Auto) {
            this.f356f = true;
        }
        this.f357g = resolution2;
    }

    public void a(boolean z) {
        this.f356f = z;
    }

    public void a(String str) {
        this.h = str;
    }

    public boolean c() {
        return this.f356f;
    }

    public Resolution d() {
        return this.f357g;
    }

    public String e() {
        return this.h;
    }

    public String f() {
        TTVideoEngine tTVideoEngine;
        TTVideoEngine tTVideoEngine2 = this.a;
        if (tTVideoEngine2 != null && !TextUtils.isEmpty(tTVideoEngine2.getCurrentQualityDesc())) {
            return this.a.getCurrentQualityDesc();
        }
        if (TextUtils.isEmpty(this.h) && (tTVideoEngine = this.a) != null && tTVideoEngine.getCurrentResolution() != null) {
            this.h = (String) ZeusTransformUtils.preCheckCast(com.ss.android.videoshop.g.a.a.get(this.a.getCurrentResolution()), String.class, "com.byted.broadcast.lite");
        }
        return this.h;
    }

    public List<String> a(List<VideoInfo> list) {
        String[] supportedQualityInfos;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        TTVideoEngine tTVideoEngine = this.a;
        if (tTVideoEngine != null && (supportedQualityInfos = tTVideoEngine.supportedQualityInfos()) != null && supportedQualityInfos.length > 0 && (supportedQualityInfos.length != 1 || !TextUtils.isEmpty(supportedQualityInfos[0]))) {
            return Arrays.asList(supportedQualityInfos);
        }
        ArrayList arrayList = new ArrayList();
        if (list2 != null) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                VideoInfo videoInfo = (VideoInfo) ZeusTransformUtils.preCheckCast(it.next(), VideoInfo.class, "com.byted.broadcast.lite");
                if (videoInfo != null) {
                    String valueStr = videoInfo.getValueStr(32);
                    if (!TextUtils.isEmpty(valueStr)) {
                        arrayList.add(valueStr);
                    } else {
                        String str = (String) ZeusTransformUtils.preCheckCast(com.ss.android.videoshop.g.a.a.get(videoInfo.getResolution()), String.class, "com.byted.broadcast.lite");
                        if (!TextUtils.isEmpty(str) && !arrayList.contains(str)) {
                            arrayList.add(str);
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public boolean g() {
        TTVideoEngine tTVideoEngine = this.a;
        return tTVideoEngine != null && tTVideoEngine.isSystemPlayer();
    }

    public int h() {
        TTVideoEngine tTVideoEngine = this.a;
        if (tTVideoEngine != null) {
            return tTVideoEngine.getDuration();
        }
        return 0;
    }

    public int i() {
        return this.c;
    }

    public int j() {
        return this.f355e;
    }

    public Resolution k() {
        TTVideoEngine tTVideoEngine = this.a;
        if (tTVideoEngine != null) {
            return tTVideoEngine.getCurrentResolution();
        }
        return null;
    }

    public int l() {
        TTVideoEngine tTVideoEngine = this.a;
        if (tTVideoEngine != null) {
            return tTVideoEngine.getCurrentPlaybackTime();
        }
        return 0;
    }

    public int m() {
        TTVideoEngine tTVideoEngine = this.a;
        if (tTVideoEngine != null) {
            return tTVideoEngine.getCurrentPlaybackTimeAsync();
        }
        return 0;
    }

    public boolean n() {
        TTVideoEngine tTVideoEngine = this.a;
        return tTVideoEngine != null && tTVideoEngine.isLooping();
    }

    public boolean o() {
        TTVideoEngine tTVideoEngine = this.a;
        return tTVideoEngine != null && tTVideoEngine.isDashSource();
    }

    public float p() {
        TTVideoEngine tTVideoEngine = this.a;
        if (tTVideoEngine != null) {
            return tTVideoEngine.getVolume();
        }
        return 0.0f;
    }

    public float q() {
        TTVideoEngine tTVideoEngine = this.a;
        if (tTVideoEngine != null) {
            return tTVideoEngine.getMaxVolume();
        }
        return 0.0f;
    }

    public int r() {
        TTVideoEngine tTVideoEngine = this.a;
        if (tTVideoEngine != null) {
            return tTVideoEngine.getWatchedDuration();
        }
        return 0;
    }

    public boolean s() {
        TTVideoEngine tTVideoEngine = this.a;
        return tTVideoEngine != null && tTVideoEngine.isplaybackUsedSR();
    }

    public Object b(int i) {
        TTVideoEngine tTVideoEngine = this.a;
        if (tTVideoEngine == null) {
            return null;
        }
        try {
            return Long.valueOf(tTVideoEngine.getLongOption(i));
        } catch (Exception unused) {
            return null;
        }
    }

    public Bitmap t() {
        TTVideoEngine tTVideoEngine = this.a;
        if (tTVideoEngine != null) {
            return tTVideoEngine.saveFrame();
        }
        return null;
    }
}

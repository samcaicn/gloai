package com.tencent.liteav.videoconsumer.consumer;

import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videoconsumer.decoder.VideoDecodeController;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class q implements Runnable {
    private final j a;
    private final String b;

    private q(j jVar, String str) {
        this.a = jVar;
        this.b = str;
    }

    public static Runnable a(j jVar, String str) {
        return new q(jVar, str);
    }

    @Override // java.lang.Runnable
    public final void run() {
        j jVar = this.a;
        String str = this.b;
        try {
            LiteavLog.i(jVar.a, "setHWDecoderDeviceRelatedParams: ".concat(String.valueOf(str)));
            final JSONArray jSONArray = new JSONArray(str);
            final VideoDecodeController videoDecodeController = jVar.f;
            if (videoDecodeController != null) {
                videoDecodeController.a(new Runnable(videoDecodeController, jSONArray) { // from class: com.tencent.liteav.videoconsumer.decoder.ad
                    private final VideoDecodeController a;
                    private final JSONArray b;

                    {
                        this.a = videoDecodeController;
                        this.b = jSONArray;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        VideoDecodeController videoDecodeController2 = this.a;
                        JSONArray jSONArray2 = this.b;
                        videoDecodeController2.m = jSONArray2;
                        LiteavLog.i(videoDecodeController2.a, "set MediaCodec device related params to %s", jSONArray2);
                    }
                });
            }
        } catch (JSONException e) {
            LiteavLog.e(jVar.a, "setHWDecoderDeviceRelatedParams error ".concat(String.valueOf(e)));
        }
    }
}

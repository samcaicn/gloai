package com.ss.videoarch.a;

import android.view.Surface;
import java.nio.ByteBuffer;
import org.json.JSONObject;

/* compiled from: ILiveListener.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public interface b {
    void onAbrSwitch(String str);

    void onAudioRenderStall(int i);

    void onBinarySeiUpdate(ByteBuffer byteBuffer);

    void onCacheFileCompletion();

    void onCompletion();

    void onError(com.ss.videoarch.a.a_.a aVar);

    void onFirstFrame(boolean z);

    void onMonitorLog(JSONObject jSONObject, String str);

    void onPrepared();

    void onReportALog(int i, String str);

    void onResolutionDegrade(String str);

    void onSeiUpdate(String str);

    void onStallEnd();

    void onStallStart();

    void onTextureRenderDrawFrame(Surface surface);

    void onVideoRenderStall(int i);

    void onVideoSizeChanged(int i, int i2);
}

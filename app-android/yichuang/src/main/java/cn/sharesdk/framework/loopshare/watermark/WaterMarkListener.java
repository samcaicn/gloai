package cn.sharesdk.framework.loopshare.watermark;

@Deprecated
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public interface WaterMarkListener {
    void onCancel();

    void onEnd(int i);

    void onFailed(String str, int i);

    void onProgress(int i);

    void onStart();
}

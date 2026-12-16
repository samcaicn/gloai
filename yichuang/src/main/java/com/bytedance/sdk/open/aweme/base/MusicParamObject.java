package com.bytedance.sdk.open.aweme.base;

import android.os.Bundle;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class MusicParamObject {
    public String musicId = "";
    public int start = 0;

    public static MusicParamObject unSerialize(Bundle bundle) {
        MusicParamObject musicParamObject = new MusicParamObject();
        musicParamObject.musicId = bundle.getString("_aweme_open_sdk_params_share_music_id", "");
        musicParamObject.start = bundle.getInt("_aweme_open_sdk_params_share_music_start", 0);
        return musicParamObject;
    }

    public void serialize(Bundle bundle) {
        bundle.putString("_aweme_open_sdk_params_share_music_id", this.musicId);
        bundle.putInt("_aweme_open_sdk_params_share_music_start", this.start);
    }
}

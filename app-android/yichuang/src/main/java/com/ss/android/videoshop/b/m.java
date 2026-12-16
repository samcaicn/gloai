package com.ss.android.videoshop.b;

import com.bytedance.common.utility.NetworkUtils;
import com.ss.ttm.player.MediaPlayer;

/* compiled from: NetworkChangeEvent.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class m extends d {
    NetworkUtils.NetworkType a;

    public m(NetworkUtils.NetworkType networkType) {
        super(MediaPlayer.MEDIA_PLAYER_OPTION_SET_MDL_PROTOCOL_HANDLE);
        this.a = networkType;
    }
}

package com.bytedance.sdk.open.aweme.base;

import android.os.Bundle;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IMediaObject {
    public static final int TYPE_AWEME = 8;
    public static final int TYPE_CONTACT_HTML = 5;
    public static final int TYPE_CONTACT_IMAGE = 4;
    public static final int TYPE_DSP_MUSIC = 10;
    public static final int TYPE_IMAGE = 2;
    public static final int TYPE_MICRO_APP = 9;
    public static final int TYPE_MIX = 6;
    public static final int TYPE_MUSIC = 7;
    public static final int TYPE_TEXT = 1;
    public static final int TYPE_UNKNOWN = 0;
    public static final int TYPE_VIDEO = 3;

    boolean checkArgs();

    void serialize(Bundle bundle);

    int type();

    void unserialize(Bundle bundle);
}

package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;

/* compiled from: KtvAudioVolumeAnimConfig.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class p {

    @SerializedName("male_low_animation")
    public String a = "http://p9-webcast.douyinpic.com/img/webcast/audio_bg_test5_speak_male_low.webp~tplv-obj.image";

    @SerializedName("male_default_animation")
    public String b = "http://p9-webcast.douyinpic.com/img/webcast/audio_bg_test5_speak_male_default.webp~tplv-obj.image";

    @SerializedName("male_high_animation")
    public String c = "http://p9-webcast.douyinpic.com/img/webcast/audio_bg_test5_speak_male_high.webp~tplv-obj.image";

    @SerializedName("female_low_animation")
    public String d = "http://p9-webcast.douyinpic.com/img/webcast/audio_bg_test5_speak_female_low.webp~tplv-obj.image";

    @SerializedName("female_default_animation")
    public String e = "http://p9-webcast.douyinpic.com/img/webcast/audio_bg_test5_speak_female_default.webp~tplv-obj.image";

    @SerializedName("female_high_animation")
    public String f = "http://p9-webcast.douyinpic.com/img/webcast/audio_bg_test5_speak_female_high.webp~tplv-obj.image";

    @SerializedName("unknown_low_animation")
    public String g = "http://p9-webcast.douyinpic.com/img/webcast/audio_bg_test5_speak_unknown_low.webp~tplv-obj.image";

    @SerializedName("unknown_default_animation")
    public String h = "http://p9-webcast.douyinpic.com/img/webcast/audio_bg_test5_speak_unknown_default.webp~tplv-obj.image";

    @SerializedName("unknown_high_animation")
    public String i = "http://p9-webcast.douyinpic.com/img/webcast/audio_bg_test5_speak_unknown_high.webp~tplv-obj.image";

    public String a(int i) {
        if (i == 1) {
            return this.b;
        }
        if (i == 2) {
            return this.e;
        }
        return this.h;
    }
}

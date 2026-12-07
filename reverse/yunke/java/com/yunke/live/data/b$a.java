package com.yunke.live.data;
public abstract class b$a {

    public static synthetic Object a(com.yunke.live.data.b p0, com.yunke.live.model.EmptyBody p1, kotlin.coroutines.c p2, int p3, Object p4)
    {
        if (p4 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTssInfo");
        } else {
            if ((p3 & 1) != 0) {
                p1 = new com.yunke.live.model.EmptyBody();
            }
            return p0.j(p1, p2);
        }
    }

    public static synthetic Object b(com.yunke.live.data.b p15, String p16, String p17, String p18, okhttp3.MultipartBody$Part p19, okhttp3.RequestBody p20, okhttp3.RequestBody p21, okhttp3.RequestBody p22, okhttp3.RequestBody p23, okhttp3.RequestBody p24, okhttp3.RequestBody p25, okhttp3.RequestBody p26, okhttp3.RequestBody p27, kotlin.coroutines.c p28, int p29, Object p30)
    {
        if (p30 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: uploadLog");
        } else {
            String v2;
            if ((p29 & 1) == 0) {
                v2 = p16;
            } else {
                v2 = "https://ykphone.yunkecn.com/";
            }
            String v3;
            if ((p29 & 2) == 0) {
                v3 = p17;
            } else {
                v3 = com.android.lib.base.utils.DeviceBuild.b();
            }
            return p15.i(v2, v3, p18, p19, p20, p21, p22, p23, p24, p25, p26, p27, p28);
        }
    }
}

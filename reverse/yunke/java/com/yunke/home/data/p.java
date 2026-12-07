package com.yunke.home.data;
public final class p {
    public static final com.yunke.home.data.p a;

    static p()
    {
        com.yunke.home.data.p.a = new com.yunke.home.data.p();
        return;
    }

    private p()
    {
        return;
    }

    public final String a(int p1)
    {
        if (p1 == 1) {
            return "https://yk-livem-cdn.yunkecn.com/livepatch/20241212/42A0F9AC39EB42DB9FB4CA48354C4591/live_mix_video.gif";
        } else {
            if (p1 == 2) {
                return "https://yk-livem-cdn.yunkecn.com/livepatch/20241220/AE4BA8AAD5D145298B1A35B6FCF21688/mix.gif";
            } else {
                if (p1 == 3) {
                    return "https://yk-livem-cdn.yunkecn.com/livepatch/20241212/42A0F9AC39EB42DB9FB4CA48354C4591/live_green_demo_video.gif";
                } else {
                    return "https://yk-livem-cdn.yunkecn.com/livepatch/20241212/42A0F9AC39EB42DB9FB4CA48354C4591/live_record_video_demo%20(1).gif";
                }
            }
        }
    }
}

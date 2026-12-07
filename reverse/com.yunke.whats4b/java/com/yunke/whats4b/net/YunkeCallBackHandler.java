package com.yunke.whats4b.net;
public class YunkeCallBackHandler implements com.yunke.net.CallBackHandler {

    public YunkeCallBackHandler()
    {
        return;
    }

    public void onHandle(retrofit2.Call p3, retrofit2.Response p4, com.yunke.net.CallBack p5)
    {
        String v0_9 = p4.raw().code();
        if (v0_9 < 300) {
            if (p4.body() != null) {
                com.yunke.entity.YunkeStatusEntity v3_3 = ((com.yunke.entity.YunkeStatusEntity) p4.body()).getCode();
                if (!"10000".equals(v3_3)) {
                    if ((!"90001".equals(v3_3)) && ((!"90002".equals(v3_3)) && ((!"90003".equals(v3_3)) && (!"90005".equals(v3_3))))) {
                        p5.onError(((com.yunke.entity.YunkeStatusEntity) p4.body()));
                    }
                } else {
                    if (!(p4.body() instanceof com.yunke.entity.YunkeDataEntity)) {
                        p5.onSuccess(((com.yunke.entity.YunkeStatusEntity) p4.body()));
                    } else {
                        if (((com.yunke.entity.YunkeDataEntity) p4.body()).getData() != null) {
                            p5.onSuccess(((com.yunke.entity.YunkeStatusEntity) p4.body()));
                        } else {
                            p5.onError(((com.yunke.entity.YunkeStatusEntity) p4.body()));
                        }
                    }
                }
                return;
            } else {
                p5.netFail(p3, "body 为null");
                return;
            }
        } else {
            p5.netFail(p3, new StringBuilder().append("code : ").append(v0_9).toString());
            return;
        }
    }
}

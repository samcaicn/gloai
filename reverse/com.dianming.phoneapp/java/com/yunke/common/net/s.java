package com.yunke.common.net;
public class s implements com.yunke.net.c {

    public s()
    {
        return;
    }

    public void a(retrofit2.Call p3, retrofit2.Response p4, com.yunke.net.b p5)
    {
        String v0_6 = p4.raw().code();
        if (v0_6 < 300) {
            if (p4.body() != null) {
                com.yunke.entity.YunkeStatusEntity v3_14 = ((com.yunke.entity.YunkeStatusEntity) p4.body()).getCode();
                String vtmp10 = ((com.yunke.entity.YunkeStatusEntity) p4.body()).getStatus();
                if ((!"10000".equals(v3_14)) && ((!"200".equals(vtmp10)) && (!"200".equals(v3_14)))) {
                    if (!"90001".equals(v3_14)) {
                        if (!"90002".equals(v3_14)) {
                            if (!"90003".equals(v3_14)) {
                                if (!"90005".equals(v3_14)) {
                                    p5.onError(((com.yunke.entity.YunkeStatusEntity) p4.body()));
                                    return;
                                } else {
                                    com.yunke.common.i.c().d("您已被企业解绑。");
                                    return;
                                }
                            } else {
                                com.yunke.common.i.c().d("用户不存在，请登录。");
                                return;
                            }
                        } else {
                            com.yunke.entity.YunkeStatusEntity v3_23 = p4.raw().request();
                            String v4_10 = v3_23.url().toString();
                            com.yunke.entity.YunkeStatusEntity v3_25 = v3_23.headers().toString();
                            String v5_2 = new StringBuilder();
                            v5_2.append("IMEI: ");
                            v5_2.append(com.yunke.common.utils.y.g(com.yunke.common.i.c().a()).e());
                            String v5_3 = v5_2.toString();
                            String v0_21 = new StringBuilder();
                            v0_21.append(v4_10);
                            v0_21.append("\n");
                            v0_21.append(v3_25);
                            v0_21.append("\n");
                            v0_21.append(v5_3);
                            com.yunke.util.j.c("wxz", v0_21.toString());
                            com.yunke.common.i.c().d("您的账号在其他设备登录，请重新登录。");
                            return;
                        }
                    } else {
                        com.yunke.common.i.c().d("公司验证失败。");
                        return;
                    }
                } else {
                    if (!(p4.body() instanceof com.yunke.entity.YunkeDataEntity)) {
                        p5.onSuccess(((com.yunke.entity.YunkeStatusEntity) p4.body()));
                        return;
                    } else {
                        if (((com.yunke.entity.YunkeDataEntity) p4.body()).getData() != null) {
                            p5.onSuccess(((com.yunke.entity.YunkeStatusEntity) p4.body()));
                            return;
                        } else {
                            p5.onError(((com.yunke.entity.YunkeStatusEntity) p4.body()));
                            return;
                        }
                    }
                }
            } else {
                p5.netFail(p3, "body 为null");
                return;
            }
        } else {
            String v4_5 = new StringBuilder();
            v4_5.append("code : ");
            v4_5.append(v0_6);
            p5.netFail(p3, v4_5.toString());
            return;
        }
    }
}

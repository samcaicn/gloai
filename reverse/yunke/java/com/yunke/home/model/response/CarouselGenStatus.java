package com.yunke.home.model.response;
public final class CarouselGenStatus {
    public static final int FAILED = 254;
    public static final int FINISHED = 2;
    public static final int GENERATING = 1;
    public static final com.yunke.home.model.response.CarouselGenStatus INSTANCE;

    static CarouselGenStatus()
    {
        com.yunke.home.model.response.CarouselGenStatus.INSTANCE = new com.yunke.home.model.response.CarouselGenStatus();
        return;
    }

    private CarouselGenStatus()
    {
        return;
    }

    public final String cardText(com.yunke.home.model.response.HBCarouselState p3)
    {
        int v1;
        String v0 = 0;
        if (p3 == null) {
            v1 = 0;
        } else {
            v1 = p3.getGen_status();
        }
        String v2_3 = this.label(v1);
        if (v2_3 != null) {
            if (p3 != null) {
                v0 = p3.getGen_progress();
            }
            if (v0 == null) {
                v0 = "";
            }
            if (v0.length() != 0) {
                StringBuilder v3_3 = new StringBuilder();
                v3_3.append(v2_3);
                v3_3.append(" ");
                v3_3.append(v0);
                return v3_3.toString();
            } else {
                return v2_3;
            }
        } else {
            return 0;
        }
    }

    public final String label(Integer p2)
    {
        if ((p2 == null) || (p2.intValue() != 1)) {
            if ((p2 == null) || (p2.intValue() != 2)) {
                if ((p2 == null) || (p2.intValue() != -2)) {
                    if ((p2 != null) && (p2.intValue() != 0)) {
                        String v1_5 = new StringBuilder;
                        v1_5();
                        v1_5.append("未知(");
                        v1_5.append(p2);
                        v1_5.append(")");
                        return v1_5.toString();
                    } else {
                        return 0;
                    }
                } else {
                    return "脚本生成失败";
                }
            } else {
                return "脚本生成结束";
            }
        } else {
            return "脚本生成中";
        }
    }
}

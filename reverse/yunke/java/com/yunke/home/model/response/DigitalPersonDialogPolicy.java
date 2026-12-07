package com.yunke.home.model.response;
public final class DigitalPersonDialogPolicy {
    public static final com.yunke.home.model.response.DigitalPersonDialogPolicy INSTANCE;

    static DigitalPersonDialogPolicy()
    {
        com.yunke.home.model.response.DigitalPersonDialogPolicy.INSTANCE = new com.yunke.home.model.response.DigitalPersonDialogPolicy();
        return;
    }

    private DigitalPersonDialogPolicy()
    {
        return;
    }

    private final String carouselGenText(com.yunke.home.model.response.HBCarouselInfo p3)
    {
        String v2_0 = 0;
        if (p3 != null) {
            int v0_0 = p3.getConfig_enable();
            if ((v0_0 == 0) || (v0_0.intValue() != 1)) {
                p3 = 0;
            }
            if (p3 != null) {
                v2_0 = com.yunke.home.model.response.CarouselGenStatus.INSTANCE.cardText(p3.getState());
            }
        }
        return v2_0;
    }

    private final kotlin.Pair parseProgress(String p8)
    {
        this = 0;
        if (p8 != null) {
            Integer v8_1 = kotlin.text.StringsKt__StringsKt.z0(p8, new String[] {"/"}), 0, 0, 6, 0);
            if (v8_1 != null) {
                if (v8_1.size() == 2) {
                    Integer v0_5 = kotlin.text.s.l(((String) v8_1.get(0)));
                    if (v0_5 != null) {
                        Integer v8_4 = kotlin.text.s.l(((String) v8_1.get(1)));
                        if ((v8_4 != null) && (v8_4.intValue() > 0)) {
                            this = kotlin.f.a(v0_5, v8_4);
                        }
                    }
                } else {
                    return 0;
                }
            }
        }
        return this;
    }

    public final com.yunke.home.model.response.DigitalPersonDialogDisplay resolve(com.yunke.home.model.response.HBExternalRoomInfo p20, com.yunke.home.model.response.HBCarouselInfo p21)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "roomInfo");
        String v2_1 = p20.getPush_status();
        if (v2_1 != null) {
            if (v2_1 == 1) {
                return new com.yunke.home.model.response.DigitalPersonDialogDisplay(com.yunke.home.model.response.DigitalPersonDialogStatus.WAITING, "待推流", "合成完毕", com.yunke.home.R$drawable.img_digital_operation_end, 1, "开始推流", com.yunke.home.model.response.DigitalPersonAction.START_PUSH, "取消合成", com.yunke.home.model.response.DigitalPersonAction.CANCEL_MERGE, 0, 512, 0);
            } else {
                if (v2_1 == 2) {
                    return new com.yunke.home.model.response.DigitalPersonDialogDisplay(com.yunke.home.model.response.DigitalPersonDialogStatus.STARTING, "开始推流", "开始推流...", com.yunke.home.R$drawable.img_digital_operation_end, 1, "关闭推流", com.yunke.home.model.response.DigitalPersonAction.STOP_LIVE, 0, 0, 0, 896, 0);
                } else {
                    if (v2_1 == 3) {
                        return new com.yunke.home.model.response.DigitalPersonDialogDisplay(com.yunke.home.model.response.DigitalPersonDialogStatus.STREAMING, "推流中", "推流中...", com.yunke.home.R$drawable.img_digital_operation_living, 1, "关闭推流", com.yunke.home.model.response.DigitalPersonAction.STOP_LIVE, 0, 0, 0, 896, 0);
                    } else {
                        return new com.yunke.home.model.response.DigitalPersonDialogDisplay(com.yunke.home.model.response.DigitalPersonDialogStatus.ABNORMAL, "直播间异常", "请关播", com.yunke.home.R$drawable.img_digital_merging, 0, "关播", com.yunke.home.model.response.DigitalPersonAction.STOP_LIVE, 0, 0, 0, 896, 0);
                    }
                }
            }
        } else {
            if (!com.yunke.home.model.response.StreamPushStatus.INSTANCE.isNotStartedDisplay(v2_1, p20.getRoom_id(), com.yunke.home.model.response.DigitalPersonListPolicy.INSTANCE.isCarouselBusy(p21))) {
                String v6_6;
                String v2_3 = this.carouselGenText(p21);
                if (v2_3 != null) {
                    v6_6 = v2_3;
                } else {
                    v6_6 = "预计需要1-3分钟，请耐心等待...";
                }
                String v5_0 = 0;
                if (v2_3 != null) {
                    if (p21 != null) {
                        com.yunke.home.model.response.HBCarouselState v1_1 = p21.getState();
                        if (v1_1 != null) {
                            v5_0 = v1_1.getGen_progress();
                        }
                    }
                    v5_0 = this.parseProgress(v5_0);
                }
                return new com.yunke.home.model.response.DigitalPersonDialogDisplay(com.yunke.home.model.response.DigitalPersonDialogStatus.COMPOSING, "合成中", v6_6, com.yunke.home.R$drawable.img_digital_merging, 0, "取消合成", com.yunke.home.model.response.DigitalPersonAction.CANCEL_MERGE, 0, 0, v5_0, 384, 0);
            } else {
                return new com.yunke.home.model.response.DigitalPersonDialogDisplay(com.yunke.home.model.response.DigitalPersonDialogStatus.NOT_STARTED, "开播设置", "合成画面后才能开播哦", com.yunke.home.R$drawable.img_digital_operation_start, 0, "开始合成", com.yunke.home.model.response.DigitalPersonAction.START_MERGE, 0, 0, 0, 896, 0);
            }
        }
    }
}

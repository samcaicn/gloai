package com.yunke.live.business;
public final class i {
    public static final com.yunke.live.business.i a;
    public static final kotlinx.coroutines.flow.q b;
    public static final kotlinx.coroutines.flow.q c;
    public static final kotlinx.coroutines.flow.q d;

    static i()
    {
        com.yunke.live.business.i.a = new com.yunke.live.business.i();
        com.yunke.live.business.i.b = kotlinx.coroutines.flow.z.a(new com.yunke.live.business.h(1065353216));
        com.yunke.live.business.i.c = kotlinx.coroutines.flow.z.a(Boolean.FALSE);
        com.yunke.live.business.i.d = kotlinx.coroutines.flow.z.a(new com.yunke.live.business.h(1065353216));
        return;
    }

    private i()
    {
        return;
    }

    public final void a(boolean p2)
    {
        com.yunke.live.business.h v2_2;
        if (p2 == null) {
            v2_2 = new com.yunke.live.business.h(0);
        } else {
            v2_2 = new com.yunke.live.business.h(1065353216);
        }
        com.yunke.live.business.i.d.setValue(v2_2);
        return;
    }

    public final kotlinx.coroutines.flow.y b()
    {
        return com.yunke.live.business.i.d;
    }

    public final kotlinx.coroutines.flow.y c()
    {
        return com.yunke.live.business.i.b;
    }

    public final declared_synchronized void d()
    {
        String v1_2 = com.yunke.live.business.HeadsetDetectionManager.a.e();
        Object[] v2_3 = new StringBuilder();
        v2_3.append("onHeadsetChanged：");
        v2_3.append(v1_2);
        Object[] v2_1 = new Object[0];
        timber.log.Timber.a.a(v2_3.toString(), v2_1);
        this.g();
        return;
    }

    public final declared_synchronized void e(boolean p4)
    {
        Object[] v1_1 = new StringBuilder();
        v1_1.append("onInteractionPlayChanged：");
        v1_1.append(p4);
        Object[] v1_3 = new Object[0];
        timber.log.Timber.a.a(v1_1.toString(), v1_3);
        this.g();
        return;
    }

    public final declared_synchronized void f(boolean p4)
    {
        Object[] v1_1 = new StringBuilder();
        v1_1.append("onRecordStateChanged：");
        v1_1.append(p4);
        Object[] v1_3 = new Object[0];
        timber.log.Timber.a.a(v1_1.toString(), v1_3);
        this.g();
        return;
    }

    public final void g()
    {
        kotlinx.coroutines.flow.q v5_0 = timber.log.Timber.a;
        com.yunke.live.business.h v0_0 = com.yunke.live.YKLiveService.Companion;
        com.yunke.live.business.h v1_4 = v0_0.getInstance().isInteractionAudioPlaying();
        Object[] v2_2 = new StringBuilder();
        v2_2.append("isInteractionAudioPlaying:");
        v2_2.append(v1_4);
        StringBuilder v3_0 = new Object[0];
        v5_0.a(v2_2.toString(), v3_0);
        if (!v0_0.getInstance().isInteractionAudioPlaying()) {
            if ((!com.yunke.base.utils.i.a(com.yunke.base.YKAppContext.Companion.getContext())) && (!com.yunke.base.utils.DeviceBrandUtil.a.h())) {
                if (!v0_0.getInstance().isAudioHookStart()) {
                    com.yunke.live.business.i.b.setValue(new com.yunke.live.business.h(1065353216));
                    return;
                } else {
                    com.yunke.live.business.i.b.setValue(new com.yunke.live.business.h(0));
                    return;
                }
            } else {
                com.yunke.live.business.i.b.setValue(new com.yunke.live.business.h(1065353216));
                return;
            }
        } else {
            if ((!com.yunke.base.utils.i.a(com.yunke.base.YKAppContext.Companion.getContext())) && (!com.yunke.base.utils.DeviceBrandUtil.a.h())) {
                if (!v0_0.getInstance().isAudioHookStart()) {
                    com.yunke.live.business.i.b.setValue(new com.yunke.live.business.h(1065353216));
                    return;
                } else {
                    com.yunke.live.business.i.b.setValue(new com.yunke.live.business.h(0));
                    return;
                }
            } else {
                com.yunke.live.business.h v0_11 = com.yunke.api.live.LiveConfig.a;
                com.yunke.live.business.h v1_10 = v0_11.w();
                StringBuilder v3_4 = new StringBuilder();
                v3_4.append("mainChannelVolume = ");
                v3_4.append(v1_10);
                Object[] v2_3 = new Object[0];
                v5_0.a(v3_4.toString(), v2_3);
                com.yunke.live.business.i.b.setValue(new com.yunke.live.business.h(v0_11.w()));
                return;
            }
        }
    }
}

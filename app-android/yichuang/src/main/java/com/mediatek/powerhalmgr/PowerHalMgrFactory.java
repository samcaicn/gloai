package com.mediatek.powerhalmgr;

import java.lang.reflect.Constructor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public class PowerHalMgrFactory {
    private static PowerHalMgrFactory sInstance;
    private static Object lock = new Object();
    protected static PowerHalMgr sPowerHalMgr = null;

    public static PowerHalMgrFactory getInstance() {
        PowerHalMgrFactory powerHalMgrFactory;
        synchronized (lock) {
            if (sInstance == null) {
                try {
                    Class<?> clazz = Class.forName("com.mediatek.powerhalmgr.PowerHalMgrFactoryImpl", false, null);
                    Constructor constructor = clazz.getConstructor(new Class[0]);
                    sInstance = (PowerHalMgrFactory) constructor.newInstance(new Object[0]);
                } catch (Exception e) {
                    sInstance = new PowerHalMgrFactory();
                }
            }
            powerHalMgrFactory = sInstance;
        }
        return powerHalMgrFactory;
    }

    public PowerHalMgr makePowerHalMgr() {
        if (sPowerHalMgr == null) {
            PowerHalMgr powerHalMgr = new PowerHalMgr();
            sPowerHalMgr = powerHalMgr;
            return powerHalMgr;
        }
        return sPowerHalMgr;
    }
}

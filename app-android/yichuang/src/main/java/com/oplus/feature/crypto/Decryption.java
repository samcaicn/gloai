package com.oplus.feature.crypto;

import com.oplus.module.loader.Module;
import system.ext.module.loader.ModuleLoader;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class Decryption {
    private static volatile Decryption sInstance;

    private Decryption() {
    }

    public static Decryption getInstance() {
        if (sInstance == null) {
            synchronized (Decryption.class) {
                if (sInstance == null) {
                    sInstance = new Decryption();
                }
            }
        }
        return sInstance;
    }

    public String decrypt(String data, String version) {
        IDecryption decryption = (IDecryption) ModuleLoader.type(IDecryption.class).module(Module.MODULE_CRYPTO).base(this).registerDummy(new Decryption$$ExternalSyntheticLambda0()).create();
        return decryption.decrypt(data, version);
    }

    public int decrypt(int data, String version) {
        IDecryption decryption = (IDecryption) ModuleLoader.type(IDecryption.class).module(Module.MODULE_CRYPTO).base(this).registerDummy(new Decryption$$ExternalSyntheticLambda0()).create();
        return decryption.decrypt(data, version);
    }
}

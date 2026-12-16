package com.bytedance.geckox.settings;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.Constants;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoGlobalConfig;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.annotation.GeckoRegister;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.spi.GeckoServiceManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class GeckoRegisterManager {
    public static void registerDirAndCustomParams(Context context) {
        Set services;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        GeckoGlobalConfig globalConfig = GeckoGlobalManager.inst().getGlobalConfig();
        if (globalConfig == null || (services = GeckoServiceManager.inst().getServices(IGeckoRegister.class)) == null || services.isEmpty()) {
            return;
        }
        GeckoLogger.d(GeckoClient.TAG, "gecko register start,register count:" + services.size());
        long currentTimeMillis = System.currentTimeMillis();
        GeckoGlobalConfig.ENVType env = globalConfig.getEnv();
        Iterator it = services.iterator();
        while (it.hasNext()) {
            register(context2, env, (IGeckoRegister) ZeusTransformUtils.preCheckCast(it.next(), IGeckoRegister.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        GeckoLogger.d(GeckoClient.TAG, "gecko register finish,time cost:" + (System.currentTimeMillis() - currentTimeMillis));
    }

    public static Pair<String, Boolean> register(Context context, GeckoGlobalConfig.ENVType eNVType, IGeckoRegister iGeckoRegister) {
        boolean z;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        IGeckoRegister iGeckoRegister2 = (IGeckoRegister) ZeusTransformUtils.wrapperContextForParams(iGeckoRegister, IGeckoRegister.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        GeckoRegister geckoRegister = (GeckoRegister) ZeusTransformUtils.preCheckCast(iGeckoRegister2.getClass().getAnnotation(GeckoRegister.class), GeckoRegister.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (geckoRegister == null) {
            GeckoLogger.w(GeckoClient.TAG, "gecko register failed,reason:GeckoRegister is invalid.env is " + eNVType.name() + ",register class is " + iGeckoRegister2.getClass().getName());
            return null;
        }
        String testAccessKey = geckoRegister.testAccessKey();
        String boeAccessKey = geckoRegister.boeAccessKey();
        String prodAccessKey = geckoRegister.prodAccessKey();
        int i = AnonymousClass1.$SwitchMap$com$bytedance$geckox$GeckoGlobalConfig$ENVType[eNVType.ordinal()];
        if (i == 2) {
            testAccessKey = prodAccessKey;
        } else if (i == 3) {
            testAccessKey = boeAccessKey;
        }
        if (TextUtils.isEmpty(testAccessKey)) {
            GeckoLogger.w(GeckoClient.TAG, "gecko register failed,reason:access key is empty.env is " + eNVType.name() + ",register class is " + iGeckoRegister2.getClass().getName());
            return null;
        }
        Map<String, OptionCheckUpdateParams.CustomValue> registerCustomParams = iGeckoRegister2.registerCustomParams();
        if (registerCustomParams == null || registerCustomParams.isEmpty()) {
            z = false;
        } else {
            z = registerCustomParams.containsKey(Constants.CUSTOM_KEY_BUSINESS_VERSION);
            GeckoGlobalManager.inst().registerCustomParams(testAccessKey, registerCustomParams);
        }
        String registerRootDir = iGeckoRegister2.registerRootDir(context2);
        if (TextUtils.isEmpty(registerRootDir)) {
            GeckoLogger.w(GeckoClient.TAG, "gecko register failed,reason:root dir is empty.env is " + eNVType.name() + ",register class is " + iGeckoRegister2.getClass().getName());
        } else {
            GeckoGlobalManager.inst().registerAccessKey2Dir(testAccessKey, registerRootDir);
        }
        return new Pair<>(testAccessKey, Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bytedance.geckox.settings.GeckoRegisterManager$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$bytedance$geckox$GeckoGlobalConfig$ENVType;

        static {
            int[] iArr = new int[GeckoGlobalConfig.ENVType.values().length];
            $SwitchMap$com$bytedance$geckox$GeckoGlobalConfig$ENVType = iArr;
            try {
                iArr[GeckoGlobalConfig.ENVType.DEV.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$bytedance$geckox$GeckoGlobalConfig$ENVType[GeckoGlobalConfig.ENVType.PROD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$bytedance$geckox$GeckoGlobalConfig$ENVType[GeckoGlobalConfig.ENVType.BOE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }
}

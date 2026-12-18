package com.bytedance.android.openlive.utils;

import android.app.Application;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.reflect.ReflectUtils;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.behavior.a_;
import com.lynx.tasm.behavior.b_;
import com.lynx.tasm.behavior.j;
import com.lynx.tasm.behavior.ui.LynxFlattenUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.d_;
import com.lynx.tasm.f_;
import com.lynx.tasm.ui.image.FlattenUIImage;
import com.lynx.tasm.ui.image.UIImage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LynxInitializer {
    public static void initialize(Application application, boolean z) {
        Application application2 = (Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LynxEnv.e().a(application2, new f() { // from class: com.bytedance.android.openlive.utils.LynxInitializer.1
            @Override // com.lynx.tasm.f
            public void loadLibrary(String str) throws UnsatisfiedLinkError {
                System.loadLibrary(str);
            }
        }, new LynxTemplateProvider(application2), new b() { // from class: com.bytedance.android.openlive.utils.LynxInitializer.2
            @Override // com.lynx.tasm.behavior.b
            public List<a> create() {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new a("image", true) { // from class: com.bytedance.android.openlive.utils.LynxInitializer.2.1
                    @Override // com.lynx.tasm.behavior.a
                    public LynxUI createUI(j jVar) {
                        return new UIImage((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    }

                    @Override // com.lynx.tasm.behavior.a
                    public LynxFlattenUI createFlattenUI(j jVar) {
                        return new FlattenUIImage((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    }
                });
                return arrayList;
            }
        }, new d() { // from class: com.bytedance.android.openlive.utils.LynxInitializer.3
        });
        LynxEnv.e().h(z);
        LynxEnv.e().a((com.lynx.tasm.behavior.ui.a_.b) new com.lynx.tasm.ui.image.b());
        LynxEnv.e().j(false);
        try {
            ReflectUtils.getMethod(LynxEnv.class, "enableDevtool", new Class[]{Boolean.TYPE}).invoke(LynxEnv.e(), true);
        } catch (IllegalAccessException | NullPointerException | InvocationTargetException e) {
            e.printStackTrace();
        }
        try {
            ReflectUtils.getMethod(LynxEnv.class, "enableLynxDebug", new Class[]{Boolean.TYPE}).invoke(LynxEnv.e(), true);
        } catch (IllegalAccessException | NullPointerException | InvocationTargetException e2) {
            e2.printStackTrace();
        }
    }
}

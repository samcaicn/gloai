package com.lynx.tasm.navigator;

import android.content.Context;
import com.lynx.jsbridge.LynxMethod;
import com.lynx.jsbridge.LynxModule;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.utils.k;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class NavigationModule extends LynxModule {
    public static String NAME = "NavigationModule";

    public NavigationModule(Context context) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
    }

    public NavigationModule(Context context, Object obj) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), obj);
    }

    @LynxMethod
    public void registerRoute(ReadableMap readableMap) {
        k.a(new Runnable(this, (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, "com.byted.broadcast.lite")) { // from class: com.lynx.tasm.navigator.NavigationModule.1
            final /* synthetic */ ReadableMap a;
            final /* synthetic */ NavigationModule b;

            {
                ReadableMap readableMap2 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(r4, ReadableMap.class, "com.byted.broadcast.lite");
                this.b = this;
                this.a = readableMap2;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.a().a(this.a);
            }
        });
    }

    @LynxMethod
    public void navigateTo(String str, ReadableMap readableMap) {
        k.a(new Runnable(this, (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, "com.byted.broadcast.lite"), str) { // from class: com.lynx.tasm.navigator.NavigationModule.2
            final /* synthetic */ ReadableMap a;
            final /* synthetic */ String b;
            final /* synthetic */ NavigationModule c;

            {
                ReadableMap readableMap2 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(r4, ReadableMap.class, "com.byted.broadcast.lite");
                this.c = this;
                this.a = readableMap2;
                this.b = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                HashMap hashMap = new HashMap();
                ReadableMap readableMap2 = this.a;
                if (readableMap2 != null) {
                    hashMap = readableMap2.toHashMap();
                }
                c.a().a(this.b, hashMap);
            }
        });
    }

    @LynxMethod
    public void replace(String str, ReadableMap readableMap) {
        k.a(new Runnable(this, (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, "com.byted.broadcast.lite"), str) { // from class: com.lynx.tasm.navigator.NavigationModule.3
            final /* synthetic */ ReadableMap a;
            final /* synthetic */ String b;
            final /* synthetic */ NavigationModule c;

            {
                ReadableMap readableMap2 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(r4, ReadableMap.class, "com.byted.broadcast.lite");
                this.c = this;
                this.a = readableMap2;
                this.b = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                HashMap hashMap = new HashMap();
                ReadableMap readableMap2 = this.a;
                if (readableMap2 != null) {
                    hashMap = readableMap2.toHashMap();
                }
                c.a().b(this.b, hashMap);
            }
        });
    }

    @LynxMethod
    public void goBack() {
        k.a(new Runnable() { // from class: com.lynx.tasm.navigator.NavigationModule.4
            @Override // java.lang.Runnable
            public void run() {
                c.a().b();
            }
        });
    }

    @LynxMethod
    public String getString() {
        return NAME;
    }
}

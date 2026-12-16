package com.lynx.jsbridge;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.jsbridge.e;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.provider.j;
import com.lynx.tasm.utils.i;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class NetworkingModule extends LynxModule implements e.a {
    private static final String DATA = "data";
    private static final String DATATYPE = "dataType";
    private static final String HEADER = "header";
    private static final String METHOD = "method";
    public static final String NAME = "NetworkingModule";
    private static final String RESPONSETYPE = "responseType";
    private static final String STATUSCODE = "statusCode";
    private static final String URL = "url";
    private WeakReference<Handler> mHandler;

    @Override // com.lynx.jsbridge.e.a
    public void handleMsg(Message message) {
    }

    public NetworkingModule(Context context) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.mHandler = new WeakReference<>(new e(Looper.getMainLooper(), this));
    }

    @LynxMethod
    public void request(ReadableMap readableMap, Callback callback) {
        ReadableMap readableMap2 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.mHandler.get() != null) {
            ((Handler) ZeusTransformUtils.preCheckCast(this.mHandler.get(), Handler.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).post(new Runnable(this, readableMap2, callback2) { // from class: com.lynx.jsbridge.NetworkingModule.1
                final /* synthetic */ ReadableMap a;
                final /* synthetic */ Callback b;
                final /* synthetic */ NetworkingModule c;

                {
                    ReadableMap readableMap3 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap2, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    Callback callback3 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback2, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    this.c = this;
                    this.a = readableMap3;
                    this.b = callback3;
                }

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        j h = LynxEnv.e().h();
                        com.lynx.tasm.provider.d dVar = new com.lynx.tasm.provider.d(this.a.getString("url"));
                        if (this.a.hasKey(NetworkingModule.METHOD)) {
                            dVar.a(this.a.getString(NetworkingModule.METHOD));
                        }
                        if (this.a.hasKey(NetworkingModule.DATATYPE)) {
                            dVar.b(this.a.getString(NetworkingModule.DATATYPE));
                        }
                        if (this.a.hasKey(NetworkingModule.RESPONSETYPE)) {
                            dVar.c(this.a.getString(NetworkingModule.RESPONSETYPE));
                        }
                        if (this.a.hasKey(NetworkingModule.DATA)) {
                            dVar.d(this.a.getDynamic(NetworkingModule.DATA).f());
                        }
                        if (this.a.hasKey("header")) {
                            try {
                                HashMap hashMap = new HashMap();
                                JSONObject jSONObject = new JSONObject(this.a.getString("header"));
                                Iterator<String> keys = jSONObject.keys();
                                while (keys.hasNext()) {
                                    String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                                    hashMap.put(str, jSONObject.getString(str));
                                }
                                dVar.a(hashMap);
                            } catch (Throwable unused) {
                            }
                        }
                        h.a(dVar, new com.lynx.tasm.provider.c() { // from class: com.lynx.jsbridge.NetworkingModule.1.1
                            public void a(com.lynx.tasm.provider.e eVar) {
                                JSONObject jSONObject2 = new JSONObject();
                                try {
                                    jSONObject2.put(NetworkingModule.STATUSCODE, eVar.a());
                                    jSONObject2.put("header", eVar.c().toString());
                                    jSONObject2.put(NetworkingModule.DATA, i.a(eVar.d()));
                                    AnonymousClass1.this.b.invoke(jSONObject2.toString());
                                } catch (Exception e) {
                                    AnonymousClass1.this.b.invoke(e.toString());
                                }
                            }

                            public void b(com.lynx.tasm.provider.e eVar) {
                                AnonymousClass1.this.b.invoke(eVar.b());
                            }
                        });
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        }
    }
}

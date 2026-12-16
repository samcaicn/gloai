package com.bytedance.android.annie.bridge.method;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.android.annie.bridge.method.abs.AbsGetStorageItemMethod;
import com.bytedance.android.annie.bridge.method.abs.AbsRemoveStorageItemMethod;
import com.bytedance.android.annie.bridge.method.abs.AbsSetStorageItemMethod;
import com.bytedance.android.annie.bridge.method.abs.GetStorageItemParamModel;
import com.bytedance.android.annie.bridge.method.abs.GetStorageItemResultModel;
import com.bytedance.android.annie.bridge.method.abs.RemoveStorageItemParamModel;
import com.bytedance.android.annie.bridge.method.abs.RemoveStorageItemResultModel;
import com.bytedance.android.annie.bridge.method.abs.SetStorageItemParamModel;
import com.bytedance.android.annie.bridge.method.abs.SetStorageItemResultModel;
import com.google.gson.Gson;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.o;

/* compiled from: StorageMethods.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003\u0010\u0011\u0012B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0004H\u0002J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0004H\u0002J\u0012\u0010\r\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000e\u001a\u00020\u0004H\u0002J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\u0001H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/annie/bridge/method/StorageMethods;", "", "()V", "KEY_PREFIX", "", "getSpName", "property", "Landroid/content/SharedPreferences;", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "biz", "propertyEditor", "Landroid/content/SharedPreferences$Editor;", "unwrapValue", "value", "wrapValueWithType", "GetStorageItemMethod", "RemoveStorageItemMethod", "SetStorageItemMethod", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.bridge.method.ag, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class StorageMethods {

    /* renamed from: a, reason: collision with root package name */
    public static final StorageMethods f1115a = new StorageMethods();

    /* JADX INFO: Access modifiers changed from: private */
    public final String a() {
        return "js_kv_methods_20191113";
    }

    private StorageMethods() {
    }

    /* compiled from: StorageMethods.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\tH\u0094\u0002¨\u0006\n"}, d2 = {"Lcom/bytedance/android/annie/bridge/method/StorageMethods$GetStorageItemMethod;", "Lcom/bytedance/android/annie/bridge/method/abs/AbsGetStorageItemMethod;", "Lcom/bytedance/android/annie/bridge/method/abs/GetStorageItemParamModel;", "Lcom/bytedance/android/annie/bridge/method/abs/GetStorageItemResultModel;", "()V", "invoke", "", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.bridge.method.ag$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a extends AbsGetStorageItemMethod<GetStorageItemParamModel, GetStorageItemResultModel> {
        public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
            a((GetStorageItemParamModel) ZeusTransformUtils.preCheckCast(obj, GetStorageItemParamModel.class, "com.byted.broadcast.lite"), gVar);
        }

        public void a(GetStorageItemParamModel getStorageItemParamModel, com.bytedance.ies.web.jsbridge2.g gVar) {
            Object a2;
            kotlin.jvm.internal.l.d(getStorageItemParamModel, "params");
            kotlin.jvm.internal.l.d(gVar, "context");
            GetStorageItemResultModel getStorageItemResultModel = new GetStorageItemResultModel();
            String f1080a = getStorageItemParamModel.getF1080a();
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(getStorageItemParamModel.getF1080a(), CharSequence.class, "com.byted.broadcast.lite");
            if (charSequence == null || kotlin.e.n.a(charSequence)) {
                finishWithFailure();
                return;
            }
            String f1081b = getStorageItemParamModel.getF1081b();
            if (f1081b == null) {
                f1081b = StorageMethods.f1115a.a();
            }
            SharedPreferences b2 = StorageMethods.f1115a.b(gVar, f1081b);
            getStorageItemResultModel.a(GetStorageItemResultModel.a.Success);
            String string = b2.getString(f1080a, null);
            if (string != null && (a2 = StorageMethods.f1115a.a(string)) != null) {
                getStorageItemResultModel.a(a2);
            }
            getStorageItemResultModel.a("SUCCESS");
            finishWithResult(getStorageItemResultModel);
        }
    }

    /* compiled from: StorageMethods.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\tH\u0094\u0002¨\u0006\n"}, d2 = {"Lcom/bytedance/android/annie/bridge/method/StorageMethods$RemoveStorageItemMethod;", "Lcom/bytedance/android/annie/bridge/method/abs/AbsRemoveStorageItemMethod;", "Lcom/bytedance/android/annie/bridge/method/abs/RemoveStorageItemParamModel;", "Lcom/bytedance/android/annie/bridge/method/abs/RemoveStorageItemResultModel;", "()V", "invoke", "", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.bridge.method.ag$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b extends AbsRemoveStorageItemMethod<RemoveStorageItemParamModel, RemoveStorageItemResultModel> {
        public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
            a((RemoveStorageItemParamModel) ZeusTransformUtils.preCheckCast(obj, RemoveStorageItemParamModel.class, "com.byted.broadcast.lite"), gVar);
        }

        public void a(RemoveStorageItemParamModel removeStorageItemParamModel, com.bytedance.ies.web.jsbridge2.g gVar) {
            kotlin.jvm.internal.l.d(removeStorageItemParamModel, "params");
            kotlin.jvm.internal.l.d(gVar, "context");
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(removeStorageItemParamModel.getF1096a(), CharSequence.class, "com.byted.broadcast.lite");
            if (charSequence == null || kotlin.e.n.a(charSequence)) {
                finishWithFailure();
                return;
            }
            String f1096a = removeStorageItemParamModel.getF1096a();
            String f1097b = removeStorageItemParamModel.getF1097b();
            if (f1097b == null) {
                f1097b = StorageMethods.f1115a.a();
            }
            RemoveStorageItemResultModel removeStorageItemResultModel = new RemoveStorageItemResultModel();
            removeStorageItemResultModel.a(RemoveStorageItemResultModel.a.Success);
            removeStorageItemResultModel.a("SUCCESS");
            if (StorageMethods.f1115a.a(gVar, f1097b).remove(f1096a).commit()) {
                finishWithResult(removeStorageItemResultModel);
            } else {
                finishWithFailure();
            }
        }
    }

    /* compiled from: StorageMethods.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\tH\u0094\u0002¨\u0006\n"}, d2 = {"Lcom/bytedance/android/annie/bridge/method/StorageMethods$SetStorageItemMethod;", "Lcom/bytedance/android/annie/bridge/method/abs/AbsSetStorageItemMethod;", "Lcom/bytedance/android/annie/bridge/method/abs/SetStorageItemParamModel;", "Lcom/bytedance/android/annie/bridge/method/abs/SetStorageItemResultModel;", "()V", "invoke", "", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.bridge.method.ag$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c extends AbsSetStorageItemMethod<SetStorageItemParamModel, SetStorageItemResultModel> {
        public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
            a((SetStorageItemParamModel) ZeusTransformUtils.preCheckCast(obj, SetStorageItemParamModel.class, "com.byted.broadcast.lite"), gVar);
        }

        public void a(SetStorageItemParamModel setStorageItemParamModel, com.bytedance.ies.web.jsbridge2.g gVar) {
            kotlin.jvm.internal.l.d(setStorageItemParamModel, "params");
            kotlin.jvm.internal.l.d(gVar, "context");
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(setStorageItemParamModel.getF1037a(), CharSequence.class, "com.byted.broadcast.lite");
            if (charSequence == null || kotlin.e.n.a(charSequence)) {
                finishWithFailure();
                return;
            }
            String f1039c = setStorageItemParamModel.getF1039c();
            if (f1039c == null) {
                f1039c = StorageMethods.f1115a.a();
            }
            SetStorageItemResultModel setStorageItemResultModel = new SetStorageItemResultModel();
            setStorageItemResultModel.a(SetStorageItemResultModel.a.Success);
            setStorageItemResultModel.a("SUCCESS");
            Object f1038b = setStorageItemParamModel.getF1038b();
            if (f1038b != null) {
                String a2 = StorageMethods.f1115a.a(f1038b);
                if (a2 != null) {
                    if (StorageMethods.f1115a.a(gVar, f1039c).putString(setStorageItemParamModel.getF1037a(), a2).commit()) {
                        finishWithResult(setStorageItemResultModel);
                        return;
                    } else {
                        finishWithFailure();
                        return;
                    }
                }
            }
            finishWithFailure();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SharedPreferences.Editor a(com.bytedance.ies.web.jsbridge2.g gVar, String str) {
        SharedPreferences.Editor edit = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getSharedPreferences(str, 0).edit();
        kotlin.jvm.internal.l.b(edit, "context.context.getShare…text.MODE_PRIVATE).edit()");
        return edit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SharedPreferences b(com.bytedance.ies.web.jsbridge2.g gVar, String str) {
        SharedPreferences sharedPreferences = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getSharedPreferences(str, 0);
        kotlin.jvm.internal.l.b(sharedPreferences, "context.context.getShare…iz, Context.MODE_PRIVATE)");
        return sharedPreferences;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String a(Object obj) {
        Object f;
        String str;
        Gson gson = new Gson();
        try {
            o.a aVar = kotlin.o.a;
            if (ZeusTransformUtils.instanceOf(obj, Boolean.class)) {
                str = gson.toJson(new StorageValue(StorageDataType.Boolean.name(), obj.toString()));
            } else if (ZeusTransformUtils.instanceOf(obj, Integer.class)) {
                str = gson.toJson(new StorageValue(StorageDataType.Int.name(), obj.toString()));
            } else if (ZeusTransformUtils.instanceOf(obj, Double.class)) {
                str = gson.toJson(new StorageValue(StorageDataType.Number.name(), obj.toString()));
            } else if (ZeusTransformUtils.instanceOf(obj, String.class)) {
                str = gson.toJson(new StorageValue(StorageDataType.String.name(), obj.toString()));
            } else if (ZeusTransformUtils.instanceOf(obj, List.class)) {
                String name = StorageDataType.List.name();
                String json = gson.toJson(obj);
                kotlin.jvm.internal.l.b(json, "gson.toJson(value)");
                str = gson.toJson(new StorageValue(name, json));
            } else if (ZeusTransformUtils.instanceOf(obj, Map.class)) {
                String name2 = StorageDataType.Map.name();
                String json2 = gson.toJson(obj);
                kotlin.jvm.internal.l.b(json2, "gson.toJson(value)");
                str = gson.toJson(new StorageValue(name2, json2));
            } else {
                str = "";
            }
            f = kotlin.o.f(str);
        } catch (Throwable th) {
            o.a aVar2 = kotlin.o.a;
            f = kotlin.o.f(kotlin.p.a(th));
        }
        if (kotlin.o.b(f)) {
            f = null;
        }
        return (String) ZeusTransformUtils.preCheckCast(f, String.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object a(String str) {
        Gson gson = new Gson();
        StorageValue storageValue = (StorageValue) ZeusTransformUtils.preCheckCast(gson.fromJson(str, StorageValue.class), StorageValue.class, "com.byted.broadcast.lite");
        String value = storageValue.getValue();
        switch (ah.f1116a[StorageDataType.valueOf(storageValue.getType()).ordinal()]) {
            case 1:
                return Boolean.valueOf(Boolean.parseBoolean(value));
            case 2:
                return Integer.valueOf(Integer.parseInt(value));
            case 3:
                return Double.valueOf(Double.parseDouble(value));
            case 4:
                return value;
            case 5:
                return gson.fromJson(value, List.class);
            case 6:
                return gson.fromJson(value, Map.class);
            default:
                return null;
        }
    }
}

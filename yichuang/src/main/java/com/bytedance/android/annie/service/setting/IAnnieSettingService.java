package com.bytedance.android.annie.service.setting;

import android.content.Context;
import com.bytedance.android.annie.service.IAnnieService;
import com.google.gson.JsonObject;
import kotlin.Metadata;

/* compiled from: IAnnieSettingService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\nH&J\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rH&¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/annie/service/setting/IAnnieSettingService;", "Lcom/bytedance/android/annie/service/IAnnieService;", "updateLocalSetting", "", "context", "Landroid/content/Context;", "name", "", "value", "type", "Ljava/lang/reflect/Type;", "updateSetting", "jsonObject", "Lcom/google/gson/JsonObject;", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.r.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface IAnnieSettingService extends IAnnieService {
    void a(Context context, JsonObject jsonObject);
}

package com.bytedance.android.live.effect.base.setting;

import com.bytedance.android.live.core.setting.SettingKey;
import kotlin.Metadata;

/* compiled from: HookSettingKey.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00028\u0000\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0007J\r\u0010\n\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\u000bJ\r\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u000bJ\u0013\u0010\r\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00028\u0000¢\u0006\u0002\u0010\u000fR\u0012\u0010\b\u001a\u0004\u0018\u00018\u0000X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/live/effect/base/setting/HookSettingKey;", "T", "Lcom/bytedance/android/live/core/setting/SettingKey;", "name", "", "defaultValue", "description", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;)V", "hookValue", "Ljava/lang/Object;", "getHookValue", "()Ljava/lang/Object;", "getValue", "setHookValue", "", "(Ljava/lang/Object;)V", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class HookSettingKey<T> extends SettingKey<T> {
    private T hookValue;

    public HookSettingKey(String str, T t, String str2) {
        super(str, t, str2);
    }

    public final void setHookValue(T hookValue) {
        this.hookValue = hookValue;
    }

    @Override // com.bytedance.android.live.core.setting.SettingKey
    public T getValue() {
        T t = this.hookValue;
        return t != null ? t : (T) super.getValue();
    }

    public final T getHookValue() {
        return this.hookValue;
    }
}

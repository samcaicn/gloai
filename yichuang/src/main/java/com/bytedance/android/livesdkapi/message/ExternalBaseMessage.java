package com.bytedance.android.livesdkapi.message;

import kotlin.Metadata;

/* compiled from: ExternalBaseMessage.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdkapi/message/ExternalBaseMessage;", "Lcom/bytedance/android/livesdkapi/message/BaseMessage;", "()V", "checkValid", "", "getExternalMessageType", "Lcom/bytedance/android/livesdkapi/message/ExternalMessageType;", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class ExternalBaseMessage extends BaseMessage {
    @Override // com.bytedance.android.livesdkapi.message.BaseMessage
    public void checkValid() {
    }

    public abstract ExternalMessageType getExternalMessageType();
}

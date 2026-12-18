package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* compiled from: LinkSettingNotifyMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class cf extends i {

    @SerializedName("settings")
    public List<com.bytedance.android.livesdk.chatroom.g_.a_.r> a = new ArrayList();

    public cf() {
        this.type = MessageType.LINK_SETTING_NOTIFY_MESSAGE;
    }
}

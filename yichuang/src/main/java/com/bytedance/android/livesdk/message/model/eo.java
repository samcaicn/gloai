package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.FlexImageStruct;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.IconBubbleCommand;
import com.bytedance.android.livesdk.message.BehaviourParam;
import com.bytedance.android.livesdk.message.BehaviourParams;
import com.bytedance.android.livesdk.message.MessageFrequentController;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.Text;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* compiled from: ToolbarItemMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class eo extends i {

    @SerializedName("extra")
    public Map<String, String> c;

    @SerializedName("behaviour_params")
    public c f;

    @SerializedName("toolbar_item_id")
    public int a = 0;

    @SerializedName("action_type")
    public int b = 0;

    @SerializedName("message_type")
    public int d = 1;

    @SerializedName("bubble_config")
    public a e = new a();

    /* compiled from: ToolbarItemMessage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class b extends BehaviourParam {
    }

    public eo() {
        this.type = MessageType.TOOLBAR_ITEM_MESSAGE;
    }

    /* compiled from: ToolbarItemMessage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a {
        public static final Text a = new Text();

        @SerializedName("content")
        @Deprecated
        public String b = "";

        @SerializedName("rich_text")
        public Text c = a;

        @SerializedName("scheme_url")
        public String d = "";

        @SerializedName("duration")
        public int e = 3;

        @SerializedName("background_image")
        public FlexImageStruct f;

        @SerializedName("arrow_image")
        public ImageModel g;

        public ImageModel a() {
            FlexImageStruct flexImageStruct = this.f;
            if (flexImageStruct == null || flexImageStruct.getUrlList() == null || this.f.getUrlList().size() <= 0) {
                return null;
            }
            return new ImageModel(this.f.getUri(), this.f.getUrlList());
        }

        public ImageModel b() {
            ImageModel imageModel = this.g;
            if (imageModel == null || imageModel.getUrls() == null || this.g.getUrls().size() <= 0) {
                return null;
            }
            return this.g;
        }
    }

    /* compiled from: ToolbarItemMessage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class c extends BehaviourParams {
        @Override // com.bytedance.android.livesdk.message.BehaviourParams
        public com.bytedance.android.livesdk.ao.c<Map<String, Map<String, Double>>> a() {
            return com.bytedance.android.livesdk.ao.b.fV;
        }
    }

    public boolean a(String str, long j) {
        int i = this.b;
        return (i == 1 || i == 2) && (this.f == null || MessageFrequentController.a.a(str, String.valueOf(j), this.f));
    }

    public IconBubbleCommand a() {
        a aVar = this.e;
        return new IconBubbleCommand(aVar.b, aVar.c != a.a ? aVar.c : null, aVar.d, aVar.e, aVar.a(), aVar.b(), this.b, this.d, this.c);
    }
}

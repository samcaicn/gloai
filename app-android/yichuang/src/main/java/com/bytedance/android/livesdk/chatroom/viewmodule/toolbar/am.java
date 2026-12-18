package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import android.text.TextUtils;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.profit.api.Profit;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager;
import com.bytedance.android.livesdk.chatroom.utils.LiveAdUtils;
import com.bytedance.android.livesdk.config.LiveAnchorOneOffKeys;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.floatview.VideoFloatWindowHelper;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: ToolbarMoreRedDotManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class am {
    private ArrayList<a> a;
    private ArrayList<a> b;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ToolbarMoreRedDotManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public class a {

        @SerializedName("key")
        public String a;

        @SerializedName("version")
        public int b;

        @SerializedName("local_version")
        public int c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ToolbarMoreRedDotManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class b {
        private static am a = new am();
    }

    private am() {
        c();
    }

    public static am a() {
        return b.a;
    }

    private void c() {
        String str = (String) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_GROUP_TOOLBAR_RED_DOT_SETTING.getValue(), String.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.core.b_.a.e("ToolbarMoreRedDotManager", "intRedDotSettingList onlineRedDotStr: " + str);
        ArrayList<a> c = c(str);
        if (c == null || c.size() == 0) {
            return;
        }
        String str2 = (String) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.cB.getValue(), String.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.core.b_.a.e("ToolbarMoreRedDotManager", "intRedDotSettingList localRedDotStr: " + str2);
        ArrayList<a> c2 = c(str2);
        if (c2 != null && c2.size() > 0) {
            Iterator<a> it = c.iterator();
            while (it.hasNext()) {
                a aVar = (a) ZeusTransformUtils.preCheckCast(it.next(), a.class, "com.byted.broadcast.lite");
                a a2 = a(aVar.a, c2);
                if (a2 != null) {
                    aVar.c = a2.c;
                    c2.remove(a2);
                }
            }
        }
        this.a = c;
        this.b = new ArrayList<>();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.am$1] */
    private ArrayList<a> c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return (ArrayList) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.al.h.k().a().fromJson(str, new TypeToken<List<a>>() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.am.1
            }.getType()), ArrayList.class, "com.byted.broadcast.lite");
        } catch (Exception e) {
            e.printStackTrace();
            com.bytedance.android.live.core.b_.a.b("ToolbarMoreRedDotManager", e);
            return null;
        }
    }

    public void a(List<String> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        ArrayList<a> arrayList = this.a;
        if (arrayList == null || arrayList.size() == 0) {
            return;
        }
        ArrayList<a> arrayList2 = this.b;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        if (list2 == null || list2.size() <= 0) {
            return;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            a a2 = a((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite"), this.a);
            if (a(a2)) {
                this.b.add(a2);
            }
        }
        if (b()) {
            com.bytedance.android.live.core.b_.a.e("ToolbarMoreRedDotManager", "intRedDotSettingList sendCommand true: ");
            al.a().a(ToolbarButton.MORE, new com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.j(true));
        }
    }

    public boolean a(String str) {
        com.bytedance.android.live.core.b_.a.e("ToolbarMoreRedDotManager", "showRedDot key: " + str);
        return a(d(str));
    }

    private boolean a(a aVar) {
        return aVar != null && aVar.c < aVar.b;
    }

    public void b(String str) {
        a d = d(str);
        if (d != null) {
            d.c = d.b;
            e();
        }
        d();
    }

    private void d() {
        if (b()) {
            return;
        }
        al.a().a(ToolbarButton.MORE, new com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.j(false));
    }

    private a d(String str) {
        return a(str, this.b);
    }

    private a a(String str, ArrayList<a> arrayList) {
        if (TextUtils.isEmpty(str) || arrayList == null || arrayList.size() <= 0) {
            return null;
        }
        Iterator<a> it = arrayList.iterator();
        while (it.hasNext()) {
            a aVar = (a) ZeusTransformUtils.preCheckCast(it.next(), a.class, "com.byted.broadcast.lite");
            if (aVar.a.equals(str)) {
                return aVar;
            }
        }
        return null;
    }

    public boolean b() {
        ArrayList<a> arrayList = this.b;
        if (arrayList == null || arrayList.size() <= 0) {
            return false;
        }
        Iterator<a> it = this.b.iterator();
        while (it.hasNext()) {
            if (a((a) ZeusTransformUtils.preCheckCast(it.next(), a.class, "com.byted.broadcast.lite"))) {
                return true;
            }
        }
        return false;
    }

    private void e() {
        if (this.a != null) {
            try {
                String json = GsonHelper.get().toJson(this.a);
                com.bytedance.android.live.core.b_.a.e("ToolbarMoreRedDotManager", "saveRedDotSetting fullInfo: " + json);
                com.bytedance.android.livesdk.ao.b.cB.setValue(json);
            } catch (Exception e) {
                com.bytedance.android.live.core.b_.a.b("ToolbarMoreRedDotManager", e);
            }
        }
    }

    public boolean a(ExtendedToolbarButton extendedToolbarButton, com.bytedance.ies.sdk.widgets.a aVar, boolean z) {
        boolean booleanValue;
        if (extendedToolbarButton.a().equals(ToolbarButton.TRANSFORM_WIDGET_MORE.name()) && z) {
            return ((Boolean) ZeusTransformUtils.preCheckCast(LiveAdUtils.e(((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a().getId()).getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        }
        if (extendedToolbarButton.a().equals(ToolbarButton.MANAGE.name()) && z) {
            return a().a(extendedToolbarButton.a()) || (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.dK.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && ToolbarMoreSecondRedDotManager.a.a().a(ap.FansGroup.name()));
        }
        if (extendedToolbarButton.a().equals(ToolbarButton.INTERACTION_MORE.name())) {
            if (aVar == null) {
                return false;
            }
            booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(aVar.b("data_interact_dot_show", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        } else if (extendedToolbarButton.a().equals(ToolbarButton.COMMENT.name())) {
            booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.cf.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        } else if (extendedToolbarButton.a().equals(ToolbarButton.AUDIO_COMMENT.name())) {
            booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.cg.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        } else {
            if (extendedToolbarButton.a().equals(ToolbarButton.GIFT_EFFECT.name())) {
                if (aVar == null) {
                    return false;
                }
                boolean booleanValue2 = ((Boolean) ZeusTransformUtils.preCheckCast(aVar.b("cmd_show_gift_effect_red_dot", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
                aVar.a("cmd_show_gift_effect_red_dot", false);
                return booleanValue2;
            }
            if (extendedToolbarButton.a().equals(ToolbarButton.PLAY_SETTING.name())) {
                return VideoFloatWindowHelper.a.e();
            }
            if (extendedToolbarButton.a().equals(ToolbarButton.ANCHOR_BACKTRACK.name())) {
                return com.bytedance.android.livesdk.utils.b.g();
            }
            if (extendedToolbarButton.a().equals(ToolbarButton.MANAGE.name())) {
                return com.bytedance.android.livesdk.utils.b.f();
            }
            if (extendedToolbarButton.a().equals(ToolbarButton.AUDIENCE_RECORD.name())) {
                return ((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.G.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
            }
            if (extendedToolbarButton.a().equals(ToolbarButton.AUDIENCE_RESOLUTION.name())) {
                return AudienceVideoResolutionManager.c();
            }
            if (extendedToolbarButton.a().equals(ToolbarButton.IN_ROOM_RESOLUTION.name())) {
                if (!z) {
                    return AudienceVideoResolutionManager.c();
                }
                booleanValue = ((LiveAnchorOneOffKeys) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.fE.getValue(), LiveAnchorOneOffKeys.class, "com.byted.broadcast.lite")).getDot_in_room_used();
            } else {
                if (extendedToolbarButton.a().equals(ToolbarButton.LOTTERY.name())) {
                    if (Profit.b() != null) {
                        return Profit.b().a();
                    }
                    return false;
                }
                if (extendedToolbarButton.a().equals(ToolbarButton.WISH_LIST.name())) {
                    booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.ch.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
                } else {
                    return a().a(extendedToolbarButton.a());
                }
            }
        }
        return !booleanValue;
    }
}

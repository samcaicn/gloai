package com.bytedance.android.livesdk.rank.model;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* compiled from: RankItem.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class i implements com.bytedance.android.livesdk.a_.a<i> {

    @SerializedName("user")
    public User a;

    @SerializedName("score")
    public long b;

    @SerializedName("rank")
    public int c;

    @SerializedName("gap_description")
    public String d;

    @SerializedName("delta")
    public long e;

    @SerializedName("rich_description")
    public String f;

    @SerializedName("city_code")
    public String g;

    @SerializedName("gap_rich_description")
    public String h;

    @SerializedName("shop_tags")
    public List<String> i;
    public String j;

    @SerializedName("fixed_footer_description")
    public String k;
    private boolean l = false;

    public /* synthetic */ boolean a(Object obj) {
        return a((i) ZeusTransformUtils.preCheckCast(obj, i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public /* synthetic */ boolean b(Object obj) {
        return b((i) ZeusTransformUtils.preCheckCast(obj, i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("fanTicketCount=");
        sb.append(this.b);
        sb.append("&rank=");
        sb.append(this.c);
        sb.append("&name=");
        User user = this.a;
        String str = "null";
        sb.append(user != null ? user.getNickName() : "null");
        sb.append("&id=");
        User user2 = this.a;
        sb.append(user2 != null ? user2.getId() : "null");
        sb.append("&footerDescription=");
        sb.append(this.k);
        sb.append("&icon_url=");
        User user3 = this.a;
        if (user3 != null && user3.getAvatarThumb() != null) {
            str = this.a.getAvatarThumb().toString();
        }
        sb.append(str);
        return sb.toString();
    }

    public int a() {
        return this.c;
    }

    public User b() {
        return this.a;
    }

    public String c() {
        return this.d;
    }

    public long d() {
        User user = this.a;
        if (user == null) {
            return 0L;
        }
        return user.getLiveRoomId();
    }

    public boolean a(i iVar) {
        return this.a.getId().equals(iVar.b().getId());
    }

    public boolean b(i iVar) {
        return equals(iVar);
    }

    public boolean equals(Object obj) {
        User user;
        User user2;
        if (this == obj) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(obj, i.class)) {
            return false;
        }
        i iVar = (i) ZeusTransformUtils.preCheckCast(obj, i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        long d = d();
        if (this.b == iVar.b && d == iVar.d() && this.c == iVar.c && ((user = this.a) == (user2 = iVar.a) || (user != null && user.equals(user2)))) {
            String str = this.d;
            String str2 = iVar.d;
            if (str == str2) {
                return true;
            }
            if (str != null && str.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int d = (((((int) ((((int) this.b) * 37) + d())) * 37) + this.a.hashCode()) * 37) + this.c;
        String str = this.d;
        return str != null ? (d * 37) + str.hashCode() : d;
    }
}

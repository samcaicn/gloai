package com.bytedance.android.livesdk.chatroom.ui;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LiveProfileAnonymousFragment.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class t extends com.bytedance.android.live.core.f.a {
    private View a;
    private TextView b;
    private TextView c;
    private RecyclerView d;
    private as e;
    private User f;
    private String g;
    private String h;
    private long i;
    private boolean j;

    public static t a(Activity activity, String str, String str2, User user, long j, boolean z) {
        t tVar = new t();
        tVar.g = str;
        tVar.h = str2;
        tVar.i = j;
        tVar.f = user;
        tVar.j = z;
        return tVar;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(R.layout.ttlive_fragment_live_profile_anonymous, "layout", "ttlive_fragment_live_profile_anonymous"), viewGroup, false, "com.byted.broadcast.lite");
        this.a = inflate;
        if (inflate != null && !this.j) {
            inflate.setBackground(com.bytedance.android.live.core.utils.an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_live_profile_footer, "drawable", "ttlive_bg_live_profile_footer")));
        }
        this.b = (TextView) ZeusTransformUtils.preCheckCast(this.a.findViewById(ZeusTransformUtils.mapRes(R.id.user_name, "id", "user_name")), TextView.class, "com.byted.broadcast.lite");
        this.d = (RecyclerView) ZeusTransformUtils.preCheckCast(this.a.findViewById(ZeusTransformUtils.mapRes(R.id.user_feature_label_list_view, "id", "user_feature_label_list_view")), RecyclerView.class, "com.byted.broadcast.lite");
        this.c = (TextView) ZeusTransformUtils.preCheckCast(this.a.findViewById(ZeusTransformUtils.mapRes(R.id.user_signature, "id", "user_signature")), TextView.class, "com.byted.broadcast.lite");
        this.b.setText(this.g);
        if (!TextUtils.isEmpty(this.h)) {
            this.c.setText(this.h);
        }
        this.e = new as();
        this.d.setLayoutManager(new LinearLayoutManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 0, false));
        this.d.setAdapter(this.e);
        a(this.f);
        long uptimeMillis = SystemClock.uptimeMillis();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", "native");
        } catch (JSONException e) {
            e.printStackTrace();
        }
        com.bytedance.android.live.core.c.f.a("ttlive_profile_first_screen", 0, uptimeMillis - this.i, jSONObject);
        return this.a;
    }

    public void a(User user) {
        this.f = user;
        if (user.adversaryUserStatus == 3) {
            this.e.a(a(this.f.getBadgeImageList()));
        } else {
            UIUtils.setViewVisibility(this.d, 8);
        }
    }

    public List<ImageModel> a(List<ImageModel> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list2.size(); i++) {
            if (((ImageModel) ZeusTransformUtils.preCheckCast(list2.get(i), ImageModel.class, "com.byted.broadcast.lite")).getImageType() == 1) {
                arrayList.add(list2.get(i));
            }
        }
        return arrayList;
    }
}

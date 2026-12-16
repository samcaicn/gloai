package com.bytedance.android.livesdk.drawer;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.livesdk.al.h;
import com.bytedance.android.livesdk.chatroom.e;
import com.bytedance.android.livesdk.floatview.VideoFloatWindowHelper;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: LiveDrawerHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b {
    private static List<DrawerLayout.DrawerListener> a;

    public static void a(DrawerLayout.DrawerListener drawerListener) {
        DrawerLayout.DrawerListener drawerListener2 = (DrawerLayout.DrawerListener) ZeusTransformUtils.wrapperContextForParams(drawerListener, DrawerLayout.DrawerListener.class, "com.byted.broadcast.lite");
        if (drawerListener2 != null) {
            if (a == null) {
                a = new ArrayList();
            }
            a.add(drawerListener2);
        }
    }

    public static void b(DrawerLayout.DrawerListener drawerListener) {
        List<DrawerLayout.DrawerListener> list;
        DrawerLayout.DrawerListener drawerListener2 = (DrawerLayout.DrawerListener) ZeusTransformUtils.wrapperContextForParams(drawerListener, DrawerLayout.DrawerListener.class, "com.byted.broadcast.lite");
        if (drawerListener2 == null || (list = a) == null) {
            return;
        }
        list.remove(drawerListener2);
    }

    public static void a(Activity activity, Boolean bool, Bundle bundle, com.bytedance.ies.sdk.widgets.a aVar) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(activity2, FragmentActivity.class)) {
            if (VideoFloatWindowHelper.a.a("drawer") && ((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.liveinteract.api.a.a.a.a().q(), Integer.class, "com.byted.broadcast.lite")).intValue() == 2) {
                String a2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_top_drawer_entrance_text, "string", "ttlive_top_drawer_entrance_text"));
                String reqFrom = e.a().getReqFrom();
                String title = e.a().getTitle();
                if (!TextUtils.isEmpty(title)) {
                    a2 = title;
                } else if (TextUtils.equals(reqFrom, "homepage_follow")) {
                    a2 = "更多关注";
                } else if (TextUtils.equals(reqFrom, "homepage_fresh")) {
                    a2 = "更多同城";
                }
                au.a(String.format(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_drawer_can_not_jump, "string", "ttlive_live_interact_drawer_can_not_jump")), a2));
                return;
            }
            FragmentManager supportFragmentManager = ((FragmentActivity) ZeusTransformUtils.preCheckCast(activity2, FragmentActivity.class, "com.byted.broadcast.lite")).getSupportFragmentManager();
            if (bool.booleanValue()) {
                if (h.k().j().isRecording()) {
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_record_recording_jump_other_room_tip, "string", "ttlive_record_recording_jump_other_room_tip"));
                    return;
                }
                if (ZeusTransformUtils.instanceOf(supportFragmentManager.findFragmentByTag("LiveDrawerDialog"), a.class)) {
                    a aVar2 = (a) ZeusTransformUtils.preCheckCast(supportFragmentManager.findFragmentByTag("LiveDrawerDialog"), a.class, "com.byted.broadcast.lite");
                    if (aVar2.isAdded()) {
                        return;
                    }
                    aVar2.showNow(supportFragmentManager, "LiveDrawerDialog");
                    return;
                }
                a.a(a, bundle, aVar).showNow(supportFragmentManager, "LiveDrawerDialog");
                return;
            }
            if (ZeusTransformUtils.instanceOf(supportFragmentManager.findFragmentByTag("LiveDrawerDialog"), a.class)) {
                a aVar3 = (a) ZeusTransformUtils.preCheckCast(supportFragmentManager.findFragmentByTag("LiveDrawerDialog"), a.class, "com.byted.broadcast.lite");
                if (aVar3.isAdded()) {
                    aVar3.dismiss();
                }
            }
        }
    }
}

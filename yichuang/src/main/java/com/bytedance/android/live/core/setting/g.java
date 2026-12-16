package com.bytedance.android.live.core.setting;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.setting.k;
import com.bytedance.android.live.core.utils.ao;
import com.bytedance.common.utility.StringUtils;
import com.google.android.material.tabs.TabLayout;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: LiveSettingGroupFragment.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class g extends com.bytedance.android.live.core.f.a {

    /* renamed from: a, reason: collision with root package name */
    private TabLayout f3562a;

    /* renamed from: b, reason: collision with root package name */
    private ViewPager f3563b;

    /* renamed from: c, reason: collision with root package name */
    private List<String> f3564c = new ArrayList<String>() { // from class: com.bytedance.android.live.core.setting.g.1
        {
            add("直播AB");
            add("直播配置");
            add("feed配置");
            add("工具线配置");
            add("effect配置");
        }
    };
    private String[][] d = {new String[]{"com.bytedance.android.livesdk.config.LiveSettingKeys"}, new String[]{"com.bytedance.android.livesdk.config.LiveConfigSettingKeys", "com.bytedance.android.live.core.setting.CoreSettingKeys", "com.bytedance.android.live.network.NetworkSettingKeys", "com.bytedance.android.livesdk.drawer.DrawerSettingKeys"}, new String[]{"com.bytedance.android.livesdk.feed.setting.LiveFeedSettings"}, new String[]{"com.bytedance.android.live.effect.base.setting.LiveEffectSettingKeys"}};

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(R.layout.ttlive_fragment_abtest_preferences, "layout", "ttlive_fragment_abtest_preferences"), viewGroup, false, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        a();
    }

    private void a() {
        this.f3562a = (TabLayout) ZeusTransformUtils.preCheckCast(getView().findViewById(ZeusTransformUtils.mapRes(R.id.tab_layout, "id", "tab_layout")), TabLayout.class, "com.byted.broadcast.lite");
        this.f3563b = (ViewPager) ZeusTransformUtils.preCheckCast(getView().findViewById(ZeusTransformUtils.mapRes(R.id.viewpager, "id", "viewpager")), ViewPager.class, "com.byted.broadcast.lite");
        this.f3563b.setAdapter(new FragmentPagerAdapter(getChildFragmentManager()) { // from class: com.bytedance.android.live.core.setting.g.2
            @Override // androidx.viewpager.widget.PagerAdapter
            public int getCount() {
                return g.this.f3564c.size();
            }

            @Override // androidx.fragment.app.FragmentPagerAdapter
            public Fragment getItem(int i) {
                List<SettingKey> a2;
                if (!StringUtils.equal((String) ZeusTransformUtils.preCheckCast(g.this.f3564c.get(i), String.class, "com.byted.broadcast.lite"), "effect配置")) {
                    a2 = b.a(g.this.d[i]);
                } else {
                    a2 = b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(g.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
                }
                return k.a(a2).a((k.a) null);
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public CharSequence getPageTitle(int i) {
                return (CharSequence) ZeusTransformUtils.preCheckCast(g.this.f3564c.get(i), CharSequence.class, "com.byted.broadcast.lite");
            }
        });
        ViewPager viewPager = this.f3563b;
        viewPager.addOnPageChangeListener(new ao.a(viewPager));
        this.f3562a.setupWithViewPager(this.f3563b);
    }
}

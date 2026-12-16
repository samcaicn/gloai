package cn.sharesdk.onekeyshare.themes.classic;

import android.content.Context;
import android.content.Intent;
import cn.sharesdk.framework.Platform;
import cn.sharesdk.onekeyshare.OnekeyShareThemeImpl;
import cn.sharesdk.onekeyshare.themes.classic.land.EditPageLand;
import cn.sharesdk.onekeyshare.themes.classic.land.PlatformPageLand;
import cn.sharesdk.onekeyshare.themes.classic.port.EditPagePort;
import cn.sharesdk.onekeyshare.themes.classic.port.PlatformPagePort;
import com.mob.tools.FakeActivity;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class ClassicTheme extends OnekeyShareThemeImpl {
    private static final int MIN_CLICK_DELAY_TIME = 1000;
    private static long lastTime;

    @Override // cn.sharesdk.onekeyshare.OnekeyShareThemeImpl
    public void showEditPage(Context context, Platform platform, Platform.ShareParams shareParams) {
        EditPage editPageLand;
        if (context.getResources().getConfiguration().orientation == 1) {
            editPageLand = new EditPagePort(this);
        } else {
            editPageLand = new EditPageLand(this);
        }
        editPageLand.setPlatform(platform);
        editPageLand.setShareParams(shareParams);
        editPageLand.show(context, (Intent) null);
    }

    @Override // cn.sharesdk.onekeyshare.OnekeyShareThemeImpl
    public void showPlatformPage(Context context) {
        FakeActivity platformPageLand;
        if (context.getResources().getConfiguration().orientation == 1) {
            platformPageLand = new PlatformPagePort(this);
        } else {
            platformPageLand = new PlatformPageLand(this);
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - lastTime >= 1000) {
            platformPageLand.show(context, (Intent) null);
        }
        lastTime = currentTimeMillis;
    }
}

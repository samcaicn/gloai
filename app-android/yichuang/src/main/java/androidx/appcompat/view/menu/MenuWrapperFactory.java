package androidx.appcompat.view.menu;

import android.content.Context;
import android.os.Build;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.core.internal.view.SupportMenu;
import androidx.core.internal.view.SupportMenuItem;
import androidx.core.internal.view.SupportSubMenu;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class MenuWrapperFactory {
    private MenuWrapperFactory() {
    }

    public static Menu wrapSupportMenu(Context context, SupportMenu supportMenu) {
        return new MenuWrapperICS((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (SupportMenu) ZeusTransformUtils.wrapperContextForParams(supportMenu, SupportMenu.class, "com.byted.broadcast.lite"));
    }

    public static MenuItem wrapSupportMenuItem(Context context, SupportMenuItem supportMenuItem) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        SupportMenuItem supportMenuItem2 = (SupportMenuItem) ZeusTransformUtils.wrapperContextForParams(supportMenuItem, SupportMenuItem.class, "com.byted.broadcast.lite");
        if (Build.VERSION.SDK_INT >= 16) {
            return new MenuItemWrapperJB(context2, supportMenuItem2);
        }
        return new MenuItemWrapperICS(context2, supportMenuItem2);
    }

    public static SubMenu wrapSupportSubMenu(Context context, SupportSubMenu supportSubMenu) {
        return new SubMenuWrapperICS((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (SupportSubMenu) ZeusTransformUtils.wrapperContextForParams(supportSubMenu, SupportSubMenu.class, "com.byted.broadcast.lite"));
    }
}

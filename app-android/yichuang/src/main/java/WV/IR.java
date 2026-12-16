package WV;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class IR extends CC implements SubMenu {
    public final CC v;
    public final EC w;

    public IR(Context context, CC cc, EC ec) {
        super(context);
        this.v = cc;
        this.w = ec;
    }

    @Override // WV.CC
    public final boolean d(EC ec) {
        return this.v.d(ec);
    }

    @Override // WV.CC
    public final boolean e(CC cc, MenuItem menuItem) {
        if (!super.e(cc, menuItem) && !this.v.e(cc, menuItem)) {
            return false;
        }
        return true;
    }

    @Override // WV.CC
    public final boolean f(EC ec) {
        return this.v.f(ec);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.w;
    }

    @Override // WV.CC
    public final CC j() {
        return this.v.j();
    }

    @Override // WV.CC
    public final boolean l() {
        return this.v.l();
    }

    @Override // WV.CC
    public final boolean m() {
        return this.v.m();
    }

    @Override // WV.CC
    public final boolean n() {
        return this.v.n();
    }

    @Override // WV.CC, android.view.Menu
    public final void setGroupDividerEnabled(boolean z) {
        this.v.setGroupDividerEnabled(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        q(0, null, 0, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        q(0, charSequence, 0, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        q(0, null, 0, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.w.setIcon(drawable);
        return this;
    }

    @Override // WV.CC, android.view.Menu
    public final void setQwertyMode(boolean z) {
        this.v.setQwertyMode(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i) {
        q(0, null, i, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i) {
        q(i, null, 0, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i) {
        this.w.setIcon(i);
        return this;
    }
}

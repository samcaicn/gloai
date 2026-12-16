package WV;

import android.R;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.PopupWindow;
import java.util.HashMap;
import java.util.Iterator;
import java.util.SortedSet;
import java.util.TreeSet;
import org.chromium.android_webview.AwContents;
import org.chromium.android_webview.AwSettings;
import org.chromium.content.browser.selection.SelectionPopupControllerImpl;
import org.chromium.content_public.browser.WebContents;
import org.chromium.ui.base.WindowAndroid;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class Y5 extends H0 {
    public final AwContents a;
    public final SelectionPopupControllerImpl b;
    public int c;

    public Y5(AwContents awContents, WebContents webContents) {
        this.a = awContents;
        SelectionPopupControllerImpl k = SelectionPopupControllerImpl.k(webContents);
        k.getClass();
        this.b = k;
        k.o = 0;
    }

    @Override // WV.H0
    public final boolean a(int i, int i2, Intent intent, View.OnClickListener onClickListener) {
        boolean z;
        PopupWindow popupWindow;
        if (i == WJ.f1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            c(intent);
            return true;
        }
        SelectionPopupControllerImpl selectionPopupControllerImpl = this.b;
        if (onClickListener != null) {
            selectionPopupControllerImpl.getClass();
            onClickListener.onClick(null);
        } else {
            selectionPopupControllerImpl.t(i2);
        }
        if (i2 != WJ.d1) {
            selectionPopupControllerImpl.g();
        }
        X8 x8 = selectionPopupControllerImpl.E;
        if (x8 != null && (popupWindow = x8.a) != null) {
            popupWindow.dismiss();
        }
        return true;
    }

    public final int b(int i) {
        int i2;
        boolean z = true;
        if (i == 2) {
            Intent intent = new Intent("android.intent.action.WEB_SEARCH");
            intent.putExtra("new_search", true);
            z = true ^ AbstractC1276jH.c(65536, intent).isEmpty();
        }
        if (z) {
            AwSettings awSettings = this.a.A;
            synchronized (awSettings.j) {
                i2 = awSettings.c0;
            }
            if ((i2 & i) != i) {
                return i;
            }
            return 0;
        }
        return 0;
    }

    public final void c(Intent intent) {
        AbstractC1727qK.a("MobileActionMode.ProcessTextIntent");
        String z = SelectionPopupControllerImpl.z(1000, this.b.y);
        if (!TextUtils.isEmpty(z)) {
            intent.putExtra("android.intent.extra.PROCESS_TEXT", z);
            try {
                AwContents awContents = this.a;
                C1299je c1299je = awContents.f;
                if (AbstractC0721ah.a(c1299je) == null) {
                    c1299je.startActivity(intent);
                } else {
                    awContents.j0.b.f(intent);
                }
            } catch (ActivityNotFoundException unused) {
            }
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        SelectionPopupControllerImpl selectionPopupControllerImpl = this.b;
        if (selectionPopupControllerImpl.v()) {
            if (menuItem.getGroupId() == WJ.f1) {
                c(menuItem.getIntent());
                return true;
            }
            if (Build.VERSION.SDK_INT >= 33) {
                AwContents awContents = this.a;
                WebContents webContents = awContents.j;
                ViewGroup viewGroup = awContents.d;
                int i = JM.c;
                if (i != 0 && menuItem.getItemId() == i) {
                    SelectionPopupControllerImpl k = SelectionPopupControllerImpl.k(webContents);
                    k.f12J = true;
                    InputMethodManager inputMethodManager = (InputMethodManager) AbstractC0721ah.a.getSystemService("input_method");
                    if (inputMethodManager != null) {
                        inputMethodManager.sendAppPrivateCommand(viewGroup, "actionShowToolKitHbd", null);
                    }
                    if (!k.q) {
                        try {
                            AbstractC0721ah.a.startActivity(menuItem.getIntent());
                        } catch (ActivityNotFoundException unused) {
                        }
                    }
                }
            }
            if (selectionPopupControllerImpl.v()) {
                int itemId = menuItem.getItemId();
                View.OnClickListener onClickListener = (View.OnClickListener) selectionPopupControllerImpl.N.get(menuItem);
                if (onClickListener != null) {
                    onClickListener.onClick(selectionPopupControllerImpl.l);
                    if (selectionPopupControllerImpl.w()) {
                        actionMode.finish();
                    }
                } else {
                    selectionPopupControllerImpl.t(itemId);
                }
                if (itemId != WJ.d1) {
                    actionMode.finish();
                }
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ActionMode.Callback
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        String str;
        int integer;
        int b = b(1) | b(2) | b(4);
        int i = this.c;
        SelectionPopupControllerImpl selectionPopupControllerImpl = this.b;
        if (b != i) {
            selectionPopupControllerImpl.o = b;
            this.c = b;
        }
        WindowAndroid windowAndroid = selectionPopupControllerImpl.d;
        if (windowAndroid != null) {
            Context context = (Context) windowAndroid.d.get();
            boolean z = false;
            if (context == null) {
                integer = 0;
            } else {
                integer = context.getResources().getInteger(XJ.a);
            }
            if (integer >= 2) {
                z = true;
            }
            if (z) {
                str = selectionPopupControllerImpl.c.getString(AbstractC0763bK.p);
                actionMode.setTitle(str);
                actionMode.setSubtitle((CharSequence) null);
                return true;
            }
        }
        str = null;
        actionMode.setTitle(str);
        actionMode.setSubtitle((CharSequence) null);
        return true;
    }

    @Override // android.view.ActionMode.Callback
    public final void onDestroyActionMode(ActionMode actionMode) {
        boolean z;
        SelectionPopupControllerImpl selectionPopupControllerImpl = this.b;
        selectionPopupControllerImpl.m = null;
        if (selectionPopupControllerImpl.v() && selectionPopupControllerImpl.B) {
            z = true;
        } else {
            z = false;
        }
        selectionPopupControllerImpl.n.a(Boolean.valueOf(z));
        if (selectionPopupControllerImpl.x) {
            selectionPopupControllerImpl.g();
        }
    }

    @Override // android.view.ActionMode.Callback2
    public final void onGetContentRect(ActionMode actionMode, View view, Rect rect) {
        SelectionPopupControllerImpl selectionPopupControllerImpl = this.b;
        float f = selectionPopupControllerImpl.e.h.j;
        Rect rect2 = selectionPopupControllerImpl.j;
        Rect rect3 = new Rect((int) (rect2.left * f), (int) (rect2.top * f), (int) (rect2.right * f), (int) (rect2.bottom * f));
        rect3.offset(0, (int) selectionPopupControllerImpl.e.h.k);
        rect.set(rect3);
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        CharSequence charSequence;
        final SelectionPopupControllerImpl selectionPopupControllerImpl = this.b;
        SortedSet n = selectionPopupControllerImpl.n();
        menu.removeGroup(WJ.a1);
        menu.removeGroup(WJ.X0);
        menu.removeGroup(WJ.f1);
        menu.removeGroup(R.id.textAssist);
        HashMap hashMap = selectionPopupControllerImpl.N;
        hashMap.clear();
        Context context = selectionPopupControllerImpl.c;
        final int i = 0;
        final MenuItem.OnMenuItemClickListener onMenuItemClickListener = new MenuItem.OnMenuItemClickListener() { // from class: WV.XN
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                Object obj = selectionPopupControllerImpl;
                switch (i) {
                    case 0:
                        int i2 = SelectionPopupControllerImpl.O;
                        SelectionPopupControllerImpl selectionPopupControllerImpl2 = (SelectionPopupControllerImpl) obj;
                        selectionPopupControllerImpl2.getClass();
                        selectionPopupControllerImpl2.y(menuItem.getGroupId(), menuItem.getItemId());
                        return false;
                    default:
                        int i3 = SelectionPopupControllerImpl.O;
                        ((XN) obj).onMenuItemClick(menuItem);
                        return false;
                }
            }
        };
        Iterator it = ((TreeSet) n).iterator();
        while (it.hasNext()) {
            SN sn = (SN) it.next();
            int size = menu.size();
            Iterator it2 = sn.c.iterator();
            while (it2.hasNext()) {
                UN un = (UN) it2.next();
                if (un.l) {
                    size++;
                    int i2 = un.c;
                    if (i2 != 0) {
                        charSequence = context.getString(i2);
                    } else {
                        charSequence = un.d;
                    }
                    MenuItem showAsActionFlags = menu.add(sn.a, un.e, size, charSequence).setShowAsActionFlags(un.h);
                    Drawable a = un.a(context);
                    if (a != null) {
                        showAsActionFlags.setIcon(a);
                    }
                    Character ch = un.f;
                    if (ch != null) {
                        showAsActionFlags.setAlphabeticShortcut(ch.charValue());
                    }
                    CharSequence charSequence2 = un.i;
                    if (charSequence2 != null) {
                        showAsActionFlags.setContentDescription(charSequence2);
                    }
                    View.OnClickListener onClickListener = un.j;
                    if (onClickListener != null) {
                        hashMap.put(showAsActionFlags, onClickListener);
                    }
                    final int i3 = 1;
                    showAsActionFlags.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: WV.XN
                        @Override // android.view.MenuItem.OnMenuItemClickListener
                        public final boolean onMenuItemClick(MenuItem menuItem) {
                            Object obj = onMenuItemClickListener;
                            switch (i3) {
                                case 0:
                                    int i22 = SelectionPopupControllerImpl.O;
                                    SelectionPopupControllerImpl selectionPopupControllerImpl2 = (SelectionPopupControllerImpl) obj;
                                    selectionPopupControllerImpl2.getClass();
                                    selectionPopupControllerImpl2.y(menuItem.getGroupId(), menuItem.getItemId());
                                    return false;
                                default:
                                    int i32 = SelectionPopupControllerImpl.O;
                                    ((XN) obj).onMenuItemClick(menuItem);
                                    return false;
                            }
                        }
                    });
                    showAsActionFlags.setIntent(un.k);
                }
            }
        }
        return true;
    }
}

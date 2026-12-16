package org.chromium.content.browser.accessibility;

import WV.C0395Pg;
import WV.C1166hZ;
import WV.S;
import WV.T;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.style.LocaleSpan;
import android.text.style.SuggestionSpan;
import android.text.style.URLSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class AccessibilityNodeInfoBuilder {
    public static final List d = Collections.singletonList("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
    public static final List e = Collections.singletonList("AccessibilityNodeInfo.requestImageData");
    public int a;
    public long b;
    public final C1166hZ c;

    public AccessibilityNodeInfoBuilder(C1166hZ c1166hZ) {
        this.c = c1166hZ;
    }

    public static void a(Rect rect, Bundle bundle, AccessibilityDelegate$AccessibilityCoordinates accessibilityDelegate$AccessibilityCoordinates, View view) {
        rect.offset(-((int) accessibilityDelegate$AccessibilityCoordinates.b()), -((int) accessibilityDelegate$AccessibilityCoordinates.f()));
        rect.left = (int) accessibilityDelegate$AccessibilityCoordinates.e(rect.left);
        rect.top = (int) accessibilityDelegate$AccessibilityCoordinates.e(rect.top);
        rect.bottom = (int) accessibilityDelegate$AccessibilityCoordinates.e(rect.bottom);
        rect.right = (int) accessibilityDelegate$AccessibilityCoordinates.e(rect.right);
        rect.offset(0, (int) accessibilityDelegate$AccessibilityCoordinates.d());
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        rect.offset(iArr[0], iArr[1]);
        int d2 = iArr[1] + ((int) accessibilityDelegate$AccessibilityCoordinates.d());
        int a = accessibilityDelegate$AccessibilityCoordinates.a() + d2;
        int i = iArr[0];
        int c = accessibilityDelegate$AccessibilityCoordinates.c() + i;
        bundle.putInt("AccessibilityNodeInfo.unclippedTop", rect.top);
        bundle.putInt("AccessibilityNodeInfo.unclippedBottom", rect.bottom);
        bundle.putInt("AccessibilityNodeInfo.unclippedLeft", rect.left);
        bundle.putInt("AccessibilityNodeInfo.unclippedRight", rect.right);
        bundle.putInt("AccessibilityNodeInfo.unclippedWidth", rect.width());
        bundle.putInt("AccessibilityNodeInfo.unclippedHeight", rect.height());
        int i2 = rect.top;
        if (i2 < d2) {
            rect.top = d2;
        } else if (i2 > a) {
            rect.top = a;
        }
        int i3 = rect.bottom;
        if (i3 > a) {
            rect.bottom = a;
        } else if (i3 < d2) {
            rect.bottom = d2;
        }
        int i4 = rect.left;
        if (i4 < i) {
            rect.left = i;
        } else if (i4 > c) {
            rect.left = c;
        }
        int i5 = rect.right;
        if (i5 > c) {
            rect.right = c;
        } else if (i5 < i) {
            rect.right = i;
        }
    }

    public final void addAccessibilityNodeInfoActions(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17) {
        accessibilityNodeInfoCompat.a(S.k);
        accessibilityNodeInfoCompat.a(S.l);
        accessibilityNodeInfoCompat.a(S.v);
        accessibilityNodeInfoCompat.a(S.E);
        if (C0395Pg.b.b("AccessibilityIncludeLongClickAction")) {
            accessibilityNodeInfoCompat.a(S.f);
        }
        if (z15) {
            accessibilityNodeInfoCompat.a(S.i);
            accessibilityNodeInfoCompat.a(S.j);
        }
        if (z8 && z9) {
            accessibilityNodeInfoCompat.a(S.u);
            accessibilityNodeInfoCompat.a(S.p);
            accessibilityNodeInfoCompat.a(S.G);
            if (z14) {
                accessibilityNodeInfoCompat.a(S.r);
                accessibilityNodeInfoCompat.a(S.q);
                accessibilityNodeInfoCompat.a(S.o);
            }
        }
        if (z) {
            accessibilityNodeInfoCompat.a(S.m);
        }
        if (z2) {
            accessibilityNodeInfoCompat.a(S.n);
        }
        if (z3) {
            accessibilityNodeInfoCompat.a(S.w);
            accessibilityNodeInfoCompat.a(S.A);
        }
        if (z4) {
            accessibilityNodeInfoCompat.a(S.y);
            accessibilityNodeInfoCompat.a(S.B);
        }
        if (z5) {
            accessibilityNodeInfoCompat.a(S.x);
            accessibilityNodeInfoCompat.a(S.C);
        }
        if (z6) {
            accessibilityNodeInfoCompat.a(S.z);
            accessibilityNodeInfoCompat.a(S.D);
        }
        if (z10) {
            if (z11) {
                accessibilityNodeInfoCompat.a(S.d);
            } else {
                accessibilityNodeInfoCompat.a(S.c);
            }
        }
        if (this.c.a.p == i) {
            accessibilityNodeInfoCompat.a(S.h);
        } else {
            accessibilityNodeInfoCompat.a(S.g);
        }
        if (z7) {
            accessibilityNodeInfoCompat.a(S.e);
        }
        if (z12) {
            accessibilityNodeInfoCompat.a(S.s);
        }
        if (z13) {
            accessibilityNodeInfoCompat.a(S.t);
        }
        if (z16) {
            accessibilityNodeInfoCompat.a(S.F);
        }
    }

    public final void addAccessibilityNodeInfoChildren(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, int[] iArr) {
        for (int i : iArr) {
            accessibilityNodeInfoCompat.a.addChild(this.c.a.k, i);
        }
    }

    public final void setAccessibilityNodeInfoBaseAttributes(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, int i, int i2, String str, String str2, String str3, String str4, String str5, boolean z, boolean z2, int i3, int i4, String str6, int i5, String str7, String str8, String str9) {
        accessibilityNodeInfoCompat.a.setClassName(str);
        AccessibilityNodeInfo accessibilityNodeInfo = accessibilityNodeInfoCompat.a;
        Bundle extras = accessibilityNodeInfo.getExtras();
        if (!str8.isEmpty()) {
            extras.putCharSequence("AccessibilityNodeInfo.brailleLabel", str8);
        }
        if (!str9.isEmpty()) {
            extras.putCharSequence("AccessibilityNodeInfo.brailleRoleDescription", str9);
        }
        extras.putCharSequence("AccessibilityNodeInfo.chromeRole", str2);
        extras.putCharSequence("AccessibilityNodeInfo.roleDescription", str3);
        extras.putCharSequence("AccessibilityNodeInfo.hint", str4);
        if (!str7.isEmpty()) {
            extras.putCharSequence("AccessibilityNodeInfo.cssDisplay", str7);
        }
        if (!str5.isEmpty()) {
            extras.putCharSequence("AccessibilityNodeInfo.targetUrl", str5);
        }
        WebContentsAccessibilityImpl webContentsAccessibilityImpl = this.c.a;
        if (i == webContentsAccessibilityImpl.j) {
            extras.putCharSequence("ACTION_ARGUMENT_HTML_ELEMENT_STRING_VALUES", webContentsAccessibilityImpl.w);
        }
        if (i2 != -1) {
            ViewGroup viewGroup = webContentsAccessibilityImpl.k;
            accessibilityNodeInfoCompat.b = i2;
            accessibilityNodeInfo.setParent(viewGroup, i2);
        }
        accessibilityNodeInfo.setCanOpenPopup(z);
        accessibilityNodeInfo.setDismissable(false);
        accessibilityNodeInfo.setMultiLine(z2);
        accessibilityNodeInfo.setInputType(i3);
        accessibilityNodeInfo.setHintText(str4);
        if (C0395Pg.b.b("AccessibilityDeprecateTypeAnnounce")) {
            accessibilityNodeInfo.setLiveRegion(i4);
        }
        if (accessibilityNodeInfo.isContentInvalid()) {
            accessibilityNodeInfo.setError(str6);
        }
        if (i5 > 0) {
            extras.putInt("AccessibilityNodeInfo.clickableScore", i5);
        }
    }

    public final void setAccessibilityNodeInfoBooleanAttributes(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13) {
        accessibilityNodeInfoCompat.a.setCheckable(z);
        AccessibilityNodeInfo accessibilityNodeInfo = accessibilityNodeInfoCompat.a;
        accessibilityNodeInfo.setChecked(z2);
        accessibilityNodeInfo.setClickable(z3);
        accessibilityNodeInfo.setEnabled(z5);
        accessibilityNodeInfo.setFocusable(z6);
        accessibilityNodeInfo.setFocused(z7);
        accessibilityNodeInfo.setPassword(z9);
        accessibilityNodeInfo.setScrollable(z10);
        accessibilityNodeInfo.setSelected(z11);
        accessibilityNodeInfo.setVisibleToUser(z12);
        if (z4 && z7) {
            if (i != this.a) {
                this.a = i;
                this.b = SystemClock.elapsedRealtime();
                accessibilityNodeInfo.setContentInvalid(true);
            } else if (SystemClock.elapsedRealtime() - this.b >= 4500) {
                this.b = SystemClock.elapsedRealtime();
                accessibilityNodeInfo.setContentInvalid(true);
            }
        } else {
            accessibilityNodeInfo.setContentInvalid(z4);
        }
        if (z8) {
            accessibilityNodeInfo.getExtras().putCharSequence("AccessibilityNodeInfo.hasImage", "true");
            accessibilityNodeInfo.setAvailableExtraData(e);
        }
        if (z13) {
            accessibilityNodeInfo.setAvailableExtraData(d);
        }
        accessibilityNodeInfo.setMovementGranularities(15);
        accessibilityNodeInfo.setAccessibilityFocused(this.c.a.p == i);
    }

    public final void setAccessibilityNodeInfoCollectionInfo(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, int i, int i2, boolean z) {
        AccessibilityNodeInfo.CollectionInfo obtain = AccessibilityNodeInfo.CollectionInfo.obtain(i, i2, z);
        accessibilityNodeInfoCompat.getClass();
        accessibilityNodeInfoCompat.a.setCollectionInfo(obtain);
    }

    public final void setAccessibilityNodeInfoCollectionItemInfo(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, int i, int i2, int i3, int i4, boolean z) {
        AccessibilityNodeInfo.CollectionItemInfo obtain = AccessibilityNodeInfo.CollectionItemInfo.obtain(i, i2, i3, i4, z);
        accessibilityNodeInfoCompat.getClass();
        accessibilityNodeInfoCompat.a.setCollectionItemInfo(obtain);
    }

    public final void setAccessibilityNodeInfoImageData(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, byte[] bArr) {
        accessibilityNodeInfoCompat.a.getExtras().putByteArray("AccessibilityNodeInfo.imageData", bArr);
    }

    public final void setAccessibilityNodeInfoLocation(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, int i, int i2, int i3, int i4, int i5, int i6, int i7, boolean z) {
        Rect rect = new Rect(i4, i5, i4 + i6, i5 + i7);
        WebContentsAccessibilityImpl webContentsAccessibilityImpl = this.c.a;
        if (i == webContentsAccessibilityImpl.j) {
            rect.offset(0, (int) webContentsAccessibilityImpl.b.b.g().k);
        }
        accessibilityNodeInfoCompat.a.setBoundsInParent(rect);
        Rect rect2 = new Rect(i2, i3, i6 + i2, i7 + i3);
        AccessibilityNodeInfo accessibilityNodeInfo = accessibilityNodeInfoCompat.a;
        a(rect2, accessibilityNodeInfo.getExtras(), webContentsAccessibilityImpl.b.b, webContentsAccessibilityImpl.k);
        accessibilityNodeInfo.setBoundsInScreen(rect2);
        if (z) {
            accessibilityNodeInfo.getExtras().putBoolean("AccessibilityNodeInfo.offscreen", true);
        } else if (accessibilityNodeInfo.getExtras().containsKey("AccessibilityNodeInfo.offscreen")) {
            accessibilityNodeInfo.getExtras().remove("AccessibilityNodeInfo.offscreen");
        }
    }

    public final void setAccessibilityNodeInfoPaneTitle(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, String str) {
        accessibilityNodeInfoCompat.a.setPaneTitle(str);
    }

    public final void setAccessibilityNodeInfoRangeInfo(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, int i, float f, float f2, float f3) {
        AccessibilityNodeInfo.RangeInfo obtain = AccessibilityNodeInfo.RangeInfo.obtain(i, f, f2, f3);
        accessibilityNodeInfoCompat.getClass();
        accessibilityNodeInfoCompat.a.setRangeInfo(obtain);
    }

    public final void setAccessibilityNodeInfoSelectionAttrs(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, int i, int i2) {
        accessibilityNodeInfoCompat.a.setEditable(true);
        accessibilityNodeInfoCompat.a.setTextSelection(i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setAccessibilityNodeInfoText(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, String str, String str2, boolean z, boolean z2, String str3, int[] iArr, int[] iArr2, String[] strArr, String str4) {
        if (z || ((!str3.isEmpty() && !str3.equals(this.c.a.E)) || (iArr != null && iArr.length > 0))) {
            SpannableString spannableString = new SpannableString(str);
            if (z) {
                spannableString.setSpan(new URLSpan(str2), 0, spannableString.length(), 0);
            }
            if (!str3.isEmpty() && !str3.equals(this.c.a.E)) {
                spannableString.setSpan(new LocaleSpan(Locale.forLanguageTag(str3)), 0, spannableString.length(), 0);
            }
            if (iArr != null && iArr.length > 0) {
                int length = spannableString.length();
                for (int i = 0; i < iArr.length; i++) {
                    int i2 = iArr[i];
                    int i3 = iArr2[i];
                    if (i2 >= 0 && i2 <= length && i3 >= 0 && i3 <= length && i2 <= i3) {
                        spannableString.setSpan(new SuggestionSpan(this.c.a.d, new String[]{strArr[i]}, 2), i2, i3, 0);
                    }
                }
            }
            str = spannableString;
        }
        if (str4 != null && !str4.isEmpty()) {
            int i4 = Build.VERSION.SDK_INT;
            AccessibilityNodeInfo accessibilityNodeInfo = accessibilityNodeInfoCompat.a;
            if (i4 >= 30) {
                T.b(accessibilityNodeInfo, str4);
            } else {
                accessibilityNodeInfo.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", str4);
            }
        }
        if (z) {
            accessibilityNodeInfoCompat.a.setContentDescription(str);
        } else {
            accessibilityNodeInfoCompat.a.setText(str);
        }
    }

    public final void setAccessibilityNodeInfoViewIdResourceName(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, String str) {
        accessibilityNodeInfoCompat.a.setViewIdResourceName(str);
    }
}

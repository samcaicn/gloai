package com.oplus.wrapper.content.pm;

import android.app.Person;
import android.content.Context;
import android.content.pm.ShortcutInfo;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ShortcutInfo {
    private final android.content.pm.ShortcutInfo mShortcutInfo;

    private ShortcutInfo(android.content.pm.ShortcutInfo shortcutInfo) {
        this.mShortcutInfo = shortcutInfo;
    }

    public Person[] getPersons() {
        return this.mShortcutInfo.getPersons();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Builder {
        private final ShortcutInfo.Builder mTarget;

        public Builder(Context context, String id) {
            this.mTarget = new ShortcutInfo.Builder(context, id);
        }

        public ShortcutInfo build() {
            return new ShortcutInfo(this.mTarget.build());
        }
    }
}
